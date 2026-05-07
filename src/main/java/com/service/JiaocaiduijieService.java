package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JiaocaiduijieEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JiaocaiduijieVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JiaocaiduijieView;


/**
 * 教材对接
 *
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
public interface JiaocaiduijieService extends IService<JiaocaiduijieEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiaocaiduijieVO> selectListVO(Wrapper<JiaocaiduijieEntity> wrapper);
   	
   	JiaocaiduijieVO selectVO(@Param("ew") Wrapper<JiaocaiduijieEntity> wrapper);
   	
   	List<JiaocaiduijieView> selectListView(Wrapper<JiaocaiduijieEntity> wrapper);
   	
   	JiaocaiduijieView selectView(@Param("ew") Wrapper<JiaocaiduijieEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiaocaiduijieEntity> wrapper);

   	

}

