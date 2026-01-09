package id;

import android.content.Context;
import hc.q;
/* compiled from: LibraryVersionComponent.java */
/* loaded from: classes2.dex */
public class h {

    /* compiled from: LibraryVersionComponent.java */
    /* loaded from: classes2.dex */
    public interface a<T> {
        String extract(T t10);
    }

    public static hc.c<?> b(String str, String str2) {
        return hc.c.l(f.a(str, str2), f.class);
    }

    public static hc.c<?> c(String str, a<Context> aVar) {
        return hc.c.m(f.class).b(q.k(Context.class)).f(new g(str, aVar)).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f d(String str, a aVar, hc.d dVar) {
        return f.a(str, aVar.extract((Context) dVar.a(Context.class)));
    }
}
