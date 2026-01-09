package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
/* compiled from: BufferedSource.kt */
/* loaded from: classes5.dex */
public interface g extends d0, ReadableByteChannel {
    String K0(Charset charset);

    h O0();

    boolean U(long j10);

    String W();

    byte[] Y(long j10);

    String Y0();

    void e0(long j10);

    long i1(b0 b0Var);

    void j(e eVar, long j10);

    String l(long j10);

    h l0(long j10);

    boolean o(long j10, h hVar);

    long o1();

    InputStream p1();

    g peek();

    int r1(t tVar);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j10);

    byte[] t0();

    boolean v0();

    long x0();

    e z();
}
