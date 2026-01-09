package org.tensorflow;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.tensorflow.Graph;
/* loaded from: classes5.dex */
public final class Session implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    private final Graph f49950a;

    /* renamed from: b  reason: collision with root package name */
    private final Graph.b f49951b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f49952c;

    /* renamed from: d  reason: collision with root package name */
    private long f49953d;

    /* renamed from: e  reason: collision with root package name */
    private int f49954e;

    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public List<Tensor<?>> f49955a;

        /* renamed from: b  reason: collision with root package name */
        public byte[] f49956b;
    }

    /* loaded from: classes5.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<org.tensorflow.b<?>> f49957a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        private ArrayList<Tensor<?>> f49958b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        private ArrayList<org.tensorflow.b<?>> f49959c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        private ArrayList<Operation> f49960d = new ArrayList<>();

        /* renamed from: e  reason: collision with root package name */
        private byte[] f49961e = null;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes5.dex */
        public class a implements AutoCloseable {
            public a() {
                synchronized (Session.this.f49952c) {
                    if (Session.this.f49953d != 0) {
                        Session.f(Session.this);
                    } else {
                        throw new IllegalStateException("run() cannot be called on the Session after close()");
                    }
                }
            }

            @Override // java.lang.AutoCloseable
            public void close() {
                synchronized (Session.this.f49952c) {
                    if (Session.this.f49953d == 0) {
                        return;
                    }
                    if (Session.k(Session.this) == 0) {
                        Session.this.f49952c.notifyAll();
                    }
                }
            }
        }

        public b() {
        }

        private Operation d(String str) {
            Operation q10 = Session.this.f49950a.q(str);
            if (q10 != null) {
                return q10;
            }
            throw new IllegalArgumentException("No Operation named [" + str + "] in the Graph");
        }

        private a g(boolean z10) {
            long[] jArr = new long[this.f49958b.size()];
            long[] jArr2 = new long[this.f49957a.size()];
            int[] iArr = new int[this.f49957a.size()];
            long[] jArr3 = new long[this.f49959c.size()];
            int[] iArr2 = new int[this.f49959c.size()];
            long[] jArr4 = new long[this.f49960d.size()];
            int size = this.f49959c.size();
            long[] jArr5 = new long[size];
            Iterator<Tensor<?>> it2 = this.f49958b.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                jArr[i10] = it2.next().r();
                i10++;
            }
            Iterator<org.tensorflow.b<?>> it3 = this.f49957a.iterator();
            int i11 = 0;
            while (it3.hasNext()) {
                org.tensorflow.b<?> next = it3.next();
                jArr2[i11] = next.c().b();
                iArr[i11] = next.b();
                i11++;
            }
            Iterator<org.tensorflow.b<?>> it4 = this.f49959c.iterator();
            int i12 = 0;
            while (it4.hasNext()) {
                org.tensorflow.b<?> next2 = it4.next();
                jArr3[i12] = next2.c().b();
                iArr2[i12] = next2.b();
                i12++;
            }
            Iterator<Operation> it5 = this.f49960d.iterator();
            int i13 = 0;
            while (it5.hasNext()) {
                jArr4[i13] = it5.next().b();
                i13++;
            }
            a aVar = new a();
            try {
                byte[] run = Session.run(Session.this.f49953d, this.f49961e, jArr, jArr2, iArr, jArr3, iArr2, jArr4, z10, jArr5);
                aVar.close();
                ArrayList<Tensor> arrayList = new ArrayList();
                for (int i14 = 0; i14 < size; i14++) {
                    try {
                        arrayList.add(Tensor.q(jArr5[i14]));
                    } catch (Exception e10) {
                        for (Tensor tensor : arrayList) {
                            tensor.close();
                        }
                        arrayList.clear();
                        throw e10;
                    }
                }
                a aVar2 = new a();
                aVar2.f49955a = arrayList;
                aVar2.f49956b = run;
                return aVar2;
            } catch (Throwable th2) {
                aVar.close();
                throw th2;
            }
        }

        public b a(String str) {
            Operation d10 = d(str);
            if (d10 != null) {
                this.f49960d.add(d10);
            }
            return this;
        }

        public b b(String str, int i10, Tensor<?> tensor) {
            Operation d10 = d(str);
            if (d10 != null) {
                this.f49957a.add(d10.d(i10));
                this.f49958b.add(tensor);
            }
            return this;
        }

        public b c(String str, int i10) {
            Operation d10 = d(str);
            if (d10 != null) {
                this.f49959c.add(d10.d(i10));
            }
            return this;
        }

        public List<Tensor<?>> e() {
            return g(false).f49955a;
        }

        public a f() {
            return g(true);
        }

        public b h(byte[] bArr) {
            this.f49961e = bArr;
            return this;
        }
    }

    public Session(Graph graph) {
        this(graph, null);
    }

    private static native long allocate(long j10);

    private static native long allocate2(long j10, String str, byte[] bArr);

    private static native void delete(long j10);

    static /* synthetic */ int f(Session session) {
        int i10 = session.f49954e + 1;
        session.f49954e = i10;
        return i10;
    }

    static /* synthetic */ int k(Session session) {
        int i10 = session.f49954e - 1;
        session.f49954e = i10;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native byte[] run(long j10, byte[] bArr, long[] jArr, long[] jArr2, int[] iArr, long[] jArr3, int[] iArr2, long[] jArr4, boolean z10, long[] jArr5);

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f49951b.close();
        synchronized (this.f49952c) {
            if (this.f49953d == 0) {
                return;
            }
            while (this.f49954e > 0) {
                try {
                    this.f49952c.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            delete(this.f49953d);
            this.f49953d = 0L;
        }
    }

    public b q() {
        return new b();
    }

    public Session(Graph graph, byte[] bArr) {
        this.f49952c = new Object();
        this.f49950a = graph;
        Graph.b r10 = graph.r();
        try {
            this.f49953d = bArr == null ? allocate(r10.b()) : allocate2(r10.b(), null, bArr);
            this.f49951b = graph.r();
        } finally {
            r10.close();
        }
    }
}
