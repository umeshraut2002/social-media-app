package com.socialmedia.app.repository;

import com.socialmedia.app.entity.Post;
import com.socialmedia.app.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    @EntityGraph(attributePaths = {"user", "likedBy", "comments", "comments.user"})
    @Query("select p from Post p where p.user in :users order by p.createdAt desc")
    Page<Post> findFeedPosts(Collection<User> users, Pageable pageable);

    @EntityGraph(attributePaths = {"user", "likedBy", "comments", "comments.user"})
    List<Post> findByUserOrderByCreatedAtDesc(User user);
}
