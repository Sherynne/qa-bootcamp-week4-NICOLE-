package io.tana.bootcamp.validator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class ProfileValidatorTest {

    private final User withNotifications = new User("Amina", new Settings(true));
    private final User withoutSettings = new User("Brian", null);
    private final User withoutNotifications = new User("Chebet", new Settings(null));
    private final User notificationsOff = new User("Dennis", new Settings(false));

    @Test
    void returnsTrueWhenNotificationsIsOn() {
        assertTrue(ProfileValidator.isNotified(withNotifications));
    }

    @Test
    void returnsFalseWhenThereAreNoSettings() {
        assertFalse(ProfileValidator.isNotified(withoutSettings));
    }

    @Test
    void returnsFalseWhenNotificationsIsMissing() {
        assertFalse(ProfileValidator.isNotified(withoutNotifications));
    }

    @Test
    void returnsFalseWhenNotificationsIsOff() {
        assertFalse(ProfileValidator.isNotified(notificationsOff));
    }

    @Test
    void labelIsOnWhenNotificationsIsTrue() {
        assertEquals("on", ProfileValidator.notificationLabel(withNotifications));
    }

    @Test
    void labelIsOffWhenNotificationsIsFalse() {
        assertEquals("off", ProfileValidator.notificationLabel(notificationsOff));
    }

    @Test
    void labelIsNotSetWhenThereAreNoSettings() {
        assertEquals("not set", ProfileValidator.notificationLabel(withoutSettings));
    }

    @Test
    void labelIsNotSetWhenNotificationsIsMissing() {
        assertEquals("not set", ProfileValidator.notificationLabel(withoutNotifications));
    }
}