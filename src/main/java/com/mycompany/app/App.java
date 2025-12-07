package com.mycompany.app;

import com.mycompany.app.models.Encrypter;

/**
 * Hello world!
 *
 */
public class App {
  public static void main(String[] args) {
    Encrypter encrypter = new Encrypter("abcdefghijklmnopqrstuvwxyz", "password");
    String word = "hola";
    String encryptedWord = encrypter.encrypt(word);
    String decryptedWord = encrypter.decrypt(encryptedWord);
    System.out.println(encryptedWord);
    System.out.println(decryptedWord);
  }
}
