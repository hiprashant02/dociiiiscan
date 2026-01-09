package l7;

import android.graphics.Bitmap;
import android.util.LruCache;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: BitmapMemoryCache.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private static final a f48315b = new a();

    /* renamed from: c  reason: collision with root package name */
    private static final Lock f48316c = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    private LruCache<f7.a, LinkedHashSet<Bitmap>> f48317a = new C0619a(Math.min((int) (Runtime.getRuntime().maxMemory() / 10), 2147483646));

    /* compiled from: BitmapMemoryCache.java */
    /* renamed from: l7.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0619a extends LruCache<f7.a, LinkedHashSet<Bitmap>> {
        C0619a(int i10) {
            super(i10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a */
        public int sizeOf(f7.a aVar, LinkedHashSet<Bitmap> linkedHashSet) {
            return aVar.f42536a * aVar.f42537b * linkedHashSet.size() * 4;
        }
    }

    private a() {
    }

    public static a c() {
        return f48315b;
    }

    public Bitmap a(int i10, int i11, Bitmap.Config config) {
        return b(new f7.a(i10, i11, config));
    }

    public Bitmap b(f7.a aVar) {
        int i10;
        Bitmap d10 = d(aVar);
        if (d10 == null) {
            int i11 = aVar.f42536a;
            if (i11 > 0 && (i10 = aVar.f42537b) > 0) {
                return Bitmap.createBitmap(i11, i10, aVar.f42538c);
            }
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
        }
        d10.eraseColor(0);
        return d10;
    }

    public Bitmap d(f7.a aVar) {
        return null;
    }

    public a e(Bitmap bitmap) {
        return this;
    }
}
