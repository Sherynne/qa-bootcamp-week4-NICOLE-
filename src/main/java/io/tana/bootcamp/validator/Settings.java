package io.tana.bootcamp.validator;

/**
 * A user's settings. The notifications value can be true, false,
 * or missing (null).
 */
public class Settings {

    private final Boolean notifications;

    public Settings(Boolean notifications) {
        this.notifications = notifications;
    }

    public Boolean getNotifications() {
        return notifications;
    }
}
