package g5;

import android.app.Activity;
import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f43584a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f43585b;

    public /* synthetic */ wa(Activity activity, String str) {
        this.f43584a = activity;
        this.f43585b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        bb.q(this.f43584a, this.f43585b);
    }
}
