package g2;

import android.os.Build;
import androidx.work.NetworkType;
import i2.u;
import kotlin.jvm.internal.r;
/* compiled from: ContraintControllers.kt */
/* loaded from: classes.dex */
public final class g extends c<f2.c> {

    /* renamed from: b  reason: collision with root package name */
    private final int f42741b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h2.h<f2.c> tracker) {
        super(tracker);
        r.g(tracker, "tracker");
        this.f42741b = 7;
    }

    @Override // g2.c
    public int b() {
        return this.f42741b;
    }

    @Override // g2.c
    public boolean c(u workSpec) {
        r.g(workSpec, "workSpec");
        NetworkType d10 = workSpec.f44800j.d();
        if (d10 != NetworkType.UNMETERED && (Build.VERSION.SDK_INT < 30 || d10 != NetworkType.TEMPORARILY_UNMETERED)) {
            return false;
        }
        return true;
    }

    @Override // g2.c
    /* renamed from: g */
    public boolean e(f2.c value) {
        r.g(value, "value");
        if (value.a() && !value.b()) {
            return false;
        }
        return true;
    }
}
