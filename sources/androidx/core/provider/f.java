package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.core.provider.g;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FontRequestWorker.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    static final androidx.collection.f<String, Typeface> f4710a = new androidx.collection.f<>(16);

    /* renamed from: b  reason: collision with root package name */
    private static final ExecutorService f4711b = h.a("fonts-androidx", 10, 10000);

    /* renamed from: c  reason: collision with root package name */
    static final Object f4712c = new Object();

    /* renamed from: d  reason: collision with root package name */
    static final androidx.collection.h<String, ArrayList<androidx.core.util.a<e>>> f4713d = new androidx.collection.h<>();

    /* compiled from: FontRequestWorker.java */
    /* loaded from: classes.dex */
    class a implements Callable<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4714a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f4715b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ androidx.core.provider.e f4716c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f4717d;

        a(String str, Context context, androidx.core.provider.e eVar, int i10) {
            this.f4714a = str;
            this.f4715b = context;
            this.f4716c = eVar;
            this.f4717d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public e call() {
            return f.c(this.f4714a, this.f4715b, this.f4716c, this.f4717d);
        }
    }

    /* compiled from: FontRequestWorker.java */
    /* loaded from: classes.dex */
    class b implements androidx.core.util.a<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.core.provider.a f4718a;

        b(androidx.core.provider.a aVar) {
            this.f4718a = aVar;
        }

        @Override // androidx.core.util.a
        /* renamed from: a */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f4718a.b(eVar);
        }
    }

    /* compiled from: FontRequestWorker.java */
    /* loaded from: classes.dex */
    class c implements Callable<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4719a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f4720b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ androidx.core.provider.e f4721c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f4722d;

        c(String str, Context context, androidx.core.provider.e eVar, int i10) {
            this.f4719a = str;
            this.f4720b = context;
            this.f4721c = eVar;
            this.f4722d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public e call() {
            try {
                return f.c(this.f4719a, this.f4720b, this.f4721c, this.f4722d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* compiled from: FontRequestWorker.java */
    /* loaded from: classes.dex */
    class d implements androidx.core.util.a<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4723a;

        d(String str) {
            this.f4723a = str;
        }

        @Override // androidx.core.util.a
        /* renamed from: a */
        public void accept(e eVar) {
            synchronized (f.f4712c) {
                androidx.collection.h<String, ArrayList<androidx.core.util.a<e>>> hVar = f.f4713d;
                ArrayList<androidx.core.util.a<e>> arrayList = hVar.get(this.f4723a);
                if (arrayList == null) {
                    return;
                }
                hVar.remove(this.f4723a);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    arrayList.get(i10).accept(eVar);
                }
            }
        }
    }

    private static String a(androidx.core.provider.e eVar, int i10) {
        return eVar.d() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + i10;
    }

    private static int b(g.a aVar) {
        int i10 = 1;
        if (aVar.c() != 0) {
            if (aVar.c() != 1) {
                return -3;
            }
            return -2;
        }
        g.b[] b10 = aVar.b();
        if (b10 != null && b10.length != 0) {
            i10 = 0;
            for (g.b bVar : b10) {
                int b11 = bVar.b();
                if (b11 != 0) {
                    if (b11 < 0) {
                        return -3;
                    }
                    return b11;
                }
            }
        }
        return i10;
    }

    static e c(String str, Context context, androidx.core.provider.e eVar, int i10) {
        androidx.collection.f<String, Typeface> fVar = f4710a;
        Typeface typeface = fVar.get(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            g.a e10 = androidx.core.provider.d.e(context, eVar, null);
            int b10 = b(e10);
            if (b10 != 0) {
                return new e(b10);
            }
            Typeface b11 = androidx.core.graphics.f.b(context, null, e10.b(), i10);
            if (b11 != null) {
                fVar.put(str, b11);
                return new e(b11);
            }
            return new e(-3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Typeface d(Context context, androidx.core.provider.e eVar, int i10, Executor executor, androidx.core.provider.a aVar) {
        String a10 = a(eVar, i10);
        Typeface typeface = f4710a.get(a10);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f4712c) {
            androidx.collection.h<String, ArrayList<androidx.core.util.a<e>>> hVar = f4713d;
            ArrayList<androidx.core.util.a<e>> arrayList = hVar.get(a10);
            if (arrayList != null) {
                arrayList.add(bVar);
                return null;
            }
            ArrayList<androidx.core.util.a<e>> arrayList2 = new ArrayList<>();
            arrayList2.add(bVar);
            hVar.put(a10, arrayList2);
            c cVar = new c(a10, context, eVar, i10);
            if (executor == null) {
                executor = f4711b;
            }
            h.b(executor, cVar, new d(a10));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Typeface e(Context context, androidx.core.provider.e eVar, androidx.core.provider.a aVar, int i10, int i11) {
        String a10 = a(eVar, i10);
        Typeface typeface = f4710a.get(a10);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        } else if (i11 == -1) {
            e c10 = c(a10, context, eVar, i10);
            aVar.b(c10);
            return c10.f4724a;
        } else {
            try {
                e eVar2 = (e) h.c(f4711b, new a(a10, context, eVar, i10), i11);
                aVar.b(eVar2);
                return eVar2.f4724a;
            } catch (InterruptedException unused) {
                aVar.b(new e(-3));
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FontRequestWorker.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        final Typeface f4724a;

        /* renamed from: b  reason: collision with root package name */
        final int f4725b;

        e(int i10) {
            this.f4724a = null;
            this.f4725b = i10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a() {
            if (this.f4725b == 0) {
                return true;
            }
            return false;
        }

        e(Typeface typeface) {
            this.f4724a = typeface;
            this.f4725b = 0;
        }
    }
}
