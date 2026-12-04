-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Máy chủ: 127.0.0.1
-- Thời gian đã tạo: Th12 04, 2026 lúc 03:08 PM
-- Phiên bản máy phục vụ: 10.4.32-MariaDB
-- Phiên bản PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Cơ sở dữ liệu: `milk_shop`
--

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `admin_permissions`
--

CREATE TABLE `admin_permissions` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `module` varchar(50) NOT NULL,
  `permission` tinyint(3) UNSIGNED NOT NULL DEFAULT 0,
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `brands`
--

CREATE TABLE `brands` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `slug` varchar(100) DEFAULT NULL,
  `logo_url` varchar(255) DEFAULT NULL,
  `origin` varchar(100) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Đang đổ dữ liệu cho bảng `brands`
--

INSERT INTO `brands` (`id`, `name`, `slug`, `logo_url`, `origin`, `is_active`) VALUES
(1, 'Abbott', 'abbott', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2022/04/Sports/Images/118604/AbbottGrow-200x120.png', 'Hoa Kỳ', 1),
(2, 'Aptamil', 'aptamil', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2024/01/Sports/Images/585254/logo-aptamil-anh-new-200x120-1.png', 'Anh', 1),
(3, 'Pediasure', 'pediasure', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202508/PediaSure-200x120-1140342231711.png', 'NewZealand', 1),
(4, 'Nestlé', 'nestle', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2021/11/Sports/Images/118987/NestleNan-200x120.png', 'Úc', 1),
(5, 'Similac', 'similac', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2021/12/Sports/Images/118606/Thietkekhongten(74)-200x120.png', 'Anh', 1),
(6, 'Nutifood', 'nutifood', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2021/10/Sports/Images/0/Nutifood-200x120.png', 'Việt Nam', 1),
(7, 'Enfa', 'enfa', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2021/11/Sports/Images/118608/Enfa-200x120.png', 'Thụy Sĩ', 1),
(8, 'ColosBaby', 'colosbaby', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2022/03/Sports/Images/119058/colosbaby-200x120.png', 'Mỹ', 1),
(9, 'YokoGold', 'yokogold', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202502/logo-yokogold-200x120140604.png', 'Nhật', 1),
(10, 'VinaMilk', 'vinamilk', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202602/logo-optimum-new_0103116103519.webp', 'Việt Nam', 1),
(11, 'Anlene', 'anlene', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2024/07/Sports/Images/606649/logo-anlene-1-200x120.png', 'Malaysia', 1),
(12, 'Ensure', 'ensure', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2021/11/Sports/Images/118990/Thietkekhongten(23)-200x120.png', 'Singapore', 1),
(13, 'Morinaga', 'morinaga', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2021/10/Sports/Images/118986/Morinaga-200x120.png', 'Nhật Bản', 1),
(14, 'Meiji', 'meiji', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2021/12/Sports/Images/0/Meiji-200x120.png', 'Nhật Bản', 1),
(15, 'Friso', 'friso', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2021/11/Sports/Images/119003/Friso-200x120.png', 'Việt Nam', 1),
(16, 'Hipp', 'hipp', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdn.tgdd.vn/2021/10/Sports/Images/118984/Hipp-200x120.png', 'Pháp', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `cart_items`
--

CREATE TABLE `cart_items` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `variant_id` int(11) NOT NULL,
  `quantity` int(11) NOT NULL DEFAULT 1,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci;

--
-- Đang đổ dữ liệu cho bảng `cart_items`
--

INSERT INTO `cart_items` (`id`, `user_id`, `variant_id`, `quantity`, `created_at`, `updated_at`) VALUES
(484, 27, 27, 1, '2026-12-04 05:16:42', '2026-12-04 05:16:42');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `categories`
--

CREATE TABLE `categories` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `slug` varchar(100) DEFAULT NULL,
  `parent_id` int(11) DEFAULT NULL,
  `icon_url` varchar(255) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Đang đổ dữ liệu cho bảng `categories`
--

INSERT INTO `categories` (`id`, `name`, `slug`, `parent_id`, `icon_url`, `is_active`) VALUES
(1, 'Sữa bột cho bé', 'sua-bot-cho-be', NULL, 'https://cdn.tgdd.vn/content/sua-bot-150x150-150x150-1.png', 1),
(2, 'Sữa bầu', 'sua-bau', NULL, 'https://cdn.tgdd.vn/content/sua-bau-150x150-150x150.png', 1),
(3, 'Sữa cho người lớn', 'sua-cho-nguoi-lon', NULL, 'https://cdn.tgdd.vn/content/suanguoilon-150x150-163x156.png', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `flash_sale_items`
--

CREATE TABLE `flash_sale_items` (
  `id` int(11) NOT NULL,
  `flash_sale_id` int(11) DEFAULT NULL,
  `variant_id` int(11) DEFAULT NULL,
  `sale_price` decimal(12,2) DEFAULT NULL,
  `quantity` int(11) DEFAULT NULL,
  `sold_count` int(11) DEFAULT 0,
  `start_time` datetime DEFAULT NULL,
  `end_time` datetime DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Đang đổ dữ liệu cho bảng `flash_sale_items`
--

INSERT INTO `flash_sale_items` (`id`, `flash_sale_id`, `variant_id`, `sale_price`, `quantity`, `sold_count`, `start_time`, `end_time`, `is_active`) VALUES
(1, 1, 1, 429000.00, 20, 5, '2026-05-02 04:00:32', '2026-05-03 04:00:32', 1),
(2, 1, 2, 799000.00, 15, 3, '2026-05-02 04:00:32', '2026-05-03 04:00:32', 1),
(3, 1, 3, 329000.00, 10, 2, '2026-05-02 04:00:32', '2026-05-03 04:00:32', 1),
(4, 1, 5, 569000.00, 10, 4, '2026-05-02 04:00:32', '2026-05-03 04:00:32', 1),
(5, 1, 6, 199000.00, 10, 1, '2026-05-02 04:00:32', '2026-05-03 04:00:32', 1),
(6, 1, 10, 419000.00, 13, 6, '2026-05-02 04:00:32', '2026-05-03 04:00:32', 1),
(7, 1, 19, 499000.00, 10, 3, '2026-05-02 04:00:32', '2026-05-03 04:00:32', 1),
(8, 1, 21, 399000.00, 10, 2, '2026-05-02 04:00:32', '2026-05-03 04:00:32', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `imports`
--

CREATE TABLE `imports` (
  `id` int(11) NOT NULL,
  `import_code` varchar(50) NOT NULL,
  `supplier` varchar(255) DEFAULT NULL,
  `import_date` date NOT NULL,
  `total_cost` decimal(15,2) NOT NULL DEFAULT 0.00,
  `status` varchar(30) NOT NULL DEFAULT 'draft',
  `note` text DEFAULT NULL,
  `created_by` int(11) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Đang đổ dữ liệu cho bảng `imports`
--

INSERT INTO `imports` (`id`, `import_code`, `supplier`, `import_date`, `total_cost`, `status`, `note`, `created_by`, `created_at`) VALUES
(10, 'OPEN-1794549227898', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 05:53:47'),
(11, 'OPEN-1794550013672', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 06:06:53'),
(12, 'OPEN-1794550326950', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 06:12:06'),
(13, 'OPEN-1794550714067', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 06:18:34'),
(14, 'OPEN-1794553304644', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 07:01:44'),
(15, 'OPEN-1794565460093', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 10:24:20'),
(16, 'OPEN-1794575787366', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 13:16:27'),
(17, 'OPEN-1794577152032', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 13:39:12'),
(18, 'OPEN-1794577501264', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 13:45:01'),
(19, 'OPEN-1794578202877', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 13:56:42'),
(20, 'OPEN-1794583246335', NULL, '2026-11-13', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-13 15:20:46'),
(21, 'OPEN-1794748307207', NULL, '2026-11-15', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 13:11:47'),
(22, 'OPEN-1794753410450', NULL, '2026-11-15', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 14:36:50'),
(23, 'OPEN-1794755538158', NULL, '2026-11-15', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 15:12:18'),
(24, 'OPEN-1794756155266', NULL, '2026-11-15', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 15:22:35'),
(25, 'OPEN-1794757025674', NULL, '2026-11-15', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 15:37:05'),
(26, 'OPEN-1794758195347', NULL, '2026-11-15', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 15:56:35'),
(27, 'OPEN-1794761393671', NULL, '2026-11-15', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 16:49:53'),
(28, 'OPEN-1794762358923', NULL, '2026-11-16', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 17:05:58'),
(29, 'OPEN-1794763959928', NULL, '2026-11-16', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 17:32:39'),
(30, 'OPEN-1794765182091', NULL, '2026-11-16', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 17:53:02'),
(31, 'OPEN-1794767194645', NULL, '2026-11-16', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-15 18:26:34'),
(32, 'OPEN-1795358836846', NULL, '2026-11-22', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-22 14:47:16'),
(33, 'OPEN-1795360441567', NULL, '2026-11-22', 3000000.00, 'confirmed', 'Opening stock', 23, '2026-11-22 15:14:01'),
(34, 'OPEN-1796363402662', NULL, '2026-12-04', 3000000.00, 'confirmed', 'Opening stock', 17, '2026-12-04 05:50:02'),
(35, 'OPEN-1796364756877', NULL, '2026-12-04', 3000000.00, 'confirmed', 'Opening stock', 17, '2026-12-04 06:12:36'),
(36, 'OPEN-1796365964163', NULL, '2026-12-04', 3000000.00, 'confirmed', 'Opening stock', 17, '2026-12-04 06:32:44'),
(37, 'OPEN-1796366975816', NULL, '2026-12-04', 3000000.00, 'confirmed', 'Opening stock', 17, '2026-12-04 06:49:35'),
(38, 'OPEN-1796368377050', NULL, '2026-12-04', 3000000.00, 'confirmed', 'Opening stock', 17, '2026-12-04 07:12:57');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `import_items`
--

CREATE TABLE `import_items` (
  `id` int(11) NOT NULL,
  `import_id` int(11) NOT NULL,
  `variant_id` int(11) NOT NULL,
  `quantity` int(11) NOT NULL,
  `unit_cost` decimal(15,2) NOT NULL DEFAULT 0.00,
  `expiry_date` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `inventory_transactions`
--

CREATE TABLE `inventory_transactions` (
  `id` int(11) NOT NULL,
  `variant_id` int(11) NOT NULL,
  `type` varchar(30) NOT NULL,
  `quantity` int(11) NOT NULL,
  `ref_import_id` int(11) DEFAULT NULL,
  `note` text DEFAULT NULL,
  `created_by` int(11) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `orders`
--

CREATE TABLE `orders` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `order_code` varchar(50) NOT NULL,
  `status` varchar(20) DEFAULT 'pending',
  `total_amount` decimal(12,2) NOT NULL DEFAULT 0.00,
  `shipping_fee` decimal(12,2) DEFAULT 0.00,
  `discount_amount` decimal(12,2) DEFAULT 0.00,
  `final_amount` decimal(12,2) NOT NULL DEFAULT 0.00,
  `notes` text DEFAULT NULL,
  `receive_type` varchar(20) NOT NULL,
  `delivery_method` varchar(20) DEFAULT NULL,
  `payment_method` varchar(20) NOT NULL DEFAULT 'cod',
  `invoice_request` tinyint(1) NOT NULL DEFAULT 0,
  `created_at` timestamp NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Đang đổ dữ liệu cho bảng `orders`
--

INSERT INTO `orders` (`id`, `user_id`, `order_code`, `status`, `total_amount`, `shipping_fee`, `discount_amount`, `final_amount`, `notes`, `receive_type`, `delivery_method`, `payment_method`, `invoice_request`, `created_at`, `updated_at`) VALUES
(20, 5, 'ORD1776952048352', 'pending', 1386000.00, 0.00, 0.00, 1386000.00, NULL, 'delivery', 'express', 'vnpay', 0, '2026-04-23 13:47:28', '2026-04-23 13:47:28'),
(21, 16, 'ORD17960866983297215', 'confirmed', 485000.00, 0.00, 0.00, 485000.00, '', 'delivery', 'standard', 'cod', 0, '2026-12-01 00:58:18', '2026-12-04 07:16:14'),
(22, 16, 'ORD17960870497626891', 'cancelled', 512000.00, 0.00, 0.00, 512000.00, '', 'delivery', 'standard', 'cod', 0, '2026-12-01 01:04:09', '2026-12-04 07:15:57'),
(23, 16, 'ORD17960876914823600', 'pending', 825000.00, 38500.00, 0.00, 863500.00, '', 'delivery', 'express', 'vnpay', 0, '2026-12-01 01:14:51', '2026-12-01 17:33:23'),
(24, 16, 'ORD17961426041324108', 'cancelled', 240000.00, 0.00, 0.00, 240000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-01 16:30:04', '2026-12-01 16:30:58'),
(25, 16, 'ORD17961426983104029', 'pending', 512000.00, 0.00, 0.00, 512000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-01 16:31:38', '2026-12-01 16:31:38'),
(26, 16, 'ORD17961433633458290', 'pending', 512000.00, 0.00, 0.00, 512000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-01 16:42:43', '2026-12-01 16:42:43'),
(27, 16, 'ORD17961434419149324', 'pending', 512000.00, 0.00, 0.00, 512000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-01 16:44:01', '2026-12-01 16:44:01'),
(28, 16, 'ORD17961435435392615', 'pending', 1024000.00, 0.00, 0.00, 1024000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-01 16:45:43', '2026-12-01 16:45:43'),
(30, 16, 'ORD17963570295534976', 'pending', 1025000.00, 0.00, 0.00, 1025000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-04 04:03:49', '2026-12-04 04:03:49'),
(38, 16, 'ORD17963580394230556', 'pending', 219000.00, 0.00, 0.00, 219000.00, NULL, 'delivery', 'standard', 'cod', 0, '2026-12-04 04:20:39', '2026-12-04 04:20:39'),
(39, 16, 'ORD17963580469019794', 'pending', 1025000.00, 0.00, 0.00, 1025000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-04 04:20:46', '2026-12-04 04:20:46'),
(47, 16, 'ORD17963613634360925', 'pending', 219000.00, 0.00, 0.00, 219000.00, NULL, 'delivery', 'standard', 'cod', 0, '2026-12-04 05:16:03', '2026-12-04 05:16:03'),
(48, 16, 'ORD17963613827737921', 'pending', 1025000.00, 0.00, 0.00, 1025000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-04 05:16:22', '2026-12-04 05:16:22'),
(56, 16, 'ORD17963631619762777', 'pending', 219000.00, 0.00, 0.00, 219000.00, NULL, 'delivery', 'standard', 'cod', 0, '2026-12-04 05:46:01', '2026-12-04 05:46:01'),
(57, 16, 'ORD17963631808980545', 'pending', 1025000.00, 0.00, 0.00, 1025000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-04 05:46:20', '2026-12-04 05:46:20'),
(65, 16, 'ORD17963637474506809', 'pending', 219000.00, 0.00, 0.00, 219000.00, NULL, 'delivery', 'standard', 'cod', 0, '2026-12-04 05:55:47', '2026-12-04 05:55:47'),
(66, 16, 'ORD17963645143157492', 'pending', 219000.00, 0.00, 0.00, 219000.00, NULL, 'delivery', 'standard', 'cod', 0, '2026-12-04 06:08:34', '2026-12-04 06:08:34'),
(67, 16, 'ORD17963645348650159', 'pending', 1025000.00, 0.00, 0.00, 1025000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-04 06:08:54', '2026-12-04 06:08:54'),
(77, 16, 'ORD17963657297146821', 'pending', 1025000.00, 0.00, 0.00, 1025000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-04 06:28:49', '2026-12-04 06:28:49'),
(85, 16, 'ORD17963667564166678', 'pending', 1025000.00, 0.00, 0.00, 1025000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-04 06:45:56', '2026-12-04 06:45:56'),
(94, 16, 'ORD17963681608670095', 'pending', 1025000.00, 0.00, 0.00, 1025000.00, NULL, 'delivery', 'standard', 'vnpay', 0, '2026-12-04 07:09:20', '2026-12-04 07:09:20');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `order_items`
--

CREATE TABLE `order_items` (
  `id` int(11) NOT NULL,
  `order_id` int(11) NOT NULL,
  `variant_id` int(11) DEFAULT NULL,
  `quantity` int(11) NOT NULL DEFAULT 1,
  `unit_price` decimal(12,2) NOT NULL,
  `subtotal` decimal(12,2) NOT NULL,
  `flash_sale_item_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Đang đổ dữ liệu cho bảng `order_items`
--

INSERT INTO `order_items` (`id`, `order_id`, `variant_id`, `quantity`, `unit_price`, `subtotal`, `flash_sale_item_id`) VALUES
(36, 22, 32, 1, 512000.00, 512000.00, NULL),
(38, 24, 34, 1, 240000.00, 240000.00, NULL),
(39, 25, 32, 1, 512000.00, 512000.00, NULL),
(40, 26, 32, 1, 512000.00, 512000.00, NULL),
(41, 27, 32, 1, 512000.00, 512000.00, NULL),
(42, 28, 32, 2, 512000.00, 1024000.00, NULL),
(43, 23, 28, 3, 275000.00, 825000.00, NULL),
(45, 30, 26, 1, 1025000.00, 1025000.00, NULL),
(54, 38, 30, 1, 219000.00, 219000.00, NULL),
(55, 39, 26, 1, 1025000.00, 1025000.00, NULL),
(64, 47, 30, 1, 219000.00, 219000.00, NULL),
(65, 48, 26, 1, 1025000.00, 1025000.00, NULL),
(74, 56, 30, 1, 219000.00, 219000.00, NULL),
(75, 57, 26, 1, 1025000.00, 1025000.00, NULL),
(84, 65, 30, 1, 219000.00, 219000.00, NULL),
(85, 66, 30, 1, 219000.00, 219000.00, NULL),
(86, 67, 26, 1, 1025000.00, 1025000.00, NULL),
(97, 77, 26, 1, 1025000.00, 1025000.00, NULL),
(106, 85, 26, 1, 1025000.00, 1025000.00, NULL),
(116, 94, 26, 1, 1025000.00, 1025000.00, NULL),
(124, 21, 33, 1, 485000.00, 485000.00, NULL);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `order_shipments`
--

CREATE TABLE `order_shipments` (
  `id` int(11) NOT NULL,
  `order_id` int(11) NOT NULL,
  `carrier_code` varchar(50) NOT NULL,
  `carrier_name` varchar(100) NOT NULL,
  `tracking_code` varchar(100) DEFAULT NULL,
  `tracking_status` varchar(50) NOT NULL DEFAULT 'created',
  `estimated_delivery_time` datetime DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT current_timestamp(),
  `updated_at` datetime NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `payments`
--

CREATE TABLE `payments` (
  `id` int(11) NOT NULL,
  `order_id` int(11) NOT NULL,
  `payment_method` varchar(50) NOT NULL,
  `payment_status` varchar(20) DEFAULT 'pending',
  `transaction_id` varchar(255) DEFAULT NULL,
  `amount` decimal(12,2) NOT NULL,
  `paid_at` timestamp NULL DEFAULT NULL,
  `payment_gateway` varchar(100) DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Đang đổ dữ liệu cho bảng `payments`
--

INSERT INTO `payments` (`id`, `order_id`, `payment_method`, `payment_status`, `transaction_id`, `amount`, `paid_at`, `payment_gateway`, `created_at`, `updated_at`) VALUES
(6, 21, 'cod', 'pending', NULL, 485000.00, NULL, 'cash', '2026-12-01 00:58:18', '2026-12-01 00:58:18'),
(7, 22, 'cod', 'pending', NULL, 512000.00, NULL, 'cash', '2026-12-01 01:04:09', '2026-12-01 01:04:09'),
(8, 23, 'vnpay', 'completed', '15754422', 588500.00, '2026-12-01 01:15:38', 'vnpay', '2026-12-01 01:14:51', '2026-12-01 01:15:38'),
(9, 24, 'vnpay', 'pending', NULL, 240000.00, NULL, 'vnpay', '2026-12-01 16:30:04', '2026-12-01 16:30:04'),
(10, 25, 'vnpay', 'pending', NULL, 512000.00, NULL, 'vnpay', '2026-12-01 16:31:38', '2026-12-01 16:31:38'),
(11, 26, 'vnpay', 'failed', NULL, 512000.00, NULL, 'vnpay', '2026-12-01 16:42:43', '2026-12-01 16:42:55'),
(12, 27, 'vnpay', 'failed', NULL, 512000.00, NULL, 'vnpay', '2026-12-01 16:44:01', '2026-12-01 16:44:10'),
(13, 28, 'vnpay', 'failed', NULL, 1024000.00, NULL, 'vnpay', '2026-12-01 16:45:43', '2026-12-01 16:45:53'),
(15, 30, 'vnpay', 'pending', NULL, 1025000.00, NULL, 'vnpay', '2026-12-04 04:03:49', '2026-12-04 04:03:49'),
(23, 38, 'cod', 'pending', NULL, 219000.00, NULL, 'cash', '2026-12-04 04:20:39', '2026-12-04 04:20:39'),
(24, 39, 'vnpay', 'pending', NULL, 1025000.00, NULL, 'vnpay', '2026-12-04 04:20:46', '2026-12-04 04:20:46'),
(32, 47, 'cod', 'pending', NULL, 219000.00, NULL, 'cash', '2026-12-04 05:16:03', '2026-12-04 05:16:03'),
(33, 48, 'vnpay', 'pending', NULL, 1025000.00, NULL, 'vnpay', '2026-12-04 05:16:22', '2026-12-04 05:16:22'),
(41, 56, 'cod', 'pending', NULL, 219000.00, NULL, 'cash', '2026-12-04 05:46:02', '2026-12-04 05:46:02'),
(42, 57, 'vnpay', 'pending', NULL, 1025000.00, NULL, 'vnpay', '2026-12-04 05:46:20', '2026-12-04 05:46:20'),
(50, 65, 'cod', 'pending', NULL, 219000.00, NULL, 'cash', '2026-12-04 05:55:47', '2026-12-04 05:55:47'),
(51, 66, 'cod', 'pending', NULL, 219000.00, NULL, 'cash', '2026-12-04 06:08:34', '2026-12-04 06:08:34'),
(52, 67, 'vnpay', 'pending', NULL, 1025000.00, NULL, 'vnpay', '2026-12-04 06:08:54', '2026-12-04 06:08:54'),
(62, 77, 'vnpay', 'pending', NULL, 1025000.00, NULL, 'vnpay', '2026-12-04 06:28:49', '2026-12-04 06:28:49'),
(70, 85, 'vnpay', 'pending', NULL, 1025000.00, NULL, 'vnpay', '2026-12-04 06:45:56', '2026-12-04 06:45:56'),
(79, 94, 'vnpay', 'pending', NULL, 1025000.00, NULL, 'vnpay', '2026-12-04 07:09:20', '2026-12-04 07:09:20');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `products`
--

CREATE TABLE `products` (
  `id` int(11) NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  `slug` varchar(255) DEFAULT NULL,
  `category_id` int(11) DEFAULT NULL,
  `brand_id` int(11) DEFAULT NULL,
  `description` text DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT 1,
  `created_at` timestamp NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Đang đổ dữ liệu cho bảng `products`
--

INSERT INTO `products` (`id`, `name`, `slug`, `category_id`, `brand_id`, `description`, `is_active`, `created_at`) VALUES
(1, 'Sữa bột Similac 5G 2+ 850g/800g (từ 2 tuổi)', 'sb-similac-2-lon-850g', 1, 5, NULL, 1, '2026-05-01 20:04:27'),
(2, 'Sữa bột a2 Platinum Premium Toddler Milk Drink số 3 lon 900g (từ 1 tuổi)', 'sua-bot-a2-platinum-premium-toddler-milk-drink-so-3-lon-900g-tu-1-tuoi', 1, 1, NULL, 1, '2026-05-01 20:04:27'),
(3, 'Sữa bột Enfamil A+ Neuropro C-Sec số 1 400g (0 - 12 tháng)', 'sua-bot-enfamil-a-neuropro-c-sec-so-1-0-12-thang-400g', 1, 7, NULL, 1, '2026-05-01 20:04:27'),
(4, 'Sữa bột Enfagrow A+ Neuropro C-Sec số 2 800g (1 - 3 tuổi)', 'sua-bot-enfagrow-a-neuropro-c-sec-so-2-1-3-tuoi-800g', 1, 7, NULL, 1, '2026-05-01 20:04:27'),
(5, 'Sữa bột NAN InfiniPro A2 6HMO số 3 (đạm quý A2) 800g (2 - 6 tuổi)', 'sua-bot-nan-infinipro-a2-6hmo-so-3-800g', 1, 4, NULL, 1, '2026-05-01 20:04:27'),
(6, 'Sữa bột Morinaga Follow-up Formula Chilmil số 2 320g (6 - 36 tháng)', 'sua-bot-morinaga-follow-up-formula-chilmil-so-2-320g-6-36-thang', 1, 9, NULL, 1, '2026-05-01 20:04:27'),
(7, 'Sữa bột Nutricare Colos 24h Grow Plus 0+ 800g (0 - 1 tuổi)', 'sua-bot-nutricare-colos-24h-grow-plus-0-800g-0-1-tuoi', 1, 8, NULL, 1, '2026-05-01 20:04:27'),
(8, 'Sữa bột Nutricare Colos 24h Grow Plus 2+ 850g (2 - 10 tuổi)', 'sua-bot-nutricare-colos-24h-grow-plus-2-850g', 1, 8, NULL, 1, '2026-05-01 20:04:27'),
(9, 'Sữa bột Nutricare Colos 24h Grow Plus 1+ 850g (1 - 2 tuổi)', 'sua-bot-nutricare-colos-24h-grow-plus-1-850g', 1, 8, NULL, 1, '2026-05-01 20:04:27'),
(10, 'Sữa bột Nutifood GrowPLUS+ xanh nhạt hương vani 2+ 800g (từ 2 tuổi) giúp tiêu hóa', 'sua-bot-nutifood-growplus-xanh-nhat-huong-vani-2-800g', 1, 6, NULL, 1, '2026-05-01 20:04:27'),
(11, 'Sữa bột Nutifood GrowPLUS+ xanh nhạt hương vani 1+ 800g (1 - 2 tuổi) giúp tiêu hóa', 'sua-bot-nutifood-growplus-xanh-nhat-huong-vani-1-800g', 1, 6, NULL, 1, '2026-05-01 20:04:27'),
(12, 'Sữa bột Nutifood GrowPLUS+ xanh nhạt hương vani 0+ 400g (0 - 12 tháng) giúp tiêu hóa', 'sua-bot-nutifood-growplus-xanh-nhat-giup-tieu-hoa-0-400g', 1, 6, NULL, 1, '2026-05-01 20:04:27'),
(13, 'Sữa bột Nutifood GrowPLUS+ xanh nhạt hương vani 0+ 800g (0 - 12 tháng) giúp tiêu hóa', 'sua-bot-nutifood-growplus-xanh-nhat-giup-tieu-hoa-0-800g', 1, 6, NULL, 1, '2026-05-01 20:04:27'),
(14, 'Sữa bột NAN InfiniPro A2 6HMO số 3 (đạm quý A2) 400g (2 - 6 tuổi)', 'sua-bot-nan-infinipro-a2-6hmo-so-3-400g', 1, 4, NULL, 1, '2026-05-01 20:04:27'),
(15, 'Sữa bột NAN InfiniPro A2 6HMO số 2 (đạm quý A2) 400g (1 - 2 tuổi)', 'sua-bot-nan-infinipro-a2-6hmo-so-2-400g', 1, 4, NULL, 1, '2026-05-01 20:04:27'),
(16, 'Sữa bột NAN InfiniPro A2 6HMO số 2 (đạm quý A2) 800g (1 - 2 tuổi)', 'sua-bot-nan-infinipro-a2-6hmo-so-2-800g', 1, 4, NULL, 1, '2026-05-01 20:04:27'),
(17, 'Sữa bột NAN InfiniPro A2 6HMO số 1 (đạm quý A2) 800g (0 - 12 tháng)', 'sua-bot-nan-infinipro-a2-6hmo-so-1-800g', 1, 4, NULL, 1, '2026-05-01 20:04:27'),
(18, 'Sữa bột NAN InfiniPro A2 6HMO số 1 (đạm quý A2) 400g (0 - 12 tháng)', 'sua-bot-nan-infinipro-a2-6hmo-so-1-400g', 1, 4, NULL, 1, '2026-05-01 20:04:27'),
(19, 'Sữa bột Similac Total Protection 2+ 850g/800g (từ 2 tuổi)', 'sb-similac-total-protection-2-lon-850g', 1, 5, NULL, 1, '2026-05-01 20:04:27'),
(20, 'Sữa bột Nutifood GrowPLUS+ vàng 1+ (sữa non) hương vani 800g (1 - 2 tuổi)', 'sua-bot-nutifood-growplus-vang-1-800g-1-2-tuoi', 1, 6, NULL, 1, '2026-05-01 20:04:27'),
(21, 'Sữa bột người lớn Anlene Gold hương vani 800g', 'sua-bot-anlene-gold-huong-vani-lon-800g', 3, 11, NULL, 1, '2026-05-01 20:04:27'),
(22, 'Sữa bột người lớn Anlene Total 10 hương vani 800g (mẫu mới)', 'sua-bot-anlene-total-10-huong-vani-lon-800g', 3, 11, NULL, 1, '2026-05-01 20:04:27'),
(23, 'Sữa bột người lớn Anlene hương vani 800g', 'sua-bot-anlene-huong-vani-lon-800g', 3, 11, NULL, 1, '2026-05-01 20:04:27'),
(24, 'Sữa bột người lớn Anlene Heart Plus 750g', 'sua-bot-anlene-heart-plus-750g', 3, 11, NULL, 1, '2026-05-01 20:04:27'),
(25, 'Sữa bột người lớn Ensure Gold StrengthPro hương vani 380g', 'sua-bot-ensure-gold-strengthpro-huong-vani-lon-380g', 3, 12, NULL, 1, '2026-05-01 20:04:27'),
(26, 'Sữa bột người lớn Ensure Gold StrengthPro hương vani 800g', 'sua-bot-ensure-gold-strengthpro-huong-vani-lon-800g', 3, 12, NULL, 1, '2026-05-01 20:04:27'),
(27, 'Sữa bầu Morinaga hương trà sữa 800g', 'sua-bau-morinaga-vi-tra-sua-hop-800g', 2, 13, NULL, 1, '2026-05-01 20:04:27'),
(28, 'Sữa bầu Enfamama A+ 360° Brain Plus hương vani 400g', 'sua-bau-enfamama-a-huong-vanilla-360-brain-plus-400g', 2, 7, NULL, 1, '2026-05-01 20:04:27'),
(29, 'Sữa bầu Enfamama A+ 360° Brain Plus hương vani 830g', 'sua-bau-enfamama-a-huong-vanilla-360-brain-plus-830g', 2, 7, NULL, 1, '2026-05-01 20:04:27'),
(30, 'Sữa bầu Meiji Mama 350g', 'sua-bot-meiji-mama-lon-350g', 2, 14, NULL, 1, '2026-05-01 20:04:27'),
(31, 'Sữa bầu Friso Gold Mum hương cam 400g', 'sua-bau-frisomum-huong-cam-400g', 2, 15, NULL, 1, '2026-05-01 20:04:27'),
(32, 'Sữa bầu Friso Gold Mum hương cam 900g', 'sua-bot-frisomum-gold-huong-cam-900g', 2, 15, NULL, 1, '2026-05-01 20:04:27'),
(33, 'Sữa bầu Similac Mom hương vani 900g', 'sua-bau-abbott-similac-mom-vani-900g', 2, 5, NULL, 1, '2026-05-01 20:04:27'),
(34, 'Sữa bầu Similac Mom hương vani 400g', 'sua-bau-abbott-similac-mom-vani-400g', 2, 5, NULL, 1, '2026-05-01 20:04:27');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `product_images`
--

CREATE TABLE `product_images` (
  `id` int(11) NOT NULL,
  `variant_id` int(11) DEFAULT NULL,
  `image_url` text DEFAULT NULL,
  `is_main` tinyint(1) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `product_variants`
--

CREATE TABLE `product_variants` (
  `id` int(11) NOT NULL,
  `product_id` int(11) DEFAULT NULL,
  `price` decimal(12,2) DEFAULT NULL,
  `original_price` decimal(12,2) DEFAULT NULL,
  `unit_cost` decimal(12,2) DEFAULT 0.00,
  `stock_quantity` int(11) DEFAULT NULL,
  `min_stock` int(11) NOT NULL DEFAULT 0,
  `sold_count` int(11) DEFAULT 0,
  `weight` varchar(50) DEFAULT NULL,
  `age_range` varchar(100) DEFAULT NULL,
  `flavor` varchar(50) DEFAULT NULL,
  `thumbnail_url` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Đang đổ dữ liệu cho bảng `product_variants`
--

INSERT INTO `product_variants` (`id`, `product_id`, `price`, `original_price`, `unit_cost`, `stock_quantity`, `min_stock`, `sold_count`, `weight`, `age_range`, `flavor`, `thumbnail_url`) VALUES
(1, 1, 505000.00, 585000.00, 0.00, 0, 0, 0, '850g', 'Từ 2 tuổi', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sb-similac-2-lon-850g-thumb160340.jpg'),
(2, 2, 920000.00, 920000.00, 0.00, 20, 0, 0, '900g', 'Từ 1 tuổi', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202511/sua-bot-a2-platinum-premium-toddler-milk-drink-so-3-lon-900g-tu-1-tuoi-thumb113214.jpg'),
(3, 3, 389000.00, 389000.00, 0.00, 10, 0, 0, '400g', '0 - 12 tháng', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202506/sua-bot-enfamil-a-neuropro-c-sec-so-1-0-12-thang-400g-thumb090847.jpg'),
(4, 4, 769000.00, 769000.00, 0.00, 10, 0, 0, '800g', '1 - 3 tuổi', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202506/sua-bot-enfagrow-a-neuropro-c-sec-so-2-1-3-tuoi-800g-thumb011330.jpg'),
(5, 5, 664000.00, 699000.00, 0.00, 10, 0, 0, '800g', '2 - 6 tuổi', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bot-nan-infinipro-a2-6hmo-so-3-800g-thumb172855.jpg'),
(6, 6, 249000.00, 249000.00, 0.00, 10, 0, 0, '320g', '6 - 36 tháng', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202602/sua-bot-morinaga-follow-up-formula-chilmil-so-2-320g-6-36-thang-thumb160653.jpg'),
(7, 7, 402000.00, 402000.00, 0.00, 10, 0, 0, '800g', '0 - 12 tháng', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202601/sua-bot-nutricare-colos-24h-grow-plus-0-800g-0-1-tuoi-thumb140414.jpg'),
(8, 8, 381000.00, 381000.00, 0.00, 10, 0, 0, '850g', '2 - 10 tuổi', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202512/sua-bot-nutricare-colos-24h-grow-plus-2-850g-thumb170001.jpg'),
(9, 9, 386000.00, 386000.00, 0.00, 12, 0, 0, '850g', '1 - 2 tuổi', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202512/sua-bot-nutricare-colos-24h-grow-plus-1-850g-thumb164902.jpg'),
(10, 10, 491000.00, 491000.00, 0.00, 13, 0, 0, '800g', 'Trên 2 tuổi', 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202511/sua-bot-nutifood-growplus-xanh-nhat-huong-vani-2-800g-thumb103115.jpg'),
(11, 11, 522000.00, 522000.00, 0.00, 12, 0, 0, '800g', '1 - 2 tuổi', 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202511/sua-bot-nutifood-growplus-xanh-nhat-huong-vani-1-800g-thumb102442.jpg'),
(12, 12, 309000.00, 309000.00, 0.00, 10, 0, 0, '400g', '0 - 12 tháng', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202511/sua-bot-nutifood-growplus-xanh-nhat-giup-tieu-hoa-0-400g-thumb094639.jpg'),
(13, 13, 555000.00, 555000.00, 0.00, 10, 0, 0, '800g', '0 - 12 tháng', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202511/sua-bot-nutifood-growplus-xanh-nhat-giup-tieu-hoa-0-800g-thumb094700.jpg'),
(14, 14, 332500.00, 350000.00, 0.00, 10, 0, 0, '400g', '2 - 6 tuổi', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bot-nan-infinipro-a2-6hmo-so-3-400g-thumb173122.jpg'),
(15, 15, 390000.00, 390000.00, 0.00, 10, 0, 0, '400g', '1 - 2 tuổi', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bot-nan-infinipro-a2-6hmo-so-2-400g-thumb172116.jpg'),
(16, 16, 790000.00, 790000.00, 0.00, 10, 0, 0, '800g', '1 - 2 tuổi', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bot-nan-infinipro-a2-6hmo-so-2-800g-thumb171842.jpg'),
(17, 17, 799000.00, 799000.00, 0.00, 10, 0, 0, '800g', '0 - 12 tháng', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bot-nan-infinipro-a2-6hmo-so-1-800g-thumb170925.jpg'),
(18, 18, 399000.00, 399000.00, 0.00, 10, 0, 0, '400g', '0 - 12 tháng', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bot-nan-infinipro-a2-6hmo-so-1-400g-thumb171128.jpg'),
(19, 19, 574000.00, 619000.00, 0.00, 10, 0, 0, '850g', 'Trên 2 tuổi', NULL, 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sb-similac-total-protection-2-lon-850g-thumb160214.jpg'),
(20, 20, 525000.00, 525000.00, 0.00, 10, 0, 0, '800g', '1 - 2 tuổi', 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202506/sua-bot-nutifood-growplus-vang-1-800g-1-2-tuoi-thumb015208.jpg'),
(21, 21, 470000.00, 470000.00, 0.00, 10, 0, 0, '800g', NULL, 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bot-anlene-gold-huong-vani-lon-800g-thumb160052.jpg'),
(22, 22, 625000.00, 625000.00, 0.00, 10, 0, 0, '800g', NULL, 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bot-anlene-total-10-huong-vani-lon-800g-thumb153541.jpg'),
(23, 23, 389000.00, 389000.00, 0.00, 10, 0, 0, '800g', NULL, 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bot-anlene-huong-vani-lon-800g-thumb153418.jpg'),
(24, 24, 665000.00, 665000.00, 0.00, 10, 0, 0, '750g', NULL, 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bot-anlene-heart-plus-750g-thumb153228.jpg'),
(25, 25, 414000.00, 450000.00, 0.00, 10, 0, 0, '380g', NULL, 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202506/sua-bot-ensure-gold-strengthpro-huong-vani-lon-800g-thumb160823.jpg'),
(26, 26, 1025000.00, 1025000.00, 0.00, 10, 0, 0, '800g', NULL, 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202506/sua-bot-ensure-gold-strengthpro-huong-vani-lon-800g-thumb160823.jpg'),
(27, 27, 575000.00, 575000.00, 0.00, 10, 0, 0, '800g', NULL, 'Trà sữa', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202506/sua-bau-morinaga-vi-tra-sua-hop-800g-thumb032354.jpg'),
(28, 28, 275000.00, 275000.00, 0.00, 11, 0, 0, '400g', NULL, 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bau-enfamama-a-huong-vanilla-360-brain-plus-400g-thumb165322.jpg'),
(29, 29, 539000.00, 539000.00, 0.00, 10, 0, 0, '830g', NULL, 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202507/sua-bau-enfamama-a-huong-vanilla-360-brain-plus-830g-thumb165516.jpg'),
(30, 30, 219000.00, 219000.00, 0.00, 13, 0, 0, '350g', NULL, 'Tự nhiên', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202506/sua-bot-meiji-mama-lon-350g-thumb094202.jpg'),
(31, 31, 265000.00, 265000.00, 0.00, 10, 0, 0, '400g', NULL, 'Cam', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202508/sua-bau-frisomum-huong-cam-400g-thumb094148211550.jpg'),
(32, 32, 512000.00, 539000.00, 0.00, 28, 0, 0, '900g', NULL, 'Cam', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202508/sua-bot-frisomum-gold-huong-cam-900g-thumb093315211514.jpg'),
(33, 33, 485000.00, 520000.00, 0.00, 21, 0, 0, '900g', NULL, 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202506/sua-bau-abbott-similac-mom-vani-900g-thumb093205.jpg'),
(34, 34, 240000.00, 240000.00, 0.00, 3, 0, 0, '400g', NULL, 'Vani', 'https://img.tgdd.vn/imgt/ecom/f_webp,fit_outside,quality_95/https://cdnv2.tgdd.vn/pim/cdn/images/202506/sua-bau-abbott-similac-mom-vani-400g-thumb094216.jpg');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `reviews`
--

CREATE TABLE `reviews` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `product_id` int(11) NOT NULL,
  `rating` int(11) DEFAULT NULL,
  `comments` text DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `shipment_events`
--

CREATE TABLE `shipment_events` (
  `id` int(11) NOT NULL,
  `shipment_id` int(11) NOT NULL,
  `event_status` varchar(50) NOT NULL,
  `event_message` varchar(255) NOT NULL,
  `event_location` varchar(255) DEFAULT NULL,
  `event_time` datetime NOT NULL,
  `created_at` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `full_name` varchar(100) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `password_hash` varchar(255) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `address` text DEFAULT NULL,
  `role` varchar(20) DEFAULT 'customer',
  `created_at` timestamp NULL DEFAULT current_timestamp(),
  `token` varchar(50) DEFAULT NULL,
  `reset_token_expiry` timestamp NULL DEFAULT NULL,
  `count_failed` int(11) DEFAULT NULL,
  `account_locked` tinyint(4) DEFAULT NULL,
  `lock_time` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Đang đổ dữ liệu cho bảng `users`
--

INSERT INTO `users` (`id`, `full_name`, `email`, `gender`, `password_hash`, `phone`, `address`, `role`, `created_at`, `token`, `reset_token_expiry`, `count_failed`, `account_locked`, `lock_time`) VALUES
(5, 'thomaspham', 'flack25.2@gmail.com', NULL, '$2a$10$iLTckyE26S8xPlvWkqtADOyI1cP6GgDjd0Awh5JIpb9ZQX1tRxHd.', NULL, NULL, 'admin', '2026-04-23 13:40:46', NULL, NULL, 0, 0, NULL),
(6, 'Nguyễn Văn An', 'nguyenvanan@gmail.com', 'Nam', NULL, '0901234567', 'Quận 1, TP. Hồ Chí Minh', 'customer', '2026-12-01 00:49:32', NULL, NULL, 0, 0, NULL),
(7, 'Trần Thị Bình', 'tranthibinh@gmail.com', 'Nữ', NULL, '0912345678', 'Quận 3, TP. Hồ Chí Minh', 'customer', '2026-12-01 00:49:32', NULL, NULL, 0, 0, NULL),
(8, 'Lê Minh Tuấn', 'leminhtuan@gmail.com', 'Nam', NULL, '0923456789', 'Thủ Đức, TP. Hồ Chí Minh', 'customer', '2026-12-01 00:49:32', NULL, NULL, 0, 0, NULL),
(9, 'Phạm Thị Hoa', 'phamthihoa@gmail.com', 'Nữ', NULL, '0934567890', 'Quận 7, TP. Hồ Chí Minh', 'customer', '2026-12-01 00:49:32', NULL, NULL, 0, 1, NULL),
(10, 'Hoàng Quốc Bảo', 'hoangquocbao@gmail.com', 'Nam', NULL, '0945678901', 'Quận Bình Thạnh, TP. Hồ Chí Minh', 'customer', '2026-12-01 00:49:32', NULL, NULL, 0, 0, NULL),
(11, 'Nguyễn Thị Lan', 'nguyenthilan@gmail.com', 'Nữ', NULL, '0956789012', 'Quận 10, TP. Hồ Chí Minh', 'staff', '2026-12-01 00:49:32', NULL, NULL, 0, 1, NULL),
(12, 'Trần Văn Hùng', 'tranvanhung@gmail.com', 'Nam', NULL, '0967890123', 'Quận 5, TP. Hồ Chí Minh', 'staff', '2026-12-01 00:49:32', NULL, NULL, 0, 0, NULL),
(13, 'Lê Thị Mai', 'lethimai@gmail.com', 'Nữ', NULL, '0978901234', 'Quận 12, TP. Hồ Chí Minh', 'customer', '2026-12-01 00:49:32', NULL, NULL, 0, 1, NULL),
(14, 'Phạm Quốc Đạt', 'phamquocdat@gmail.com', 'Nam', NULL, '0989012345', 'Gò Vấp, TP. Hồ Chí Minh', 'customer', '2026-12-01 00:49:32', NULL, NULL, 0, 0, NULL),
(15, 'Admin Milkshop', 'admin@milkshop.com', 'Nam', NULL, '0990123456', 'TP. Hồ Chí Minh', 'admin', '2026-12-01 00:49:32', NULL, NULL, 0, 0, NULL),
(16, 'Ngan', '22130177@st.hcmuaf.edu.vn', NULL, '$2a$10$f7D6bcniwtG4DlOSSxOBTuopVT7vDR/Ug1AbumHipNRWKLkA1uNPu', '0934512345', '20/2, PhÆ°á»ng 4, ThÃ nh phá» TrÃ  Vinh, Tá»nh TrÃ  Vinh', 'customer', '2026-12-01 00:51:00', NULL, NULL, 0, 0, NULL),
(17, 'admin', 'hathingan879@gmail.com', NULL, '$2a$10$KnfhlZolyE.nqipMc.wDYunHx9C.kLMMoDBH4hJ.w8miZTiYVjVyO', NULL, 'Chưa cập nhật', 'admin', '2026-12-01 00:52:15', NULL, NULL, 0, 0, NULL),
(20, 'staff', 'staff123@gmail.com', NULL, '$2a$10$C66TpyscE5Tv21Kt8fs2geL6ymevjyf7SQBU86zmSYblxgGozn/3e', NULL, 'Chưa cập nhật', 'staff', '2026-12-01 17:20:34', NULL, NULL, 0, 0, NULL),
(27, 'customer', 'hathingan978@gmail.com', NULL, '$2a$10$yEd7IEr14XIDXTSg2aXrs.ON5Gf3IJjwPcjGI5g3ctsvSVyzJKsLG', NULL, 'Chưa cập nhật', 'customer', '2026-12-04 04:51:21', NULL, NULL, 0, 0, NULL);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `user_addresses`
--

CREATE TABLE `user_addresses` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `receiver_name` varchar(150) NOT NULL,
  `phone_number` varchar(20) NOT NULL,
  `province` varchar(100) NOT NULL,
  `district` varchar(100) NOT NULL,
  `ward` varchar(100) NOT NULL,
  `street_address` varchar(255) NOT NULL,
  `is_default` tinyint(1) NOT NULL DEFAULT 0,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Đang đổ dữ liệu cho bảng `user_addresses`
--

INSERT INTO `user_addresses` (`id`, `user_id`, `receiver_name`, `phone_number`, `province`, `district`, `ward`, `street_address`, `is_default`, `created_at`, `updated_at`) VALUES
(4, 16, 'Ngân Hà Thị', '0934512345', 'Tỉnh Trà Vinh', 'Thành phố Trà Vinh', 'Phường 4', '20/2', 1, '2026-12-01 00:57:30', '2026-12-01 00:57:30');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `user_wishlist_items`
--

CREATE TABLE `user_wishlist_items` (
  `id` int(11) NOT NULL,
  `user_id` int(11) DEFAULT NULL,
  `variant_id` int(11) DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci ROW_FORMAT=DYNAMIC;

--
-- Chỉ mục cho các bảng đã đổ
--

--
-- Chỉ mục cho bảng `admin_permissions`
--
ALTER TABLE `admin_permissions`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uq_user_module` (`user_id`,`module`);

--
-- Chỉ mục cho bảng `brands`
--
ALTER TABLE `brands`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD UNIQUE KEY `slug` (`slug`) USING BTREE;

--
-- Chỉ mục cho bảng `cart_items`
--
ALTER TABLE `cart_items`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uk_user_variant` (`user_id`,`variant_id`),
  ADD KEY `fk_cart_user` (`user_id`),
  ADD KEY `fk_cart_variant` (`variant_id`);

--
-- Chỉ mục cho bảng `categories`
--
ALTER TABLE `categories`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD UNIQUE KEY `slug` (`slug`) USING BTREE,
  ADD KEY `parent_id` (`parent_id`) USING BTREE;

--
-- Chỉ mục cho bảng `flash_sale_items`
--
ALTER TABLE `flash_sale_items`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD KEY `variant_id` (`variant_id`) USING BTREE;

--
-- Chỉ mục cho bảng `imports`
--
ALTER TABLE `imports`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uk_import_code` (`import_code`),
  ADD KEY `idx_import_date` (`import_date`),
  ADD KEY `idx_import_status` (`status`),
  ADD KEY `idx_import_created_by` (`created_by`);

--
-- Chỉ mục cho bảng `import_items`
--
ALTER TABLE `import_items`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_import_items_import_id` (`import_id`),
  ADD KEY `idx_import_items_variant_id` (`variant_id`);

--
-- Chỉ mục cho bảng `inventory_transactions`
--
ALTER TABLE `inventory_transactions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_inventory_variant_id` (`variant_id`),
  ADD KEY `idx_inventory_ref_import_id` (`ref_import_id`),
  ADD KEY `idx_inventory_type` (`type`),
  ADD KEY `idx_inventory_created_at` (`created_at`),
  ADD KEY `idx_inventory_created_by` (`created_by`);

--
-- Chỉ mục cho bảng `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD UNIQUE KEY `order_code` (`order_code`) USING BTREE,
  ADD KEY `user_id` (`user_id`) USING BTREE,
  ADD KEY `status` (`status`) USING BTREE;

--
-- Chỉ mục cho bảng `order_items`
--
ALTER TABLE `order_items`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD KEY `order_id` (`order_id`) USING BTREE,
  ADD KEY `flash_sale_item_id` (`flash_sale_item_id`) USING BTREE,
  ADD KEY `fk_variant` (`variant_id`) USING BTREE;

--
-- Chỉ mục cho bảng `order_shipments`
--
ALTER TABLE `order_shipments`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uq_order_shipments_order_id` (`order_id`);

--
-- Chỉ mục cho bảng `payments`
--
ALTER TABLE `payments`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD UNIQUE KEY `order_id` (`order_id`) USING BTREE,
  ADD KEY `payment_status` (`payment_status`) USING BTREE,
  ADD KEY `transaction_id` (`transaction_id`) USING BTREE;

--
-- Chỉ mục cho bảng `products`
--
ALTER TABLE `products`
  ADD PRIMARY KEY (`id`) USING BTREE;

--
-- Chỉ mục cho bảng `product_images`
--
ALTER TABLE `product_images`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD KEY `variant_id` (`variant_id`) USING BTREE;

--
-- Chỉ mục cho bảng `product_variants`
--
ALTER TABLE `product_variants`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD KEY `product_id` (`product_id`) USING BTREE;

--
-- Chỉ mục cho bảng `reviews`
--
ALTER TABLE `reviews`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD KEY `user_id` (`user_id`) USING BTREE,
  ADD KEY `product_id` (`product_id`) USING BTREE;

--
-- Chỉ mục cho bảng `shipment_events`
--
ALTER TABLE `shipment_events`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_shipment_events_shipment_time` (`shipment_id`,`event_time`);

--
-- Chỉ mục cho bảng `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD UNIQUE KEY `email` (`email`) USING BTREE;

--
-- Chỉ mục cho bảng `user_addresses`
--
ALTER TABLE `user_addresses`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD KEY `fk_user_addresses_user` (`user_id`) USING BTREE;

--
-- Chỉ mục cho bảng `user_wishlist_items`
--
ALTER TABLE `user_wishlist_items`
  ADD PRIMARY KEY (`id`) USING BTREE,
  ADD KEY `variant_id` (`variant_id`) USING BTREE;

--
-- AUTO_INCREMENT cho các bảng đã đổ
--

--
-- AUTO_INCREMENT cho bảng `admin_permissions`
--
ALTER TABLE `admin_permissions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT cho bảng `brands`
--
ALTER TABLE `brands`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=41;

--
-- AUTO_INCREMENT cho bảng `cart_items`
--
ALTER TABLE `cart_items`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=549;

--
-- AUTO_INCREMENT cho bảng `categories`
--
ALTER TABLE `categories`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=40;

--
-- AUTO_INCREMENT cho bảng `flash_sale_items`
--
ALTER TABLE `flash_sale_items`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT cho bảng `imports`
--
ALTER TABLE `imports`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=39;

--
-- AUTO_INCREMENT cho bảng `import_items`
--
ALTER TABLE `import_items`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=39;

--
-- AUTO_INCREMENT cho bảng `inventory_transactions`
--
ALTER TABLE `inventory_transactions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=39;

--
-- AUTO_INCREMENT cho bảng `orders`
--
ALTER TABLE `orders`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=102;

--
-- AUTO_INCREMENT cho bảng `order_items`
--
ALTER TABLE `order_items`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=125;

--
-- AUTO_INCREMENT cho bảng `order_shipments`
--
ALTER TABLE `order_shipments`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT cho bảng `payments`
--
ALTER TABLE `payments`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=87;

--
-- AUTO_INCREMENT cho bảng `products`
--
ALTER TABLE `products`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=45;

--
-- AUTO_INCREMENT cho bảng `product_images`
--
ALTER TABLE `product_images`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT cho bảng `product_variants`
--
ALTER TABLE `product_variants`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=69;

--
-- AUTO_INCREMENT cho bảng `reviews`
--
ALTER TABLE `reviews`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT cho bảng `shipment_events`
--
ALTER TABLE `shipment_events`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT cho bảng `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=47;

--
-- AUTO_INCREMENT cho bảng `user_addresses`
--
ALTER TABLE `user_addresses`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT cho bảng `user_wishlist_items`
--
ALTER TABLE `user_wishlist_items`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- Các ràng buộc cho các bảng đã đổ
--

--
-- Các ràng buộc cho bảng `admin_permissions`
--
ALTER TABLE `admin_permissions`
  ADD CONSTRAINT `admin_permissions_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `cart_items`
--
ALTER TABLE `cart_items`
  ADD CONSTRAINT `fk_cart_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_cart_variant` FOREIGN KEY (`variant_id`) REFERENCES `product_variants` (`id`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `categories`
--
ALTER TABLE `categories`
  ADD CONSTRAINT `categories_ibfk_1` FOREIGN KEY (`parent_id`) REFERENCES `categories` (`id`);

--
-- Các ràng buộc cho bảng `flash_sale_items`
--
ALTER TABLE `flash_sale_items`
  ADD CONSTRAINT `flash_sale_items_ibfk_1` FOREIGN KEY (`variant_id`) REFERENCES `product_variants` (`id`);

--
-- Các ràng buộc cho bảng `import_items`
--
ALTER TABLE `import_items`
  ADD CONSTRAINT `fk_import_items_import` FOREIGN KEY (`import_id`) REFERENCES `imports` (`id`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_import_items_variant` FOREIGN KEY (`variant_id`) REFERENCES `product_variants` (`id`) ON UPDATE CASCADE;

--
-- Các ràng buộc cho bảng `inventory_transactions`
--
ALTER TABLE `inventory_transactions`
  ADD CONSTRAINT `fk_inventory_import` FOREIGN KEY (`ref_import_id`) REFERENCES `imports` (`id`) ON DELETE SET NULL ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_inventory_variant` FOREIGN KEY (`variant_id`) REFERENCES `product_variants` (`id`) ON UPDATE CASCADE;

--
-- Các ràng buộc cho bảng `order_items`
--
ALTER TABLE `order_items`
  ADD CONSTRAINT `fk_variant` FOREIGN KEY (`variant_id`) REFERENCES `product_variants` (`id`),
  ADD CONSTRAINT `order_items_ibfk_1` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `order_items_ibfk_3` FOREIGN KEY (`flash_sale_item_id`) REFERENCES `flash_sale_items` (`id`) ON DELETE SET NULL;

--
-- Các ràng buộc cho bảng `order_shipments`
--
ALTER TABLE `order_shipments`
  ADD CONSTRAINT `fk_order_shipments_order` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `payments`
--
ALTER TABLE `payments`
  ADD CONSTRAINT `payments_ibfk_1` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`);

--
-- Các ràng buộc cho bảng `product_images`
--
ALTER TABLE `product_images`
  ADD CONSTRAINT `product_images_ibfk_1` FOREIGN KEY (`variant_id`) REFERENCES `product_variants` (`id`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `product_variants`
--
ALTER TABLE `product_variants`
  ADD CONSTRAINT `product_variants_ibfk_1` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `reviews`
--
ALTER TABLE `reviews`
  ADD CONSTRAINT `reviews_ibfk_2` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `shipment_events`
--
ALTER TABLE `shipment_events`
  ADD CONSTRAINT `fk_shipment_events_shipment` FOREIGN KEY (`shipment_id`) REFERENCES `order_shipments` (`id`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `user_wishlist_items`
--
ALTER TABLE `user_wishlist_items`
  ADD CONSTRAINT `user_wishlist_items_ibfk_1` FOREIGN KEY (`variant_id`) REFERENCES `product_variants` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
