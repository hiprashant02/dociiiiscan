package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.graphics.p0;
import androidx.core.provider.g;
import androidx.emoji2.text.e;
import androidx.emoji2.text.j;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
/* compiled from: FontRequestEmojiCompatConfig.java */
/* loaded from: classes.dex */
public class j extends e.c {

    /* renamed from: j  reason: collision with root package name */
    private static final a f5214j = new a();

    /* compiled from: FontRequestEmojiCompatConfig.java */
    /* loaded from: classes.dex */
    public static class a {
        public Typeface a(Context context, g.b bVar) {
            return androidx.core.provider.g.a(context, null, new g.b[]{bVar});
        }

        public g.a b(Context context, androidx.core.provider.e eVar) {
            return androidx.core.provider.g.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FontRequestEmojiCompatConfig.java */
    /* loaded from: classes.dex */
    public static class b implements e.g {

        /* renamed from: a  reason: collision with root package name */
        private final Context f5215a;

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.provider.e f5216b;

        /* renamed from: c  reason: collision with root package name */
        private final a f5217c;

        /* renamed from: d  reason: collision with root package name */
        private final Object f5218d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private Handler f5219e;

        /* renamed from: f  reason: collision with root package name */
        private Executor f5220f;

        /* renamed from: g  reason: collision with root package name */
        private ThreadPoolExecutor f5221g;

        /* renamed from: h  reason: collision with root package name */
        e.h f5222h;

        /* renamed from: i  reason: collision with root package name */
        private ContentObserver f5223i;

        /* renamed from: j  reason: collision with root package name */
        private Runnable f5224j;

        b(Context context, androidx.core.provider.e eVar, a aVar) {
            androidx.core.util.i.h(context, "Context cannot be null");
            androidx.core.util.i.h(eVar, "FontRequest cannot be null");
            this.f5215a = context.getApplicationContext();
            this.f5216b = eVar;
            this.f5217c = aVar;
        }

        private void b() {
            synchronized (this.f5218d) {
                this.f5222h = null;
                ContentObserver contentObserver = this.f5223i;
                if (contentObserver != null) {
                    this.f5217c.c(this.f5215a, contentObserver);
                    this.f5223i = null;
                }
                Handler handler = this.f5219e;
                if (handler != null) {
                    handler.removeCallbacks(this.f5224j);
                }
                this.f5219e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f5221g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f5220f = null;
                this.f5221g = null;
            }
        }

        private g.b e() {
            try {
                g.a b10 = this.f5217c.b(this.f5215a, this.f5216b);
                if (b10.c() == 0) {
                    g.b[] b11 = b10.b();
                    if (b11 != null && b11.length != 0) {
                        return b11[0];
                    }
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                throw new RuntimeException("fetchFonts failed (" + b10.c() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @Override // androidx.emoji2.text.e.g
        public void a(e.h hVar) {
            androidx.core.util.i.h(hVar, "LoaderCallback cannot be null");
            synchronized (this.f5218d) {
                this.f5222h = hVar;
            }
            d();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c() {
            synchronized (this.f5218d) {
                if (this.f5222h == null) {
                    return;
                }
                try {
                    g.b e10 = e();
                    int b10 = e10.b();
                    if (b10 == 2) {
                        synchronized (this.f5218d) {
                        }
                    }
                    if (b10 == 0) {
                        androidx.core.os.p.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        Typeface a10 = this.f5217c.a(this.f5215a, e10);
                        ByteBuffer f10 = p0.f(this.f5215a, null, e10.d());
                        if (f10 != null && a10 != null) {
                            m b11 = m.b(a10, f10);
                            androidx.core.os.p.b();
                            synchronized (this.f5218d) {
                                e.h hVar = this.f5222h;
                                if (hVar != null) {
                                    hVar.b(b11);
                                }
                            }
                            b();
                            return;
                        }
                        throw new RuntimeException("Unable to open file.");
                    }
                    throw new RuntimeException("fetchFonts result is not OK. (" + b10 + ")");
                } catch (Throwable th2) {
                    synchronized (this.f5218d) {
                        e.h hVar2 = this.f5222h;
                        if (hVar2 != null) {
                            hVar2.a(th2);
                        }
                        b();
                    }
                }
            }
        }

        void d() {
            synchronized (this.f5218d) {
                if (this.f5222h == null) {
                    return;
                }
                if (this.f5220f == null) {
                    ThreadPoolExecutor b10 = androidx.emoji2.text.b.b("emojiCompat");
                    this.f5221g = b10;
                    this.f5220f = b10;
                }
                this.f5220f.execute(new Runnable() { // from class: androidx.emoji2.text.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.b.this.c();
                    }
                });
            }
        }

        public void f(Executor executor) {
            synchronized (this.f5218d) {
                this.f5220f = executor;
            }
        }
    }

    public j(Context context, androidx.core.provider.e eVar) {
        super(new b(context, eVar, f5214j));
    }

    public j c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
