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
-- Table structure for table `user_address`
--

DROP TABLE IF EXISTS `user_address`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_address` (
  `ua_id` int NOT NULL AUTO_INCREMENT,
  `u_id` int DEFAULT NULL,
  `ua_name` varchar(200) NOT NULL,
  `ua_phnumber` bigint DEFAULT NULL,
  `ua_alternativephnumber` bigint DEFAULT NULL,
  `ua_zipcode` int DEFAULT NULL,
  `ua_state` varchar(100) NOT NULL,
  `ua_city` varchar(100) NOT NULL,
  `ua_houseno` varchar(100) NOT NULL,
  `ua_road_colony` varchar(200) NOT NULL,
  `ua_landmark` varchar(200) NOT NULL,
  PRIMARY KEY (`ua_id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_address`
--

LOCK TABLES `user_address` WRITE;
/*!40000 ALTER TABLE `user_address` DISABLE KEYS */;
INSERT INTO `user_address` VALUES (1,10002,'Atri Biswas',9064234449,NULL,743331,'West Bengal','Diamond Harbour','N/A','Boranagar','s'),(2,10002,'Atri Biswas',9064234449,9064234449,743331,'West Bengal','Diamond Harbour','N/A','Dr. B. C. Roy Road','After Nabajagaran Sangha Club'),(3,10002,'SMITA PAL',9064234449,NULL,743331,'West Bengal','South 24 Parganas','76/13E','Boranagar','Near Milangar Club'),(9,10000,'Atri Biswas',9064234449,NULL,743331,'West Bengal','South 24 Parganas','N/A','Bhagabanpur, Ward No. - 04, Diamond Harbour','After Nabajagaran Sangha Club'),(10,10002,'Atri Biswas',9064234449,NULL,743331,'West Bengal','Diamond Harbour','N/A','Dr. B. C. Roy Road','After Nabajagaran Sangha Club'),(11,10002,'Atri Biswas',9064234449,NULL,743331,'West Bengal','Diamond Harbour','N/A','Dr. B. C. Roy Road','After Nabajagaran Sangha Club');
/*!40000 ALTER TABLE `user_address` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-05-09 14:18:54
