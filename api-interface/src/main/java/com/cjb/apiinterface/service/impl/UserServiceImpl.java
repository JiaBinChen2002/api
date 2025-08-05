package com.cjb.apiinterface.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjb.apiinterface.service.UserService;
import com.cjb.apiinterface.model.entity.User;
import com.cjb.apiinterface.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
* @author q2471
* @description 针对表【user(用户)】的数据库操作Service实现
* @createDate 2025-07-07 22:17:47
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService {

}




