import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import payList from '../pages/pay'

import xueshengList from '../pages/xuesheng/list'
import xueshengDetail from '../pages/xuesheng/detail'
import xueshengAdd from '../pages/xuesheng/add'
import kechengleibieList from '../pages/kechengleibie/list'
import kechengleibieDetail from '../pages/kechengleibie/detail'
import kechengleibieAdd from '../pages/kechengleibie/add'
import kechengxinxiList from '../pages/kechengxinxi/list'
import kechengxinxiDetail from '../pages/kechengxinxi/detail'
import kechengxinxiAdd from '../pages/kechengxinxi/add'
import xuankejiluList from '../pages/xuankejilu/list'
import xuankejiluDetail from '../pages/xuankejilu/detail'
import xuankejiluAdd from '../pages/xuankejilu/add'
import jiaocaifenleiList from '../pages/jiaocaifenlei/list'
import jiaocaifenleiDetail from '../pages/jiaocaifenlei/detail'
import jiaocaifenleiAdd from '../pages/jiaocaifenlei/add'
import jiaocaixinxiList from '../pages/jiaocaixinxi/list'
import jiaocaixinxiDetail from '../pages/jiaocaixinxi/detail'
import jiaocaixinxiAdd from '../pages/jiaocaixinxi/add'
import jiaocaigoumaiList from '../pages/jiaocaigoumai/list'
import jiaocaigoumaiDetail from '../pages/jiaocaigoumai/detail'
import jiaocaigoumaiAdd from '../pages/jiaocaigoumai/add'
import jiaocaiduijieList from '../pages/jiaocaiduijie/list'
import jiaocaiduijieDetail from '../pages/jiaocaiduijie/detail'
import jiaocaiduijieAdd from '../pages/jiaocaiduijie/add'
import duijiewanchengList from '../pages/duijiewancheng/list'
import duijiewanchengDetail from '../pages/duijiewancheng/detail'
import duijiewanchengAdd from '../pages/duijiewancheng/add'
import qiugouxinxiList from '../pages/qiugouxinxi/list'
import qiugouxinxiDetail from '../pages/qiugouxinxi/detail'
import qiugouxinxiAdd from '../pages/qiugouxinxi/add'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import chatmessageList from '../pages/chatmessage/list'
import chatmessageDetail from '../pages/chatmessage/detail'
import chatmessageAdd from '../pages/chatmessage/add'
import friendList from '../pages/friend/list'
import friendDetail from '../pages/friend/detail'
import friendAdd from '../pages/friend/add'
import discusskechengxinxiList from '../pages/discusskechengxinxi/list'
import discusskechengxinxiDetail from '../pages/discusskechengxinxi/detail'
import discusskechengxinxiAdd from '../pages/discusskechengxinxi/add'
import discussjiaocaixinxiList from '../pages/discussjiaocaixinxi/list'
import discussjiaocaixinxiDetail from '../pages/discussjiaocaixinxi/detail'
import discussjiaocaixinxiAdd from '../pages/discussjiaocaixinxi/add'
import discussqiugouxinxiList from '../pages/discussqiugouxinxi/list'
import discussqiugouxinxiDetail from '../pages/discussqiugouxinxi/detail'
import discussqiugouxinxiAdd from '../pages/discussqiugouxinxi/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'xuesheng',
					component: xueshengList
				},
				{
					path: 'xueshengDetail',
					component: xueshengDetail
				},
				{
					path: 'xueshengAdd',
					component: xueshengAdd
				},
				{
					path: 'kechengleibie',
					component: kechengleibieList
				},
				{
					path: 'kechengleibieDetail',
					component: kechengleibieDetail
				},
				{
					path: 'kechengleibieAdd',
					component: kechengleibieAdd
				},
				{
					path: 'kechengxinxi',
					component: kechengxinxiList
				},
				{
					path: 'kechengxinxiDetail',
					component: kechengxinxiDetail
				},
				{
					path: 'kechengxinxiAdd',
					component: kechengxinxiAdd
				},
				{
					path: 'xuankejilu',
					component: xuankejiluList
				},
				{
					path: 'xuankejiluDetail',
					component: xuankejiluDetail
				},
				{
					path: 'xuankejiluAdd',
					component: xuankejiluAdd
				},
				{
					path: 'jiaocaifenlei',
					component: jiaocaifenleiList
				},
				{
					path: 'jiaocaifenleiDetail',
					component: jiaocaifenleiDetail
				},
				{
					path: 'jiaocaifenleiAdd',
					component: jiaocaifenleiAdd
				},
				{
					path: 'jiaocaixinxi',
					component: jiaocaixinxiList
				},
				{
					path: 'jiaocaixinxiDetail',
					component: jiaocaixinxiDetail
				},
				{
					path: 'jiaocaixinxiAdd',
					component: jiaocaixinxiAdd
				},
				{
					path: 'jiaocaigoumai',
					component: jiaocaigoumaiList
				},
				{
					path: 'jiaocaigoumaiDetail',
					component: jiaocaigoumaiDetail
				},
				{
					path: 'jiaocaigoumaiAdd',
					component: jiaocaigoumaiAdd
				},
				{
					path: 'jiaocaiduijie',
					component: jiaocaiduijieList
				},
				{
					path: 'jiaocaiduijieDetail',
					component: jiaocaiduijieDetail
				},
				{
					path: 'jiaocaiduijieAdd',
					component: jiaocaiduijieAdd
				},
				{
					path: 'duijiewancheng',
					component: duijiewanchengList
				},
				{
					path: 'duijiewanchengDetail',
					component: duijiewanchengDetail
				},
				{
					path: 'duijiewanchengAdd',
					component: duijiewanchengAdd
				},
				{
					path: 'qiugouxinxi',
					component: qiugouxinxiList
				},
				{
					path: 'qiugouxinxiDetail',
					component: qiugouxinxiDetail
				},
				{
					path: 'qiugouxinxiAdd',
					component: qiugouxinxiAdd
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'chatmessage',
					component: chatmessageList
				},
				{
					path: 'chatmessageDetail',
					component: chatmessageDetail
				},
				{
					path: 'chatmessageAdd',
					component: chatmessageAdd
				},
				{
					path: 'friend',
					component: friendList
				},
				{
					path: 'friendDetail',
					component: friendDetail
				},
				{
					path: 'friendAdd',
					component: friendAdd
				},
				{
					path: 'discusskechengxinxi',
					component: discusskechengxinxiList
				},
				{
					path: 'discusskechengxinxiDetail',
					component: discusskechengxinxiDetail
				},
				{
					path: 'discusskechengxinxiAdd',
					component: discusskechengxinxiAdd
				},
				{
					path: 'discussjiaocaixinxi',
					component: discussjiaocaixinxiList
				},
				{
					path: 'discussjiaocaixinxiDetail',
					component: discussjiaocaixinxiDetail
				},
				{
					path: 'discussjiaocaixinxiAdd',
					component: discussjiaocaixinxiAdd
				},
				{
					path: 'discussqiugouxinxi',
					component: discussqiugouxinxiList
				},
				{
					path: 'discussqiugouxinxiDetail',
					component: discussqiugouxinxiDetail
				},
				{
					path: 'discussqiugouxinxiAdd',
					component: discussqiugouxinxiAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
