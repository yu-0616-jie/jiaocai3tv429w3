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
import com.utils.UserBasedCollaborativeFiltering;

import com.entity.QiugouxinxiEntity;
import com.entity.view.QiugouxinxiView;

import com.service.QiugouxinxiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 求购信息
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-04 10:50:49
 */
@RestController
@RequestMapping("/qiugouxinxi")
public class QiugouxinxiController {
    @Autowired
    private QiugouxinxiService qiugouxinxiService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QiugouxinxiEntity qiugouxinxi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			qiugouxinxi.setXueshengxuehao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<QiugouxinxiEntity> ew = new EntityWrapper<QiugouxinxiEntity>();


        //查询结果
		PageUtils page = qiugouxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiugouxinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,QiugouxinxiEntity qiugouxinxi,
                @RequestParam(required = false) Double qiwangjiagestart,
                @RequestParam(required = false) Double qiwangjiageend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianend,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimeend,
                @RequestParam(required = false) Double clicknumstart,
                @RequestParam(required = false) Double clicknumend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QiugouxinxiEntity> ew = new EntityWrapper<QiugouxinxiEntity>();
        if(qiwangjiagestart!=null) ew.ge("qiwangjiage", qiwangjiagestart);
        if(qiwangjiageend!=null) ew.le("qiwangjiage", qiwangjiageend);
        if(fabushijianstart!=null) ew.ge("fabushijian", fabushijianstart);
        if(fabushijianend!=null) ew.le("fabushijian", fabushijianend);
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(clicktimestart!=null) ew.ge("clicktime", clicktimestart);
        if(clicktimeend!=null) ew.le("clicktime", clicktimeend);
        if(clicknumstart!=null) ew.ge("clicknum", clicknumstart);
        if(clicknumend!=null) ew.le("clicknum", clicknumend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = qiugouxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiugouxinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QiugouxinxiEntity qiugouxinxi){
       	EntityWrapper<QiugouxinxiEntity> ew = new EntityWrapper<QiugouxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( qiugouxinxi, "qiugouxinxi"));
        return R.ok().put("data", qiugouxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QiugouxinxiEntity qiugouxinxi){
        EntityWrapper< QiugouxinxiEntity> ew = new EntityWrapper< QiugouxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( qiugouxinxi, "qiugouxinxi"));
		QiugouxinxiView qiugouxinxiView =  qiugouxinxiService.selectView(ew);
		return R.ok("查询求购信息成功").put("data", qiugouxinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QiugouxinxiEntity qiugouxinxi = qiugouxinxiService.selectById(id);
        if(null==qiugouxinxi.getClicknum()){
            qiugouxinxi.setClicknum(0);
        }
		qiugouxinxi.setClicknum(qiugouxinxi.getClicknum()+1);
		qiugouxinxiService.updateById(qiugouxinxi);
        qiugouxinxi = qiugouxinxiService.selectView(new EntityWrapper<QiugouxinxiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(qiugouxinxi,deSens);
        return R.ok().put("data", qiugouxinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QiugouxinxiEntity qiugouxinxi = qiugouxinxiService.selectById(id);
        if(null==qiugouxinxi.getClicknum()){
            qiugouxinxi.setClicknum(0);
        }
		qiugouxinxi.setClicknum(qiugouxinxi.getClicknum()+1);
		qiugouxinxiService.updateById(qiugouxinxi);
        qiugouxinxi = qiugouxinxiService.selectView(new EntityWrapper<QiugouxinxiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(qiugouxinxi,deSens);
        return R.ok().put("data", qiugouxinxi);
    }



    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        QiugouxinxiEntity qiugouxinxi = qiugouxinxiService.selectById(id);
        if(type.equals("1")) {
        	qiugouxinxi.setThumbsupnum(qiugouxinxi.getThumbsupnum()+1);
        } else {
        	qiugouxinxi.setCrazilynum(qiugouxinxi.getCrazilynum()+1);
        }
        qiugouxinxiService.updateById(qiugouxinxi);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody QiugouxinxiEntity qiugouxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiugouxinxi);
        qiugouxinxiService.insert(qiugouxinxi);
        return R.ok().put("data",qiugouxinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody QiugouxinxiEntity qiugouxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiugouxinxi);
        qiugouxinxiService.insert(qiugouxinxi);
        return R.ok().put("data",qiugouxinxi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody QiugouxinxiEntity qiugouxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiugouxinxi);
        //全部更新
        qiugouxinxiService.updateById(qiugouxinxi);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<QiugouxinxiEntity> list = new ArrayList<QiugouxinxiEntity>();
        for(Long id : ids) {
            QiugouxinxiEntity qiugouxinxi = qiugouxinxiService.selectById(id);
            qiugouxinxi.setSfsh(sfsh);
            qiugouxinxi.setShhf(shhf);
            list.add(qiugouxinxi);
        }
        qiugouxinxiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        qiugouxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,QiugouxinxiEntity qiugouxinxi, HttpServletRequest request,String pre){
        EntityWrapper<QiugouxinxiEntity> ew = new EntityWrapper<QiugouxinxiEntity>();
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
		params.put("sort", "clicknum");
        params.put("order", "desc");

		PageUtils page = qiugouxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiugouxinxi), params), params));
        return R.ok().put("data", page);
    }



    /**
     * 协同算法（基于用户的协同算法：购买、收藏、关注）
     */
    @RequestMapping("/autoSort2")
    public R autoSort2(@RequestParam Map<String, Object> params,QiugouxinxiEntity qiugouxinxi, HttpServletRequest request){
        String userId = request.getSession().getAttribute("userId").toString();
        Integer limit = params.get("limit") == null ? 10 : Integer.parseInt(params.get("limit").toString());
        // 创建协同过滤对象
        UserBasedCollaborativeFiltering filter = new UserBasedCollaborativeFiltering();
        //用户行为数据
        List<UserBasedCollaborativeFiltering.UserBehavior> userBehaviors = new ArrayList<>();
        // 查询收藏/关注数据
        userBehaviors.addAll(storeupService.selectList(new EntityWrapper<StoreupEntity>().eq("type", 1 ).eq("tablename", "qiugouxinxi")).stream().map(storeup -> {
            return new UserBasedCollaborativeFiltering.UserBehavior(storeup.getUserid().toString(), storeup.getRefid().toString());
        }).collect(Collectors.toList()));
        // 查询点赞数据
        userBehaviors.addAll(storeupService.selectList(new EntityWrapper<StoreupEntity>().eq("type", 21).eq("tablename", "qiugouxinxi")).stream().map(storeup -> {
            return new UserBasedCollaborativeFiltering.UserBehavior(storeup.getUserid().toString(), storeup.getRefid().toString());
        }).collect(Collectors.toList()));
        // 根据物品推荐用户
        List<String> recommendations = filter.recommendItems(userBehaviors, userId, limit, true );

        // 输出推荐结果
        System.out.println("Recommendations for " + userId + ":");
        for (String item : recommendations) {
            System.out.println(item);
        }

        EntityWrapper<QiugouxinxiEntity> ew = new EntityWrapper<QiugouxinxiEntity>();
                                                                                if(recommendations!=null && recommendations.size()>0 && recommendations.size()>0) {
            ew.in("id", recommendations);
            ew.last("order by FIELD(id, "+String.join(",", recommendations)+")");
        }
        // 根据协同结果查询结果并返回
        PageUtils page = qiugouxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiugouxinxi), params), params));
        List<QiugouxinxiEntity> pageList = (List<QiugouxinxiEntity>)page.getList();
        if(recommendations!=null && recommendations.size()>0 && pageList.size()<limit) {
            int toAddNum = limit-pageList.size();
            ew = new EntityWrapper<QiugouxinxiEntity>();
            ew.notIn("id", recommendations);
            ew.orderBy("id", false);
            ew.last("limit "+toAddNum);
            pageList.addAll(qiugouxinxiService.selectList(ew));
        } else if(pageList.size()>limit) {
            pageList = pageList.subList(0, limit);
        }
        page.setList(pageList);

        return R.ok().put("data", page);
    }






}
