-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 18-06-2026 a las 17:21:50
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `db_atacama_domes`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `domo`
--

CREATE TABLE `domo` (
  `id` bigint(20) NOT NULL,
  `capacidad` int(11) DEFAULT NULL,
  `descripcion` varchar(1000) DEFAULT NULL,
  `estado` enum('DISPONIBLE','MANTENIMIENTO','NO_DISPONIBLE') DEFAULT NULL,
  `nombre` varchar(255) DEFAULT NULL,
  `precio_noche` int(11) DEFAULT NULL,
  `sector` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `domo`
--

INSERT INTO `domo` (`id`, `capacidad`, `descripcion`, `estado`, `nombre`, `precio_noche`, `sector`) VALUES
(1, 2, 'Domo con vista panorámica a las montañas, perfecto para una escapada romántica.', 'DISPONIBLE', 'Domo Estrella', 120000, 'Norte'),
(2, 4, 'Ideal para familias, con acceso directo a rutas de senderismo.', 'DISPONIBLE', 'Domo Aventura', 150000, 'Este'),
(3, 2, 'Tranquilo y acogedor, rodeado de bosques naturales.', 'MANTENIMIENTO', 'Domo Serenidad', 110000, 'Sur'),
(4, 3, 'La experiencia premium con todas las comodidades de lujo.', 'DISPONIBLE', 'Domo Luxury', 200000, 'Centro'),
(5, 2, 'Perfecto para observar atardeceres inolvidables.', 'DISPONIBLE', 'Domo Vista', 130000, 'Oeste'),
(6, 6, 'Espacioso domo ideal para grupos grandes.', 'DISPONIBLE', 'Domo Familia', 180000, 'Norte');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `reserva`
--

CREATE TABLE `reserva` (
  `id` bigint(20) NOT NULL,
  `cantidad_huespedes` int(11) DEFAULT NULL,
  `correo_cliente` varchar(255) DEFAULT NULL,
  `estado_reserva` enum('CANCELADA','CONFIRMADA','PENDIENTE') DEFAULT NULL,
  `fecha_fin` date DEFAULT NULL,
  `fecha_inicio` date DEFAULT NULL,
  `nombre_cliente` varchar(255) DEFAULT NULL,
  `total` int(11) DEFAULT NULL,
  `domo_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `reserva`
--

INSERT INTO `reserva` (`id`, `cantidad_huespedes`, `correo_cliente`, `estado_reserva`, `fecha_fin`, `fecha_inicio`, `nombre_cliente`, `total`, `domo_id`) VALUES
(1, 2, 'usuarioDemo@test.cl', 'CONFIRMADA', '2026-06-20', '2026-06-16', 'Usuario Demo', 480000, 1),
(2, 4, 'AlejandraVillareal@test.cl', 'CONFIRMADA', '2026-07-08', '2026-07-05', 'Alejandra Villareal', 450000, 2),
(3, 5, 'VicenteSilva@test.cl', 'CONFIRMADA', '2026-08-15', '2026-08-10', 'Vicente Silva', 900000, 6),
(4, 2, 'AlexanderVillaroel@test.cl', 'CANCELADA', '2026-09-14', '2026-09-12', 'Alexander Villaroel', 260000, 5);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `domo`
--
ALTER TABLE `domo`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `reserva`
--
ALTER TABLE `reserva`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKl1pvyjixqr152pu74einp25ke` (`domo_id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `domo`
--
ALTER TABLE `domo`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `reserva`
--
ALTER TABLE `reserva`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `reserva`
--
ALTER TABLE `reserva`
  ADD CONSTRAINT `FKl1pvyjixqr152pu74einp25ke` FOREIGN KEY (`domo_id`) REFERENCES `domo` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
