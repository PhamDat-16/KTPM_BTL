package com.bookstore.controller.admin;

import com.bookstore.entity.Book;
import com.bookstore.service.BookService;
import com.bookstore.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
// Lưu ý: Cần thêm logic upload file thực tế vào một thư mục static/images/

@Controller
@RequestMapping("/admin/books")
@RequiredArgsConstructor
public class AdminBookController {

    private final BookService bookService;
    private final CategoryService categoryService;

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "admin/book-list"; // templates/admin/book-list.html
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/book-form";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") Book book, 
                           @RequestParam("imageFile") MultipartFile imageFile) {
        // TODO: Viết hàm utility xử lý lưu file ảnh vào ổ cứng và set tên file vào object book
        // if (!imageFile.isEmpty()) { 
        //     String fileName = FileUploadUtil.saveFile(imageFile);
        //     book.setImage(fileName); 
        // }
        
        bookService.saveBook(book);
        return "redirect:/admin/books";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.getBookById(id));
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/book-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/admin/books";
    }
}