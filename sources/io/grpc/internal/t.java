package io.grpc.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Deque;
/* compiled from: CompositeReadableBuffer.java */
/* loaded from: classes5.dex */
public class t extends io.grpc.internal.c {

    /* renamed from: e  reason: collision with root package name */
    private static final f<Void> f46061e = new a();

    /* renamed from: f  reason: collision with root package name */
    private static final f<Void> f46062f = new b();

    /* renamed from: g  reason: collision with root package name */
    private static final f<byte[]> f46063g = new c();

    /* renamed from: h  reason: collision with root package name */
    private static final f<ByteBuffer> f46064h = new d();

    /* renamed from: i  reason: collision with root package name */
    private static final g<OutputStream> f46065i = new e();

    /* renamed from: a  reason: collision with root package name */
    private final Deque<o1> f46066a;

    /* renamed from: b  reason: collision with root package name */
    private Deque<o1> f46067b;

    /* renamed from: c  reason: collision with root package name */
    private int f46068c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f46069d;

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes5.dex */
    class a implements f<Void> {
        a() {
        }

        @Override // io.grpc.internal.t.g
        /* renamed from: b */
        public int a(o1 o1Var, int i10, Void r32, int i11) {
            return o1Var.readUnsignedByte();
        }
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes5.dex */
    class b implements f<Void> {
        b() {
        }

        @Override // io.grpc.internal.t.g
        /* renamed from: b */
        public int a(o1 o1Var, int i10, Void r32, int i11) {
            o1Var.skipBytes(i10);
            return 0;
        }
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes5.dex */
    class c implements f<byte[]> {
        c() {
        }

        @Override // io.grpc.internal.t.g
        /* renamed from: b */
        public int a(o1 o1Var, int i10, byte[] bArr, int i11) {
            o1Var.L0(bArr, i11, i10);
            return i11 + i10;
        }
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes5.dex */
    class d implements f<ByteBuffer> {
        d() {
        }

        @Override // io.grpc.internal.t.g
        /* renamed from: b */
        public int a(o1 o1Var, int i10, ByteBuffer byteBuffer, int i11) {
            int limit = byteBuffer.limit();
            byteBuffer.limit(byteBuffer.position() + i10);
            o1Var.f0(byteBuffer);
            byteBuffer.limit(limit);
            return 0;
        }
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes5.dex */
    class e implements g<OutputStream> {
        e() {
        }

        @Override // io.grpc.internal.t.g
        /* renamed from: b */
        public int a(o1 o1Var, int i10, OutputStream outputStream, int i11) {
            o1Var.g1(outputStream, i10);
            return 0;
        }
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes5.dex */
    private interface f<T> extends g<T> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes5.dex */
    public interface g<T> {
        int a(o1 o1Var, int i10, T t10, int i11);
    }

    public t(int i10) {
        this.f46066a = new ArrayDeque(i10);
    }

    private void d() {
        if (this.f46069d) {
            this.f46067b.add(this.f46066a.remove());
            o1 peek = this.f46066a.peek();
            if (peek != null) {
                peek.P0();
                return;
            }
            return;
        }
        this.f46066a.remove().close();
    }

    private void f() {
        if (this.f46066a.peek().A() == 0) {
            d();
        }
    }

    private void k(o1 o1Var) {
        if (!(o1Var instanceof t)) {
            this.f46066a.add(o1Var);
            this.f46068c += o1Var.A();
            return;
        }
        t tVar = (t) o1Var;
        while (!tVar.f46066a.isEmpty()) {
            this.f46066a.add(tVar.f46066a.remove());
        }
        this.f46068c += tVar.f46068c;
        tVar.f46068c = 0;
        tVar.close();
    }

    private <T> int n(g<T> gVar, int i10, T t10, int i11) {
        b(i10);
        if (!this.f46066a.isEmpty()) {
            f();
        }
        while (i10 > 0 && !this.f46066a.isEmpty()) {
            o1 peek = this.f46066a.peek();
            int min = Math.min(i10, peek.A());
            i11 = gVar.a(peek, min, t10, i11);
            i10 -= min;
            this.f46068c -= min;
            f();
        }
        if (i10 <= 0) {
            return i11;
        }
        throw new AssertionError("Failed executing read operation");
    }

