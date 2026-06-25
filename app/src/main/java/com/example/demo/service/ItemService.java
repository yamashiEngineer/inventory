package com.example.demo.service;

import com.example.demo.entity.Item;
import com.example.demo.repository.ItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<Item> findAll() {
        return itemRepository.findAllByOrderByIdDesc();
    }

    public Item findById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("指定されたデータ（ID: " + id + "）が見つかりません。"));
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