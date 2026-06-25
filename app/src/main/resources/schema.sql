-- 起動のたびに古いテーブルを削除して作り直す場合
DROP TABLE IF EXISTS products;

-- テーブルが既に存在する場合は作成をスキップする
CREATE TABLE IF NOT EXISTS products (
    id INT NOT NULL AUTO_INCREMENT COMMENT '商品ID(自動採番)',
    product_name VARCHAR(100) NOT NULL COMMENT '商品名',
    category VARCHAR(50) NOT NULL COMMENT 'カテゴリ',
    price INT NOT NULL DEFAULT 0 COMMENT '単価(円)',
    stock_quantity INT NOT NULL DEFAULT 0 COMMENT '在庫数',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最終更新日時',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;