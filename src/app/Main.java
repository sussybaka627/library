package app;

import java.util.Scanner;

import service.*;
import ui.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BookService bookService=new BookService();
        MemberService memberService=new MemberService();
        BillService billService=new BillService(bookService,memberService);
        ReportService reportService=new ReportService(bookService,memberService,billService);

        BookUi bookUi=new BookUi(sc,bookService);
        MemberUi memberUi=new MemberUi(sc,memberService);
        BillUi billUi=new BillUi(sc,billService);
        ReportUi reportUi=new ReportUi(sc,reportService);
        MainUi mainUi=new MainUi(sc,bookUi,memberUi,billUi,reportUi,bookService,memberService,billService);

        mainUi.start();

        sc.close();
    }
}