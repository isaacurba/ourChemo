package ng.OurChemo.data.repositories;

import ng.OurChemo.data.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryImplTest {

    private UserRepository userRepository;
    private User user;

    @BeforeEach
    public void setUp(){
        userRepository = new UserRepositoryImpl();
        user = new User();
    }

    @Test
    public void testToSaveUser(){
        user.setUserName("isaacurban0");
        user.setPassword("1234");
        user.setFullName("Isaac Urban");
        userRepository.save(user);
        assertEquals(1, userRepository.count());
    }

    @Test
    public void testToSaveTwoUsers_countIsTwo() {
        User user1 = new User();
        user1.setUserName("isaacurban0");
        user1.setPassword("1234");
        user1.setFullName("Isaac Urban");

        User user2 = new User();
        user2.setUserName("john123");
        user2.setPassword("4321");
        user2.setFullName("John Doe");

        userRepository.save(user1);
        userRepository.save(user2);

        assertEquals(2, userRepository.count());
    }


    @Test
    public void testToFindUserById() {
        User user1 = new User();
        user1.setUserName("isaacurban0");
        user1.setPassword("1234");
        user1.setFullName("Isaac Urban");

        User user2 = new User();
        user2.setUserName("john123");
        user2.setPassword("4321");
        user2.setFullName("John Doe");

        userRepository.save(user1);
        userRepository.save(user2);

        User found = userRepository.findById(2);

        assertNotNull(found);
        assertEquals("john123", found.getUserName());
    }

    @Test
    public void tesForCountToBeOneAfterDuplicateRegistering(){
        user.setUserName("isaacurban0");
        user.setPassword("1234");
        user.setFullName("Isaac Urban");
        userRepository.save(user);

        User user2 = new User();
        user2.setUserName("isaacurban0");
        user2.setPassword("4321");
        user2.setFullName("John Doe");
        userRepository.save(user2);
        assertEquals(1, userRepository.count());
    }

    @Test
    public void testToDeleteById() {
        user.setUserName("isaacurban0");
        user.setPassword("4321");
        user.setFullName("John Doe");
        userRepository.save(user);
        userRepository.deleteById(1);
        assertEquals(0, userRepository.count());
    }

    @Test
    public void testToFindByUserName() {
        user.setUserName("isaacurban0");
        user.setPassword("1234");
        user.setFullName("Isaac Urban");
        userRepository.save(user);
        User found = userRepository.findByUsername("isaacurban0");
        assertEquals("isaacurban0", found.getUserName());
        assertEquals(1, userRepository.count());

    }



}