-- MySQL dump 10.13  Distrib 8.0.36, for Win64 (x86_64)
--
-- Host: localhost    Database: fashionistashaven
-- ------------------------------------------------------
-- Server version	8.0.36

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `feedbacks`
--

DROP TABLE IF EXISTS `feedbacks`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `feedbacks` (
  `f_id` int NOT NULL AUTO_INCREMENT,
  `u_id` int NOT NULL,
  `f_star` int NOT NULL,
  `f_description` varchar(1000) NOT NULL,
  PRIMARY KEY (`f_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `feedbacks`
--

LOCK TABLES `feedbacks` WRITE;
/*!40000 ALTER TABLE `feedbacks` DISABLE KEYS */;
INSERT INTO `feedbacks` VALUES (1,10000,4,'Absolutely love shopping at Fashionista\'s Haven! The selection of trendy clothing and accessories is unparalleled. Every time I visit the website, I find something new and exciting to add to my wardrobe. Plus, the quality of the products is top-notch, and the prices are reasonable. I\'m always recommending this site to my friends!'),(2,10001,5,'Fashionista\'s Haven is my go-to destination for all things fashion. Whether I\'m looking for a statement piece for a special occasion or everyday essentials, I can always count on finding exactly what I need here. The website is easy to navigate, and the checkout process is seamless. Plus, the customer service team is incredibly helpful and responsive. I\'m a loyal customer for life!'),(3,10002,4,'I recently discovered Fashionista\'s Haven, and I\'m obsessed! The curated collections are so on-trend, and I love that they offer a wide range of sizes to accommodate every body type. Shopping here feels like browsing through a fashion magazine – it\'s that good! Plus, the shipping is fast, and the packaging is always so chic. I can\'t wait to place my next order!'),(4,10003,5,'Fashionista\'s Haven is a fashion lover\'s dream come true! I\'ve been shopping here for years, and I\'m continually impressed by the selection and quality of the products. Whether I\'m looking for a classic staple piece or a bold statement item, I can always find exactly what I\'m looking for. Plus, the website is user-friendly, and the customer service is second to none. Keep up the fantastic work!'),(5,10004,4,'I can\'t say enough good things about Fashionista\'s Haven! The website is my go-to destination whenever I need to update my wardrobe. The selection is always on-trend, and the prices are incredibly affordable. Plus, I love that they offer free returns – it gives me peace of mind knowing that I can easily exchange an item if it doesn\'t work out. Highly recommend shopping here!');
/*!40000 ALTER TABLE `feedbacks` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-05-09 14:18:55
