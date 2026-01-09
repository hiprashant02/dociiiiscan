package q9;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: Dynamic64Structure.java */
/* loaded from: classes2.dex */
public class b extends c {
    public b(i iVar, d dVar, long j10, int i10) {
        ByteOrder byteOrder;
        ByteBuffer allocate = ByteBuffer.allocate(8);
        if (dVar.f50990a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        long j11 = j10 + (i10 * 16);
        this.f50988a = iVar.q(allocate, j11);
        this.f50989b = iVar.q(allocate, j11 + 8);
    }
}
