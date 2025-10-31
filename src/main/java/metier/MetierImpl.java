package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("metier")
public class MetierImpl implements IMetier {

    // Option 1 : injection par champ (par défaut sans @Qualifier)
    @Autowired
    @Qualifier("dao2")
    private IDao dao;

    @Override
    public double calcul() {
        return dao.getValue() * 2;
    }

    // Setter utile pour tests unitaires
    public void setDao(IDao dao) {
        this.dao = dao;
    }
}