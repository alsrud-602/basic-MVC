package ex02;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Scanner;

// A 개발자가 만든 것
public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);  //키보드로 입력값을 받음
        String path = sc.nextLine();

        Method[] methods = UserController.class.getDeclaredMethods(); //userController의 메소드값들이 배열로 저장됨(join,logout,login)

        UserController uc = new UserController();
        for (Method method : methods) {
            Annotation anno = method.getDeclaredAnnotation(RequestMapping.class); //메소드에 @RequestMapping가 붙어있는지 확인하는것  // 결과 : @ex02.RequestMapping("/logout")이런식으로 나옴
            RequestMapping rm = (RequestMapping) anno;  // 결과 : /join 이런식으로 나옴

            if (rm.value().equals(path)) {
                try {
                    method.invoke(uc);  // UserController에서 해당되는 메소드를 불러오는것
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}