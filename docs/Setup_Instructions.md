# Setup Instructions

## Java Development Kit (JDK)
- **Version Used:** JDK 17
- **Download from:** https://www.oracle.com/java/technologies/downloads/

## Verification
Run the following commands to verify installation:
```bash
java -version
javac -version
```

## Running Hello World
1. Create a file `HelloWorld.java`
2. Add code:
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```
3. Compile: `javac HelloWorld.java`
4. Run: `java HelloWorld`
5. Output: `Hello, World!`

## Project Compilation
```bash
# From project root directory
javac -d bin src/com/airtribe/learntrack/**/*.java
java -cp bin com.airtribe.learntrack.Main
```