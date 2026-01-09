package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Size;
import androidx.camera.camera2.internal.s0;
import androidx.camera.core.CameraState;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: Camera2CameraInfoImpl.java */
/* loaded from: classes.dex */
public final class s0 implements androidx.camera.core.impl.w {

    /* renamed from: a  reason: collision with root package name */
    private final String f2481a;

    /* renamed from: b  reason: collision with root package name */
    private final q.c0 f2482b;

    /* renamed from: c  reason: collision with root package name */
    private final v.h f2483c;

    /* renamed from: e  reason: collision with root package name */
    private v f2485e;

    /* renamed from: h  reason: collision with root package name */
    private final a<CameraState> f2488h;

    /* renamed from: j  reason: collision with root package name */
    private final androidx.camera.core.impl.v1 f2490j;

    /* renamed from: k  reason: collision with root package name */
    private final androidx.camera.core.impl.p0 f2491k;

    /* renamed from: l  reason: collision with root package name */
    private final q.r0 f2492l;

    /* renamed from: d  reason: collision with root package name */
    private final Object f2484d = new Object();

    /* renamed from: f  reason: collision with root package name */
    private a<Integer> f2486f = null;

    /* renamed from: g  reason: collision with root package name */
    private a<androidx.camera.core.v2> f2487g = null;

    /* renamed from: i  reason: collision with root package name */
    private List<Pair<androidx.camera.core.impl.m, Executor>> f2489i = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CameraInfoImpl.java */
    /* loaded from: classes.dex */
    public static class a<T> extends androidx.lifecycle.r<T> {

        /* renamed from: m  reason: collision with root package name */
        private LiveData<T> f2493m;

        /* renamed from: n  reason: collision with root package name */
        private final T f2494n;

        a(T t10) {
            this.f2494n = t10;
        }

        @Override // androidx.lifecycle.LiveData
        public T f() {
            LiveData<T> liveData = this.f2493m;
            if (liveData == null) {
                return this.f2494n;
            }
            return liveData.f();
        }

        @Override // androidx.lifecycle.r
        public <S> void p(LiveData<S> liveData, androidx.lifecycle.u<? super S> uVar) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void r(LiveData<T> liveData) {
            LiveData liveData2 = (LiveData<T>) this.f2493m;
            if (liveData2 != null) {
                super.q(liveData2);
            }
            this.f2493m = liveData;
            super.p(liveData, new androidx.lifecycle.u() { // from class: androidx.camera.camera2.internal.r0
                @Override // androidx.lifecycle.u
                public final void a(Object obj) {
                    s0.a.this.o(obj);
                }
            });
        }
    }

    public s0(String str, q.r0 r0Var) {
        String str2 = (String) androidx.core.util.i.g(str);
        this.f2481a = str2;
        this.f2492l = r0Var;
        q.c0 c10 = r0Var.c(str2);
        this.f2482b = c10;
        this.f2483c = new v.h(this);
        androidx.camera.core.impl.v1 a10 = androidx.camera.camera2.internal.compat.quirk.a.a(str, c10);
        this.f2490j = a10;
        this.f2491k = new f2(str, a10);
        this.f2488h = new a<>(CameraState.a(CameraState.Type.CLOSED));
    }

    private void q() {
        r();
    }

    private void r() {
        String str;
        int o10 = o();
        if (o10 != 0) {
            if (o10 != 1) {
                if (o10 != 2) {
                    if (o10 != 3) {
                        if (o10 != 4) {
                            str = "Unknown value: " + o10;
                        } else {
                            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
                        }
                    } else {
                        str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
                    }
                } else {
                    str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
                }
            } else {
                str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
            }
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        }
        androidx.camera.core.n1.e("Camera2CameraInfo", "Device Level: " + str);
    }

    @Override // androidx.camera.core.s
    public int a() {
        return k(0);
    }

    @Override // androidx.camera.core.impl.w
    public String b() {
        return this.f2481a;
    }

    @Override // androidx.camera.core.impl.w
    public void c(Executor executor, androidx.camera.core.impl.m mVar) {
        synchronized (this.f2484d) {
            v vVar = this.f2485e;
            if (vVar == null) {
                if (this.f2489i == null) {
                    this.f2489i = new ArrayList();
                }
                this.f2489i.add(new Pair<>(mVar, executor));
                return;
            }
            vVar.x(executor, mVar);
        }
    }

    @Override // androidx.camera.core.s
    public int d() {
        boolean z10;
        Integer num = (Integer) this.f2482b.a(CameraCharacteristics.LENS_FACING);
        if (num != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.b(z10, "Unable to get the lens facing of the camera.");
        return d4.a(num.intValue());
    }

    @Override // androidx.camera.core.impl.w
    public List<Size> e(int i10) {
        Size[] a10 = this.f2482b.b().a(i10);
        if (a10 != null) {
            return Arrays.asList(a10);
        }
        return Collections.emptyList();
    }

    @Override // androidx.camera.core.impl.w
    public androidx.camera.core.impl.v1 f() {
        return this.f2490j;
    }

    @Override // androidx.camera.core.impl.w
    public List<Size> g(int i10) {
        Size[] c10 = this.f2482b.b().c(i10);
        if (c10 != null) {
            return Arrays.asList(c10);
        }
        return Collections.emptyList();
    }

    @Override // androidx.camera.core.impl.w
    public void h(androidx.camera.core.impl.m mVar) {
        synchronized (this.f2484d) {
            v vVar = this.f2485e;
            if (vVar == null) {
                List<Pair<androidx.camera.core.impl.m, Executor>> list = this.f2489i;
                if (list == null) {
                    return;
                }
                Iterator<Pair<androidx.camera.core.impl.m, Executor>> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (it2.next().first == mVar) {
                        it2.remove();
                    }
                }
                return;
            }
            vVar.i0(mVar);
        }
    }

    @Override // androidx.camera.core.s
    public String j() {
        if (o() == 2) {
            return "androidx.camera.camera2.legacy";
        }
        return "androidx.camera.camera2";
    }

    @Override // androidx.camera.core.s
    public int k(int i10) {
        int n10 = n();
        int b10 = y.b.b(i10);
        boolean z10 = true;
        if (1 != d()) {
            z10 = false;
        }
        return y.b.a(b10, n10, z10);
    }

    public v.h l() {
        return this.f2483c;
    }

    public q.c0 m() {
        return this.f2482b;
    }

    int n() {
        Integer num = (Integer) this.f2482b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        androidx.core.util.i.g(num);
        return num.intValue();
    }

    int o() {
        Integer num = (Integer) this.f2482b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        androidx.core.util.i.g(num);
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(v vVar) {
        synchronized (this.f2484d) {
            this.f2485e = vVar;
            a<androidx.camera.core.v2> aVar = this.f2487g;
            if (aVar != null) {
                aVar.r(vVar.P().e());
            }
            a<Integer> aVar2 = this.f2486f;
            if (aVar2 != null) {
                aVar2.r(this.f2485e.N().f());
            }
            List<Pair<androidx.camera.core.impl.m, Executor>> list = this.f2489i;
            if (list != null) {
                for (Pair<androidx.camera.core.impl.m, Executor> pair : list) {
                    this.f2485e.x((Executor) pair.second, (androidx.camera.core.impl.m) pair.first);
                }
                this.f2489i = null;
            }
        }
        q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(LiveData<CameraState> liveData) {
        this.f2488h.r(liveData);
    }
}
