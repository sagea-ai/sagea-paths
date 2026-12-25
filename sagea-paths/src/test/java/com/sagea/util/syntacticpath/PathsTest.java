/*
 * (c) Copyright 2016 SAGEA Labs (P) Ltd. All rights reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.sagea.util.syntacticpath;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public final class PathsTest {

    @Test
    public void test_singleElement() {
        assertThat(Paths.get("")).isEqualTo(new Path(""));
        assertThat(Paths.get("/")).isEqualTo(new Path("/"));
        assertThat(Paths.get("a")).isEqualTo(new Path("a"));
        assertThat(Paths.get("/a")).isEqualTo(new Path("/a"));
        assertThat(Paths.get("/a/")).isEqualTo(new Path("/a/"));
        assertThat(Paths.get("/a//b//c"))
                .isEqualTo(new Path("/a/b/c"))
                .isEqualTo(Paths.get("//a//b//c").normalize())
                .isEqualTo(Paths.get("/a/b/c"));
    }

    @Test
    public void test_singleElement_null() {
        assertThatThrownBy(() -> Paths.get((String) null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("path cannot be null");

        assertThatThrownBy(() -> new Path(null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("path cannot be null");
    }

    @Test
    public void test_singleElement_null_array() {
        String[] segments = null;
        assertThatThrownBy(() -> Paths.get(segments))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("segments cannot be null");
    }

    @Test
    public void test_multipleElements() {
        assertThat(Paths.get()).isEqualTo(new Path(""));
        assertThat(Paths.get("a", "")).isEqualTo(new Path("a"));
        assertThat(Paths.get("a", null)).isEqualTo(new Path("a"));
        assertThat(Paths.get("a", "", "b")).isEqualTo(new Path("a/b"));
        assertThat(Paths.get("a", null, "b")).isEqualTo(new Path("a/b"));
        assertThat(Paths.get("", "b")).isEqualTo(new Path("b"));
        assertThat(Paths.get("", "", "b")).isEqualTo(new Path("b"));
        assertThat(Paths.get("", "", "/b")).isEqualTo(new Path("/b"));
        assertThat(Paths.get("", "", "/", "b")).isEqualTo(new Path("/b"));
        assertThat(Paths.get("a", "b")).isEqualTo(new Path("a/b"));
        assertThat(Paths.get("a", "/")).isEqualTo(new Path("a/"));
        assertThat(Paths.get("/a", "b")).isEqualTo(new Path("/a/b"));
        assertThat(Paths.get("/a", "b", "c", "d")).isEqualTo(new Path("/a/b/c/d"));
        assertThat(Paths.get("/a", "/b", "/c", "/d", "/")).isEqualTo(new Path("/a/b/c/d/"));
        assertThat(Paths.get("/a", "/b", "//", "/c")).isEqualTo(new Path("/a/b/c"));
    }
}
