package org.springframework.my.test.service.impl;

import org.springframework.my.test.service.UserService;
import org.springframework.stereotype.Service;

/**
 * 请填写类的描述
 *
 * @author GuofanLee
 * @since 2025-10-30 18:10
 */
@Service
public class UserServiceImpl implements UserService {

    @Override
    public String getName() {
        return "GuofanLee";
    }

}
