package service;

import model.Bill;
import model.Book;
import model.Member;
import storage.BillStore;
import utils.AggregationValid;
import utils.DataValid;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BillService {
    private BillStore billStore;
    private BookService bookService;
    private MemberService memberService;
    List<Bill>bills;

    public BillService(BookService bookService, MemberService memberService) {
        this.billStore = new BillStore();
        this.bookService = bookService;
        this.memberService = memberService;
        bills=validateBillList(billStore.load(bookService,memberService));
    }

    public void borrowBook(String billId,String bookId, String memId, LocalDate borrowDay){
        Book book= AggregationValid.noNull(bookService.findBookById(bookId));
        Member member= AggregationValid.noNull(memberService.findMemById(memId));

        if(!book.isAvailable()){
            throw new IllegalStateException("❌ Error: Book is out of stock!");
        }

        if(member.getBookBorrowing()>= member.getBorrowLimit()){
            throw new IllegalArgumentException("❌ Error: Member reached borrow limit!");
        }

        for(Bill bill : bills){
            if(bill.getMember().getId().equals(memId)&&
               bill.getBook().getId().equals(bookId)&&
               bill.getReturnDay()==null){
                throw new IllegalArgumentException("❌ Error: Cannot borrow the same book twice!");
            }
        }

        member.setBookBorrowing(member.getBookBorrowing()+1);
        book.setBorrowCount(book.getBorrowCount()+1);
        Bill bill = new Bill(billId,book,member,borrowDay);
        bills.add(bill);
    }

    public int returnBook(String billId,String bookId,String memId,LocalDate returnDay){
        Bill target=null;
        for(Bill bill:bills){
            if(bill.getBook().getId().equals(bookId)&&
               bill.getMember().getId().equals(memId)&&
               bill.getReturnDay()==null){
                target=bill;
                break;
            }
        }

        if(target==null){
            throw new IllegalArgumentException("❌ Error: No active borrowing found for this Book and Member!");
        }

        target.setReturnDay(returnDay);
        target.getBook().setBorrowCount(target.getBook().getBorrowCount()-1);
        target.getMember().setBookBorrowing(target.getMember().getBookBorrowing()-1);
        int overdueDay=target.calculateOverdueDay();
        if(overdueDay>0){
            return target.getMember().getFineFee(overdueDay);
        }
        return 0;
    }

    public List<Bill>allBill(){
        return this.bills;
    }

    public List<Bill>outBill(){
        List<Bill>tempList=new ArrayList<>();
        for(Bill bill:bills){
            if(bill.getReturnDay()==null){
                tempList.add(bill);
            }
        }
        return tempList;
    }

    public List<Bill>memberHistory(String memId){
        List<Bill>tempList=new ArrayList<>();
        for(Bill bill:bills){
            if(bill.getMember().getId().equals(DataValid.nonblank(memId))){
                tempList.add(bill);
            }
        }
        return tempList;
    }

    public void save(){
        billStore.save(bills);
    }

    private List<Bill>validateBillList(List<Bill>billList){
        if(billList==null){
            billList=new ArrayList<>();
        }
        return billList;
    }
}
