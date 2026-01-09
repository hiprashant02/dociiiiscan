package q9;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: Elf32Header.java */
/* loaded from: classes2.dex */
public class g extends d {

    /* renamed from: j  reason: collision with root package name */
    private final i f51004j;

    public g(boolean z10, i iVar) {
        ByteOrder byteOrder;
        this.f50990a = z10;
        this.f51004j = iVar;
        ByteBuffer allocate = ByteBuffer.allocate(4);
        if (z10) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        this.f50991b = iVar.n(allocate, 16L);
        this.f50992c = iVar.s(allocate, 28L);
        this.f50993d = iVar.s(allocate, 32L);
        this.f50994e = iVar.n(allocate, 42L);
        this.f50995f = iVar.n(allocate, 44L);
        this.f50996g = iVar.n(allocate, 46L);
        this.f50997h = iVar.n(allocate, 48L);
        this.f50998i = iVar.n(allocate, 50L);
    }

    @Override // q9.d
    public c a(long j10, int i10) {
        return new a(this.f51004j, this, j10, i10);
    }

    @Override // q9.d
    public e b(long j10) {
        return new j(this.f51004j, this, j10);
    }

    @Override // q9.d
    public f c(int i10) {
        return new l(this.f51004j, this, i10);
    }
}
