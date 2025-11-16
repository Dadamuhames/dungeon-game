package com.msd.dungeon.exceptions;

public class NoSpawnPointException extends RuntimeException {
  public NoSpawnPointException(String mapPath) {
    super(String.format("No spawn point found on the map: %s", mapPath));
  }
}
