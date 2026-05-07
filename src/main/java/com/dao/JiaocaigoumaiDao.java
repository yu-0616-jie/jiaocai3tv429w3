package com.dao;

import com.entity.JiaocaigoumaiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiaocaigoumaiVO;
import com.entity.view.JiaocaigoumaiView;


/**
 * 教材购买
 * 
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
public interface JiaocaigoumaiDao extends BaseMapper<JiaocaigoumaiEntity> {
	
	List<JiaocaigoumaiVO> selectListVO(@Param("ew") Wrapper<JiaocaigoumaiEntity> wrapper);
	
	JiaocaigoumaiVO selectVO(@Param("ew") Wrapper<JiaocaigoumaiEntity> wrapper);
	
	List<JiaocaigoumaiView> selectListView(@Param("ew") Wrapper<JiaocaigoumaiEntity> wrapper);

	List<JiaocaigoumaiView> selectListView(Pagination page,@Param("ew") Wrapper<JiaocaigoumaiEntity> wrapper);

	
	JiaocaigoumaiView selectView(@Param("ew") Wrapper<JiaocaigoumaiEntity> wrapper);
	

}
