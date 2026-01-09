package sn;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes5.dex */
public class c extends g {

    /* renamed from: b  reason: collision with root package name */
    private final int f52677b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f52678c;

    /* renamed from: d  reason: collision with root package name */
    private List<h> f52679d;

    /* renamed from: e  reason: collision with root package name */
    private List<j> f52680e;

    /* renamed from: f  reason: collision with root package name */
    private final long f52681f;

    /* renamed from: g  reason: collision with root package name */
    private long f52682g;

    /* renamed from: h  reason: collision with root package name */
    private d f52683h;

    private c(int i10, List<h> list, List<j> list2, long j10, long j11, boolean z10) {
        super(true);
        this.f52682g = 0L;
        this.f52677b = i10;
        this.f52679d = Collections.unmodifiableList(list);
        this.f52680e = Collections.unmodifiableList(list2);
        this.f52682g = j10;
        this.f52681f = j11;
        this.f52678c = z10;
    }

    public static c a(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() == 0) {
                int readInt = dataInputStream.readInt();
                long readLong = dataInputStream.readLong();
                long readLong2 = dataInputStream.readLong();
                boolean readBoolean = dataInputStream.readBoolean();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (int i10 = 0; i10 < readInt; i10++) {
                    arrayList.add(h.e(obj));
                }
                for (int i11 = 0; i11 < readInt - 1; i11++) {
                    arrayList2.add(j.a(obj));
                }
                return new c(readInt, arrayList, arrayList2, readLong, readLong2, readBoolean);
            }
            throw new IllegalStateException("unknown version for hss private key");
        } else if (obj instanceof byte[]) {
            DataInputStream dataInputStream2 = null;
            try {
                DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
                try {
                    c a10 = a(dataInputStream3);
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

    public static c b(byte[] bArr, byte[] bArr2) {
        c a10 = a(bArr);
        a10.f52683h = d.a(bArr2);
        return a10;
    }

    private static c f(c cVar) {
        try {
            return a(cVar.getEncoded());
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public int c() {
        return this.f52677b;
    }

    protected Object clone() {
        return f(this);
    }

    public synchronized d d() {
        return new d(this.f52677b, e().i());
    }

    h e() {
        return this.f52679d.get(0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f52677b != cVar.f52677b || this.f52678c != cVar.f52678c || this.f52681f != cVar.f52681f || this.f52682g != cVar.f52682g || !this.f52679d.equals(cVar.f52679d)) {
            return false;
        }
        return this.f52680e.equals(cVar.f52680e);
    }

    @Override // sn.g, oo.c
    public synchronized byte[] getEncoded() {
        a a10;
        a10 = a.f().i(0).i(this.f52677b).j(this.f52682g).j(this.f52681f).a(this.f52678c);
        for (h hVar : this.f52679d) {
            a10.c(hVar);
        }
        for (j jVar : this.f52680e) {
            a10.c(jVar);
        }
        return a10.b();
    }

    public int hashCode() {
        long j10 = this.f52681f;
        long j11 = this.f52682g;
        return (((((((((this.f52677b * 31) + (this.f52678c ? 1 : 0)) * 31) + this.f52679d.hashCode()) * 31) + this.f52680e.hashCode()) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) (j11 ^ (j11 >>> 32)));
    }
}
