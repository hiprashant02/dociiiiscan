package g2;

import androidx.work.NetworkType;
import androidx.work.n;
import i2.u;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: ContraintControllers.kt */
/* loaded from: classes.dex */
public final class f extends c<f2.c> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f42738c = new a(null);

    /* renamed from: d  reason: collision with root package name */
    private static final String f42739d;

    /* renamed from: b  reason: collision with root package name */
    private final int f42740b;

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
        String i10 = n.i("NetworkNotRoamingCtrlr");
        r.f(i10, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        f42739d = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h2.h<f2.c> tracker) {
        super(tracker);
        r.g(tracker, "tracker");
        this.f42740b = 7;
    }

    @Override // g2.c
    public int b() {
        return this.f42740b;
    }

    @Override // g2.c
    public boolean c(u workSpec) {
        r.g(workSpec, "workSpec");
        if (workSpec.f44800j.d() == NetworkType.NOT_ROAMING) {
            return true;
        }
        return false;
    }

    @Override // g2.c
    /* renamed from: g */
    public boolean e(f2.c value) {
        r.g(value, "value");
        if (value.a() && value.c()) {
            return false;
        }
        return true;
    }
}
