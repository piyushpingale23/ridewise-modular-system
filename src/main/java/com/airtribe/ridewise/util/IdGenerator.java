package com.airtribe.ridewise.util;

public final class IdGenerator {

    private static long counter = 1;

    private IdGenerator() {
    }

    public static long nextId() {
        return counter++;
    }
}