package com.itxinfei.review.utils;

import com.itxinfei.review.dto.UserDTO;

/**
 * @author itxinfei（心飞为你飞）
 */
public class UserHolder {

    private static final ThreadLocal<UserDTO> tl = new ThreadLocal<>();

    public static void saveUser(UserDTO user) {
        tl.set(user);
    }

    public static UserDTO getUser() {
        return tl.get();
    }

    public static void removeUser() {
        tl.remove();
    }
}
