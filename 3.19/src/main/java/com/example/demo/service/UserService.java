package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.common.Result;
import com.example.demo.entity.User;

public interface UserService extends IService<User> {
    // 获取用户分页数据
    Result<Object> getUserPage(Integer pageNum, Integer pageSize);
}