package com.msd.dungeon.map;

import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;
import com.msd.dungeon.exceptions.NoSpawnPointException;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LevelMap {
  private final Array<Rectangle> tiles = new Array<>();

  private final TiledMap map;
  private final String mapPath;

  private final Pool<Rectangle> rectPool;

  private final int mapPixelWidth;
  private final int mapPixelHeight;

  private final List<RectangleMapObject> spawnPoints;
  private final List<Integer> usedSpawnPoints;
  private final Random random;

  public LevelMap(Pool<Rectangle> rectPool, String mapPath) {
    this.mapPath = mapPath;
    this.map = new TmxMapLoader().load(mapPath);
    this.random = new Random();
    this.rectPool = rectPool;

    MapProperties properties = map.getProperties();

    // get map dimensions
    int mapWidthInTiles = properties.get("width", Integer.class);
    int mapHeightInTiles = properties.get("height", Integer.class);

    int tilePixelWidth = properties.get("tilewidth", Integer.class);
    int tilePixelHeight = properties.get("tileheight", Integer.class);

    mapPixelWidth = mapWidthInTiles * tilePixelWidth;
    mapPixelHeight = mapHeightInTiles * tilePixelHeight;

    // get spawn points
    usedSpawnPoints = new ArrayList<>();
    spawnPoints = MapHelpers.collectSpawnPoints(map, mapPath);
  }

  public void getTiles(int startX, int startY, int endX, int endY, Array<Rectangle> tiles) {
    TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get("tile_layer");
    rectPool.freeAll(tiles);
    tiles.clear();
    for (int y = startY; y <= endY; y++) {
      for (int x = startX; x <= endX; x++) {
        TiledMapTileLayer.Cell cell = layer.getCell(x, y);

        if (cell == null) continue;

        Boolean isBlocked = cell.getTile().getProperties().get("blocked", Boolean.class);

        if (isBlocked != null && isBlocked) {
          Rectangle rect = rectPool.obtain();
          rect.set(x, y, 1, 1);
          tiles.add(rect);
        }
      }
    }
  }

  public List<RectangleMapObject> getSpawnPoints() {
    return this.spawnPoints;
  }

  public RectangleMapObject nextRandomSpawnPoint() {
    if (spawnPoints.size() == usedSpawnPoints.size()) throw new NoSpawnPointException(mapPath);

    int randomIndex = random.nextInt(spawnPoints.size());

    if (usedSpawnPoints.contains(randomIndex)) return nextRandomSpawnPoint();

    usedSpawnPoints.add(randomIndex);

    return spawnPoints.get(randomIndex);
  }

  public Rectangle getFirstSpawnPoint() {
    return spawnPoints.get(0).getRectangle();
  }

  public int getMapPixelWidth() {
    return mapPixelWidth;
  }

  public int getMapPixelHeight() {
    return mapPixelHeight;
  }
}
