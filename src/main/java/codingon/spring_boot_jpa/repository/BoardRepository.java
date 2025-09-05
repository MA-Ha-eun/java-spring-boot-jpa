package codingon.spring_boot_jpa.repository;

import codingon.spring_boot_jpa.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BoardRepository extends JpaRepository<Post, Long> {
    List<Post> findByWriter(String writer);
}
