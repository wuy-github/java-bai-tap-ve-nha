package edu.ut.service;

import edu.ut.model.Member;

import java.util.List;

public interface IMemberService {
    void registerMember(String name, String password);
    Member findMemberById(String id);
    List<Member> getAllMember();
    void deteleMember(String id);
    void renewPlan(String memberId, String planId);
}
