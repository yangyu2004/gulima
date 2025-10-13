package com.atguigu.gulimall.modules.product.dao;

import com.atguigu.gulimall.modules.product.entity.CommentReplayEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品评价回复关系
 * 
 * @author zbx
 * @email sunlightcs@gmail.com
 * @date 2025-10-13 20:46:52
 */
@Mapper
public interface CommentReplayDao extends BaseMapper<CommentReplayEntity> {
	
}
