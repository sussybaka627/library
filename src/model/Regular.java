package model;

public class Regular extends Member{
    public Regular(String id, String name, String phone, String email) {
        super(id, name, phone, email);
    }

    @Override
    public int getDueLimit(){
        return 7;
    }

    @Override
    public int getBorrowLimit(){
        return 3;
    }

    @Override
    public int getFineFee(int overdueDay){
        return overdueDay*5;
    }
}
