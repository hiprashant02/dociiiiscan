package com.facebook.soloader;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: SoLoaderULErrorFactory.java */
/* loaded from: classes2.dex */
public class y {
    private static boolean a(String str) {
        Matcher matcher = Pattern.compile("\\P{ASCII}+").matcher(str);
        if (matcher.find()) {
            String group = matcher.group();
            l.g("SoLoader", "Library name is corrupted, contains non-ASCII characters " + group);
            return true;
        }
        return false;
    }

    public static x b(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        x xVar;
        if (unsatisfiedLinkError.getMessage() != null && unsatisfiedLinkError.getMessage().contains("ELF")) {
            l.a("SoLoader", "Corrupted lib file detected");
            xVar = new u(str, unsatisfiedLinkError.toString());
        } else if (a(str)) {
            l.a("SoLoader", "Corrupted lib name detected");
            xVar = new v(str, "corrupted lib name: " + unsatisfiedLinkError.toString());
        } else {
            xVar = new x(str, unsatisfiedLinkError.toString());
        }
        xVar.initCause(unsatisfiedLinkError);
        return xVar;
    }
}
