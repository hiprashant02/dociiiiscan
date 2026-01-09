package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* compiled from: CameraCaptureCallbacks.java */
/* loaded from: classes.dex */
public final class n {

    /* compiled from: CameraCaptureCallbacks.java */
    /* loaded from: classes.dex */
    public static final class a extends m {

        /* renamed from: a  reason: collision with root package name */
        private final List<m> f3003a = new ArrayList();

        a(List<m> list) {
            for (m mVar : list) {
                if (!(mVar instanceof b)) {
                    this.f3003a.add(mVar);
                }
            }
        }

        @Override // androidx.camera.core.impl.m
        public void a(int i10) {
            for (m mVar : this.f3003a) {
                mVar.a(i10);
            }
        }

        @Override // androidx.camera.core.impl.m
        public void b(int i10, o oVar) {
            for (m mVar : this.f3003a) {
                mVar.b(i10, oVar);
            }
        }

        @Override // androidx.camera.core.impl.m
        public void c(int i10, CameraCaptureFailure cameraCaptureFailure) {
            for (m mVar : this.f3003a) {
                mVar.c(i10, cameraCaptureFailure);
            }
        }

        @Override // androidx.camera.core.impl.m
        public void d(int i10, int i11) {
            for (m mVar : this.f3003a) {
                mVar.d(i10, i11);
            }
        }

        @Override // androidx.camera.core.impl.m
        public void e(int i10) {
            for (m mVar : this.f3003a) {
                mVar.e(i10);
            }
        }

        public List<m> f() {
            return this.f3003a;
        }
    }

    static m a(List<m> list) {
        if (list.isEmpty()) {
            return c();
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        return new a(list);
    }

    public static m b(m... mVarArr) {
        return a(Arrays.asList(mVarArr));
    }

    public static m c() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraCaptureCallbacks.java */
    /* loaded from: classes.dex */
    public static final class b extends m {
        b() {
        }

        @Override // androidx.camera.core.impl.m
        public void e(int i10) {
        }

        @Override // androidx.camera.core.impl.m
        public void b(int i10, o oVar) {
        }

        @Override // androidx.camera.core.impl.m
        public void c(int i10, CameraCaptureFailure cameraCaptureFailure) {
        }
    }
}
