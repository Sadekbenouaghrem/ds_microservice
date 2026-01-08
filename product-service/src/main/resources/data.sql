INSERT INTO product (id, name, category, price, image_url) VALUES
(1, 'T-shirt Running Pro', 'running', 29.99, 'https://via.placeholder.com/150/1E90FF/FFFFFF?text=Running'),
(2, 'Leggings Yoga Flex', 'yoga', 39.99, 'https://via.placeholder.com/150/32CD32/FFFFFF?text=Yoga'),
(3, 'Veste Sport Imperméable', 'fitness', 59.99, 'https://via.placeholder.com/150/FF4500/FFFFFF?text=Fitness'),
(4, 'Short de Football', 'football', 24.99, 'https://via.placeholder.com/150/4169E1/FFFFFF?text=Football'),
(5, 'Brassière Sport', 'fitness', 19.99, 'https://via.placeholder.com/150/FF69B4/FFFFFF?text=Brassiere');

-- Verify data is loaded
SELECT * FROM product;
