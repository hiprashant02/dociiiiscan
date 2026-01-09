package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
/* compiled from: RealBufferedSink.kt */
/* loaded from: classes5.dex */
public final class w implements f {

    /* renamed from: a  reason: collision with root package name */
    public final b0 f49647a;

    /* renamed from: b  reason: collision with root package name */
    public final e f49648b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f49649c;

    public w(b0 sink) {
        kotlin.jvm.internal.r.g(sink, "sink");
        this.f49647a = sink;
        this.f49648b = new e();
    }

    @Override // okio.f
    public f H() {
        if (!this.f49649c) {
            long C0 = this.f49648b.C0();
            if (C0 > 0) {
                this.f49647a.write(this.f49648b, C0);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public f M() {
        if (!this.f49649c) {
            long k10 = this.f49648b.k();
            if (k10 > 0) {
                this.f49647a.write(this.f49648b, k10);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public f N0(long j10) {
        if (!this.f49649c) {
            this.f49648b.N0(j10);
            return M();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public f Q(String string) {
        kotlin.jvm.internal.r.g(string, "string");
        if (!this.f49649c) {
            this.f49648b.Q(string);
            return M();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public long S(d0 source) {
        kotlin.jvm.internal.r.g(source, "source");
        long j10 = 0;
        while (true) {
            long read = source.read(this.f49648b, 8192L);
            if (read != -1) {
                j10 += read;
                M();
            } else {
                return j10;
            }
        }
    }

    public f b(int i10) {
        if (!this.f49649c) {
            this.f49648b.m1(i10);
            return M();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public f c1(h byteString) {
        kotlin.jvm.internal.r.g(byteString, "byteString");
        if (!this.f49649c) {
            this.f49648b.c1(byteString);
            return M();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f49649c) {
            try {
                if (this.f49648b.C0() > 0) {
                    b0 b0Var = this.f49647a;
                    e eVar = this.f49648b;
                    b0Var.write(eVar, eVar.C0());
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f49647a.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.f49649c = true;
            if (th != null) {
                throw th;
            }
        }
    }

    @Override // okio.f, okio.b0, java.io.Flushable
    public void flush() {
        if (!this.f49649c) {
            if (this.f49648b.C0() > 0) {
                b0 b0Var = this.f49647a;
                e eVar = this.f49648b;
                b0Var.write(eVar, eVar.C0());
            }
            this.f49647a.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public f g0(long j10) {
        if (!this.f49649c) {
            this.f49648b.g0(j10);
            return M();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f49649c;
    }

    @Override // okio.f
    public OutputStream n1() {
        return new a();
    }

    @Override // okio.b0
    public e0 timeout() {
        return this.f49647a.timeout();
    }

    public String toString() {
        return "buffer(" + this.f49647a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.r.g(source, "source");
        if (!this.f49649c) {
            int write = this.f49648b.write(source);
            M();
            return write;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public f writeByte(int i10) {
        if (!this.f49649c) {
            this.f49648b.writeByte(i10);
            return M();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public f writeInt(int i10) {
        if (!this.f49649c) {
            this.f49648b.writeInt(i10);
            return M();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public f writeShort(int i10) {
        if (!this.f49649c) {
            this.f49648b.writeShort(i10);
            return M();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public e z() {
        return this.f49648b;
    }

    /* compiled from: RealBufferedSink.kt */
    /* loaded from: classes5.dex */
    public static final class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            w.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            w wVar = w.this;
            if (!wVar.f49649c) {
                wVar.flush();
            }
        }

        public String toString() {
            return w.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            w wVar = w.this;
            if (!wVar.f49649c) {
                wVar.f49648b.writeByte((byte) i10);
                w.this.M();
                return;
            }
            throw new IOException("closed");
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i10, int i11) {
            kotlin.jvm.internal.r.g(data, "data");
            w wVar = w.this;
            if (!wVar.f49649c) {
                wVar.f49648b.write(data, i10, i11);
                w.this.M();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.b0
    public void write(e source, long j10) {
        kotlin.jvm.internal.r.g(source, "source");
        if (!this.f49649c) {
            this.f49648b.write(source, j10);
            M();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public f write(byte[] source) {
        kotlin.jvm.internal.r.g(source, "source");
        if (!this.f49649c) {
            this.f49648b.write(source);
            return M();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.f
    public f write(byte[] source, int i10, int i11) {
        kotlin.jvm.internal.r.g(source, "source");
        if (!this.f49649c) {
            this.f49648b.write(source, i10, i11);
            return M();
        }
        throw new IllegalStateException("closed".toString());
    }
}
