package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Book;
import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    @Autowired
    private MemberService memberService;

    @PostMapping
    public ResponseEntity<?> createMembers(@RequestBody Member member){
        Member saved = memberService.addMember(member);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<?>  getMembers(){
        List<Member> list = memberService.getAllMembers();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }


      @GetMapping("/{id}")
      public ResponseEntity<?> getMemberById(@PathVariable Long id){
          Optional<Member> member = memberService.getMemberById(id);
          if(!member.isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
          }
          return new ResponseEntity<>(member.get(),HttpStatus.OK);
     } 
     @GetMapping("/phone/{phone}")
     public ResponseEntity<?> getMemberByPhone(@PathVariable String phone){
        List<Member> members = memberService.getMemberByPhone(phone);
         if(members.isEmpty()){
            String msg = "No member found with phone: " + phone;
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(msg);
         }
        return ResponseEntity.ok(members);
     }

@PutMapping("/{id}")
     public ResponseEntity<?> updateMember(@PathVariable Long id,@RequestBody Member member){
         Member list = memberService.updateMember(id,member);
     return new ResponseEntity<>(list,HttpStatus.OK);
    }
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getMembersByEmail(@PathVariable String email){
        List<Member> member = memberService.getMemberByEmail(email);
        return new ResponseEntity<>(member,HttpStatus.OK);
    }
    
}
