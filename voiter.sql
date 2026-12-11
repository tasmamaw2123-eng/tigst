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
-- Table structure for table `depart`
--

CREATE TABLE `depart` (
  `stud_name` varchar(50) NOT NULL,
  `dep_id` int(11) NOT NULL,
  `dep_name` varchar(22) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `depart`
--

INSERT INTO `depart` (`stud_name`, `dep_id`, `dep_name`) VALUES
('abebe', 6, 'software'),
('birhanu', 7, 'Software Engineering'),
('arsema', 19, 'Software Engineering'),
('bazet', 25, 'Software Engineering'),
('yshy', 27, 'Software Engineering');

-- --------------------------------------------------------

--
-- Table structure for table `stud`
--

CREATE TABLE `stud` (
  `id` int(11) NOT NULL,
  `fname` varchar(33) DEFAULT NULL,
  `lname` varchar(22) DEFAULT NULL,
  `sex` varchar(11) DEFAULT NULL,
  `age` int(11) DEFAULT NULL,
  `GPA` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `stud`
--

INSERT INTO `stud` (`id`, `fname`, `lname`, `sex`, `age`, `GPA`) VALUES
(1, 'tigst', 'asmamaw', 'F', 23, 3.9),
(2, 'tigst', 'asmamaw', 'F', 23, 3.9),
(3, 'YESHY', 'asefa', 'F', 26, 3.5),
(4, 'senayit', 'kediru', 'F', 24, 3.5),
(5, 'senayit', 'aleminew', 'F', 22, 3.5),
(6, 'tigst', 'asmamaw', 'F', 23, 3.9),
(7, 'kedanu', 'amare', 'M', 28, 3.5),
(8, 'muluken', 'gashaw', 'M', 28, 3.5),
(9, 'arsema', 'amare', 'F', 30, 3.5),
(10, 'meke', 'marru', 'm', 29, 3.5),
(11, 'tihun', ' wende ', 'F', 23, 3.5),
(121, 'agere', 'asmamw', 'F', 26, 3.5);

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

-- --------------------------------------------------------

--
-- Table structure for table `stuuvot`
--

CREATE TABLE `stuuvot` (
  `id` int(11) DEFAULT NULL,
  `fname` varchar(33) DEFAULT NULL,
  `lname` varchar(22) DEFAULT NULL,
  `sex` varchar(11) DEFAULT NULL,
  `age` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `depart`
--
ALTER TABLE `depart`
  ADD PRIMARY KEY (`dep_id`),
  ADD UNIQUE KEY `stud_name` (`stud_name`);

--
-- Indexes for table `stud`
--
ALTER TABLE `stud`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `stude`
--
ALTER TABLE `stude`
  ADD PRIMARY KEY (`stud_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `depart`
--
ALTER TABLE `depart`
  MODIFY `dep_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=29;

--
-- AUTO_INCREMENT for table `stude`
--
ALTER TABLE `stude`
  MODIFY `stud_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=59;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
