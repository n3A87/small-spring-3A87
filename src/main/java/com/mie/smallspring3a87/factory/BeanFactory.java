package com.mie.smallspring3a87.factory;

import com.mie.smallspring3a87.BeansException;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/13
 */

public interface BeanFactory {

  Object getBean(String name) throws BeansException;

  Object getBean(String name, Object... args) throws BeansException;
}
