package org.apache.commons.io;

import java.io.File;
import java.util.regex.Pattern;
/* compiled from: FilenameUtils.java */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f49701a = new String[0];

    /* renamed from: b  reason: collision with root package name */
    public static final String f49702b = Character.toString('.');

    /* renamed from: c  reason: collision with root package name */
    private static final char f49703c = File.separatorChar;

    /* renamed from: d  reason: collision with root package name */
    private static final char f49704d;

    /* renamed from: e  reason: collision with root package name */
    private static final Pattern f49705e;

    /* renamed from: f  reason: collision with root package name */
    private static final Pattern f49706f;

    static {
        if (e()) {
            f49704d = '/';
        } else {
            f49704d = '\\';
        }
        f49705e = Pattern.compile("^(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})$");
        f49706f = Pattern.compile("^[a-zA-Z0-9][a-zA-Z0-9-]*$");
    }

    private static int a(String str) {
        int lastIndexOf = str.lastIndexOf(f49703c);
        int lastIndexOf2 = str.lastIndexOf(f49704d);
        if (lastIndexOf == -1) {
            if (lastIndexOf2 == -1) {
                return 0;
            }
            return lastIndexOf2 + 1;
        } else if (lastIndexOf2 == -1) {
            return lastIndexOf + 1;
        } else {
            return Math.max(lastIndexOf, lastIndexOf2) + 1;
        }
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        int c10 = c(str);
        if (c10 == -1) {
            return "";
        }
        return str.substring(c10 + 1);
    }

    public static int c(String str) {
        if (str == null) {
            return -1;
        }
        if (e() && str.indexOf(58, a(str)) != -1) {
            throw new IllegalArgumentException("NTFS ADS separator (':') in file name is forbidden.");
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (d(str) > lastIndexOf) {
            return -1;
        }
        return lastIndexOf;
    }

    public static int d(String str) {
        if (str == null) {
            return -1;
        }
        return Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e() {
        if (f49703c == '\\') {
            return true;
        }
        return false;
    }
}
