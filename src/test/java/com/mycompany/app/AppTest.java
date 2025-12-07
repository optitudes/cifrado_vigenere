package com.mycompany.app;

import com.mycompany.app.models.Encrypter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de pruebas unitarias para el cifrado Vigenère.
 * <p>
 * Contiene 40 tests que validan diferentes escenarios de cifrado y descifrado,
 * incluyendo casos básicos, caracteres especiales, casos límite y validaciones
 * de simetría del algoritmo.
 * </p>
 *
 * @author MyCompany
 * @version 1.0
 */
@DisplayName("Tests del Algoritmo de Cifrado Vigenère")
public class AppTest {

  // Alfabeto estándar en minúsculas
  private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
  // Instancia del encriptador que se reutiliza en varios tests
  private Encrypter encrypter;

  /**
   * Configuración inicial antes de cada test.
   * Inicializa el encriptador con un alfabeto y clave estándar.
   */
  @BeforeEach
  void setUp() {
    encrypter = new Encrypter(ALPHABET, "password");
  }

  // ========== TESTS BÁSICOS DE CIFRADO ==========

  /**
   * Test 1: Verifica el cifrado básico de una palabra simple.
   */
  @Test
  @DisplayName("Test 1: Cifrado básico - 'codewars' → 'rovwsoiv'")
  void testBasicEncryption() {
    assertEquals("rovwsoiv", encrypter.encrypt("codewars"));
  }

  /**
   * Test 2: Verifica el descifrado básico de una palabra cifrada.
   */
  @Test
  @DisplayName("Test 2: Descifrado básico - 'rovwsoiv' → 'codewars'")
  void testBasicDecryption() {
    assertEquals("codewars", encrypter.decrypt("rovwsoiv"));
  }

  /**
   * Test 3: Cifrado de 'waffles' debe producir 'laxxhsj'.
   */
  @Test
  @DisplayName("Test 3: Cifrado de 'waffles' → 'laxxhsj'")
  void testWafflesEncryption() {
    assertEquals("laxxhsj", encrypter.encrypt("waffles"));
  }

  /**
   * Test 4: Descifrado de 'laxxhsj' debe producir 'waffles'.
   */
  @Test
  @DisplayName("Test 4: Descifrado de 'laxxhsj' → 'waffles'")
  void testWafflesDecryption() {
    assertEquals("waffles", encrypter.decrypt("laxxhsj"));
  }

  /**
   * Test 5: Cifrado de una sola letra 'h' con clave 'password'.
   */
  @Test
  @DisplayName("Test 5: Cifrado de letra simple 'h' → 'w'")
  void testSingleLetterEncryption() {
    assertEquals("w", encrypter.encrypt("h"));
  }

  /**
   * Test 6: Descifrado de una sola letra 'w' debe producir 'h'.
   */
  @Test
  @DisplayName("Test 6: Descifrado de letra simple 'w' → 'h'")
  void testSingleLetterDecryption() {
    assertEquals("h", encrypter.decrypt("w"));
  }

  // ========== TESTS DE SIMETRÍA ==========

  /**
   * Test 7: Verifica que cifrar y descifrar devuelve el texto original.
   */
  @Test
  @DisplayName("Test 7: Simetría - cifrar y descifrar 'hello'")
  void testEncryptDecryptSymmetry() {
    String original = "hello";
    String encrypted = encrypter.encrypt(original);
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals(original, decrypted);
  }

  /**
   * Test 8: Simetría con palabra más larga que la clave.
   */
  @Test
  @DisplayName("Test 8: Simetría con palabra larga 'thisisalongword'")
  void testSymmetryLongWord() {
    String original = "thisisalongword";
    String encrypted = encrypter.encrypt(original);
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals(original, decrypted);
  }

  /**
   * Test 9: Simetría con frase completa.
   */
  @Test
  @DisplayName("Test 9: Simetría con frase 'the quick brown fox'")
  void testSymmetryPhrase() {
    String original = "thequickbrownfox";
    String encrypted = encrypter.encrypt(original);
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals(original, decrypted);
  }

