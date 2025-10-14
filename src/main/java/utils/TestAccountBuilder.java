package utils;

import api.Account;
import java.util.UUID;

public class TestAccountBuilder {

    public static Account createRandomAccount() {
        String unique = UUID.randomUUID().toString().substring(0, 6);
        return new Account("user" + unique + "@mail.ru", "123456", "TestUser");
    }
}
