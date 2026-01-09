package g9;

import android.content.Context;
import com.facebook.soloader.l;
import com.facebook.soloader.q;
import com.facebook.soloader.z;
import java.io.File;
/* compiled from: DetectDataAppMove.java */
/* loaded from: classes2.dex */
public class e implements f {

    /* renamed from: a  reason: collision with root package name */
    private final Context f43748a;

    /* renamed from: b  reason: collision with root package name */
    private final a f43749b;

    /* renamed from: c  reason: collision with root package name */
    private final int f43750c;

    public e(Context context, a aVar) {
        this.f43748a = context;
        this.f43749b = aVar;
        this.f43750c = aVar.c();
    }

    private boolean b() {
        String c10 = c();
        if (new File(c10).exists() && this.f43749b.a(c10)) {
            return true;
        }
        return false;
    }

    private String c() {
        return this.f43748a.getApplicationInfo().sourceDir;
    }

    private void d(z[] zVarArr) {
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            z zVar = zVarArr[i10];
            if (zVar instanceof q) {
                zVarArr[i10] = ((q) zVar).b(this.f43748a);
            }
        }
    }

    @Override // g9.f
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, z[] zVarArr) {
        if (b()) {
            d(zVarArr);
            return true;
        } else if (this.f43750c != this.f43749b.c()) {
            l.g("soloader.recovery.DetectDataAppMove", "Context was updated (perhaps by another thread)");
            return true;
        } else {
            return false;
        }
    }
}
