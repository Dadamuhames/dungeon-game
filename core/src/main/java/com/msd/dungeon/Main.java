package com.msd.dungeon;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Pool;
import com.badlogic.gdx.utils.ScreenUtils;
import com.msd.dungeon.map.LevelMap;
import com.msd.dungeon.player.Player;
import com.msd.dungeon.player.PlayerHandler;
import com.msd.dungeon.player.PlayerInputProcessor;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
  private final float UNIT_SCALE = 1 / 16f;

  private SpriteBatch batch;

  private ShapeRenderer shapeRenderer;

  private OrthogonalTiledMapRenderer renderer;
  private OrthographicCamera camera;
  private Player player;

  private boolean debug;

  private final Pool<Rectangle> rectPool =
      new Pool<>() {
        @Override
        protected Rectangle newObject() {
          return new Rectangle();
        }
      };

  private PlayerHandler playerHandler;
  private LevelMap currentMap;

  private float cameraMinX;
  private float cameraMinY;
  private float cameraMaxX;
  private float cameraMaxY;

  @Override
  public void create() {
    batch = new SpriteBatch();
    shapeRenderer = new ShapeRenderer();

    TiledMap map = new TmxMapLoader().load("levels/levelOne.tmx");

    Player.WIDTH = 1;
    Player.HEIGHT = 1;

    currentMap = new LevelMap(rectPool, "levels/levelOne.tmx");

    Rectangle spawnRect = currentMap.getFirstSpawnPoint();

    renderer = new OrthogonalTiledMapRenderer(map, UNIT_SCALE);

    camera = new OrthographicCamera();
    camera.setToOrtho(false, 20, 10);

    player = new Player();
    player.setPosition(spawnRect.getX() * UNIT_SCALE, spawnRect.getY() * UNIT_SCALE);

    debug = false;

    PlayerInputProcessor playerInputProcessor = new PlayerInputProcessor(player);
    Gdx.input.setInputProcessor(playerInputProcessor);

    playerHandler = new PlayerHandler(player, rectPool);

    cameraMinX = camera.viewportWidth / 2;
    cameraMaxX = (currentMap.getMapPixelWidth() * UNIT_SCALE) - camera.viewportWidth / 2;

    cameraMinY = camera.viewportHeight / 2;
    cameraMaxY = (currentMap.getMapPixelHeight() * UNIT_SCALE) - camera.viewportHeight / 2;
  }

  @Override
  public void render() {
    ScreenUtils.clear(0.7f, 0.7f, 1.0f, 1);

    float deltaTime = Gdx.graphics.getDeltaTime();

    playerHandler.updatePlayer(deltaTime, currentMap);

    if ((Gdx.input.isKeyPressed(Input.Keys.B))) debug = !debug;

    camera.position.x = Math.min(Math.max(cameraMinX, player.getPosition().x), cameraMaxX);
    camera.position.y = Math.min(Math.max(cameraMinY, player.getPosition().y), cameraMaxY);

    camera.update();

    renderer.setView(camera);
    renderer.render();

    playerHandler.renderPlayer(renderer);

    if (debug) renderDebug();
  }

  @Override
  public void dispose() {
    batch.dispose();
    renderer.dispose();
  }

  private void renderDebug() {
    shapeRenderer.setProjectionMatrix(camera.combined);
    shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

    shapeRenderer.setColor(Color.RED);
    shapeRenderer.rect(
        player.getPosition().x + Player.WIDTH / 4,
        player.getPosition().y,
        Player.WIDTH / 2,
        Player.HEIGHT / 2);

    shapeRenderer.setColor(Color.BLUE);

    shapeRenderer.end();
  }
}
