package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberRepo memberRepository;

    @Override
    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElse(null);
    }

    @Override
    public Member updateMember(Long id, Member member) {
        member.setMemberId(id);
        return memberRepository.save(member);
    }

    @Override
    public List<Member> getMembersByPhone(String phone) {
        return memberRepository.findByPhone(phone);
    }

    @Override
    public List<Member> getMembersByEmail(String email) {
        return memberRepository.findByEmail(email);
    }
}
