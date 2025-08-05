package com.cjb.apiinterface.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cjb.apiclientsdk.utils.DigestUtil;
import com.cjb.apiclientsdk.utils.NonceUtil;
import com.cjb.apiinterface.model.entity.User;
import com.cjb.apiinterface.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 模拟接口
 */
@RestController
@RequestMapping("/name")
@Slf4j
public class NameController {

    @Resource
    private UserService userService;

    @Resource
    private NonceUtil nonceUtil;

    @GetMapping("/get")
    public String getNameByGet(String name) {
        return "GET 你的名字是" + name;
    }

    @PostMapping("/post")
    public String getNameByPost(@RequestParam String name) {
        return "POST 你的名字是" + name;
    }

    @PostMapping("/json")
    public String getUserNameByPost(@RequestBody User user, HttpServletRequest request) {
        log.info("调用成功");
        return "POST 你的名字是" + user.getUserAccount();
    }
}
