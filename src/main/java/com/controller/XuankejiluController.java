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

import com.entity.XuankejiluEntity;
import com.entity.view.XuankejiluView;

import com.service.XuankejiluService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 选课记录
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
@RestController
@RequestMapping("/xuankejilu")
public class XuankejiluController {
    @Autowired
    private XuankejiluService xuankejiluService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XuankejiluEntity xuankejilu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			xuankejilu.setXueshengxuehao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<XuankejiluEntity> ew = new EntityWrapper<XuankejiluEntity>();


        //查询结果
		PageUtils page = xuankejiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuankejilu), params), params));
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
    public R list(@RequestParam Map<String, Object> params,XuankejiluEntity xuankejilu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xuankeshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xuankeshijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XuankejiluEntity> ew = new EntityWrapper<XuankejiluEntity>();
        if(xuankeshijianstart!=null) ew.ge("xuankeshijian", xuankeshijianstart);
        if(xuankeshijianend!=null) ew.le("xuankeshijian", xuankeshijianend);

        //查询结果
		PageUtils page = xuankejiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuankejilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XuankejiluEntity xuankejilu){
       	EntityWrapper<XuankejiluEntity> ew = new EntityWrapper<XuankejiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xuankejilu, "xuankejilu"));
        return R.ok().put("data", xuankejiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XuankejiluEntity xuankejilu){
        EntityWrapper< XuankejiluEntity> ew = new EntityWrapper< XuankejiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xuankejilu, "xuankejilu"));
		XuankejiluView xuankejiluView =  xuankejiluService.selectView(ew);
		return R.ok("查询选课记录成功").put("data", xuankejiluView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XuankejiluEntity xuankejilu = xuankejiluService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xuankejilu,deSens);
        return R.ok().put("data", xuankejilu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XuankejiluEntity xuankejilu = xuankejiluService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xuankejilu,deSens);
        return R.ok().put("data", xuankejilu);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody XuankejiluEntity xuankejilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuankejilu);
        xuankejiluService.insert(xuankejilu);
        return R.ok().put("data",xuankejilu.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody XuankejiluEntity xuankejilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuankejilu);
        xuankejiluService.insert(xuankejilu);
        return R.ok().put("data",xuankejilu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody XuankejiluEntity xuankejilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuankejilu);
        //全部更新
        xuankejiluService.updateById(xuankejilu);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        xuankejiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
