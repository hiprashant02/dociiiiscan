package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.c;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
/* compiled from: DeferrableSurfaces.java */
/* loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeferrableSurfaces.java */
    /* loaded from: classes.dex */
    public class a implements z.c<List<Surface>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f3008a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c.a f3009b;

        a(boolean z10, c.a aVar) {
            this.f3008a = z10;
            this.f3009b = aVar;
        }

        @Override // z.c
        public void a(Throwable th2) {
            if (th2 instanceof TimeoutException) {
                this.f3009b.f(th2);
            } else {
                this.f3009b.c(Collections.emptyList());
            }
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(List<Surface> list) {
            androidx.core.util.i.g(list);
            ArrayList arrayList = new ArrayList(list);
            if (this.f3008a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f3009b.c(arrayList);
        }
    }

    public static void c(List<DeferrableSurface> list) {
        for (DeferrableSurface deferrableSurface : list) {
            deferrableSurface.e();
        }
    }

    public static void d(List<DeferrableSurface> list) {
        if (!list.isEmpty()) {
            int i10 = 0;
            do {
                try {
                    list.get(i10).l();
                    i10++;
                } catch (DeferrableSurface.SurfaceClosedException e10) {
                    for (int i11 = i10 - 1; i11 >= 0; i11--) {
                        list.get(i11).e();
                    }
                    throw e10;
                }
            } while (i10 < list.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object f(final com.google.common.util.concurrent.f fVar, Executor executor, boolean z10, Collection collection, c.a aVar) {
        aVar.a(new Runnable() { // from class: androidx.camera.core.impl.m0
            @Override // java.lang.Runnable
            public final void run() {
                com.google.common.util.concurrent.f.this.cancel(true);
            }
        }, executor);
        z.n.j(fVar, new a(z10, aVar), executor);
        return "surfaceList[" + collection + b9.i.f23668e;
    }

    public static com.google.common.util.concurrent.f<List<Surface>> g(final Collection<DeferrableSurface> collection, final boolean z10, long j10, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        for (DeferrableSurface deferrableSurface : collection) {
            arrayList.add(z.n.B(deferrableSurface.j()));
        }
        final com.google.common.util.concurrent.f z11 = z.n.z(j10, scheduledExecutorService, z.n.F(arrayList));
        return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.core.impl.n0
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object f10;
                f10 = o0.f(com.google.common.util.concurrent.f.this, executor, z10, collection, aVar);
                return f10;
            }
        });
    }
}
