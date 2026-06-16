package ui;

import model.Bill;
import service.ReportService;
import utils.DateValid;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Scanner;

public class ReportUi {
    Scanner sc;
    ReportService reportService;

    public ReportUi(Scanner sc, ReportService reportService) {
        this.sc = sc;
        this.reportService = reportService;
    }

    public void start(){
        boolean isRunning=true;
        while(isRunning){
            System.out.println("\n\n\n\n\n\n\n\n\n========== 📊 REPORT & STATISTICS ==========");
            System.out.println("1. View All Borrowed Books (Not returned yet)");
            System.out.println("2. View Overdue Books");
            System.out.println("3. View Most Popular Books");
            System.out.println("4. View Most Borrowing Member");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");

            try{
                int choice=Integer.parseInt(sc.nextLine());
                switch(choice){
                    case 1:{
                        displayBorrowedBooks();
                        break;
                    }

                    case 2:{
                        displayOverdueBook();
                        break;
                    }

                    case 3:{
                        displayMostPopularBook();
                        break;
                    }

                    case 4:{
                        displayMostBorrowMem();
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

            }catch (NumberFormatException e){
                System.out.println("❌ Must enter a valid number from 0-4");
                System.out.print("Press ENTER to continue...");
                sc.nextLine();
            }
        }
    }

    private void displayBorrowedBooks(){
        System.out.println("\n\n\n\n\n\n\n\n--- BORROWED BOOKS REPORT ---");
        List<Bill>borrowing=reportService.BorrowedBook();
        if(borrowing.isEmpty()){
            System.out.println("⚠️ There are no books currently on loan.");
        }else {
            System.out.printf("%-15s | %-15s | %-15s | %-15s%n",
                    "Bill ID", "Book ID", "Member ID", "Borrow Date");
            System.out.println("------------------------------------------------------------------");
            for (Bill bill : borrowing) {
                System.out.printf("%-15s | %-15s | %-15s | %-15s\n",
                        bill.getId(),
                        bill.getBook().getId(),
                        bill.getMember().getId(),
                        DateValid.formatDate(bill.getBorrowDay()));
            }
            System.out.println("------------------------------------------------------------------");
            System.out.println("📊 Total books out: " + borrowing.size());
        }
        System.out.print("\nPress ENTER to return...");
        sc.nextLine();
    }

    private void displayOverdueBook(){
        System.out.println("\n\n\n\n\n\n\n\n--- OVERDUE BOOKS REPORT ---");
        try{
            System.out.print("Enter Current Day (dd/MM/yyyy) to check for overdues: ");
            LocalDate currentDay = DateValid.parsDate(sc.nextLine());
            List<Bill>overdueList=reportService.overdueBook(currentDay);

            if(overdueList.isEmpty()){
                System.out.println("✅ Great! No overdue books at the moment.");
            }else {
                System.out.printf("%-15s | %-15s | %-15s | %-15s%n",
                        "Bill ID", "Book ID", "Member ID", "Overdue Days");
                System.out.println("------------------------------------------------------------------");
                for (Bill bill : overdueList) {
                    LocalDate dueDay = bill.getBorrowDay().plusDays(bill.getMember().getDueLimit());
                    long overdueDays = ChronoUnit.DAYS.between(dueDay, currentDay);

                    System.out.printf("%-15s | %-15s | %-15s | %-15d days\n",
                            bill.getId(),
                            bill.getBook().getId(),
                            bill.getMember().getId(),
                            overdueDays);
                }
                System.out.println("------------------------------------------------------------------");
                System.out.println("🚨 Total overdue records: " + overdueList.size());
            }

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        System.out.print("\nPress ENTER to return...");
        sc.nextLine();
    }


    private void displayMostPopularBook(){
        System.out.println("\n\n\n\n\n\n\n\n--- MOST POPULAR BOOKS ---");
        List<String> popularList = reportService.popularBook();
        if(popularList.isEmpty()){
            System.out.println("⚠️ No data available yet.");
        }else {
            System.out.printf("%-10s | %-30s | %-15s%n", "Book ID", "Title", "Times Borrowed");
            System.out.println("---------------------------------------------------------------");
            for (String line : popularList) {
                System.out.println(line);
            }
        }

        System.out.print("\nPress ENTER to return...");
        sc.nextLine();
    }

    private void displayMostBorrowMem(){
        System.out.println("\n\n\n\n\n\n\n\n--- MOST BORROWING MEMBER ---");
        List<String>memList=reportService.memberMostBorrow();
        if(memList.isEmpty()){
            System.out.println("⚠️ No data available yet.");
        }else {
            System.out.printf("%-10s | %-30s | %-15s%n", "Member ID", "Name", "Times Borrowed");
            System.out.println("---------------------------------------------------------------");
            for (String line : memList) {
                System.out.println(line);
            }
        }

        System.out.print("\nPress ENTER to return...");
        sc.nextLine();
    }

}
