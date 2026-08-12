package com.clothing.store;

import java.util.Arrays;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        String str= "Java is programming language";
        removeSpacesAndAddPrePost(str);
    }

    private static void removeSpacesAndAddPrePost(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        List<Character> list = str.chars()
                .mapToObj(ch -> (char) ch)
                .filter(el -> el != ' ')
                .toList();

        list.forEach( c-> sb.append(c));

        sb.append("#");
        System.out.println("result::"+sb);


    }
}
