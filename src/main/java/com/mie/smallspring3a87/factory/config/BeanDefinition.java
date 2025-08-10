package com.mie.smallspring3a87.factory.config;
//import org.springframework.beans.factory.config.BeanDefinition;
/**
 * @author xYLiuuuuuu
 * @since 2025/7/13
 */

public class BeanDefinition {
  private Class beanClass;

  public BeanDefinition(Class beanClass) {
    this.beanClass = beanClass;
  }

  public Class getBeanClass() {
    return beanClass;
  }
}
