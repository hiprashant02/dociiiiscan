package q9;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: Elf64Header.java */
/* loaded from: classes2.dex */
public class h extends d {

    /* renamed from: j  reason: collision with root package name */
    private final i f51005j;

    public h(boolean z10, i iVar) {
        ByteOrder byteOrder;
        this.f50990a = z10;
        this.f51005j = iVar;
        ByteBuffer allocate = ByteBuffer.allocate(8);
        if (z10) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        this.f50991b = iVar.n(allocate, 16L);
        this.f50992c = iVar.q(allocate, 32L);
        this.f50993d = iVar.q(allocate, 40L);
        this.f50994e = iVar.n(allocate, 54L);
        this.f50995f = iVar.n(allocate, 56L);
        this.f50996g = iVar.n(allocate, 58L);
        this.f50997h = iVar.n(allocate, 60L);
        this.f50998i = iVar.n(allocate, 62L);
    }

    @Override // q9.d
    public c a(long j10, int i10) {
        return new b(this.f51005j, this, j10, i10);
    }

    @Override // q9.d
    public e b(long j10) {
        return new k(this.f51005j, this, j10);
    }

    @Override // q9.d
    public f c(int i10) {
        return new m(this.f51005j, this, i10);
    }
}
