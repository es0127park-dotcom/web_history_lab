package ex04.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME) // 동작 시점(컴파일 source? 실행시점 runtime?)
@Target(ElementType.METHOD)         // 위치
public @interface RequestMapping {
    String value(); // 어노테이션의 속성값(value라는 이름 사용 시에만 생략 가능)
}
