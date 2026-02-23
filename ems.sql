-- phpMyAdmin SQL Dump
-- version 4.2.11
-- http://www.phpmyadmin.net
--
-- Host: 127.0.0.1
-- Generation Time: May 26, 2018 at 11:45 AM
-- Server version: 5.6.21
-- PHP Version: 5.6.3

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;

--
-- Database: `ems`
--

-- --------------------------------------------------------

--
-- Table structure for table `addemployee`
--

CREATE TABLE IF NOT EXISTS `addemployee` (
  `EmployeeID` bigint(20) NOT NULL,
  `EmployeeName` varchar(250) NOT NULL,
  `Gender` varchar(200) NOT NULL,
  `Religion` varchar(200) NOT NULL,
  `MaritalStatus` varchar(200) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `addemployee`
--

INSERT INTO `addemployee` (`EmployeeID`, `EmployeeName`, `Gender`, `Religion`, `MaritalStatus`) VALUES
(101, 'Rabbi', 'Male', 'Muslim', 'Single'),
(102, 'Shipon', 'Male', 'Muslim', 'Single'),
(103, 'Mehedi', 'Male', 'Muslim', 'Single'),
(104, 'Juwel', 'Male', 'Muslim', 'Single'),
(105, 'A', 'Male', 'Muslim', 'Single');

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
