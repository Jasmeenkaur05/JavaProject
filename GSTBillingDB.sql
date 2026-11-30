CREATE DATABASE GSTBillingDB;

USE GSTBillingDB;
CREATE TABLE customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    business_name VARCHAR(100) NOT NULL,
    contact_person VARCHAR(100),
    gstin VARCHAR(15) UNIQUE,
    state VARCHAR(50),
    state_code VARCHAR(2)
);

CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    gst_rate DECIMAL(5,2) NOT NULL,
    quantity_available INT NOT NULL DEFAULT 0
);

CREATE TABLE gst_rates (
    rate_id INT PRIMARY KEY AUTO_INCREMENT,
    rate_name VARCHAR(50) NOT NULL,
    percentage DECIMAL(5,2) NOT NULL
);

CREATE TABLE invoices (
    invoice_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    invoice_date DATE NOT NULL,
    taxable_amount DECIMAL(12,2) DEFAULT 0,
    total_tax DECIMAL(12,2) DEFAULT 0,
    grand_total DECIMAL(12,2) DEFAULT 0,
    status VARCHAR(20) DEFAULT 'ACTIVE',

    FOREIGN KEY (customer_id)
    REFERENCES customers(customer_id)
);

CREATE TABLE invoice_items (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    invoice_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    taxable_value DECIMAL(12,2) NOT NULL,
    cgst DECIMAL(12,2) DEFAULT 0,
    sgst DECIMAL(12,2) DEFAULT 0,
    igst DECIMAL(12,2) DEFAULT 0,
    tax_amount DECIMAL(12,2) DEFAULT 0,
    total_amount DECIMAL(12,2) NOT NULL,

    FOREIGN KEY (invoice_id)
    REFERENCES invoices(invoice_id),

    FOREIGN KEY (product_id)
    REFERENCES products(product_id)
);

INSERT INTO gst_rates (rate_name, percentage)
VALUES
('GST 5%', 5.00),
('GST 12%', 12.00),
('GST 18%', 18.00),
('GST 28%', 28.00);

SELECT * FROM gst_rates;

USE GSTBillingDB;

SELECT * FROM customers;

SELECT * FROM products;SELECT * FROM invoices;

SELECT * FROM invoice_items;

SELECT * FROM products;
SELECT * FROM invoices;
SELECT * FROM invoice_items;

SELECT * FROM invoices;

SELECT * FROM invoice_items;

SELECT invoice_id, status
FROM invoices
WHERE invoice_id = 1001;

ALTER TABLE invoices
ADD COLUMN original_invoice_id INT NULL,
ADD COLUMN entry_type VARCHAR(20) NOT NULL DEFAULT 'SALE',
ADD CONSTRAINT fk_original_invoice
FOREIGN KEY (original_invoice_id)
REFERENCES invoices(invoice_id);










