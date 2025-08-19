/*
Navicat MySQL Data Transfer

Source Server         : Demo
Source Server Version : 50713
Source Host           : localhost:3306
Source Database       : stu_manage

Target Server Type    : MYSQL
Target Server Version : 50713
File Encoding         : 65001

Date: 2025-05-13 13:00:43
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------

-- Table structure for student

-- ----------------------------

DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
  `id` int(4) NOT NULL AUTO_INCREMENT COMMENT '学生号',
  `name` varchar(255) NOT NULL COMMENT '姓名',
  `class` varchar(255) NOT NULL COMMENT '班级',
  `gender` varchar(255) NOT NULL COMMENT '性别',
  `credit` float(255,0) NOT NULL COMMENT '学分',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

-- ----------------------------

-- Records of student

-- ----------------------------

INSERT INTO `student` VALUES ('1', 'Lily', '软件2205', '女', '4');
INSERT INTO `student` VALUES ('2', 'David', '软件2205', '男', '3');

-- ----------------------------

-- Table structure for user

-- ----------------------------

DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '学生id',
  `username` varchar(255) NOT NULL COMMENT '用户名',
  `password` varchar(255) NOT NULL COMMENT '密码',
  `email` varchar(255) NOT NULL COMMENT '邮箱',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf16;

-- ----------------------------

-- Records of user

-- ----------------------------

INSERT INTO `user` VALUES ('1', 'mhb', '123456', '1103510704@qq.com');




CREATE TABLE menu (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '菜单ID',
    name VARCHAR(50) NOT NULL COMMENT '菜单名称',
    url VARCHAR(200) DEFAULT NULL COMMENT '菜单跳转路径（可为空）',
    parent_id INT DEFAULT 0 COMMENT '父菜单ID，0表示一级菜单',
    sort_order INT DEFAULT 0 COMMENT '排序号（越小越靠前）',
    icon VARCHAR(50) DEFAULT NULL COMMENT '菜单图标（可选）'
);
-- 一级菜单
INSERT INTO menu (name, url, parent_id, sort_order) VALUES
('系统管理', NULL, 0, 1),
('学生管理', NULL, 0, 2);

-- 系统管理的子菜单
INSERT INTO menu (name, url, parent_id, sort_order) VALUES
('用户管理', 'user_list.html', 1, 1),
('角色管理', 'role_list.html', 1, 2),
('菜单管理', 'menu_list.html', 1, 3);

-- 学生管理的子菜单
INSERT INTO menu (name, url, parent_id, sort_order) VALUES
('学生列表', 'student_list.html', 2, 1),
('添加学生', 'student_add.html', 2, 2);
