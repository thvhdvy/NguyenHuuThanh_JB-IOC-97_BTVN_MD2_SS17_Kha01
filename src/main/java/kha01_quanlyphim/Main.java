package kha01_quanlyphim;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MovieManagement movieManagement = new MovieManagement();
        boolean flag = true;
        while (flag) {

            System.out.println("1. Them phim");
            System.out.println("2. Danh sach phim");
            System.out.println("3. Sua phim");
            System.out.println("4. Xoa phim");
            System.out.println("5. Thoat");
            System.out.print("Lua chon cua ban: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    try
                    {
                        System.out.print("Nhap ten phim: ");
                        String new_title = sc.nextLine();
                        System.out.print("Nhap dao dien: ");
                        String new_director = sc.nextLine();
                        System.out.print("Nhap nam san xuat: ");
                        int new_year = Integer.parseInt(sc.nextLine());
                        movieManagement.addMovie(new_title, new_director, new_year);
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Nam san xuat phai la so!!");
                    }
                    break;

                case 2:
                    System.out.println("Danh sach phim: ");
                    List<Movie> movies = movieManagement.listMovies();
                    for (Movie movie : movies) {
                        System.out.println(movie);
                    }
                    break;
                case 3:
                    int upd_id;
                    while (true) {
                        try
                        {
                            System.out.print("Nhap id phim can sua: ");
                            upd_id = Integer.parseInt(sc.nextLine());
                            break;
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("ID phai la so nguyen > 0!!");
                        }
                    }
                    try
                    {
                        System.out.print("Nhap ten phim moi: ");
                        String new_title = sc.nextLine();
                        System.out.print("Nhap dao dien moi: ");
                        String new_director = sc.nextLine();
                        System.out.print("Nhap nam san xuat moi: ");
                        int new_year = Integer.parseInt(sc.nextLine());
                        movieManagement.updateMovie(upd_id, new_title, new_director, new_year);
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Nam san xuat phai la so!!");
                    }
                    break;

                case 4:
                    int del_id;
                    while (true) {
                        try
                        {
                            System.out.print("Nhap id phim can xoa: ");
                            del_id = Integer.parseInt(sc.nextLine());
                            break;
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("ID phai la so nguyen > 0!!");
                        }
                    }
                    movieManagement.deleteMovie(del_id);
                    break;
                case 5:
                    System.out.println("Thoat chuong trinh!");
                    flag = false;
                    break;
            }
        }
    }
}