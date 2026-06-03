/*
 Navicat Premium Data Transfer

 Source Server         : root
 Source Server Type    : MySQL
 Source Server Version : 80040 (8.0.40)
 Source Host           : localhost:3306
 Source Schema         : xyf_tics

 Target Server Type    : MySQL
 Target Server Version : 80040 (8.0.40)
 File Encoding         : 65001

 Date: 19/06/2025 04:26:33
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for xyf_activity
-- ----------------------------
DROP TABLE IF EXISTS `xyf_activity`;
CREATE TABLE `xyf_activity`  (
  `xyf_activity_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '活动id（唯一）',
  `xyf_activity_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '活动关联用户id',
  `xyf_activity_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '活动名称',
  `xyf_activity_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '活动类型',
  `xyf_activity_time` datetime NULL DEFAULT NULL COMMENT '活动时间',
  `xyf_activity_number` int NULL DEFAULT NULL COMMENT '活动时长',
  `xyf_activity_note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '活动备注',
  `xyf_activity_process` bigint UNSIGNED NOT NULL DEFAULT 3 COMMENT '活动状态（1:缺席，0:正常，2:迟到，3:早退）',
  `xyf_activity_process_msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '活动审核处理信息',
  `xyf_activity_process_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '审核人id',
  `xyf_activity_process_time` datetime NULL DEFAULT NULL COMMENT '活动审核处理完毕时间',
  `xyf_activity_create_time` datetime NULL DEFAULT NULL COMMENT '活动上传时间',
  `xyf_activity_alter_time` datetime NULL DEFAULT NULL COMMENT '活动最近更改时间',
  `xyf_activity_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '活动删除（1:删除，0:存在）',
  `xyf_activity_deleted_time` datetime NULL DEFAULT NULL COMMENT '活动删除时间',
  `xyf_activity_files` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '活动关联文件id',
  PRIMARY KEY (`xyf_activity_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_activity
-- ----------------------------
INSERT INTO `xyf_activity` VALUES (6, NULL, '23', '主题党日', '2025-06-13 08:00:00', 0, '3123', 2, NULL, NULL, NULL, '2025-06-17 03:40:35', NULL, '0', NULL, '0');
INSERT INTO `xyf_activity` VALUES (7, NULL, '23', '主题党日', '2025-06-13 08:00:00', 0, '3123', 1, NULL, NULL, NULL, '2025-06-17 03:40:47', NULL, '0', NULL, '0');
INSERT INTO `xyf_activity` VALUES (8, NULL, '3123', '志愿服务', '2025-06-11 08:00:00', 0, '312', 3, NULL, NULL, NULL, '2025-06-17 03:41:29', NULL, '0', NULL, '0');
INSERT INTO `xyf_activity` VALUES (9, NULL, '321', '志愿服务', '2025-06-17 11:42:59', 321, '3123', 0, NULL, NULL, NULL, '2025-06-17 03:43:02', NULL, '0', NULL, '0');
INSERT INTO `xyf_activity` VALUES (10, NULL, '312', '主题党日', '2025-06-20 08:00:00', 0, '312', 1, NULL, NULL, NULL, '2025-06-17 03:43:37', NULL, '0', NULL, '0');
INSERT INTO `xyf_activity` VALUES (11, NULL, '312', '志愿服务', '2025-06-17 11:44:02', 312, '312', 0, NULL, NULL, NULL, '2025-06-17 03:44:05', NULL, '0', NULL, '0');
INSERT INTO `xyf_activity` VALUES (12, NULL, '321', '志愿服务', '2025-05-29 08:00:00', 123, '31231', 0, NULL, NULL, NULL, '2025-06-17 03:50:46', NULL, '0', NULL, '0');
INSERT INTO `xyf_activity` VALUES (13, NULL, '321312', '主题党日', '2025-06-20 08:00:00', 4, '3213', 0, NULL, NULL, NULL, '2025-06-18 04:12:05', NULL, '0', NULL, '75');
INSERT INTO `xyf_activity` VALUES (14, NULL, '3213', '主题党日', '2025-05-28 08:00:00', 0, '3123', 1, NULL, NULL, NULL, '2025-06-18 04:18:23', NULL, '0', NULL, '0');
INSERT INTO `xyf_activity` VALUES (15, NULL, '小彬', '主题党日', '2025-06-19 08:00:00', 111, '测试萨达add', 0, NULL, NULL, NULL, '2025-06-18 04:46:30', NULL, '0', NULL, '79');
INSERT INTO `xyf_activity` VALUES (16, NULL, '321', '主题党日', '2025-06-06 08:00:00', 123, '312312', 0, NULL, NULL, NULL, '2025-06-18 23:03:41', NULL, '0', NULL, '81');

-- ----------------------------
-- Table structure for xyf_assess
-- ----------------------------
DROP TABLE IF EXISTS `xyf_assess`;
CREATE TABLE `xyf_assess`  (
  `xyf_assess_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '考核id（唯一）',
  `xyf_assess_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '考核关联用户id',
  `xyf_assess_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '考核名称',
  `xyf_assess_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '考核类型',
  `xyf_assess_number` int NULL DEFAULT NULL COMMENT '考核分数',
  `xyf_assess_note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '考核备注',
  `xyf_assess_process` bigint UNSIGNED NOT NULL DEFAULT 3 COMMENT '考核审核（1:失败，0:通过，2:审核中，3:未审核）',
  `xyf_assess_process_msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '考核审核处理信息',
  `xyf_assess_process_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '审核人id',
  `xyf_assess_process_time` datetime NULL DEFAULT NULL COMMENT '考核审核处理完毕时间',
  `xyf_assess_create_time` datetime NULL DEFAULT NULL COMMENT '考核上传时间',
  `xyf_assess_alter_time` datetime NULL DEFAULT NULL COMMENT '考核最近更改时间',
  `xyf_assess_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '考核删除（1:删除，0:存在）',
  `xyf_assess_deleted_time` datetime NULL DEFAULT NULL COMMENT '考核删除时间',
  `xyf_assess_files` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '考核关联文件id',
  PRIMARY KEY (`xyf_assess_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_assess
-- ----------------------------
INSERT INTO `xyf_assess` VALUES (4, NULL, '示欣怡', 'esse mollit aliqua', 67, 'dolore', 58, 'amet laborum', 23, NULL, NULL, NULL, '1', '2025-06-16 15:20:49', 'ex quis');

-- ----------------------------
-- Table structure for xyf_class
-- ----------------------------
DROP TABLE IF EXISTS `xyf_class`;
CREATE TABLE `xyf_class`  (
  `xyf_class_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '班级id（唯一）',
  `xyf_class_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '班级名称（唯一）',
  `xyf_class_create_time` datetime NULL DEFAULT NULL COMMENT '班级创建时间',
  `xyf_class_alter_time` datetime NULL DEFAULT NULL COMMENT '班级名称最近修改时间',
  `xyf_class_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '班级删除（1:删除，0:存在）',
  `xyf_class_deleted_time` datetime NULL DEFAULT NULL COMMENT '班级删除时间',
  PRIMARY KEY (`xyf_class_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_class
-- ----------------------------
INSERT INTO `xyf_class` VALUES (5, '移应23-1班', NULL, NULL, '1', '2025-06-17 07:12:15');
INSERT INTO `xyf_class` VALUES (6, '移应23-2班', NULL, NULL, '1', '2025-06-16 15:37:52');
INSERT INTO `xyf_class` VALUES (7, '计软23-1班', NULL, NULL, '0', NULL);
INSERT INTO `xyf_class` VALUES (8, '计软23-2班', NULL, NULL, '0', NULL);
INSERT INTO `xyf_class` VALUES (9, '计软23-3班', '2025-06-17 07:07:56', NULL, '0', NULL);
INSERT INTO `xyf_class` VALUES (10, '计软23-4班', '2025-06-17 07:08:04', NULL, '0', NULL);
INSERT INTO `xyf_class` VALUES (11, '大数据23-1班', '2025-06-17 07:08:11', NULL, '0', NULL);
INSERT INTO `xyf_class` VALUES (12, '大数据23-2班', '2025-06-17 07:08:14', NULL, '0', NULL);
INSERT INTO `xyf_class` VALUES (13, '大数据23-3班', '2025-06-17 07:08:19', NULL, '0', NULL);
INSERT INTO `xyf_class` VALUES (14, '云计算22-3', '2025-06-18 22:54:02', NULL, '0', NULL);
INSERT INTO `xyf_class` VALUES (15, '云计算23-1', '2025-06-18 22:54:11', NULL, '0', NULL);
INSERT INTO `xyf_class` VALUES (16, '云计算23-2', '2025-06-18 22:54:19', NULL, '0', NULL);
INSERT INTO `xyf_class` VALUES (17, '云计算23-4', '2025-06-18 22:54:27', NULL, '1', '2025-06-18 23:48:24');
INSERT INTO `xyf_class` VALUES (18, '云计算23-3', '2025-06-18 22:54:36', NULL, '0', NULL);


-- ----------------------------
-- Table structure for xyf_period
-- ----------------------------
DROP TABLE IF EXISTS `xyf_period`;
CREATE TABLE `xyf_period`  (
  `xyf_period_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '入党班级id（唯一）',
  `xyf_period_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '入党班级名称（唯一）',
  `xyf_period_create_time` datetime NULL DEFAULT NULL COMMENT '入党班级创建时间',
  `xyf_period_alter_time` datetime NULL DEFAULT NULL COMMENT '入党班级名称最近修改时间',
  `xyf_period_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '入党班级删除（1:删除，0:存在）',
  `xyf_period_deleted_time` datetime NULL DEFAULT NULL COMMENT '入党班级删除时间',
  PRIMARY KEY (`xyf_period_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_period
-- ----------------------------
INSERT INTO `xyf_period` VALUES (9, '计软23-3班', '2025-06-17 07:07:56', NULL, '0', NULL);
INSERT INTO `xyf_period` VALUES (10, '计软23-4班', '2025-06-17 07:08:04', NULL, '0', NULL);
INSERT INTO `xyf_period` VALUES (11, '大数据23-1班', '2025-06-17 07:08:11', NULL, '0', NULL);
INSERT INTO `xyf_period` VALUES (12, '大数据23-2班', '2025-06-17 07:08:14', NULL, '0', NULL);
INSERT INTO `xyf_period` VALUES (13, '大数据23-3班', '2025-06-17 07:08:19', NULL, '0', NULL);
INSERT INTO `xyf_period` VALUES (14, '云计算22-3', '2025-06-18 22:54:02', NULL, '0', NULL);
INSERT INTO `xyf_period` VALUES (15, '云计算23-1', '2025-06-18 22:54:11', NULL, '0', NULL);
INSERT INTO `xyf_period` VALUES (16, '云计算23-2', '2025-06-18 22:54:19', NULL, '0', NULL);
INSERT INTO `xyf_period` VALUES (17, '云计算23-4', '2025-06-18 22:54:27', NULL, '1', '2025-06-18 23:48:24');
INSERT INTO `xyf_period` VALUES (18, '云计算23-3', '2025-06-18 22:54:36', NULL, '0', NULL);



-- ----------------------------
-- Table structure for xyf_file
-- ----------------------------
DROP TABLE IF EXISTS `xyf_file`;
CREATE TABLE `xyf_file`  (
  `xyf_file_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '文件id（唯一）',
  `xyf_file_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '文件关联用户id',
  `xyf_file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文件名',
  `xyf_file_type_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文件后缀名',
  `xyf_file_size` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件大小',
  `xyf_file_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件路径',
  `xyf_file_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '文件删除（1:删除，0:存在）',
  `xyf_file_deleted_time` datetime NULL DEFAULT NULL COMMENT '文件删除时间',
  `xyf_file_is_complete` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '文件上传是否完成（1:完成，0:未完成）',
  `xyf_file_is_complete_time` datetime NULL DEFAULT NULL COMMENT '文件上传完成时间',
  `xyf_file_original_file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '原始文件名',
  PRIMARY KEY (`xyf_file_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 133 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_file
-- ----------------------------

-- ----------------------------
-- Table structure for xyf_integral
-- ----------------------------
DROP TABLE IF EXISTS `xyf_integral`;
CREATE TABLE `xyf_integral`  (
  `xyf_integral_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '积分id（唯一）',
  `xyf_integral_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '积分关联用户id',
  `xyf_integral_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '积分名称',
  `xyf_integral_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '积分类型',
  `xyf_integral_timestart` datetime NULL DEFAULT NULL COMMENT '积分时间',
  `xyf_integral_number` int NULL DEFAULT NULL COMMENT '积分分数',
  `xyf_integral_note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '积分备注',
  `xyf_integral_process` bigint UNSIGNED NOT NULL DEFAULT 3 COMMENT '积分审核（1:失败，0:通过，2:审核中，3:未审核）',
  `xyf_integral_process_msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '积分审核处理信息',
  `xyf_integral_process_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '审核人id',
  `xyf_integral_process_time` datetime NULL DEFAULT NULL COMMENT '积分审核处理完毕时间',
  `xyf_integral_create_time` datetime NULL DEFAULT NULL COMMENT '积分上传时间',
  `xyf_integral_alter_time` datetime NULL DEFAULT NULL COMMENT '积分最近更改时间',
  `xyf_integral_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '积分删除（1:删除，0:存在）',
  `xyf_integral_deleted_time` datetime NULL DEFAULT NULL COMMENT '积分删除时间',
  `xyf_integral_files` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '积分关联文件id',
  PRIMARY KEY (`xyf_integral_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_integral
-- ----------------------------
INSERT INTO `xyf_integral` VALUES (4, NULL, '鱼熙瑶', 'commodo ex aliqua consequat', '1976-09-11 09:17:28', 18, 'aliqua aute exercitation', 3, 'dolor ullamco in adipisicing', NULL, NULL, '2025-06-16 17:49:56', NULL, '1', '2025-06-16 17:52:02', 'est ipsum');

-- ----------------------------
-- Table structure for xyf_level
-- ----------------------------
DROP TABLE IF EXISTS `xyf_level`;
CREATE TABLE `xyf_level`  (
  `xyf_level_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '阶段列表id（唯一）',
  `xyf_level_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '阶段列表名称（唯一）',
  `xyf_level_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '阶段列表删除（1:删除，0:存在）',
  PRIMARY KEY (`xyf_level_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_level
-- ----------------------------
INSERT INTO `xyf_level` VALUES (11, '党校初培班', '0');
INSERT INTO `xyf_level` VALUES (12, '积极分子', '0');
INSERT INTO `xyf_level` VALUES (13, '发展对象', '0');
INSERT INTO `xyf_level` VALUES (14, '预备党员', '0');
INSERT INTO `xyf_level` VALUES (15, '正式党员', '0');

-- ----------------------------
-- Table structure for xyf_materials
-- ----------------------------
DROP TABLE IF EXISTS `xyf_materials`;
CREATE TABLE `xyf_materials`  (
  `xyf_materials_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '入党材料id（唯一）',
  `xyf_materials_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '入党材料关联用户id',
  `xyf_materials_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '入党材料名称',
  `xyf_materials_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '入党材料类型',
  `xyf_materials_note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '入党材料备注',
  `xyf_materials_process_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '审核人id',
  `xyf_materials_process` bigint UNSIGNED NOT NULL DEFAULT 3 COMMENT '入党材料审核（1:失败，0:通过，2:审核中，3:未审核）',
  `xyf_materials_process_msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '入党材料处理失败信息',
  `xyf_materials_process_time` datetime NULL DEFAULT NULL COMMENT '入党材料审核处理完毕时间',
  `xyf_materials_create_time` datetime NULL DEFAULT NULL COMMENT '入党材料上传时间',
  `xyf_materials_alter_time` datetime NULL DEFAULT NULL COMMENT '入党材料最近更改时间',
  `xyf_materials_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '入党材料删除（1:删除，0:存在）',
  `xyf_materials_deleted_time` datetime NULL DEFAULT NULL COMMENT '入党材料删除时间',
  `xyf_materials_files` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '入党材料关联文件id',
  PRIMARY KEY (`xyf_materials_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_materials
-- ----------------------------
INSERT INTO `xyf_materials` VALUES (7, NULL, '入党申请书 ', '入党申请书 ', '无', NULL, 0, NULL, NULL, '2025-06-16 18:03:42', NULL, '1', '2025-06-16 18:07:42', NULL);
INSERT INTO `xyf_materials` VALUES (8, NULL, '入党申请书（2）', '入党申请书 ', '无', NULL, 0, NULL, NULL, '2025-06-16 18:03:48', NULL, '0', NULL, NULL);
INSERT INTO `xyf_materials` VALUES (9, NULL, '入党申请书 （1）', '入党申请书 ', '测试', NULL, 0, NULL, NULL, '2025-06-16 18:03:57', NULL, '0', NULL, NULL);
INSERT INTO `xyf_materials` VALUES (10, NULL, '入党申请书 ', '入党申请书 ', '无', NULL, 0, NULL, NULL, '2025-06-16 18:04:13', NULL, '0', NULL, NULL);
INSERT INTO `xyf_materials` VALUES (11, NULL, '入党申请书 ', '入党申请书 ', '测试', NULL, 0, NULL, NULL, '2025-06-16 18:06:43', NULL, '0', NULL, NULL);
INSERT INTO `xyf_materials` VALUES (12, NULL, '入党申请书 ', '入党申请书 ', '测试', NULL, 0, '', NULL, '2025-06-16 18:07:02', NULL, '0', NULL, 'commodo aliquip cupidatat');
INSERT INTO `xyf_materials` VALUES (13, NULL, '思想汇报1', '思想汇报1', '测试', NULL, 0, NULL, NULL, '2025-06-17 12:57:18', NULL, '0', NULL, 'nulla cillum aute aliqua');
INSERT INTO `xyf_materials` VALUES (14, 612741136, '', '预备党员', '324', NULL, 0, NULL, NULL, '2025-06-19 02:08:35', NULL, '1', '2025-06-19 03:26:22', '83');
INSERT INTO `xyf_materials` VALUES (15, 612741136, '', '预备党员', '4343', NULL, 1, NULL, NULL, '2025-06-19 02:08:48', NULL, '0', NULL, '84');
INSERT INTO `xyf_materials` VALUES (16, 612741136, '转正申请书', '预备党员', '按时吃', NULL, 2, NULL, NULL, '2025-06-19 02:10:38', NULL, '0', NULL, '');
INSERT INTO `xyf_materials` VALUES (17, 612741136, '入党申请书', '预备党员', '423', NULL, 2, NULL, NULL, '2025-06-19 02:38:15', NULL, '0', NULL, '');
INSERT INTO `xyf_materials` VALUES (18, 612741136, '思想汇报1', '预备党员', '213', NULL, 0, NULL, NULL, '2025-06-19 02:40:59', NULL, '1', '2025-06-19 03:26:38', '');
INSERT INTO `xyf_materials` VALUES (19, 612741136, '转正申请书', '预备党员', '3213', NULL, 2, NULL, NULL, '2025-06-19 03:28:55', NULL, '0', NULL, '85');
INSERT INTO `xyf_materials` VALUES (20, 612741136, '入党申请书', '预备党员', '3123', NULL, 1, NULL, NULL, '2025-06-19 03:29:02', NULL, '0', NULL, '');

-- ----------------------------
-- Table structure for xyf_materialslist
-- ----------------------------
DROP TABLE IF EXISTS `xyf_materialslist`;
CREATE TABLE `xyf_materialslist`  (
  `xyf_materialslist_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '材料列表id（唯一）',
  `xyf_materialslist_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '材料列表名称（唯一）',
  `xyf_materialslist_level` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '入党阶段',
  `xyf_materialslist_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '材料列表删除（1:删除，0:存在）',
  PRIMARY KEY (`xyf_materialslist_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_materialslist
-- ----------------------------
INSERT INTO `xyf_materialslist` VALUES (5, '积极分子思想汇报1', '发展对象', '1');
INSERT INTO `xyf_materialslist` VALUES (6, '积极分子思想汇报2', '发展对象', '0');
INSERT INTO `xyf_materialslist` VALUES (7, '积极分子思想汇报3', '积极分子', '0');
INSERT INTO `xyf_materialslist` VALUES (8, '入党申请书', '积极分子', '0');
INSERT INTO `xyf_materialslist` VALUES (9, '转正申请书', '预备党员', '0');
INSERT INTO `xyf_materialslist` VALUES (10, '思想汇报2', '积极分子', '0');
INSERT INTO `xyf_materialslist` VALUES (11, '思想汇报1', '党校初陪班', '0');
INSERT INTO `xyf_materialslist` VALUES (12, '思想汇报2', '预备党员', '0');
INSERT INTO `xyf_materialslist` VALUES (13, '思想汇报4', '预备党员', '0');
INSERT INTO `xyf_materialslist` VALUES (14, '3123', '预备党员', '1');
INSERT INTO `xyf_materialslist` VALUES (15, '312345324', '预备党员', '1');
INSERT INTO `xyf_materialslist` VALUES (16, '312312312', '预备党员', '1');
INSERT INTO `xyf_materialslist` VALUES (17, '21', '预备党员', '1');
INSERT INTO `xyf_materialslist` VALUES (18, '3131', '预备党员', '1');

-- ----------------------------
-- Table structure for xyf_points
-- ----------------------------
DROP TABLE IF EXISTS `xyf_points`;
CREATE TABLE `xyf_points`  (
  `xyf_points_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '积分id（唯一）',
  `xyf_points_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '积分类型',
  `xyf_points_number` int NULL DEFAULT NULL COMMENT '积分分数',
  `xyf_points_note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '积分备注',
  `xyf_points_process` bigint UNSIGNED NOT NULL DEFAULT 3 COMMENT '积分审核（1:失败，0:通过，2:审核中，3:未审核）',
  `xyf_points_process_msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '积分审核处理信息',
  `xyf_points_process_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '审核人id',
  `xyf_points_process_time` datetime NULL DEFAULT NULL COMMENT '积分审核处理完毕时间',
  `xyf_points_create_time` datetime NULL DEFAULT NULL COMMENT '积分上传时间',
  `xyf_points_alter_time` datetime NULL DEFAULT NULL COMMENT '积分最近更改时间',
  `xyf_points_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '积分删除（1:删除，0:存在）',
  `xyf_points_deleted_time` datetime NULL DEFAULT NULL COMMENT '积分删除时间',
  `xyf_points_files` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '积分关联文件id',
  `xyf_points_user_id` bigint NULL DEFAULT NULL COMMENT '积分绑定用户id',
  PRIMARY KEY (`xyf_points_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_points
-- ----------------------------
INSERT INTO `xyf_points` VALUES (4, '发挥作用方面——积极配合支部各项党务工作', 85, 'Ut', 0, NULL, NULL, NULL, '2025-06-17 13:12:51', NULL, '0', NULL, '23', NULL);
INSERT INTO `xyf_points` VALUES (5, '发挥作用方面——积极配合支部各项党务工作', 85, 'Ut', 0, NULL, NULL, NULL, '2025-06-17 13:13:02', NULL, '0', NULL, '23', NULL);

-- ----------------------------
-- Table structure for xyf_tokens
-- ----------------------------
DROP TABLE IF EXISTS `xyf_tokens`;
CREATE TABLE `xyf_tokens`  (
  `xyf_tokens_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'token id（唯一）',
  `xyf_tokens_tokenkey` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'token',
  `xyf_tokens_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT 'token关联userId',
  `xyf_tokens_create_time` datetime NULL DEFAULT NULL COMMENT 'token创建时间',
  `xyf_tokens_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '删除:1，未删除:0',
  `xyf_tokens_deleted_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  PRIMARY KEY (`xyf_tokens_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 87 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_tokens
-- ----------------------------

-- ----------------------------
-- Table structure for xyf_training
-- ----------------------------
DROP TABLE IF EXISTS `xyf_training`;
CREATE TABLE `xyf_training`  (
  `xyf_training_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '培训id（唯一）',
  `xyf_training_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '培训关联用户id',
  `xyf_training_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '培训名称',
  `xyf_training_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '培训类型',
  `xyf_training_timestart` datetime NULL DEFAULT NULL COMMENT '培训开始时间',
  `xyf_training_timeend` datetime NULL DEFAULT NULL COMMENT '培训结束时间',
  `xyf_training_number` int NULL DEFAULT NULL COMMENT '培训课时',
  `xyf_training_note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '培训备注',
  `xyf_training_process` bigint UNSIGNED NOT NULL DEFAULT 3 COMMENT '培训审核（1:失败，0:通过，2:审核中，3:未审核）',
  `xyf_training_process_msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '培训审核处理信息',
  `xyf_training_process_user_id` bigint UNSIGNED NULL DEFAULT NULL COMMENT '审核人id',
  `xyf_training_process_time` datetime NULL DEFAULT NULL COMMENT '培训审核处理完毕时间',
  `xyf_training_create_time` datetime NULL DEFAULT NULL COMMENT '培训上传时间',
  `xyf_training_alter_time` datetime NULL DEFAULT NULL COMMENT '培训最近更改时间',
  `xyf_training_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '培训删除（1:删除，0:存在）',
  `xyf_training_deleted_time` datetime NULL DEFAULT NULL COMMENT '培训删除时间',
  `xyf_training_files` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '培训关联文件id',
  PRIMARY KEY (`xyf_training_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_training
-- ----------------------------
INSERT INTO `xyf_training` VALUES (4, NULL, '杞红', 'labore ut fugiat incididunt', '1994-11-08 15:01:27', '1987-09-30 12:27:06', 3, 'sit amet', 16, NULL, NULL, NULL, '2025-06-17 01:07:39', NULL, '0', NULL, '57');
INSERT INTO `xyf_training` VALUES (5, NULL, '白奕辰', 'et Duis fugiat qui consectetur', '2001-10-30 22:17:18', '2016-03-23 02:02:04', 24, 'Excepteur', 53, NULL, NULL, NULL, '2025-06-17 01:07:54', NULL, '0', NULL, '96');

-- ----------------------------
-- Table structure for xyf_upload
-- ----------------------------
DROP TABLE IF EXISTS `xyf_upload`;
CREATE TABLE `xyf_upload`  (
  `xyf_upload_id` bigint NOT NULL AUTO_INCREMENT,
  `xyf_upload_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `xyf_upload_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `xyf_upload_oldName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `xyf_upload_create_time` datetime NULL DEFAULT NULL,
  `xyf_upload_update_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`xyf_upload_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 86 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_upload
-- ----------------------------
INSERT INTO `xyf_upload` VALUES (36, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-18-f2baac02-0fec-4055-97b8-902afb91d76b.png', '上传模板', '屏幕截图 2025-03-09 205701.png', '2025-06-18 01:46:14', '2025-06-18 01:46:14');
INSERT INTO `xyf_upload` VALUES (54, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-18-12b326c3-1e4e-476d-b2e8-0eb8b99aa393.png', '上传模板', '屏幕截图 2025-02-28 161543.png', '2025-06-18 02:23:23', '2025-06-18 02:23:23');
INSERT INTO `xyf_upload` VALUES (55, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-18-97665ef1-8bd2-49ff-995c-ebd39fc402ad.png', '上传模板', '屏幕截图+2025-04-24+122805.png', '2025-06-18 02:44:48', '2025-06-18 02:44:48');
INSERT INTO `xyf_upload` VALUES (56, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-18-0146e0c6-6bfd-4fe7-8b19-3be6c9d094a5.jpg', '上传模板', '2ce04e5b5550e0a1d5b966324496dbb2.jpg', '2025-06-18 03:33:51', '2025-06-18 03:33:51');
INSERT INTO `xyf_upload` VALUES (57, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-18-5fb807f3-c411-4793-b0ae-97da265800c6.png', '上传模板', '屏幕截图 2025-02-28 161543.png', '2025-06-18 03:45:50', '2025-06-18 03:45:50');
INSERT INTO `xyf_upload` VALUES (58, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-18-d8fba376-05c8-4536-a329-83d2338bcc57.png', '上传模板', '屏幕截图 2025-03-09 205701.png', '2025-06-18 03:46:11', '2025-06-18 03:46:11');
INSERT INTO `xyf_upload` VALUES (63, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-18-4c68d0fd-c8a9-4d63-9176-43ea66777f78.png', '上传模板', '屏幕截图 2025-04-24 122954.png', '2025-06-18 03:55:30', '2025-06-18 03:55:30');
INSERT INTO `xyf_upload` VALUES (79, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-18-442bbfdb-3fe0-4fc5-a08f-f68bd19554a6.png', '上传模板', '屏幕截图 2025-04-24 122749.png', '2025-06-18 04:46:29', '2025-06-18 04:46:29');
INSERT INTO `xyf_upload` VALUES (80, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-18-675e18ce-5c47-47ce-93b3-8c910dc9e8ec.png', '上传模板', '屏幕截图 2025-04-24 121856.png', '2025-06-18 23:03:25', '2025-06-18 23:03:25');
INSERT INTO `xyf_upload` VALUES (82, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-19-4248354c-02a2-4145-8db0-126df17139bd.png', '上传模板', '屏幕截图 2025-04-24 122805.png', '2025-06-19 02:07:28', '2025-06-19 02:07:28');
INSERT INTO `xyf_upload` VALUES (83, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-19-ea94de2e-116b-41d7-a7fb-9004debc5133.png', '上传模板', '屏幕截图 2025-04-24 123007.png', '2025-06-19 02:08:34', '2025-06-19 02:08:34');
INSERT INTO `xyf_upload` VALUES (84, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-19-1d4207ec-018b-4b8e-a7e2-eec11c9f479e.png', '上传模板', '屏幕截图 2025-04-24 123003.png', '2025-06-19 02:08:47', '2025-06-19 02:08:47');
INSERT INTO `xyf_upload` VALUES (85, 'D:\\personalCode\\activemq-learn\\file-upload-learn\\src\\main\\resources\\upload\\2025-06-19-7f5ed741-02e4-446b-bc30-bc5b59601028.png', '上传模板', '屏幕截图 2025-04-24 123033.png', '2025-06-19 03:28:54', '2025-06-19 03:28:54');

-- ----------------------------
-- Table structure for xyf_user

-- ----------------------------
DROP TABLE IF EXISTS `xyf_user`;
CREATE TABLE `xyf_user`  (
  `xyf_user_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '用户学号（唯一）',
  `xyf_user_username` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名称（唯一）',
  `xyf_user_password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户密码',
  `xyf_user_real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `xyf_user_gender` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '身份证性别（1:男，2:女）',
  `xyf_user_native_place` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '身份证籍贯',
  `xyf_user_number` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '身份证号码（唯一）',
  `xyf_user_phone_number` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电话号码',
  `xyf_user_introducer1` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '入党介绍人1',
  `xyf_user_introducer2` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '入党介绍人2',
  `xyf_user_email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `xyf_user_nation` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '民族',
  `xyf_user_identity` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户政治面貌',
  `xyf_user_level` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户入党阶段',
  `xyf_user_power` int UNSIGNED NOT NULL DEFAULT 1 COMMENT '用户权限（3:管理员，2:学生党员管理员，1:入党申请人，0:冻结，默认:1）',
  `xyf_user_class` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '暂无' COMMENT '用户班级',
  `xyf_user_period` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '暂无' COMMENT '党校班级',
  `xyf_user_create_time` datetime NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '用户创建时间',
  `xyf_user_alter_timeapply` datetime NULL DEFAULT NULL COMMENT '递交申请书时间',
  `xyf_user_alter_timeactivists` datetime NULL DEFAULT NULL COMMENT '积极分子确定时间',
  `xyf_user_alter_timedevelopment` datetime NULL DEFAULT NULL COMMENT '发展对象时间',
  `xyf_user_alter_timepreparation` datetime NULL DEFAULT NULL COMMENT '预备党员时间',
  `xyf_user_alter_timeparty` datetime NULL DEFAULT NULL COMMENT '正式党员时间',
  `xyf_user_alter_time` datetime NULL DEFAULT NULL COMMENT '最近修改时间',
  `xyf_user_activity_time` datetime NULL DEFAULT NULL COMMENT '用户最近活动时间',
  `xyf_user_deleted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '用户账号删除（1:删除，0:存在）',
  `xyf_user_deleted_time` datetime NULL DEFAULT NULL COMMENT '用户账号删除时间',
  `xyf_user_file_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户文件路径',
  `xyf_user_file_cache_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户文件缓存路径',
  `xyf_user_introduce` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户个人简介',
  `xyf_user_init` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '用户第一次登录（1:否，0:是）',
  PRIMARY KEY (`xyf_user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 612741137 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xyf_user
-- ----------------------------
INSERT INTO `xyf_user` VALUES (612741123, 'admin', 'e10adc3949ba59abbe56e057f20f883e', '窦馨羽', '\0', 'hn', NULL, '079 7376 7771', NULL, NULL, 'fextfv.poy55@hotmail.com', NULL, '0', '正式党员', 3, '暂无',NULL, '2022-09-01 00:00:00', '2022-12-01 00:00:00', '2023-03-01 00:00:00', '2023-06-01 00:00:00', '2023-09-01 00:00:00', '2024-06-01 00:00:00', NULL, NULL, '0', NULL, NULL, NULL, NULL, '1');
INSERT INTO `xyf_user` VALUES (612741124, '衡国栋', 'e10adc3949ba59abbe56e057f20f883e', '衡国栋', NULL, NULL, NULL, '85215315269', NULL, NULL, 'kutqrx87@outlook.com', NULL, '0', '正式党员', 1, '暂无',NULL, '2022-09-01 00:00:00', '2022-12-01 00:00:00', '2023-03-01 00:00:00', '2023-06-01 00:00:00', '2023-09-01 00:00:00', '2024-06-01 00:00:00', NULL, NULL, '0', NULL, NULL, NULL, NULL, '0');
INSERT INTO `xyf_user` VALUES (612741125, 'user6', 'e10adc3949ba59abbe56e057f20f883e', '朴宇轩', NULL, NULL, NULL, '36242476269', NULL, NULL, 'fgpsbt_rre@sohu.com', NULL, '0', '积极分子', 1, '暂无',NULL, '2022-09-01 00:00:00', '2022-12-01 00:00:00', NULL,NULL,NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, '0');
INSERT INTO `xyf_user` VALUES (612741132, 'user1', 'e10adc3949ba59abbe56e057f20f883e', '萨达', '1', NULL, '321321321321312321', '19918721778', '第三方', '发', '213043449@qq.com', '汉', '群众', '预备党员', 1, '计软23-1班',NULL, '2022-09-01 00:00:00', '2022-12-01 00:00:00', '2023-06-01 00:00:00', '2023-09-01 00:00:00', '2024-06-01 00:00:00', NULL, NULL, NULL, '0', NULL, NULL, NULL, 'VSv34234 色粉', '1');
INSERT INTO `xyf_user` VALUES (612741134, 'user2', 'e10adc3949ba59abbe56e057f20f883e', '小明', '\0', '湖南如此', '213123124254436554', '19918721778', NULL, NULL, '3213@qq.com', '汉', '共青团员', '发展对象', 1, '计软23-2班',NULL, '2022-09-01 00:00:00', '2022-12-01 00:00:00', '2023-03-01 00:00:00', '2023-06-01 00:00:00', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, '擦完', '1');
INSERT INTO `xyf_user` VALUES (612741136, 'user', 'e10adc3949ba59abbe56e057f20f883e', '爱的速递', '\0', NULL, NULL, '19918721778', NULL, NULL, '3213@qq.com', '汉', '共青团员', '预备党员', 1, '计软23-2班',NULL, '2022-09-01 00:00:00', '2022-12-01 00:00:00', '2023-03-01 00:00:00', '2023-06-01 00:00:00', '2023-09-01 00:00:00', NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, '1');

SET FOREIGN_KEY_CHECKS = 1;
