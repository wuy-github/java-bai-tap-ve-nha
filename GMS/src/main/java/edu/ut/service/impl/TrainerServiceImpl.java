package edu.ut.service.impl;

import edu.ut.model.Trainer;
import edu.ut.repository.Data;
import edu.ut.service.ITrainerService;

import java.util.List;

public class TrainerServiceImpl implements ITrainerService {
    private final Data data;

    public TrainerServiceImpl(Data data) {
        this.data = data;
    }

    @Override
    public void addTrainer(String id, String name, String password) {
        if (data.findUserById(id).isPresent()) {
            System.out.println("Lỗi: ID '" + id + "' đã tồn tại. Vui lòng chọn ID khác.");
            return;
        }
        Trainer newTrainer = new Trainer(id, name, password);
        data.saveTrainer(newTrainer);
        System.out.println("Đã thêm huấn luyện viên mới thành công!");

    }

    @Override
    public List<Trainer> getAllTrainers() {
        return data.findAllTrainers();
    }

    @Override
    public void deleteTrainer(String id) {
        if (data.findUserById(id).isPresent()) {
            data.deleteTrainerById(id);
            System.out.println("Đã xóa huấn luyện viên với ID: " + id);
        } else {
            System.out.println("Lỗi: Không tìm thấy huấn luyện viên với ID: " + id);
        }
    }
}
