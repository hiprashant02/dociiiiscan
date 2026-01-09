package com.apm.insight.nativecrash;

import com.apm.insight.l.j;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
/* compiled from: Tombstone.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: i  reason: collision with root package name */
    private static final Pattern f9146i = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");

    /* renamed from: j  reason: collision with root package name */
    private static final Pattern f9147j = Pattern.compile("^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");

    /* renamed from: k  reason: collision with root package name */
    private static final Pattern f9148k = Pattern.compile("^Abort message: (.*)$");

    /* renamed from: l  reason: collision with root package name */
    private static final Pattern f9149l = Pattern.compile("^Crash message: (.*)$");

    /* renamed from: m  reason: collision with root package name */
    private static final Pattern f9150m = Pattern.compile("^    \\/(\\w*)\\/.*\\/(.*\\.so)\\s\\(BuildId: ([a-f0-9]*)\\)$");

    /* renamed from: a  reason: collision with root package name */
    private String f9151a;

    /* renamed from: b  reason: collision with root package name */
    private String f9152b;

    /* renamed from: c  reason: collision with root package name */
    private String f9153c;

    /* renamed from: d  reason: collision with root package name */
    private String f9154d;

    /* renamed from: e  reason: collision with root package name */
    private String f9155e;

    /* renamed from: f  reason: collision with root package name */
    private String f9156f;

    /* renamed from: g  reason: collision with root package name */
    private String f9157g;

    /* renamed from: h  reason: collision with root package name */
    private Map<String, String> f9158h = new HashMap();

    public c(File file) {
        c(j.b(file));
    }

    public final String a() {
        return this.f9157g;
    }

    public final Map<String, String> b() {
        return this.f9158h;
    }

    public final String c() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.f9155e;
        if (str != null) {
            sb2.append(str);
        }
        String str2 = this.f9156f;
        if (str2 != null) {
            sb2.append(str2);
        }
        String str3 = this.f9157g;
        if (str3 != null) {
            sb2.append(str3);
        }
        return sb2.toString();
    }

    public final void a(File file) {
        File b10 = j.b(file);
        if (b10.exists()) {
            b10.renameTo(new File(b10.getAbsoluteFile() + ".old"));
        }
        NativeImpl.a(file);
        c(j.b(file));
    }

    public final void b(File file) {
        c(j.b(file));
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0186, code lost:
        r12 = r3.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x018a, code lost:
        if (r12 == null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0192, code lost:
        if (r12.contains("BuildId:") == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0194, code lost:
        r12 = com.apm.insight.nativecrash.c.f9150m.matcher(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x019e, code lost:
        if (r12.find() == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a0, code lost:
        r0 = r12.group(1);
        r1 = r12.group(2);
        r12 = r12.group(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b2, code lost:
        if (r0.equals("data") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01b4, code lost:
        r11.f9158h.put(r1, r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(java.io.File r12) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.c.c(java.io.File):void");
    }
}
