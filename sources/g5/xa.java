package g5;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f43614a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43615b;

    public /* synthetic */ xa(Activity activity, ArrayList arrayList) {
        this.f43614a = activity;
        this.f43615b = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        bb.o(this.f43614a, this.f43615b);
    }
}
