package edu.ut.model;

import java.util.Map;

public class WorkoutSchedule {
    private String scheduleId;
    private String memberId;
    private String trainerId;

    private Map<String, String> dailyExercises;
    private String progressNotes; // Ghi chú tiến độ

    public WorkoutSchedule(String scheduleId, String memberId, String trainerId, Map<String, String> dailyExercises) {
        this.scheduleId = scheduleId;
        this.memberId = memberId;
        this.trainerId = trainerId;
        this.dailyExercises = dailyExercises;
        this.progressNotes = "chua cos ghi chu ";
    }

    public String getScheduleId() {
        return scheduleId;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getTrainerId() {
        return trainerId;
    }

    public Map<String, String> getDailyExercises() {
        return dailyExercises;
    }

    public String getProgressNotes() {
        return progressNotes;
    }

    public void setProgressNotes(String progressNotes) {
        this.progressNotes = progressNotes;
    }

    @Override
    public String toString() {
        StringBuilder scheduleString = new StringBuilder();
        scheduleString.append("Lịch tập cho Member ID '").append(memberId).append("' (HLV: ").append(trainerId).append("):\n");
        for (Map.Entry<String, String> entry : dailyExercises.entrySet()) {
            scheduleString.append("  - ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        scheduleString.append("  - Ghi chú tiến độ: ").append(progressNotes);
        return scheduleString.toString();

    }
}
