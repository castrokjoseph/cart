-- data.sql - Place this file in src/main/resources/
-- This will be executed automatically on application startup

INSERT INTO PRODUCT (AVAILABLE, BRAND, CATEGORY, DESC, NAME, PRICE, QUANTITY, RELEASE_DATE) VALUES
(TRUE, 'Samsung', 'Electronics', 'Latest flagship smartphone with advanced camera', 'Galaxy S24 Ultra', 1199.99, 25, '2024-01-15'),
(TRUE, 'Apple', 'Electronics', 'Professional laptop for creative professionals', 'MacBook Pro 16"', 2499.00, 12, '2023-10-30'),
(FALSE, 'Nike', 'Sports', 'High-performance running shoes with air cushioning', 'Air Max 270', 129.99, 0, '2023-09-12'),
(TRUE, 'Sony', 'Electronics', 'Wireless noise-canceling headphones', 'WH-1000XM5', 399.99, 18, '2023-05-20'),
(TRUE, 'IKEA', 'Furniture', 'Modern ergonomic office chair with lumbar support', 'Markus Chair', 189.00, 8, '2024-02-01'),
(TRUE, 'Levi''s', 'Clothing', 'Classic straight-fit denim jeans', '501 Original Jeans', 79.99, 45, '2023-08-15'),
(TRUE, 'KitchenAid', 'Appliances', 'Professional stand mixer with multiple attachments', 'Artisan Series Mixer', 379.99, 6, '2023-11-08'),
(FALSE, 'Adidas', 'Sports', 'Lightweight training sneakers for gym workouts', 'Ultraboost 23', 189.99, 0, '2024-03-22'),
(TRUE, 'Dell', 'Electronics', '27-inch 4K monitor with USB-C connectivity', 'UltraSharp U2723QE', 649.99, 14, '2023-12-05'),
(TRUE, 'Dyson', 'Appliances', 'Cordless vacuum cleaner with powerful suction', 'V15 Detect', 749.99, 9, '2024-01-28'),
(TRUE, 'Patagonia', 'Clothing', 'Eco-friendly fleece jacket for outdoor activities', 'Better Sweater Fleece', 99.00, 22, '2023-10-12'),
(TRUE, 'Instant Pot', 'Appliances', 'Multi-functional electric pressure cooker', 'Duo 7-in-1', 99.95, 31, '2023-09-30'),
(FALSE, 'Canon', 'Electronics', 'Mirrorless camera with 4K video recording', 'EOS R6 Mark II', 2499.00, 0, '2024-02-14'),
(TRUE, 'Zara', 'Clothing', 'Elegant business blazer for professional wear', 'Structured Blazer', 129.90, 16, '2024-01-10'),
(TRUE, 'Philips', 'Electronics', 'Smart LED bulb with color changing capability', 'Hue Color Bulb', 49.99, 67, '2023-07-25'),
(TRUE, 'Microsoft', 'Electronics', 'Wireless gaming controller with haptic feedback', 'Xbox Series X Controller', 59.99, 33, '2023-11-15'),
(TRUE, 'The North Face', 'Clothing', 'Waterproof hiking jacket for outdoor adventures', 'Venture 2 Jacket', 99.00, 19, '2024-03-08'),
(FALSE, 'Bose', 'Electronics', 'Premium wireless earbuds with noise cancellation', 'QuietComfort Earbuds', 279.99, 0, '2023-12-20'),
(TRUE, 'Herman Miller', 'Furniture', 'Adjustable standing desk for home office', 'Jarvis Desk', 599.00, 4, '2024-01-22'),
(TRUE, 'Yeti', 'Outdoors', 'Insulated stainless steel water bottle', 'Rambler 32oz', 39.95, 52, '2023-06-10');