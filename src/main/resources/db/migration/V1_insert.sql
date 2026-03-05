-- V1__init_schema.sql

-- Удаляем старые таблицы если они есть
DROP TABLE IF EXISTS item_orders CASCADE;
DROP TABLE IF EXISTS orders CASCADE;
DROP TABLE IF EXISTS items CASCADE;
DROP TABLE IF EXISTS categories CASCADE;

-- Таблицы
CREATE TABLE categories (
                            id BIGSERIAL PRIMARY KEY,
                            name VARCHAR(255) NOT NULL
);

CREATE TABLE items (
                       id BIGSERIAL PRIMARY KEY,
                       name VARCHAR(255) NOT NULL,
                       price NUMERIC(19,2),
                       category_id BIGINT REFERENCES categories(id)
);

CREATE TABLE orders (
                        id BIGSERIAL PRIMARY KEY,
                        total_amount NUMERIC(19,2) DEFAULT 0
);

CREATE TABLE item_orders (
                             id BIGSERIAL PRIMARY KEY,
                             order_id BIGINT NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
                             item_id BIGINT NOT NULL REFERENCES items(id),
                             quantity INT NOT NULL
);

-- Данные
INSERT INTO categories (name) VALUES
                                  ('Groceries'),
                                  ('Shoes'),
                                  ('Clothes');

INSERT INTO items (name, price, category_id) VALUES
                                                 ('Apple', 150.00, 1),
                                                 ('Banana', 100.00, 1),
                                                 ('Milk', 450.00, 1),
                                                 ('Bread', 350.00, 1),
                                                 ('Running Shoes', 12000.00, 2),
                                                 ('Sneakers', 15000.00, 2),
                                                 ('Leather Boots', 25000.00, 2),
                                                 ('T-shirt', 3500.00, 3),
                                                 ('Jeans', 7500.00, 3),
                                                 ('Jacket', 12000.00, 3);

INSERT INTO orders (total_amount) VALUES
                                      (0),
                                      (0),
                                      (0);

INSERT INTO item_orders (order_id, item_id, quantity) VALUES
                                                          (1, 1, 5),  -- Apple
                                                          (1, 3, 2),  -- Milk
                                                          (1, 8, 1),  -- T-shirt
                                                          (2, 2, 10), -- Banana
                                                          (2, 5, 1),  -- Running Shoes
                                                          (2, 9, 2),  -- Jeans
                                                          (3, 4, 3),  -- Bread
                                                          (3, 6, 1),  -- Sneakers
                                                          (3, 10, 1), -- Jacket

                                                       (3, 7, 2);  -- Leather Boots

                                                       SELECT name  FROM items;