package test;

import metier.IMetier;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import presentation.Presentation2;

import static org.junit.Assert.assertEquals;

public class OcpSelectionTest {

    @Test
    public void devProfile_choisitDao2_300() {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        ctx.getEnvironment().setActiveProfiles("dev");     // active DaoImpl2
        ctx.register(presentation.Presentation2.class);
        ctx.refresh();

        IMetier m = ctx.getBean(IMetier.class);
        assertEquals(300.0, m.calcul(), 1e-6);
        ctx.close();
    }


    @Test
    public void prodProfile_choisitDao_200() {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        ctx.getEnvironment().setActiveProfiles("prod");
        ctx.register(Presentation2.class);
        ctx.refresh();
        IMetier m = ctx.getBean(IMetier.class);
        assertEquals(200.0, m.calcul(), 1e-6);
        ctx.close();
    }

    @Test
    public void propertyDriven_choisitDaoApi_440() {
        System.setProperty("dao.target", "daoApi"); // override de la propriété
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        // IMPORTANT : si tes DAO sont profilés, il faut activer les profils correspondants
        // pour que PropertyDrivenConfig voie les beans ; sinon, commente les @Profile dans DAO.
        // ctx.getEnvironment().setActiveProfiles("dev","prod","api","file");
        ctx.register(config.PropertyDrivenConfig.class, presentation.Presentation2.class);
        ctx.refresh();
        IMetier m = ctx.getBean(IMetier.class);
        assertEquals(440.0, m.calcul(), 1e-6);
        ctx.close();
    }
}
