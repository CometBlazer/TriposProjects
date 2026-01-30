package jh61b.utils;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.stream.Stream;

/**
 * Utility class for reflection operations used in CS 61B tests.
 * This is a minimal reimplementation of the Berkeley jh61b library's Reflection
 * class.
 */
public class Reflection {

    /**
     * Returns a stream of all declared fields in the given class.
     * 
     * @param c the class to inspect
     * @return a stream of Field objects
     */
    public static Stream<Field> getFields(Class<?> c) {
        return Arrays.stream(c.getDeclaredFields());
    }
}