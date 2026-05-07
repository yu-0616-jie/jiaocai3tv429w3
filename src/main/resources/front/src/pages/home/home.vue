<template>
	<div class="home-preview">




		<!-- 新闻资讯 -->
		<div id="animate_newsnews" class="news animate__animated">
			<div class="news_title_box">
				<span class="news_title">平台公告</span>
				<span class="news_subhead">{{'news'.toUpperCase()}}</span>
			</div>
			<div class="list list28 index-pv1">
				<div class="news-body-left">
					<div class="list-item" v-for="(item,index) in newsList" :key="index" v-if="index>0&&index<=Number(4)" @click="toDetail('newsDetail', item)">
						<div class="time-item">
							<div class="day">{{item.addtime.split(' ')[0].split('-')[2]}}</div>
							<div class="month">{{item.addtime.split(' ')[0].split('-')[0]}}-{{item.addtime.split(' ')[0].split('-')[1]}}</div>
						</div>
						<div class="infoBox">
							<div class="desc">{{item.introduction}}</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{item.name}}</span>
							</div>
						</div>
					</div>
				</div>
				<div class="news-body-right">
					<div class="news-hot-div" @click="toDetail('newsDetail', newsList[0])" v-if="newsList.length">
						<div class="news-hot-left">
							<div class="name">{{newsList[0].title}}</div>
							<div class="time-item">{{newsList[0].addtime.split(' ')[0]}}</div>
							<div class="desc">{{newsList[0].introduction}}</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{newsList[0].name}}</span>
							</div>
						</div>
						<div class="news-hot-right">
							<img :src="baseUrl + (newsList[0].picture?newsList[0].picture.split(',')[0]:'')">
						</div>
					</div>
					<div class="list-body">
						<div class="list-item" v-for="(item,index) in newsList" :key="index" v-if="index>Number(4)" @click="toDetail('newsDetail', item)">
							<div class="time-item">
								<div class="day">{{item.addtime.split(' ')[0].split('-')[2]}}</div>
								<div class="month">{{item.addtime.split(' ')[0].split('-')[0]}}-{{item.addtime.split(' ')[0].split('-')[1]}}</div>
							</div>
							<div class="infoBox">
								<div class="desc">{{item.introduction}}</div>
								<div class="publisher_item">
									<span class="icon iconfont icon-geren16"></span>
									<span class="label">发布人：</span>
									<span class="text">{{item.name}}</span>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('news')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
		</div>
		<!-- 新闻资讯 -->
		<!-- 商品推荐 -->
		<div id="animate_recommendkechengxinxi" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">课程信息推荐</span>
				<span class="recommend_subhead">{{'kechengxinxi'.toUpperCase()}} RECOMMEND</span>
			</div>
			<!-- 样式八 -->
			<div class="list list8 index-pv1">
				<div class="list-body-left">
					<div v-if="kechengxinxiRecommend.length>0" @click="toDetail('kechengxinxiDetail', kechengxinxiRecommend[0])" class="list-item1 animation-box">
						<img v-if="preHttp(kechengxinxiRecommend[0].kechengtupian)" :src="kechengxinxiRecommend[0].kechengtupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (kechengxinxiRecommend[0].kechengtupian?kechengxinxiRecommend[0].kechengtupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{kechengxinxiRecommend[0].kechengmingcheng}}</div>
							<div class="name">{{kechengxinxiRecommend[0].kechengleibie}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{kechengxinxiRecommend[0].addtime.split(' ')[0]}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{kechengxinxiRecommend[0].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{kechengxinxiRecommend[0].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{kechengxinxiRecommend[0].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="kechengxinxiRecommend.length>1" @click="toDetail('kechengxinxiDetail', kechengxinxiRecommend[1])" class="list-item2 animation-box">
						<img v-if="preHttp(kechengxinxiRecommend[1].kechengtupian)" :src="kechengxinxiRecommend[1].kechengtupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (kechengxinxiRecommend[1].kechengtupian?kechengxinxiRecommend[1].kechengtupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{kechengxinxiRecommend[1].kechengmingcheng}}</div>
							<div class="name">{{kechengxinxiRecommend[1].kechengleibie}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{kechengxinxiRecommend[1].addtime.split(' ')[0]}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{kechengxinxiRecommend[1].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{kechengxinxiRecommend[1].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{kechengxinxiRecommend[1].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="kechengxinxiRecommend.length>2" @click="toDetail('kechengxinxiDetail', kechengxinxiRecommend[2])" class="list-item3 animation-box">
						<img v-if="preHttp(kechengxinxiRecommend[2].kechengtupian)" :src="kechengxinxiRecommend[2].kechengtupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (kechengxinxiRecommend[2].kechengtupian?kechengxinxiRecommend[2].kechengtupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{kechengxinxiRecommend[2].kechengmingcheng}}</div>
							<div class="name">{{kechengxinxiRecommend[2].kechengleibie}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{kechengxinxiRecommend[2].addtime.split(' ')[0]}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{kechengxinxiRecommend[2].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{kechengxinxiRecommend[2].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{kechengxinxiRecommend[2].clicknum}}</span>
							</div>
						</div>
					</div>
				</div>
				<div class="list-body-right">
					<div v-if="kechengxinxiRecommend.length>3" @click="toDetail('kechengxinxiDetail', kechengxinxiRecommend[3])" class="list-item1 animation-box">
						<img v-if="preHttp(kechengxinxiRecommend[3].kechengtupian)" :src="kechengxinxiRecommend[3].kechengtupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl +  (kechengxinxiRecommend[3].kechengtupian?kechengxinxiRecommend[3].kechengtupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{kechengxinxiRecommend[3].kechengmingcheng}}</div>
							<div class="name">{{kechengxinxiRecommend[3].kechengleibie}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{kechengxinxiRecommend[3].addtime.split(' ')[0]}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{kechengxinxiRecommend[3].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{kechengxinxiRecommend[3].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{kechengxinxiRecommend[3].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="kechengxinxiRecommend.length>4" @click="toDetail('kechengxinxiDetail', kechengxinxiRecommend[4])" class="list-item2 animation-box">
						<img v-if="preHttp(kechengxinxiRecommend[4].kechengtupian)" :src="kechengxinxiRecommend[4].kechengtupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (kechengxinxiRecommend[4].kechengtupian?kechengxinxiRecommend[4].kechengtupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{kechengxinxiRecommend[4].kechengmingcheng}}</div>
							<div class="name">{{kechengxinxiRecommend[4].kechengleibie}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{kechengxinxiRecommend[4].addtime.split(' ')[0]}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{kechengxinxiRecommend[4].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{kechengxinxiRecommend[4].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{kechengxinxiRecommend[4].clicknum}}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('kechengxinxi')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 商品推荐 -->
		<!-- 商品推荐 -->
		<div id="animate_recommendjiaocaixinxi" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">教材信息推荐</span>
				<span class="recommend_subhead">{{'jiaocaixinxi'.toUpperCase()}} RECOMMEND</span>
			</div>
			<!-- 样式八 -->
			<div class="list list8 index-pv1">
				<div class="list-body-left">
					<div v-if="jiaocaixinxiRecommend.length>0" @click="toDetail('jiaocaixinxiDetail', jiaocaixinxiRecommend[0])" class="list-item1 animation-box">
						<img v-if="preHttp(jiaocaixinxiRecommend[0].jiaocaitupian)" :src="jiaocaixinxiRecommend[0].jiaocaitupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (jiaocaixinxiRecommend[0].jiaocaitupian?jiaocaixinxiRecommend[0].jiaocaitupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{jiaocaixinxiRecommend[0].jiaocaimingcheng}}</div>
							<div class="name">{{jiaocaixinxiRecommend[0].jiaocaifenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{jiaocaixinxiRecommend[0].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{jiaocaixinxiRecommend[0].xueshengxuehao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{jiaocaixinxiRecommend[0].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{jiaocaixinxiRecommend[0].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{jiaocaixinxiRecommend[0].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="jiaocaixinxiRecommend.length>1" @click="toDetail('jiaocaixinxiDetail', jiaocaixinxiRecommend[1])" class="list-item2 animation-box">
						<img v-if="preHttp(jiaocaixinxiRecommend[1].jiaocaitupian)" :src="jiaocaixinxiRecommend[1].jiaocaitupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (jiaocaixinxiRecommend[1].jiaocaitupian?jiaocaixinxiRecommend[1].jiaocaitupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{jiaocaixinxiRecommend[1].jiaocaimingcheng}}</div>
							<div class="name">{{jiaocaixinxiRecommend[1].jiaocaifenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{jiaocaixinxiRecommend[1].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{jiaocaixinxiRecommend[1].xueshengxuehao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{jiaocaixinxiRecommend[1].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{jiaocaixinxiRecommend[1].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{jiaocaixinxiRecommend[1].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="jiaocaixinxiRecommend.length>2" @click="toDetail('jiaocaixinxiDetail', jiaocaixinxiRecommend[2])" class="list-item3 animation-box">
						<img v-if="preHttp(jiaocaixinxiRecommend[2].jiaocaitupian)" :src="jiaocaixinxiRecommend[2].jiaocaitupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (jiaocaixinxiRecommend[2].jiaocaitupian?jiaocaixinxiRecommend[2].jiaocaitupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{jiaocaixinxiRecommend[2].jiaocaimingcheng}}</div>
							<div class="name">{{jiaocaixinxiRecommend[2].jiaocaifenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{jiaocaixinxiRecommend[2].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{jiaocaixinxiRecommend[2].xueshengxuehao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{jiaocaixinxiRecommend[2].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{jiaocaixinxiRecommend[2].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{jiaocaixinxiRecommend[2].clicknum}}</span>
							</div>
						</div>
					</div>
				</div>
				<div class="list-body-right">
					<div v-if="jiaocaixinxiRecommend.length>3" @click="toDetail('jiaocaixinxiDetail', jiaocaixinxiRecommend[3])" class="list-item1 animation-box">
						<img v-if="preHttp(jiaocaixinxiRecommend[3].jiaocaitupian)" :src="jiaocaixinxiRecommend[3].jiaocaitupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl +  (jiaocaixinxiRecommend[3].jiaocaitupian?jiaocaixinxiRecommend[3].jiaocaitupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{jiaocaixinxiRecommend[3].jiaocaimingcheng}}</div>
							<div class="name">{{jiaocaixinxiRecommend[3].jiaocaifenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{jiaocaixinxiRecommend[3].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{jiaocaixinxiRecommend[3].xueshengxuehao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{jiaocaixinxiRecommend[3].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{jiaocaixinxiRecommend[3].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{jiaocaixinxiRecommend[3].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="jiaocaixinxiRecommend.length>4" @click="toDetail('jiaocaixinxiDetail', jiaocaixinxiRecommend[4])" class="list-item2 animation-box">
						<img v-if="preHttp(jiaocaixinxiRecommend[4].jiaocaitupian)" :src="jiaocaixinxiRecommend[4].jiaocaitupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (jiaocaixinxiRecommend[4].jiaocaitupian?jiaocaixinxiRecommend[4].jiaocaitupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{jiaocaixinxiRecommend[4].jiaocaimingcheng}}</div>
							<div class="name">{{jiaocaixinxiRecommend[4].jiaocaifenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{jiaocaixinxiRecommend[4].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{jiaocaixinxiRecommend[4].xueshengxuehao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{jiaocaixinxiRecommend[4].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{jiaocaixinxiRecommend[4].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{jiaocaixinxiRecommend[4].clicknum}}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('jiaocaixinxi')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 商品推荐 -->
		<!-- 商品推荐 -->
		<div id="animate_recommendqiugouxinxi" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">求购信息推荐</span>
				<span class="recommend_subhead">{{'qiugouxinxi'.toUpperCase()}} RECOMMEND</span>
			</div>
			<!-- 样式八 -->
			<div class="list list8 index-pv1">
				<div class="list-body-left">
					<div v-if="qiugouxinxiRecommend.length>0" @click="toDetail('qiugouxinxiDetail', qiugouxinxiRecommend[0])" class="list-item1 animation-box">
						<img v-if="preHttp(qiugouxinxiRecommend[0].jiaocaitupian)" :src="qiugouxinxiRecommend[0].jiaocaitupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (qiugouxinxiRecommend[0].jiaocaitupian?qiugouxinxiRecommend[0].jiaocaitupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{qiugouxinxiRecommend[0].jiaocaimingcheng}}</div>
							<div class="name">{{qiugouxinxiRecommend[0].jiaocaifenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{qiugouxinxiRecommend[0].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{qiugouxinxiRecommend[0].xueshengxuehao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{qiugouxinxiRecommend[0].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{qiugouxinxiRecommend[0].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{qiugouxinxiRecommend[0].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="qiugouxinxiRecommend.length>1" @click="toDetail('qiugouxinxiDetail', qiugouxinxiRecommend[1])" class="list-item2 animation-box">
						<img v-if="preHttp(qiugouxinxiRecommend[1].jiaocaitupian)" :src="qiugouxinxiRecommend[1].jiaocaitupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (qiugouxinxiRecommend[1].jiaocaitupian?qiugouxinxiRecommend[1].jiaocaitupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{qiugouxinxiRecommend[1].jiaocaimingcheng}}</div>
							<div class="name">{{qiugouxinxiRecommend[1].jiaocaifenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{qiugouxinxiRecommend[1].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{qiugouxinxiRecommend[1].xueshengxuehao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{qiugouxinxiRecommend[1].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{qiugouxinxiRecommend[1].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{qiugouxinxiRecommend[1].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="qiugouxinxiRecommend.length>2" @click="toDetail('qiugouxinxiDetail', qiugouxinxiRecommend[2])" class="list-item3 animation-box">
						<img v-if="preHttp(qiugouxinxiRecommend[2].jiaocaitupian)" :src="qiugouxinxiRecommend[2].jiaocaitupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (qiugouxinxiRecommend[2].jiaocaitupian?qiugouxinxiRecommend[2].jiaocaitupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{qiugouxinxiRecommend[2].jiaocaimingcheng}}</div>
							<div class="name">{{qiugouxinxiRecommend[2].jiaocaifenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{qiugouxinxiRecommend[2].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{qiugouxinxiRecommend[2].xueshengxuehao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{qiugouxinxiRecommend[2].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{qiugouxinxiRecommend[2].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{qiugouxinxiRecommend[2].clicknum}}</span>
							</div>
						</div>
					</div>
				</div>
				<div class="list-body-right">
					<div v-if="qiugouxinxiRecommend.length>3" @click="toDetail('qiugouxinxiDetail', qiugouxinxiRecommend[3])" class="list-item1 animation-box">
						<img v-if="preHttp(qiugouxinxiRecommend[3].jiaocaitupian)" :src="qiugouxinxiRecommend[3].jiaocaitupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl +  (qiugouxinxiRecommend[3].jiaocaitupian?qiugouxinxiRecommend[3].jiaocaitupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{qiugouxinxiRecommend[3].jiaocaimingcheng}}</div>
							<div class="name">{{qiugouxinxiRecommend[3].jiaocaifenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{qiugouxinxiRecommend[3].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{qiugouxinxiRecommend[3].xueshengxuehao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{qiugouxinxiRecommend[3].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{qiugouxinxiRecommend[3].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{qiugouxinxiRecommend[3].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="qiugouxinxiRecommend.length>4" @click="toDetail('qiugouxinxiDetail', qiugouxinxiRecommend[4])" class="list-item2 animation-box">
						<img v-if="preHttp(qiugouxinxiRecommend[4].jiaocaitupian)" :src="qiugouxinxiRecommend[4].jiaocaitupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (qiugouxinxiRecommend[4].jiaocaitupian?qiugouxinxiRecommend[4].jiaocaitupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{qiugouxinxiRecommend[4].jiaocaimingcheng}}</div>
							<div class="name">{{qiugouxinxiRecommend[4].jiaocaifenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{qiugouxinxiRecommend[4].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{qiugouxinxiRecommend[4].xueshengxuehao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{qiugouxinxiRecommend[4].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{qiugouxinxiRecommend[4].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{qiugouxinxiRecommend[4].clicknum}}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('qiugouxinxi')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 商品推荐 -->
	</div>
</template>

<script>
import 'animate.css'
import Swiper from "swiper";

	export default {
		//数据集合
		data() {
			return {
				baseUrl: '',
				newsList: [],
				kechengxinxiRecommend: [],
				jiaocaixinxiRecommend: [],
				qiugouxinxiRecommend: [],





			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.getNewsList();
			this.getList();
		},
		mounted() {
			window.addEventListener('scroll', this.handleScroll)
			setTimeout(()=>{
				this.handleScroll()
			},100)
			
			this.swiperChanges()
		},
		beforeDestroy() {
			window.removeEventListener('scroll', this.handleScroll)
		},
		computed: {
			username() {
				return localStorage.getItem('username')
			}
		},
		//方法集合
		methods: {
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},

			listIndexClick18(index, name) {
				this['listIndex18' + name] = index[this['listColumn18' + name]]
				this.getList()
			},

			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_recommendkechengxinxi',css:'animate__'},
					{id:'animate_recommendjiaocaixinxi',css:'animate__'},
					{id:'animate_recommendqiugouxinxi',css:'animate__'},
					{id:'animate_newsnews',css:'animate__'},
				]
			
				for (let i in arr) {
					let doc = document.getElementById(arr[i].id)
					if (doc) {
						let top = doc.offsetTop
						let win_top = window.innerHeight + window.pageYOffset
						// console.log(top,win_top)
						if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
							// console.log(doc)
							doc.classList.add(arr[i].css)
						}
					}
				}
			},
			preHttp(str) {
				return str && str.substr(0,4)=='http';
			},
			preHttp2(str) {
				return str && str.split(',w').length>1;
			},
			getNewsList() {
				let data = {
					page: 1,
					limit: 5,
					sort: 'addtime',
					order: 'desc'
				}
				this.$http.get('news/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.newsList = res.data.data.list;
					
					}
				});
			},
			getList() {
				let autoSortUrl = "";
				let data = {}
				autoSortUrl = "kechengxinxi/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "kechengxinxi/autoSort2";
				}
				data = {
					page: 1,
					limit: 6,
				}
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.kechengxinxiRecommend = res.data.data.list;
					}
				});
				autoSortUrl = "jiaocaixinxi/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "jiaocaixinxi/autoSort2";
				}
				data = {
					page: 1,
					limit: 6,
				}
				data['sfsh'] = '是'
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.jiaocaixinxiRecommend = res.data.data.list;
					}
				});
				autoSortUrl = "qiugouxinxi/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "qiugouxinxi/autoSort2";
				}
				data = {
					page: 1,
					limit: 6,
				}
				data['sfsh'] = '是'
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.qiugouxinxiRecommend = res.data.data.list;
					}
				});
			
			},
			toDetail(path, item) {
				this.$router.push({path: '/index/' + path, query: {id: item.id, storeupType: 1}});
			},
			moreBtn(path) {
				this.$router.push({path: '/index/' + path});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.home-preview {
		padding: 0;
		margin: 0 auto;
		overflow: hidden;
		display: flex;
		width: 100%;
		justify-content: space-between;
		flex-wrap: wrap;
		.news {
			padding: 0px 10% 40px;
			margin: 0 auto;
			background: none;
			width: 100%;
			position: relative;
			order: 10;
			.news_title_box {
				padding: 0;
				margin: 20px auto;
				background: none;
				display: flex;
				width: 100%;
				justify-content: center;
				flex-wrap: wrap;
				height: auto;
				.news_title {
					padding: 0;
					color: #000000;
					background: url(http://codegen.caihongy.cn/20251216/01df11827f544c1cb3e1d2e19e43b803.png) no-repeat right center ;
					font-weight: 600;
					display: block;
					letter-spacing: 10px;
					width: auto;
					font-size: 30px;
					line-height: 94px;
					text-align: center;
					height: 94px;
				}
				.news_subhead {
					margin: 0;
					color: #CBCBCB;
					font-weight: 500;
					display: none;
					width: 100%;
					font-size: 20px;
					line-height: 2;
					text-align: center;
				}
			}
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -4px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list28 {
				padding: 0px;
				margin: 40px auto 0;
				overflow: hidden;
				background: none;
				width: 100%;
				clear: both;
				.news-body-left {
					border: 0px solid #CDCDCD;
					padding: 0;
					width: 49%;
					border-width: 0 0px 0 0;
					float: left;
					.list-item {
						box-shadow: 0px 10px 30px 1px rgba(0,0,0,0.16);
						margin: 0 0 23px;
						overflow: hidden;
						background: #fff;
						display: flex;
						align-items: flex-start;
						.time-item {
							background: #f6f6f6;
							width: 120px;
							text-align: center;
							height: 100px;
							.day {
								margin: 10px 0 0;
								color: rgb(64, 158, 255);
								font-size: 48px;
								line-height: normal;
							}
							.month {
								color: #515151;
								display: block;
							}
						}
						.infoBox {
							padding: 5px 0 0 10px;
							color: #666;
							display: flex;
							width: calc(100% - 120px);
							font-size: 14px;
							flex-wrap: wrap;
							.desc {
								padding: 0 5px;
								margin: 0 0 5px;
								overflow: hidden;
								color: #666;
								display: -webkit-box;
								width: 100%;
								font-size: 15px;
								line-height: 30px;
								text-overflow: ellipsis;
								-webkit-box-orient: vertical;
								-webkit-line-clamp: 2;
							}
							.publisher_item {
								padding: 0 10px 0 0;
								.iconfont {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px 0 0;
								.iconfont {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px 0 0;
								.iconfont {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px 0 0;
								.iconfont {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
					.list-item:hover {
						cursor: pointer;
						background: #EBEBEB;
						.time-item {
							background: #058747;
							.day {
								color: #fff;
							}
							.month {
								color: #fff;
							}
						}
						.infoBox {
							.desc {
								color: #000;
							}
							.publisher_item {
								.iconfont {
									color: #000;
								}
								.label {
									color: #000;
								}
								.text {
									color: #000;
								}
							}
							.like_item {
								.iconfont {
									color: #000;
								}
								.label {
									color: #000;
								}
								.text {
									color: #000;
								}
							}
							.collect_item {
								.iconfont {
									color: #000;
								}
								.label {
									color: #000;
								}
								.text {
									color: #000;
								}
							}
							.view_item {
								.iconfont {
									color: #000;
								}
								.label {
									color: #000;
								}
								.text {
									color: #000;
								}
							}
						}
					}
				}
				.news-body-right {
					width: 49%;
					float: right;
					.news-hot-div {
						cursor: pointer;
						padding: 10px;
						margin: 0 0 24px;
						overflow: hidden;
						background: #fff;
						display: flex;
						flex-wrap: wrap;
						.news-hot-left {
							display: flex;
							width: 100%;
							flex-wrap: wrap;
							order: 2;
							.name {
								margin: 0;
								overflow: hidden;
								font-weight: bold;
								display: -webkit-box;
								font-size: 16px;
								text-overflow: ellipsis;
								-webkit-box-orient: vertical;
								-webkit-line-clamp: 2;
							}
							.time-item {
								margin: 10px 0 10px auto;
								color: #999;
								font-size: 16px;
								line-height: 1.5;
							}
							.desc {
								margin: 0 0 20px;
								overflow: hidden;
								color: #666;
								display: -webkit-box;
								font-size: 16px;
								line-height: 1.5;
								text-o-overflow: ellipsis;
								-webkit-box-orient: vertical;
								-webkit-line-clamp: 2;
							}
							.publisher_item {
								padding: 0 10px 0 0;
								.iconfont {
									margin: 0 2px 0 0;
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
								.label {
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
								.text {
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px 0 0;
								.iconfont {
									margin: 0 2px 0 0;
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
								.label {
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
								.text {
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px 0 0;
								.iconfont {
									margin: 0 2px 0 0;
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
								.label {
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
								.text {
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px 0 0;
								.iconfont {
									margin: 0 2px 0 0;
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
								.label {
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
								.text {
									color: #666;
									font-size: 12px;
									line-height: 1.5;
								}
							}
						}
						.news-hot-right {
							margin: 0 0 20px 0;
							overflow: hidden;
							width: 100%;
							height: auto;
							order: 1;
							img {
								object-fit: cover;
								width: 100%;
								transition: all 0.6s;
								height: 200px;
							}
						}
					}
					.news-hot-div:hover {
						margin: 0 0 24px;
						.news-hot-left {
							.name {
								color: #058747;
							}
							.time-item {
								color: #666;
							}
							.desc {
								color: #000;
							}
							.publisher_item {
								.iconfont {
									color: #000;
								}
								.label {
									color: #000;
								}
								.text {
									color: #000;
								}
							}
							.like_item {
								.iconfont {
									color: #000;
								}
								.label {
									color: #000;
								}
								.text {
									color: #000;
								}
							}
							.collect_item {
								.iconfont {
									color: #000;
								}
								.label {
									color: #000;
								}
								.text {
									color: #000;
								}
							}
							.view_item {
								.iconfont {
									color: #000;
								}
								.label {
									color: #000;
								}
								.text {
									color: #000;
								}
							}
						}
						.news-hot-right {
							img {
								transform: scale(1.05);
							}
						}
					}
					.list-body {
						width: 100%;
						.list-item {
							margin: 0 0 24px;
							overflow: hidden;
							background: #fff;
							display: flex;
							align-items: flex-start;
							.time-item {
								background: #f6f6f6;
								width: 120px;
								text-align: center;
								height: 100px;
								.day {
									margin: 10px 0 0;
									color: rgb(64, 158, 255);
									font-size: 48px;
									line-height: normal;
								}
								.month {
									color: #515151;
									display: block;
								}
							}
							.infoBox {
								padding: 5px 0 0 10px;
								color: #666;
								display: flex;
								width: calc(100% - 120px);
								font-size: 14px;
								flex-wrap: wrap;
								.desc {
									padding: 0 5px;
									margin: 0 0 4px;
									overflow: hidden;
									color: #666;
									display: -webkit-box;
									width: 100%;
									font-size: 15px;
									line-height: 30px;
									text-overflow: ellipsis;
									-webkit-box-orient: vertical;
									-webkit-line-clamp: 2;
								}
								.publisher_item {
									padding: 0 10px 0 0;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.like_item {
									padding: 0 10px 0 0;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.collect_item {
									padding: 0 10px 0 0;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.view_item {
									padding: 0 10px 0 0;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
							}
						}
						.list-item:hover {
							cursor: pointer;
							background: #EBEBEB;
							.time-item {
								background: rgb(64, 158, 255);
								.day {
									color: #fff;
								}
								.month {
									color: #fff;
								}
							}
							.infoBox {
								.desc {
									color: #000;
								}
								.publisher_item {
									.iconfont {
										color: #000;
									}
									.label {
										color: #000;
									}
									.text {
										color: #000;
									}
								}
								.like_item {
									.iconfont {
										color: #000;
									}
									.label {
										color: #000;
									}
									.text {
										color: #000;
									}
								}
								.collect_item {
									.iconfont {
										color: #000;
									}
									.label {
										color: #000;
									}
									.text {
										color: #000;
									}
								}
								.view_item {
									.iconfont {
										color: #000;
									}
									.label {
										color: #000;
									}
									.text {
										color: #000;
									}
								}
							}
						}
					}
				}
			}
			.moreBtn {
				border: 0px solid #ddd;
				cursor: pointer;
				margin: 30px auto 0;
				display: none;
				line-height: 40px;
				right: 7%;
				border-radius: 0px;
				top: 10px;
				background: #6aac5a;
				width: 120px;
				justify-content: center;
				position: absolute;
				text-align: center;
				.text {
					margin: 0 5px 0 0;
					color: #fff;
					font-size: 16px;
					order: 2;
				}
				.icon {
					color: #999;
					background: none;
					display: none;
					width: 23px;
					font-size: 16px;
					height: 7px;
				}
			}
		}
		.recommend {
			padding: 0 10%;
			margin: 0 auto 0;
			background: none;
			width: 100%;
			position: relative;
			order: 1;
			.recommend_title_box {
				padding: 0;
				margin: 20px auto;
				background: none;
				display: flex;
				width: 100%;
				justify-content: center;
				flex-wrap: wrap;
				height: auto;
				.recommend_title {
					padding: 0;
					color: #000000;
					background: url(http://codegen.caihongy.cn/20251216/01df11827f544c1cb3e1d2e19e43b803.png) no-repeat right center ;
					font-weight: 600;
					display: block;
					letter-spacing: 10px;
					width: auto;
					font-size: 30px;
					line-height: 94px;
					text-align: center;
					height: 94px;
				}
				.recommend_subhead {
					margin: 0;
					color: #CBCBCB;
					font-weight: 500;
					display: none;
					width: auto;
					font-size: 20px;
					line-height: 30px;
					text-align: center;
				}
			}
			.index-pv1 .animation-box {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				z-index: initial;
			}
			
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -4px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			
			.index-pv1 .animation-box img {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			}
			
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list8 {
				padding: 10px 0;
				color: #fff;
				background: none;
				display: flex;
				width: 100%;
				font-size: 14px;
				justify-content: space-between;
				flex-wrap: wrap;
				height: auto;
				.list-body-left {
					display: flex;
					width: calc(50% - 10px);
					flex-wrap: wrap;
					height: auto;
					order: 4;
					.list-item1 {
						cursor: pointer;
						margin: 0 10px 0 0;
						width: calc(50% - 10px);
						position: relative;
						height: auto;
						order: 3;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 360px;
						}
						.infoBox {
							padding: 10px 0;
							overflow: auto;
							align-content: center;
							left: 0;
							bottom: 0;
							background: rgba(0,0,0,.3);
							display: flex;
							width: 100%;
							align-items: center;
							position: absolute;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								width: 100%;
								font-size: 15px;
								line-height: 26px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #f00;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
					.list-item2 {
						cursor: pointer;
						margin: 0 0 0 10px;
						width: calc(50% - 10px);
						position: relative;
						height: auto;
						order: 4;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 360px;
						}
						.infoBox {
							padding: 10px 0;
							overflow: auto;
							align-content: center;
							left: 0;
							bottom: 0;
							background: rgba(0,0,0,.3);
							display: flex;
							width: 100%;
							align-items: center;
							position: absolute;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								width: 100%;
								font-size: 15px;
								line-height: 26px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #f00;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
					.list-item3 {
						cursor: pointer;
						margin: 0 0 20px;
						width: 100%;
						position: relative;
						height: auto;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 360px;
						}
						.infoBox {
							padding: 10px 0;
							overflow: auto;
							align-content: center;
							left: 0;
							bottom: 0;
							background: rgba(0,0,0,.3);
							display: flex;
							width: 100%;
							align-items: center;
							position: absolute;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								width: 100%;
								font-size: 15px;
								line-height: 26px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #f00;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
				}
				.list-body-right {
					margin: 0;
					display: flex;
					width: calc(50% - 10px);
					flex-wrap: wrap;
					height: auto;
					.list-item1 {
						cursor: pointer;
						margin: 0;
						width: 100%;
						position: relative;
						height: auto;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 360px;
						}
						.infoBox {
							padding: 10px 0;
							overflow: auto;
							align-content: center;
							left: 0;
							bottom: 0;
							background: rgba(0,0,0,.3);
							display: flex;
							width: 100%;
							align-items: center;
							position: absolute;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								width: 100%;
								font-size: 15px;
								line-height: 26px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #f00;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
					.list-item2 {
						cursor: pointer;
						margin: 20px 0 0;
						width: 100%;
						position: relative;
						height: auto;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 360px;
						}
						.infoBox {
							padding: 10px 0;
							overflow: auto;
							align-content: center;
							left: 0;
							bottom: 0;
							background: rgba(0,0,0,.3);
							display: flex;
							width: 100%;
							align-items: center;
							position: absolute;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								width: 100%;
								font-size: 15px;
								line-height: 26px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #f00;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
				}
			}
			.moreBtn {
				border: 0px solid #ddd;
				cursor: pointer;
				margin: 0px auto;
				display: none;
				line-height: 40px;
				right: 10%;
				border-radius: 0px;
				top: 50px;
				background: #6aac5a;
				width: 120px;
				justify-content: center;
				position: absolute;
				text-align: center;
				.text {
					margin: 0 5px 0 0;
					color: #fff;
					font-size: 16px;
					order: 2;
				}
				.icon {
					margin: 0 10px 0 0;
					color: #fff;
					display: none;
					width: auto;
					font-size: 18px;
					height: 7px;
				}
			}
		}
	}
</style>
