package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.provider.f;
import androidx.core.provider.g;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CallbackWithHandler.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final g.c f4695a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f4696b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CallbackWithHandler.java */
    /* renamed from: androidx.core.provider.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0054a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g.c f4697a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Typeface f4698b;

        RunnableC0054a(g.c cVar, Typeface typeface) {
            this.f4697a = cVar;
            this.f4698b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4697a.b(this.f4698b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CallbackWithHandler.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g.c f4700a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f4701b;

        b(g.c cVar, int i10) {
            this.f4700a = cVar;
            this.f4701b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4700a.a(this.f4701b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(g.c cVar, Handler handler) {
        this.f4695a = cVar;
        this.f4696b = handler;
    }

    private void a(int i10) {
        this.f4696b.post(new b(this.f4695a, i10));
    }

    private void c(Typeface typeface) {
        this.f4696b.post(new RunnableC0054a(this.f4695a, typeface));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f4724a);
        } else {
            a(eVar.f4725b);
        }
    }
}
