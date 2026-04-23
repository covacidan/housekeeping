package housekeeping.tineretului.service;

import housekeeping.tineretului.model.User;

import java.util.List;

public interface UserService {

    List<User> findAll();

    User findById(Long id);

    User createUser(String name, String email, String rawPassword, String role);

    User updateUser(Long id, String name, String email, String rawPassword, String role);

    void deleteUser(Long id);
}
