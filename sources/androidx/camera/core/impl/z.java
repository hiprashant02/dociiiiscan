package androidx.camera.core.impl;

import androidx.camera.core.c2;
import androidx.camera.core.impl.CameraValidator;
/* compiled from: CameraProviderInitRetryPolicy.java */
/* loaded from: classes.dex */
public final class z implements a2 {

    /* renamed from: d  reason: collision with root package name */
    private final androidx.camera.core.c2 f3140d;

    /* compiled from: CameraProviderInitRetryPolicy.java */
    /* loaded from: classes.dex */
    class a implements androidx.camera.core.c2 {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ long f3141d;

        a(long j10) {
            this.f3141d = j10;
        }

        @Override // androidx.camera.core.c2
        public long a() {
            return this.f3141d;
        }

        @Override // androidx.camera.core.c2
        public c2.c b(c2.b bVar) {
            if (bVar.getStatus() == 1) {
                return c2.c.f2732d;
            }
            return c2.c.f2733e;
        }
    }

    /* compiled from: CameraProviderInitRetryPolicy.java */
    /* loaded from: classes.dex */
    public static final class b implements a2 {

        /* renamed from: d  reason: collision with root package name */
        private final androidx.camera.core.c2 f3143d;

        public b(long j10) {
            this.f3143d = new z(j10);
        }

        @Override // androidx.camera.core.c2
        public long a() {
            return this.f3143d.a();
        }

        @Override // androidx.camera.core.c2
        public c2.c b(c2.b bVar) {
            if (!this.f3143d.b(bVar).d()) {
                Throwable a10 = bVar.a();
                if (a10 instanceof CameraValidator.CameraIdListIncorrectException) {
                    androidx.camera.core.n1.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                    if (((CameraValidator.CameraIdListIncorrectException) a10).a() > 0) {
                        return c2.c.f2735g;
                    }
                }
                return c2.c.f2732d;
            }
            return c2.c.f2733e;
        }

        @Override // androidx.camera.core.impl.a2
        public androidx.camera.core.c2 c(long j10) {
            return new b(j10);
        }
    }

    public z(long j10) {
        this.f3140d = new j2(j10, new a(j10));
    }

    @Override // androidx.camera.core.c2
    public long a() {
        return this.f3140d.a();
    }

    @Override // androidx.camera.core.c2
    public c2.c b(c2.b bVar) {
        return this.f3140d.b(bVar);
    }

    @Override // androidx.camera.core.impl.a2
    public androidx.camera.core.c2 c(long j10) {
        return new z(j10);
    }
}
