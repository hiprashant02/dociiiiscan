package q9;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: Section32Header.java */
/* loaded from: classes2.dex */
public class l extends f {
    public l(i iVar, d dVar, int i10) {
        ByteOrder byteOrder;
        ByteBuffer allocate = ByteBuffer.allocate(4);
        if (dVar.f50990a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        this.f51003a = iVar.s(allocate, dVar.f50993d + (i10 * dVar.f50996g) + 28);
    }
}
