package sn;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
/* loaded from: classes5.dex */
class j implements oo.c {

    /* renamed from: a  reason: collision with root package name */
    private final int f52718a;

    /* renamed from: b  reason: collision with root package name */
    private final f f52719b;

    /* renamed from: c  reason: collision with root package name */
    private final k f52720c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[][] f52721d;

    public j(int i10, f fVar, k kVar, byte[][] bArr) {
        this.f52718a = i10;
        this.f52719b = fVar;
        this.f52720c = kVar;
        this.f52721d = bArr;
    }

    public static j a(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int readInt = dataInputStream.readInt();
            f a10 = f.a(obj);
            k e10 = k.e(dataInputStream.readInt());
            int c10 = e10.c();
            byte[][] bArr = new byte[c10];
            for (int i10 = 0; i10 < c10; i10++) {
                byte[] bArr2 = new byte[e10.d()];
                bArr[i10] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            return new j(readInt, a10, e10, bArr);
        } else if (obj instanceof byte[]) {
            DataInputStream dataInputStream2 = null;
            try {
                DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
                try {
                    j a11 = a(dataInputStream3);
                    dataInputStream3.close();
                    return a11;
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
        j jVar = (j) obj;
        if (this.f52718a != jVar.f52718a) {
            return false;
        }
        f fVar = this.f52719b;
        if (fVar == null ? jVar.f52719b != null : !fVar.equals(jVar.f52719b)) {
            return false;
        }
        k kVar = this.f52720c;
        if (kVar == null ? jVar.f52720c != null : !kVar.equals(jVar.f52720c)) {
            return false;
        }
        return Arrays.deepEquals(this.f52721d, jVar.f52721d);
    }

    @Override // oo.c
    public byte[] getEncoded() {
        return a.f().i(this.f52718a).d(this.f52719b.getEncoded()).i(this.f52720c.f()).e(this.f52721d).b();
    }

    public int hashCode() {
        int i10;
        int i11 = this.f52718a * 31;
        f fVar = this.f52719b;
        int i12 = 0;
        if (fVar != null) {
            i10 = fVar.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = (i11 + i10) * 31;
        k kVar = this.f52720c;
        if (kVar != null) {
            i12 = kVar.hashCode();
        }
        return ((i13 + i12) * 31) + Arrays.deepHashCode(this.f52721d);
    }
}
