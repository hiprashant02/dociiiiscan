package pb;

import android.content.Context;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private static e f50204a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized e a(Context context) {
        e eVar;
        synchronized (h.class) {
            if (f50204a == null) {
                g gVar = new g(null);
                gVar.b(new n(qb.b0.a(context)));
                f50204a = gVar.a();
            }
            eVar = f50204a;
        }
        return eVar;
    }
}
