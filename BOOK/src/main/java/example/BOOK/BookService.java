package example.BOOK;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService implements bookinterface
{
	 private final BookRepository bookRepository;

	    @Autowired
	    public BookService(BookRepository bookRepository) {
	        this.bookRepository = bookRepository;
	    }

	    @Override
	    public Book addBook(Book book) {
	        return bookRepository.save(book);
	    }

	    @Override
	    public List<Book> getAllBooks() {
	        return bookRepository.findAll();
	    }

	    @Override
	    public Optional<Book> getBookById(int id) {
	        return bookRepository.findById(id);
	    }

	    @Override
	    public Optional<Book> updateBook(int id, Book updatedBook) {
	        return bookRepository.findById(id).map(existingBook -> {
	            existingBook.setBookName(updatedBook.getBookName());
	            existingBook.setBookprice(updatedBook.getBookprice());
	            return bookRepository.save(existingBook);
	        });
	    }

	    @Override
	    public boolean deleteBook(int id) {
	        return bookRepository.deleteById(id);
	    }
}
