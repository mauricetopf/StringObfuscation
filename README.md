# StringObfuscation

Eine kleine Java-Bibliothek zum Obfusrieren von Strings über zwei Integer-Arrays (`d1`, `d2`) und zwei Keys (`k1`, `k2`).

## Einbinden

### Gradle (Kotlin DSL)

```kotlin
repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    implementation("com.github.jxstmaurice:StringObfuscation:1.0.0")
}
```

### Maven

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.github.jxstmaurice</groupId>
        <artifactId>StringObfuscation</artifactId>
        <version>1.0.0</version>
    </dependency>
</dependencies>
```

> Für JitPack: Repository auf GitHub hochladen und einen Git-Tag setzen (`git tag v1.0.0 && git push --tags`).

## Nutzung

```java
import dev.jxstmaurice.stringobfuscation.StringObfuscator;

public class Example {
    public static void main(String[] args) {
        StringObfuscator obfuscator = StringObfuscator.withKeys(187, 67);

        // Kodieren
        int[][] encoded = obfuscator.encode("https://example.com");
        int[] d1 = encoded[0];
        int[] d2 = encoded[1];

        // Dekodieren (gleiche Keys erforderlich!)
        String original = obfuscator.decode(d1, d2);
        System.out.println(original);
    }
}
```

**Wichtig:** Zum Dekodieren müssen dieselben Keys (`k1`, `k2`) verwendet werden wie beim Kodieren.

## Lokal installieren (ohne JitPack)

```bash
gradlew publishToMavenLocal
```

Danach in einem anderen Projekt:

```kotlin
repositories {
    mavenLocal()
}

dependencies {
    implementation("dev.jxstmaurice:StringObfuscation:1.0.0")
}
```
