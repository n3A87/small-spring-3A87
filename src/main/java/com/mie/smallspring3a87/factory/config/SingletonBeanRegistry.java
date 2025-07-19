package com.mie.smallspring3a87.factory.config;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/19
 */
public interface SingletonBeanRegistry {
  Object getSingleton(String beanName);
}
