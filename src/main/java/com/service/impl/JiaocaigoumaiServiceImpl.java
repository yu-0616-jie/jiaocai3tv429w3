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


import com.dao.JiaocaigoumaiDao;
import com.entity.JiaocaigoumaiEntity;
import com.service.JiaocaigoumaiService;
import com.entity.vo.JiaocaigoumaiVO;
import com.entity.view.JiaocaigoumaiView;

@Service("jiaocaigoumaiService")
public class JiaocaigoumaiServiceImpl extends ServiceImpl<JiaocaigoumaiDao, JiaocaigoumaiEntity> implements JiaocaigoumaiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiaocaigoumaiEntity> page = this.selectPage(
                new Query<JiaocaigoumaiEntity>(params).getPage(),
                new EntityWrapper<JiaocaigoumaiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiaocaigoumaiEntity> wrapper) {
		  Page<JiaocaigoumaiView> page =new Query<JiaocaigoumaiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JiaocaigoumaiVO> selectListVO(Wrapper<JiaocaigoumaiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiaocaigoumaiVO selectVO(Wrapper<JiaocaigoumaiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiaocaigoumaiView> selectListView(Wrapper<JiaocaigoumaiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiaocaigoumaiView selectView(Wrapper<JiaocaigoumaiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
