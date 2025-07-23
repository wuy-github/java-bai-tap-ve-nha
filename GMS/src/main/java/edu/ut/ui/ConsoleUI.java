package edu.ut.ui;

import edu.ut.model.*;
import edu.ut.service.*;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import edu.ut.service.IWorkoutService;
import java.util.HashMap;

public class ConsoleUI {
//    can 1 service de goi cac nghiep vu
    private final IMemberService memberService;
    private final Scanner scanner;
    private final IAuthService authService;
    private final IPlanService planService;
    private final ITrainerService trainerService;
    private final IWorkoutService workoutService;
    public ConsoleUI(IAuthService authService, IMemberService memberService, IPlanService planService, ITrainerService trainerServic, IWorkoutService workoutService) {
        this.authService = authService;
        this.memberService = memberService;
        this.planService = planService;
        this.trainerService = trainerServic;
        this.workoutService = workoutService;
        this.scanner =new Scanner(System.in) ;
    }

    public void start() {
        System.out.println("--- CHÀO MỪNG ĐẾN VỚI HỆ THỐNG QUẢN LÝ GYM ---");
        User loginUser = handleLogin();
        if (loginUser != null) {
            System.out.println("\n Dang nhap thanh cong! Chao" + loginUser.getName() + "( " + loginUser.getRole() + " )");
            switch (loginUser.getRole()){
                case ADMIN:
                    showAdminMenu();
                    break;
                case TRAINER:
                    showTrainerMenu(loginUser);
                    break;
                case MEMBER:
                    showMemberMenu(loginUser);
                    break;
            }
        }else {
            System.out.println("ID hoặc mật khẩu không đúng.");
        }

        System.out.println("Kết thúc chương trình.");
    }

