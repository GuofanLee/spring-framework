package org.springframework.my.test;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.my.test.service.UserService;

/**
 * 请填写类的描述
 *
 * @author GuofanLee
 * @since 2025-10-30 18:01
 */
@EnableAspectJAutoProxy
@ComponentScan("org.springframework.my.test")
public class MyTestApplication {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext app = new AnnotationConfigApplicationContext(MyTestApplication.class);
        UserService userService = app.getBean(UserService.class);
        System.out.println(userService);
        String name = userService.getName();
        System.out.println(name);
    }

}
