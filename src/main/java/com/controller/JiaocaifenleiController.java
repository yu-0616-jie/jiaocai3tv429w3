package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.JiaocaifenleiEntity;
import com.entity.view.JiaocaifenleiView;

import com.service.JiaocaifenleiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 教材分类
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
@RestController
@RequestMapping("/jiaocaifenlei")
public class JiaocaifenleiController {
    @Autowired
    private JiaocaifenleiService jiaocaifenleiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiaocaifenleiEntity jiaocaifenlei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JiaocaifenleiEntity> ew = new EntityWrapper<JiaocaifenleiEntity>();


        //查询结果
		PageUtils page = jiaocaifenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaocaifenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JiaocaifenleiEntity jiaocaifenlei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JiaocaifenleiEntity> ew = new EntityWrapper<JiaocaifenleiEntity>();

        //查询结果
		PageUtils page = jiaocaifenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaocaifenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiaocaifenleiEntity jiaocaifenlei){
       	EntityWrapper<JiaocaifenleiEntity> ew = new EntityWrapper<JiaocaifenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiaocaifenlei, "jiaocaifenlei"));
        return R.ok().put("data", jiaocaifenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiaocaifenleiEntity jiaocaifenlei){
        EntityWrapper< JiaocaifenleiEntity> ew = new EntityWrapper< JiaocaifenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiaocaifenlei, "jiaocaifenlei"));
		JiaocaifenleiView jiaocaifenleiView =  jiaocaifenleiService.selectView(ew);
		return R.ok("查询教材分类成功").put("data", jiaocaifenleiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiaocaifenleiEntity jiaocaifenlei = jiaocaifenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiaocaifenlei,deSens);
        return R.ok().put("data", jiaocaifenlei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiaocaifenleiEntity jiaocaifenlei = jiaocaifenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiaocaifenlei,deSens);
        return R.ok().put("data", jiaocaifenlei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JiaocaifenleiEntity jiaocaifenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(jiaocaifenleiService.selectCount(new EntityWrapper<JiaocaifenleiEntity>().eq("jiaocaifenlei", jiaocaifenlei.getJiaocaifenlei()))>0) {
            return R.error("教材分类已存在");
        }
        //ValidatorUtils.validateEntity(jiaocaifenlei);
        jiaocaifenleiService.insert(jiaocaifenlei);
        return R.ok().put("data",jiaocaifenlei.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JiaocaifenleiEntity jiaocaifenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(jiaocaifenleiService.selectCount(new EntityWrapper<JiaocaifenleiEntity>().eq("jiaocaifenlei", jiaocaifenlei.getJiaocaifenlei()))>0) {
            return R.error("教材分类已存在");
        }
        //ValidatorUtils.validateEntity(jiaocaifenlei);
        jiaocaifenleiService.insert(jiaocaifenlei);
        return R.ok().put("data",jiaocaifenlei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JiaocaifenleiEntity jiaocaifenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiaocaifenlei);
        //验证字段唯一性，否则返回错误信息
        if(jiaocaifenleiService.selectCount(new EntityWrapper<JiaocaifenleiEntity>().ne("id", jiaocaifenlei.getId()).eq("jiaocaifenlei", jiaocaifenlei.getJiaocaifenlei()))>0) {
            return R.error("教材分类已存在");
        }
        //全部更新
        jiaocaifenleiService.updateById(jiaocaifenlei);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jiaocaifenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
