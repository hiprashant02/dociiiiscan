package okio;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Arrays;
/* compiled from: Segment.kt */
/* loaded from: classes5.dex */
public final class y {

    /* renamed from: h  reason: collision with root package name */
    public static final a f49655h = new a(null);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f49656a;

    /* renamed from: b  reason: collision with root package name */
    public int f49657b;

    /* renamed from: c  reason: collision with root package name */
    public int f49658c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f49659d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f49660e;

    /* renamed from: f  reason: collision with root package name */
    public y f49661f;

    /* renamed from: g  reason: collision with root package name */
    public y f49662g;

    /* compiled from: Segment.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public y() {
        this.f49656a = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        this.f49660e = true;
        this.f49659d = false;
    }

    public final void a() {
        boolean z10;
        y yVar = this.f49662g;
        int i10 = 0;
        if (yVar != this) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            kotlin.jvm.internal.r.d(yVar);
            if (!yVar.f49660e) {
                return;
            }
            int i11 = this.f49658c - this.f49657b;
            y yVar2 = this.f49662g;
            kotlin.jvm.internal.r.d(yVar2);
            int i12 = 8192 - yVar2.f49658c;
            y yVar3 = this.f49662g;
            kotlin.jvm.internal.r.d(yVar3);
            if (!yVar3.f49659d) {
                y yVar4 = this.f49662g;
                kotlin.jvm.internal.r.d(yVar4);
                i10 = yVar4.f49657b;
            }
            if (i11 > i12 + i10) {
                return;
            }
            y yVar5 = this.f49662g;
            kotlin.jvm.internal.r.d(yVar5);
            g(yVar5, i11);
            b();
            z.b(this);
            return;
        }
        throw new IllegalStateException("cannot compact".toString());
    }

    public final y b() {
        y yVar = this.f49661f;
        if (yVar == this) {
            yVar = null;
        }
        y yVar2 = this.f49662g;
        kotlin.jvm.internal.r.d(yVar2);
        yVar2.f49661f = this.f49661f;
        y yVar3 = this.f49661f;
        kotlin.jvm.internal.r.d(yVar3);
        yVar3.f49662g = this.f49662g;
        this.f49661f = null;
        this.f49662g = null;
        return yVar;
    }

    public final y c(y segment) {
        kotlin.jvm.internal.r.g(segment, "segment");
        segment.f49662g = this;
        segment.f49661f = this.f49661f;
        y yVar = this.f49661f;
        kotlin.jvm.internal.r.d(yVar);
        yVar.f49662g = segment;
        this.f49661f = segment;
        return segment;
    }

    public final y d() {
        this.f49659d = true;
        return new y(this.f49656a, this.f49657b, this.f49658c, true, false);
    }

    public final y e(int i10) {
        boolean z10;
        y c10;
        if (i10 > 0 && i10 <= this.f49658c - this.f49657b) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 >= 1024) {
                c10 = d();
            } else {
                c10 = z.c();
                byte[] bArr = this.f49656a;
                byte[] bArr2 = c10.f49656a;
                int i11 = this.f49657b;
                yj.l.f(bArr, bArr2, 0, i11, i11 + i10, 2, null);
            }
            c10.f49658c = c10.f49657b + i10;
            this.f49657b += i10;
            y yVar = this.f49662g;
            kotlin.jvm.internal.r.d(yVar);
            yVar.c(c10);
            return c10;
        }
        throw new IllegalArgumentException("byteCount out of range".toString());
    }

    public final y f() {
        byte[] bArr = this.f49656a;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, size)");
        return new y(copyOf, this.f49657b, this.f49658c, false, true);
    }

    public final void g(y sink, int i10) {
        kotlin.jvm.internal.r.g(sink, "sink");
        if (sink.f49660e) {
            int i11 = sink.f49658c;
            if (i11 + i10 > 8192) {
                if (!sink.f49659d) {
                    int i12 = sink.f49657b;
                    if ((i11 + i10) - i12 <= 8192) {
                        byte[] bArr = sink.f49656a;
                        yj.l.f(bArr, bArr, 0, i12, i11, 2, null);
                        sink.f49658c -= sink.f49657b;
                        sink.f49657b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            byte[] bArr2 = this.f49656a;
            byte[] bArr3 = sink.f49656a;
            int i13 = sink.f49658c;
            int i14 = this.f49657b;
            yj.l.d(bArr2, bArr3, i13, i14, i14 + i10);
            sink.f49658c += i10;
            this.f49657b += i10;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }

    public y(byte[] data, int i10, int i11, boolean z10, boolean z11) {
        kotlin.jvm.internal.r.g(data, "data");
        this.f49656a = data;
        this.f49657b = i10;
        this.f49658c = i11;
        this.f49659d = z10;
        this.f49660e = z11;
    }
}
