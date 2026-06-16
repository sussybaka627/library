package service;

import model.Member;
import storage.MemberStore;
import utils.AggregationValid;
import utils.DataValid;

import java.util.ArrayList;
import java.util.List;

public class MemberService {
    MemberStore memberStore;
    List<Member>members;

    public MemberService(){
        memberStore=new MemberStore();
        members=validateMemberList(memberStore.load());
    }

    public Member findMemById(String id){
        for(Member member : members){
            if(member.getId().equals(DataValid.nonblank(id))){
                return member;
            }
        }
        return null;
    }

    public void addMem(Member member){
        if(findMemById(member.getId())!=null){
            throw new IllegalArgumentException("❌ Error: Member ID already exists!");
        }
        members.add(member);
    }

    public List<Member>displayMember(){
        return this.members;
    }

    public List<Member>searchMemByKey(String keyWord){
        List<Member>tempList=new ArrayList<>();
        String keyword= DataValid.nonblank(keyWord.toLowerCase());
        for(Member member:members){
            if((member.getId().contains(keyword))||
                member.getName().contains(keyword)){
                tempList.add(member);
            }
        }
        return tempList;
    }

    public void removeMem(String memId){
        Member member= AggregationValid.noNull(findMemById(memId));
        if(member.getBookBorrowing()>0){
            throw new IllegalArgumentException("❌ Error: Cannot remove! This member is still holding book");
        }
        members.remove(member);
    }

    public void fixMem(String memId,String name,String phone,String email){
        Member member=AggregationValid.noNull(findMemById(memId));
        member.setName(name);
        member.setPhone(phone);
        member.setEmail(email);
    }

    public void save(){
        memberStore.save(members);
    }

    private List<Member>validateMemberList(List<Member>memberList){
        if(memberList==null){
            memberList=new ArrayList<>();
        }
        return memberList;
    }
}
