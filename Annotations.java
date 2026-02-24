import java.lang.annotation.*;

@Target(
        ElementType.TYPE
)
@Retention(RetentionPolicy.RUNTIME)
@interface CricketPlayer {
    String country();
    int age() default 45;
}
@CricketPlayer(age = 45,country = "india")
class ViratKohli {
    private int innings;
    public ViratKohli() {

    }
    public int getInnings() {
        return innings;
    }
    public void setInnings(int innings) {
        this.innings = innings;
    }
}
public class Annotations {
    public static void main(String[] args) {
        ViratKohli vk = new ViratKohli();
        vk.setInnings(45);
        System.out.println(vk.getInnings());
        System.out.println("*******");
        Class<?> cl = vk.getClass();
        Annotation an =  cl.getAnnotation(CricketPlayer.class);
        CricketPlayer cp = (CricketPlayer)an;
        int age  = cp.age();
        System.out.println(age);
    }
}
