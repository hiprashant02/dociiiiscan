package sn;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
/* loaded from: classes5.dex */
public class d extends g {

    /* renamed from: b  reason: collision with root package name */
    private final int f52684b;

    /* renamed from: c  reason: collision with root package name */
    private final i f52685c;

    public d(int i10, i iVar) {
        super(false);
        this.f52684b = i10;
        this.f52685c = iVar;
    }

    public static d a(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj instanceof DataInputStream) {
            return new d(((DataInputStream) obj).readInt(), i.a(obj));
        }
        if (obj instanceof byte[]) {
            DataInputStream dataInputStream = null;
            try {
                DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
                try {
                    d a10 = a(dataInputStream2);
                    dataInputStream2.close();
                    return a10;
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        dataInputStream.close();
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

    public int b() {
        return this.f52684b;
    }

    public i c() {
        return this.f52685c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f52684b != dVar.f52684b) {
            return false;
        }
        return this.f52685c.equals(dVar.f52685c);
    }

    @Override // sn.g, oo.c
    public byte[] getEncoded() {
        return a.f().i(this.f52684b).d(this.f52685c.getEncoded()).b();
    }

    public int hashCode() {
        return (this.f52684b * 31) + this.f52685c.hashCode();
    }
}
