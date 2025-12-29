package com.examly.springapp.controller;

import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @PostMapping("/members")
    public ResponseEntity<Member> addMember(@RequestBody Member member) {
        return new ResponseEntity<>(memberService.saveMember(member), HttpStatus.CREATED);
    }

    @GetMapping("/members")
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    @GetMapping("/members/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        Member member = memberService.getMemberById(id);
        return member == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(member);
    }

    @PutMapping("/members/{id}")
    public Member updateMember(
            @PathVariable Long id,
            @RequestBody Member member) {
        return memberService.updateMember(id, member);
    }

    @GetMapping("/members/phone/{phone}")
    public ResponseEntity<?> getMembersByPhone(@PathVariable String phone) {
        List<Member> members = memberService.getMembersByPhone(phone);
        if (members.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No member found with phone: " + phone);
        }
        return ResponseEntity.ok(members);
    }

    @GetMapping("/members/email/{email}")
    public List<Member> getMembersByEmail(@PathVariable String email) {
        return memberService.getMembersByEmail(email);
    }
}
