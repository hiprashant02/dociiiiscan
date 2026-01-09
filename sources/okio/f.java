package okio;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
/* compiled from: BufferedSink.kt */
/* loaded from: classes5.dex */
public interface f extends b0, WritableByteChannel {
    f H();

    f M();

    f N0(long j10);

    f Q(String str);

    long S(d0 d0Var);

    f c1(h hVar);

    @Override // okio.b0, java.io.Flushable
    void flush();

    f g0(long j10);

    OutputStream n1();

    f write(byte[] bArr);

    f write(byte[] bArr, int i10, int i11);

    f writeByte(int i10);

    f writeInt(int i10);

    f writeShort(int i10);

    e z();
}
