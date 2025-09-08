package codingon.spring_boot_jpa.repository;

import codingon.spring_boot_jpa.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoardRepository extends JpaRepository<Post, Long> {
    // 작성자명 조회
    List<Post> findByWriter(String writer);

    // 추가
    // 작성자명/제목/내용에 특정 문자열 포함된 모든 게시물 찾기
    List<Post> findByTitleContainingOrWriterContainingOrContentContaining(String writer, String title, String content);
    // -> 파생 쿼리 -> 메서드명 규칙 필수 -> Containing은 반드시 필드명 뒤에 붙어야
}