package g2;

import android.os.Build;
import androidx.work.NetworkType;
import i2.u;
import kotlin.jvm.internal.r;
/* compiled from: ContraintControllers.kt */
/* loaded from: classes.dex */
public final class d extends c<f2.c> {

    /* renamed from: b  reason: collision with root package name */
    private final int f42734b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h2.h<f2.c> tracker) {
        super(tracker);
        r.g(tracker, "tracker");
        this.f42734b = 7;
    }

    @Override // g2.c
    public int b() {
        return this.f42734b;
    }

    @Override // g2.c
    public boolean c(u workSpec) {
        r.g(workSpec, "workSpec");
        if (workSpec.f44800j.d() == NetworkType.CONNECTED) {
            return true;
        }
        return false;
    }

    @Override // g2.c
    /* renamed from: g */
    public boolean e(f2.c value) {
        r.g(value, "value");
        if (Build.VERSION.SDK_INT >= 26) {
            if (!value.a() || !value.d()) {
                return true;
            }
        } else if (!value.a()) {
            return true;
        }
        return false;
    }
}
