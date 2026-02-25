package com.github.mlangc.copy.simple.reference.idea.plugin;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ReferenceSimplifierTest {

    @Test
    void copyReferenceShouldRemovePackagePrefixFromTopLevelClassReference() {
        String simplified = ReferenceSimplifier.simplifyReferences("com.foo.Bar.baz", "com.foo");

        assertThat(simplified).isEqualTo("Bar.baz");
    }

    @Test
    void copyReferenceShouldRemovePackagePrefixFromNestedClassReference() {
        String simplified = ReferenceSimplifier.simplifyReferences("com.foo.Bar.Nested.Baz.baz", "com.foo");

        assertThat(simplified).isEqualTo("Bar.Nested.Baz.baz");
    }

    @Test
    void copyReferenceShouldSimplifyEachCopiedLineIndependently() {
        String simplified = ReferenceSimplifier.simplifyReferences("com.foo.Bar.one\ncom.foo.Bar.two", "com.foo");

        assertThat(simplified).isEqualTo("Bar.one\nBar.two");
    }

    @Test
    void copyReferenceShouldKeepReferenceWhenPackagePrefixDoesNotMatch() {
        String simplified = ReferenceSimplifier.simplifyReferences("org.other.Bar.baz", "com.foo");

        assertThat(simplified).isEqualTo("org.other.Bar.baz");
    }
}
