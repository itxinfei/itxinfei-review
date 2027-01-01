package com.itxinfei.review.service.impl;

import com.itxinfei.review.entity.SeckillVoucher;
import com.itxinfei.review.mapper.SeckillVoucherMapper;
import com.itxinfei.review.service.ISeckillVoucherService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 秒杀优惠券表，与优惠券是一对一关系 服务实现类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2022-01-04
 */
@Service
public class SeckillVoucherServiceImpl extends ServiceImpl<SeckillVoucherMapper, SeckillVoucher> implements ISeckillVoucherService {

}
