package com.mudassir.framework.data;

import java.util.UUID;

/** Builds unique synthetic users so tests never collide when running in parallel. */
public final class UserFactory {

    private UserFactory() {
    }

    public static TestUser newUser() {
        String id = UUID.randomUUID().toString().substring(0, 8);
        return new TestUser(
                "QA",
                "Demo" + id,
                "1993-05-10",
                "Test Street",
                "42",
                "Austin",
                "TX",
                "US",
                "78701",
                "5551234567",
                "qa.demo." + id + "@example.com",
                "Toolshop#" + id + "!9qZ");
    }
}
