package io.grpc.okhttp;

import com.google.common.base.o;
import io.grpc.okhttp.OkHttpFrameLogger;
import io.grpc.okhttp.internal.framed.ErrorCode;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ExceptionHandlingFrameWriter.java */
/* loaded from: classes5.dex */
public final class b implements mj.b {

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f46349d = Logger.getLogger(f.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final a f46350a;

    /* renamed from: b  reason: collision with root package name */
    private final mj.b f46351b;

    /* renamed from: c  reason: collision with root package name */
    private final OkHttpFrameLogger f46352c = new OkHttpFrameLogger(Level.FINE, f.class);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExceptionHandlingFrameWriter.java */
    /* loaded from: classes5.dex */
    public interface a {
        void a(Throwable th2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar, mj.b bVar) {
        this.f46350a = (a) o.o(aVar, "transportExceptionHandler");
        this.f46351b = (mj.b) o.o(bVar, "frameWriter");
    }

    static Level b(Throwable th2) {
        if (th2.getClass().equals(IOException.class)) {
            return Level.FINE;
        }
        return Level.INFO;
    }

    @Override // mj.b
    public void W0(mj.g gVar) {
        this.f46352c.i(OkHttpFrameLogger.Direction.OUTBOUND, gVar);
        try {
            this.f46351b.W0(gVar);
        } catch (IOException e10) {
            this.f46350a.a(e10);
        }
    }

    @Override // mj.b
    public void Z(mj.g gVar) {
        this.f46352c.j(OkHttpFrameLogger.Direction.OUTBOUND);
        try {
            this.f46351b.Z(gVar);
        } catch (IOException e10) {
            this.f46350a.a(e10);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f46351b.close();
        } catch (IOException e10) {
            f46349d.log(b(e10), "Failed closing connection", (Throwable) e10);
        }
    }

    @Override // mj.b
    public void connectionPreface() {
        try {
            this.f46351b.connectionPreface();
        } catch (IOException e10) {
            this.f46350a.a(e10);
        }
    }

    @Override // mj.b
    public void data(boolean z10, int i10, okio.e eVar, int i11) {
        this.f46352c.b(OkHttpFrameLogger.Direction.OUTBOUND, i10, eVar.b(), i11, z10);
        try {
            this.f46351b.data(z10, i10, eVar, i11);
        } catch (IOException e10) {
            this.f46350a.a(e10);
        }
    }

    @Override // mj.b
    public void e(int i10, ErrorCode errorCode) {
        this.f46352c.h(OkHttpFrameLogger.Direction.OUTBOUND, i10, errorCode);
        try {
            this.f46351b.e(i10, errorCode);
        } catch (IOException e10) {
            this.f46350a.a(e10);
        }
    }

    @Override // mj.b
    public void flush() {
        try {
            this.f46351b.flush();
        } catch (IOException e10) {
            this.f46350a.a(e10);
        }
    }

    @Override // mj.b
    public void l1(boolean z10, boolean z11, int i10, int i11, List<mj.c> list) {
        try {
            this.f46351b.l1(z10, z11, i10, i11, list);
        } catch (IOException e10) {
            this.f46350a.a(e10);
        }
    }

    @Override // mj.b
    public int maxDataLength() {
        return this.f46351b.maxDataLength();
    }

    @Override // mj.b
    public void ping(boolean z10, int i10, int i11) {
        if (z10) {
            this.f46352c.f(OkHttpFrameLogger.Direction.OUTBOUND, (4294967295L & i11) | (i10 << 32));
        } else {
            this.f46352c.e(OkHttpFrameLogger.Direction.OUTBOUND, (4294967295L & i11) | (i10 << 32));
        }
        try {
            this.f46351b.ping(z10, i10, i11);
        } catch (IOException e10) {
            this.f46350a.a(e10);
        }
    }

    @Override // mj.b
    public void q1(int i10, ErrorCode errorCode, byte[] bArr) {
        this.f46352c.c(OkHttpFrameLogger.Direction.OUTBOUND, i10, errorCode, okio.h.n(bArr));
        try {
            this.f46351b.q1(i10, errorCode, bArr);
            this.f46351b.flush();
        } catch (IOException e10) {
            this.f46350a.a(e10);
        }
    }

    @Override // mj.b
    public void windowUpdate(int i10, long j10) {
        this.f46352c.k(OkHttpFrameLogger.Direction.OUTBOUND, i10, j10);
        try {
            this.f46351b.windowUpdate(i10, j10);
        } catch (IOException e10) {
            this.f46350a.a(e10);
        }
    }
}
