-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: jiaocai3tv429w3
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `jiaocai3tv429w3`
--

/*!40000 DROP DATABASE IF EXISTS `jiaocai3tv429w3`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `jiaocai3tv429w3` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `jiaocai3tv429w3`;

--
-- Table structure for table `chatmessage`
--

DROP TABLE IF EXISTS `chatmessage`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chatmessage` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `uid` bigint(20) NOT NULL COMMENT '用户ID',
  `fid` bigint(20) NOT NULL COMMENT '好友用户ID',
  `content` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '内容',
  `format` int(11) DEFAULT NULL COMMENT '格式(1:文字，2:图片)',
  `isread` int(11) DEFAULT '0' COMMENT '消息已读(0:未读，1:已读)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='消息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chatmessage`
--

LOCK TABLES `chatmessage` WRITE;
/*!40000 ALTER TABLE `chatmessage` DISABLE KEYS */;
INSERT INTO `chatmessage` VALUES (1,'2026-02-04 03:06:57',14,1770173744406,'你好',1,1),(2,'2026-02-04 03:07:07',14,1770173744406,'价格可以少些吗',1,1),(3,'2026-02-04 03:08:12',1770173744406,14,'好的',1,0),(4,'2026-02-04 03:08:20',1770173744406,14,'价格可商量',1,0);
/*!40000 ALTER TABLE `chatmessage` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(200) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  `type` int(11) DEFAULT NULL COMMENT '参数类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/1770173956011_970.jpg',NULL,1),(2,'picture2','upload/1770173945447_700.png',NULL,1),(3,'picture3','upload/1770173936047_935.jpg',NULL,1),(11,'baidu','{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}',NULL,2),(21,'bLoginBackgroundImg','',NULL,3),(22,'bRegisterBackgroundImg','',NULL,3),(23,'bIndexBackgroundImg','',NULL,3),(24,'bTopLogo','',NULL,3),(25,'bHomeLogo','',NULL,3),(26,'fLoginBackgroundImg','',NULL,3),(27,'fRegisterBackgroudImg','',NULL,3),(28,'fTopLogo','',NULL,3);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussjiaocaixinxi`
--

DROP TABLE IF EXISTS `discussjiaocaixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussjiaocaixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='教材信息评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussjiaocaixinxi`
--

LOCK TABLES `discussjiaocaixinxi` WRITE;
/*!40000 ALTER TABLE `discussjiaocaixinxi` DISABLE KEYS */;
INSERT INTO `discussjiaocaixinxi` VALUES (1,'2026-02-04 03:12:15',8,1770173744406,'upload/1770173731365_658.png','11','<p>在这可以评论</p>',NULL,0,0,0,NULL,NULL);
/*!40000 ALTER TABLE `discussjiaocaixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discusskechengxinxi`
--

DROP TABLE IF EXISTS `discusskechengxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discusskechengxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程信息评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discusskechengxinxi`
--

LOCK TABLES `discusskechengxinxi` WRITE;
/*!40000 ALTER TABLE `discusskechengxinxi` DISABLE KEYS */;
/*!40000 ALTER TABLE `discusskechengxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussqiugouxinxi`
--

DROP TABLE IF EXISTS `discussqiugouxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussqiugouxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='求购信息评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussqiugouxinxi`
--

LOCK TABLES `discussqiugouxinxi` WRITE;
/*!40000 ALTER TABLE `discussqiugouxinxi` DISABLE KEYS */;
/*!40000 ALTER TABLE `discussqiugouxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `duijiewancheng`
--

DROP TABLE IF EXISTS `duijiewancheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `duijiewancheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `bianhao` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'ISBN号',
  `jiaocaimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教材名称',
  `jiaocaifenlei` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教材分类',
  `jiaocaitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '教材图片',
  `shuliang` int(11) DEFAULT NULL COMMENT '购买数量',
  `jiage` double DEFAULT NULL COMMENT '价格',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `wanchengshijian` date DEFAULT NULL COMMENT '完成时间',
  `xueshengxuehao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `duijiexuehao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '对接学号',
  `duijiexingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '对接姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='对接完成';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `duijiewancheng`
--

LOCK TABLES `duijiewancheng` WRITE;
/*!40000 ALTER TABLE `duijiewancheng` DISABLE KEYS */;
INSERT INTO `duijiewancheng` VALUES (1,'2026-02-04 02:51:22','9787040512345','大学物理(第3版)','基础课教材','upload/duijiewancheng_大学物理(第3版)1.jpg,upload/duijiewancheng_大学物理(第3版)2.jpg,upload/duijiewancheng_大学物理(第3版)3.jpg',7,49.8,7,'2026-02-04','103','张伟','3003','梁杰'),(2,'2026-02-04 02:51:22','9787107302345','心理学导论','心理类教材','upload/duijiewancheng_心理学导论1.jpg,upload/duijiewancheng_心理学导论2.jpg,upload/duijiewancheng_心理学导论3.jpg',9,46,11,'2026-02-04','107','刘洋','3001','胡伟'),(3,'2026-02-04 02:51:22','9787040456789','高等数学(上册)','基础课教材','upload/duijiewancheng_高等数学(上册)1.jpg,upload/duijiewancheng_高等数学(上册)2.jpg,upload/duijiewancheng_高等数学(上册)3.jpg',8,52,12,'2026-02-04','104','李娜与','3002','郭强'),(4,'2026-02-04 02:51:22','9787111635217','线性代数','基础课教材','upload/duijiewancheng_线性代数1.jpg,upload/duijiewancheng_线性代数2.jpg,upload/duijiewancheng_线性代数3.jpg',6,39,14,'2026-02-04','101','孙俪','3004','黄军'),(5,'2026-02-04 02:51:22','9787121384625','C语言程序设计','专业课教材','upload/duijiewancheng_C语言程序设计1.jpg,upload/duijiewancheng_C语言程序设计2.jpg,upload/duijiewancheng_C语言程序设计3.jpg',9,45,19,'2026-02-04','102','李娜','3006','孙颖'),(6,'2026-02-04 02:51:22','9787107345678','教育学原理','教育类教材','upload/duijiewancheng_教育学原理1.jpg,upload/duijiewancheng_教育学原理2.jpg,upload/duijiewancheng_教育学原理3.jpg',12,38,10,'2026-02-04','108','陈明','3008','郑涛'),(7,'2026-02-04 02:51:22','9787112246801','土木工程制图','工程类教材','upload/duijiewancheng_土木工程制图1.jpg,upload/duijiewancheng_土木工程制图2.jpg,upload/duijiewancheng_土木工程制图3.jpg',15,58,4,'2026-02-04','105','王静','3007','吴敏'),(8,'2026-02-04 02:51:22','9787115543219','数据结构','专业课教材','upload/duijiewancheng_数据结构1.jpg,upload/duijiewancheng_数据结构2.jpg,upload/duijiewancheng_数据结构3.jpg',14,59.8,8,'2026-02-04','106','刘强','3005','张鹏'),(9,'2026-02-04 03:07:43','9787040498765','操作系统','专业课教材','upload/1770174110977_922.jpg',3,20,60,'2026-02-04','11','小丫','101','孙俪');
/*!40000 ALTER TABLE `duijiewancheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `friend`
--

DROP TABLE IF EXISTS `friend`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `friend` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `uid` bigint(20) NOT NULL COMMENT '用户ID',
  `fid` bigint(20) NOT NULL COMMENT '好友用户ID',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '角色',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `alias` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '别名',
  `type` int(11) DEFAULT '0' COMMENT '类型(0:好友申请，1:好友，2:消息)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='好友表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `friend`
--

LOCK TABLES `friend` WRITE;
/*!40000 ALTER TABLE `friend` DISABLE KEYS */;
INSERT INTO `friend` VALUES (1,'2026-02-04 03:06:57',14,1770173744406,'11','upload/1770173731365_658.png',NULL,'xuesheng',NULL,2),(2,'2026-02-04 03:06:57',1770173744406,14,'101','upload/xuesheng_touxiang4.jpg',NULL,'xuesheng',NULL,2);
/*!40000 ALTER TABLE `friend` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiaocaiduijie`
--

DROP TABLE IF EXISTS `jiaocaiduijie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiaocaiduijie` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `bianhao` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'ISBN号',
  `jiaocaimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教材名称',
  `jiaocaifenlei` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教材分类',
  `jiaocaitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '教材图片',
  `shuliang` int(11) DEFAULT NULL COMMENT '购买数量',
  `jiage` double DEFAULT NULL COMMENT '价格',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `duijieshijian` date DEFAULT NULL COMMENT '对接时间',
  `zhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '状态',
  `xueshengxuehao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `duijiexuehao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '对接学号',
  `duijiexingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '对接姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='教材对接';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiaocaiduijie`
--

LOCK TABLES `jiaocaiduijie` WRITE;
/*!40000 ALTER TABLE `jiaocaiduijie` DISABLE KEYS */;
INSERT INTO `jiaocaiduijie` VALUES (1,'2026-02-04 02:51:22','9787040512345','大学物理(第3版)','基础课教材','upload/jiaocaiduijie_大学物理(第3版)1.jpg,upload/jiaocaiduijie_大学物理(第3版)2.jpg,upload/jiaocaiduijie_大学物理(第3版)3.jpg',7,49.8,7,'2026-02-04','已完成','103','张伟','3003','梁杰'),(2,'2026-02-04 02:51:22','9787107302345','心理学导论','心理类教材','upload/jiaocaiduijie_心理学导论1.jpg,upload/jiaocaiduijie_心理学导论2.jpg,upload/jiaocaiduijie_心理学导论3.jpg',9,46,11,'2026-02-04','已完成','107','刘洋','3001','胡伟'),(3,'2026-02-04 02:51:22','9787040456789','高等数学(上册)','基础课教材','upload/jiaocaiduijie_高等数学(上册)1.jpg,upload/jiaocaiduijie_高等数学(上册)2.jpg,upload/jiaocaiduijie_高等数学(上册)3.jpg',8,52,12,'2026-02-04','已完成','104','李娜与','3002','郭强'),(4,'2026-02-04 02:51:22','9787111635217','线性代数','基础课教材','upload/jiaocaiduijie_线性代数1.jpg,upload/jiaocaiduijie_线性代数2.jpg,upload/jiaocaiduijie_线性代数3.jpg',6,39,14,'2026-02-04','已完成','101','孙俪','3004','黄军'),(5,'2026-02-04 02:51:22','9787121384625','C语言程序设计','专业课教材','upload/jiaocaiduijie_C语言程序设计1.jpg,upload/jiaocaiduijie_C语言程序设计2.jpg,upload/jiaocaiduijie_C语言程序设计3.jpg',9,45,19,'2026-02-04','已完成','102','李娜','3006','孙颖'),(6,'2026-02-04 02:51:22','9787107345678','教育学原理','教育类教材','upload/jiaocaiduijie_教育学原理1.jpg,upload/jiaocaiduijie_教育学原理2.jpg,upload/jiaocaiduijie_教育学原理3.jpg',12,38,10,'2026-02-04','已完成','108','陈明','3008','郑涛'),(7,'2026-02-04 02:51:22','9787112246801','土木工程制图','工程类教材','upload/jiaocaiduijie_土木工程制图1.jpg,upload/jiaocaiduijie_土木工程制图2.jpg,upload/jiaocaiduijie_土木工程制图3.jpg',15,58,4,'2026-02-04','已完成','105','王静','3007','吴敏'),(8,'2026-02-04 02:51:22','9787115543219','数据结构','专业课教材','upload/jiaocaiduijie_数据结构1.jpg,upload/jiaocaiduijie_数据结构2.jpg,upload/jiaocaiduijie_数据结构3.jpg',14,59.8,8,'2026-02-04','已完成','106','刘强','3005','张鹏'),(9,'2026-02-04 03:07:33','9787040498765','操作系统','专业课教材','upload/1770174110977_922.jpg',3,20,60,'2026-02-04','已完成','11','小丫','101','孙俪');
/*!40000 ALTER TABLE `jiaocaiduijie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiaocaifenlei`
--

DROP TABLE IF EXISTS `jiaocaifenlei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiaocaifenlei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jiaocaifenlei` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '教材分类',
  PRIMARY KEY (`id`),
  UNIQUE KEY `jiaocaifenlei` (`jiaocaifenlei`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='教材分类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiaocaifenlei`
--

LOCK TABLES `jiaocaifenlei` WRITE;
/*!40000 ALTER TABLE `jiaocaifenlei` DISABLE KEYS */;
INSERT INTO `jiaocaifenlei` VALUES (1,'2026-02-04 02:51:22','基础课教材'),(2,'2026-02-04 02:51:22','心理类教材'),(3,'2026-02-04 02:51:22','专业课教材'),(4,'2026-02-04 02:51:22','教育类教材'),(5,'2026-02-04 02:51:22','工程类教材'),(6,'2026-02-04 02:51:22','教材分类6'),(7,'2026-02-04 02:51:22','教材分类7'),(8,'2026-02-04 02:51:22','教材分类8'),(9,'2026-02-04 02:58:01','教材基础课');
/*!40000 ALTER TABLE `jiaocaifenlei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiaocaigoumai`
--

DROP TABLE IF EXISTS `jiaocaigoumai`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiaocaigoumai` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `bianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'ISBN号',
  `jiaocaimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教材名称',
  `jiaocaifenlei` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教材分类',
  `jiaocaitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '教材图片',
  `shuliang` int(11) DEFAULT NULL COMMENT '购买数量',
  `jiage` double NOT NULL COMMENT '价格',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `zhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '状态',
  `goumaishijian` date NOT NULL COMMENT '购买时间',
  `xueshengxuehao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `duijiexuehao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '对接学号',
  `duijiexingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '对接姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='教材购买';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiaocaigoumai`
--

LOCK TABLES `jiaocaigoumai` WRITE;
/*!40000 ALTER TABLE `jiaocaigoumai` DISABLE KEYS */;
INSERT INTO `jiaocaigoumai` VALUES (1,'2026-02-04 02:51:22','9787040512345','大学物理(第3版)','基础课教材','upload/jiaocaigoumai_大学物理(第3版)1.jpg,upload/jiaocaigoumai_大学物理(第3版)2.jpg,upload/jiaocaigoumai_大学物理(第3版)3.jpg',7,49.8,7,'已对接','2026-02-04','103','张伟','3003','梁杰'),(2,'2026-02-04 02:51:22','9787107302345','心理学导论','心理类教材','upload/jiaocaigoumai_心理学导论1.jpg,upload/jiaocaigoumai_心理学导论2.jpg,upload/jiaocaigoumai_心理学导论3.jpg',9,46,11,'已对接','2026-02-04','107','刘洋','3001','胡伟'),(3,'2026-02-04 02:51:22','9787040456789','高等数学(上册)','基础课教材','upload/jiaocaigoumai_高等数学(上册)1.jpg,upload/jiaocaigoumai_高等数学(上册)2.jpg,upload/jiaocaigoumai_高等数学(上册)3.jpg',8,52,12,'已对接','2026-02-04','104','李娜与','3002','郭强'),(4,'2026-02-04 02:51:22','9787111635217','线性代数','基础课教材','upload/jiaocaigoumai_线性代数1.jpg,upload/jiaocaigoumai_线性代数2.jpg,upload/jiaocaigoumai_线性代数3.jpg',6,39,14,'已对接','2026-02-04','101','孙俪','3004','黄军'),(5,'2026-02-04 02:51:22','9787121384625','C语言程序设计','专业课教材','upload/jiaocaigoumai_C语言程序设计1.jpg,upload/jiaocaigoumai_C语言程序设计2.jpg,upload/jiaocaigoumai_C语言程序设计3.jpg',9,45,19,'已对接','2026-02-04','102','李娜','3006','孙颖'),(6,'2026-02-04 02:51:22','9787107345678','教育学原理','教育类教材','upload/jiaocaigoumai_教育学原理1.jpg,upload/jiaocaigoumai_教育学原理2.jpg,upload/jiaocaigoumai_教育学原理3.jpg',12,38,10,'已对接','2026-02-04','108','陈明','3008','郑涛'),(7,'2026-02-04 02:51:22','9787112246801','土木工程制图','工程类教材','upload/jiaocaigoumai_土木工程制图1.jpg,upload/jiaocaigoumai_土木工程制图2.jpg,upload/jiaocaigoumai_土木工程制图3.jpg',15,58,4,'已对接','2026-02-04','105','王静','3007','吴敏'),(8,'2026-02-04 02:51:22','9787115543219','数据结构','专业课教材','upload/jiaocaigoumai_数据结构1.jpg,upload/jiaocaigoumai_数据结构2.jpg,upload/jiaocaigoumai_数据结构3.jpg',14,59.8,8,'已对接','2026-02-04','106','刘强','3005','张鹏'),(9,'2026-02-04 03:07:17','9787040498765','操作系统','专业课教材','upload/1770174110977_922.jpg',3,20,60,'已对接','2026-02-04','11','小丫','101','孙俪');
/*!40000 ALTER TABLE `jiaocaigoumai` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiaocaixinxi`
--

DROP TABLE IF EXISTS `jiaocaixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiaocaixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `bianhao` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'ISBN号',
  `jiaocaimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '教材名称',
  `jiaocaifenlei` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '教材分类',
  `jiaocaitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '教材图片',
  `kechengmingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '课程名称',
  `suoshuzhuanye` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '所属专业',
  `shiyongnianji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '适用年级',
  `zuozhe` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '作者',
  `banben` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '版本',
  `chengse` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '成色',
  `jiage` double DEFAULT NULL COMMENT '价格',
  `shuliang` int(11) DEFAULT NULL COMMENT '数量',
  `jiaocaixiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '教材详情',
  `fabushijian` date DEFAULT NULL COMMENT '发布时间',
  `xueshengxuehao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `clicktime` datetime DEFAULT NULL COMMENT '最近点击时间',
  `clicknum` int(11) DEFAULT '0' COMMENT '点击次数',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`),
  UNIQUE KEY `bianhao` (`bianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='教材信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiaocaixinxi`
--

LOCK TABLES `jiaocaixinxi` WRITE;
/*!40000 ALTER TABLE `jiaocaixinxi` DISABLE KEYS */;
INSERT INTO `jiaocaixinxi` VALUES (1,'2026-02-04 02:51:22','9787040512345','大学物理(第3版)','基础课教材','upload/jiaocaixinxi_大学物理(第3版)1.jpg,upload/jiaocaixinxi_大学物理(第3版)2.jpg,upload/jiaocaixinxi_大学物理(第3版)3.jpg','体育健康','法学','专科三年级','张三，李四','精装版','九成新',49.8,7,'本书涵盖力学、热学、电磁学等内容，适合工科各专业使用。','2026-02-04','103','张伟','是','',1,1,'2026-02-04 10:51:22',1,0,1),(2,'2026-02-04 02:51:22','9787107302345','心理学导论','心理类教材','upload/jiaocaixinxi_心理学导论1.jpg,upload/jiaocaixinxi_心理学导论2.jpg,upload/jiaocaixinxi_心理学导论3.jpg','文献检索与利用','教育学','硕士三年级','韩二十一，杨二十二','第1版','八成新',46,9,'系统讲解感知觉、记忆、思维、动机、情绪、人格、社会心理等。','2026-02-04','107','刘洋','是','',2,2,'2026-02-04 10:51:22',2,0,2),(3,'2026-02-04 02:51:22','9787040456789','高等数学(上册)','基础课教材','upload/jiaocaixinxi_高等数学(上册)1.jpg,upload/jiaocaixinxi_高等数学(上册)2.jpg,upload/jiaocaixinxi_高等数学(上册)3.jpg','计算机基础','会计学','专科二年级','王五，赵六','第2版','八成新',52,8,'主要内容包括函数与极限、导数与微分、不定积分、定积分等。','2026-02-04','104','李娜与','是','',3,3,'2026-02-04 10:51:22',3,0,3),(4,'2026-02-04 02:51:22','9787111635217','线性代数','基础课教材','upload/jiaocaixinxi_线性代数1.jpg,upload/jiaocaixinxi_线性代数2.jpg,upload/jiaocaixinxi_线性代数3.jpg','马克思主义基本原理','市场营销','本科一年级','陈七，杨八','修订版','八成新',39,6,'系统介绍行列式、矩阵、线性方程组、特征值与特征向量等。','2026-02-04','101','孙俪','是','',4,4,'2026-02-04 10:51:22',5,0,4),(5,'2026-02-04 02:51:22','9787121384625','C语言程序设计','专业课教材','upload/jiaocaixinxi_C语言程序设计1.jpg,upload/jiaocaixinxi_C语言程序设计2.jpg,upload/jiaocaixinxi_C语言程序设计3.jpg','心理学导论','化学','博士二年级','刘九，黄十','第2022版','九成新',45,9,'从入门到进阶，涵盖C语言基础、指针、结构体、文件操作等。','2026-02-04','102','李娜','是','',5,5,'2026-02-04 10:51:22',7,0,6),(6,'2026-02-04 02:51:22','9787107345678','教育学原理','教育类教材','upload/jiaocaixinxi_教育学原理1.jpg,upload/jiaocaixinxi_教育学原理2.jpg,upload/jiaocaixinxi_教育学原理3.jpg','思想道德与法治','生物学','EMBA在职一年级','蒋十九，沈二十','精装版','九成新',38,12,'介绍教育的本质、目的、制度、课程与教学、德育等基本理论。','2026-02-04','108','陈明','是','',6,6,'2026-02-04 10:51:22',8,0,8),(7,'2026-02-04 02:51:22','9787112246801','土木工程制图','工程类教材','upload/jiaocaixinxi_土木工程制图1.jpg,upload/jiaocaixinxi_土木工程制图2.jpg,upload/jiaocaixinxi_土木工程制图3.jpg','财务管理','汉语言文学','博士三年级','朱二十三，秦二十四','修订版','九成新',58,15,'包括投影基础、建筑制图、结构制图、设备制图等内容。','2026-02-04','105','王静','是','',7,7,'2026-02-04 10:51:22',7,0,7),(8,'2026-02-04 02:51:22','9787115543219','数据结构','专业课教材','upload/jiaocaixinxi_数据结构1.jpg,upload/jiaocaixinxi_数据结构2.jpg,upload/jiaocaixinxi_数据结构3.jpg','概率论与数理统计','建筑学','MBA二年级','周十一，吴十二','精装版','九成新',59.8,14,'采用C语言描述，详细讲解线性表、栈与队列、树与二叉树、图等。','2026-02-04','106','刘强','是','',8,8,'2026-02-04 10:51:22',9,1,8),(9,'2026-02-04 03:02:32','9787040498765','操作系统','专业课教材','upload/1770174110977_922.jpg','高等数学','软件工程','本科二年级','苏铭','第三版','7成新',20,27,'<p>介绍进程管理、内存管理、文件系统、设备管理等基本原理。</p>','2026-02-04','11','小丫','是','好',1,0,NULL,4,0,1);
/*!40000 ALTER TABLE `jiaocaixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kechengleibie`
--

DROP TABLE IF EXISTS `kechengleibie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kechengleibie` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `kechengleibie` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程类别',
  PRIMARY KEY (`id`),
  UNIQUE KEY `kechengleibie` (`kechengleibie`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程类别';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kechengleibie`
--

LOCK TABLES `kechengleibie` WRITE;
/*!40000 ALTER TABLE `kechengleibie` DISABLE KEYS */;
INSERT INTO `kechengleibie` VALUES (1,'2026-02-04 02:51:22','体育健康类'),(2,'2026-02-04 02:51:22','文献工具类'),(3,'2026-02-04 02:51:22','计算机基础类'),(4,'2026-02-04 02:51:22','思想政治类'),(5,'2026-02-04 02:51:22','心理学类'),(6,'2026-02-04 02:51:22','思政教育类'),(7,'2026-02-04 02:51:22','经管财务类'),(8,'2026-02-04 02:51:22','统计学类'),(9,'2026-02-04 02:56:41','数学类');
/*!40000 ALTER TABLE `kechengleibie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kechengxinxi`
--

DROP TABLE IF EXISTS `kechengxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kechengxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `kechengmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程名称',
  `kechengleibie` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '课程类别',
  `kechengtupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '课程图片',
  `suoshuzhuanye` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '所属专业',
  `shiyongnianji` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '适用年级',
  `shangkeshijian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '上课时间',
  `kechengjianjie` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '课程简介',
  `kechengneirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '课程内容',
  `fabushijian` date DEFAULT NULL COMMENT '发布时间',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `clicktime` datetime DEFAULT NULL COMMENT '最近点击时间',
  `clicknum` int(11) DEFAULT '0' COMMENT '点击次数',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kechengxinxi`
--

LOCK TABLES `kechengxinxi` WRITE;
/*!40000 ALTER TABLE `kechengxinxi` DISABLE KEYS */;
INSERT INTO `kechengxinxi` VALUES (1,'2026-02-04 02:51:22','体育健康','体育健康类','upload/kechengxinxi_体育健康1.jpg,upload/kechengxinxi_体育健康2.jpg,upload/kechengxinxi_体育健康3.jpg','法学','专科三年级','周二四16:00-17:40','增强学生体质培养运动习惯提升健康意识','掌握体育健康知识养成运动习惯提升身体素质和健康水平','2026-02-04',1,1,'2026-02-04 10:51:22',1,0,1),(2,'2026-02-04 02:51:22','文献检索与利用','文献工具类','upload/kechengxinxi_文献检索与利用1.jpg,upload/kechengxinxi_文献检索与利用2.jpg,upload/kechengxinxi_文献检索与利用3.jpg','教育学','硕士三年级','周一19:00-20:40','培养学生文献检索能力提升学术研究水平','掌握文献检索方法熟练运用数据库查找学术资料提升研究能力','2026-02-04',2,2,'2026-02-04 10:51:22',2,0,2),(3,'2026-02-04 02:51:22','计算机基础','计算机基础类','upload/kechengxinxi_计算机基础1.jpg,upload/kechengxinxi_计算机基础2.jpg,upload/kechengxinxi_计算机基础3.jpg','会计学','专科二年级','周一三五10:00-11:40','培养学生计算机基本操作能力适用于各专业学生','精通计算机基础办公软件操作掌握硬件维护基本知识','2026-02-04',3,3,'2026-02-04 10:51:22',3,0,3),(4,'2026-02-04 02:51:22','马克思主义基本原理','思想政治类','upload/kechengxinxi_马克思主义基本原理1.jpg,upload/kechengxinxi_马克思主义基本原理2.jpg,upload/kechengxinxi_马克思主义基本原理3.jpg','市场营销','本科一年级','周一三五19:00-20:40','帮助学生树立正确世界观人生观和价值观','理解马克思主义基本原理树立科学世界观和人生观','2026-02-04',4,4,'2026-02-04 10:51:22',4,0,4),(5,'2026-02-04 02:51:22','心理学导论','心理学类','upload/kechengxinxi_心理学导论1.jpg,upload/kechengxinxi_心理学导论2.jpg,upload/kechengxinxi_心理学导论3.jpg','化学','博士二年级','周五14:00-15:40','帮助学生了解自身心理状态提升人际交往能力','掌握心理学导论基础理论了解人类心理活动规律提升人际交往能力','2026-02-04',5,5,'2026-02-04 10:51:22',5,0,5),(6,'2026-02-04 02:51:22','思想道德与法治','思政教育类','upload/kechengxinxi_思想道德与法治1.jpg,upload/kechengxinxi_思想道德与法治2.jpg,upload/kechengxinxi_思想道德与法治3.jpg','生物学','EMBA在职一年级','周二四19:00-20:40','面向全体学生的必修课程提升思想道德素质和法治素养','掌握思想道德与法治知识提升道德修养和法治观念','2026-02-04',6,6,'2026-02-04 10:51:22',6,0,6),(7,'2026-02-04 02:51:22','财务管理','经管财务类','upload/kechengxinxi_财务管理1.jpg,upload/kechengxinxi_财务管理2.jpg,upload/kechengxinxi_财务管理3.jpg','汉语言文学','博士三年级','周五8:00-9:40','适用于经管类专业学生培养财务管理意识和能力','了解财务管理基本原理掌握资金筹集和分配方法','2026-02-04',7,7,'2026-02-04 10:51:22',7,0,7),(8,'2026-02-04 02:51:22','概率论与数理统计','统计学类','upload/kechengxinxi_概率论与数理统计1.jpg,upload/kechengxinxi_概率论与数理统计2.jpg,upload/kechengxinxi_概率论与数理统计3.jpg','建筑学','MBA二年级','周二四14:00-15:40','培养学生数据分析和统计推断能力适用于理工科和经管类专业','学会概率论与数理统计数据分析方法提升统计推断能力','2026-02-04',8,8,'2026-02-04 10:51:22',8,0,8),(9,'2026-02-04 02:57:50','高等数学','数学类','upload/1770173820863_551.png','软件工程','本科二年级','周一三五8:00-9:40','大学理工科基础课程培养数学思维和逻辑分析能力','<p>掌握函数极限微积分等基础理论通过习题训练提升运算能力</p>','2026-02-04',1,0,NULL,2,0,1);
/*!40000 ALTER TABLE `kechengxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `news`
--

DROP TABLE IF EXISTS `news`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `news` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `introduction` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `picture` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '发布人',
  `headportrait` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='平台公告';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `news`
--

LOCK TABLES `news` WRITE;
/*!40000 ALTER TABLE `news` DISABLE KEYS */;
INSERT INTO `news` VALUES (1,'2026-02-04 02:51:22','账户安全验证升级','新增人脸验证登录功能','upload/news_picture1.jpg','为提升账户安全性平台新增人脸验证登录选项用户可在安全中心开启该功能登录时需完成人脸校验防止账号被盗','发布人1','upload/news_headportrait1.jpg'),(2,'2026-02-04 02:51:22','新用户注册福利活动','完成注册可享首单优惠','upload/news_picture2.jpg','新用户完成账号注册并实名认证后即可领取50元无门槛优惠券有效期30天适用于全平台实物商品订单','发布人2','upload/news_headportrait2.jpg'),(3,'2026-02-04 02:51:22','账户实名认证提醒','未认证用户限制交易功能','upload/news_picture3.jpg','未完成实名认证的用户自2025年12月15日起将限制发布商品下单支付等功能请尽快前往个人中心完成实名认证','发布人3','upload/news_headportrait3.jpg'),(4,'2026-02-04 02:51:22','发票开具规则调整','电子发票默认发送','upload/news_picture4.jpg','自2026年1月1日起所有订单默认开具电子发票下单时无需额外申请电子发票将发送至绑定邮箱可随时下载打印','发布人4','upload/news_headportrait4.jpg'),(5,'2026-02-04 02:51:22','促销活动期间订单须知','高峰期发货时间调整','upload/news_picture5.jpg','大促活动期间订单量较大发货时间由原来的48小时内延长至72小时请耐心等待物流信息更新','发布人5','upload/news_headportrait5.jpg'),(6,'2026-02-04 02:51:22','交易手续费调整公告','2026年1月1日起手续费率变更','upload/news_picture6.jpg','为保障平台持续运营自2026年1月1日00:00起平台交易手续费率由0.6%调整为0.8%VIP用户维持原费率不变','发布人6','upload/news_headportrait6.jpg'),(7,'2026-02-04 02:51:22','平台积分兑换规则变更','新增多种兑换商品','upload/news_picture7.jpg','积分兑换商城新增家电数码日用品等百余款商品100积分可兑换1元等值商品兑换后积分即时扣除','发布人7','upload/news_headportrait7.jpg'),(8,'2026-02-04 02:51:22','交易纠纷处理机制升级','引入第三方仲裁服务','upload/news_picture8.jpg','当买卖双方无法协商解决交易纠纷时可申请第三方仲裁服务仲裁结果具有终局性双方需严格遵守','发布人8','upload/news_headportrait8.jpg'),(9,'2026-02-04 02:58:39','校园二手教材','内容可自行编辑\n内容可自行编辑','upload/1770173909266_320.png','<p>此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题;若要插入图片，点击上換方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。</p>','小小','');
/*!40000 ALTER TABLE `news` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qiugouxinxi`
--

DROP TABLE IF EXISTS `qiugouxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qiugouxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jiaocaimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教材名称',
  `jiaocaifenlei` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教材分类',
  `jiaocaitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '教材图片',
  `qiwangjiage` double DEFAULT NULL COMMENT '期望价格',
  `chengseyaoqiu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '成色要求',
  `jieshoushijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '接收时间',
  `qiugouyaoqiu` longtext COLLATE utf8mb4_unicode_ci COMMENT '求购要求',
  `fabushijian` date DEFAULT NULL COMMENT '发布时间',
  `xueshengxuehao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `clicktime` datetime DEFAULT NULL COMMENT '最近点击时间',
  `clicknum` int(11) DEFAULT '0' COMMENT '点击次数',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='求购信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qiugouxinxi`
--

LOCK TABLES `qiugouxinxi` WRITE;
/*!40000 ALTER TABLE `qiugouxinxi` DISABLE KEYS */;
INSERT INTO `qiugouxinxi` VALUES (1,'2026-02-04 02:51:22','大学物理(第3版)','基础课教材','upload/qiugouxinxi_大学物理(第3版)1.jpg,upload/qiugouxinxi_大学物理(第3版)2.jpg,upload/qiugouxinxi_大学物理(第3版)3.jpg',22,'全新','接收时间1','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​','2026-02-04','103','张伟','是','',1,1,'2026-02-04 10:51:22',1,0,1),(2,'2026-02-04 02:51:22','心理学导论','心理类教材','upload/qiugouxinxi_心理学导论1.jpg,upload/qiugouxinxi_心理学导论2.jpg,upload/qiugouxinxi_心理学导论3.jpg',29,'全新','接收时间2','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','2026-02-04','107','刘洋','是','',2,2,'2026-02-04 10:51:22',2,0,2),(3,'2026-02-04 02:51:22','高等数学(上册)','基础课教材','upload/qiugouxinxi_高等数学(上册)1.jpg,upload/qiugouxinxi_高等数学(上册)2.jpg,upload/qiugouxinxi_高等数学(上册)3.jpg',21,'全新','接收时间3','编辑框中展示的默认内容仅为示例，您可任意修改其中的文字表述，比如更换词语、调整语句顺序等；当需要插入图片时，点击编辑框上方的 “插入图片” 按钮，上传图片后即可直接在编辑框中展示。','2026-02-04','104','李娜与','是','',3,3,'2026-02-04 10:51:22',3,0,3),(4,'2026-02-04 02:51:22','线性代数','基础课教材','upload/qiugouxinxi_线性代数1.jpg,upload/qiugouxinxi_线性代数2.jpg,upload/qiugouxinxi_线性代数3.jpg',23,'全新','接收时间4','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。','2026-02-04','101','孙俪','是','',4,4,'2026-02-04 10:51:22',4,0,4),(5,'2026-02-04 02:51:22','C语言程序设计','专业课教材','upload/qiugouxinxi_C语言程序设计1.jpg,upload/qiugouxinxi_C语言程序设计2.jpg,upload/qiugouxinxi_C语言程序设计3.jpg',26,'全新','接收时间5','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。','2026-02-04','102','李娜','是','',5,5,'2026-02-04 10:51:22',5,0,5),(6,'2026-02-04 02:51:22','教育学原理','教育类教材','upload/qiugouxinxi_教育学原理1.jpg,upload/qiugouxinxi_教育学原理2.jpg,upload/qiugouxinxi_教育学原理3.jpg',14,'全新','接收时间6','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。','2026-02-04','108','陈明','是','',6,6,'2026-02-04 10:51:22',6,0,6),(7,'2026-02-04 02:51:22','土木工程制图','工程类教材','upload/qiugouxinxi_土木工程制图1.jpg,upload/qiugouxinxi_土木工程制图2.jpg,upload/qiugouxinxi_土木工程制图3.jpg',15,'全新','接收时间7','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n','2026-02-04','105','王静','是','',7,7,'2026-02-04 10:51:22',7,0,7),(8,'2026-02-04 02:51:22','数据结构','专业课教材','upload/qiugouxinxi_数据结构1.jpg,upload/qiugouxinxi_数据结构2.jpg,upload/qiugouxinxi_数据结构3.jpg',16,'全新','接收时间8','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','2026-02-04','106','刘强','是','',8,8,'2026-02-04 10:51:22',8,0,8),(9,'2026-02-04 03:04:54','市场营销学','专业课教材','upload/1770174279457_781.jpg',20,'6成新','2026-02-07','<p>内容可自行编辑</p><p>内容可自行编辑</p>','2026-02-04','11','小丫','是','好',0,0,NULL,1,0,0);
/*!40000 ALTER TABLE `qiugouxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `storeup`
--

DROP TABLE IF EXISTS `storeup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `storeup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `refid` bigint(20) DEFAULT NULL COMMENT '商品id',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '1' COMMENT '类型',
  `inteltype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `storeup`
--

LOCK TABLES `storeup` WRITE;
/*!40000 ALTER TABLE `storeup` DISABLE KEYS */;
INSERT INTO `storeup` VALUES (1,'2026-02-04 02:59:30',1770173744406,9,'kechengxinxi','高等数学','upload/1770173820863_551.png','1',NULL,NULL),(2,'2026-02-04 02:59:31',1770173744406,9,'kechengxinxi','高等数学','upload/1770173820863_551.png','21',NULL,NULL),(3,'2026-02-04 03:06:52',14,9,'jiaocaixinxi','操作系统','upload/1770174110977_922.jpg','1',NULL,NULL),(4,'2026-02-04 03:06:53',14,9,'jiaocaixinxi','操作系统','upload/1770174110977_922.jpg','21',NULL,NULL),(5,'2026-02-04 03:09:54',1770173744406,6,'jiaocaixinxi','教育学原理','upload/jiaocaixinxi_教育学原理1.jpg','1',NULL,NULL),(6,'2026-02-04 03:10:22',1770173744406,5,'jiaocaixinxi','C语言程序设计','upload/jiaocaixinxi_C语言程序设计1.jpg','1',NULL,NULL),(7,'2026-02-04 03:10:36',14,6,'jiaocaixinxi','教育学原理','upload/jiaocaixinxi_教育学原理1.jpg','1',NULL,NULL);
/*!40000 ALTER TABLE `storeup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(255) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,14,'101','xuesheng','学生','eb961hbvwk9vp7ec3xu8gxovfz0c4yjf','2026-02-04 02:53:31','2026-02-04 04:10:28'),(2,1770173744406,'11','xuesheng','学生','zhau2ya236rghc73g8cwgphbmwikb84v','2026-02-04 02:55:49','2026-02-04 04:11:55'),(3,1,'admin','users','管理员','ckyph2l0jy88qipedkhm2bqw8lhyx97f','2026-02-04 02:56:01','2026-02-04 04:12:40');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  `image` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-02-04 02:51:22','admin','admin','管理员','upload/image1.jpg');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xuankejilu`
--

DROP TABLE IF EXISTS `xuankejilu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xuankejilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `kechengmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '课程名称',
  `kechengleibie` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '课程类别',
  `kechengtupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '课程图片',
  `xuankeshijian` date DEFAULT NULL COMMENT '选课时间',
  `xueshengxuehao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `zhuanye` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '专业',
  `nianji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '年级',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='选课记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xuankejilu`
--

LOCK TABLES `xuankejilu` WRITE;
/*!40000 ALTER TABLE `xuankejilu` DISABLE KEYS */;
INSERT INTO `xuankejilu` VALUES (1,'2026-02-04 02:51:22','体育健康','体育健康类','upload/xuankejilu_体育健康1.jpg,upload/xuankejilu_体育健康2.jpg,upload/xuankejilu_体育健康3.jpg','2026-02-04','103','张伟','法学','专科三年级'),(2,'2026-02-04 02:51:22','文献检索与利用','文献工具类','upload/xuankejilu_文献检索与利用1.jpg,upload/xuankejilu_文献检索与利用2.jpg,upload/xuankejilu_文献检索与利用3.jpg','2026-02-04','107','刘洋','教育学','硕士三年级'),(3,'2026-02-04 02:51:22','计算机基础','计算机基础类','upload/xuankejilu_计算机基础1.jpg,upload/xuankejilu_计算机基础2.jpg,upload/xuankejilu_计算机基础3.jpg','2026-02-04','104','李娜与','会计学','专科二年级'),(4,'2026-02-04 02:51:22','马克思主义基本原理','思想政治类','upload/xuankejilu_马克思主义基本原理1.jpg,upload/xuankejilu_马克思主义基本原理2.jpg,upload/xuankejilu_马克思主义基本原理3.jpg','2026-02-04','101','孙俪','市场营销','本科一年级'),(5,'2026-02-04 02:51:22','心理学导论','心理学类','upload/xuankejilu_心理学导论1.jpg,upload/xuankejilu_心理学导论2.jpg,upload/xuankejilu_心理学导论3.jpg','2026-02-04','102','李娜','化学','博士二年级'),(6,'2026-02-04 02:51:22','思想道德与法治','思政教育类','upload/xuankejilu_思想道德与法治1.jpg,upload/xuankejilu_思想道德与法治2.jpg,upload/xuankejilu_思想道德与法治3.jpg','2026-02-04','108','陈明','生物学','EMBA在职一年级'),(7,'2026-02-04 02:51:22','财务管理','经管财务类','upload/xuankejilu_财务管理1.jpg,upload/xuankejilu_财务管理2.jpg,upload/xuankejilu_财务管理3.jpg','2026-02-04','105','王静','汉语言文学','博士三年级'),(8,'2026-02-04 02:51:22','概率论与数理统计','统计学类','upload/xuankejilu_概率论与数理统计1.jpg,upload/xuankejilu_概率论与数理统计2.jpg,upload/xuankejilu_概率论与数理统计3.jpg','2026-02-04','106','刘强','建筑学','MBA二年级'),(9,'2026-02-04 02:59:33','高等数学','数学类','upload/1770173820863_551.png','2026-02-04','11','小丫','软件工程','本科二年级');
/*!40000 ALTER TABLE `xuankejilu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xuesheng`
--

DROP TABLE IF EXISTS `xuesheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xuesheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xueshengxuehao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '学生学号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `xueshengxingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '学生姓名',
  `xingbie` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `lianxidianhua` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `zhuanye` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '专业',
  `nianji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '年级',
  PRIMARY KEY (`id`),
  UNIQUE KEY `xueshengxuehao` (`xueshengxuehao`)
) ENGINE=InnoDB AUTO_INCREMENT=1770173744407 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xuesheng`
--

LOCK TABLES `xuesheng` WRITE;
/*!40000 ALTER TABLE `xuesheng` DISABLE KEYS */;
INSERT INTO `xuesheng` VALUES (11,'2026-02-04 02:51:22','103','123456','张伟','男','upload/xuesheng_touxiang1.jpg','13276543210','法学','专科三年级'),(12,'2026-02-04 02:51:22','107','123456','刘洋','女','upload/xuesheng_touxiang2.jpg','13012345678','教育学','硕士三年级'),(13,'2026-02-04 02:51:22','104','123456','李娜与','男','upload/xuesheng_touxiang3.jpg','13187654321','会计学','专科二年级'),(14,'2026-02-04 02:51:22','101','123456','孙俪','男','upload/xuesheng_touxiang4.jpg','13654321098','市场营销','本科一年级'),(15,'2026-02-04 02:51:22','102','123456','李娜','女','upload/xuesheng_touxiang5.jpg','13890123456','化学','博士二年级'),(16,'2026-02-04 02:51:22','108','123456','陈明','男','upload/xuesheng_touxiang6.jpg','13790123456','生物学','EMBA在职一年级'),(17,'2026-02-04 02:51:22','105','123456','王静','男','upload/xuesheng_touxiang7.jpg','13678901234','汉语言文学','博士三年级'),(18,'2026-02-04 02:51:22','106','123456','刘强','女','upload/xuesheng_touxiang8.jpg','13567890123','建筑学','MBA二年级'),(1770173744406,'2026-02-04 02:55:44','11','11','小丫','女','upload/1770173731365_658.png','13515225145','软件工程','本科二年级');
/*!40000 ALTER TABLE `xuesheng` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-02-25 14:59:58
