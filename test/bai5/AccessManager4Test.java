package bai5;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class AccessTest {
    private AccessManager manager;
    private User admin, moderator, user;

    @BeforeEach
    void setUp() {
        manager = new AccessManager();
        admin = new User(Role.ADMIN);
        moderator = new User(Role.MODERATOR);
        user = new User(Role.USER);
    }

    @AfterEach
    void tearDown() {
        admin = null;
        moderator = null;
        user = null;
    }

    @Test
    void testAdminPermissions() {
        assertTrue(manager.canPerformAction(admin, Action.DELETE_USER));
        assertTrue(manager.canPerformAction(admin, Action.LOCK_USER));
        assertTrue(manager.canPerformAction(admin, Action.VIEW_PROFILE));
    }

    @Test
    void testModeratorPermissions() {
        assertFalse(manager.canPerformAction(moderator, Action.DELETE_USER));
        assertTrue(manager.canPerformAction(moderator, Action.LOCK_USER));
        assertTrue(manager.canPerformAction(moderator, Action.VIEW_PROFILE));
    }

    @Test
    void testUserPermissions() {
        assertFalse(manager.canPerformAction(user, Action.DELETE_USER));
        assertFalse(manager.canPerformAction(user, Action.LOCK_USER));
        assertTrue(manager.canPerformAction(user, Action.VIEW_PROFILE));
    }
}