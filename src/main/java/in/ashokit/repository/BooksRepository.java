package in.ashokit.repository;

import in.ashokit.entity.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path="books")
public interface BooksRepository extends JpaRepository<Books,Integer> {
}
