package com.moatazuniversity.moataz_university_backend;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Test{


        public static void main(String[] args) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            String hash = encoder.encode("123456");

            System.out.println("HASH: [" + hash + "]");
            System.out.println("LENGTH: " + hash.length());
        }

}
