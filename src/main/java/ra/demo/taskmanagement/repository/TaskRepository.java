package ra.demo.taskmanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.taskmanagement.model.Task;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>(Arrays.asList(
            new Task(1L, "Học Spring Boot", "Làm quen với IoC và DI", "Cao", 1L),
            new Task(2L, "Thiết kế CSDL", "Viết script SQL cho bài tập", "Trung bình", 1L),
            new Task(3L, "Fix bug UI", "Sửa lỗi hiển thị trên mobile", "Thấp", 2L),
            new Task(4L, "Viết báo cáo RUP", "Hoàn thiện document quy trình RUP", "Cao", 3L),
            new Task(5L, "Test Selenium", "Tự động hóa kiểm thử trang web", "Cao", 2L),
            new Task(6L, "Luyện TOEIC", "Làm bài tập part 5", "Trung bình", 1L),
            new Task(7L, "Vẽ bản đồ GIS", "Sử dụng ArcGIS xác định ranh giới", "Cao", 3L),
            new Task(8L, "Lập trình C#", "Làm app quản lý thư viện", "Trung bình", 2L),
            new Task(9L, "Review code", "Kiểm tra mã nguồn của team", "Thấp", 3L),
            new Task(10L, "Học Flutter", "Tạo màn hình Login cơ bản", "Trung bình", 1L)
    ));

    public List<Task> findAll() {
        return tasks;
    }

    public void save(Task task) {
        tasks.add(task);
    }
}
