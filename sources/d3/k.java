package d3;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* compiled from: LruBitmapPool.java */
/* loaded from: classes.dex */
public class k implements d {

    /* renamed from: k  reason: collision with root package name */
    private static final Bitmap.Config f41294k = Bitmap.Config.ARGB_8888;

    /* renamed from: a  reason: collision with root package name */
    private final l f41295a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Bitmap.Config> f41296b;

    /* renamed from: c  reason: collision with root package name */
    private final long f41297c;

    /* renamed from: d  reason: collision with root package name */
    private final a f41298d;

    /* renamed from: e  reason: collision with root package name */
    private long f41299e;

    /* renamed from: f  reason: collision with root package name */
    private long f41300f;

    /* renamed from: g  reason: collision with root package name */
    private int f41301g;

    /* renamed from: h  reason: collision with root package name */
    private int f41302h;

    /* renamed from: i  reason: collision with root package name */
    private int f41303i;

    /* renamed from: j  reason: collision with root package name */
    private int f41304j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    k(long j10, l lVar, Set<Bitmap.Config> set) {
        this.f41297c = j10;
        this.f41299e = j10;
        this.f41295a = lVar;
        this.f41296b = set;
        this.f41298d = new b();
    }

    private static void f(Bitmap.Config config) {
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT >= 26) {
            config2 = Bitmap.Config.HARDWARE;
            if (config != config2) {
                return;
            }
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    private static Bitmap g(int i10, int i11, Bitmap.Config config) {
        if (config == null) {
            config = f41294k;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    private void i() {
        Log.v("LruBitmapPool", "Hits=" + this.f41301g + ", misses=" + this.f41302h + ", puts=" + this.f41303i + ", evictions=" + this.f41304j + ", currentSize=" + this.f41300f + ", maxSize=" + this.f41299e + "\nStrategy=" + this.f41295a);
    }

    private void j() {
        q(this.f41299e);
    }

    private static Set<Bitmap.Config> k() {
        Bitmap.Config config;
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i10 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i10 >= 26) {
            config = Bitmap.Config.HARDWARE;
            hashSet.remove(config);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static l l() {
        return new o();
    }

    private synchronized Bitmap m(int i10, int i11, Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap d10;
        f(config);
        l lVar = this.f41295a;
        if (config != null) {
            config2 = config;
        } else {
            config2 = f41294k;
        }
        d10 = lVar.d(i10, i11, config2);
        if (d10 == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=" + this.f41295a.b(i10, i11, config));
            }
            this.f41302h++;
        } else {
            this.f41301g++;
            this.f41300f -= this.f41295a.e(d10);
            this.f41298d.a(d10);
            p(d10);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=" + this.f41295a.b(i10, i11, config));
        }
        h();
        return d10;
    }

    private static void o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        o(bitmap);
    }

    private synchronized void q(long j10) {
        while (this.f41300f > j10) {
            Bitmap removeLast = this.f41295a.removeLast();
            if (removeLast == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    i();
                }
                this.f41300f = 0L;
                return;
            }
            this.f41298d.a(removeLast);
            this.f41300f -= this.f41295a.e(removeLast);
            this.f41304j++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + this.f41295a.a(removeLast));
            }
            h();
            removeLast.recycle();
        }
    }

    @Override // d3.d
    public void a(int i10) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i10);
        }
        if (i10 < 40 && i10 < 20) {
            if (i10 >= 20 || i10 == 15) {
                q(n() / 2);
                return;
            }
            return;
        }
        b();
    }

    @Override // d3.d
    public void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        q(0L);
    }

    @Override // d3.d
    public synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap != null) {
                if (!bitmap.isRecycled()) {
                    if (bitmap.isMutable() && this.f41295a.e(bitmap) <= this.f41299e && this.f41296b.contains(bitmap.getConfig())) {
                        int e10 = this.f41295a.e(bitmap);
                        this.f41295a.c(bitmap);
                        this.f41298d.b(bitmap);
                        this.f41303i++;
                        this.f41300f += e10;
                        if (Log.isLoggable("LruBitmapPool", 2)) {
                            Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f41295a.a(bitmap));
                        }
                        h();
                        j();
                        return;
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f41295a.a(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f41296b.contains(bitmap.getConfig()));
                    }
                    bitmap.recycle();
                    return;
                }
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            throw new NullPointerException("Bitmap must not be null");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // d3.d
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        Bitmap m10 = m(i10, i11, config);
        if (m10 != null) {
            m10.eraseColor(0);
            return m10;
        }
        return g(i10, i11, config);
    }

    @Override // d3.d
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        Bitmap m10 = m(i10, i11, config);
        if (m10 == null) {
            return g(i10, i11, config);
        }
        return m10;
    }

    public long n() {
        return this.f41299e;
    }

    public k(long j10) {
        this(j10, l(), k());
    }

    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes.dex */
    private static final class b implements a {
        b() {
        }

        @Override // d3.k.a
        public void a(Bitmap bitmap) {
        }

        @Override // d3.k.a
        public void b(Bitmap bitmap) {
        }
    }
}
