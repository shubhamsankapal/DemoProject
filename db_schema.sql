CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(120) NOT NULL,
  phone VARCHAR(20) UNIQUE NOT NULL,
  role VARCHAR(20) NOT NULL,
  blocked BOOLEAN DEFAULT FALSE,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE addresses (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  label VARCHAR(50) NOT NULL,
  full_address VARCHAR(255) NOT NULL,
  latitude DOUBLE NOT NULL,
  longitude DOUBLE NOT NULL,
  FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE services (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(120) UNIQUE NOT NULL,
  base_price DECIMAL(10,2) NOT NULL,
  active BOOLEAN DEFAULT TRUE
);

CREATE TABLE providers (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT UNIQUE NOT NULL,
  aadhar_number VARCHAR(20),
  pan_number VARCHAR(20),
  document_url VARCHAR(255),
  approved BOOLEAN DEFAULT FALSE,
  commission_percent DECIMAL(5,2) DEFAULT 15.00,
  rating DECIMAL(3,2) DEFAULT 0.00,
  total_ratings INT DEFAULT 0,
  service_radius_km DECIMAL(5,2) DEFAULT 10.00,
  latitude DOUBLE,
  longitude DOUBLE,
  FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE provider_service_pricing (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  provider_user_id BIGINT NOT NULL,
  service_id BIGINT NOT NULL,
  price DECIMAL(10,2) NOT NULL,
  UNIQUE(provider_user_id, service_id),
  FOREIGN KEY (provider_user_id) REFERENCES users(id),
  FOREIGN KEY (service_id) REFERENCES services(id)
);

CREATE TABLE bookings (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  customer_id BIGINT NOT NULL,
  provider_id BIGINT,
  service_id BIGINT NOT NULL,
  address_id BIGINT NOT NULL,
  description TEXT,
  image_url VARCHAR(255),
  latitude DOUBLE,
  longitude DOUBLE,
  schedule_at DATETIME,
  status VARCHAR(50) NOT NULL,
  final_price DECIMAL(10,2),
  FOREIGN KEY (customer_id) REFERENCES users(id),
  FOREIGN KEY (provider_id) REFERENCES users(id),
  FOREIGN KEY (service_id) REFERENCES services(id),
  FOREIGN KEY (address_id) REFERENCES addresses(id)
);

CREATE TABLE payments (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  booking_id BIGINT NOT NULL UNIQUE,
  amount DECIMAL(10,2) NOT NULL,
  method VARCHAR(20) NOT NULL,
  status VARCHAR(20) NOT NULL,
  transaction_ref VARCHAR(120),
  paid_at DATETIME,
  FOREIGN KEY (booking_id) REFERENCES bookings(id)
);

CREATE TABLE reviews (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  booking_id BIGINT NOT NULL,
  customer_id BIGINT NOT NULL,
  provider_id BIGINT NOT NULL,
  rating INT NOT NULL,
  comment TEXT,
  created_at DATETIME,
  FOREIGN KEY (booking_id) REFERENCES bookings(id),
  FOREIGN KEY (customer_id) REFERENCES users(id),
  FOREIGN KEY (provider_id) REFERENCES users(id)
);
