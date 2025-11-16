package com.msd.dungeon.map;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.msd.dungeon.exceptions.NoSpawnPointException;

import java.util.ArrayList;
import java.util.List;

public class MapHelpers {
  public static List<RectangleMapObject> collectSpawnPoints(
      final TiledMap map, final String mapPath) {
    List<RectangleMapObject> spawnPoints = new ArrayList<>();

    MapLayer layer = map.getLayers().get("objects");
    MapObjects objects = layer.getObjects();

    for (MapObject obj : objects) {
      Boolean isPlayerSpawn = obj.getProperties().get("playerSpawn", Boolean.class);

      if (obj instanceof RectangleMapObject && isPlayerSpawn != null && isPlayerSpawn) {
        spawnPoints.add((RectangleMapObject) obj);
      }
    }

    if (spawnPoints.isEmpty()) throw new NoSpawnPointException(mapPath);

    return spawnPoints;
  }
}
