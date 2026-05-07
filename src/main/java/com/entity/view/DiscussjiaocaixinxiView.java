package com.entity.view;

import com.entity.DiscussjiaocaixinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 教材信息评论
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-02-04 10:50:50
 */
@TableName("discussjiaocaixinxi")
public class DiscussjiaocaixinxiView  extends DiscussjiaocaixinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussjiaocaixinxiView(){
	}
 
 	public DiscussjiaocaixinxiView(DiscussjiaocaixinxiEntity discussjiaocaixinxiEntity){
 	try {
			BeanUtils.copyProperties(this, discussjiaocaixinxiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
