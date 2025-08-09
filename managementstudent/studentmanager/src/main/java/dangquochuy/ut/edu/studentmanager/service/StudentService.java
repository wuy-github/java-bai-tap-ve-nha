package dangquochuy.ut.edu.studentmanager.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dangquochuy.ut.edu.studentmanager.model.Student;
import dangquochuy.ut.edu.studentmanager.repository.IStudentRepository;

@Service
public class StudentService {
@Autowired
    private IStudentRepository studentRepository;

    public List<Student> getAllStudents() { return studentRepository.findAll(); }
    public Optional<Student> getStudentById(int id) { return studentRepository.findById(id); }
    public void saveStudent(Student student) { studentRepository.save(student); }
    public void deleteStudent(int id) { studentRepository.deleteById(id); }
}
