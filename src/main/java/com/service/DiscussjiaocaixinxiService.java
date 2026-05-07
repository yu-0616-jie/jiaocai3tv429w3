package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussjiaocaixinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussjiaocaixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussjiaocaixinxiView;


/**
 * 教材信息评论
 *
 * @author 
 * @email 
 * @date 2026-02-04 10:50:50
 */
public interface DiscussjiaocaixinxiService extends IService<DiscussjiaocaixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussjiaocaixinxiVO> selectListVO(Wrapper<DiscussjiaocaixinxiEntity> wrapper);
   	
   	DiscussjiaocaixinxiVO selectVO(@Param("ew") Wrapper<DiscussjiaocaixinxiEntity> wrapper);
   	
   	List<DiscussjiaocaixinxiView> selectListView(Wrapper<DiscussjiaocaixinxiEntity> wrapper);
   	
   	DiscussjiaocaixinxiView selectView(@Param("ew") Wrapper<DiscussjiaocaixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussjiaocaixinxiEntity> wrapper);

   	

}

