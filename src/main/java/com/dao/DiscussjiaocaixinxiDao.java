package com.dao;

import com.entity.DiscussjiaocaixinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussjiaocaixinxiVO;
import com.entity.view.DiscussjiaocaixinxiView;


/**
 * 教材信息评论
 * 
 * @author 
 * @email 
 * @date 2026-02-04 10:50:50
 */
public interface DiscussjiaocaixinxiDao extends BaseMapper<DiscussjiaocaixinxiEntity> {
	
	List<DiscussjiaocaixinxiVO> selectListVO(@Param("ew") Wrapper<DiscussjiaocaixinxiEntity> wrapper);
	
	DiscussjiaocaixinxiVO selectVO(@Param("ew") Wrapper<DiscussjiaocaixinxiEntity> wrapper);
	
	List<DiscussjiaocaixinxiView> selectListView(@Param("ew") Wrapper<DiscussjiaocaixinxiEntity> wrapper);

	List<DiscussjiaocaixinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussjiaocaixinxiEntity> wrapper);

	
	DiscussjiaocaixinxiView selectView(@Param("ew") Wrapper<DiscussjiaocaixinxiEntity> wrapper);
	

}
