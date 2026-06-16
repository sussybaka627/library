package model;

import utils.DataValid;

public abstract class Member {
    private final String id;
    private String name,phone,email;
    private int bookBorrowing;

    public Member(String id, String name, String phone, String email) {
        this.id = DataValid.nonblank(id);
        setName(name);
        setPhone(phone);
        setEmail(email);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = DataValid.nonblank(name);
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = DataValid.validPhone(phone);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = DataValid.validEmail(email);
    }

    public int getBookBorrowing() {
        return bookBorrowing;
    }

    public void setBookBorrowing(int bookBorrowing) {
        this.bookBorrowing = DataValid.noNegative(bookBorrowing);
    }

    public abstract int getDueLimit();
    public abstract int getBorrowLimit();
    public abstract int getFineFee(int overdueDay);
}
