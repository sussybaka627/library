package ui;

import model.Bill;
import service.BillService;
import utils.DataValid;
import utils.DateValid;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class BillUi {
    Scanner sc;
    BillService billService;

    public BillUi(Scanner sc, BillService billService) {
        this.sc = sc;
        this.billService = billService;
    }

    public void start(){
        boolean isRunning=true;
        while(isRunning){
            System.out.println("\n\n\n\n\n\n\n\n========== BORROW/RETURN MANAGEMENT ==========");
            System.out.println("1. Borrow a Book");
            System.out.println("2. Return a Book");
            System.out.println("3. View all borrowed books (currently out)");
            System.out.println("4. View Member Borrow History");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");

            try{
                int choice=Integer.parseInt(sc.nextLine());
                switch (choice){
                    case 1:{
                        handleBorrowBook();
                        break;
                    }

                    case 2:{
                        handleReturnBook();
                        break;
                    }

                    case 3:{
                        handleDisplayOutBook();
                        break;
                    }

                    case 4:{
                        handleDisplayMemHistory();
                        break;
                    }

                    case 0:{
                        isRunning=false;
                        break;
                    }

                    default:{
                        System.out.println("❌ Must enter a valid number from 0-4");
                        System.out.print("Press ENTER to continue...");
                        sc.nextLine();
                    }
                }
            }catch (NumberFormatException e) {
                System.out.println("❌ Must enter a valid number from 0-4");
                System.out.print("Press ENTER to continue...");
                sc.nextLine();
            }
        }
    }

    private void handleBorrowBook(){
        System.out.println("\n\n\n\n\n\n\n\n\n--- BORROW A BOOK ---");
        try{
            System.out.print("Enter Bill/Transaction ID: ");
            String billId = DataValid.nonblank(sc.nextLine());
            System.out.print("Enter Member ID: ");
            String memId = DataValid.nonblank(sc.nextLine());
            System.out.print("Enter Book ID: ");
            String bookId = DataValid.nonblank(sc.nextLine());
            System.out.print("Enter Borrow Day (dd/MM/yyyy): ");
            LocalDate borrowDate = DateValid.parsDate(sc.nextLine());
            billService.borrowBook(billId,bookId,memId,borrowDate);
            System.out.println("✅ Transaction Successful: Book borrowed!");

        }catch (DateTimeException e){
            System.out.println("❌ Error: Mismatch date input! Date must be in format (dd/MM/yyyy).");
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        System.out.print("\nPress ENTER to return...");
        sc.nextLine();
    }

    private void handleReturnBook(){
        System.out.println("\n\n\n\n\n\n\n\n--- RETURN A BOOK ---");
        try{
            System.out.print("Enter Bill/Transaction ID: ");
            String billId = DataValid.nonblank(sc.nextLine());
            System.out.print("Enter Member ID: ");
            String memId = DataValid.nonblank(sc.nextLine());
            System.out.print("Enter Book ID: ");
            String bookId = DataValid.nonblank(sc.nextLine());
            System.out.print("Enter return Day (dd/MM/yyyy): ");
            LocalDate returnDate = DateValid.parsDate(sc.nextLine());

            int fineFee=billService.returnBook(billId,bookId,memId,returnDate);
            if(fineFee==0){
                System.out.println("👍 Book returned on time. No fine.");
            }else{
                System.out.println("⚠️ WARNING: This book is returned LATE!");
                System.out.println("💸 Total Fine Amount: $" + fineFee);
                System.out.println("   Please collect the fine from the member.");
            }

        }catch (DateTimeException e){
            System.out.println("❌ Error: Mismatch date input! Date must be in format (dd/MM/yyyy).");
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        System.out.print("\nPress ENTER to return...");
        sc.nextLine();
    }

    private void handleDisplayOutBook(){
        List<Bill>outBook=billService.outBill();
        if(outBook.isEmpty()){
            System.out.println("⚠️ There is no out book record yet.");
        }else{
            System.out.println("\n\n\n\n\n\n\n\n\n--- TRANSACTION HISTORY ---");
            System.out.printf("%-15s | %-15s | %-15s | %-15s%n",
                    "Book ID", "Member ID", "Borrow Date", "Return Date");
            System.out.println("-----------------------------------------------------------------------------");
            for(Bill bill : outBook){
                System.out.printf("%-15s | %-15s | %-15s | %-15s\n",
                        bill.getId(),
                        bill.getBook().getId(),
                        bill.getMember().getId(),
                        DateValid.formatDate(bill.getBorrowDay()));
            }
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("📊 Total books currently out: " + outBook.size());
        }

        System.out.print("\nPress ENTER to return...");
        sc.nextLine();
    }

    private void handleDisplayMemHistory(){
        System.out.println("\n\n\n\n\n\n\n\n\n--- MEMBER BORROW HISTORY ---");
        try{
            System.out.print("Enter Member ID: ");
            String memId = DataValid.nonblank(sc.nextLine());
            List<Bill>memHistory=billService.memberHistory(memId);

            if(memHistory.isEmpty()){
                System.out.println("⚠️ This member has not borrowed any books yet.");
            }else {
                System.out.printf("%-15s | %-15s | %-15s | %-15s%n",
                        "Bill ID", "Book ID", "Borrow Date", "Return Date");
                System.out.println("-----------------------------------------------------------------------");

                for (Bill bill : memHistory) {
                    String status=bill.getReturnDay()==null ? "Borrowing":DateValid.formatDate(bill.getReturnDay());
                    System.out.printf("%-15s | %-15s | %-15s | %-15s\n",
                            bill.getId(),
                            bill.getBook().getId(),
                            DateValid.formatDate(bill.getBorrowDay()),
                            status);
                }
                System.out.println("-----------------------------------------------------------------------");
                System.out.println("📊 Total transactions for this member: " + memHistory.size());
            }

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        System.out.print("\nPress ENTER to return...");
        sc.nextLine();
    }
}


