package io.tana.bootcamp.validator;

/**
 * The same profile validator you wrote in TypeScript in Week 2
 * and in Python in Week 3.
 */
public class ProfileValidator {

    /**
     * Returns the user's notifications setting.
     * Returns false when the settings or the notifications value is
     * missing, without causing an error.
     */
    public static boolean isNotified(User user) {
        if (user == null
                || user.getSettings() == null
                || user.getSettings().getNotifications() == null) {
            return false;
        }
        return user.getSettings().getNotifications();
    }
}
