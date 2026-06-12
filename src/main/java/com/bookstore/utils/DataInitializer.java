package com.bookstore.utils;

import com.bookstore.entity.Book;
import com.bookstore.entity.Category;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public void run(String... args) {
        if (categoryRepository.count() == 0) {
            Category sgk = categoryRepository.save(Category.builder().name("Sách Giáo Khoa").build());
            Category tieuThuyet = categoryRepository.save(Category.builder().name("Văn Học - Tiểu Thuyết").build());
            Category kyNang = categoryRepository.save(Category.builder().name("Kỹ Năng Sống").build());
            Category it = categoryRepository.save(Category.builder().name("Công Nghệ & IT").build());

            // Ảnh Unsplash chất lượng cao (Sách giáo khoa / Trường học)
            String imgSgk1 = "https://images.unsplash.com/photo-1503676260728-1c00da094a0b?q=80&w=400&auto=format&fit=crop";
            String imgSgk2 = "https://images.unsplash.com/photo-1456735190827-d1262f71b8a3?q=80&w=400&auto=format&fit=crop";
            String imgSgk3 = "https://images.unsplash.com/photo-1509062522246-3755977927d7?q=80&w=400&auto=format&fit=crop";
            // Ảnh Tiểu thuyết / Truyện
            String imgNovel1 = "https://images.unsplash.com/photo-1474932430478-367d16b99031?q=80&w=400&auto=format&fit=crop";
            String imgNovel2 = "https://images.unsplash.com/photo-1543002588-bfa74002ed7e?q=80&w=400&auto=format&fit=crop";
            String imgNovel3 = "https://images.unsplash.com/photo-1544947950-fa07a98d237f?q=80&w=400&auto=format&fit=crop";
            // Ảnh Kỹ Năng / Tài Chính
            String imgSkill1 = "https://images.unsplash.com/photo-1553729459-efe14ef20594?q=80&w=400&auto=format&fit=crop";
            String imgSkill2 = "https://images.unsplash.com/photo-1551836022-d5d88e9218df?q=80&w=400&auto=format&fit=crop";
            String imgSkill3 = "https://images.unsplash.com/photo-1522071820081-009f0129c71c?q=80&w=400&auto=format&fit=crop";
            // Ảnh IT / Lập Trình
            String imgIt1 = "https://images.unsplash.com/photo-1518770660439-4636190af475?q=80&w=400&auto=format&fit=crop";
            String imgIt2 = "https://images.unsplash.com/photo-1555066931-4365d14bab8c?q=80&w=400&auto=format&fit=crop";
            String imgIt3 = "https://images.unsplash.com/photo-1526379095098-d400fd0bf935?q=80&w=400&auto=format&fit=crop";

            bookRepository.saveAll(Arrays.asList(
                Book.builder().title("Toán Học Lớp 7 - Tập 1").author("Bộ Giáo Dục").price(15000.0).stockQuantity(100).category(sgk).image(imgSgk1).build(),
                Book.builder().title("Ngữ Văn Lớp 7 - Tập 1").author("Bộ Giáo Dục").price(14000.0).stockQuantity(120).category(sgk).image(imgSgk2).build(),
                Book.builder().title("Tiếng Anh Lớp 7").author("Bộ Giáo Dục").price(25000.0).stockQuantity(80).category(sgk).image(imgSgk3).build(),
                Book.builder().title("Vật Lý Lớp 7").author("Bộ Giáo Dục").price(12000.0).stockQuantity(90).category(sgk).image(imgSgk1).build(),
                Book.builder().title("Sinh Học Lớp 7").author("Bộ Giáo Dục").price(13500.0).stockQuantity(80).category(sgk).image(imgSgk2).build(),
                Book.builder().title("Lịch Sử Lớp 7").author("Bộ Giáo Dục").price(11000.0).stockQuantity(150).category(sgk).image(imgSgk3).build(),

                Book.builder().title("Nhà Giả Kim").author("Paulo Coelho").price(79000.0).stockQuantity(50).category(tieuThuyet).image(imgNovel1).build(),
                Book.builder().title("Đắc Nhân Tâm").author("Dale Carnegie").price(85000.0).stockQuantity(40).category(tieuThuyet).image(imgNovel2).build(),
                Book.builder().title("Số Đỏ").author("Vũ Trọng Phụng").price(65000.0).stockQuantity(30).category(tieuThuyet).image(imgNovel3).build(),
                Book.builder().title("Dế Mèn Phiêu Lưu Ký").author("Tô Hoài").price(45000.0).stockQuantity(60).category(tieuThuyet).image(imgNovel1).build(),
                Book.builder().title("Hai Số Phận").author("Jeffrey Archer").price(120000.0).stockQuantity(25).category(tieuThuyet).image(imgNovel2).build(),
                Book.builder().title("Tội Ác Và Hình Phạt").author("Fyodor Dostoevsky").price(150000.0).stockQuantity(15).category(tieuThuyet).image(imgNovel3).build(),

                Book.builder().title("Cha Giàu Cha Nghèo").author("Robert Kiyosaki").price(95000.0).stockQuantity(70).category(kyNang).image(imgSkill1).build(),
                Book.builder().title("Nghĩ Giàu Làm Giàu").author("Napoleon Hill").price(88000.0).stockQuantity(55).category(kyNang).image(imgSkill2).build(),
                Book.builder().title("Sức Mạnh Tiềm Thức").author("Joseph Murphy").price(110000.0).stockQuantity(45).category(kyNang).image(imgSkill3).build(),
                Book.builder().title("Hành Trình Về Phương Đông").author("Baird T. Spalding").price(105000.0).stockQuantity(65).category(kyNang).image(imgSkill1).build(),
                Book.builder().title("Lối Sống Tối Giản").author("Sasaki Fumio").price(75000.0).stockQuantity(80).category(kyNang).image(imgSkill2).build(),
                Book.builder().title("Đọc Vị Bất Kỳ Ai").author("David J. Lieberman").price(82000.0).stockQuantity(35).category(kyNang).image(imgSkill3).build(),

                Book.builder().title("Clean Code").author("Robert C. Martin").price(300000.0).stockQuantity(30).category(it).image(imgIt1).build(),
                Book.builder().title("Spring Boot in Action").author("Craig Walls").price(250000.0).stockQuantity(20).category(it).image(imgIt2).build(),
                Book.builder().title("Effective Java").author("Joshua Bloch").price(280000.0).stockQuantity(40).category(it).image(imgIt3).build(),
                Book.builder().title("Design Patterns").author("Gang of Four").price(350000.0).stockQuantity(15).category(it).image(imgIt1).build(),
                Book.builder().title("Grokking Algorithms").author("Aditya Bhargava").price(220000.0).stockQuantity(25).category(it).image(imgIt2).build(),
                Book.builder().title("Database Design").author("Michael J. Hernandez").price(270000.0).stockQuantity(18).category(it).image(imgIt3).build()
            ));
        }
    }
}