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

import com.entity.DiscussqiugouxinxiEntity;
import com.entity.view.DiscussqiugouxinxiView;

import com.service.DiscussqiugouxinxiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 求购信息评论
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-04 10:50:50
 */
@RestController
@RequestMapping("/discussqiugouxinxi")
public class DiscussqiugouxinxiController {
    @Autowired
    private DiscussqiugouxinxiService discussqiugouxinxiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussqiugouxinxiEntity discussqiugouxinxi,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DiscussqiugouxinxiEntity> ew = new EntityWrapper<DiscussqiugouxinxiEntity>();


        //查询结果
		PageUtils page = discussqiugouxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussqiugouxinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DiscussqiugouxinxiEntity discussqiugouxinxi,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double istopstart,
                @RequestParam(required = false) Double istopend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DiscussqiugouxinxiEntity> ew = new EntityWrapper<DiscussqiugouxinxiEntity>();
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(istopstart!=null) ew.ge("istop", istopstart);
        if(istopend!=null) ew.le("istop", istopend);

        //查询结果
		PageUtils page = discussqiugouxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussqiugouxinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussqiugouxinxiEntity discussqiugouxinxi){
       	EntityWrapper<DiscussqiugouxinxiEntity> ew = new EntityWrapper<DiscussqiugouxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussqiugouxinxi, "discussqiugouxinxi"));
        return R.ok().put("data", discussqiugouxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussqiugouxinxiEntity discussqiugouxinxi){
        EntityWrapper< DiscussqiugouxinxiEntity> ew = new EntityWrapper< DiscussqiugouxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussqiugouxinxi, "discussqiugouxinxi"));
		DiscussqiugouxinxiView discussqiugouxinxiView =  discussqiugouxinxiService.selectView(ew);
		return R.ok("查询求购信息评论成功").put("data", discussqiugouxinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussqiugouxinxiEntity discussqiugouxinxi = discussqiugouxinxiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussqiugouxinxi,deSens);
        return R.ok().put("data", discussqiugouxinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussqiugouxinxiEntity discussqiugouxinxi = discussqiugouxinxiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussqiugouxinxi,deSens);
        return R.ok().put("data", discussqiugouxinxi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussqiugouxinxiEntity discussqiugouxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussqiugouxinxi);
        discussqiugouxinxiService.insert(discussqiugouxinxi);
        return R.ok().put("data",discussqiugouxinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussqiugouxinxiEntity discussqiugouxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussqiugouxinxi);
        discussqiugouxinxiService.insert(discussqiugouxinxi);
        return R.ok().put("data",discussqiugouxinxi.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussqiugouxinxiEntity discussqiugouxinxi = discussqiugouxinxiService.selectOne(new EntityWrapper<DiscussqiugouxinxiEntity>().eq("", username));
        return R.ok().put("data", discussqiugouxinxi);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussqiugouxinxiEntity discussqiugouxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussqiugouxinxi);
        //全部更新
        discussqiugouxinxiService.updateById(discussqiugouxinxi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussqiugouxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussqiugouxinxiEntity discussqiugouxinxi, HttpServletRequest request,String pre){
        EntityWrapper<DiscussqiugouxinxiEntity> ew = new EntityWrapper<DiscussqiugouxinxiEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = discussqiugouxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussqiugouxinxi), params), params));
        return R.ok().put("data", page);
    }









}
