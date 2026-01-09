package sn;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
/* loaded from: classes5.dex */
class f implements oo.c {

    /* renamed from: a  reason: collision with root package name */
    private final e f52698a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f52699b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f52700c;

    public f(e eVar, byte[] bArr, byte[] bArr2) {
        this.f52698a = eVar;
        this.f52699b = bArr;
        this.f52700c = bArr2;
    }

    public static f a(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            e e10 = e.e(dataInputStream.readInt());
            byte[] bArr = new byte[e10.c()];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[e10.d() * e10.c()];
            dataInputStream.readFully(bArr2);
            return new f(e10, bArr, bArr2);
        } else if (obj instanceof byte[]) {
            DataInputStream dataInputStream2 = null;
            try {
                DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
                try {
                    f a10 = a(dataInputStream3);
                    dataInputStream3.close();
                    return a10;
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream2 = dataInputStream3;
                    if (dataInputStream2 != null) {
                        dataInputStream2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else if (obj instanceof InputStream) {
            return a(qo.a.c((InputStream) obj));
        } else {
            throw new IllegalArgumentException("cannot parse " + obj);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        e eVar = this.f52698a;
        if (eVar == null ? fVar.f52698a != null : !eVar.equals(fVar.f52698a)) {
            return false;
        }
        if (!Arrays.equals(this.f52699b, fVar.f52699b)) {
            return false;
        }
        return Arrays.equals(this.f52700c, fVar.f52700c);
    }

    @Override // oo.c
    public byte[] getEncoded() {
        return a.f().i(this.f52698a.f()).d(this.f52699b).d(this.f52700c).b();
    }

    public int hashCode() {
        int i10;
        e eVar = this.f52698a;
        if (eVar != null) {
            i10 = eVar.hashCode();
        } else {
            i10 = 0;
        }
        return (((i10 * 31) + Arrays.hashCode(this.f52699b)) * 31) + Arrays.hashCode(this.f52700c);
    }
}