  /**
   * Test 10: Simetría con todas las letras del alfabeto.
   */
  @Test
  @DisplayName("Test 10: Simetría con todas las letras del alfabeto")
  void testSymmetryFullAlphabet() {
    String original = "abcdefghijklmnopqrstuvwxyz";
    String encrypted = encrypter.encrypt(original);
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals(original, decrypted);
  }

  // ========== TESTS CON DIFERENTES CLAVES ==========

  /**
   * Test 11: Cifrado con clave de una sola letra 'a'.
   */
  @Test
  @DisplayName("Test 11: Cifrado con clave 'a' (sin desplazamiento)")
  void testEncryptionWithKeyA() {
    Encrypter enc = new Encrypter(ALPHABET, "a");
    // Con clave 'a' (posición 0), no hay desplazamiento
    assertEquals("hello", enc.encrypt("hello"));
  }

  /**
   * Test 12: Cifrado con clave 'abc' (clave corta).
   */
  @Test
  @DisplayName("Test 12: Cifrado con clave corta 'abc'")
  void testEncryptionWithShortKey() {
    Encrypter enc = new Encrypter(ALPHABET, "abc");
    String encrypted = enc.encrypt("hello");
    String decrypted = enc.decrypt(encrypted);
    assertEquals("hello", decrypted);
  }

  /**
   * Test 13: Cifrado con clave muy larga.
   */
  @Test
  @DisplayName("Test 13: Cifrado con clave larga")
  void testEncryptionWithLongKey() {
    Encrypter enc = new Encrypter(ALPHABET, "thisisaverylongpasswordkey");
    String encrypted = enc.encrypt("test");
    String decrypted = enc.decrypt(encrypted);
    assertEquals("test", decrypted);
  }

  /**
   * Test 14: Cifrado con clave igual al alfabeto.
   */
  @Test
  @DisplayName("Test 14: Cifrado con clave igual al alfabeto")
  void testEncryptionWithAlphabetAsKey() {
    Encrypter enc = new Encrypter(ALPHABET, ALPHABET);
    String encrypted = enc.encrypt("hello");
    String decrypted = enc.decrypt(encrypted);
    assertEquals("hello", decrypted);
  }

  // ========== TESTS CON CARACTERES ESPECIALES ==========

  /**
   * Test 15: Los caracteres en mayúsculas no están en el alfabeto y se mantienen.
   */
  @Test
  @DisplayName("Test 15: Mayúsculas se preservan sin cambios")
  void testUppercasePreserved() {
    assertEquals("CODEWARS", encrypter.encrypt("CODEWARS"));
  }

  /**
   * Test 16: Los espacios se preservan en su posición original.
   */
  @Test
  @DisplayName("Test 16: Espacios se preservan")
  void testSpacesPreserved() {
    String original = "hello world";
    String encrypted = encrypter.encrypt(original);
    assertTrue(encrypted.contains(" "));
    assertEquals(original.indexOf(' '), encrypted.indexOf(' '));
  }

  /**
   * Test 17: Los números se preservan sin cambios.
   */
  @Test
  @DisplayName("Test 17: Números se preservan")
  void testNumbersPreserved() {
    String original = "test123";
    String encrypted = encrypter.encrypt(original);
    assertTrue(encrypted.contains("123"));
  }

  /**
   * Test 18: Los signos de puntuación se preservan.
   */
  @Test
  @DisplayName("Test 18: Puntuación se preserva")
  void testPunctuationPreserved() {
    String original = "hello, world!";
    String encrypted = encrypter.encrypt(original);
    assertTrue(encrypted.contains(","));
    assertTrue(encrypted.contains("!"));
  }

  /**
   * Test 19: Caracteres especiales múltiples se preservan.
   */
  @Test
  @DisplayName("Test 19: Múltiples caracteres especiales")
  void testMultipleSpecialCharacters() {
    String original = "a@b#c$d%";
    String encrypted = encrypter.encrypt(original);
    assertTrue(encrypted.contains("@"));
    assertTrue(encrypted.contains("#"));
    assertTrue(encrypted.contains("$"));
    assertTrue(encrypted.contains("%"));
  }

