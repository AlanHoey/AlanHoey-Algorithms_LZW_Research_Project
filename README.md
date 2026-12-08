# LZW compression in Java

A small Java implementation of LZW (Lempel-Ziv-Welch) compression and decompression for strings.

# How to run it

You need Java 21 and Maven installed.

1. Open the project in your IDE and run the `main` method in `src/main/java/lzw/LZW.java`.
2. Or run it from the terminal:
   ```
   mvn compile
   java -cp target/classes lzw.LZW
   ```

The demo compresses the text `ABABABA`. It prints the original text, the list of codes, and the text after decompressing it. The decompressed text should be the same as the original.

To run the tests, use `mvn test`.

# How to use it

```java
List<Integer> codes = LZW.compress("TOBEORNOTTOBEORTOBEORNOT");
String text = LZW.decompress(codes);
```

- `compress(String)` takes a string and returns a list of numbers (codes). It only accepts characters with a value from 0 to 255. Any other character throws an `IllegalArgumentException`.
- `decompress(List<Integer>)` takes a list of codes and returns the original string. If the list has a code that is not valid, it throws an `IllegalArgumentException`.


# Sources

https://rosettagit.org/tasks/lzw-compression/#java
https://www.geeksforgeeks.org/computer-networks/lzw-lempel-ziv-welch-compression-technique/
https://www.andrew.cmu.edu/user/mm6/95-771/Homeworks/LZW_Compression/Fall2025Homework5.pdf
https://www.youtube.com/watch?v=1KzUikIae6k
https://www.youtube.com/watch?v=QxZS0T_b4ow

# AI help

GitHub Copilot helped simplify the code and write the tests.
