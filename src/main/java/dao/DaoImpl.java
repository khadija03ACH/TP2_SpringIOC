package dao;

import org.springframework.stereotype.Component;

@Component("dao") // bean id = "dao"
public class DaoImpl implements IDao {
    @Override
    public double getValue() {
        return 100.0;
    }
}