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

import com.entity.JiaocaigoumaiEntity;
import com.entity.view.JiaocaigoumaiView;

import com.service.JiaocaigoumaiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 教材购买
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
@RestController
@RequestMapping("/jiaocaigoumai")
public class JiaocaigoumaiController {
    @Autowired
    private JiaocaigoumaiService jiaocaigoumaiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiaocaigoumaiEntity jiaocaigoumai,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date goumaishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date goumaishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JiaocaigoumaiEntity> ew = new EntityWrapper<JiaocaigoumaiEntity>();
        if(goumaishijianstart!=null) ew.ge("goumaishijian", goumaishijianstart);
        if(goumaishijianend!=null) ew.le("goumaishijian", goumaishijianend);

        String tableName = request.getSession().getAttribute("tableName").toString();
        ew.andNew();
        if(tableName.equals("xuesheng")) {
            ew.eq("xueshengxuehao", (String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("xuesheng")) {
            ew.or();
            ew.eq("duijiexuehao", (String)request.getSession().getAttribute("username"));
        }
        ew.andNew("1=1");

        //查询结果
		PageUtils page = jiaocaigoumaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaocaigoumai), params), params));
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
    public R list(@RequestParam Map<String, Object> params,JiaocaigoumaiEntity jiaocaigoumai,
                @RequestParam(required = false) Double shuliangstart,
                @RequestParam(required = false) Double shuliangend,
                @RequestParam(required = false) Double jiagestart,
                @RequestParam(required = false) Double jiageend,
                @RequestParam(required = false) Double zongfeiyongstart,
                @RequestParam(required = false) Double zongfeiyongend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date goumaishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date goumaishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JiaocaigoumaiEntity> ew = new EntityWrapper<JiaocaigoumaiEntity>();
        if(shuliangstart!=null) ew.ge("shuliang", shuliangstart);
        if(shuliangend!=null) ew.le("shuliang", shuliangend);
        if(jiagestart!=null) ew.ge("jiage", jiagestart);
        if(jiageend!=null) ew.le("jiage", jiageend);
        if(zongfeiyongstart!=null) ew.ge("zongfeiyong", zongfeiyongstart);
        if(zongfeiyongend!=null) ew.le("zongfeiyong", zongfeiyongend);
        if(goumaishijianstart!=null) ew.ge("goumaishijian", goumaishijianstart);
        if(goumaishijianend!=null) ew.le("goumaishijian", goumaishijianend);

        //查询结果
		PageUtils page = jiaocaigoumaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaocaigoumai), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiaocaigoumaiEntity jiaocaigoumai){
       	EntityWrapper<JiaocaigoumaiEntity> ew = new EntityWrapper<JiaocaigoumaiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiaocaigoumai, "jiaocaigoumai"));
        return R.ok().put("data", jiaocaigoumaiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiaocaigoumaiEntity jiaocaigoumai){
        EntityWrapper< JiaocaigoumaiEntity> ew = new EntityWrapper< JiaocaigoumaiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiaocaigoumai, "jiaocaigoumai"));
		JiaocaigoumaiView jiaocaigoumaiView =  jiaocaigoumaiService.selectView(ew);
		return R.ok("查询教材购买成功").put("data", jiaocaigoumaiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiaocaigoumaiEntity jiaocaigoumai = jiaocaigoumaiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiaocaigoumai,deSens);
        return R.ok().put("data", jiaocaigoumai);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiaocaigoumaiEntity jiaocaigoumai = jiaocaigoumaiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiaocaigoumai,deSens);
        return R.ok().put("data", jiaocaigoumai);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JiaocaigoumaiEntity jiaocaigoumai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiaocaigoumai);
        jiaocaigoumaiService.insert(jiaocaigoumai);
        return R.ok().put("data",jiaocaigoumai.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JiaocaigoumaiEntity jiaocaigoumai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiaocaigoumai);
        jiaocaigoumaiService.insert(jiaocaigoumai);
        return R.ok().put("data",jiaocaigoumai.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JiaocaigoumaiEntity jiaocaigoumai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiaocaigoumai);
        //全部更新
        jiaocaigoumaiService.updateById(jiaocaigoumai);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jiaocaigoumaiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
