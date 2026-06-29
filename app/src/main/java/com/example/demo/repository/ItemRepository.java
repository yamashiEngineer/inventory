package com.example.demo.repository;

import com.example.demo.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {
    
    // 一覧の並び替え（必要に応じてソート順を変更）
    List<Item> findAllByOrderByIdDesc();

    // Containingを付与することで、SQLの「LIKE %検索文字%」を自動生成します
    List<Item> findByProductNameContainingAndCategoryContaining(String productName, String category);

    // 【発展要件】GROUP BY と集計関数（COUNT, SUMなど）の王道テンプレート
    // 汎用性を持たせるため、戻り値は List<Object[]> で受けるのが最も安全です
    // @Query("SELECT i.category, COUNT(i), SUM(i.amount) FROM Item i GROUP BY i.category")
    // List<Object[]> summarizeByCategory();
}