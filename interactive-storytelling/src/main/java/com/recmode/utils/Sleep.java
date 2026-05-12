package com.recmode.utils;

public class Sleep {
  /** Silent sleep helper. */
  public static void run(int ms) {
    try { 
      Thread.sleep(ms);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
