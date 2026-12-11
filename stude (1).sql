-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: May 24, 2026 at 07:35 PM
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
-- Database: `voiter`
--

-- --------------------------------------------------------

--
-- Table structure for table `stude`
--

CREATE TABLE `stude` (
  `stud_id` int(11) NOT NULL,
  `username` varchar(22) DEFAULT NULL,
  `password` varchar(22) DEFAULT NULL,
  `Email` varchar(100) DEFAULT NULL,
  `Batch` varchar(50) DEFAULT NULL,
  `role` varchar(22) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `stude`
--

INSERT INTO `stude` (`stud_id`, `username`, `password`, `Email`, `Batch`, `role`) VALUES
(1, 'tigstasmamaw', 'tt', 'TG@gmail.com', 'half', 'admin'),
(2, 'birhanu', 'bb', NULL, NULL, 'student'),
(3, 'arsema', 'aa', NULL, NULL, 'student'),
(4, 'abel', 'ab', NULL, NULL, 'student'),
(5, 'yshy', 'yy', NULL, NULL, 'student'),
(23, 'senaytalmneu', 'se', 'se@gmail.com', 'normal', 'admin'),
(32, 'senaytalmneu', 'se', 'se@gmail.com', 'normal', 'admin'),
(33, 'amugmare', 'amam', 'amu@gmail.com', 'half', 'student'),
(44, 'brasmu', 'brbr', 'br@gmail.com', 'half', 'student'),
(55, 'senaytalmneu', 'se', 'se@gmail.com', 'normal', 'student'),
(56, 'alemitu', 'al', 'ale@gmail.com', 'half', 'student'),
(57, 'Birhaun', '12121212', 'bir', 'sencod', 'admin'),
(58, 'bazet', 'ba', 'ba@gmail.com', 'normal', 'student');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `stude`
--
ALTER TABLE `stude`
  ADD PRIMARY KEY (`stud_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `stude`
--
ALTER TABLE `stude`
  MODIFY `stud_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=59;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
