package edu.ut.repository;

import edu.ut.model.*;

import java.util.*;

public class Data {
//    tao haskmap
    private final Map<String,Member> members = new HashMap<>();
    private final Map<String, Admin> admins = new HashMap<>();
    private final Map<String, Trainer> trainers = new HashMap<>();
    private final Map<String, Plan> plans = new HashMap<>();
    private final Map<String, WorkoutSchedule> workoutSchedules = new HashMap<>();

    private long idCount = 0;

    public Data(){
        createDefaultUser();
    }

    private void createDefaultUser() {
        Admin admin = new Admin("admin", "quan tri vien", "1");
        this.admins.put(admin.getId(),admin);

        Trainer trainer = new Trainer("trainer","huan luyen vien","2");
        this.trainers.put(trainer.getId(),trainer);

        Member member = new Member("member", "nguoi dung", "3");
        this.members.put(member.getId(),member);
        System.out.println("cac toai khoan da duoc tao san");

        Plan plan1 = new Plan("P01", "Gói 1 tháng", 30, 500000);
        Plan plan2 = new Plan("P02", "Gói 3 tháng", 90, 1200000);
        this.plans.put(plan1.getId(), plan1);
        this.plans.put(plan2.getId(), plan2);
    }

//    tim tiem user chug
    public Optional<User> findUserById(String id){
        if (admins.containsKey(id)){
            return Optional.of(admins.get(id));
        }
        if (trainers.containsKey(id)){
            return Optional.of(trainers.get(id));
        }
        if (members.containsKey(id)){
            return Optional.of(members.get(id));
        }
        return Optional.empty();
    }

    public Member saveMember (Member member){
        if ( member.getId() == null){
            String newId ="H" +  (++idCount);
            member.setId(newId);
        }
        members.put(member.getId(), member);
        System.out.println("[Data Repository] save: " + member.toString());
        return member;
    }
//    dung optional de tranh loi NullpointerException
//    tim kiem thanh vien theo id
    public Optional<Member> fineMemberById(String id){
        return Optional.ofNullable(members.get(id));
    }
//    lay tat ca thanh vien
    public List<Member> fineAllMember(){
        return new ArrayList<>(members.values());
    }
//    xoa thanh vien theo Id
    public void deleteMemberById(String id ){
        members.remove(id);
    }

    public Plan savePlan(Plan plan) {
        plans.put(plan.getId(), plan);
        return plan;
    }

    public Optional<Plan> findPlanById(String id) {
        return Optional.ofNullable(plans.get(id));
    }

    public List<Plan> findAllPlans() {
        return new ArrayList<>(plans.values());
    }

    public Trainer saveTrainer(Trainer trainer) {
        trainers.put(trainer.getId(), trainer);
        return trainer;
    }

    public List<Trainer> findAllTrainers() {
        return new ArrayList<>(trainers.values());
    }

    public void deleteTrainerById(String id) {
        trainers.remove(id);
    }
    public WorkoutSchedule saveSchedule(WorkoutSchedule schedule) {
        workoutSchedules.put(schedule.getScheduleId(), schedule);
        return schedule;
    }

    public Optional<WorkoutSchedule> findScheduleByMemberId(String memberId) {
        return workoutSchedules.values().stream()
                .filter(schedule -> schedule.getMemberId().equals(memberId))
                .findFirst();
    }
}
