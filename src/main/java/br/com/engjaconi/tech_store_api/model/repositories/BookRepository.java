package br.com.engjaconi.tech_store_api.model.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.com.engjaconi.tech_store_api.model.entities.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {
    Optional<Book> findByGoogleBookId(String id);
}