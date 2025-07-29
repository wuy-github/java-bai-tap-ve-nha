package com.fe.main;

import com.fe.dao.AuthorDAO;
import com.fe.pojo.Author;
import com.fe.pojo.Book;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        AuthorDAO authorDAO = new AuthorDAO("JPAs");
//them tac gia
        Scanner scanner = new Scanner(System.in);
        System.out.println("--Nhập tên tác giả-- ");
        String name = scanner.nextLine();
        Author author = new Author(name);


//        nhap sach
        System.out.println("--Thêm sách-- ");
        System.out.print("Nhập tên sách: ");
        String title = scanner.nextLine();
        Book book = new Book(title);

        author.getBooks().add(book);
        book.setAuthor(author);

        authorDAO.save(author);
        System.out.println("Luu tac gia va sach thanh cong ");

//        lay inf tu database de kiem tra
        System.out.println("lay thong tin va kiem tra");
        Author saveAuthor = authorDAO.findById(author.getId());
        System.out.println("Tac gia" + saveAuthor.getName());
        System.out.println("Cac cuon sach");
        saveAuthor.getBooks().forEach(b -> System.out.println("-" + b.getTitle()));
        authorDAO.close();
    }
}
