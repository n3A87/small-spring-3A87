package com.mie.smallspring3a87.factory.support;


import com.mie.smallspring3a87.BeansException;
import com.mie.smallspring3a87.factory.BeanFactory;
import com.mie.smallspring3a87.factory.config.BeanDefinition;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/19
 */

public abstract class AbstractBeanFactory extends DefaultSingletonBeanRegistry implements BeanFactory {
  @Override
  public Object getBean(String name) throws BeansException {
    Object bean = getSingleton(name);
    if (bean != null) {
      return bean;
    }

    BeanDefinition beanDefinition = getBeanDefinition(name);
    return createBean(name, beanDefinition);
  }

  protected abstract BeanDefinition getBeanDefinition(String beanName) throws BeansException;

  protected abstract Object createBean(String beanName, BeanDefinition beanDefinition) throws BeansException;
}
