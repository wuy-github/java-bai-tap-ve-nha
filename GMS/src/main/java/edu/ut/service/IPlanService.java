package edu.ut.service;

import edu.ut.model.Plan;
import edu.ut.model.Trainer;

import java.util.List;

public interface IPlanService {
    void createPlan(String id, String name, int duration, double price);
    List<Plan> getAllPlans();

    List<Trainer> getAllTrainers();
}
