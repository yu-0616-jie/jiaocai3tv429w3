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


import com.dao.DiscussjiaocaixinxiDao;
import com.entity.DiscussjiaocaixinxiEntity;
import com.service.DiscussjiaocaixinxiService;
import com.entity.vo.DiscussjiaocaixinxiVO;
import com.entity.view.DiscussjiaocaixinxiView;

@Service("discussjiaocaixinxiService")
public class DiscussjiaocaixinxiServiceImpl extends ServiceImpl<DiscussjiaocaixinxiDao, DiscussjiaocaixinxiEntity> implements DiscussjiaocaixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussjiaocaixinxiEntity> page = this.selectPage(
                new Query<DiscussjiaocaixinxiEntity>(params).getPage(),
                new EntityWrapper<DiscussjiaocaixinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussjiaocaixinxiEntity> wrapper) {
		  Page<DiscussjiaocaixinxiView> page =new Query<DiscussjiaocaixinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussjiaocaixinxiVO> selectListVO(Wrapper<DiscussjiaocaixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussjiaocaixinxiVO selectVO(Wrapper<DiscussjiaocaixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussjiaocaixinxiView> selectListView(Wrapper<DiscussjiaocaixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussjiaocaixinxiView selectView(Wrapper<DiscussjiaocaixinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
