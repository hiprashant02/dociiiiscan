package org.tensorflow;

import org.tensorflow.Graph;
/* loaded from: classes5.dex */
public final class Operation {

    /* renamed from: a  reason: collision with root package name */
    private final long f49948a;

    /* renamed from: b  reason: collision with root package name */
    private final Graph f49949b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Operation(Graph graph, long j10) {
        this.f49949b = graph;
        this.f49948a = j10;
    }

    private static native int dtype(long j10, long j11, int i10);

    private static native int inputListLength(long j10, String str);

    private static native String name(long j10);

    private static native int numOutputs(long j10);

    private static native int outputListLength(long j10, String str);

    private static native long[] shape(long j10, long j11, int i10);

    private static native String type(long j10);

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataType a(int i10) {
        Graph.b r10 = this.f49949b.r();
        try {
            return DataType.fromC(dtype(r10.b(), this.f49948a, i10));
        } finally {
            r10.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b() {
        return this.f49948a;
    }

    public String c() {
        Graph.b r10 = this.f49949b.r();
        try {
            return name(this.f49948a);
        } finally {
            r10.close();
        }
    }

    public <T> b<T> d(int i10) {
        return new b<>(this, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long[] e(int i10) {
        Graph.b r10 = this.f49949b.r();
        try {
            return shape(r10.b(), this.f49948a, i10);
        } finally {
            r10.close();
        }
    }

    public boolean equals(Object obj) {
        boolean z10 = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Operation)) {
            return false;
        }
        Operation operation = (Operation) obj;
        Graph graph = this.f49949b;
        if (graph != operation.f49949b) {
            return false;
        }
        Graph.b r10 = graph.r();
        try {
            if (this.f49948a != operation.f49948a) {
                z10 = false;
            }
            return z10;
        } finally {
            r10.close();
        }
    }

    public String f() {
        Graph.b r10 = this.f49949b.r();
        try {
            return type(this.f49948a);
        } finally {
            r10.close();
        }
    }

    public int hashCode() {
        return Long.valueOf(this.f49948a).hashCode();
    }

    public String toString() {
        return String.format("<%s '%s'>", f(), c());
    }
}
