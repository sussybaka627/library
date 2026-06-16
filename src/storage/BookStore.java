package storage;

import model.Book;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BookStore {
    private static final String FILE_PATH="data/books.txt";

    private String bookToLine(Book book){
        return book.getId()+"|"
                +book.getTitle()+"|"
                +book.getAuthor()+"|"
                +book.getGenre()+"|"
                +book.getPubYear()+"|"
                +book.getQuantity()+"|"
                +book.getBorrowCount();
    }

    public void save(List<Book> bookList){
        try(BufferedWriter writer=new BufferedWriter(new FileWriter(FILE_PATH))){
            for(Book book:bookList){
                writer.write(bookToLine(book));
                writer.newLine();
            }

        }catch (IOException e){
            System.out.println("❌ Error: Cannot write book file: " + e.getMessage());
        }
    }

    private Book lineToBook(String line){
        String[] part = line.split("\\|");
        String id=part[0];
        String title = part[1];
        String author = part[2];
        String genre = part[3];
        int pubYear = Integer.parseInt(part[4]);
        int quantity = Integer.parseInt(part[5]);
        int borrowCount = Integer.parseInt(part[6]);

        Book book = new Book(id,title,author,genre,pubYear,quantity);
        book.setBorrowCount(borrowCount);
        return book;
    }

    public List<Book> load(){
        List<Book>bookList=new ArrayList<>();
        File file=new File(FILE_PATH);

        if(!file.exists()){
            return bookList;
        }

        try(BufferedReader reader=new BufferedReader(new FileReader(file))){
            String line;
            while((line= reader.readLine())!=null){
                if(line.trim().isEmpty()){
                    continue;
                }
                Book book=lineToBook(line);
                bookList.add(book);
            }
        }catch (IOException e){
            System.out.println("❌ Error while reading books: " + e.getMessage());
        }

        return bookList;
    }
}
