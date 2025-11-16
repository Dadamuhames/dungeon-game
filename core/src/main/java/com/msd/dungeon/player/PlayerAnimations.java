package com.msd.dungeon.player;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class PlayerAnimations {
  private final Player player;
  private final Animation<TextureRegion> walkS;
  private final Animation<TextureRegion> walkW;
  private final Animation<TextureRegion> walkD;
  private final Animation<TextureRegion> walkA;
  private final TextureRegion[][] regions;

  public PlayerAnimations(Player player) {
    this.player = player;

    Texture playerTexture = new Texture("character.png");
    regions =
        TextureRegion.split(
            playerTexture, playerTexture.getWidth() / 4, playerTexture.getHeight() / 4);

    walkS = new Animation<>(0.15f, regions[2]);
    walkW = new Animation<>(0.15f, regions[2]);
    walkD = new Animation<>(0.15f, regions[2]);
    walkA = new Animation<>(0.15f, regions[3]);

    walkS.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);
    walkW.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);
    walkD.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);
    walkA.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);
  }

  public TextureRegion getFrame() {
    return switch (player.getState()) {
      case IDLE -> getIdleFrame();
      case WALK_A -> walkA.getKeyFrame(player.stateTime);
      case WALK_D -> walkD.getKeyFrame(player.stateTime);
      case WALK_S -> walkS.getKeyFrame(player.stateTime);
      case WALK_W -> walkW.getKeyFrame(player.stateTime);
    };
  }

  public TextureRegion getIdleFrame() {
    return switch (player.getPrevState()) {
      case IDLE, WALK_S, WALK_W, WALK_D -> regions[2][0];

      case WALK_A -> regions[3][0];
    };
  }
}
