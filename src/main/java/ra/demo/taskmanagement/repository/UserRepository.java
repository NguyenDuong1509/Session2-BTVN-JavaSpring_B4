package ra.demo.taskmanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.taskmanagement.model.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>(Arrays.asList(
            new User(1L, "nguyenvietduong", "duong@example.com", "ADMIN"),
            new User(2L, "nguyenvana", "nva@example.com", "USER"),
            new User(3L, "tranthib", "ttb@example.com", "USER")
    ));

    public List<User> findAll() {
        return users;
    }

    public User findById(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
