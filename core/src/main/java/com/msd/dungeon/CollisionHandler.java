package com.msd.dungeon;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;
import com.msd.dungeon.map.LevelMap;
import com.msd.dungeon.player.Player;

public class CollisionHandler {
  private final Player player;
  private final Pool<Rectangle> rectPool;
  private final Array<Rectangle> tiles;

  public CollisionHandler(Player player, Pool<Rectangle> rectPool) {
    this.player = player;
    this.rectPool = rectPool;
    this.tiles = new Array<>();
  }

  private void handleXCollisions(
      final Rectangle playerRect, final Vector2 position, final LevelMap map) {
    int startX, startY, endX, endY;

    if (player.velocity.x > 0) {
      startX = endX = (int) (position.x + Player.WIDTH + player.velocity.x);
    } else {
      startX = endX = (int) (position.x + player.velocity.x);
    }
    startY = (int) (position.y);
    endY = (int) (position.y + Player.HEIGHT);

    map.getTiles(startX, startY, endX, endY, tiles);

    playerRect.x += player.velocity.x;
    for (Rectangle tile : tiles) {
      if (playerRect.overlaps(tile)) {
        player.velocity.x = 0;
        break;
      }
    }
    playerRect.x = position.x;
  }

  private void handleYCollisions(
      final Rectangle playerRect, final Vector2 position, final LevelMap map) {
    int startX, startY, endX, endY;

    playerRect.x = position.x;

    if (player.velocity.y > 0) {
      startY = endY = (int) (position.y + Player.HEIGHT + player.velocity.y);
    } else {
      startY = endY = (int) (position.y + player.velocity.y);
    }
    startX = endX = (int) (playerRect.x + playerRect.width);
    map.getTiles(startX, startY, endX, endY, tiles);
    playerRect.y += player.velocity.y;
    for (Rectangle tile : tiles) {
      if (playerRect.overlaps(tile)) {
        player.velocity.y = 0;
        break;
      }
    }
  }

  public void handleCollisions(final LevelMap map) {
    Rectangle playerRect = rectPool.obtain();

    Vector2 position = player.getPosition();

    playerRect.set(position.x + Player.WIDTH / 4, position.y, Player.WIDTH / 2, Player.HEIGHT / 2);

    handleXCollisions(playerRect, position, map);
    handleYCollisions(playerRect, position, map);

    rectPool.free(playerRect);
  }
}
