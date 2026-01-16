package ex03;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // 1. 키보드 입력 자리
        Scanner sc = new Scanner(System.in);
        String uri = sc.nextLine();

        // 2. 다름 사람이 만든 코드
        BoardController con = new BoardController();

        // 2-1. 동적 클래스 분석
        Method[] methods = BoardController.class.getDeclaredMethods();
        for (Method m : methods) {
            RequestMapping rm = m.getDeclaredAnnotation(RequestMapping.class);
            if (rm.value().equals(uri)) {
                try {
                    Object res = m.invoke(con);
                    System.out.println("응답 버퍼 : " + res);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}