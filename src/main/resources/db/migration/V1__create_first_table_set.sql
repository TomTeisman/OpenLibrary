CREATE TABLE `users` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE `books` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    olid VARCHAR(50),
    title VARCHAR(255),
    description LONGTEXT
);

CREATE TABLE `book_user` (
    book_id BIGINT,
    user_id BIGINT,
    reading_status ENUM('UNREAD', 'READING', 'READ'),
    total_pages BIGINT UNSIGNED,
    current_page BIGINT UNSIGNED,

    PRIMARY KEY (book_id, user_id),

    FOREIGN KEY (book_id) REFERENCES `books` (`id`)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    FOREIGN KEY (user_id) REFERENCES `users` (`id`)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CHECK (current_page <= total_pages)
);

CREATE TABLE `wishlists` (
    book_id BIGINT,
    user_id BIGINT,

    FOREIGN KEY (book_id) REFERENCES `books` (`id`)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    FOREIGN KEY (user_id) REFERENCES `users` (`id`)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);
