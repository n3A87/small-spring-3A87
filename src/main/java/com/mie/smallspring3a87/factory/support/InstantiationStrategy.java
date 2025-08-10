package com.mie.smallspring3a87.factory.support;

import java.lang.reflect.Constructor;

import com.mie.smallspring3a87.BeansException;
import com.mie.smallspring3a87.factory.config.BeanDefinition;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/20
 */
public interface InstantiationStrategy {
  Object instantiate(BeanDefinition beanDefinition, String beanName, Constructor ctor, Object[] args) throws BeansException;
}
