package com.msd.dungeon;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class AnimationHelper {
  public static Animation<TextureRegion> createAnimation(
      String spriteSheetPath, int cols, int rows, float frameDuration) {

    Texture spriteSheet = new Texture(spriteSheetPath);

    TextureRegion[][] tmp =
        TextureRegion.split(
            spriteSheet, spriteSheet.getWidth() / cols, spriteSheet.getHeight() / rows);

    TextureRegion[] frames = new TextureRegion[cols * rows];
    int index = 0;
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < cols; j++) {
        frames[index++] = tmp[i][j];
      }
    }

    return new Animation<>(frameDuration, frames);
  }
}
