package com.atguigu.gulimall.modules.product.dao;

import com.atguigu.gulimall.modules.product.entity.CategoryBrandRelationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 品牌分类关联
 * 
 * @author zbx
 * @email sunlightcs@gmail.com
 * @date 2025-10-13 20:46:52
 */
@Mapper
public interface CategoryBrandRelationDao extends BaseMapper<CategoryBrandRelationEntity> {
	
}
