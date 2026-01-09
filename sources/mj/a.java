package mj;

import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.HeadersMode;
import java.io.Closeable;
import java.util.List;
/* compiled from: FrameReader.java */
/* loaded from: classes5.dex */
public interface a extends Closeable {

    /* compiled from: FrameReader.java */
    /* renamed from: mj.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0633a {
        void ackSettings();

        void data(boolean z10, int i10, okio.g gVar, int i11);

        void e(int i10, ErrorCode errorCode);

        void f(int i10, ErrorCode errorCode, okio.h hVar);

        void g(boolean z10, g gVar);

        void h(boolean z10, boolean z11, int i10, int i11, List<c> list, HeadersMode headersMode);

        void ping(boolean z10, int i10, int i11);

        void priority(int i10, int i11, int i12, boolean z10);

        void pushPromise(int i10, int i11, List<c> list);

        void windowUpdate(int i10, long j10);
    }

    boolean h(InterfaceC0633a interfaceC0633a);
}
