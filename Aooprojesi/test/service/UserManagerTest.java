package service;

import model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserManagerTest {

    private UserManager manager;

    @BeforeEach
    public void setUp() {
        manager = new UserManager();
    }

    @Test
    public void testRegisterUser_success() {
        User user = new User("u001", "Test User", "test@mail.com", "1234", false);
        manager.registerUser(user);
        User loggedIn = manager.loginUser("test@mail.com", "1234");
        assertNotNull(loggedIn, "Kayıt sonrası kullanıcı giriş yapabilmeli");
        assertEquals("Test User", loggedIn.getName());
    }

    @Test
    public void testRegisterUser_duplicateEmail() {
        User user1 = new User("u001", "Ali", "ali@mail.com", "1234", false);
        User user2 = new User("u002", "Ali Clone", "ali@mail.com", "9999", false);
        manager.registerUser(user1);
        IllegalArgumentException assertThrows = assertThrows(IllegalArgumentException.class, () -> manager.registerUser(user2),
                "Aynı email ile ikinci kullanıcı kaydı engellenmeli");
    }

    @Test
    public void testLoginUser_wrongPassword() {
        User user = new User("u001", "Deneme", "deneme@mail.com", "pass", false);
        manager.registerUser(user);
        User result = manager.loginUser("deneme@mail.com", "wrongpass");
        assertNull(result, "Yanlış şifreyle giriş başarısız olmalı");
    }

    @Test
    public void testLoginUser_nonexistentEmail() {
        User result = manager.loginUser("yok@mail.com", "1234");
        assertNull(result, "Kayıtlı olmayan email giriş yapamamalı");
    }

    @Test
    public void testInitSampleUsers() {
        manager.initSampleUsers();
        assertNotNull(manager.loginUser("ali@mail.com", "1234"));
        assertNotNull(manager.loginUser("ayse@mail.com", "1234"));
        assertNotNull(manager.loginUser("admin@mail.com", "admin"));
    }
}
