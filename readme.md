# SAGEA Paths

This library provides an operating-system-independent implementation of Unix-style paths, similar to the NIO `UnixPath`
implementation.

## Usage

Gradle:

```groovy
dependencies {
    implementation 'com.sagea:sagea-paths:0.26.0'
}
```

Java:

```java
Path foo = Paths.get("/a", "b").resolve("c");  // represents /a/b/c
Path bar = foo.relativize(Paths.get("/a"));    // represents b/c
```

## Build

Use JDK 17 or later (with `javac`). Set `JAVA_HOME` to that JDK if it is not the default.

```bash
./gradlew build
./gradlew publish
```

The build creates the main jar, sources jar and javadoc jar under `sagea-paths/build/libs`.
`./gradlew publish` writes the Maven artifacts to `sagea-paths/build/repo`.

## License

This repository is made available under the [Apache 2.0 License](http://www.apache.org/licenses/LICENSE-2.0).
