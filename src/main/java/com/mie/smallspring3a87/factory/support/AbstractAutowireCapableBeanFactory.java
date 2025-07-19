package com.mie.smallspring3a87.factory.support;

import com.mie.smallspring3a87.BeansException;
import com.mie.smallspring3a87.factory.config.BeanDefinition;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/19
 */

public abstract class AbstractAutowireCapableBeanFactory extends AbstractBeanFactory {
  @Override
  protected Object createBean(String beanName, BeanDefinition beanDefinition) throws BeansException {
    Object bean = null;
    try {
      bean = beanDefinition.getBeanClass().newInstance();
    } catch (InstantiationException | IllegalAccessException e) {
      throw new BeansException("Instantiation of bean failed", e);
    }

    addSingleton(beanName,bean);
    return bean;
  }
}
