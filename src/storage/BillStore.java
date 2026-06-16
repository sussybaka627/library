package storage;

import model.Bill;
import model.Book;
import model.Member;
import service.BookService;
import service.MemberService;
import utils.DateValid;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BillStore {
    private static final String FILE_PATH="data/bills.txt";

    private String billToLine(Bill bill){
        return bill.getId()+"|"
                +bill.getBook().getId()+"|"
                +bill.getMember().getId()+"|"
                +DateValid.formatDate(bill.getBorrowDay())+"|"
                +DateValid.formatDate(bill.getReturnDay());
    }

    public void save(List<Bill>billList){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))){
            for(Bill bill:billList){
                writer.write(billToLine(bill));
                writer.newLine();
            }
        }catch (IOException e){
            System.out.println("❌ Error: Cannot write bill file: " + e.getMessage());
        }
    }

    public List<Bill>load(BookService bookService, MemberService memberService){
        List<Bill>billList=new ArrayList<>();
        File file=new File(FILE_PATH);

        if(!file.exists()){
            return billList;
        }

        try(BufferedReader reader=new BufferedReader(new FileReader(file))){
            String line;
            while((line=reader.readLine())!=null){
                if(line.trim().isEmpty()){
                    continue;
                }

                String[] part=line.split("\\|");
                String billId=part[0];
                String bookId=part[1];
                String memId=part[2];
                LocalDate borrowDay=LocalDate.parse(part[3]);
                Book book=bookService.findBookById(bookId);
                Member member=memberService.findMemById(memId);

                if (book == null || member == null) {
                    System.out.println("⚠️ Warning: Skipping Bill " + billId + " due to missing Book or Member data.");
                    continue;
                }

                Bill bill=new Bill(billId,book,member,borrowDay);
                String returnDay=part[4];
                if(!returnDay.equals("PENDING")){
                    bill.setReturnDay(DateValid.parsDate(returnDay));
                }

                billList.add(bill);
            }

        }catch (IOException e){
            System.out.println("❌ Error while reading bills: " + e.getMessage());
        }

        return billList;
    }
}
