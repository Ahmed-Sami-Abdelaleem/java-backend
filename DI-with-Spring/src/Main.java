import geometric.Shape;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext container = new ClassPathXmlApplicationContext("applicationContext.xml");
        Shape circle = (Shape) container.getBean("circle");
        circle.draw2D();
        Shape square = (Shape) container.getBean("square");
        square.draw2D();
    }
}