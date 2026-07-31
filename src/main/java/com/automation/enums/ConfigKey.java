package com.automation.enums;

public enum ConfigKey {

    BASE_URL("base.url"), ACCESS_TOKEN("access.token"), CONNECTION_TIMEOUT("connection.timeout"), READ_TIMEOUT("read"
                                                                                                               + ".timeout");

    private final String key;

    ConfigKey(String key) {
        this.key = key;
    }

    public String key() {
        return key;
    }
}
