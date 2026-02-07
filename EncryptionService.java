package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class EncryptionService {

    // Secret key for scrambling
    private static final int shift = 5;

    public String encrypt(String text) {
        return process(text, shift);
    }

    public String decrypt(String text) {
        return process(text, 26-shift);
    }

    private String process(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char character : text.toCharArray()) {
            
            if (Character.isLetter(character)) {
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                
                /*
                   1. Subtract the base from the character
                   2. Add the shift
                   3. Apply modulo 26 to stay within alphabet bounds
                   4. Add the base back to return to the correct ASCII range
                */
                char transformed = (char) ((character-base+shift)%26 + base);
                
                result.append(transformed);
            } else {
                result.append(character); 
            }
        }
        return result.toString();
    }
}


