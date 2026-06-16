package model;

public class Vip extends Member{
    public Vip(String id, String name, String phone, String email) {
        super(id, name, phone, email);
    }

    @Override
    public int getDueLimit(){
        return 14;
    }

    @Override
    public int getBorrowLimit(){
        return 5;
    }

    @Override
    public int getFineFee(int overdueDay){
        return overdueDay*3;
    }
}
