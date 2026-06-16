package ui;

import service.BillService;
import service.BookService;
import service.MemberService;

import java.util.Scanner;

public class MainUi {
    Scanner sc;
    BookUi bookUi;
    MemberUi memberUi;
    BillUi billUi;
    ReportUi reportUi;
    private BookService bookService;
    private MemberService memberService;
    private BillService billService;

    public MainUi(Scanner sc, BookUi bookUi, MemberUi memberUi, BillUi billUi, ReportUi reportUi,
                  BookService bookService, MemberService memberService, BillService billService) {
        this.sc = sc;
        this.bookUi = bookUi;
        this.memberUi = memberUi;
        this.billUi = billUi;
        this.reportUi = reportUi;
        this.bookService = bookService;
        this.memberService = memberService;
        this.billService = billService;
    }

    public void start(){
        boolean isRunning=true;
        while (isRunning){
            try{
                System.out.println("\n\n\n\n\n\n\n\n");
                System.out.println("===============================================");
                System.out.println("      📚 LIBRARY MANAGEMENT SYSTEM 📚");
                System.out.println("===============================================");
                System.out.println("1.             📕 Manage Books");
                System.out.println("2.             👤 Manage Members");
                System.out.println("3.             🔄 Borrow / Return");
                System.out.println("4.             📊 Reports & Stats");
                System.out.println("0.             🚪 Exit System");
                System.out.println("===============================================");
                System.out.print("Select an option: ");

                int choice=Integer.parseInt(sc.nextLine());
                switch (choice){
                    case 1:{
                        bookUi.start();
                        break;
                    }

                    case 2:{
                        memberUi.start();
                        break;
                    }

                    case 3:{
                        billUi.start();
                        break;
                    }

                    case 4:{
                        reportUi.start();
                        break;
                    }

                    case 0:{
                        isRunning = false;
                        System.out.println("💾 Saving data to files...");
                        bookService.save();
                        memberService.save();
                        billService.save();
                        System.out.println("👋 Goodbye! See you again!");
                        break;
                    }

                    default:{
                        System.out.println("❌ Invalid choice! Please select from 0 to 4.");
                        System.out.print("Press ENTER to continue...");
                        sc.nextLine();
                    }
                }

            }catch (NumberFormatException e){
                System.out.println("❌ Invalid choice! Please select from 0 to 4.");
                System.out.print("Press ENTER to continue...");
                sc.nextLine();
            }
        }
    }
}
