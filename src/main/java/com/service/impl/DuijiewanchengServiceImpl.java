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


import com.dao.DuijiewanchengDao;
import com.entity.DuijiewanchengEntity;
import com.service.DuijiewanchengService;
import com.entity.vo.DuijiewanchengVO;
import com.entity.view.DuijiewanchengView;

@Service("duijiewanchengService")
public class DuijiewanchengServiceImpl extends ServiceImpl<DuijiewanchengDao, DuijiewanchengEntity> implements DuijiewanchengService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DuijiewanchengEntity> page = this.selectPage(
                new Query<DuijiewanchengEntity>(params).getPage(),
                new EntityWrapper<DuijiewanchengEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DuijiewanchengEntity> wrapper) {
		  Page<DuijiewanchengView> page =new Query<DuijiewanchengView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DuijiewanchengVO> selectListVO(Wrapper<DuijiewanchengEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DuijiewanchengVO selectVO(Wrapper<DuijiewanchengEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DuijiewanchengView> selectListView(Wrapper<DuijiewanchengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DuijiewanchengView selectView(Wrapper<DuijiewanchengEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<DuijiewanchengEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<DuijiewanchengEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<DuijiewanchengEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