  /**
   * Test 20: Texto con solo caracteres especiales.
   */
  @Test
  @DisplayName("Test 20: Solo caracteres especiales")
  void testOnlySpecialCharacters() {
    String original = "!@#$%^&*()";
    assertEquals(original, encrypter.encrypt(original));
  }

  // ========== TESTS DE CASOS LÍMITE ==========

  /**
   * Test 21: Cifrado de cadena vacía debe devolver cadena vacía.
   */
  @Test
  @DisplayName("Test 21: Cadena vacía")
  void testEmptyString() {
    assertEquals("", encrypter.encrypt(""));
    assertEquals("", encrypter.decrypt(""));
  }

  /**
   * Test 22: Cifrado con palabra que genera desbordamiento del alfabeto.
   */
  @Test
  @DisplayName("Test 22: Desbordamiento del alfabeto (wrap around)")
  void testAlphabetWrapAround() {
    Encrypter enc = new Encrypter(ALPHABET, "zzz");
    String encrypted = enc.encrypt("abc");
    String decrypted = enc.decrypt(encrypted);
    assertEquals("abc", decrypted);
  }

  /**
   * Test 23: Última letra del alfabeto con desplazamiento.
   */
  @Test
  @DisplayName("Test 23: Última letra del alfabeto 'z'")
  void testLastLetterOfAlphabet() {
    Encrypter enc = new Encrypter(ALPHABET, "b");
    assertEquals("a", enc.encrypt("z")); // z + b = wrap to a
  }

  /**
   * Test 24: Primera letra del alfabeto 'a'.
   */
  @Test
  @DisplayName("Test 24: Primera letra del alfabeto 'a'")
  void testFirstLetterOfAlphabet() {
    Encrypter enc = new Encrypter(ALPHABET, "b");
    assertEquals("b", enc.encrypt("a")); // a + b = b
  }

  /**
   * Test 25: Palabra con todas las letras iguales.
   */
  @Test
  @DisplayName("Test 25: Palabra con letras repetidas 'aaaa'")
  void testRepeatedLetters() {
    String encrypted = encrypter.encrypt("aaaa");
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals("aaaa", decrypted);
  }

  // ========== TESTS DE FRASES COMPLETAS ==========

  /**
   * Test 26: Frase completa con espacios y puntuación.
   */
  @Test
  @DisplayName("Test 26: Frase completa con espacios")
  void testCompletePhrase() {
    String original = "the quick brown fox jumps over the lazy dog";
    String encrypted = encrypter.encrypt(original);
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals(original, decrypted);
  }

  /**
   * Test 27: Frase con múltiples palabras.
   */
  @Test
  @DisplayName("Test 27: Frase con múltiples palabras")
  void testMultipleWords() {
    String original = "hello world from java";
    String encrypted = encrypter.encrypt(original);
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals(original, decrypted);
  }

  /**
   * Test 28: Frase con números intercalados.
   */
  @Test
  @DisplayName("Test 28: Frase con números 'test 123 code'")
  void testPhraseWithNumbers() {
    String original = "test 123 code";
    String encrypted = encrypter.encrypt(original);
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals(original, decrypted);
  }

  // ========== TESTS DE PALABRAS ESPECÍFICAS ==========

  /**
   * Test 29: Cifrado de 'java'.
   */
  @Test
  @DisplayName("Test 29: Cifrado de 'java'")
  void testJavaWord() {
    String encrypted = encrypter.encrypt("java");
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals("java", decrypted);
  }

  /**
   * Test 30: Cifrado de 'vigenere'.
   */
  @Test
  @DisplayName("Test 30: Cifrado de 'vigenere'")
  void testVigenereWord() {
    String encrypted = encrypter.encrypt("vigenere");
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals("vigenere", decrypted);
  }

  /**
   * Test 31: Cifrado de 'algorithm'.
   */
  @Test
  @DisplayName("Test 31: Cifrado de 'algorithm'")
  void testAlgorithmWord() {
    String encrypted = encrypter.encrypt("algorithm");
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals("algorithm", decrypted);
  }

