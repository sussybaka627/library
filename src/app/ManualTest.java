package app;

import model.Book;
import model.Regular;
import model.Vip;
import service.BookService;
import utils.DataValid;
import utils.DateValid;

public class ManualTest {
    private static int total=0;
    private static int passed=0;
    public static void main(String[] args) {
        testBasicLogic();
        testValidator();
        printSummary();
    }

    private static void check(String testName,boolean condition){
        total++;
        if(condition){
            passed++;
            System.out.println("passed "+ testName);
        }else{
            System.out.println("fail "+testName);
        }
    }

    private static void checkThrow(String testName,Runnable action){
        total++;
        try{
            action.run();
            System.out.println("fail "+testName+" did not throw exception");
        }catch (IllegalArgumentException e){
            passed++;
            System.out.println("passed "+testName+e.getMessage());
        }catch (Exception e){
            System.out.println("Wrong type of exception");
        }
    }


    private static void printSummary(){
        System.out.println();
        System.out.println("=====test sum=====");
        System.out.println("total test "+total);
        System.out.println("passed "+passed);
        System.out.println("fail "+(total-passed));
    }



    //======================================================

    public static void testValidator(){
        System.out.println("--- \uD83D\uDEE1\uFE0F TESTING VALIDATORS ---");

        checkThrow("check nonnegative",()-> DataValid.noNegative(-5));
        checkThrow("check nonBlank",()->DataValid.nonblank(" "));
        checkThrow("wrong email format",()->DataValid.validEmail("Kanziny.gmail.com"));
        checkThrow("wrong phone format",()->DataValid.validPhone("9999999999"));
        checkThrow("check date",()->DateValid.parsDate("2020/20/12"));
    }

    public static void testBasicLogic(){
        model.Book testbook=new Book("B999", "Test Code", "Kanziny", "IT", 2024, 5);
        check("is new book available", testbook.isAvailable()==true);
        check("is new book status available",testbook.getStatus().equals("AVAILABLE"));

        testbook.setBorrowCount(5);
        check("is it unavailable after max borrow count",testbook.isAvailable()==false);
        check("is it status right after max borrow count",testbook.getStatus().equals("OUT OF STOCK"));

        model.Member testVip=new Vip("V99", "Vip", "0901234567", "v@gmail.com");
        model.Member testRegular=new Regular("R99", "Regular", "0901234567", "r@gmail.com");

        check("Vip fine fee",testVip.getFineFee(2)==6);
        check("regular fine fee",testRegular.getFineFee(2)==10);
    }

    public static void testBusinessLogic(){
        BookService bookService=new BookService();
        model.Book book1=new Book("B000","testMulty","kanny","IT",2026,1);
        model.Book book0=new Book("B000","a copy","kanny","IT",2026,1);
        bookService.addBook(book1);
        checkThrow("test dup book",()->bookService.addBook(book1));

    }

}
