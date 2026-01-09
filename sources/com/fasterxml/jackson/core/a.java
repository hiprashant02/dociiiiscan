package com.fasterxml.jackson.core;

import java.io.Serializable;
import java.util.Arrays;
/* compiled from: Base64Variant.java */
/* loaded from: classes2.dex */
public final class a implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final transient int[] f16092a;

    /* renamed from: b  reason: collision with root package name */
    private final transient char[] f16093b;

    /* renamed from: c  reason: collision with root package name */
    private final transient byte[] f16094c;

    /* renamed from: d  reason: collision with root package name */
    protected final String f16095d;

    /* renamed from: e  reason: collision with root package name */
    protected final transient boolean f16096e;

    /* renamed from: f  reason: collision with root package name */
    protected final transient char f16097f;

    /* renamed from: g  reason: collision with root package name */
    protected final transient int f16098g;

    public a(String str, String str2, boolean z10, char c10, int i10) {
        int[] iArr = new int[128];
        this.f16092a = iArr;
        char[] cArr = new char[64];
        this.f16093b = cArr;
        this.f16094c = new byte[64];
        this.f16095d = str;
        this.f16096e = z10;
        this.f16097f = c10;
        this.f16098g = i10;
        int length = str2.length();
        if (length == 64) {
            str2.getChars(0, length, cArr, 0);
            Arrays.fill(iArr, -1);
            for (int i11 = 0; i11 < length; i11++) {
                char c11 = this.f16093b[i11];
                this.f16094c[i11] = (byte) c11;
                this.f16092a[c11] = i11;
            }
            if (z10) {
                this.f16092a[c10] = -2;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + length + ")");
    }

    protected void a() {
        throw new IllegalArgumentException("Unexpected end-of-String in base64 content");
    }

    protected void b(char c10, int i10, String str) {
        String str2;
        if (c10 <= ' ') {
            str2 = "Illegal white space character (code 0x" + Integer.toHexString(c10) + ") as character #" + (i10 + 1) + " of 4-char base64 unit: can only used between units";
        } else if (h(c10)) {
            str2 = "Unexpected padding character ('" + f() + "') as character #" + (i10 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (Character.isDefined(c10) && !Character.isISOControl(c10)) {
            str2 = "Illegal character '" + c10 + "' (code 0x" + Integer.toHexString(c10) + ") in base64 content";
        } else {
            str2 = "Illegal character (code 0x" + Integer.toHexString(c10) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        throw new IllegalArgumentException(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        if (r4 >= 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        b(r2, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
        if (r3 < r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
        a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        r2 = r3 + 1;
        r3 = r11.charAt(r3);
        r6 = d(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
        if (r6 >= 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
        b(r3, 1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        r3 = (r4 << 6) | r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
        if (r2 < r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
        if (g() != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
        r12.c(r3 >> 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
        a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
        r4 = r2 + 1;
        r2 = r11.charAt(r2);
        r6 = d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
        if (r6 >= 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
        if (r6 == (-2)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
        b(r2, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
        if (r4 < r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
        a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
        r2 = r4 + 1;
        r4 = r11.charAt(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
        if (h(r4) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006f, code lost:
        b(r4, 3, "expected padding character '" + f() + "'");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008c, code lost:
        r12.c(r3 >> 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0093, code lost:
        r2 = (r3 << 6) | r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
        if (r4 < r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009c, code lost:
        if (g() != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009e, code lost:
        r12.f(r2 >> 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a4, code lost:
        a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a7, code lost:
        r3 = r4 + 1;
        r4 = r11.charAt(r4);
        r6 = d(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b1, code lost:
        if (r6 >= 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b3, code lost:
        if (r6 == (-2)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b5, code lost:
        b(r4, 3, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b8, code lost:
        r12.f(r2 >> 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00be, code lost:
        r12.d((r2 << 6) | r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ca, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
        r4 = d(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(java.lang.String r11, n9.b r12) {
        /*
            r10 = this;
            int r0 = r11.length()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto Lca
        L8:
            int r3 = r2 + 1
            char r2 = r11.charAt(r2)
            if (r3 < r0) goto L12
            goto Lca
        L12:
            r4 = 32
            if (r2 <= r4) goto Lc7
            int r4 = r10.d(r2)
            r5 = 0
            if (r4 >= 0) goto L20
            r10.b(r2, r1, r5)
        L20:
            if (r3 < r0) goto L25
            r10.a()
        L25:
            int r2 = r3 + 1
            char r3 = r11.charAt(r3)
            int r6 = r10.d(r3)
            if (r6 >= 0) goto L35
            r7 = 1
            r10.b(r3, r7, r5)
        L35:
            int r3 = r4 << 6
            r3 = r3 | r6
            if (r2 < r0) goto L4a
            boolean r4 = r10.g()
            if (r4 != 0) goto L47
            int r11 = r3 >> 4
            r12.c(r11)
            goto Lca
        L47:
            r10.a()
        L4a:
            int r4 = r2 + 1
            char r2 = r11.charAt(r2)
            int r6 = r10.d(r2)
            r7 = 3
            r8 = -2
            r9 = 2
            if (r6 >= 0) goto L93
            if (r6 == r8) goto L5e
            r10.b(r2, r9, r5)
        L5e:
            if (r4 < r0) goto L63
            r10.a()
        L63:
            int r2 = r4 + 1
            char r4 = r11.charAt(r4)
            boolean r5 = r10.h(r4)
            if (r5 != 0) goto L8c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "expected padding character '"
            r5.append(r6)
            char r6 = r10.f()
            r5.append(r6)
            java.lang.String r6 = "'"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r10.b(r4, r7, r5)
        L8c:
            int r3 = r3 >> 4
            r12.c(r3)
            goto L6
        L93:
            int r2 = r3 << 6
            r2 = r2 | r6
            if (r4 < r0) goto La7
            boolean r3 = r10.g()
            if (r3 != 0) goto La4
            int r11 = r2 >> 2
            r12.f(r11)
            goto Lca
        La4:
            r10.a()
        La7:
            int r3 = r4 + 1
            char r4 = r11.charAt(r4)
            int r6 = r10.d(r4)
            if (r6 >= 0) goto Lbe
            if (r6 == r8) goto Lb8
            r10.b(r4, r7, r5)
        Lb8:
            int r2 = r2 >> 2
            r12.f(r2)
            goto Lc4
        Lbe:
            int r2 = r2 << 6
            r2 = r2 | r6
            r12.d(r2)
        Lc4:
            r2 = r3
            goto L6
        Lc7:
            r2 = r3
            goto L8
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.a.c(java.lang.String, n9.b):void");
    }

    public int d(char c10) {
        if (c10 <= 127) {
            return this.f16092a[c10];
        }
        return -1;
    }

    public int e(int i10) {
        if (i10 <= 127) {
            return this.f16092a[i10];
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return false;
    }

    public char f() {
        return this.f16097f;
    }

    public boolean g() {
        return this.f16096e;
    }

    public boolean h(char c10) {
        if (c10 == this.f16097f) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f16095d.hashCode();
    }

    public boolean i(int i10) {
        if (i10 == this.f16097f) {
            return true;
        }
        return false;
    }

    public String toString() {
        return this.f16095d;
    }

    public a(a aVar, String str, int i10) {
        this(aVar, str, aVar.f16096e, aVar.f16097f, i10);
    }

    public a(a aVar, String str, boolean z10, char c10, int i10) {
        int[] iArr = new int[128];
        this.f16092a = iArr;
        char[] cArr = new char[64];
        this.f16093b = cArr;
        byte[] bArr = new byte[64];
        this.f16094c = bArr;
        this.f16095d = str;
        byte[] bArr2 = aVar.f16094c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = aVar.f16093b;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = aVar.f16092a;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.f16096e = z10;
        this.f16097f = c10;
        this.f16098g = i10;
    }
}
