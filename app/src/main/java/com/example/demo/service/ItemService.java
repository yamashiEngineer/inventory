package com.example.demo.service;

import com.example.demo.entity.Item;
import com.example.demo.repository.ItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ItemService {

    private final ItemRepository itemRepository;

    public List<Item> findAll() {
        return itemRepository.findAllByOrderByIdDesc();
    }

    public Item findById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("指定されたデータ（ID: " + id + "）が見つかりません。"));
    }

    /**
     * 商品名とカテゴリによる部分一致検索（未入力時は全件取得）
     */
    public List<Item> searchProducts(String productName, String category) {
        // nullが送られてきた場合は空文字""に変換（SQL側で LIKE '%%' となり全件ヒットする）
        String nameParam = (productName == null) ? "" : productName;
        String categoryParam = (category == null) ? "" : category;

        // 宣言した小文字の変数（インスタンス）からメソッドを呼び出す
        return itemRepository.findByProductNameContainingAndCategoryContaining(nameParam, categoryParam);
    }

    @Transactional
    public void save(Item item) {
        // ※ここにドメイン固有の相関チェック（例: 開始日と終了日の逆転など）を挟む
        itemRepository.save(item);
    }

    @Transactional
    public void delete(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new IllegalArgumentException("削除対象のデータ（ID: " + id + "）が存在しません。");
        }
        itemRepository.deleteById(id);
    }

//    public List<Object[]> getSummary() {
//        return itemRepository.summarizeByCategory();
//    }
}