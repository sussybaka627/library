package service;

import model.Book;
import storage.BookStore;
import utils.AggregationValid;
import utils.DataValid;

import java.util.ArrayList;
import java.util.List;

public class BookService {
    BookStore bookStore;
    List<Book> books;

    public BookService() {
        this.bookStore= new BookStore();
        books=validateBookList(bookStore.load());
    }

    public Book findBookById(String id){
        for(Book book : books){
            if(book.getId().equals(DataValid.nonblank(id))){
                return book;
            }
        }
        return null;
    }

    public void addBook(Book book){
        if(findBookById(book.getId())!=null){
            throw new IllegalArgumentException("❌ Error: Book ID already exists!");
        }
        books.add(book);
    }

    public List<Book>displayBook(){
        return this.books;
    }

    public List<Book> searchByKeyword(String keyWord){
        List<Book> tempList=new ArrayList<>();
        String keyword= DataValid.nonblank(keyWord.toLowerCase());
        for(Book book : books){
            if((book.getId().contains(keyword))||
                book.getTitle().contains(keyword)||
                book.getGenre().contains(keyword)){
                tempList.add(book);
            }
        }
        return tempList;
    }

    public void removeBook(String bookId){
        Book book = AggregationValid.noNull(findBookById(bookId));

        if(book.getBorrowCount()>0){
            throw new IllegalArgumentException("❌ Error: Cannot remove! Book is currently borrowed.");
        }
        books.remove(book);
    }

    public void fixBook(String bookId,String title,String author,String genre,int pubYear,int quantity){
        Book book=findBookById(bookId);
        if(book==null){
            throw new IllegalArgumentException("❌ Error: Book not found!");
        }
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        book.setPubYear(pubYear);
        book.setQuantity(quantity);
    }

    public void save(){
        bookStore.save(books);
    }

    private List<Book> validateBookList(List<Book>bookList){
        if(bookList==null){
            bookList=new ArrayList<>();
        }
        return bookList;
    }
}