    private void showMemberMenu(User member) {
        while (true) {
            System.out.println("\n--- MENU THÀNH VIÊN ---");
            System.out.println("1. Xem lịch tập của tôi");
            System.out.println("2. Cập nhật tiến độ tập luyện");
            System.out.println("0. Đăng xuất");
            System.out.print("Mời bạn chọn: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    handleViewMySchedule(member.getId());
                    break;
                case 2:
                    handleUpdateMyProgress(member.getId());
                    break;
                case 0:
                    System.out.println("Đã đăng xuất.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }

    }

    private void handleViewMySchedule(String memberId) {
        System.out.println("\n--- LỊCH TẬP CỦA BẠN ---");
        WorkoutSchedule schedule = workoutService.viewMemberSchedule(memberId);

        if (schedule != null) {
            System.out.println(schedule.toString());
        } else {
            System.out.println("Bạn chưa được huấn luyện viên nào gán lịch tập.");
        }
    }

    private void handleUpdateMyProgress(String memberId) {
        System.out.println("\n--- CẬP NHẬT TIẾN ĐỘ ---");
        System.out.print("Nhập ghi chú tiến độ của bạn hôm nay: ");
        String progressNotes = scanner.nextLine();

        workoutService.updateWorkoutProgress(memberId, progressNotes);
    }

    private void showTrainerMenu(User trainer) {
        while (true) {
            System.out.println("\n--- MENU HUẤN LUYỆN VIÊN ---");
            System.out.println("1. Xem danh sách tất cả thành viên");
            System.out.println("2. Gán lịch tập cho thành viên");
            System.out.println("0. Đăng xuất");
            System.out.print("Mời bạn chọn: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    // Tạm thời dùng lại hàm xem tất cả thành viên của Admin
                    handleListAllMember();
                    break;
                case 2:
                    handleAssignSchedule(trainer.getId());
                    break;
                case 0:
                    System.out.println("Đã đăng xuất.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    private void handleAssignSchedule(String trainerId) {
        System.out.println("\n--- GÁN LỊCH TẬP MỚI ---");
        System.out.print("Nhập ID của thành viên cần gán lịch tập: ");
        String memberId = scanner.nextLine();

        // Nhập các bài tập cho các ngày
        Map<String, String> exercises = new HashMap<>();
        System.out.print("Nhập bài tập cho Thứ 2: ");
        exercises.put("Thứ 2", scanner.nextLine());
        System.out.print("Nhập bài tập cho Thứ 4: ");
        exercises.put("Thứ 4", scanner.nextLine());
        System.out.print("Nhập bài tập cho Thứ 6: ");
        exercises.put("Thứ 6", scanner.nextLine());

        workoutService.assignSchedule(trainerId, memberId, exercises);
    }

    private User handleLogin() {
        System.out.println("Vui long nhap ID:");
        String id = scanner.nextLine();
        System.out.println("Nhap mat khau ");
        String password = scanner.nextLine();
        return authService.login(id, password);
    }

    private void showAdminMenu(){
        while (true){
            System.out.println("\n--- MENU QUẢN LÝ PHÒNG GYM (ADMIN) ---");
            System.out.println("1. Đăng ký thành viên mới");
            System.out.println("2. Hiển thị tất cả thành viên");
            System.out.println("3. Xóa thành viên");
            System.out.println("4. Gia hạn gói tập cho thành viên");
            System.out.println("5. Quản lý các Gói tập");
            System.out.println("6. Quản lý Huấn luyện viên");
            System.out.println("0. Đăng xuất");
            System.out.print("Mời bạn chọn chức năng: ");

            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    handleRegisterMember();
                    break;
                case 2:
                    handleListAllMember();
                    break;
                case 3:
                    handleDeleteMember();
                    break;
                case 4:
                    handleRenew();
                    break;
                case 5: 
                    showPlanManagementMenu();
                    break;
                case 6: 
                    showTrainerManagementMenu();
                    break;
                case 0:
                    System.out.println("Đã đăng xuất");
                    return;
                default:
                    System.out.println("Choice again");
            }
        }
    }

    private void showTrainerManagementMenu() {
        System.out.println("\n--- QUẢN LÝ HUẤN LUYỆN VIÊN ---");
        System.out.println("1. Xem tất cả huấn luyện viên");
        System.out.println("2. Thêm huấn luyện viên mới");
        System.out.println("3. Xóa huấn luyện viên");
        System.out.println("0. Quay lại menu Admin");
        System.out.print("Mời bạn chọn: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                handleViewAllTrainers();
                break;
            case 2:
                handleAddTrainer();
                break;
            case 3:
                handleDeleteTrainer();
                break;
            case 0:
                return;
            default:
                System.out.println("Lựa chọn không hợp lệ.");
        }
    }

    private void handleDeleteTrainer() {
        System.out.print("Nhập ID huấn luyện viên cần xóa: ");
        String id = scanner.nextLine();
        trainerService.deleteTrainer(id);
    }

    private void handleAddTrainer() {
        System.out.print("Nhập ID cho huấn luyện viên mới : ");
        String id = scanner.nextLine();
        System.out.print("Nhập tên huấn luyện viên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập mật khẩu: ");
        String password = scanner.nextLine();

        trainerService.addTrainer(id, name, password);
    }

    private void handleViewAllTrainers() {
        System.out.println("\n--- DANH SÁCH HUẤN LUYỆN VIÊN ---");
        List<Trainer> trainers = trainerService.getAllTrainers();
        if (trainers.isEmpty()) {
            System.out.println("Chưa có huấn luyện viên nào trong hệ thống.");
        } else {
            for (Trainer trainer : trainers) {
                // Chúng ta có thể tạo một phương thức toString() trong Trainer hoặc in thủ công
                System.out.println("ID: " + trainer.getId() + ", Tên: " + trainer.getName());
            }
        }
    }

    private void showPlanManagementMenu() {
        System.out.println("\n--- QUẢN LÝ GÓI TẬP ---");
        System.out.println("1. Xem tất cả gói tập");
        System.out.println("2. Thêm gói tập mới");
        System.out.println("0. Quay lại menu Admin");
        System.out.print("Mời bạn chọn: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                handleViewAllPlans();
                break;
            case 2:
                handleCreatePlan();
                break;
            case 0:
                return;
            default:
                System.out.println("Lựa chọn không hợp lệ.");
        }
    }

    private void handleCreatePlan() {
        System.out.print("Nhập ID gói tập : ");
        String id = scanner.nextLine();
        System.out.print("Nhập tên gói tập : ");
        String name = scanner.nextLine();
        System.out.print("Nhập thời hạn (số ngày): ");
        int duration = scanner.nextInt();
        System.out.print("Nhập giá (VND): ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        planService.createPlan(id, name, duration, price);
    }

    private void handleViewAllPlans() {
        System.out.println("\n--- DANH SÁCH GÓI TẬP HIỆN CÓ ---");
        List<Plan> plans = planService.getAllPlans();
        if (plans.isEmpty()) {
            System.out.println("Chưa có gói tập nào.");
        } else {
            for (Plan plan : plans) {
                System.out.println(plan);
            }
        }
    }

    private void handleRenew() {
        System.out.println("\n--- GIA HẠN GÓI TẬP CHO THÀNH VIÊN ---");
        System.out.println("Các gói tập hiện có:");
        List<Plan> plans = planService.getAllPlans();
        if (plans.isEmpty()) {
            System.out.println("Chưa có gói tập nào được tạo. Vui lòng thêm gói tập trước.");
            return;
        }
        for (Plan plan : plans) {
            System.out.println(plan);
        }
        System.out.print("\nNhập ID thành viên cần gia hạn: ");
        String memberId = scanner.nextLine();

        System.out.print("Nhập ID gói tập muốn áp dụng : ");
        String planId = scanner.nextLine();
        memberService.renewPlan(memberId, planId);

    }


    private void handleDeleteMember() {
        System.out.println("Chon ID can xoa");
        String id = scanner.nextLine();
        memberService.deteleMember(id);
    }

    private void handleListAllMember() {
        System.out.println("Danh sach tat ca thanh vien");
        List<Member> members = memberService.getAllMember();
        if (members.isEmpty()) {
            System.out.println("Chưa có thành viên nào trong hệ thống.");
        } else {
            System.out.println("Tìm thấy " + members.size() + " thành viên:");
            for (Member member : members) {
                System.out.println(member.toString());
            }
        }
    }

    private void handleRegisterMember() {
        System.out.println("Nhap ten thanh vien");
        String name = scanner.nextLine();
        System.out.println("Nhap mat khau");
        String password = scanner.nextLine();
        memberService.registerMember(name,password);
    }
}
