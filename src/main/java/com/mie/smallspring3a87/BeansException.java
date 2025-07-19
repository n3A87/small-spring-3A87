package com.mie.smallspring3a87;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/19
 */

public class BeansException extends RuntimeException{
  public BeansException(String message) {
    super(message);
  }
  public BeansException(String message, Throwable cause) {
    super(message, cause);
  }
}