    private <T> int q(f<T> fVar, int i10, T t10, int i11) {
        try {
            return n(fVar, i10, t10, i11);
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // io.grpc.internal.o1
    public int A() {
        return this.f46068c;
    }

    @Override // io.grpc.internal.o1
    public o1 J(int i10) {
        o1 poll;
        int i11;
        o1 o1Var;
        if (i10 <= 0) {
            return p1.a();
        }
        b(i10);
        this.f46068c -= i10;
        t tVar = null;
        t tVar2 = null;
        while (true) {
            o1 peek = this.f46066a.peek();
            int A = peek.A();
            if (A > i10) {
                o1Var = peek.J(i10);
                i11 = 0;
            } else {
                if (this.f46069d) {
                    poll = peek.J(A);
                    d();
                } else {
                    poll = this.f46066a.poll();
                }
                o1 o1Var2 = poll;
                i11 = i10 - A;
                o1Var = o1Var2;
            }
            if (tVar == null) {
                tVar = o1Var;
            } else {
                if (tVar2 == null) {
                    int i12 = 2;
                    if (i11 != 0) {
                        i12 = Math.min(this.f46066a.size() + 2, 16);
                    }
                    tVar2 = new t(i12);
                    tVar2.c(tVar);
                    tVar = tVar2;
                }
                tVar2.c(o1Var);
            }
            if (i11 <= 0) {
                return tVar;
            }
            i10 = i11;
        }
    }

    @Override // io.grpc.internal.o1
    public void L0(byte[] bArr, int i10, int i11) {
        q(f46063g, i11, bArr, i10);
    }

    @Override // io.grpc.internal.c, io.grpc.internal.o1
    public void P0() {
        if (this.f46067b == null) {
            this.f46067b = new ArrayDeque(Math.min(this.f46066a.size(), 16));
        }
        while (!this.f46067b.isEmpty()) {
            this.f46067b.remove().close();
        }
        this.f46069d = true;
        o1 peek = this.f46066a.peek();
        if (peek != null) {
            peek.P0();
        }
    }

    public void c(o1 o1Var) {
        boolean z10;
        if (this.f46069d && this.f46066a.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        k(o1Var);
        if (z10) {
            this.f46066a.peek().P0();
        }
    }

    @Override // io.grpc.internal.c, io.grpc.internal.o1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        while (!this.f46066a.isEmpty()) {
            this.f46066a.remove().close();
        }
        if (this.f46067b != null) {
            while (!this.f46067b.isEmpty()) {
                this.f46067b.remove().close();
            }
        }
    }

    @Override // io.grpc.internal.o1
    public void f0(ByteBuffer byteBuffer) {
        q(f46064h, byteBuffer.remaining(), byteBuffer, 0);
    }

    @Override // io.grpc.internal.o1
    public void g1(OutputStream outputStream, int i10) {
        n(f46065i, i10, outputStream, 0);
    }

    @Override // io.grpc.internal.c, io.grpc.internal.o1
    public boolean markSupported() {
        for (o1 o1Var : this.f46066a) {
            if (!o1Var.markSupported()) {
                return false;
            }
        }
        return true;
    }

    @Override // io.grpc.internal.o1
    public int readUnsignedByte() {
        return q(f46061e, 1, null, 0);
    }

    @Override // io.grpc.internal.c, io.grpc.internal.o1
    public void reset() {
        if (this.f46069d) {
            o1 peek = this.f46066a.peek();
            if (peek != null) {
                int A = peek.A();
                peek.reset();
                this.f46068c += peek.A() - A;
            }
            while (true) {
                o1 pollLast = this.f46067b.pollLast();
                if (pollLast != null) {
                    pollLast.reset();
                    this.f46066a.addFirst(pollLast);
                    this.f46068c += pollLast.A();
                } else {
                    return;
                }
            }
        } else {
            throw new InvalidMarkException();
        }
    }

    @Override // io.grpc.internal.o1
    public void skipBytes(int i10) {
        q(f46062f, i10, null, 0);
    }

    public t() {
        this.f46066a = new ArrayDeque();
    }
}
