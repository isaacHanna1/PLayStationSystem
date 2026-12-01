-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 31, 2026 at 10:10 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `playstation`
--

-- --------------------------------------------------------

--
-- Table structure for table `actions`
--

CREATE TABLE `actions` (
                           `id` int(12) NOT NULL,
                           `actionDate` varchar(15) NOT NULL,
                           `actionTime` varchar(15) NOT NULL,
                           `details` varchar(260) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `actions`
--

INSERT INTO `actions` (`id`, `actionDate`, `actionTime`, `details`) VALUES
                                                                        (1, '2026-01-31', '12:33:50', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (2, '2026-01-31', '12:54:17', 'isaacقام باضافة غرفة جديدة'),
                                                                        (3, '2026-01-31', '12:54:25', 'isaacقام باضافة غرفة جديدة'),
                                                                        (4, '2026-01-31', '12:54:27', 'isaacقام باضافة غرفة جديدة'),
                                                                        (5, '2026-01-31', '12:54:32', 'isaacقام باضافة غرفة جديدة'),
                                                                        (6, '2026-01-31', '01:20:46', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (7, '2026-01-31', '02:30:05', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (8, '2026-01-31', '02:45:08', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (9, '2026-01-31', '02:53:57', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (10, '2026-01-31', '03:08:01', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (11, '2026-01-31', '03:13:16', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (12, '2026-01-31', '03:19:31', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (13, '2026-01-31', '03:23:58', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (14, '2026-01-31', '03:28:07', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (15, '2026-01-31', '05:59:59', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (16, '2026-01-31', '06:12:37', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (17, '2026-01-31', '06:16:50', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (18, '2026-02-08', '07:00:52', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (19, '2026-02-08', '07:43:18', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (20, '2026-02-08', '07:53:19', 'تمت اضافة حساب جديد بأسم a'),
                                                                        (21, '2026-02-08', '07:54:04', 'تم تسجيل الدخول الي السيستم من قبل a'),
                                                                        (22, '2026-02-08', '07:56:35', 'تم تسجيل الدخول الي السيستم من قبل isaac'),
                                                                        (23, '2026-02-08', '08:00:31', 'isaacقام باضافة قسم جديد'),
                                                                        (24, '2026-02-08', '08:01:01', 'isaacقام باضافة غرفة جديدة');

-- --------------------------------------------------------

--
-- Table structure for table `cafebuydetails`
--

CREATE TABLE `cafebuydetails` (
                                  `id` int(11) NOT NULL,
                                  `receiptNumber` int(11) NOT NULL,
                                  `itemCode` int(11) NOT NULL,
                                  `quantity` float NOT NULL,
                                  `buyPrice` float NOT NULL,
                                  `payPrice` float NOT NULL,
                                  `repository_id` int(12) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `cafebuydetails`
--

INSERT INTO `cafebuydetails` (`id`, `receiptNumber`, `itemCode`, `quantity`, `buyPrice`, `payPrice`, `repository_id`) VALUES
                                                                                                                          (1, 1, 1001001, 10, 9, 10, 1),
                                                                                                                          (2, 1, 1001002, 10, 6, 7, 1),
                                                                                                                          (3, 1, 1001003, 10, 9, 10, 1),
                                                                                                                          (4, 1, 1001004, 10, 9, 10, 1),
                                                                                                                          (5, 1, 1001005, 10, 9, 10, 1),
                                                                                                                          (6, 1, 1001006, 10, 8, 12, 1),
                                                                                                                          (7, 1, 1001007, 10, 10, 15, 1),
                                                                                                                          (8, 1, 1001008, 10, 15, 17, 1),
                                                                                                                          (9, 2, 1001001, 10, 9, 10, 1),
                                                                                                                          (10, 2, 1001002, 10, 6, 7, 1),
                                                                                                                          (11, 2, 1001003, 10, 9, 10, 1),
                                                                                                                          (12, 2, 1001004, 10, 9, 10, 1),
                                                                                                                          (13, 2, 1001005, 10, 9, 10, 1),
                                                                                                                          (14, 2, 1001006, 10, 8, 12, 1),
                                                                                                                          (15, 2, 1001007, 10, 10, 15, 1),
                                                                                                                          (16, 2, 1001008, 10, 15, 17, 1),
                                                                                                                          (17, 3, 1001001, 10, 9, 10, 1);

-- --------------------------------------------------------

--
-- Table structure for table `cafebuymaininfo`
--

CREATE TABLE `cafebuymaininfo` (
                                   `id` int(12) NOT NULL,
                                   `receiptNumber` int(12) NOT NULL,
                                   `userId` int(12) NOT NULL,
                                   `date` varchar(20) NOT NULL,
                                   `transactionNumber` int(12) NOT NULL,
                                   `supplierId` int(12) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `cafebuymaininfo`
--

INSERT INTO `cafebuymaininfo` (`id`, `receiptNumber`, `userId`, `date`, `transactionNumber`, `supplierId`) VALUES
                                                                                                               (1, 1, 5, '2025-12-29', 1000, 15),
                                                                                                               (2, 2, 5, '2026-01-31', 1001, 15),
                                                                                                               (3, 3, 5, '2026-01-31', 1002, 15);

-- --------------------------------------------------------

--
-- Table structure for table `cafeitem`
--

CREATE TABLE `cafeitem` (
                            `id` int(12) NOT NULL,
                            `itemCode` int(12) NOT NULL,
                            `secction_id` int(12) NOT NULL,
                            `item_name` varchar(60) NOT NULL,
                            `itemBuy` float NOT NULL,
                            `itemPrice` float NOT NULL,
                            `notificatioNumber` int(5) NOT NULL DEFAULT 5
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `cafeitem`
--

INSERT INTO `cafeitem` (`id`, `itemCode`, `secction_id`, `item_name`, `itemBuy`, `itemPrice`, `notificatioNumber`) VALUES
                                                                                                                       (1, 1001001, 1, 'شبسي ب 10', 9, 10, 10),
                                                                                                                       (2, 1001002, 1, 'شبسي ب 7', 6, 7, 10),
                                                                                                                       (3, 1001003, 1, 'ويندوز', 9, 10, 10),
                                                                                                                       (4, 1001004, 4, 'بسكوت اوريو', 9, 10, 10),
                                                                                                                       (5, 1001005, 4, 'مولتو', 9, 10, 10),
                                                                                                                       (6, 1001006, 2, 'شاي', 8, 12, 10),
                                                                                                                       (7, 1001007, 2, 'نسكافية', 10, 15, 10),
                                                                                                                       (8, 1001008, 3, 'بيبسي كانز', 15, 17, 12);

-- --------------------------------------------------------

--
-- Table structure for table `cafesection`
--

CREATE TABLE `cafesection` (
                               `id` int(12) NOT NULL,
                               `cafeSectionName` varchar(60) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `cafesection`
--

INSERT INTO `cafesection` (`id`, `cafeSectionName`) VALUES
                                                        (4, 'بسكوت'),
                                                        (1, 'شبسي'),
                                                        (2, 'مشروبات ساخنة'),
                                                        (3, 'مشروبات غازية');

-- --------------------------------------------------------

--
-- Table structure for table `companydata`
--

CREATE TABLE `companydata` (
                               `id` int(12) NOT NULL,
                               `company_name` varchar(50) NOT NULL,
                               `address` varchar(100) NOT NULL,
                               `tel` varchar(15) NOT NULL,
                               `welcomeMessage` varchar(200) NOT NULL,
                               `tailMessage` varchar(200) NOT NULL,
                               `logoPicturePAth` varchar(200) NOT NULL,
                               `facebookLink` varchar(240) NOT NULL,
                               `instgramLink` varchar(240) NOT NULL,
                               `user_id` int(12) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `companydata`
--

INSERT INTO `companydata` (`id`, `company_name`, `address`, `tel`, `welcomeMessage`, `tailMessage`, `logoPicturePAth`, `facebookLink`, `instgramLink`, `user_id`) VALUES
    (1, 'المريخ', '30 شارع الميهلمي', '01205214283', 'اهلا بيكم في بيتكم', 'اهلا بيكم 2', 'C:\\Users\\Seha\\Desktop\\isaac-removebg-preview.png', 'www.facebook.com', 'www.instgram.com', 5);

-- --------------------------------------------------------

--
-- Table structure for table `customerreceiptdetailedinfo`
--

CREATE TABLE `customerreceiptdetailedinfo` (
                                               `id` int(12) NOT NULL,
                                               `receiptNumber` int(12) NOT NULL,
                                               `itemCode` int(12) NOT NULL,
                                               `quantity` float NOT NULL,
                                               `buyPrice` float NOT NULL,
                                               `payPrice` float NOT NULL,
                                               `repositiry_id` int(12) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `customerreceiptdetailedinfo`
--

INSERT INTO `customerreceiptdetailedinfo` (`id`, `receiptNumber`, `itemCode`, `quantity`, `buyPrice`, `payPrice`, `repositiry_id`) VALUES
                                                                                                                                       (1, 1, 1001001, 1, 9, 10, 1),
                                                                                                                                       (2, 2, 1001001, 1, 9, 10, 1),
                                                                                                                                       (3, 3, 1001002, 1, 6, 7, 1),
                                                                                                                                       (4, 3, 1001001, 1, 9, 10, 1),
                                                                                                                                       (5, 4, 1001005, 1, 9, 10, 1),
                                                                                                                                       (6, 4, 1001001, 1, 9, 10, 1),
                                                                                                                                       (7, 4, 1001007, 1, 10, 15, 1),
                                                                                                                                       (8, 5, 1001008, 1, 15, 17, 1),
                                                                                                                                       (9, 3, 1001008, 1, 15, 17, 1),
                                                                                                                                       (10, 6, 1001001, 1, 9, 10, 1),
                                                                                                                                       (11, 7, 1001007, 1, 10, 15, 1),
                                                                                                                                       (12, 8, 1001005, 1, 9, 10, 1),
                                                                                                                                       (13, 9, 1001006, 1, 8, 12, 1),
                                                                                                                                       (14, 9, 1001006, 1, 8, 12, 1),
                                                                                                                                       (15, 10, 1001006, 1, 8, 12, 1),
                                                                                                                                       (16, 10, 1001001, 1, 9, 10, 1),
                                                                                                                                       (17, 10, 1001002, 1, 6, 7, 1),
                                                                                                                                       (18, 11, 1001005, 1, 9, 10, 1),
                                                                                                                                       (21, 11, 1001007, 1, 10, 15, 1),
                                                                                                                                       (22, 12, 1001004, 1, 9, 10, 1),
                                                                                                                                       (23, 12, 1001006, 1, 8, 12, 1),
                                                                                                                                       (24, 13, 1001004, 1, 9, 10, 1);

-- --------------------------------------------------------

--
-- Table structure for table `customerreceiptmaininfo`
--

CREATE TABLE `customerreceiptmaininfo` (
                                           `id` int(12) NOT NULL,
                                           `receiptNumber` int(12) NOT NULL,
                                           `transactionNumber` int(12) NOT NULL,
                                           `user_id` int(12) NOT NULL,
                                           `date` varchar(15) NOT NULL,
                                           `player_id` int(12) NOT NULL,
                                           `customer_account_id` int(12) DEFAULT NULL,
                                           `payment_method` varchar(10) DEFAULT NULL,
                                           `payment_status` varchar(20) NOT NULL DEFAULT 'UNPAID',
                                           `paid_amount` float NOT NULL DEFAULT 0,
                                           `remaining_amount` float NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `customerreceiptmaininfo`
--

INSERT INTO `customerreceiptmaininfo` (`id`, `receiptNumber`, `transactionNumber`, `user_id`, `date`, `player_id`) VALUES
                                                                                                                       (1, 1, 1000, 5, '2026-01-31', 16),
                                                                                                                       (2, 2, 1003, 5, '2026-01-31', 19),
                                                                                                                       (3, 3, 1004, 5, '2026-01-31', 16),
                                                                                                                       (4, 4, 999, 5, '2026-01-31', 21),
                                                                                                                       (5, 5, 998, 5, '2026-01-31', 4),
                                                                                                                       (6, 6, 1005, 5, '2026-01-31', 17),
                                                                                                                       (7, 7, 1009, 5, '2026-01-31', 17),
                                                                                                                       (8, 8, 997, 5, '2026-02-08', 21),
                                                                                                                       (9, 9, 1024, 5, '2026-02-08', 17),
                                                                                                                       (10, 10, 996, 5, '2026-02-08', 22),
                                                                                                                       (11, 11, 995, 5, '2026-02-08', 21),
                                                                                                                       (12, 12, 994, 5, '2026-02-08', 4),
                                                                                                                       (13, 13, 993, 5, '2026-02-08', 4);

-- --------------------------------------------------------

--
-- Table structure for table `enteroutmoney`
--

CREATE TABLE `enteroutmoney` (
                                 `id` int(12) NOT NULL,
                                 `transactionNumber` int(12) NOT NULL,
                                 `total` float NOT NULL,
                                 `safty_id` int(12) NOT NULL,
                                 `user_id` int(12) NOT NULL,
                                 `date` varchar(12) NOT NULL,
                                 `account_id` int(12) NOT NULL,
                                 `details` varchar(255) NOT NULL,
                                 `id_lifeCustomerId` int(12) NOT NULL,
                                 `payment_method` varchar(10) DEFAULT NULL,
                                 `source_account_key` varchar(50) DEFAULT NULL,
                                 `is_reversed` tinyint(1) NOT NULL DEFAULT 0,
                                 `reversed_transaction_id` int(12) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `enteroutmoney`
--

INSERT INTO `enteroutmoney` (`id`, `transactionNumber`, `total`, `safty_id`, `user_id`, `date`, `account_id`, `details`, `id_lifeCustomerId`) VALUES
                                                                                                                                                  (1, 11, 750, 1, 5, '2026-01-31', 14, ' استلام النقدية من حساب راس مال المشروع', 2),
                                                                                                                                                  (2, 11, 90, 1, 5, '2026-01-31', 14, ' استلام النقدية من حساب راس مال المشروع', 4),
                                                                                                                                                  (3, 556, -840, 1, 5, '2026-01-31', 15, 'صرف نقدي ', 5),
                                                                                                                                                  (4, 11, 2, 1, 5, '2026-01-31', 17, ' استلام النقدية من حساب 4-2', 7),
                                                                                                                                                  (5, 11, 53, 1, 5, '2026-01-31', 16, ' استلام النقدية من حساب 4-1', 10),
                                                                                                                                                  (6, 11, 37, 1, 5, '2026-01-31', 18, ' استلام النقدية من حساب 5-1', 12),
                                                                                                                                                  (7, 11, 14, 1, 5, '2026-01-31', 19, ' استلام النقدية من حساب 5-2', 15),
                                                                                                                                                  (8, 998, 17, 1, 5, '2026-01-31', 31, 'كاش مشتريات من مخزون مباشر  ', 17),
                                                                                                                                                  (9, 999, 35, 1, 5, '2026-01-31', 21, 'طاولة 1حساب طاولة', 19),
                                                                                                                                                  (10, 11, 10, 1, 5, '2026-01-31', 17, ' استلام النقدية من حساب 4-2', 22),
                                                                                                                                                  (11, 11, 51, 1, 5, '2026-01-31', 16, ' استلام النقدية من حساب 4-1', 25),
                                                                                                                                                  (12, 11, 2, 1, 5, '2026-01-31', 16, ' استلام النقدية من حساب 4-1', 27),
                                                                                                                                                  (13, 11, 98, 1, 5, '2026-01-31', 16, ' استلام النقدية من حساب 4-1', 29),
                                                                                                                                                  (14, 11, 113, 1, 5, '2026-01-31', 17, ' استلام النقدية من حساب 4-2', 31),
                                                                                                                                                  (15, 11, 0, 1, 5, '2026-01-31', 16, ' استلام النقدية من حساب 4-1', 33),
                                                                                                                                                  (16, 11, 17, 1, 5, '2026-01-31', 17, ' استلام النقدية من حساب 4-2', 36),
                                                                                                                                                  (17, 11, 3, 1, 5, '2026-01-31', 20, ' استلام النقدية من حساب 5-3', 39),
                                                                                                                                                  (18, 11, 12, 1, 5, '2026-01-31', 18, ' استلام النقدية من حساب 5-1', 41),
                                                                                                                                                  (19, 11, 9, 1, 5, '2026-01-31', 16, ' استلام النقدية من حساب 4-1', 43),
                                                                                                                                                  (20, 11, 2, 1, 5, '2026-01-31', 16, ' استلام النقدية من حساب 4-1', 45),
                                                                                                                                                  (21, 11, 3, 1, 5, '2026-01-31', 17, ' استلام النقدية من حساب 4-2', 47),
                                                                                                                                                  (22, 11, 8, 1, 5, '2026-01-31', 18, ' استلام النقدية من حساب 5-1', 49),
                                                                                                                                                  (23, 11, 16, 1, 5, '2026-01-31', 20, ' استلام النقدية من حساب 5-3', 51),
                                                                                                                                                  (24, 11, 19, 1, 5, '2026-01-31', 19, ' استلام النقدية من حساب 5-2', 53),
                                                                                                                                                  (25, 11, 3, 1, 5, '2026-02-08', 18, ' استلام النقدية من حساب 5-1', 55),
                                                                                                                                                  (26, 11, 4, 1, 5, '2026-02-08', 16, ' استلام النقدية من حساب 4-1', 57),
                                                                                                                                                  (27, 11, 4, 1, 5, '2026-02-08', 17, ' استلام النقدية من حساب 4-2', 59),
                                                                                                                                                  (28, 997, 10, 1, 5, '2026-02-08', 21, 'طاولة 1حساب طاولة', 61),
                                                                                                                                                  (29, 11, 10, 1, 5, '2026-02-08', 22, ' استلام النقدية من حساب طاولة 2', 62),
                                                                                                                                                  (30, 996, 19, 1, 5, '2026-02-08', 22, 'طاولة 2حساب طاولة', 64),
                                                                                                                                                  (31, 994, 22, 1, 5, '2026-02-08', 31, 'كاش مشتريات من مخزون مباشر  ', 66),
                                                                                                                                                  (32, 995, 25, 1, 5, '2026-02-08', 21, 'طاولة 1حساب طاولة', 68),
                                                                                                                                                  (33, 993, 10, 1, 5, '2026-02-08', 31, 'كاش مشتريات من مخزون مباشر  ', 70),
                                                                                                                                                  (34, 11, 26, 1, 5, '2026-02-08', 17, ' استلام النقدية من حساب 4-2', 73),
                                                                                                                                                  (35, 11, 3, 1, 5, '2026-02-08', 16, ' استلام النقدية من حساب 4-1', 75),
                                                                                                                                                  (36, 11, 2, 1, 5, '2026-02-08', 23, ' استلام النقدية من حساب احمد الحلاق', 77);

-- --------------------------------------------------------

--
-- Table structure for table `equimpent`
--

CREATE TABLE `equimpent` (
                             `id` int(12) NOT NULL,
                             `Code` int(12) NOT NULL,
                             `EquimpentName` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `father`
--

CREATE TABLE `father` (
                          `ID` int(12) NOT NULL,
                          `Name` varchar(50) NOT NULL,
                          `account_code` varchar(20) DEFAULT NULL,
                          `account_category` varchar(30) NOT NULL DEFAULT 'GENERAL',
                          `account_status` varchar(20) NOT NULL DEFAULT 'ACTIVE',
                          `system_account_key` varchar(50) DEFAULT NULL,
                          `display_order` int(12) NOT NULL DEFAULT 0,
                          `description` varchar(255) DEFAULT NULL,
                          UNIQUE KEY `uk_father_account_code` (`account_code`),
                          UNIQUE KEY `uk_father_system_key` (`system_account_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `father`
--

INSERT INTO `father` (`ID`, `Name`, `account_code`, `account_category`, `account_status`, `system_account_key`, `display_order`, `description`) VALUES
                                        (1, 'ارباح', '4000', 'REVENUE', 'ACTIVE', 'MAIN_REVENUE', 30, 'حسابات ايرادات النشاط'),
                                        (2, 'العملاء', '1200', 'CUSTOMER_DEBT', 'ACTIVE', 'CUSTOMER_DEBT', 20, 'حسابات العملاء والمديونيات'),
                                        (3, 'الخزينة', '1000', 'CASH', 'ACTIVE', 'MAIN_CASH', 10, 'حسابات النقدية والخزائن'),
                                        (4, 'المصروفات', '5000', 'EXPENSE', 'ACTIVE', 'MAIN_EXPENSE', 40, 'حسابات المصروفات'),
                                        (5, 'الموردين', '2100', 'SUPPLIER', 'ACTIVE', 'SUPPLIERS', 50, 'حسابات الموردين والمشتريات'),
                                        (6, 'حقوق ملكية', '3000', 'EQUITY', 'ACTIVE', 'OWNER_EQUITY', 60, 'حسابات حقوق الملكية');

-- --------------------------------------------------------

--
-- Table structure for table `followingdevice`
--

CREATE TABLE `followingdevice` (
                                   `id` int(12) NOT NULL,
                                   `transactionNumber` int(12) NOT NULL,
                                   `startTime` varchar(10) NOT NULL,
                                   `endTime` varchar(10) NOT NULL,
                                   `timeType` int(2) NOT NULL,
                                   `Device_id` int(12) NOT NULL,
                                   `isOffer` int(2) NOT NULL,
                                   `offer_id` int(12) NOT NULL DEFAULT 0,
                                   `player_id` int(12) NOT NULL,
                                   `user_id` int(12) NOT NULL,
                                   `stillRunning` int(1) NOT NULL DEFAULT 1,
                                   `dateToday` varchar(25) NOT NULL,
                                   `customer_account_id` int(12) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `followingdevice`
--

INSERT INTO `followingdevice` (`id`, `transactionNumber`, `startTime`, `endTime`, `timeType`, `Device_id`, `isOffer`, `offer_id`, `player_id`, `user_id`, `stillRunning`, `dateToday`) VALUES
                                                                                                                                                                                           (1, 1000, '12:59:26', '14:16:06', 0, 1, 0, -1, 16, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (2, 1001, '13:21:06', '13:25:13', 0, 2, 0, -1, 17, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (3, 1002, '13:27:37', '14:12:09', 0, 2, 0, -1, 18, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (4, 1002, '14:12:09', '14:29:27', 1, 2, 0, -1, 18, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (5, 1003, '14:34:04', '14:43:12', 0, 1, 0, -1, 19, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (6, 1004, '14:45:30', '14:57:51', 0, 1, 0, -1, 16, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (7, 1004, '14:57:51', '15:13:40', 1, 1, 0, -1, 16, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (8, 1005, '15:04:30', '15:03:55', 0, 2, 0, -1, 17, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (9, 1006, '15:13:46', '15:17:56', 0, 2, 0, -1, 16, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (10, 1007, '15:28:17', '18:16:50', 0, 1, 0, -1, 16, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (11, 1008, '15:28:49', '18:17:52', 1, 2, 0, -1, 17, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (12, 1009, '18:19:17', '18:24:16', 0, 2, 0, -1, 17, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (13, 1010, '18:19:23', '18:18:37', 0, 1, 0, -1, 16, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (14, 1011, '18:19:46', '18:24:56', 0, 1, 0, -1, 16, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (15, 1012, '18:19:59', '18:34:08', 0, 4, 0, -1, 18, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (16, 1013, '18:20:05', '18:24:48', 0, 3, 0, -1, 19, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (17, 1014, '18:20:18', '18:25:06', 0, 5, 0, -1, 20, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (18, 1011, '18:24:56', '18:34:24', 1, 1, 0, -1, 16, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (19, 1015, '18:35:57', '18:40:49', 0, 1, 0, -1, 16, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (20, 1016, '18:36:04', '18:41:15', 0, 2, 0, -1, 17, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (21, 1017, '18:36:10', '18:45:50', 0, 3, 0, -1, 18, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (22, 1018, '18:36:16', '18:55:48', 0, 4, 0, -1, 19, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (23, 1019, '18:36:22', '18:55:31', 0, 5, 0, -1, 20, 5, 0, '2026-01-31'),
                                                                                                                                                                                           (24, 1020, '19:01:28', '19:07:58', 0, 1, 0, -1, 16, 5, 0, '2026-02-08'),
                                                                                                                                                                                           (25, 1021, '19:01:57', '19:08:13', 0, 2, 0, -1, 17, 5, 0, '2026-02-08'),
                                                                                                                                                                                           (26, 1022, '19:02:31', '19:06:39', 0, 3, 0, -1, 18, 5, 0, '2026-02-08'),
                                                                                                                                                                                           (27, 1023, '19:44:37', '19:45:10', 0, 1, 0, -1, 16, 5, 0, '2026-02-08'),
                                                                                                                                                                                           (28, 1023, '19:45:10', '19:50:28', 1, 1, 0, -1, 16, 5, 0, '2026-02-08'),
                                                                                                                                                                                           (29, 1024, '19:45:23', '19:49:36', 0, 2, 0, -1, 17, 5, 0, '2026-02-08'),
                                                                                                                                                                                           (30, 1025, '20:03:39', '20:07:46', 0, 1, 0, -1, 23, 5, 0, '2026-02-08');

-- --------------------------------------------------------

--
-- Table structure for table `lifeofcustomer`
--

CREATE TABLE `lifeofcustomer` (
                                  `id` int(11) NOT NULL,
                                  `transactionNumber` int(11) NOT NULL,
                                  `typeOfTransaction` int(1) NOT NULL,
                                  `addMoney` float NOT NULL,
                                  `minsMoney` float NOT NULL,
                                  `detailsOfTransaction` varchar(150) NOT NULL,
                                  `customerAccountId` int(11) NOT NULL,
                                  `dateOfTransaction` date NOT NULL,
                                  `payment_method` varchar(10) DEFAULT NULL,
                                  `payment_status` varchar(20) DEFAULT NULL,
                                  `source_account_key` varchar(50) DEFAULT NULL,
                                  `is_reversed` tinyint(1) NOT NULL DEFAULT 0,
                                  `reversed_transaction_id` int(12) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `lifeofcustomer`
--

INSERT INTO `lifeofcustomer` (`id`, `transactionNumber`, `typeOfTransaction`, `addMoney`, `minsMoney`, `detailsOfTransaction`, `customerAccountId`, `dateOfTransaction`) VALUES
                                                                                                                                                                             (1, 1001, 5, 0, 750, 'قامت الشركة بشراء من  جرد', 15, '2026-01-31'),
                                                                                                                                                                             (2, 11, 3, 0, 750, 'بداية الخزينة   راس مال المشروع', 14, '2026-01-31'),
                                                                                                                                                                             (3, 1002, 5, 0, 90, 'قامت الشركة بشراء من  جرد', 15, '2026-01-31'),
                                                                                                                                                                             (4, 11, 3, 0, 90, 'سداد الي الخزينة   راس مال المشروع', 14, '2026-01-31'),
                                                                                                                                                                             (5, 556, 3, 840, 0, 'صرف نقدي ', 15, '2026-01-31'),
                                                                                                                                                                             (6, 1001, 2, 2, 0, 'حساب ايحار البلايستيشن', 17, '2026-01-31'),
                                                                                                                                                                             (7, 11, 3, 0, 2, 'سداد الي الخزينة   4-2', 17, '2026-01-31'),
                                                                                                                                                                             (8, 1000, 2, 44, 0, 'حساب ايحار البلايستيشن', 16, '2026-01-31'),
                                                                                                                                                                             (9, 1000, 1, 9, 0, 'مشتريات من المخزن', 16, '2026-01-31'),
                                                                                                                                                                             (10, 11, 3, 0, 53, 'سداد الي الخزينة   4-1', 16, '2026-01-31'),
                                                                                                                                                                             (11, 1002, 2, 37, 0, 'حساب ايحار البلايستيشن', 18, '2026-01-31'),
                                                                                                                                                                             (12, 11, 3, 0, 37, ' سداد  الي الخزينة من 5-1', 18, '2026-01-31'),
                                                                                                                                                                             (13, 1003, 2, 5, 0, 'حساب ايحار البلايستيشن', 19, '2026-01-31'),
                                                                                                                                                                             (14, 1003, 1, 9, 0, 'مشتريات من المخزن', 19, '2026-01-31'),
                                                                                                                                                                             (15, 11, 3, 0, 14, ' سداد  الي الخزينة من 5-2', 19, '2026-01-31'),
                                                                                                                                                                             (16, 998, 1, 17, 0, 'شراء من مخزن  كاش ', 4, '2026-01-31'),
                                                                                                                                                                             (17, 11, 3, 0, 17, ' سداد  الي الخزينة من كاش ', 4, '2026-01-31'),
                                                                                                                                                                             (18, 999, 1, 35, 0, 'شراء من مخزن للطاولة  طاولة 1', 21, '2026-01-31'),
                                                                                                                                                                             (19, 11, 3, 0, 35, ' سداد  الي الخزينة من طاولة 1', 21, '2026-01-31'),
                                                                                                                                                                             (20, 1005, 2, 0, 0, 'حساب ايحار البلايستيشن', 17, '2026-01-31'),
                                                                                                                                                                             (21, 1005, 1, 10, 0, 'مشتريات من المخزن', 17, '2026-01-31'),
                                                                                                                                                                             (22, 11, 3, 0, 10, ' سداد  الي الخزينة من 4-2', 17, '2026-01-31'),
                                                                                                                                                                             (23, 1004, 2, 17, 0, 'حساب ايحار البلايستيشن', 16, '2026-01-31'),
                                                                                                                                                                             (24, 1004, 1, 34, 0, 'مشتريات من المخزن', 16, '2026-01-31'),
                                                                                                                                                                             (25, 11, 3, 0, 51, 'سداد الي الخزينة   4-1', 16, '2026-01-31'),
                                                                                                                                                                             (26, 1006, 2, 2, 0, 'حساب ايحار البلايستيشن', 16, '2026-01-31'),
                                                                                                                                                                             (27, 11, 3, 0, 2, ' سداد  الي الخزينة من 4-1', 16, '2026-01-31'),
                                                                                                                                                                             (28, 1007, 2, 98, 0, 'حساب ايحار البلايستيشن', 16, '2026-01-31'),
                                                                                                                                                                             (29, 11, 3, 0, 98, 'سداد الي الخزينة   4-1', 16, '2026-01-31'),
                                                                                                                                                                             (30, 1008, 2, 113, 0, 'حساب ايحار البلايستيشن', 17, '2026-01-31'),
                                                                                                                                                                             (31, 11, 3, 0, 113, ' سداد  الي الخزينة من 4-2', 17, '2026-01-31'),
                                                                                                                                                                             (32, 1010, 2, 0, 0, 'حساب ايحار البلايستيشن', 16, '2026-01-31'),
                                                                                                                                                                             (33, 11, 3, 0, 0, ' سداد  الي الخزينة من 4-1', 16, '2026-01-31'),
                                                                                                                                                                             (34, 1009, 2, 2, 0, 'حساب ايحار البلايستيشن', 17, '2026-01-31'),
                                                                                                                                                                             (35, 1009, 1, 15, 0, 'مشتريات من المخزن', 17, '2026-01-31'),
                                                                                                                                                                             (36, 11, 3, 0, 17, 'سداد الي الخزينة   4-2', 17, '2026-01-31'),
                                                                                                                                                                             (37, 1013, 2, 3, 0, 'حساب ايحار البلايستيشن', 19, '2026-01-31'),
                                                                                                                                                                             (38, 1014, 2, 3, 0, 'حساب ايحار البلايستيشن', 20, '2026-01-31'),
                                                                                                                                                                             (39, 11, 3, 0, 3, 'سداد الي الخزينة   5-3', 20, '2026-01-31'),
                                                                                                                                                                             (40, 1012, 2, 12, 0, 'حساب ايحار البلايستيشن', 18, '2026-01-31'),
                                                                                                                                                                             (41, 11, 3, 0, 12, 'سداد الي الخزينة   5-1', 18, '2026-01-31'),
                                                                                                                                                                             (42, 1011, 2, 9, 0, 'حساب ايحار البلايستيشن', 16, '2026-01-31'),
                                                                                                                                                                             (43, 11, 3, 0, 9, ' سداد  الي الخزينة من 4-1', 16, '2026-01-31'),
                                                                                                                                                                             (44, 1015, 2, 2, 0, 'حساب ايحار البلايستيشن', 16, '2026-01-31'),
                                                                                                                                                                             (45, 11, 3, 0, 2, 'سداد الي الخزينة   4-1', 16, '2026-01-31'),
                                                                                                                                                                             (46, 1016, 2, 3, 0, 'حساب ايحار البلايستيشن', 17, '2026-01-31'),
                                                                                                                                                                             (47, 11, 3, 0, 3, 'سداد الي الخزينة   4-2', 17, '2026-01-31'),
                                                                                                                                                                             (48, 1017, 2, 8, 0, 'حساب ايحار البلايستيشن', 18, '2026-01-31'),
                                                                                                                                                                             (49, 11, 3, 0, 8, ' سداد  الي الخزينة من 5-1', 18, '2026-01-31'),
                                                                                                                                                                             (50, 1019, 2, 16, 0, 'حساب ايحار البلايستيشن', 20, '2026-01-31'),
                                                                                                                                                                             (51, 11, 3, 0, 16, 'سداد الي الخزينة   5-3', 20, '2026-01-31'),
                                                                                                                                                                             (52, 1018, 2, 16, 0, 'حساب ايحار البلايستيشن', 19, '2026-01-31'),
                                                                                                                                                                             (53, 11, 3, 0, 19, 'سداد الي الخزينة   5-2', 19, '2026-01-31'),
                                                                                                                                                                             (54, 1022, 2, 3, 0, 'حساب ايحار البلايستيشن', 18, '2026-02-08'),
                                                                                                                                                                             (55, 11, 3, 0, 3, ' سداد  الي الخزينة من 5-1', 18, '2026-02-08'),
                                                                                                                                                                             (56, 1020, 2, 4, 0, 'حساب ايحار البلايستيشن', 16, '2026-02-08'),
                                                                                                                                                                             (57, 11, 3, 0, 4, ' سداد  الي الخزينة من 4-1', 16, '2026-02-08'),
                                                                                                                                                                             (58, 1021, 2, 4, 0, 'حساب ايحار البلايستيشن', 17, '2026-02-08'),
                                                                                                                                                                             (59, 11, 3, 0, 4, ' سداد  الي الخزينة من 4-2', 17, '2026-02-08'),
                                                                                                                                                                             (60, 997, 1, 10, 0, 'شراء من مخزن للطاولة  طاولة 1', 21, '2026-02-08'),
                                                                                                                                                                             (61, 11, 3, 0, 10, ' سداد  الي الخزينة من طاولة 1', 21, '2026-02-08'),
                                                                                                                                                                             (62, 11, 3, 0, 10, 'سداد الي الخزينة   طاولة 2', 22, '2026-02-08'),
                                                                                                                                                                             (63, 996, 1, 29, 0, 'شراء من مخزن للطاولة  طاولة 2', 22, '2026-02-08'),
                                                                                                                                                                             (64, 11, 3, 0, 19, ' سداد  الي الخزينة من طاولة 2', 22, '2026-02-08'),
                                                                                                                                                                             (65, 994, 1, 22, 0, 'شراء من مخزن  كاش ', 4, '2026-02-08'),
                                                                                                                                                                             (66, 11, 3, 0, 22, ' سداد  الي الخزينة من كاش ', 4, '2026-02-08'),
                                                                                                                                                                             (67, 995, 1, 25, 0, 'شراء من مخزن للطاولة  طاولة 1', 21, '2026-02-08'),
                                                                                                                                                                             (68, 11, 3, 0, 25, ' سداد  الي الخزينة من طاولة 1', 21, '2026-02-08'),
                                                                                                                                                                             (69, 993, 1, 10, 0, 'شراء من مخزن  كاش ', 4, '2026-02-08'),
                                                                                                                                                                             (70, 11, 3, 0, 10, ' سداد  الي الخزينة من كاش ', 4, '2026-02-08'),
                                                                                                                                                                             (71, 1024, 2, 2, 0, 'حساب ايحار البلايستيشن', 17, '2026-02-08'),
                                                                                                                                                                             (72, 1024, 1, 24, 0, 'مشتريات من المخزن', 17, '2026-02-08'),
                                                                                                                                                                             (73, 11, 3, 0, 26, 'سداد الي الخزينة   4-2', 17, '2026-02-08'),
                                                                                                                                                                             (74, 1023, 2, 3, 0, 'حساب ايحار البلايستيشن', 16, '2026-02-08'),
                                                                                                                                                                             (75, 11, 3, 0, 3, ' سداد  الي الخزينة من 4-1', 16, '2026-02-08'),
                                                                                                                                                                             (76, 1025, 2, 2, 0, 'حساب ايحار البلايستيشن', 23, '2026-02-08'),
                                                                                                                                                                             (77, 11, 3, 0, 2, 'سداد الي الخزينة   احمد الحلاق', 23, '2026-02-08');

-- --------------------------------------------------------

--
-- Table structure for table `newdevice`
--

CREATE TABLE `newdevice` (
                             `id` int(12) NOT NULL,
                             `section_id` int(12) NOT NULL,
                             `deviceNumber` varchar(50) NOT NULL,
                             `deviceName` varchar(100) NOT NULL,
                             `room_id` int(12) NOT NULL,
                               `devicePrice` float NOT NULL,
                               `Note` varchar(100) NOT NULL,
                               `device_account_id` int(12) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `newdevice`
--

INSERT INTO `newdevice` (`id`, `section_id`, `deviceNumber`, `deviceName`, `room_id`, `devicePrice`, `Note`, `device_account_id`) VALUES
                                                                                                                                    (1, 2, '1', '4-1', 1, 18000, '', 16),
                                                                                                                                    (2, 2, '2', '4-2', 1, 18000, '', 17),
                                                                                                                                    (3, 3, '3', '5-1', 2, 18000, '', 18),
                                                                                                                                    (4, 3, '4', '5-2', 2, 18000, '', 19),
                                                                                                                                    (5, 3, '5', '5-3', 3, 18000, '', 20),
                                                                                   (6, 4, '6', 'b-1', 4, 15000, 'كورة ناقصة', 32);

-- --------------------------------------------------------

--
-- Table structure for table `offer`
--

CREATE TABLE `offer` (
                         `id` int(12) NOT NULL,
                         `section_id` int(12) NOT NULL,
                         `mainUnit` float NOT NULL,
                         `addUnit` float NOT NULL,
                         `hourDiscount` float NOT NULL DEFAULT 0,
                         `startDate` varchar(15) NOT NULL,
                         `endDate` varchar(15) NOT NULL,
                         `offerName` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `players`
--

CREATE TABLE `players` (
                           `id` int(12) NOT NULL,
                           `playerName` varchar(100) NOT NULL,
                           `telPhone` varchar(16) NOT NULL,
                           `points` float NOT NULL,
                           `type` varchar(2) NOT NULL,
                           `customer_account_id` int(12) DEFAULT NULL,
                           `is_guest` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `players`
--

INSERT INTO `players` (`id`, `playerName`, `telPhone`, `points`, `type`, `customer_account_id`, `is_guest`) VALUES
                                                                             (1, '4-1', '12', 0, 'P', NULL, 1),
                                                                             (2, '4-2', '123', 0, 'P', NULL, 1),
                                                                             (3, '5-1', '01212', 0, 'P', NULL, 1),
                                                                             (4, '5-2', '01211', 0, 'P', NULL, 1),
                                                                             (5, '5-3', '012111', 0, 'P', NULL, 1),
                                                                             (6, 'طاولة 1', '0', 0, 'T', 21, 0),
                                                                             (7, 'احمد الحلاق', '01201220203', 0, 'P', 23, 0);

-- --------------------------------------------------------

--
-- Table structure for table `receiptinformation`
--

CREATE TABLE `receiptinformation` (
                                      `id` int(11) NOT NULL,
                                      `transactionNumber` int(11) NOT NULL,
                                      `shopName` varchar(11) NOT NULL,
                                      `playerName` varchar(100) NOT NULL,
                                      `cacherName` varchar(100) NOT NULL,
                                      `totalHour` float NOT NULL,
                                      `totalMinutes` float NOT NULL,
                                      `sectionName` varchar(100) NOT NULL,
                                      `totalOfDevice` float NOT NULL,
                                      `totalOfStock` float NOT NULL,
                                      `paied` float NOT NULL,
                                      `date` date NOT NULL,
                                      `startTime` varchar(11) NOT NULL,
                                      `endTime` varchar(11) NOT NULL,
                                      `multi` varchar(6) NOT NULL,
                                      `hourPrice` float NOT NULL,
                                      `roomName` varchar(20) NOT NULL,
                                      `deviceID` int(11) NOT NULL,
                                      `period` int(1) NOT NULL,
                                      `customer_account_id` int(12) DEFAULT NULL,
                                      `payment_method` varchar(10) DEFAULT NULL,
                                      `payment_status` varchar(20) NOT NULL DEFAULT 'UNPAID',
                                      `paid_amount` float NOT NULL DEFAULT 0,
                                      `remaining_amount` float NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `receiptinformation`
--

INSERT INTO `receiptinformation` (`id`, `transactionNumber`, `shopName`, `playerName`, `cacherName`, `totalHour`, `totalMinutes`, `sectionName`, `totalOfDevice`, `totalOfStock`, `paied`, `date`, `startTime`, `endTime`, `multi`, `hourPrice`, `roomName`, `deviceID`, `period`) VALUES
                                                                                                                                                                                                                                                                                       (1, 1001, 'المريخ', '4-2', 'isaac', 0, 4, 'Playstation4', 2, 0, 0, '2026-01-31', '13:21:06', '13:25:13', 'فردي', 35, 'يمين', 2, 3),
                                                                                                                                                                                                                                                                                       (2, 1000, 'المريخ', '4-1', 'isaac', 1, 16, 'Playstation4', 44, 9, 0, '2026-01-31', '12:59:26', '14:16:06', 'فردي', 35, 'يمين', 1, 1),
                                                                                                                                                                                                                                                                                       (3, 1002, 'المريخ', '5-1', 'isaac', 0, 44, 'Playstation4', 37, 0, 2778, '2026-01-31', '13:27:37', '14:12:09', 'فردي', 35, 'يمين', 2, 3),
                                                                                                                                                                                                                                                                                       (4, 1002, 'المريخ', '5-1', 'isaac', 0, 17, 'Playstation4', 37, 0, 2778, '2026-01-31', '14:12:09', '14:29:27', 'زوجي', 40, 'يمين', 2, 2),
                                                                                                                                                                                                                                                                                       (5, 1003, 'المريخ', '5-2', 'isaac', 0, 9, 'Playstation4', 5, 9, 20, '2026-01-31', '14:34:04', '14:43:12', 'فردي', 35, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (6, 1005, 'المريخ', '4-2', 'isaac', 0, 0, 'Playstation4', 0, 10, 10, '2026-01-31', '15:04:30', '15:03:55', 'فردي', 35, 'يمين', 2, 2),
                                                                                                                                                                                                                                                                                       (7, 1004, 'المريخ', '4-1', 'isaac', 0, 12, 'Playstation4', 17, 34, 0, '2026-01-31', '14:45:30', '14:57:51', 'فردي', 35, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (8, 1004, 'المريخ', '4-1', 'isaac', 0, 15, 'Playstation4', 17, 0, 0, '2026-01-31', '14:57:51', '15:13:40', 'زوجي', 40, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (9, 1006, 'المريخ', '4-1', 'isaac', 0, 4, 'Playstation4', 2, 0, 88, '2026-01-31', '15:13:46', '15:17:56', 'فردي', 35, 'يمين', 2, 2),
                                                                                                                                                                                                                                                                                       (10, 1007, 'المريخ', '4-1', 'isaac', 2, 48, 'Playstation4', 98, 0, 0, '2026-01-31', '15:28:17', '18:16:50', 'فردي', 35, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (11, 1008, 'المريخ', '4-2', 'isaac', 2, 49, 'Playstation4', 113, 0, 200, '2026-01-31', '15:28:49', '18:17:52', 'زوجي', 40, 'يمين', 2, 2),
                                                                                                                                                                                                                                                                                       (12, 1010, 'المريخ', '4-1', 'isaac', 0, 0, 'Playstation4', 0, 0, 0, '2026-01-31', '18:19:23', '18:18:37', 'فردي', 35, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (13, 1009, 'المريخ', '4-2', 'isaac', 0, 4, 'Playstation4', 2, 15, 0, '2026-01-31', '18:19:17', '18:24:16', 'فردي', 35, 'يمين', 2, 2),
                                                                                                                                                                                                                                                                                       (14, 1013, 'المريخ', '5-2', 'isaac', 0, 4, 'Playstation5', 3, 0, 0, '2026-01-31', '18:20:05', '18:24:48', 'فردي', 50, 'يسار', 3, 2),
                                                                                                                                                                                                                                                                                       (15, 1014, 'المريخ', '5-3', 'isaac', 0, 4, 'Playstation5', 3, 0, 0, '2026-01-31', '18:20:18', '18:25:06', 'فردي', 50, 'داخلي', 5, 2),
                                                                                                                                                                                                                                                                                       (16, 1012, 'المريخ', '5-1', 'isaac', 0, 14, 'Playstation5', 12, 0, 0, '2026-01-31', '18:19:59', '18:34:08', 'فردي', 50, 'يسار', 4, 2),
                                                                                                                                                                                                                                                                                       (17, 1011, 'المريخ', '4-1', 'isaac', 0, 5, 'Playstation4', 9, 0, 29, '2026-01-31', '18:19:46', '18:24:56', 'فردي', 35, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (18, 1011, 'المريخ', '4-1', 'isaac', 0, 9, 'Playstation4', 9, 0, 29, '2026-01-31', '18:24:56', '18:34:24', 'زوجي', 40, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (19, 1015, 'المريخ', '4-1', 'isaac', 0, 4, 'Playstation4', 2, 0, 0, '2026-01-31', '18:35:57', '18:40:49', 'فردي', 35, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (20, 1016, 'المريخ', '4-2', 'isaac', 0, 5, 'Playstation4', 3, 0, 0, '2026-01-31', '18:36:04', '18:41:15', 'فردي', 35, 'يمين', 2, 2),
                                                                                                                                                                                                                                                                                       (21, 1017, 'المريخ', '5-1', 'isaac', 0, 9, 'Playstation5', 8, 0, 88, '2026-01-31', '18:36:10', '18:45:50', 'فردي', 50, 'يسار', 3, 2),
                                                                                                                                                                                                                                                                                       (22, 1019, 'المريخ', '5-3', 'isaac', 0, 19, 'Playstation5', 16, 0, 0, '2026-01-31', '18:36:22', '18:55:31', 'فردي', 50, 'داخلي', 5, 2),
                                                                                                                                                                                                                                                                                       (23, 1018, 'المريخ', '5-2', 'isaac', 0, 19, 'Playstation5', 16, 0, 0, '2026-01-31', '18:36:16', '18:55:48', 'فردي', 50, 'يسار', 4, 2),
                                                                                                                                                                                                                                                                                       (24, 1022, 'المريخ', '5-1', 'isaac', 0, 4, 'Playstation5', 3, 0, 12, '2026-02-08', '19:02:31', '19:06:39', 'فردي', 50, 'يسار', 3, 2),
                                                                                                                                                                                                                                                                                       (25, 1020, 'المريخ', '4-1', 'isaac', 0, 6, 'Playstation4', 4, 0, 12, '2026-02-08', '19:01:28', '19:07:58', 'فردي', 35, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (26, 1021, 'المريخ', '4-2', 'isaac', 0, 6, 'Playstation4', 4, 0, 123, '2026-02-08', '19:01:57', '19:08:13', 'فردي', 35, 'يمين', 2, 2),
                                                                                                                                                                                                                                                                                       (27, 1024, 'المريخ', '4-2', 'isaac', 0, 4, 'Playstation4', 2, 24, 0, '2026-02-08', '19:45:23', '19:49:36', 'فردي', 35, 'يمين', 2, 2),
                                                                                                                                                                                                                                                                                       (28, 1023, 'المريخ', '4-1', 'isaac', 0, 0, 'Playstation4', 3, 0, 12, '2026-02-08', '19:44:37', '19:45:10', 'فردي', 35, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (29, 1023, 'المريخ', '4-1', 'isaac', 0, 5, 'Playstation4', 3, 0, 12, '2026-02-08', '19:45:10', '19:50:28', 'زوجي', 40, 'يمين', 1, 2),
                                                                                                                                                                                                                                                                                       (30, 1025, 'المريخ', 'احمد الحلاق', 'isaac', 0, 4, 'Playstation4', 2, 0, 0, '2026-02-08', '20:03:39', '20:07:46', 'فردي', 35, 'يمين', 1, 3);

-- --------------------------------------------------------

--
-- Table structure for table `repository`
--

CREATE TABLE `repository` (
                              `id` int(12) NOT NULL,
                              `repositoryName` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `repository`
--

INSERT INTO `repository` (`id`, `repositoryName`) VALUES
    (1, 'المخزن الرئيسي');

-- --------------------------------------------------------

--
-- Table structure for table `rooms`
--

CREATE TABLE `rooms` (
                         `Id` int(12) NOT NULL,
                         `roomNumber` varchar(12) NOT NULL,
                         `roomName` varchar(100) NOT NULL,
                         `isVIB` int(2) NOT NULL,
                         `vibHourPrice` float NOT NULL,
                         `vipPriceMulti` float NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `rooms`
--

INSERT INTO `rooms` (`Id`, `roomNumber`, `roomName`, `isVIB`, `vibHourPrice`, `vipPriceMulti`) VALUES
                                                                                                   (1, '1', 'يمين', 0, 0, 0),
                                                                                                   (2, '2', 'يسار', 0, 0, 0),
                                                                                                   (3, '3', 'داخلي', 0, 0, 0),
                                                                                                   (4, '4', 'رئيسية', 0, 0, 0);

-- --------------------------------------------------------

--
-- Table structure for table `safe`
--

CREATE TABLE `safe` (
                        `id` int(12) NOT NULL,
                        `nameOfSafe` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `safe`
--

INSERT INTO `safe` (`id`, `nameOfSafe`) VALUES
                                            (1, 'الادارة'),
                                            (2, 'بيع 1 ');

-- --------------------------------------------------------

--
-- Table structure for table `section`
--

CREATE TABLE `section` (
                           `id` int(12) NOT NULL,
                           `sectionName` varchar(100) NOT NULL,
                           `sectionHourPrice` float NOT NULL,
                           `multiHourPrice` float NOT NULL,
                           `SectionGamePrice` float NOT NULL,
                           `imagePath` varchar(250) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `section`
--

INSERT INTO `section` (`id`, `sectionName`, `sectionHourPrice`, `multiHourPrice`, `SectionGamePrice`, `imagePath`) VALUES
                                                                                                                       (2, 'Playstation4', 35, 40, 20, 'playstionsss.png'),
                                                                                                                       (3, 'Playstation5', 50, 60, 12, 'playstion-icon.png'),
                                                                                                                       (4, 'بيبي فوت', 40, 60, 10, 'games.png');

-- --------------------------------------------------------

--
-- Table structure for table `son`
--

CREATE TABLE `son` (
                       `Id` int(12) NOT NULL,
                       `father_id` int(12) NOT NULL,
                       `name` varchar(50) NOT NULL,
                       `account_code` varchar(20) DEFAULT NULL,
                       `account_category` varchar(30) NOT NULL DEFAULT 'GENERAL',
                       `account_status` varchar(20) NOT NULL DEFAULT 'ACTIVE',
                       `system_account_key` varchar(50) DEFAULT NULL,
                       `display_order` int(12) NOT NULL DEFAULT 0,
                       `description` varchar(255) DEFAULT NULL,
                       `is_transaction_account` tinyint(1) NOT NULL DEFAULT 1,
                       UNIQUE KEY `uk_son_account_code` (`account_code`),
                       UNIQUE KEY `uk_son_system_key` (`system_account_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `son`
--

INSERT INTO `son` (`Id`, `father_id`, `name`, `account_code`, `account_category`, `account_status`, `system_account_key`, `display_order`, `description`, `is_transaction_account`) VALUES
                                                  (1, 1, 'ارباح الاجهزة', '4100', 'REVENUE', 'ACTIVE', 'SESSION_REVENUE', 10, 'ايرادات تشغيل اجهزة البلايستيشن', 1),
                                                  (2, 1, 'ارباح الكافية', '4200', 'REVENUE', 'ACTIVE', 'PRODUCT_SALES', 20, 'ايرادات بيع منتجات الكافيه والمخزن', 1),
                                                  (3, 1, 'حساب السايبر', '4300', 'REVENUE', 'ACTIVE', 'CYBER_REVENUE', 30, 'ايرادات السايبر عند الاستخدام', 1),
                                                  (4, 3, 'كاش', '1100', 'CASH', 'ACTIVE', 'CASH_ON_HAND', 10, 'حساب نقدية افتراضي', 1),
                                                  (14, 6, 'راس مال المشروع', '3100', 'EQUITY', 'ACTIVE', 'OWNER_CAPITAL', 10, 'راس مال المشروع', 1),
                                                  (15, 5, 'جرد', '2110', 'SUPPLIER', 'ACTIVE', 'INVENTORY_SUPPLIER', 10, 'حساب مورد/جرد افتتاحي للمخزون', 1),
                                                  (16, 1, '4-1', '4111', 'DEVICE_REVENUE', 'ACTIVE', 'DEVICE_1', 101, 'حساب ايراد جهاز', 1),
                                                  (17, 1, '4-2', '4112', 'DEVICE_REVENUE', 'ACTIVE', 'DEVICE_2', 102, 'حساب ايراد جهاز', 1),
                                                  (18, 1, '5-1', '4113', 'DEVICE_REVENUE', 'ACTIVE', 'DEVICE_3', 103, 'حساب ايراد جهاز', 1),
                                                  (19, 1, '5-2', '4114', 'DEVICE_REVENUE', 'ACTIVE', 'DEVICE_4', 104, 'حساب ايراد جهاز', 1),
                                                  (20, 1, '5-3', '4115', 'DEVICE_REVENUE', 'ACTIVE', 'DEVICE_5', 105, 'حساب ايراد جهاز', 1),
                                                  (21, 2, 'طاولة 1', '1221', 'CUSTOMER', 'ACTIVE', NULL, 60, 'حساب طاولة مرتبط بعميل/لاعب', 1),
                                                  (22, 2, 'طاولة 2', '1222', 'CUSTOMER', 'ACTIVE', NULL, 70, 'حساب طاولة مرتبط بعميل/لاعب', 1),
                                                  (23, 2, 'احمد الحلاق', '1223', 'CUSTOMER', 'ACTIVE', NULL, 80, 'حساب عميل مرتبط بلاعب', 1),
                                                  (31, 1, 'مبيعات مخزون مباشر', '4210', 'REVENUE', 'ACTIVE', 'DIRECT_PRODUCT_SALES', 40, 'حساب ايراد للمبيعات النقدية المباشرة من المخزون', 1),
                                                  (32, 1, 'b-1', '4116', 'DEVICE_REVENUE', 'ACTIVE', 'DEVICE_6', 106, 'حساب ايراد جهاز', 1);

-- --------------------------------------------------------

--
-- Table structure for table `supplier`
--

CREATE TABLE `supplier` (
                            `id` int(11) NOT NULL,
                            `supliername` varchar(100) NOT NULL,
                            `suplieraddress` varchar(100) NOT NULL,
                            `suppliertel` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `supplier`
--

INSERT INTO `supplier` (`id`, `supliername`, `suplieraddress`, `suppliertel`) VALUES
    (1, 'جرد', 'قويسنا', '01205214283');

-- --------------------------------------------------------

--
-- Table structure for table `tables`
--

CREATE TABLE `tables` (
                          `id` int(20) NOT NULL,
                          `number` varchar(100) NOT NULL,
                          `currentTransactionNUm` int(15) NOT NULL,
                          `son_id` int(12) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `tables`
--

INSERT INTO `tables` (`id`, `number`, `currentTransactionNUm`, `son_id`) VALUES
                                                                             (1, 'طاولة 1', 0, 0),
                                                                             (2, 'طاولة 2', 0, 0);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
                         `id` int(12) NOT NULL,
                         `userName` varchar(100) NOT NULL,
                         `password` varchar(100) NOT NULL,
                         `permission` int(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `userName`, `password`, `permission`) VALUES
                                                                     (5, 'isaac', '1', 1),
                                                                     (6, 'a', '1', 0);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `actions`
--
ALTER TABLE `actions`
    ADD PRIMARY KEY (`id`);

--
-- Indexes for table `cafebuydetails`
--
ALTER TABLE `cafebuydetails`
    ADD PRIMARY KEY (`id`);

--
-- Indexes for table `cafebuymaininfo`
--
ALTER TABLE `cafebuymaininfo`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `receiptNumber` (`receiptNumber`);

--
-- Indexes for table `cafeitem`
--
ALTER TABLE `cafeitem`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `item_name` (`item_name`),
  ADD UNIQUE KEY `itemCode` (`itemCode`);

--
-- Indexes for table `cafesection`
--
ALTER TABLE `cafesection`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `cafeSectionName` (`cafeSectionName`);

--
-- Indexes for table `companydata`
--
ALTER TABLE `companydata`
    ADD PRIMARY KEY (`id`);

--
-- Indexes for table `customerreceiptdetailedinfo`
--
ALTER TABLE `customerreceiptdetailedinfo`
    ADD PRIMARY KEY (`id`);

--
-- Indexes for table `customerreceiptmaininfo`
--
ALTER TABLE `customerreceiptmaininfo`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `receiptNumber` (`receiptNumber`);

--
-- Indexes for table `enteroutmoney`
--
ALTER TABLE `enteroutmoney`
    ADD PRIMARY KEY (`id`);

--
-- Indexes for table `equimpent`
--
ALTER TABLE `equimpent`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `Code` (`Code`),
  ADD UNIQUE KEY `EquimpentName` (`EquimpentName`);

--
-- Indexes for table `father`
--
ALTER TABLE `father`
    ADD PRIMARY KEY (`ID`);

--
-- Indexes for table `followingdevice`
--
ALTER TABLE `followingdevice`
    ADD PRIMARY KEY (`id`);

--
-- Indexes for table `lifeofcustomer`
--
ALTER TABLE `lifeofcustomer`
    ADD PRIMARY KEY (`id`);

--
-- Indexes for table `newdevice`
--
ALTER TABLE `newdevice`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `deviceNumber` (`deviceNumber`),
  ADD UNIQUE KEY `deviceName` (`deviceName`);

--
-- Indexes for table `offer`
--
ALTER TABLE `offer`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `offerName` (`offerName`);

--
-- Indexes for table `players`
--
ALTER TABLE `players`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `telPhone` (`telPhone`),
  ADD UNIQUE KEY `playerName` (`playerName`);

--
-- Indexes for table `receiptinformation`
--
ALTER TABLE `receiptinformation`
    ADD PRIMARY KEY (`id`);

--
-- Indexes for table `repository`
--
ALTER TABLE `repository`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `repositoryName` (`repositoryName`);

--
-- Indexes for table `rooms`
--
ALTER TABLE `rooms`
    ADD PRIMARY KEY (`Id`),
  ADD UNIQUE KEY `roomNumber` (`roomNumber`),
  ADD UNIQUE KEY `roomName` (`roomName`);

--
-- Indexes for table `safe`
--
ALTER TABLE `safe`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `nameOfSafe` (`nameOfSafe`);

--
-- Indexes for table `section`
--
ALTER TABLE `section`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `sectionName` (`sectionName`);

--
-- Indexes for table `son`
--
ALTER TABLE `son`
    ADD PRIMARY KEY (`Id`);

--
-- Indexes for table `supplier`
--
ALTER TABLE `supplier`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `supliername` (`supliername`),
  ADD UNIQUE KEY `suppliertel` (`suppliertel`);

--
-- Indexes for table `tables`
--
ALTER TABLE `tables`
    ADD PRIMARY KEY (`id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
    ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `userName` (`userName`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
    MODIFY `id` int(12) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
