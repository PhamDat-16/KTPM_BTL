package com.bookstore.controller.web;

import com.bookstore.entity.Book;
import com.bookstore.service.BookService;
import com.bookstore.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final BookService bookService;
    private final CategoryService categoryService;

    @GetMapping("/")
    public String index(@RequestParam(value = "keyword", required = false) String keyword,
                        @RequestParam(value = "minPrice", required = false) Double minPrice,
                        @RequestParam(value = "maxPrice", required = false) Double maxPrice,
                        @RequestParam(value = "categoryId", required = false) Long categoryId,
                        @RequestParam(value = "page", defaultValue = "1") int page,
                        Model model) {
        
        int pageSize = 8; // Vẫn load 8 cuốn/trang cực mượt
        Page<Book> bookPage = bookService.searchAndFilterBooks(keyword, minPrice, maxPrice, categoryId, page, pageSize);
        
        model.addAttribute("books", bookPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", bookPage.getTotalPages());
        model.addAttribute("totalItems", bookPage.getTotalElements());
        
        model.addAttribute("keyword", keyword);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("categoryId", categoryId);
        
        if (categoryId != null) {
            model.addAttribute("currentCategory", categoryService.getCategoryById(categoryId));
        }
        
        return "web/index";
    }
}