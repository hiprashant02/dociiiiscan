package u2;

import android.content.Context;
import java.io.File;
import u2.d;
/* compiled from: Volley.java */
/* loaded from: classes.dex */
public class o {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Volley.java */
    /* loaded from: classes.dex */
    public class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        private File f53322a = null;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f53323b;

        a(Context context) {
            this.f53323b = context;
        }

        @Override // u2.d.c
        public File get() {
            if (this.f53322a == null) {
                this.f53322a = new File(this.f53323b.getCacheDir(), "volley");
            }
            return this.f53322a;
        }
    }

    public static com.android.volley.e a(Context context) {
        return c(context, null);
    }

    private static com.android.volley.e b(Context context, t2.c cVar) {
        com.android.volley.e eVar = new com.android.volley.e(new d(new a(context.getApplicationContext())), cVar);
        eVar.h();
        return eVar;
    }

    public static com.android.volley.e c(Context context, u2.a aVar) {
        b bVar;
        if (aVar == null) {
            bVar = new b(new h());
        } else {
            bVar = new b(aVar);
        }
        return b(context, bVar);
    }
}
