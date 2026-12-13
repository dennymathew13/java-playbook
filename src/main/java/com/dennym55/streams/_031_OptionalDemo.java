package com.dennym55.streams;

import java.util.Optional;

public class _031_OptionalDemo {

    public static void main(String[] args) {

        Optional<String> name = Optional.of("Java");
        Optional<String> empty = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);

        // Check whether a value exists
        System.out.println(name.isPresent());
        System.out.println(empty.isEmpty());

        // Retrieve the value
        System.out.println(name.get());

        // Provide a default value
        System.out.println(empty.orElse("Unknown"));

        // Generate a default value when needed
        System.out.println(empty.orElseGet(() -> "Default"));

        // Execute only when a value exists
        name.ifPresent(System.out::println);

        // Transform the value
        System.out.println(name.map(String::toUpperCase));

        // Filter the value
        System.out.println(name.filter(s -> s.length() > 10));

        // Throw an exception if the value is missing
        System.out.println(name.orElseThrow());
    }
}