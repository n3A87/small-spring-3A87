package com.mie.smallspring3a87.test;

import com.mie.smallspring3a87.BeanDefinition;
import com.mie.smallspring3a87.BeanFactory;
import org.junit.jupiter.api.Test;

/**
 * @author xYLiuuuuuu
 * @since 2025/7/13
 */

public class ApiTest {
  @Test
  public void test_BeanFactory() {
    BeanFactory beanFactory = new BeanFactory();
    BeanDefinition beanDefinition = new BeanDefinition(new UserService());
    beanFactory.registerBeanDefinition("userService", beanDefinition);

    UserService userService = (UserService) beanFactory.getBean("userService");
    userService.queryUserInfo();
  }
}
