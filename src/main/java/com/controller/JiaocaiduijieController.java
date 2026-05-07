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

import com.entity.JiaocaiduijieEntity;
import com.entity.view.JiaocaiduijieView;

import com.service.JiaocaiduijieService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 教材对接
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-04 10:50:48
 */
@RestController
@RequestMapping("/jiaocaiduijie")
public class JiaocaiduijieController {
    @Autowired
    private JiaocaiduijieService jiaocaiduijieService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiaocaiduijieEntity jiaocaiduijie,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JiaocaiduijieEntity> ew = new EntityWrapper<JiaocaiduijieEntity>();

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
		PageUtils page = jiaocaiduijieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaocaiduijie), params), params));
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
    public R list(@RequestParam Map<String, Object> params,JiaocaiduijieEntity jiaocaiduijie,
                @RequestParam(required = false) Double shuliangstart,
                @RequestParam(required = false) Double shuliangend,
                @RequestParam(required = false) Double jiagestart,
                @RequestParam(required = false) Double jiageend,
                @RequestParam(required = false) Double zongfeiyongstart,
                @RequestParam(required = false) Double zongfeiyongend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date duijieshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date duijieshijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JiaocaiduijieEntity> ew = new EntityWrapper<JiaocaiduijieEntity>();
        if(shuliangstart!=null) ew.ge("shuliang", shuliangstart);
        if(shuliangend!=null) ew.le("shuliang", shuliangend);
        if(jiagestart!=null) ew.ge("jiage", jiagestart);
        if(jiageend!=null) ew.le("jiage", jiageend);
        if(zongfeiyongstart!=null) ew.ge("zongfeiyong", zongfeiyongstart);
        if(zongfeiyongend!=null) ew.le("zongfeiyong", zongfeiyongend);
        if(duijieshijianstart!=null) ew.ge("duijieshijian", duijieshijianstart);
        if(duijieshijianend!=null) ew.le("duijieshijian", duijieshijianend);

        //查询结果
		PageUtils page = jiaocaiduijieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaocaiduijie), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiaocaiduijieEntity jiaocaiduijie){
       	EntityWrapper<JiaocaiduijieEntity> ew = new EntityWrapper<JiaocaiduijieEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiaocaiduijie, "jiaocaiduijie"));
        return R.ok().put("data", jiaocaiduijieService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiaocaiduijieEntity jiaocaiduijie){
        EntityWrapper< JiaocaiduijieEntity> ew = new EntityWrapper< JiaocaiduijieEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiaocaiduijie, "jiaocaiduijie"));
		JiaocaiduijieView jiaocaiduijieView =  jiaocaiduijieService.selectView(ew);
		return R.ok("查询教材对接成功").put("data", jiaocaiduijieView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiaocaiduijieEntity jiaocaiduijie = jiaocaiduijieService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiaocaiduijie,deSens);
        return R.ok().put("data", jiaocaiduijie);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiaocaiduijieEntity jiaocaiduijie = jiaocaiduijieService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiaocaiduijie,deSens);
        return R.ok().put("data", jiaocaiduijie);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JiaocaiduijieEntity jiaocaiduijie, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiaocaiduijie);
        jiaocaiduijieService.insert(jiaocaiduijie);
        return R.ok().put("data",jiaocaiduijie.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JiaocaiduijieEntity jiaocaiduijie, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiaocaiduijie);
        jiaocaiduijieService.insert(jiaocaiduijie);
        return R.ok().put("data",jiaocaiduijie.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JiaocaiduijieEntity jiaocaiduijie, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiaocaiduijie);
        //全部更新
        jiaocaiduijieService.updateById(jiaocaiduijie);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jiaocaiduijieService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
