package metier;

import dao.IDao;
import org.junit.Assert;
import org.junit.Test;

public class MetierImplTest {

    @Test
    public void testCalcul() {
        IDao dao = new IDao() {
            @Override
            public double getValue() {
                return 10.0;
            }
        };

        MetierImpl metier = new MetierImpl();
        metier.setDao(dao);
        double resultat = metier.calcul();

        Assert.assertEquals(20.0, resultat, 0.001);
    }
}
