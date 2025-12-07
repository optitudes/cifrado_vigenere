# Cifrado Vigenère

Implementación completa del algoritmo de cifrado Vigenère en Java, un método de encriptación polialfabético que utiliza una clave para desplazar las letras del texto original. Esta implementación incluye tanto funcionalidades de **cifrado** como de **descifrado**.

## 📋 Tabla de Contenidos

- [¿Cómo funciona?](#cómo-funciona)
- [Características](#características)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Instalación](#instalación)
- [Uso](#uso)
- [Ejemplos Detallados](#ejemplos-detallados)
- [Seguridad](#seguridad)
- [Licencia](#licencia)

## ¿Cómo funciona?

El cifrado Vigenère utiliza un **alfabeto** y una **clave** para transformar el texto:

```java
alphabet = "abcdefghijklmnopqrstuvwxyz"
key = "password"
```

### Proceso de cifrado

1. **Se toma cada letra del texto** a cifrar y se busca su posición en el alfabeto
2. **Se toma la letra correspondiente de la clave** (de forma circular) y se busca su posición en el alfabeto
3. **Se suman ambas posiciones**: `posición_texto + posición_clave`
4. **El resultado es la posición de la letra cifrada** en el alfabeto
5. **Si la suma excede el tamaño del alfabeto**, se aplica módulo: `resultado % tamaño_alfabeto`
6. **Los caracteres que no están en el alfabeto** (espacios, números, puntuación) se mantienen sin cambios

### Proceso de descifrado

El descifrado sigue el mismo proceso pero **invirtiendo la operación**:

1. Se resta en lugar de sumar: `posición_texto - posición_clave`
2. Si el resultado es negativo, se ajusta sumando el tamaño del alfabeto
3. Los caracteres especiales se mantienen sin cambios

### Ejemplo de Cifrado

Cifrando la palabra `"hola"` con la clave `"pass"`:

| Texto | Posición texto | Clave | Posición clave | Suma | Módulo 26 | Letra cifrada |
|-------|----------------|-------|----------------|------|-----------|---------------|
| h     | 7              | p     | 15             | 22   | 22        | w             |
| o     | 14             | a     | 0              | 14   | 14        | o             |
| l     | 11             | s     | 18             | 29   | 3         | d             |
| a     | 0              | s     | 18             | 18   | 18        | s             |

**Resultado:** `"hola"` → `"wods"`

### Ejemplo de Descifrado

Descifrando `"wods"` con la clave `"pass"`:

| Texto | Posición texto | Clave | Posición clave | Resta | Ajuste | Letra descifrada |
|-------|----------------|-------|----------------|-------|--------|------------------|
| w     | 22             | p     | 15             | 7     | 7      | h                |
| o     | 14             | a     | 0              | 14    | 14     | o                |
| d     | 3              | s     | 18             | -15   | 11     | l                |
| s     | 18             | s     | 18             | 0     | 0      | a                |

**Resultado:** `"wods"` → `"hola"`

## ✨ Características

- ✅ **Cifrado y descifrado completo** mediante el algoritmo de Vigenère
- ✅ **Cifrado polialfabético** con clave reutilizable de forma circular
- ✅ **Preserva caracteres especiales**, espacios, números y símbolos
- ✅ **Manejo automático de desbordamiento** mediante operación módulo
- ✅ **Alfabeto configurable** para diferentes idiomas o conjuntos de caracteres
- ✅ **Código documentado** siguiendo estándares de Java 21 con Javadoc completo
- ✅ **Uso de enums** para tipos de transformación (ENCRYPT/DECRYPT)
- ✅ **Pattern Matching** con switch expressions de Java moderno

## 📁 Estructura del Proyecto

```
com.mycompany.app/
├── models/
│   └── Encrypter.java          # Clase principal de cifrado/descifrado
└── enums/
    └── TransformTypeEnum.java  # Enum para tipos de transformación
```

## 🚀 Instalación

1. Clona este repositorio:
```bash
git clone https://github.com/tu-usuario/vigenere-cipher.git
```

2. Asegúrate de tener Java 21 o superior instalado:
```bash
java --version
```

3. Compila el proyecto:
```bash
javac com/mycompany/app/models/Encrypter.java
```

## 💻 Uso

### Uso Básico

```java
// Crear una instancia del encriptador con alfabeto y clave
Encrypter encrypter = new Encrypter("abcdefghijklmnopqrstuvwxyz", "password");

// Cifrar un mensaje
String encrypted = encrypter.encrypt("mensaje secreto");
System.out.println("Cifrado: " + encrypted);

// Descifrar el mensaje
String decrypted = encrypter.decrypt(encrypted);
System.out.println("Descifrado: " + decrypted);
```

### Uso Avanzado

```java
// Alfabeto personalizado con números y símbolos
String customAlphabet = "abcdefghijklmnopqrstuvwxyz0123456789";
Encrypter advancedEncrypter = new Encrypter(customAlphabet, "clave123");

String message = "hola mundo 2024";
String encrypted = advancedEncrypter.encrypt(message);
String decrypted = advancedEncrypter.decrypt(encrypted);

System.out.println("Original: " + message);
System.out.println("Cifrado: " + encrypted);
System.out.println("Descifrado: " + decrypted);
```

## 📚 Ejemplos Detallados

### Ejemplo 1: Mensaje Simple

```java
Encrypter enc = new Encrypter("abcdefghijklmnopqrstuvwxyz", "llave");

String original = "ataque al amanecer";
String cifrado = enc.encrypt(original);     // "lvjogh tl tqtbgfgk"
String descifrado = enc.decrypt(cifrado);   // "ataque al amanecer"
```

### Ejemplo 2: Preservación de Caracteres Especiales

```java
Encrypter enc = new Encrypter("abcdefghijklmnopqrstuvwxyz", "secret");

String original = "Hola, ¿cómo estás? 123!";
String cifrado = enc.encrypt(original);
// Los espacios, signos de puntuación y números se mantienen intactos
```

### Ejemplo 3: Clave más Corta que el Texto

```java
Encrypter enc = new Encrypter("abcdefghijklmnopqrstuvwxyz", "abc");

// La clave "abc" se repite cíclicamente: a-b-c-a-b-c-a-b-c...
String original = "holamundo";
String cifrado = enc.encrypt(original);
```

## 🔐 Seguridad

### Fortalezas

- **Resistente al análisis de frecuencias simple**: A diferencia del cifrado César, el cifrado Vigenère utiliza múltiples alfabetos de sustitución
- **Clave reutilizable**: La misma instancia puede cifrar y descifrar múltiples mensajes

### Debilidades

- **No es criptográficamente seguro** para aplicaciones modernas
- La seguridad depende completamente de:
  - La **longitud de la clave**: claves cortas son vulnerables
  - La **aleatoriedad de la clave**: palabras comunes son débiles
  - El **secreto de la clave**: debe mantenerse privada
- Vulnerable al **ataque Kasiski** y al **índice de coincidencia**
- **No usar en producción**: Solo para fines educativos o históricos

### Recomendaciones

- ✅ Usa claves largas y aleatorias
- ✅ Evita palabras del diccionario como claves
- ✅ Mantén la clave en secreto
- ❌ **NO uses este cifrado para datos sensibles reales**
- ✅ Para aplicaciones modernas, usa AES, RSA u otros estándares actuales

## 📖 Referencias

- [Cifrado de Vigenère - Wikipedia](https://es.wikipedia.org/wiki/Cifrado_de_Vigen%C3%A8re)
- [Cryptanalysis of the Vigenère Cipher](https://en.wikipedia.org/wiki/Vigen%C3%A8re_cipher#Cryptanalysis)

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Consulta el archivo `LICENSE` para más detalles.

## 👥 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Haz fork del proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

---

**Nota**: Este proyecto es solo para fines educativos. El cifrado de Vigenère no debe utilizarse para proteger información sensible en aplicaciones modernas.
