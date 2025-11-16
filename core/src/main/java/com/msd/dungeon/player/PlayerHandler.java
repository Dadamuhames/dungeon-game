package com.msd.dungeon.player;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Pool;
import com.msd.dungeon.CollisionHandler;
import com.msd.dungeon.PlayerState;
import com.msd.dungeon.map.LevelMap;

public class PlayerHandler {
  private final Player player;
  private final CollisionHandler collisionHandler;
  private final PlayerAnimations playerAnimations;
  private final Texture gun;

  public PlayerHandler(Player player, Pool<Rectangle> rectPool) {
    this.player = player;
    this.collisionHandler = new CollisionHandler(player, rectPool);
    this.playerAnimations = new PlayerAnimations(player);
    this.gun = new Texture("guns/MP5.png");
  }

  public void updatePlayer(final float deltaTime, final LevelMap map) {
    float dt = deltaTime;

    if (deltaTime == 0) return;

    if (deltaTime > 0.1f) dt = 0.1f;

    player.stateTime += dt;

    switch (player.getState()) {
      case WALK_A -> player.velocity.x -= Player.MAX_VELOCITY;

      case WALK_D -> player.velocity.x += Player.MAX_VELOCITY;

      case WALK_S -> player.velocity.y -= Player.MAX_VELOCITY;

      case WALK_W -> player.velocity.y += Player.MAX_VELOCITY;
    }

    player.velocity.scl(dt);

    collisionHandler.handleCollisions(map);

    player.updatePosition();
  }

  public void renderPlayer(final OrthogonalTiledMapRenderer renderer) {
    TextureRegion frame = playerAnimations.getFrame();

    Batch batch = renderer.getBatch();

    batch.begin();

    Vector2 playerPos = player.getPosition();

    batch.draw(frame, playerPos.x, playerPos.y, Player.WIDTH, Player.HEIGHT);

    float width = gun.getWidth() / 32f;

    if (player.getState().equals(PlayerState.WALK_A)) {
      batch.draw(
          gun, playerPos.x * 1.01f + width, playerPos.y, -width, gun.getHeight() / 32f);
    } else {

      batch.draw(gun, playerPos.x * 1.01f, playerPos.y, width, gun.getHeight() / 32f);
    }

    batch.end();
  }
}
