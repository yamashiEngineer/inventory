package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import java.time.LocalDateTime;


@Entity
@Table(name = "products")
@Data
@DynamicInsert // 👈 これを追加！ (nullのカラムをINSERT文から除外する)
@DynamicUpdate // 👈 ついでにこれも付けておくと、更新時も変更があったカラムだけSQLにしてくれます
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "商品名は必須入力です")
    @Size(max = 100, message = "名称は100文字以内で入力してください")
    private String product_name;

    @NotBlank(message = "カテゴリは必須です")
    @Size(max = 50, message = "カテゴリは50文字以内で入力してください")
    private String category;

    @NotNull(message = "単価は必須です")
    @Min(value = 0, message = "0以上の数値を入力してください")
    private Integer price;

    @NotNull(message = "在庫数は必須入力です")
    @Min(value = 0, message = "0以上の数値を入力してください")
    private Integer stock_quantity;

    private LocalDateTime updated_at;
}