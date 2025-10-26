package presentation;
import metier.IMetier;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan(basePackages = {"dao","metier","config"})
public class Presentation2 {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();

        // Pour tester : activer UN profil ici (décommenter)
//         ctx.getEnvironment().setActiveProfiles("dev");
        // ctx.getEnvironment().setActiveProfiles("prod");
        // ctx.getEnvironment().setActiveProfiles("file");
        // ctx.getEnvironment().setActiveProfiles("api");

        // Si on veut utiliser la sélection par propriété (variant C), ne pas activer de profil
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        System.out.println("Résultat = " + metier.calcul());
        ctx.close();
    }
}
