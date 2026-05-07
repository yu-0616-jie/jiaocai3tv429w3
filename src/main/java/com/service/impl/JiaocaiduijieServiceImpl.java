package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.JiaocaiduijieDao;
import com.entity.JiaocaiduijieEntity;
import com.service.JiaocaiduijieService;
import com.entity.vo.JiaocaiduijieVO;
import com.entity.view.JiaocaiduijieView;

@Service("jiaocaiduijieService")
public class JiaocaiduijieServiceImpl extends ServiceImpl<JiaocaiduijieDao, JiaocaiduijieEntity> implements JiaocaiduijieService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiaocaiduijieEntity> page = this.selectPage(
                new Query<JiaocaiduijieEntity>(params).getPage(),
                new EntityWrapper<JiaocaiduijieEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiaocaiduijieEntity> wrapper) {
		  Page<JiaocaiduijieView> page =new Query<JiaocaiduijieView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JiaocaiduijieVO> selectListVO(Wrapper<JiaocaiduijieEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiaocaiduijieVO selectVO(Wrapper<JiaocaiduijieEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiaocaiduijieView> selectListView(Wrapper<JiaocaiduijieEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiaocaiduijieView selectView(Wrapper<JiaocaiduijieEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
