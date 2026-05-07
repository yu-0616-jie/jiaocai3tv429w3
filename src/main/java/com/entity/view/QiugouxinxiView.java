package com.entity.view;

import com.entity.QiugouxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 求购信息
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-02-04 10:50:49
 */
@TableName("qiugouxinxi")
public class QiugouxinxiView  extends QiugouxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public QiugouxinxiView(){
	}
 
 	public QiugouxinxiView(QiugouxinxiEntity qiugouxinxiEntity){
 	try {
			BeanUtils.copyProperties(this, qiugouxinxiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
