package com.msd.dungeon.player;

import com.badlogic.gdx.math.Vector2;
import com.msd.dungeon.PlayerState;

public class Player {
  public static float WIDTH;
  public static float HEIGHT;
  public static float MAX_VELOCITY = 5f;

  private final Vector2 position = new Vector2();
  public final Vector2 velocity = new Vector2();
  private PlayerState state = PlayerState.IDLE;
  private PlayerState prevState = PlayerState.IDLE;

  public float stateTime = 0;

  public void setState(final PlayerState state) {
    this.prevState = this.state;
    this.state = state;
  }

  public PlayerState getState() {
    return state;
  }

  public PlayerState getPrevState() {
    return prevState;
  }

  public void updatePosition() {
    this.position.add(this.velocity);
  }

  public Vector2 getPosition() {
    return position;
  }

  public void setPosition(final float x, final float y) {
    position.set(x, y);
  }
}
