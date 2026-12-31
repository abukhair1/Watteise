CREATE DATABASE IF NOT EXISTS wattwise;
USE wattwise;

CREATE TABLE IF NOT EXISTS electricity_readings (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  home_name VARCHAR(100) NOT NULL,
  reading_month CHAR(7) NOT NULL,
  units INT NOT NULL,
  rate_per_unit DECIMAL(10,2) NOT NULL,
  created_at DATETIME NOT NULL,
  CONSTRAINT uk_home_month UNIQUE (home_name, reading_month)
);
