package sn;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
/* loaded from: classes5.dex */
public class i extends g {

    /* renamed from: b  reason: collision with root package name */
    private final k f52714b;

    /* renamed from: c  reason: collision with root package name */
    private final e f52715c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f52716d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f52717e;

    public i(k kVar, e eVar, byte[] bArr, byte[] bArr2) {
        super(false);
        this.f52714b = kVar;
        this.f52715c = eVar;
        this.f52716d = oo.a.e(bArr2);
        this.f52717e = oo.a.e(bArr);
    }

    public static i a(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            k e10 = k.e(dataInputStream.readInt());
            e e11 = e.e(dataInputStream.readInt());
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[e10.d()];
            dataInputStream.readFully(bArr2);
            return new i(e10, e11, bArr2, bArr);
        } else if (obj instanceof byte[]) {
            DataInputStream dataInputStream2 = null;
            try {
                DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
                try {
                    i a10 = a(dataInputStream3);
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

    byte[] b() {
        return a.f().i(this.f52714b.f()).i(this.f52715c.f()).d(this.f52716d).d(this.f52717e).b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (!this.f52714b.equals(iVar.f52714b) || !this.f52715c.equals(iVar.f52715c) || !oo.a.a(this.f52716d, iVar.f52716d)) {
            return false;
        }
        return oo.a.a(this.f52717e, iVar.f52717e);
    }

    @Override // sn.g, oo.c
    public byte[] getEncoded() {
        return b();
    }

    public int hashCode() {
        return (((((this.f52714b.hashCode() * 31) + this.f52715c.hashCode()) * 31) + oo.a.p(this.f52716d)) * 31) + oo.a.p(this.f52717e);
    }
}
