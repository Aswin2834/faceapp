package example.BOOK;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

@Repository
public class BookRepository 
{
	  private final List<Book> books = new ArrayList<>();

	    public Book save(Book book) {
	        deleteById(book.getBookid()); // remove existing to avoid duplicate IDs
	        books.add(book);
	        return book;
	    }

	    public List<Book> findAll() {
	        return Collections.unmodifiableList(books);
	    }

	    public Optional<Book> findById(int id) {
	        return books.stream()
	                    .filter(book -> book.getBookid() == id)
	                    .findFirst();
	    }

	    public boolean deleteById(int id) {
	        return books.removeIf(book -> book.getBookid() == id);
	    }
}
