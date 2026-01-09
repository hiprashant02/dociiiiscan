package q9;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: Program64Header.java */
/* loaded from: classes2.dex */
public class k extends e {
    public k(i iVar, d dVar, long j10) {
        ByteOrder byteOrder;
        ByteBuffer allocate = ByteBuffer.allocate(8);
        if (dVar.f50990a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        long j11 = dVar.f50992c + (j10 * dVar.f50994e);
        this.f50999a = iVar.s(allocate, j11);
        this.f51000b = iVar.q(allocate, 8 + j11);
        this.f51001c = iVar.q(allocate, 16 + j11);
        this.f51002d = iVar.q(allocate, j11 + 40);
    }
}
