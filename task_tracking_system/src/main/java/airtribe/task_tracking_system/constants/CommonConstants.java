package airtribe.task_tracking_system.constants;

public class CommonConstants {

    public static final class ROLES_NAMES {
        public static final String ADMIN = "ADMIN";
        public static final String USER = "USER";
    }

    public static final Boolean TRUE = true;
    public static final Boolean FALSE = false;

    public static final class STATUS_IDS {
        public static final Long CREATED = 1L;
        public static final Long ASSIGNED = 2L;
        public static final Long IN_PROGRESS = 3L;
        public static final Long COMPLETED = 4L;
        public static final Long OVERDUE = 5L;
    }
}
