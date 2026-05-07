package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DuijiewanchengEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DuijiewanchengVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DuijiewanchengView;


/**
 * 对接完成
 *
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
public interface DuijiewanchengService extends IService<DuijiewanchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DuijiewanchengVO> selectListVO(Wrapper<DuijiewanchengEntity> wrapper);
   	
   	DuijiewanchengVO selectVO(@Param("ew") Wrapper<DuijiewanchengEntity> wrapper);
   	
   	List<DuijiewanchengView> selectListView(Wrapper<DuijiewanchengEntity> wrapper);
   	
   	DuijiewanchengView selectView(@Param("ew") Wrapper<DuijiewanchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DuijiewanchengEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<DuijiewanchengEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<DuijiewanchengEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<DuijiewanchengEntity> wrapper);



}

