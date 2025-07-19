package com.mie.smallspring3a87.factory.support;

import com.mie.smallspring3a87.factory.config.BeanDefinition;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/19
 */
public interface BeanDefinitionRegistry {
  void registerBeanDefinition(String beanName, BeanDefinition beanDefinition);
}
