package m3;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import t3.k;
import t3.l;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GifFrameLoader.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final z2.a f48710a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f48711b;

    /* renamed from: c  reason: collision with root package name */
    private final List<b> f48712c;

    /* renamed from: d  reason: collision with root package name */
    final com.bumptech.glide.h f48713d;

    /* renamed from: e  reason: collision with root package name */
    private final d3.d f48714e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f48715f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f48716g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f48717h;

    /* renamed from: i  reason: collision with root package name */
    private com.bumptech.glide.g<Bitmap> f48718i;

    /* renamed from: j  reason: collision with root package name */
    private a f48719j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f48720k;

    /* renamed from: l  reason: collision with root package name */
    private a f48721l;

    /* renamed from: m  reason: collision with root package name */
    private Bitmap f48722m;

    /* renamed from: n  reason: collision with root package name */
    private b3.g<Bitmap> f48723n;

    /* renamed from: o  reason: collision with root package name */
    private a f48724o;

    /* renamed from: p  reason: collision with root package name */
    private int f48725p;

    /* renamed from: q  reason: collision with root package name */
    private int f48726q;

    /* renamed from: r  reason: collision with root package name */
    private int f48727r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes.dex */
    public static class a extends q3.c<Bitmap> {

        /* renamed from: d  reason: collision with root package name */
        private final Handler f48728d;

        /* renamed from: e  reason: collision with root package name */
        final int f48729e;

        /* renamed from: f  reason: collision with root package name */
        private final long f48730f;

        /* renamed from: g  reason: collision with root package name */
        private Bitmap f48731g;

        a(Handler handler, int i10, long j10) {
            this.f48728d = handler;
            this.f48729e = i10;
            this.f48730f = j10;
        }

        Bitmap b() {
            return this.f48731g;
        }

        @Override // q3.h
        /* renamed from: c */
        public void a(Bitmap bitmap, r3.f<? super Bitmap> fVar) {
            this.f48731g = bitmap;
            this.f48728d.sendMessageAtTime(this.f48728d.obtainMessage(1, this), this.f48730f);
        }

        @Override // q3.h
        public void f(Drawable drawable) {
            this.f48731g = null;
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes.dex */
    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                g.this.m((a) message.obj);
                return true;
            } else if (i10 == 2) {
                g.this.f48713d.l((a) message.obj);
                return false;
            } else {
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(com.bumptech.glide.b bVar, z2.a aVar, int i10, int i11, b3.g<Bitmap> gVar, Bitmap bitmap) {
        this(bVar.f(), com.bumptech.glide.b.u(bVar.h()), aVar, null, i(com.bumptech.glide.b.u(bVar.h()), i10, i11), gVar, bitmap);
    }

    private static b3.b g() {
        return new s3.d(Double.valueOf(Math.random()));
    }

    private static com.bumptech.glide.g<Bitmap> i(com.bumptech.glide.h hVar, int i10, int i11) {
        return hVar.c().a(com.bumptech.glide.request.h.w0(com.bumptech.glide.load.engine.i.f9681b).u0(true).o0(true).c0(i10, i11));
    }

    private void l() {
        boolean z10;
        if (this.f48715f && !this.f48716g) {
            if (this.f48717h) {
                if (this.f48724o == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                k.a(z10, "Pending target must be null when starting from the first frame");
                this.f48710a.g();
                this.f48717h = false;
            }
            a aVar = this.f48724o;
            if (aVar != null) {
                this.f48724o = null;
                m(aVar);
                return;
            }
            this.f48716g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.f48710a.f();
            this.f48710a.c();
            this.f48721l = new a(this.f48711b, this.f48710a.h(), uptimeMillis);
            this.f48718i.a(com.bumptech.glide.request.h.x0(g())).P0(this.f48710a).F0(this.f48721l);
        }
    }

    private void n() {
        Bitmap bitmap = this.f48722m;
        if (bitmap != null) {
            this.f48714e.c(bitmap);
            this.f48722m = null;
        }
    }

    private void p() {
        if (this.f48715f) {
            return;
        }
        this.f48715f = true;
        this.f48720k = false;
        l();
    }

    private void q() {
        this.f48715f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f48712c.clear();
        n();
        q();
        a aVar = this.f48719j;
        if (aVar != null) {
            this.f48713d.l(aVar);
            this.f48719j = null;
        }
        a aVar2 = this.f48721l;
        if (aVar2 != null) {
            this.f48713d.l(aVar2);
            this.f48721l = null;
        }
        a aVar3 = this.f48724o;
        if (aVar3 != null) {
            this.f48713d.l(aVar3);
            this.f48724o = null;
        }
        this.f48710a.clear();
        this.f48720k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBuffer b() {
        return this.f48710a.getData().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap c() {
        a aVar = this.f48719j;
        if (aVar != null) {
            return aVar.b();
        }
        return this.f48722m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        a aVar = this.f48719j;
        if (aVar != null) {
            return aVar.f48729e;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap e() {
        return this.f48722m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f48710a.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() {
        return this.f48727r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f48710a.a() + this.f48725p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.f48726q;
    }

    void m(a aVar) {
        this.f48716g = false;
        if (this.f48720k) {
            this.f48711b.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f48715f) {
            if (this.f48717h) {
                this.f48711b.obtainMessage(2, aVar).sendToTarget();
            } else {
                this.f48724o = aVar;
            }
        } else {
            if (aVar.b() != null) {
                n();
                a aVar2 = this.f48719j;
                this.f48719j = aVar;
                for (int size = this.f48712c.size() - 1; size >= 0; size--) {
                    this.f48712c.get(size).a();
                }
                if (aVar2 != null) {
                    this.f48711b.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(b3.g<Bitmap> gVar, Bitmap bitmap) {
        this.f48723n = (b3.g) k.d(gVar);
        this.f48722m = (Bitmap) k.d(bitmap);
        this.f48718i = this.f48718i.a(new com.bumptech.glide.request.h().q0(gVar));
        this.f48725p = l.i(bitmap);
        this.f48726q = bitmap.getWidth();
        this.f48727r = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(b bVar) {
        if (!this.f48720k) {
            if (!this.f48712c.contains(bVar)) {
                boolean isEmpty = this.f48712c.isEmpty();
                this.f48712c.add(bVar);
                if (isEmpty) {
                    p();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(b bVar) {
        this.f48712c.remove(bVar);
        if (this.f48712c.isEmpty()) {
            q();
        }
    }

    g(d3.d dVar, com.bumptech.glide.h hVar, z2.a aVar, Handler handler, com.bumptech.glide.g<Bitmap> gVar, b3.g<Bitmap> gVar2, Bitmap bitmap) {
        this.f48712c = new ArrayList();
        this.f48713d = hVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f48714e = dVar;
        this.f48711b = handler;
        this.f48718i = gVar;
        this.f48710a = aVar;
        o(gVar2, bitmap);
    }
}
