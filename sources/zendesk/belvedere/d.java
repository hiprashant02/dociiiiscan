package zendesk.belvedere;

import android.os.Handler;
import android.os.Looper;
/* compiled from: Callback.java */
/* loaded from: classes5.dex */
public abstract class d<E> {
    private boolean canceled = false;

    /* compiled from: Callback.java */
    /* loaded from: classes5.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f55932a;

        a(Object obj) {
            this.f55932a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            d.this.success(this.f55932a);
        }
    }

    public void cancel() {
        this.canceled = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void internalSuccess(E e10) {
        if (!this.canceled) {
            new Handler(Looper.getMainLooper()).post(new a(e10));
        }
    }

    public abstract void success(E e10);
}
