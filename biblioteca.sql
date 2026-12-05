-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: biblioteca
-- ------------------------------------------------------
-- Server version	8.0.46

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
-- Table structure for table `emprestimo`
--

DROP TABLE IF EXISTS `emprestimo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `emprestimo` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `data_devolucao_prevista` date DEFAULT NULL,
  `data_emprestimo` date DEFAULT NULL,
  `devolvido` bit(1) NOT NULL,
  `leitor_id` bigint DEFAULT NULL,
  `livro_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKlilfuvtc8ex5icbh261au7lx5` (`leitor_id`),
  KEY `FKlraqo5mkov260qr5h3es93sgr` (`livro_id`),
  CONSTRAINT `FKlilfuvtc8ex5icbh261au7lx5` FOREIGN KEY (`leitor_id`) REFERENCES `leitor` (`id`),
  CONSTRAINT `FKlraqo5mkov260qr5h3es93sgr` FOREIGN KEY (`livro_id`) REFERENCES `livro` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `emprestimo`
--

LOCK TABLES `emprestimo` WRITE;
/*!40000 ALTER TABLE `emprestimo` DISABLE KEYS */;
INSERT INTO `emprestimo` VALUES (1,'2026-12-01','2026-11-24',_binary '',1,1),(2,'2026-12-04','2026-11-24',_binary '',2,2);
/*!40000 ALTER TABLE `emprestimo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `leitor`
--

DROP TABLE IF EXISTS `leitor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `leitor` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cpf` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `nome` varchar(255) DEFAULT NULL,
  `perfil` enum('ADMIN','LEITOR') DEFAULT NULL,
  `senha` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `leitor`
--

LOCK TABLES `leitor` WRITE;
/*!40000 ALTER TABLE `leitor` DISABLE KEYS */;
INSERT INTO `leitor` VALUES (1,'000.000.000-00','admin@biblioteca.com','Administrador','ADMIN','$2a$10$hlzKyeVFD7FfRNsrY9r6bOTAz1HQQje2Tv801Lu4Rcd5/BcQbRXhm'),(2,'000.000.000-00','usuario1@biblioteca.com','Fernando','LEITOR','$2a$10$4Tvs1f1efKUcTpDGAkMZFelstNpuzm4dqQLXrBsspEiG3vdNbP/2S');
/*!40000 ALTER TABLE `leitor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `livro`
--

DROP TABLE IF EXISTS `livro`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `livro` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `ano_publicacao` int DEFAULT NULL,
  `autor` varchar(255) DEFAULT NULL,
  `disponivel` bit(1) NOT NULL,
  `editora` varchar(255) DEFAULT NULL,
  `genero` varchar(255) DEFAULT NULL,
  `titulo` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=58 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `livro`
--

LOCK TABLES `livro` WRITE;
/*!40000 ALTER TABLE `livro` DISABLE KEYS */;
INSERT INTO `livro` VALUES (1,2020,'Ana Luiza',_binary '','Alamo','Romance','Beco do rosario'),(2,1998,'Machado de Assis',_binary '','IFRN','Tragédia','Dom Casmurro'),(4,1997,'J. K. Rowling',_binary '','ROCCO','Literatura Infantil','Harry Potter e a Pedra Filosofal '),(5,11794,'	Miguel de Cervantes Saavedra',_binary '','Livraria José Olympio Editora','Aventura','Dom Quixote'),(6,1998,'J.K. Rowling',_binary '','Rocco','Fantasia','Harry Potter e a Câmara Secreta'),(7,1999,'J.K. Rowling',_binary '','Rocco','Fantasia','Harry Potter e o Prisioneiro de Azkaban'),(8,2000,'J.K. Rowling',_binary '','Rocco','Fantasia','Harry Potter e o Cálice de Fogo'),(9,2003,'J.K. Rowling',_binary '','Rocco','Fantasia','Harry Potter e a Ordem da Fênix'),(10,2005,'J.K. Rowling',_binary '','Rocco','Fantasia','Harry Potter e o Enigma do Príncipe'),(11,2007,'J.K. Rowling',_binary '','Rocco','Fantasia','Harry Potter e as Relíquias da Morte'),(12,1943,'Antoine de Saint-Exupéry',_binary '','Agir','Literatura Infantil','O Pequeno Príncipe'),(13,1976,'Lygia Bojunga',_binary '','Casa Lygia Bojunga','Literatura Infantil','A Bolsa Amarela'),(14,1931,'Monteiro Lobato',_binary '','Globinho','Literatura Infantil','Reinações de Narizinho'),(15,1980,'Ziraldo',_binary '','Melhoramentos','Literatura Infantil','O Menino Maluquinho'),(16,1988,'Roald Dahl',_binary '','Martins Fontes','Literatura Infantil','Matilda'),(17,2005,'Rick Riordan',_binary '','Intrínseca','Aventura','Percy Jackson e o Ladrão de Raios'),(18,1890,'Aluísio Azevedo',_binary '','Ática','Clássico','O Cortiço'),(19,1937,'Jorge Amado',_binary '','Companhia das Letras','Romance','Capitães da Areia'),(20,1938,'Graciliano Ramos',_binary '','Record','Clássico','Vidas Secas'),(21,1881,'Machado de Assis',_binary '','Penguin','Clássico','Memórias Póstumas de Brás Cubas'),(22,1865,'José de Alencar',_binary '','Ática','Romance','Iracema'),(23,1977,'Clarice Lispector',_binary '','Rocco','Romance','A Hora da Estrela'),(24,1955,'Ariano Suassuna',_binary '','Nova Fronteira','Teatro','O Auto da Compadecida'),(25,1813,'Jane Austen',_binary '','Martin Claret','Romance','Orgulho e Preconceito'),(26,1949,'George Orwell',_binary '','Companhia das Letras','Ficção Científica','1984'),(27,1945,'George Orwell',_binary '','Companhia das Letras','Clássico','A Revolução dos Bichos'),(28,1937,'J.R.R. Tolkien',_binary '','HarperCollins','Fantasia','O Hobbit'),(29,1950,'C.S. Lewis',_binary '','WMF Martins Fontes','Fantasia','As Crônicas de Nárnia: O Leão, a Feiticeira e o Guarda-Roupa'),(30,2005,'Markus Zusak',_binary '','Intrínseca','Drama','A Menina que Roubava Livros');
/*!40000 ALTER TABLE `livro` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-05 14:28:06
