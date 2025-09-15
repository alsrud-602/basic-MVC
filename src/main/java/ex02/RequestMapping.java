package ex02;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME) // 어느지점에서 사용할건지 : 런타임시점에 실행 ,  컴파일 시점에 쓰고싶은면 소스
@Target(ElementType.METHOD)  // 메소드위에만 사용가능 ,변수위에 사용하고 싶으며 필드로 작성 , 깃발꼽는 위치(더 쉽게 찾을수있음)
public @interface RequestMapping {
    String value();  // 어노테이션에 적는 매개변수  : 문법
}
