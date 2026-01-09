package org.tensorflow;
/* loaded from: classes5.dex */
public final class Graph implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    private final Object f49943a = new Object();

    /* renamed from: c  reason: collision with root package name */
    private int f49945c = 0;

    /* renamed from: b  reason: collision with root package name */
    private long f49944b = allocate();

    /* loaded from: classes5.dex */
    class b implements AutoCloseable {

        /* renamed from: a  reason: collision with root package name */
        private boolean f49946a;

        public long b() {
            long j10;
            synchronized (Graph.this.f49943a) {
                if (this.f49946a) {
                    j10 = Graph.this.f49944b;
                } else {
                    j10 = 0;
                }
            }
            return j10;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            synchronized (Graph.this.f49943a) {
                if (!this.f49946a) {
                    return;
                }
                this.f49946a = false;
                if (Graph.d(Graph.this) == 0) {
                    Graph.this.f49943a.notifyAll();
                }
            }
        }

        private b() {
            synchronized (Graph.this.f49943a) {
                boolean z10 = Graph.this.f49944b != 0;
                this.f49946a = z10;
                if (z10) {
                    this.f49946a = true;
                    Graph.f(Graph.this);
                } else {
                    throw new IllegalStateException("close() has been called on the Graph");
                }
            }
        }
    }

    static {
        TensorFlow.a();
    }

    private static native long allocate();

    static /* synthetic */ int d(Graph graph) {
        int i10 = graph.f49945c - 1;
        graph.f49945c = i10;
        return i10;
    }

    private static native void delete(long j10);

    static /* synthetic */ int f(Graph graph) {
        int i10 = graph.f49945c;
        graph.f49945c = i10 + 1;
        return i10;
    }

    private static native void importGraphDef(long j10, byte[] bArr, String str);

    private static native long[] nextOperation(long j10, int i10);

    private static native long operation(long j10, String str);

    private static native byte[] toGraphDef(long j10);

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f49943a) {
            if (this.f49944b == 0) {
                return;
            }
            while (this.f49945c > 0) {
                try {
                    this.f49943a.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            delete(this.f49944b);
            this.f49944b = 0L;
        }
    }

    public void k(byte[] bArr) {
        n(bArr, "");
    }

    public void n(byte[] bArr, String str) {
        if (bArr != null && str != null) {
            synchronized (this.f49943a) {
                importGraphDef(this.f49944b, bArr, str);
            }
            return;
        }
        throw new IllegalArgumentException("graphDef and prefix cannot be null");
    }

    public Operation q(String str) {
        synchronized (this.f49943a) {
            long operation = operation(this.f49944b, str);
            if (operation == 0) {
                return null;
            }
            return new Operation(this, operation);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b r() {
        return new b();
    }
}
