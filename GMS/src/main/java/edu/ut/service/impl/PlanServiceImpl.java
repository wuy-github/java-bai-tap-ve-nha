package edu.ut.service.impl;

import edu.ut.model.Plan;
import edu.ut.model.Trainer;
import edu.ut.service.IPlanService;
import edu.ut.repository.Data;

import java.util.List;

public class PlanServiceImpl implements IPlanService {
    private final Data data;

    public PlanServiceImpl(Data data) {
        this.data = data;
    }




    @Override
    public void createPlan(String id, String name, int duration, double price) {
        Plan newPlan = new Plan(id, name, duration, price);
        data.savePlan(newPlan);
        System.out.println("Đã tạo gói tập mới thành công!");
    }

    @Override
    public List<Plan> getAllPlans() {
        return data.findAllPlans();
    }

    @Override
    public List<Trainer> getAllTrainers() {
        return List.of();
    }
}
