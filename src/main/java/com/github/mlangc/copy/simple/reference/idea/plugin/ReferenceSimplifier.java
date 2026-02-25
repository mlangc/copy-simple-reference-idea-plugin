package com.github.mlangc.copy.simple.reference.idea.plugin;

import java.util.regex.Pattern;

final class ReferenceSimplifier {

    private ReferenceSimplifier() {
    }

    static String simplifyReferences(String copiedText, String packageName) {
        if (copiedText == null || copiedText.isEmpty() || packageName == null || packageName.isEmpty()) {
            return copiedText;
        }

        String packagePrefix = packageName + ".";
        return copiedText.replaceAll("(?m)^" + Pattern.quote(packagePrefix), "");
    }
}
