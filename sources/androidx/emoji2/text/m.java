package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;
/* compiled from: MetadataRepo.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private final d1.b f5229a;

    /* renamed from: b  reason: collision with root package name */
    private final char[] f5230b;

    /* renamed from: c  reason: collision with root package name */
    private final a f5231c = new a(1024);

    /* renamed from: d  reason: collision with root package name */
    private final Typeface f5232d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MetadataRepo.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final SparseArray<a> f5233a;

        /* renamed from: b  reason: collision with root package name */
        private g f5234b;

        private a() {
            this(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(int i10) {
            SparseArray<a> sparseArray = this.f5233a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final g b() {
            return this.f5234b;
        }

        void c(g gVar, int i10, int i11) {
            a a10 = a(gVar.b(i10));
            if (a10 == null) {
                a10 = new a();
                this.f5233a.put(gVar.b(i10), a10);
            }
            if (i11 > i10) {
                a10.c(gVar, i10 + 1, i11);
            } else {
                a10.f5234b = gVar;
            }
        }

        a(int i10) {
            this.f5233a = new SparseArray<>(i10);
        }
    }

    private m(Typeface typeface, d1.b bVar) {
        this.f5232d = typeface;
        this.f5229a = bVar;
        this.f5230b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(d1.b bVar) {
        int k10 = bVar.k();
        for (int i10 = 0; i10 < k10; i10++) {
            g gVar = new g(this, i10);
            Character.toChars(gVar.f(), this.f5230b, i10 * 2);
            h(gVar);
        }
    }

    public static m b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            androidx.core.os.p.a("EmojiCompat.MetadataRepo.create");
            return new m(typeface, l.b(byteBuffer));
        } finally {
            androidx.core.os.p.b();
        }
    }

    public char[] c() {
        return this.f5230b;
    }

    public d1.b d() {
        return this.f5229a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f5229a.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a f() {
        return this.f5231c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Typeface g() {
        return this.f5232d;
    }

    void h(g gVar) {
        boolean z10;
        androidx.core.util.i.h(gVar, "emoji metadata cannot be null");
        if (gVar.c() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.b(z10, "invalid metadata codepoint length");
        this.f5231c.c(gVar, 0, gVar.c() - 1);
    }
}
