package com.example.demo;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.dto.CommentsDto;
import com.example.demo.entity.Posts;
import com.example.demo.service.PostsService;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class PostsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PostsService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetPort() throws Exception {
        Mockito.when(service.getPort()).thenReturn("8081");

        mockMvc.perform(get("/api/posts/comments/port"))
                .andExpect(status().isOk())
                .andExpect(content().string("8081"));
    }

    @Test
    public void testGetAllPosts() throws Exception {

        Posts p1 = new Posts(1, "Himanshu", "Post-1", "Description-1");
        Posts p2 = new Posts(2, "Rahul", "Post-2", "Description-2");

        List<Posts> list = new ArrayList<>();
        list.add(p1);
        list.add(p2);

        Mockito.when(service.getAllPosts()).thenReturn(list);

        mockMvc.perform(get("/api/posts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].postId", is(1)))
                .andExpect(jsonPath("$[0].author", is("Himanshu")))
                .andExpect(jsonPath("$[1].title", is("Post-2")));
    }

    @Test
    public void testAddPost() throws Exception {

        Posts post = new Posts(1, "Himanshu", "New Post", "New Desc");

        Mockito.when(service.addPost(Mockito.any(Posts.class))).thenReturn(post);

        mockMvc.perform(post("/api/posts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(post)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.postId", is(1)))
                .andExpect(jsonPath("$.author", is("Himanshu")))
                .andExpect(jsonPath("$.title", is("New Post")))
                .andExpect(jsonPath("$.description", is("New Desc")));
    }

    @Test
    public void testGetCommentsByPostId() throws Exception {

        CommentsDto c1 = new CommentsDto(1, "comment-1", "user1", 1);
        CommentsDto c2 = new CommentsDto(2, "comment-2", "user2", 1);

        List<CommentsDto> comments = new ArrayList<>();
        comments.add(c1);
        comments.add(c2);

        Mockito.when(service.getCommentsByPostId(1)).thenReturn(comments);

        mockMvc.perform(get("/api/posts/comments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[1].comment", is("comment-2")));
    }
}