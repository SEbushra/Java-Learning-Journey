package com.acmw.Repository;

import com.acmw.Model.User;
import java.util.Optional;

public interface UserRepository {
    void save(User user);

    boolean existsByEmail(String email);

    Optional<User> findUserById(int id);

    Optional<User> findUserByEmail(String email);

    boolean existsByEmailAndIdNot(String email, int id);

    void update(User user);
}
