DROP DATABASE IF EXISTS pubs;
CREATE DATABASE IF NOT EXISTS pubs;
USE pubs;

DROP TABLE IF EXISTS authors;
CREATE TABLE authors (
  au_id CHAR(11) NOT NULL,
  au_lname VARCHAR(40) NOT NULL,
  au_fname VARCHAR(20) NOT NULL,
  phone CHAR(12) NOT NULL DEFAULT 'UNKNOWN',
  address VARCHAR(40) NULL,
  city VARCHAR(20) NULL,
  state CHAR(2) NULL,
  zip CHAR(5) NULL,
  contract INT NOT NULL,
  CHECK (au_id REGEXP '^[0-9][0-9][0-9]-[0-9][0-9]-[0-9][0-9][0-9][0-9]$'),
  CHECK (zip REGEXP '^[0-9][0-9][0-9][0-9][0-9]$'),
  PRIMARY KEY (au_id)
);

DROP TABLE IF EXISTS publishers;
CREATE TABLE publishers (
  pub_id CHAR(4) NOT NULL,
  pub_name VARCHAR(40) NULL,
  city VARCHAR(20) NULL,
  state CHAR(2) NULL,
  country VARCHAR(30) NULL DEFAULT 'USA',
  PRIMARY KEY (pub_id),
  CHECK ((pub_id IN ('1389', '0736', '0877', '1622', '1756') OR pub_id REGEXP '^99[0-9][0-9]$'))
);

DROP TABLE IF EXISTS titles;
CREATE TABLE titles (
  title_id VARCHAR(10) NOT NULL,
  title VARCHAR(80) NOT NULL,
  type CHAR(12) NOT NULL DEFAULT 'UNDECIDED',
  pub_id CHAR(4) NULL,
  price DOUBLE NULL,
  advance DOUBLE NULL,
  royalty INT NULL,
  ytd_sales INT NULL,
  notes VARCHAR(200) NULL,
  pubdate DATETIME NOT NULL,
  PRIMARY KEY (title_id),
  FOREIGN KEY (pub_id) REFERENCES publishers (pub_id)
);

DROP TABLE IF EXISTS titleauthor;
CREATE TABLE titleauthor (
  au_id VARCHAR(11) NOT NULL,
  title_id VARCHAR(10) NOT NULL,
  au_ord TINYINT NULL,
  royaltyper INT NULL,
  PRIMARY KEY (au_id, title_id),
  FOREIGN KEY (au_id) REFERENCES authors (au_id),
  FOREIGN KEY (title_id) REFERENCES titles (title_id)
);

DROP TABLE IF EXISTS stores;
CREATE TABLE stores (
  stor_id CHAR(4) NOT NULL,
  stor_name VARCHAR(40) NULL,
  stor_address VARCHAR(40) NULL,
  city VARCHAR(20) NULL,
  state CHAR(2) NULL,
  zip CHAR(5) NULL,
  PRIMARY KEY (stor_id)
);

DROP TABLE IF EXISTS sales;
CREATE TABLE sales (
  stor_id CHAR(4) NOT NULL,
  ord_num VARCHAR(20) NOT NULL,
  ord_date TIMESTAMP NOT NULL,
  qty SMALLINT NOT NULL,
  payterms VARCHAR(12) NOT NULL,
  title_id VARCHAR(10) NOT NULL,
  PRIMARY KEY (stor_id, ord_num, title_id),
  FOREIGN KEY (stor_id) REFERENCES stores (stor_id),
  FOREIGN KEY (title_id) REFERENCES titles (title_id)
);

DROP TABLE IF EXISTS roysched;
CREATE TABLE roysched (
  roysched_id INT PRIMARY KEY AUTO_INCREMENT,
  title_id VARCHAR(10),
  lorange INT NULL,
  hirange INT NULL,
  royalty INT NULL,
  FOREIGN KEY (title_id) REFERENCES titles (title_id)
);

DROP TABLE IF EXISTS discounts;
CREATE TABLE discounts (
  discounttype VARCHAR(40) NOT NULL,
  stor_id CHAR(4) NULL,
  lowqty SMALLINT NULL,
  highqty SMALLINT NULL,
  discount DECIMAL(4,2) NOT NULL,
  FOREIGN KEY (stor_id) REFERENCES stores (stor_id)
);

DROP TABLE IF EXISTS jobs;
CREATE TABLE jobs (
  job_id SMALLINT NOT NULL AUTO_INCREMENT,
  job_desc VARCHAR(50) NOT NULL DEFAULT 'New Position - title not formalized yet',
  min_lvl INT NOT NULL,
  max_lvl INT NOT NULL,
  PRIMARY KEY (job_id),
  CHECK (min_lvl >= 10),
  CHECK (max_lvl <= 250)
);

DROP TABLE IF EXISTS employee;
CREATE TABLE employee (
  emp_id VARCHAR(10) NOT NULL,
  fname VARCHAR(20) NOT NULL,
  minit CHAR(1) NULL,
  lname VARCHAR(30) NOT NULL,
  job_id SMALLINT NOT NULL DEFAULT 1,
  job_lvl INT DEFAULT 10,
  pub_id CHAR(4) NOT NULL DEFAULT '9952',
  hire_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP(),
  PRIMARY KEY (emp_id),
  CHECK (
    emp_id REGEXP '^[A-Z][A-Z][A-Z][1-9][0-9][0-9][0-9][0-9][FM]$'
    OR emp_id REGEXP '^[A-Z]-[A-Z][1-9][0-9][0-9][0-9][0-9][FM]$'
  ),
  FOREIGN KEY (job_id) REFERENCES jobs (job_id),
  FOREIGN KEY (pub_id) REFERENCES publishers (pub_id)
);
