package g5;

import android.app.Activity;
import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f43556a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f43557b;

    public /* synthetic */ va(Activity activity, String str) {
        this.f43556a = activity;
        this.f43557b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        bb.f(this.f43556a, this.f43557b, view);
    }
}
