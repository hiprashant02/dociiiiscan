package u2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/* compiled from: ByteArrayPool.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: e  reason: collision with root package name */
    protected static final Comparator<byte[]> f53283e = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<byte[]> f53284a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<byte[]> f53285b = new ArrayList(64);

    /* renamed from: c  reason: collision with root package name */
    private int f53286c = 0;

    /* renamed from: d  reason: collision with root package name */
    private final int f53287d;

    /* compiled from: ByteArrayPool.java */
    /* loaded from: classes.dex */
    class a implements Comparator<byte[]> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public c(int i10) {
        this.f53287d = i10;
    }

    private synchronized void c() {
        while (this.f53286c > this.f53287d) {
            byte[] remove = this.f53284a.remove(0);
            this.f53285b.remove(remove);
            this.f53286c -= remove.length;
        }
    }

    public synchronized byte[] a(int i10) {
        for (int i11 = 0; i11 < this.f53285b.size(); i11++) {
            byte[] bArr = this.f53285b.get(i11);
            if (bArr.length >= i10) {
                this.f53286c -= bArr.length;
                this.f53285b.remove(i11);
                this.f53284a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i10];
    }

    public synchronized void b(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f53287d) {
                this.f53284a.add(bArr);
                int binarySearch = Collections.binarySearch(this.f53285b, bArr, f53283e);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                this.f53285b.add(binarySearch, bArr);
                this.f53286c += bArr.length;
                c();
            }
        }
    }
}
