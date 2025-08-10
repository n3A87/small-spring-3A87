package com.mie.smallspring3a87.test;

import com.mie.smallspring3a87.factory.config.BeanDefinition;
import com.mie.smallspring3a87.factory.BeanFactory;
import com.mie.smallspring3a87.factory.support.DefaultListableBeanFactory;
import org.junit.jupiter.api.Test;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/13
 */

public class ApiTest {
//  @Test
//  public void test_BeanFactory_1() {
//    BeanFactory beanFactory = new BeanFactory();
//    BeanDefinition beanDefinition = new BeanDefinition(new UserService());
//    beanFactory.registerBeanDefinition("userService", beanDefinition);
//
//    UserService userService = (UserService) beanFactory.getBean("userService");
//    userService.queryUserInfo();
//  }

//  @Test
//  public void test_BeanFactory_2() {
//    // 初始化 beanFactory
//    DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();
//    // 注册 bean
//    // 把 bean的创建交给容器，不是手动new
//    BeanDefinition beanDefinition = new BeanDefinition(UserService.class);
//    beanFactory.registerBeanDefinition("userService", beanDefinition);
//    // 第一次获取 bean
//    UserService userService = (UserService) beanFactory.getBean("userService");
//    userService.queryUserInfo();
//
//    // 第二次获取 bean
//    UserService userService_singleton = (UserService) beanFactory.getBean("userService");
//    userService_singleton.queryUserInfo();
//  }

  @Test
  public void test_BeanFactory_3() {
    // 初始化 beanFactory
    DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();
    // 注册 bean
    // 把 bean的创建交给容器，不是手动new
    BeanDefinition beanDefinition = new BeanDefinition(UserService.class);
    beanFactory.registerBeanDefinition("userService", beanDefinition);
    // 第一次获取 bean
    UserService userService = (UserService) beanFactory.getBean("userService");
    userService.queryUserInfo();

    // 第二次获取 bean
    UserService userService_singleton = (UserService) beanFactory.getBean("userService","3A87");
    userService_singleton.queryUserInfo();
  }
}
