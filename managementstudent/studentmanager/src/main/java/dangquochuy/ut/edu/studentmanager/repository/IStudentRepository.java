package dangquochuy.ut.edu.studentmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dangquochuy.ut.edu.studentmanager.model.Student;

@Repository
public interface IStudentRepository  extends JpaRepository<Student, Integer> {

}
