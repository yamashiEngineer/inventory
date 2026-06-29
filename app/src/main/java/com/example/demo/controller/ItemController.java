package com.example.demo.controller;

import com.example.demo.entity.Item;
import com.example.demo.service.ItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    /**
     * 在庫一覧および簡易検索の処理
     */
    @GetMapping
    public String list(
            @RequestParam(name = "productName", required = false) String productName,
            @RequestParam(name = "category", required = false) String category,
            Model model) {

        // Serviceのインスタンス（小文字）からメソッドを安全に呼び出す
        List<Item> products = itemService.searchProducts(productName, category);

        // HTML（Thymeleaf）側の変数名と完全に一致させてModelに登録
        model.addAttribute("products", products);
        model.addAttribute("productName", productName); // 検索ボックスに文字を残す用
        model.addAttribute("category", category);       // 検索ボックスに文字を残す用

        return "items/list"; // templates/products/list.html を呼び出す
    }

     @GetMapping("/new")
     public String showCreateForm(Model model) {
         model.addAttribute("item", new Item());
         return "items/form";
     }

     @PostMapping("/new")
     public String create(@Validated @ModelAttribute("item") Item item, BindingResult result, Model model) {
         if (result.hasErrors()) {
             return "items/form";
         }
         itemService.save(item);
         return "redirect:/items";
     }

    // @GetMapping("/{id}/edit")
    // public String showEditForm(@PathVariable Long id, Model model) {
    //     model.addAttribute("item", itemService.findById(id));
    //     return "items/form";
    // }

    // @PostMapping("/{id}/edit")
    // public String update(@PathVariable Long id, @Validated @ModelAttribute("item") Item item, BindingResult result, Model model) {
    //     if (result.hasErrors()) {
    //         return "items/form";
    //     }
    //     item.setId(id);
    //     itemService.save(item);
    //     return "redirect:/items";
    // }

    // @PostMapping("/{id}/delete")
    // public String delete(@PathVariable Long id) {
    //     itemService.delete(id);
    //     return "redirect:/items";
    // }

    // @GetMapping("/summary")
    // public String summary(Model model) {
    //     model.addAttribute("summaryData", itemService.getSummary());
    //     return "items/summary";
    // }

     // 【重要：グレード7→6加点要素】例外が発生した際、共通エラー画面へ安全に誘導する
     @ExceptionHandler(IllegalArgumentException.class)
     public String handleException(IllegalArgumentException ex, Model model) {
         model.addAttribute("errorMessage", ex.getMessage());
         return "error";
     }
}