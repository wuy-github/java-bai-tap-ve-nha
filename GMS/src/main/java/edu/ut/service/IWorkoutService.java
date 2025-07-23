package edu.ut.service;

import edu.ut.model.WorkoutSchedule;
import java.util.Map;

public interface IWorkoutService {
    void assignSchedule(String trainerId, String memberId, Map<String, String> exercises);
    WorkoutSchedule viewMemberSchedule(String memberId);
    void updateWorkoutProgress(String memberId, String progressNotes);

}
