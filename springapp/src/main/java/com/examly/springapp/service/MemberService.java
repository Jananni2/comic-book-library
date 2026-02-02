package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Book;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

import jakarta.persistence.EntityNotFoundException;

@Service
public class MemberService {
    @Autowired
    private MemberRepo memberRepo;
    
    public Member addMember(Member member){
        return memberRepo.save(member);
    }

    public List<Member> getAllMembers(){
    return memberRepo.findAll();
   }
     
    public Optional<Member> getMemberById(Long id){
      return memberRepo.findById(id);
     }

     public List<Member> getMemberByPhone(String phone){
      return memberRepo.findByPhone(phone);
     }

   public Member updateMember(Long id,Member member){
    member.setMemberId(id);
        return memberRepo.save(member);
     }
     public List<Member> getMemberByEmail(String email){
      return memberRepo.findByEmail(email);
     }
     

}
