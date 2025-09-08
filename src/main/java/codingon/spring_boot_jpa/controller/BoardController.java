package codingon.spring_boot_jpa.controller;

import codingon.spring_boot_jpa.dto.PostDTO;
import codingon.spring_boot_jpa.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/board")
public class BoardController {

    @Autowired
    BoardService boardService;

    @GetMapping
    public List<PostDTO> listPosts() {
        return boardService.getAllPosts();
    }

    @GetMapping("/{writer}")
    public List<PostDTO> getPostByWriter(@PathVariable String writer) {
        return boardService.getPostByWriter(writer);
    }

    // 추가
    @GetMapping("/search")
    public List<PostDTO> searchPosts(@RequestParam String keyword) {
        return boardService.searchPosts(keyword);
    }

    @PostMapping
    public PostDTO createPost(@RequestBody PostDTO postDTO) {
        boardService.createPost(postDTO);
        return postDTO;
    }

    @PutMapping("/{id}")
    public PostDTO updatePost(@PathVariable Long id, @RequestBody PostDTO postDTO) {
        boardService.updatePost(id, postDTO);
        return postDTO;
    }

    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id) {
        boardService.deletePost(id);
    }
}
