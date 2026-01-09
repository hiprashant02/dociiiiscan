package g5;

import android.app.Activity;
import com.google.android.ump.ConsentInformation;
import g5.d6;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a6 implements ConsentInformation.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d6 f42887a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f42888b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d6.a f42889c;

    public /* synthetic */ a6(d6 d6Var, Activity activity, d6.a aVar) {
        this.f42887a = d6Var;
        this.f42888b = activity;
        this.f42889c = aVar;
    }

    @Override // com.google.android.ump.ConsentInformation.b
    public final void onConsentInfoUpdateSuccess() {
        d6.a(this.f42887a, this.f42888b, this.f42889c);
    }
}
