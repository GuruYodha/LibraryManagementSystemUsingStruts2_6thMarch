package com.training.action;



import com.training.dao.BookDao;
import com.training.entity.Book;
import com.opensymphony.xwork2.ActionSupport;
import java.util.List;

public class BookAction extends ActionSupport {

    private Book book = new Book();
    private List<Book> books;
    private int id;

    BookDao dao = new BookDao();

    public String addBook() {

        dao.addBook(book);
        return SUCCESS;
    }

    public String viewBooks() {

        books = dao.getAllBooks();
        return SUCCESS;
    }

    public String editBook() {

        book = dao.getBook(id);
        return SUCCESS;
    }

    public String updateBook() {

        dao.updateBook(book);
        return SUCCESS;
    }

    public String deleteBook() {

        dao.deleteBook(id);
        return SUCCESS;
    }

    public String searchBook() {

        book = dao.getBook(id);
        return SUCCESS;
    }

    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }

    public List<Book> getBooks() { return books; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
}