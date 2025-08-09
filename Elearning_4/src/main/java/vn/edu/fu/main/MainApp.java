package vn.edu.fu.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import vn.edu.fu.pojo.Book;
import vn.edu.fu.pojo.Student;

public class MainApp {
    public static void main(String[] args) {
        // 1. Tạo đối tượng Configuration và nạp file .cfg.xml
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        // 2. Tạo SessionFactory từ Configuration [cite: 57, 58]
        // SessionFactory là một đối tượng nặng, thường chỉ được tạo một lần
        SessionFactory factory = cfg.buildSessionFactory();

        // 3. Mở một Session để làm việc với CSDL [cite: 60, 61]
        // Session là một đối tượng nhẹ, đại diện cho một cuộc hội thoại với CSDL
        Session session = factory.openSession();

        // 4. Bắt đầu một Transaction [cite: 68]
        Transaction tx = session.beginTransaction();

        try {
            // Tạo một đối tượng Student mới
            Student student = new Student("Lam", "Nguyen", 9);

            // Tạo một đối tượng Book mới
            Book book1 = new Book("Java Persistence with Spring", "Catalin Tudose", "9781617299186");

            // Thêm cuốn sách vào danh sách sách của sinh viên
            student.getBooks().add(book1);


            session.save(student);


            tx.commit();
            System.out.println("Student và Book đã được lưu thành công!");

        } catch (Exception e) {
            // Nếu có lỗi, rollback lại transaction
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            // 5. Đóng Session và SessionFactory
            session.close();
            factory.close();
        }
    }
}