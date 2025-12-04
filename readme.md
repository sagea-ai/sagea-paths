<p align="right">
<a href="https://release.general.dmz.sagea.tech/sagea-ai/sagea-paths"><img src="https://img.shields.io/badge/Perform%20an-Release-success.svg" alt="Release"></a>
</p>

[![CircleCI Build Status](https://circleci.com/gh/sagea-ai/sagea-paths/tree/develop.svg)](https://circleci.com/gh/sagea-ai/sagea-paths)
[![Download](https://api.bintray.com/packages/sagea-ai/releases/sagea-paths/images/download.svg) ](https://bintray.com/sagea-ai/releases/sagea-paths/_latestVersion)

Syntactic Path Library
======================

This library provides an operating-system-independent implementation of Unix-style paths, similar to the NIO `UnixPath`
implementation.

Usage
-----

Simple Gradle setup:

    buildscript {
        repositories {
            jcenter()
        }
    }
    
    dependencies {
        compile 'com.sagea.syntactic-paths:syntactic-paths:0.6.0'
    }

In Java:

    Path foo = Paths.get("/a", "b").resolve("c");  // represents /a/b/c
    Path bar = foo.relativize(Paths.get("/a"));  // represents b/c

License
-------
This repository is made available under the [Apache 2.0 License](http://www.apache.org/licenses/LICENSE-2.0).
