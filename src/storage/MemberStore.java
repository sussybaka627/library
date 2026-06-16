package storage;

import model.Member;
import model.Regular;
import model.Vip;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MemberStore {
    private static final String FILE_PATH="data/member.txt";

    private String memToLine(Member member){
        String type=member instanceof Vip ? "VIP":"REGULAR";

        return type +"|"
                +member.getId()+"|"
                +member.getName()+"|"
                +member.getPhone()+"|"
                +member.getEmail()+"|"
                +member.getBookBorrowing();
    }

    public void save(List<Member> memberList){
        try(BufferedWriter writer=new BufferedWriter(new FileWriter(FILE_PATH))){
            for(Member member:memberList){
                writer.write(memToLine(member));
                writer.newLine();
            }
        }catch (IOException e){
            System.out.println("❌ Error: Cannot write member file: " + e.getMessage());
        }
    }

    private Member lineToMem(String line){
        String[] part=line.split("\\|");
        String type=part[0];
        String id = part[1];
        String name = part[2];
        String phone = part[3];
        String email = part[4];
        int bookBorrowing = Integer.parseInt(part[5]);

        if(type.equals("VIP")){
            Member member= new Vip(id,name,phone,email);
        }Member member = new Regular(id,name,phone,email);

        member.setBookBorrowing(bookBorrowing);
        return member;
    }

    public List<Member> load(){
        List<Member>memberList=new ArrayList<>();
        File file=new File(FILE_PATH);

        if(!file.exists()){
            return memberList;
        }

        try(BufferedReader reader=new BufferedReader(new FileReader(file))){
            String line;
            while((line=reader.readLine())!=null){
                if(line.trim().isEmpty()){
                    continue;
                }
                Member member=lineToMem(line);
                memberList.add(member);
            }

        }catch (IOException e){
            System.out.println("❌ Error while reading members: " + e.getMessage());
        }

        return memberList;
    }
}
