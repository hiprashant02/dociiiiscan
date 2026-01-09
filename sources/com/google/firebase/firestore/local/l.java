package com.google.firebase.firestore.local;

import android.util.SparseArray;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Logger;
import java.util.Comparator;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
/* compiled from: LruGarbageCollector.java */
/* loaded from: classes2.dex */
public class l {

    /* renamed from: c */
    private static final long f18970c;

    /* renamed from: d */
    private static final long f18971d;

    /* renamed from: a */
    private final tc.r f18972a;

    /* renamed from: b */
    private final b f18973b;

    /* compiled from: LruGarbageCollector.java */
    /* loaded from: classes2.dex */
    public class a implements tc.i0 {

        /* renamed from: a */
        private final AsyncQueue f18974a;

        /* renamed from: b */
        private final i f18975b;

        /* renamed from: c */
        private boolean f18976c = false;

        /* renamed from: d */
        private AsyncQueue.b f18977d;

        public a(AsyncQueue asyncQueue, i iVar) {
            l.this = r1;
            this.f18974a = asyncQueue;
            this.f18975b = iVar;
        }

        public /* synthetic */ void b() {
            this.f18975b.o(l.this);
            this.f18976c = true;
            c();
        }

        private void c() {
            this.f18977d = this.f18974a.h(AsyncQueue.TimerId.GARBAGE_COLLECTION, this.f18976c ? l.f18971d : l.f18970c, new tc.s(this));
        }

        @Override // tc.i0
        public void start() {
            if (l.this.f18973b.f18979a != -1) {
                c();
            }
        }
    }

    /* compiled from: LruGarbageCollector.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a */
        final long f18979a;

        /* renamed from: b */
        final int f18980b;

        /* renamed from: c */
        final int f18981c;

        b(long j10, int i10, int i11) {
            this.f18979a = j10;
            this.f18980b = i10;
            this.f18981c = i11;
        }

        public static b a(long j10) {
            return new b(j10, 10, 1000);
        }
    }

    /* compiled from: LruGarbageCollector.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a */
        private final boolean f18982a;

        /* renamed from: b */
        private final int f18983b;

        /* renamed from: c */
        private final int f18984c;

        /* renamed from: d */
        private final int f18985d;

        c(boolean z10, int i10, int i11, int i12) {
            this.f18982a = z10;
            this.f18983b = i10;
            this.f18984c = i11;
            this.f18985d = i12;
        }

        static c a() {
            return new c(false, 0, 0, 0);
        }
    }

    /* compiled from: LruGarbageCollector.java */
    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: c */
        private static final Comparator<Long> f18986c = new m();

        /* renamed from: a */
        private final PriorityQueue<Long> f18987a;

        /* renamed from: b */
        private final int f18988b;

        d(int i10) {
            this.f18988b = i10;
            this.f18987a = new PriorityQueue<>(i10, f18986c);
        }

        public static /* synthetic */ int d(Long l10, Long l11) {
            return l11.compareTo(l10);
        }

        public void b(Long l10) {
            if (this.f18987a.size() < this.f18988b) {
                this.f18987a.add(l10);
            } else if (l10.longValue() < this.f18987a.peek().longValue()) {
                this.f18987a.poll();
                this.f18987a.add(l10);
            }
        }

        long c() {
            return this.f18987a.peek().longValue();
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f18970c = timeUnit.toMillis(1L);
        f18971d = timeUnit.toMillis(5L);
    }

    public l(tc.r rVar, b bVar) {
        this.f18972a = rVar;
        this.f18973b = bVar;
    }

    public static /* synthetic */ void i(d dVar, h2 h2Var) {
        dVar.b(Long.valueOf(h2Var.d()));
    }

    private c m(SparseArray<?> sparseArray) {
        Locale locale;
        long currentTimeMillis = System.currentTimeMillis();
        int e10 = e(this.f18973b.f18980b);
        if (e10 > this.f18973b.f18981c) {
            Logger.a("LruGarbageCollector", "Capping sequence numbers to collect down to the maximum of " + this.f18973b.f18981c + " from " + e10, new Object[0]);
            e10 = this.f18973b.f18981c;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        long h10 = h(e10);
        long currentTimeMillis3 = System.currentTimeMillis();
        int l10 = l(h10, sparseArray);
        long currentTimeMillis4 = System.currentTimeMillis();
        int k10 = k(h10);
        long currentTimeMillis5 = System.currentTimeMillis();
        if (Logger.c()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("LRU Garbage Collection:\n\tCounted targets in " + (currentTimeMillis2 - currentTimeMillis) + "ms\n");
            sb2.append(String.format(Locale.ROOT, "\tDetermined least recently used %d sequence numbers in %dms\n", Integer.valueOf(e10), Long.valueOf(currentTimeMillis3 - currentTimeMillis2)));
            Logger.a("LruGarbageCollector", ((sb2.toString() + String.format(locale, "\tRemoved %d targets in %dms\n", Integer.valueOf(l10), Long.valueOf(currentTimeMillis4 - currentTimeMillis3))) + String.format(locale, "\tRemoved %d documents in %dms\n", Integer.valueOf(k10), Long.valueOf(currentTimeMillis5 - currentTimeMillis4))) + String.format(locale, "Total Duration: %dms", Long.valueOf(currentTimeMillis5 - currentTimeMillis)), new Object[0]);
        }
        return new c(true, e10, l10, k10);
    }

    int e(int i10) {
        return (int) ((i10 / 100.0f) * ((float) this.f18972a.m()));
    }

    public c f(SparseArray<?> sparseArray) {
        if (this.f18973b.f18979a == -1) {
            Logger.a("LruGarbageCollector", "Garbage collection skipped; disabled", new Object[0]);
            return c.a();
        }
        long g10 = g();
        if (g10 < this.f18973b.f18979a) {
            Logger.a("LruGarbageCollector", "Garbage collection skipped; Cache size " + g10 + " is lower than threshold " + this.f18973b.f18979a, new Object[0]);
            return c.a();
        }
        return m(sparseArray);
    }

    long g() {
        return this.f18972a.a();
    }

    long h(int i10) {
        if (i10 == 0) {
            return -1L;
        }
        d dVar = new d(i10);
        this.f18972a.i(new j(dVar));
        this.f18972a.d(new k(dVar));
        return dVar.c();
    }

    public a j(AsyncQueue asyncQueue, i iVar) {
        return new a(asyncQueue, iVar);
    }

    int k(long j10) {
        return this.f18972a.e(j10);
    }

    int l(long j10, SparseArray<?> sparseArray) {
        return this.f18972a.f(j10, sparseArray);
    }
}
