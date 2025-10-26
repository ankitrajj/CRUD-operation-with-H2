package in.ankit.service;

import java.util.List;

import in.ankit.entity.Book;

public interface BookService {
	
	public String upsertBook(Book book);
	public List<Book> getAllBook();
//	public String updateBook(Book book);
	public String deleteBook(Integer bookId);

}
