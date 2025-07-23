package edu.ut.model;

import java.time.LocalDate;

public class Member extends User {

    private String planId;
    private LocalDate EndDay;

    public Member ( String id,String name,String password){
        super(id,name,password, Role.MEMBER);
    }


    public LocalDate getEndDay() {
        return EndDay;
    }

    public void setEndDay(LocalDate endDay) {
        this.EndDay = endDay;
    }
    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }
    @Override
    public String toString() {
        return "Member{" +
                "id='" + getId() + '\'' +
                ", name='" + getName() + '\'' +
                ", role=" + getRole() +
                ", planId='" + planId + '\'' +
                ", endDay=" + EndDay +
                '}';
    }

}
