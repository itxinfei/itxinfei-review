package com.itxinfei.review.service.impl;

import com.itxinfei.review.entity.Blog;
import com.itxinfei.review.mapper.BlogMapper;
import com.itxinfei.review.service.IBlogService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2021-12-22
 */
@Service
public class BlogServiceImpl extends ServiceImpl<BlogMapper, Blog> implements IBlogService {

}
