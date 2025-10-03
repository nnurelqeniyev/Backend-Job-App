package az.edu.itbrains.job.repositories;

import az.edu.itbrains.job.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmailIgnoreCase(String email);


    @Query(nativeQuery = true,value = "SELECT * FROM userViews")
    List<User> getUsersByDates(String name);
}