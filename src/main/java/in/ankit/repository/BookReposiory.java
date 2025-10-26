package in.ankit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ankit.entity.Book;

public interface BookReposiory extends JpaRepository<Book, Integer> {

}
