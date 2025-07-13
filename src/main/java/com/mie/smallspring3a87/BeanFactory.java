package com.mie.smallspring3a87;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/13
 */

public class BeanFactory {
  private Map<String, BeanDefinition> beanDefinitionHashMap = new ConcurrentHashMap<String, BeanDefinition>();

  public Object getBean(String name) {
    return beanDefinitionHashMap.get(name).getBean();
  }

  public void registerBeanDefinition(String name, BeanDefinition beanDefinition) {
    beanDefinitionHashMap.put(name, beanDefinition);
  }

}
