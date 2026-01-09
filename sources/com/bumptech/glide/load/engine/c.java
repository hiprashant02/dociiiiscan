package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.f;
import g3.o;
import java.io.File;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DataCacheGenerator.java */
/* loaded from: classes.dex */
public class c implements f, d.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final List<b3.b> f9643a;

    /* renamed from: b  reason: collision with root package name */
    private final g<?> f9644b;

    /* renamed from: c  reason: collision with root package name */
    private final f.a f9645c;

    /* renamed from: d  reason: collision with root package name */
    private int f9646d;

    /* renamed from: e  reason: collision with root package name */
    private b3.b f9647e;

    /* renamed from: f  reason: collision with root package name */
    private List<g3.o<File, ?>> f9648f;

    /* renamed from: g  reason: collision with root package name */
    private int f9649g;

    /* renamed from: h  reason: collision with root package name */
    private volatile o.a<?> f9650h;

    /* renamed from: i  reason: collision with root package name */
    private File f9651i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean b() {
        if (this.f9649g < this.f9648f.size()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (b() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        r0 = r7.f9648f;
        r3 = r7.f9649g;
        r7.f9649g = r3 + 1;
        r7.f9650h = r0.get(r3).a(r7.f9651i, r7.f9644b.t(), r7.f9644b.f(), r7.f9644b.k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
        if (r7.f9650h == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
        if (r7.f9644b.u(r7.f9650h.f42805c.a()) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
        r7.f9650h.f42805c.e(r7.f9644b.l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
        r7.f9650h = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
        if (r1 != false) goto L30;
     */
    @Override // com.bumptech.glide.load.engine.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a() {
        /*
            r7 = this;
            java.lang.String r0 = "DataCacheGenerator.startNext"
            u3.b.a(r0)
        L5:
            java.util.List<g3.o<java.io.File, ?>> r0 = r7.f9648f     // Catch: java.lang.Throwable -> Lae
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L6c
            boolean r0 = r7.b()     // Catch: java.lang.Throwable -> Lae
            if (r0 != 0) goto L12
            goto L6c
        L12:
            r0 = 0
            r7.f9650h = r0     // Catch: java.lang.Throwable -> Lae
        L15:
            if (r1 != 0) goto L68
            boolean r0 = r7.b()     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L68
            java.util.List<g3.o<java.io.File, ?>> r0 = r7.f9648f     // Catch: java.lang.Throwable -> Lae
            int r3 = r7.f9649g     // Catch: java.lang.Throwable -> Lae
            int r4 = r3 + 1
            r7.f9649g = r4     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> Lae
            g3.o r0 = (g3.o) r0     // Catch: java.lang.Throwable -> Lae
            java.io.File r3 = r7.f9651i     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.g<?> r4 = r7.f9644b     // Catch: java.lang.Throwable -> Lae
            int r4 = r4.t()     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.g<?> r5 = r7.f9644b     // Catch: java.lang.Throwable -> Lae
            int r5 = r5.f()     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.g<?> r6 = r7.f9644b     // Catch: java.lang.Throwable -> Lae
            b3.d r6 = r6.k()     // Catch: java.lang.Throwable -> Lae
            g3.o$a r0 = r0.a(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lae
            r7.f9650h = r0     // Catch: java.lang.Throwable -> Lae
            g3.o$a<?> r0 = r7.f9650h     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L15
            com.bumptech.glide.load.engine.g<?> r0 = r7.f9644b     // Catch: java.lang.Throwable -> Lae
            g3.o$a<?> r3 = r7.f9650h     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.data.d<Data> r3 = r3.f42805c     // Catch: java.lang.Throwable -> Lae
            java.lang.Class r3 = r3.a()     // Catch: java.lang.Throwable -> Lae
            boolean r0 = r0.u(r3)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L15
            g3.o$a<?> r0 = r7.f9650h     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.data.d<Data> r0 = r0.f42805c     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.g<?> r1 = r7.f9644b     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.Priority r1 = r1.l()     // Catch: java.lang.Throwable -> Lae
            r0.e(r1, r7)     // Catch: java.lang.Throwable -> Lae
            r1 = r2
            goto L15
        L68:
            u3.b.e()
            return r1
        L6c:
            int r0 = r7.f9646d     // Catch: java.lang.Throwable -> Lae
            int r0 = r0 + r2
            r7.f9646d = r0     // Catch: java.lang.Throwable -> Lae
            java.util.List<b3.b> r2 = r7.f9643a     // Catch: java.lang.Throwable -> Lae
            int r2 = r2.size()     // Catch: java.lang.Throwable -> Lae
            if (r0 < r2) goto L7d
            u3.b.e()
            return r1
        L7d:
            java.util.List<b3.b> r0 = r7.f9643a     // Catch: java.lang.Throwable -> Lae
            int r2 = r7.f9646d     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> Lae
            b3.b r0 = (b3.b) r0     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.d r2 = new com.bumptech.glide.load.engine.d     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.g<?> r3 = r7.f9644b     // Catch: java.lang.Throwable -> Lae
            b3.b r3 = r3.p()     // Catch: java.lang.Throwable -> Lae
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.g<?> r3 = r7.f9644b     // Catch: java.lang.Throwable -> Lae
            e3.a r3 = r3.d()     // Catch: java.lang.Throwable -> Lae
            java.io.File r2 = r3.a(r2)     // Catch: java.lang.Throwable -> Lae
            r7.f9651i = r2     // Catch: java.lang.Throwable -> Lae
            if (r2 == 0) goto L5
            r7.f9647e = r0     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.g<?> r0 = r7.f9644b     // Catch: java.lang.Throwable -> Lae
            java.util.List r0 = r0.j(r2)     // Catch: java.lang.Throwable -> Lae
            r7.f9648f = r0     // Catch: java.lang.Throwable -> Lae
            r7.f9649g = r1     // Catch: java.lang.Throwable -> Lae
            goto L5
        Lae:
            r0 = move-exception
            u3.b.e()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.c.a():boolean");
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f9645c.c(this.f9647e, exc, this.f9650h.f42805c, DataSource.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        o.a<?> aVar = this.f9650h;
        if (aVar != null) {
            aVar.f42805c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f9645c.b(this.f9647e, obj, this.f9650h.f42805c, DataSource.DATA_DISK_CACHE, this.f9647e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(List<b3.b> list, g<?> gVar, f.a aVar) {
        this.f9646d = -1;
        this.f9643a = list;
        this.f9644b = gVar;
        this.f9645c = aVar;
    }
}
