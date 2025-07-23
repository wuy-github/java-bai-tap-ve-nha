package edu.ut.service;

import edu.ut.model.Trainer;

import java.util.List;

public interface ITrainerService {
    void addTrainer(String id, String name, String password);
    List<Trainer> getAllTrainers();
    void deleteTrainer(String id);
}
