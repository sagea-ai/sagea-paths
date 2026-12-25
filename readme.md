# SAGEA Paths

This library provides an operating-system-independent implementation of Unix-style paths, similar to the NIO `UnixPath`
implementation.

## Usage

Gradle:

```groovy
dependencies {
    implementation 'com.sagea.syntactic-paths:syntactic-paths:0.26.0'
}
```

Java:

```java
Path foo = Paths.get("/a", "b").resolve("c");  // represents /a/b/c
Path bar = foo.relativize(Paths.get("/a"));    // represents b/c
```

## License

This repository is made available under the [Apache 2.0 License](http://www.apache.org/licenses/LICENSE-2.0).
