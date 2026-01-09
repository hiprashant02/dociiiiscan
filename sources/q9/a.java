package q9;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: Dynamic32Structure.java */
/* loaded from: classes2.dex */
public class a extends c {
    public a(i iVar, d dVar, long j10, int i10) {
        ByteOrder byteOrder;
        ByteBuffer allocate = ByteBuffer.allocate(4);
        if (dVar.f50990a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        long j11 = j10 + (i10 * 8);
        this.f50988a = iVar.s(allocate, j11);
        this.f50989b = iVar.s(allocate, j11 + 4);
    }
}
