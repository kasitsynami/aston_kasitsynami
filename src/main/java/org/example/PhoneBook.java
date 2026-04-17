package org.example;

import java.util.*;

public class PhoneBook {

    Map<String, List<String>> data = new HashMap<>();

    public void add(String surname, String phone) {
        if (!data.containsKey(surname)) {
            data.put(surname, new ArrayList<>());
        }
        data.get(surname).add(phone);
    }

    public List<String> get(String surname) {
        if (data.containsKey(surname)) {
            return data.get(surname);
        } else {
            return new ArrayList<>();
        }
    }
}
