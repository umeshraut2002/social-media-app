package com.socialmedia.app.repository;

import com.socialmedia.app.entity.Message;
import com.socialmedia.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    @Query("""
            select m from Message m
            where (m.sender = :current and m.receiver = :other)
               or (m.sender = :other and m.receiver = :current)
            order by m.createdAt asc
            """)
    List<Message> findConversation(User current, User other);

    @Query("""
            select distinct case when m.sender = :current then m.receiver else m.sender end
            from Message m
            where m.sender = :current or m.receiver = :current
            """)
    List<User> findConversationParticipants(User current);
}
