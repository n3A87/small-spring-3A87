package com.mie.smallspring3a87.factory.support;

import java.util.HashMap;
import java.util.Map;

import com.mie.smallspring3a87.factory.config.SingletonBeanRegistry;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/19
 */

public class DefaultSingletonBeanRegistry implements SingletonBeanRegistry {

  private Map<String, Object> singletonObjects = new HashMap<>();

  @Override
  public Object getSingleton(String beanName) {
    return singletonObjects.get(beanName);
  }

  protected void addSingleton(String beanName, Object singletonObject) {
    singletonObjects.put(beanName, singletonObject);
  }
}
