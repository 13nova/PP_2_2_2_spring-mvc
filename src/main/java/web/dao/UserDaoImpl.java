package web.dao;

import org.springframework.stereotype.Repository;
import web.model.User;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository // Говорим Spring, что это слой работы с БД
public class UserDaoImpl implements UserDao {

    @PersistenceContext // Spring сам внедрит сюда EntityManager, связанный с текущей транзакцией
    private EntityManager entityManager;

    @Override
    public List<User> getAllUsers() {
        // HQL запрос (работает с именами классов, а не таблиц)
        return entityManager.createQuery("FROM User", User.class).getResultList();
    }

    @Override
    public User getUserById(Long id) {
        return entityManager.find(User.class, id);
    }

    @Override
    public void saveUser(User user) {
        if (user.getId() == null) {
            entityManager.persist(user); // Создание нового
        } else {
            entityManager.merge(user);   // Обновление существующего
        }
    }

    @Override
    public void deleteUser(Long id) {
        User user = entityManager.find(User.class, id);
        if (user != null) {
            entityManager.remove(user); // Удаление
        }
    }
}