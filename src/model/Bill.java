package model;

import utils.AggregationValid;
import utils.DataValid;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Bill {
    private final String id;
    private Book book;
    private Member member;
    private LocalDate borrowDay;
    private LocalDate returnDay;

    public Bill(String id, Book book, Member member, LocalDate borrowDay) {
        this.id = DataValid.nonblank(id);
        setBook(book);
        setMember(member);
        setBorrowDay(borrowDay);
        this.returnDay=null;
    }

    public String getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = AggregationValid.noNull(book);
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = AggregationValid.noNull(member);
    }

    public LocalDate getBorrowDay() {
        return borrowDay;
    }

    public void setBorrowDay(LocalDate borrowDay) {
        this.borrowDay = AggregationValid.noNull(borrowDay);
    }

    public LocalDate getReturnDay() {
        return returnDay;
    }

    public void setReturnDay(LocalDate returnDay) {
        this.returnDay = AggregationValid.noNull(returnDay);
    }

    public int calculateOverdueDay(){
        LocalDate dueDay= borrowDay.plusDays(member.getDueLimit());
        if(returnDay==null||returnDay.isBefore(dueDay)){
            return 0;
        }

        long dayBetween = ChronoUnit.DAYS.between(dueDay,returnDay);
        return (int) dayBetween;
    }
}
