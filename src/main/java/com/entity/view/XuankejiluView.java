package com.entity.view;

import com.entity.XuankejiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 选课记录
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
@TableName("xuankejilu")
public class XuankejiluView  extends XuankejiluEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public XuankejiluView(){
	}
 
 	public XuankejiluView(XuankejiluEntity xuankejiluEntity){
 	try {
			BeanUtils.copyProperties(this, xuankejiluEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
