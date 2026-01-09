package b2;

import java.util.Objects;
/* compiled from: WebMessageCompat.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final h[] f7529a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7530b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f7531c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7532d;

    public g(String str, h[] hVarArr) {
        this.f7530b = str;
        this.f7531c = null;
        this.f7529a = hVarArr;
        this.f7532d = 0;
    }

    private void a(int i10) {
        if (i10 == this.f7532d) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + d(this.f7532d) + " expected, but got " + d(i10));
    }

    private String d(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return "Unknown";
            }
            return "ArrayBuffer";
        }
        return "String";
    }

    public String b() {
        a(0);
        return this.f7530b;
    }

    public h[] c() {
        return this.f7529a;
    }

    public g(byte[] bArr, h[] hVarArr) {
        Objects.requireNonNull(bArr);
        this.f7531c = bArr;
        this.f7530b = null;
        this.f7529a = hVarArr;
        this.f7532d = 1;
    }
}
