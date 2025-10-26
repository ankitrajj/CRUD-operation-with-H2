package in.ankit.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.ankit.entity.Book;
import in.ankit.repository.BookReposiory;

@Service
public class BookServiceImpl implements BookService {
	
	private BookReposiory repo;
	
	public BookServiceImpl(BookReposiory repo) {
		this.repo = repo;
	}

	@Override
	public String upsertBook(Book book) {
		Integer bookId = book.getBookId();  // First BookId is null.
		repo.save(book);
		if(bookId==null) {       // {After save() operation, the BookId is generated automatically using GenerationType.IDENTITY.}
			return " Record Inserted!!";
		}else {
		return "record updated!!";
	}
}
	@Override
	public List<Book> getAllBook() {		
		return repo.findAll();
	}

	@Override
	public String deleteBook(Integer bookId) {
		repo.deleteById(bookId);
		return "record deleted!!";
	}
            
}
