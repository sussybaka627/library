package service;

import model.Bill;
import model.Book;
import model.Member;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportService {
    private BookService bookService;
    private MemberService memberService;
    private BillService billService;

    public ReportService(BookService bookService, MemberService memberService, BillService billService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.billService = billService;
    }

    public List<Bill>BorrowedBook(){
        return billService.outBill();
    }

    public List<Bill>overdueBook(LocalDate currentDate){
        List<Bill>tempList= new ArrayList<>();
        for(Bill bill:billService.outBill()){
            LocalDate dueDay=bill.getBorrowDay().plusDays(bill.getMember().getDueLimit());
            if(currentDate.isAfter(dueDay)){
                tempList.add(bill);
            }
        }
        return tempList;
    }

    public List<String> popularBook(){
        Map<Book,Integer>countMap=new HashMap<>();
        for(Bill bill:billService.allBill()){
            Book book = bill.getBook();
            countMap.put(book,countMap.getOrDefault(book,0)+1);
        }

        List<Map.Entry<Book,Integer>> sortList=new ArrayList<>(countMap.entrySet());
        sortList.sort((entry1,entry2)->entry2.getValue()-entry1.getValue());

        List<String>report=new ArrayList<>();
        for(Map.Entry<Book,Integer>entry:sortList){
            Book book=entry.getKey();
            int count=entry.getValue();
            report.add(String.format("%-10s | %-30s | %-15d", book.getId(), book.getTitle(), count));
        }
        
        return report;
    }

    public List<String>memberMostBorrow(){
        Map<Member,Integer>countMap=new HashMap<>();
        for(Bill bill:billService.allBill()){
            Member member=bill.getMember();
            countMap.put(member,countMap.getOrDefault(member,0)+1);
        }

        List<Map.Entry<Member,Integer>>sortList=new ArrayList<>(countMap.entrySet());
        sortList.sort((entry1,entry2)->entry2.getValue()- entry1.getValue());

        List<String> report=new ArrayList<>();
        for(Map.Entry<Member,Integer> entry:sortList){
            Member member= entry.getKey();
            int count= entry.getValue();
            report.add(String.format("%-10s | %-30s | %-15d", member.getId(), member.getName(), count));
        }

        return report;
    }
}
