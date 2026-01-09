package g2;

import android.os.Build;
import androidx.work.NetworkType;
import androidx.work.n;
import i2.u;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: ContraintControllers.kt */
/* loaded from: classes.dex */
public final class e extends c<f2.c> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f42735c = new a(null);

    /* renamed from: d  reason: collision with root package name */
    private static final String f42736d;

    /* renamed from: b  reason: collision with root package name */
    private final int f42737b;

    /* compiled from: ContraintControllers.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    static {
        String i10 = n.i("NetworkMeteredCtrlr");
        r.f(i10, "tagWithPrefix(\"NetworkMeteredCtrlr\")");
        f42736d = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h2.h<f2.c> tracker) {
        super(tracker);
        r.g(tracker, "tracker");
        this.f42737b = 7;
    }

    @Override // g2.c
    public int b() {
        return this.f42737b;
    }

    @Override // g2.c
    public boolean c(u workSpec) {
        r.g(workSpec, "workSpec");
        if (workSpec.f44800j.d() == NetworkType.METERED) {
            return true;
        }
        return false;
    }

    @Override // g2.c
    /* renamed from: g */
    public boolean e(f2.c value) {
        r.g(value, "value");
        if (Build.VERSION.SDK_INT < 26) {
            n.e().a(f42736d, "Metered network constraint is not supported before API 26, only checking for connected state.");
            if (value.a()) {
                return false;
            }
        } else if (value.a() && value.b()) {
            return false;
        }
        return true;
    }
}
