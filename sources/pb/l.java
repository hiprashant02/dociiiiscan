package pb;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
final class l implements b {

    /* renamed from: a  reason: collision with root package name */
    private final u f50207a;

    /* renamed from: b  reason: collision with root package name */
    private final i f50208b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f50209c;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f50210d = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(u uVar, i iVar, Context context) {
        this.f50207a = uVar;
        this.f50208b = iVar;
        this.f50209c = context;
    }

    @Override // pb.b
    public final Task<a> a() {
        return this.f50207a.c(this.f50209c.getPackageName());
    }

    @Override // pb.b
    public final boolean b(a aVar, int i10, Activity activity, int i11) {
        d c10 = d.c(i10);
        if (activity == null) {
            return false;
        }
        return c(aVar, new k(this, activity), c10, i11);
    }

    public final boolean c(a aVar, rb.a aVar2, d dVar, int i10) {
        if (aVar != null && aVar2 != null && dVar != null && aVar.c(dVar) && !aVar.h()) {
            aVar.g();
            aVar2.a(aVar.e(dVar).getIntentSender(), i10, null, 0, 0, 0, null);
            return true;
        }
        return false;
    }
}
