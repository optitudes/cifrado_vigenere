package com.mycompany.app.models;

import com.mycompany.app.enums.TransformTypeEnum;

/**
 * Clase que implementa el cifrado y descifrado de texto utilizando el algoritmo
 * de Vigenère.
 * <p>
 * El cifrado de Vigenère es un método de cifrado por sustitución polialfabética
 * que utiliza
 * una clave para transformar el texto plano en texto cifrado y viceversa.
 * </p>
 *
 * @author optitudes optt.itudes@gmail.com
 * @version 1.0
 * @since 1.0
 */
public class Encrypter {

  /**
   * Alfabeto utilizado para el cifrado y descifrado.
   * Contiene todos los caracteres válidos que pueden ser transformados.
   */
  private String alphabet;

  /**
   * Clave utilizada para el cifrado y descifrado.
   * Se repite cíclicamente si es más corta que el texto a transformar.
   */
  private String key;

  /**
   * Constructor que inicializa el encriptador con un alfabeto y una clave
   * específicos.
   *
   * @param alphabet el alfabeto a utilizar para las operaciones de cifrado
   * @param key      la clave que se utilizará en el algoritmo de Vigenère
   */
  public Encrypter(String alphabet, String key) {
    // Asigna el alfabeto proporcionado al campo de instancia
    this.alphabet = alphabet;
    // Asigna la clave proporcionada al campo de instancia
    this.key = key;
  }

  /**
   * Cifra una palabra utilizando el algoritmo de Vigenère.
   *
   * @param word la palabra a cifrar
   * @return la palabra cifrada
   */
  public String encrypt(String word) {
    // Delega la operación de cifrado al método transform con el tipo ENCRYPT
    return this.transform(word, TransformTypeEnum.ENCRYPT);
  }

  /**
   * Descifra un texto cifrado utilizando el algoritmo de Vigenère.
   *
   * @param encrypted el texto cifrado a descifrar
   * @return el texto descifrado original
   */
  public String decrypt(String encrypted) {
    // Delega la operación de descifrado al método transform con el tipo DECRYPT
    return this.transform(encrypted, TransformTypeEnum.DECRYPT);
  }

  /**
   * Método privado que realiza la transformación (cifrado o descifrado) del texto.
   * <p>
   * Itera sobre cada carácter de la palabra, aplica el desplazamiento según la clave
   * y el tipo de transformación, manejando correctamente los límites del alfabeto.
   * </p>
   *
   * @param word la palabra a transformar
   * @param transformType el tipo de transformación (ENCRYPT o DECRYPT)
   * @return la palabra transformada
   */
  private String transform(String word, TransformTypeEnum transformType) {
    // Crea un StringBuilder para construir eficientemente la palabra transformada
    StringBuilder transformedWord = new StringBuilder();
    
    // Itera sobre cada carácter de la palabra de entrada
    for (int i = 0; i < word.length(); i++) {
      // Obtiene el carácter actual de la palabra
      char wordChar = word.charAt(i);
      
      // Busca la posición del carácter actual en el alfabeto
      int alphabetWordCharPosition = this.alphabet.indexOf(wordChar);
      
      // Verifica si el carácter se encuentra en el alfabeto
      boolean isInAlphabet = alphabetWordCharPosition != -1;
      
      // Si el carácter no está en el alfabeto, lo agrega sin modificar y continúa
      if (!isInAlphabet) {
        // Agrega el carácter original al resultado
        transformedWord.append(wordChar);
        // Salta a la siguiente iteración
        continue;
      }
      
      // Obtiene el carácter correspondiente de la clave usando módulo para repetición cíclica
      char passwordChar = this.key.charAt(i % this.key.length());
      
      // Obtiene la posición del carácter de la clave en el alfabeto
      int alphabetPasswordCharPosition = this.alphabet.indexOf(passwordChar);
      
      // Calcula la nueva posición según el tipo de transformación
      int newCharPosition = switch (transformType) {
        // Para cifrado: suma las posiciones
        case ENCRYPT -> alphabetWordCharPosition + alphabetPasswordCharPosition;
        // Para descifrado: resta las posiciones
        case DECRYPT -> alphabetWordCharPosition - alphabetPasswordCharPosition;
      };
      
      // Verifica si la nueva posición excede los límites del alfabeto
      boolean mustUpdateIndex = switch (transformType) {
        // Para cifrado: verifica si excede el límite superior
        case ENCRYPT -> newCharPosition >= this.alphabet.length();
        // Para descifrado: verifica si es menor que cero
        case DECRYPT -> newCharPosition < 0;
      };
      
      // Ajusta la posición si excede los límites del alfabeto
      if (mustUpdateIndex) {
        newCharPosition = switch (transformType) {
          // Para cifrado: aplica módulo para volver al inicio del alfabeto
          case ENCRYPT -> newCharPosition % this.alphabet.length();
          // Para descifrado: suma la longitud del alfabeto para obtener posición positiva
          case DECRYPT -> newCharPosition + this.alphabet.length();
        };
      }
      
      // Obtiene el carácter transformado del alfabeto
      char encryptedChar = this.alphabet.charAt(newCharPosition);
      
      // Agrega el carácter transformado al resultado
      transformedWord.append(encryptedChar);
    }
    
    // Convierte el StringBuilder a String y retorna el resultado
    return transformedWord.toString();
  }
}
