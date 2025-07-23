package edu.ut.service.impl;

import edu.ut.model.WorkoutSchedule;
import edu.ut.repository.Data;
import edu.ut.service.IWorkoutService;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class WorkoutServiceImpl implements IWorkoutService {

    private final Data data;

    public WorkoutServiceImpl(Data data) {
        this.data = data;
    }
    @Override
    public void assignSchedule(String trainerId, String memberId, Map<String, String> exercises) {
        if (!data.fineMemberById(memberId).isPresent()){
            System.out.println("Lỗi: Không tìm thấy thành viên với ID: " + memberId);
            return;
        }
        String scheduleId = "WS-" + UUID.randomUUID().toString().substring(0, 8);
        WorkoutSchedule newSchedule = new WorkoutSchedule(scheduleId,memberId, trainerId,exercises);
        data.saveSchedule(newSchedule);
        System.out.println("Đã gán lịch tập thành công cho thành viên ID: " + memberId);
    }

    @Override
    public WorkoutSchedule viewMemberSchedule(String memberId) {
        return data.findScheduleByMemberId(memberId).orElse(null);
    }

    @Override
    public void updateWorkoutProgress(String memberId, String progressNotes) {
        Optional<WorkoutSchedule> scheduleOpt = data.findScheduleByMemberId(memberId);

        if (scheduleOpt.isPresent()) {
            WorkoutSchedule schedule = scheduleOpt.get();
            schedule.setProgressNotes(progressNotes);
            data.saveSchedule(schedule);
            System.out.println("Đã cập nhật tiến độ thành công!");
        } else {
            System.out.println("Lỗi: Bạn chưa có lịch tập nào để cập nhật.");
        }
    }
}
