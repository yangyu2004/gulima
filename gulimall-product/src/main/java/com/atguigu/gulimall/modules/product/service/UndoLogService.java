package com.atguigu.gulimall.modules.product.service;

import com.baomidou.mybatisplus.extension.service.IService;

import com.atguigu.gulimall.modules.product.entity.UndoLogEntity;
import io.renren.common.utils.PageUtils;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 
 *
 * @author zbx
 * @email sunlightcs@gmail.com
 * @date 2025-10-13 20:46:52
 */
@Service
public interface UndoLogService extends IService<UndoLogEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

