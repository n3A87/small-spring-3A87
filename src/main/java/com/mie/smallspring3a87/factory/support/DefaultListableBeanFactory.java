package com.mie.smallspring3a87.factory.support;

import java.util.HashMap;
import java.util.Map;

import com.mie.smallspring3a87.BeansException;
import com.mie.smallspring3a87.factory.config.BeanDefinition;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/19
 */

public class DefaultListableBeanFactory extends AbstractAutowireCapableBeanFactory implements BeanDefinitionRegistry {

  private Map<String, BeanDefinition> beanDefinitionMap = new HashMap<>();

  @Override
  public void registerBeanDefinition(String beanName, BeanDefinition beanDefinition) {
    beanDefinitionMap.put(beanName, beanDefinition);
  }

  @Override
  protected BeanDefinition getBeanDefinition(String beanName) throws BeansException {
    BeanDefinition beanDefinition = beanDefinitionMap.get(beanName);
    if (beanDefinition == null) {
      throw new BeansException("No bean with name '" + beanName + "' is defined");
    }
    return beanDefinition;
  }
}
