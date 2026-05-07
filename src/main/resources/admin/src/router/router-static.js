	import Vue from 'vue';
//配置路由
	import VueRouter from 'vue-router'
	Vue.use(VueRouter);
//1.创建组件
	import Index from '@/views/index'
	import Home from '@/views/home'
	import Login from '@/views/login'
	import NotFound from '@/views/404'
	import UpdatePassword from '@/views/update-password'
	import pay from '@/views/pay'
	import register from '@/views/register'
	import center from '@/views/center'
	import xuesheng from '@/views/modules/xuesheng/list'
	import kechengleibie from '@/views/modules/kechengleibie/list'
	import kechengxinxi from '@/views/modules/kechengxinxi/list'
	import xuankejilu from '@/views/modules/xuankejilu/list'
	import jiaocaifenlei from '@/views/modules/jiaocaifenlei/list'
	import jiaocaixinxi from '@/views/modules/jiaocaixinxi/list'
	import jiaocaigoumai from '@/views/modules/jiaocaigoumai/list'
	import jiaocaiduijie from '@/views/modules/jiaocaiduijie/list'
	import duijiewancheng from '@/views/modules/duijiewancheng/list'
	import qiugouxinxi from '@/views/modules/qiugouxinxi/list'
	import news from '@/views/modules/news/list'
	import chatmessage from '@/views/modules/chatmessage/list'
	import friend from '@/views/modules/friend/list'
	import users from '@/views/modules/users/list'
	import discusskechengxinxi from '@/views/modules/discusskechengxinxi/list'
	import discussjiaocaixinxi from '@/views/modules/discussjiaocaixinxi/list'
	import discussqiugouxinxi from '@/views/modules/discussqiugouxinxi/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/xuesheng',
		name: '学生',
		component: xuesheng
	}
	,{
		path: '/kechengleibie',
		name: '课程类别',
		component: kechengleibie
	}
	,{
		path: '/kechengxinxi',
		name: '课程信息',
		component: kechengxinxi
	}
	,{
		path: '/xuankejilu',
		name: '选课记录',
		component: xuankejilu
	}
	,{
		path: '/jiaocaifenlei',
		name: '教材分类',
		component: jiaocaifenlei
	}
	,{
		path: '/jiaocaixinxi',
		name: '教材信息',
		component: jiaocaixinxi
	}
	,{
		path: '/jiaocaigoumai',
		name: '教材购买',
		component: jiaocaigoumai
	}
	,{
		path: '/jiaocaiduijie',
		name: '教材对接',
		component: jiaocaiduijie
	}
	,{
		path: '/duijiewancheng',
		name: '对接完成',
		component: duijiewancheng
	}
	,{
		path: '/qiugouxinxi',
		name: '求购信息',
		component: qiugouxinxi
	}
	,{
		path: '/news',
		name: '平台公告',
		component: news
	}
	,{
		path: '/chatmessage',
		name: '消息表',
		component: chatmessage
	}
	,{
		path: '/friend',
		name: '好友表',
		component: friend
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/discusskechengxinxi',
		name: '课程信息评论',
		component: discusskechengxinxi
	}
	,{
		path: '/discussjiaocaixinxi',
		name: '教材信息评论',
		component: discussjiaocaixinxi
	}
	,{
		path: '/discussqiugouxinxi',
		name: '求购信息评论',
		component: discussqiugouxinxi
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
