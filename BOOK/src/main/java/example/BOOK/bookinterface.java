package example.BOOK;

import java.util.List;
import java.util.Optional;

public interface bookinterface 
{
	Book addBook(Book book);
    List<Book> getAllBooks();
    Optional<Book> getBookById(int id);
    Optional<Book> updateBook(int id, Book updatedBook);
    boolean deleteBook(int id);
}