  /**
   * Test 32: Cifrado de 'encryption'.
   */
  @Test
  @DisplayName("Test 32: Cifrado de 'encryption'")
  void testEncryptionWord() {
    String encrypted = encrypter.encrypt("encryption");
    String decrypted = encrypter.decrypt(encrypted);
    assertEquals("encryption", decrypted);
  }

  // ========== TESTS CON DIFERENTES ALFABETOS ==========

  /**
   * Test 33: Alfabeto con números incluidos.
   */
  @Test
  @DisplayName("Test 33: Alfabeto con números")
  void testAlphabetWithNumbers() {
    String alphaNum = "abcdefghijklmnopqrstuvwxyz0123456789";
    Encrypter enc = new Encrypter(alphaNum, "key123");
    String encrypted = enc.encrypt("test123");
    String decrypted = enc.decrypt(encrypted);
    assertEquals("test123", decrypted);
  }

  /**
   * Test 34: Alfabeto reducido (solo vocales).
   */
  @Test
  @DisplayName("Test 34: Alfabeto reducido (vocales)")
  void testReducedAlphabet() {
    Encrypter enc = new Encrypter("aeiou", "ae");
    String encrypted = enc.encrypt("aeiou");
    String decrypted = enc.decrypt(encrypted);
    assertEquals("aeiou", decrypted);
  }

  // ========== TESTS DE LONGITUD DE CLAVE VS TEXTO ==========

  /**
   * Test 35: Clave más larga que el texto.
   */
  @Test
  @DisplayName("Test 35: Clave más larga que el texto")
  void testKeyLongerThanText() {
    Encrypter enc = new Encrypter(ALPHABET, "verylongpasswordkey");
    String encrypted = enc.encrypt("hi");
    String decrypted = enc.decrypt(encrypted);
    assertEquals("hi", decrypted);
  }

  /**
   * Test 36: Texto mucho más largo que la clave (repetición cíclica).
   */
  @Test
  @DisplayName("Test 36: Texto largo con clave corta (ciclo)")
  void testTextMuchLongerThanKey() {
    Encrypter enc = new Encrypter(ALPHABET, "key");
    String original = "thisisaverylongtextthatshouldtestthekeyrepetition";
    String encrypted = enc.encrypt(original);
    String decrypted = enc.decrypt(encrypted);
    assertEquals(original, decrypted);
  }

  /**
   * Test 37: Clave y texto de igual longitud.
   */
  @Test
  @DisplayName("Test 37: Clave y texto de igual longitud")
  void testKeySameLengthAsText() {
    Encrypter enc = new Encrypter(ALPHABET, "testkey");
    String original = "message";
    String encrypted = enc.encrypt(original);
    String decrypted = enc.decrypt(encrypted);
    assertEquals(original, decrypted);
  }

  // ========== TESTS DE VALIDACIÓN DE RESULTADOS ==========

  /**
   * Test 38: Verifica que el cifrado cambia el texto original.
   */
  @Test
  @DisplayName("Test 38: Cifrado modifica el texto")
  void testEncryptionChangesText() {
    String original = "hello";
    String encrypted = encrypter.encrypt(original);
    assertNotEquals(original, encrypted);
  }

  /**
   * Test 39: Verifica que cifrar dos veces no devuelve el original.
   */
  @Test
  @DisplayName("Test 39: Doble cifrado no devuelve original")
  void testDoubleEncryption() {
    String original = "test";
    String encrypted = encrypter.encrypt(original);
    String doubleEncrypted = encrypter.encrypt(encrypted);
    assertNotEquals(original, doubleEncrypted);
  }

  /**
   * Test 40: Verifica que descifrar sin cifrar previo da resultado diferente.
   */
  @Test
  @DisplayName("Test 40: Descifrado directo sin cifrado previo")
  void testDecryptionWithoutEncryption() {
    String text = "plaintext";
    String decrypted = encrypter.decrypt(text);
    // Descifrar texto plano produce algo diferente
    assertNotEquals(text, decrypted);
    // Pero cifrar ese resultado devuelve el texto original
    assertEquals(text, encrypter.encrypt(decrypted));
  }
}
