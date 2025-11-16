package com.msd.dungeon.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.msd.dungeon.PlayerState;

import java.util.List;

public class PlayerInputProcessor implements InputProcessor {
  private final Player player;

  public PlayerInputProcessor(Player player) {
    this.player = player;
  }

  @Override
  public boolean keyDown(int keycode) {

    boolean anyKeyPressed = false;

    if (keycode == Input.Keys.W) {
      player.setState(PlayerState.WALK_W);
      anyKeyPressed = true;
    }

    if (keycode == Input.Keys.D) {
      player.setState(PlayerState.WALK_D);
      anyKeyPressed = true;
    }

    if (keycode == Input.Keys.S) {
      player.setState(PlayerState.WALK_S);
      anyKeyPressed = true;
    }

    if (keycode == Input.Keys.A) {
      player.setState(PlayerState.WALK_A);
      anyKeyPressed = true;
    }

    return anyKeyPressed;
  }

  @Override
  public boolean keyUp(int keycode) {
    List<Integer> keycodes = List.of(Input.Keys.A, Input.Keys.W, Input.Keys.S, Input.Keys.D);

    if (keycodes.contains(keycode) && !isOtherKeyPressed()) {
      player.setState(PlayerState.IDLE);
      return true;
    }

    return false;
  }

  private boolean isOtherKeyPressed() {
    return Gdx.input.isKeyPressed(Input.Keys.D)
        || Gdx.input.isKeyPressed(Input.Keys.A)
        || Gdx.input.isKeyPressed(Input.Keys.W)
        || Gdx.input.isKeyPressed(Input.Keys.S);
  }

  @Override
  public boolean keyTyped(char character) {
    return false;
  }

  @Override
  public boolean touchDown(int screenX, int screenY, int pointer, int button) {
    return false;
  }

  @Override
  public boolean touchUp(int screenX, int screenY, int pointer, int button) {
    return false;
  }

  @Override
  public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
    return false;
  }

  @Override
  public boolean touchDragged(int screenX, int screenY, int pointer) {
    return false;
  }

  @Override
  public boolean mouseMoved(int screenX, int screenY) {
    return false;
  }

  @Override
  public boolean scrolled(float amountX, float amountY) {
    return false;
  }
}
