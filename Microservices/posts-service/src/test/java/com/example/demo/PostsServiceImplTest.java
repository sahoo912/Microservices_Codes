package com.example.demo;


import org.junit.jupiter.api.Test;


import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.dao.PostsRepository;
import com.example.demo.dto.CommentsDto;
import com.example.demo.entity.Posts;
import com.example.demo.kafka.CommentRequestProducer;
import com.example.demo.kafka.CommentResponseConsumer;
import com.example.demo.service.PostsServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class PostsServiceImplTest {

    @Mock
    private PostsRepository repo;

    @Mock
    private CommentRequestProducer producer;

    @Mock
    private CommentResponseConsumer consumer;

    @InjectMocks
    private PostsServiceImpl service;

    private Posts post;

    @BeforeEach
    void setup() {
        post = new Posts(1, "Himanshu", "Title", "Description");
    }

    // ✅ Test getAllPosts()
    @Test
    public void testGetAllPosts() {

        List<Posts> list = new ArrayList<>();
        list.add(post);

        when(repo.findAll()).thenReturn(list);

        List<Posts> result = service.getAllPosts();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAuthor()).isEqualTo("Himanshu");

        verify(repo, times(1)).findAll();
    }

    // ✅ Test addPost()
    @Test
    public void testAddPost() {

        when(repo.save(post)).thenReturn(post);

        Posts saved = service.addPost(post);

        assertThat(saved).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("Title");

        verify(repo, times(1)).save(post);
    }

    // ✅ Test getCommentsByPostId() - success case
    @Test
    public void testGetCommentsByPostId_Success() {

        List<CommentsDto> comments = new ArrayList<>();
        comments.add(new CommentsDto(1, "comment-1", "user1", 1));

        when(consumer.getComments(1L)).thenReturn(comments);

        List<CommentsDto> result = service.getCommentsByPostId(1);

        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getComment()).isEqualTo("comment-1");

        verify(producer, times(1)).requestComments(1L);
        verify(consumer, times(1)).getComments(1L);
    }

    // ✅ Test getCommentsByPostId() - no response case
    @Test
    public void testGetCommentsByPostId_NoResponse() {

        when(consumer.getComments(1L)).thenReturn(null);

        List<CommentsDto> result = service.getCommentsByPostId(1);

        assertThat(result).isEmpty();

        verify(producer, times(1)).requestComments(1L);
        verify(consumer, times(1)).getComments(1L);
    }
}
