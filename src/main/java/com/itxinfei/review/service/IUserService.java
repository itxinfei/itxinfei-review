package com.itxinfei.review.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.review.dto.LoginFormDTO;
import com.itxinfei.review.dto.Result;
import com.itxinfei.review.entity.User;

import jakarta.servlet.http.HttpSession;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 */
public interface IUserService extends IService<User> {

    /**
     * 发送短信
     *
     * @param phone
     * @param session
     * @return
     */
    Result sendCode(String phone, HttpSession session);

    /**
     * 登录功能
     *
     * @param loginForm
     * @param session
     * @return
     */
    Result loginSession(LoginFormDTO loginForm, HttpSession session);

    /**
     * 基于Redis登录
     *
     * @param loginForm
     * @param session
     * @return
     */
    Result login(LoginFormDTO loginForm, HttpSession session);

    /**
     * 获取当前用户
     *
     * @param request
     */
    void me(HttpSession request);


}
