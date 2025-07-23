package edu.ut.service.impl;

import edu.ut.model.Member;
import edu.ut.model.Plan;
import edu.ut.repository.Data;
import edu.ut.service.IMemberService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class MemberServiceImpl implements IMemberService {


//    tao 1 repo de service tuong tac voi du lieu
    private final Data data;
    public MemberServiceImpl(Data data) {
        this.data = data;
    }

    @Override
    public void registerMember(String name, String password) {
        Member newMember = new Member(null, name, password);
        newMember.setEndDay(LocalDate.now().minusDays(1));
        data.saveMember(newMember);
        System.out.println("Save success " +name);
    }

    @Override
    public Member findMemberById(String id) {
        return data.fineMemberById(id).orElse(null);
    }

    @Override
    public List<Member> getAllMember() {
        return data.fineAllMember();
    }

    @Override
    public void deteleMember(String id) {
//        kiem tra xem no da ton tai chua
        if (data.fineMemberById(id).isPresent()){
            data.deleteMemberById(id);
            System.out.println("Delete success ");
        }
        else {
            System.out.println("Member with id " + id + " not found ");
        }
    }

    @Override
    public void renewPlan(String memberId, String planId) {
        Optional<Member> memberOpt = data.fineMemberById(memberId);
        Optional<Plan> planOpt = data.findPlanById(planId);


       if (memberOpt.isPresent()&& planOpt.isPresent()){
           Member member =memberOpt.get();
           Plan plan = planOpt.get();
           member.setPlanId(plan.getId());
           member.setEndDay(LocalDate.now().plusDays(plan.getDurationInDays()));
           data.saveMember(member);
           System.out.println("Gia hạn thành công cho thành viên '" + member.getName() + "' với '" + plan.getName() + "'.");
           System.out.println("Ngày hết hạn mới: " + member.getEndDay());
       }else {
           // In ra thông báo lỗi cụ thể
           if (!memberOpt.isPresent()) {
               System.out.println("Lỗi: Không tìm thấy thành viên với ID: " + memberId);
           }
           if (!planOpt.isPresent()) {
               System.out.println("Lỗi: Không tìm thấy gói tập với ID: " + planId);
           }
       }
    }
}
