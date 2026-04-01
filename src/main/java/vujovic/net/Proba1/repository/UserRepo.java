package vujovic.net.Proba1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vujovic.net.Proba1.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {
}
