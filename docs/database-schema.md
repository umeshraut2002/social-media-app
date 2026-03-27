# Database Schema Design

## Tables

### users
- `id` BIGINT PK AUTO_INCREMENT
- `username` VARCHAR(50) UNIQUE NOT NULL
- `email` VARCHAR(120) UNIQUE NOT NULL
- `password` VARCHAR(255) NOT NULL
- `full_name` VARCHAR(100) NOT NULL
- `bio` VARCHAR(255)
- `profile_picture_url` VARCHAR(255)
- `role` VARCHAR(20) NOT NULL
- `created_at` DATETIME NOT NULL
- `updated_at` DATETIME NOT NULL

### posts
- `id` BIGINT PK AUTO_INCREMENT
- `user_id` BIGINT FK -> users.id
- `image_url` VARCHAR(255) NOT NULL
- `caption` VARCHAR(500)
- `created_at` DATETIME NOT NULL
- `updated_at` DATETIME NOT NULL

### post_likes
- `post_id` BIGINT FK -> posts.id
- `user_id` BIGINT FK -> users.id
- composite relationship table for likes

### comments
- `id` BIGINT PK AUTO_INCREMENT
- `post_id` BIGINT FK -> posts.id
- `user_id` BIGINT FK -> users.id
- `content` VARCHAR(255) NOT NULL
- `created_at` DATETIME NOT NULL
- `updated_at` DATETIME NOT NULL

### follows
- `id` BIGINT PK AUTO_INCREMENT
- `follower_id` BIGINT FK -> users.id
- `following_id` BIGINT FK -> users.id
- unique constraint on (`follower_id`, `following_id`)
- `created_at` DATETIME NOT NULL
- `updated_at` DATETIME NOT NULL

### notifications
- `id` BIGINT PK AUTO_INCREMENT
- `recipient_id` BIGINT FK -> users.id
- `actor_id` BIGINT FK -> users.id
- `type` VARCHAR(20) NOT NULL
- `message` VARCHAR(255) NOT NULL
- `reference_id` BIGINT
- `is_read` BOOLEAN NOT NULL
- `created_at` DATETIME NOT NULL
- `updated_at` DATETIME NOT NULL

### messages
- `id` BIGINT PK AUTO_INCREMENT
- `sender_id` BIGINT FK -> users.id
- `receiver_id` BIGINT FK -> users.id
- `content` VARCHAR(1000) NOT NULL
- `created_at` DATETIME NOT NULL
- `updated_at` DATETIME NOT NULL

## Relationships
- One user can create many posts, comments, notifications, and messages.
- One post can have many comments and many likes.
- Follow is a self-referencing user-to-user relationship.
- Notification links an acting user with a recipient user and a related entity reference.
