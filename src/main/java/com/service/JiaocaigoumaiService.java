package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JiaocaigoumaiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JiaocaigoumaiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JiaocaigoumaiView;


/**
 * 教材购买
 *
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
public interface JiaocaigoumaiService extends IService<JiaocaigoumaiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiaocaigoumaiVO> selectListVO(Wrapper<JiaocaigoumaiEntity> wrapper);
   	
   	JiaocaigoumaiVO selectVO(@Param("ew") Wrapper<JiaocaigoumaiEntity> wrapper);
   	
   	List<JiaocaigoumaiView> selectListView(Wrapper<JiaocaigoumaiEntity> wrapper);
   	
   	JiaocaigoumaiView selectView(@Param("ew") Wrapper<JiaocaigoumaiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiaocaigoumaiEntity> wrapper);

   	

}

