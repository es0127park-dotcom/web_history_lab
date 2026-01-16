package ex04.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)  // 런타임 시 실행
@Target(ElementType.TYPE)            // 위치 : 클래스명 위에
public @interface RestController {

}
