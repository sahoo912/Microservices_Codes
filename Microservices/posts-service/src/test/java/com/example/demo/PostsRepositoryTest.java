package com.example.demo;


import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import com.example.demo.dao.PostsRepository;
import com.example.demo.entity.Posts;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
@DataJpaTest
public class PostsRepositoryTest {

    @Autowired
    private PostsRepository repository;

    @Test
    public void testSavePost() {

        Posts post = new Posts(1, "Himanshu", "Title-1", "Desc-1");

        Posts saved = repository.save(post);

        assertThat(saved).isNotNull();
        assertThat(saved.getPostId()).isEqualTo(1);
    }

    @Test
    public void testGetAllPosts() {

        repository.save(new Posts(1, "A", "T1", "D1"));
        repository.save(new Posts(2, "B", "T2", "D2"));

        List<Posts> list = repository.findAll();

        assertThat(list.size()).isEqualTo(2);
    }

    @Test
    public void testGetPostById() {

        Posts post = new Posts(1, "Himanshu", "Title", "Desc");
        repository.save(post);

        Optional<Posts> found = repository.findById(1);

        assertThat(found.isPresent()).isTrue();
        assertThat(found.get().getAuthor()).isEqualTo("Himanshu");
    }

    @Test
    public void testDeletePost() {

        Posts post = new Posts(1, "Himanshu", "Title", "Desc");
        repository.save(post);

        repository.deleteById(1);

        Optional<Posts> found = repository.findById(1);

        assertThat(found.isEmpty()).isTrue();
    }
}
