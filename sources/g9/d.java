package g9;

import android.content.Context;
/* compiled from: DefaultRecoveryStrategyFactory.java */
/* loaded from: classes2.dex */
public class d implements g {

    /* renamed from: a  reason: collision with root package name */
    private final Context f43746a;

    /* renamed from: b  reason: collision with root package name */
    private final a f43747b;

    public d(Context context) {
        this.f43746a = context;
        a aVar = new a(5);
        this.f43747b = aVar;
        aVar.a(context.getApplicationInfo().sourceDir);
    }

    @Override // g9.g
    public f get() {
        return new c(new j(), new e(this.f43746a, this.f43747b), new h(), new i(), new j(), new b(this.f43746a, this.f43747b));
    }
}
