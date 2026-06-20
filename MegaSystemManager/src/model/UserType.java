package ordersystem.model;

public enum UserType {
    REGULAR(1),
    PREMIUM(2),
    GUEST(3);

    private final int code;

    UserType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static UserType fromCode(int code) {
        for (UserType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        return REGULAR;
    }
}