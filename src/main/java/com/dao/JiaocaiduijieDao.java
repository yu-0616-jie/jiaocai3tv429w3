package com.dao;

import com.entity.JiaocaiduijieEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiaocaiduijieVO;
import com.entity.view.JiaocaiduijieView;


/**
 * 教材对接
 * 
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
public interface JiaocaiduijieDao extends BaseMapper<JiaocaiduijieEntity> {
	
	List<JiaocaiduijieVO> selectListVO(@Param("ew") Wrapper<JiaocaiduijieEntity> wrapper);
	
	JiaocaiduijieVO selectVO(@Param("ew") Wrapper<JiaocaiduijieEntity> wrapper);
	
	List<JiaocaiduijieView> selectListView(@Param("ew") Wrapper<JiaocaiduijieEntity> wrapper);

	List<JiaocaiduijieView> selectListView(Pagination page,@Param("ew") Wrapper<JiaocaiduijieEntity> wrapper);

	
	JiaocaiduijieView selectView(@Param("ew") Wrapper<JiaocaiduijieEntity> wrapper);
	

}
