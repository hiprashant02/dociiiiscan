package to;

import android.os.Looper;
/* compiled from: MainThreadSupport.java */
/* loaded from: classes5.dex */
public interface g {

    /* compiled from: MainThreadSupport.java */
    /* loaded from: classes5.dex */
    public static class a implements g {

        /* renamed from: a  reason: collision with root package name */
        private final Looper f53218a;

        public a(Looper looper) {
            this.f53218a = looper;
        }

        @Override // to.g
        public boolean a() {
            if (this.f53218a == Looper.myLooper()) {
                return true;
            }
            return false;
        }

        @Override // to.g
        public k b(c cVar) {
            return new e(cVar, this.f53218a, 10);
        }
    }

    boolean a();

    k b(c cVar);
}
