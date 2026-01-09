package mj;

import io.grpc.okhttp.internal.framed.ErrorCode;
import java.io.Closeable;
import java.util.List;
/* compiled from: FrameWriter.java */
/* loaded from: classes5.dex */
public interface b extends Closeable {
    void W0(g gVar);

    void Z(g gVar);

    void connectionPreface();

    void data(boolean z10, int i10, okio.e eVar, int i11);

    void e(int i10, ErrorCode errorCode);

    void flush();

    void l1(boolean z10, boolean z11, int i10, int i11, List<c> list);

    int maxDataLength();

    void ping(boolean z10, int i10, int i11);

    void q1(int i10, ErrorCode errorCode, byte[] bArr);

    void windowUpdate(int i10, long j10);
}
