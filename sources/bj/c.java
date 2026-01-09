package bj;

import java.util.Locale;
/* compiled from: FileUtils.java */
/* loaded from: classes5.dex */
public class c {
    public static String a(String str) {
        int lastIndexOf;
        if (!g.b(str) || (lastIndexOf = str.lastIndexOf(".")) == -1) {
            return "";
        }
        return str.substring(lastIndexOf + 1).toLowerCase(Locale.US).trim();
    }

    public static String b(Long l10) {
        return c(l10, true);
    }

    public static String c(Long l10, boolean z10) {
        int i10;
        String str;
        String str2 = "";
        if (l10 == null || l10.longValue() < 0) {
            return "";
        }
        if (z10) {
            i10 = 1000;
        } else {
            i10 = 1024;
        }
        if (l10.longValue() < i10) {
            return l10 + " B";
        }
        double d10 = i10;
        int log = (int) (Math.log(l10.longValue()) / Math.log(d10));
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            str = "kMGTPE";
        } else {
            str = "KMGTPE";
        }
        sb2.append(str.charAt(log - 1));
        if (!z10) {
            str2 = "i";
        }
        sb2.append(str2);
        return String.format(Locale.US, "%.1f %sB", Double.valueOf(l10.longValue() / Math.pow(d10, log)), sb2.toString());
    }
}
