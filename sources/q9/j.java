package q9;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: Program32Header.java */
/* loaded from: classes2.dex */
public class j extends e {
    public j(i iVar, d dVar, long j10) {
        ByteOrder byteOrder;
        ByteBuffer allocate = ByteBuffer.allocate(4);
        if (dVar.f50990a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        long j11 = dVar.f50992c + (j10 * dVar.f50994e);
        this.f50999a = iVar.s(allocate, j11);
        this.f51000b = iVar.s(allocate, 4 + j11);
        this.f51001c = iVar.s(allocate, 8 + j11);
        this.f51002d = iVar.s(allocate, j11 + 20);
    }
}
