package edu.ut;

import edu.ut.repository.Data;
import edu.ut.service.*;
import edu.ut.service.impl.*;
import edu.ut.ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        Data data = new Data();
        IMemberService memberService = new MemberServiceImpl(data);
        IAuthService authService = new AuthServiceImpl(data);
        IPlanService planService = new PlanServiceImpl(data);
        ITrainerService trainerServic = new TrainerServiceImpl(data);
        IWorkoutService workoutService = new WorkoutServiceImpl(data);
        ConsoleUI consoleUI = new ConsoleUI(authService ,memberService, planService,trainerServic,workoutService);
        consoleUI.start();
    }
}