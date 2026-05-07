package com.dao;

import com.entity.DuijiewanchengEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DuijiewanchengVO;
import com.entity.view.DuijiewanchengView;


/**
 * 对接完成
 * 
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
public interface DuijiewanchengDao extends BaseMapper<DuijiewanchengEntity> {
	
	List<DuijiewanchengVO> selectListVO(@Param("ew") Wrapper<DuijiewanchengEntity> wrapper);
	
	DuijiewanchengVO selectVO(@Param("ew") Wrapper<DuijiewanchengEntity> wrapper);
	
	List<DuijiewanchengView> selectListView(@Param("ew") Wrapper<DuijiewanchengEntity> wrapper);

	List<DuijiewanchengView> selectListView(Pagination page,@Param("ew") Wrapper<DuijiewanchengEntity> wrapper);

	
	DuijiewanchengView selectView(@Param("ew") Wrapper<DuijiewanchengEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DuijiewanchengEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DuijiewanchengEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DuijiewanchengEntity> wrapper);



}
