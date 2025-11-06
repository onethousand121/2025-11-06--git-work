package com.back;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        int lastId;

        Scanner sc = new Scanner(System.in);

        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");

            String cmd = sc.nextLine().trim();

            if (cmd.equals("종료")) break;
            else if (cmd.equals("등록") ) {
                System.out.println("명언 : ");
                String wiseSayingContent = sc.nextLine().trim();
                System.out.println("작가 : ");
                String wiseSayingAuthor = sc.nextLine().trim();

                int id = ++lastId;

                System.out.println("%d번 명언이 등록되었습니다.".formatted(id));
            }
        }




    }
}