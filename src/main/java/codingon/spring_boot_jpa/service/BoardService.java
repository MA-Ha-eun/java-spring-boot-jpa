package codingon.spring_boot_jpa.service;

import codingon.spring_boot_jpa.dto.PostDTO;
import codingon.spring_boot_jpa.entity.Post;
import codingon.spring_boot_jpa.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BoardService {
    @Autowired
    private BoardRepository boardRepository;

    public List<PostDTO> getAllPosts() {
        List<Post> posts = boardRepository.findAll();
        List<PostDTO> postDTOs = new ArrayList<>();
        for (Post post:posts) {
            PostDTO postDTO = convertToDto(post);
            postDTOs.add(postDTO);
        }
        return postDTOs;
    }

    public List<PostDTO> getPostByWriter(String writer) {
        List<Post> posts = boardRepository.findByWriter(writer);
        List<PostDTO> postDTOs = new ArrayList<>();
        for (Post post: posts) {
            postDTOs.add(convertToDto(post));
        }
        return postDTOs;
    }

    // 추가
    public List<PostDTO> searchPosts(String keyword) {
        List<Post> posts = boardRepository.findByTitleContainingOrWriterContainingOrContentContaining(keyword, keyword, keyword);

        List<PostDTO> postDTOs = new ArrayList<>();
        for (Post post: posts) {
            postDTOs.add(convertToDto(post));
        }

        return postDTOs;
    }

    public void createPost(PostDTO postDTO) {
        Post post = convertToEntity(postDTO);
        boardRepository.save(post);
    }

    public void updatePost(Long id, PostDTO postDTO) {
        Post post = convertToEntityWithId(id, postDTO);
        boardRepository.save(post);
    }

    public void deletePost(Long id) {
        boardRepository.deleteById(id);
    }

    private Post convertToEntity(PostDTO dto) {
        return Post.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .content(dto.getContent())
                .writer(dto.getWriter())
                .build();
    }

    private Post convertToEntityWithId(Long id, PostDTO dto) {
        return Post.builder()
                .id(id)
                .title(dto.getTitle())
                .content(dto.getContent())
                .writer(dto.getWriter())
                .build();
    }

    private PostDTO convertToDto(Post post) {
        return PostDTO.builder()
                .no((int) (post.getId() + 100))
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .writer(post.getWriter())
                .build();
    }
}
