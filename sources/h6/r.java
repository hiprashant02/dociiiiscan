package h6;

import android.view.View;
import android.widget.PopupWindow;
import h6.v;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class r implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.a f44292a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v f44293b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PopupWindow f44294c;

    public /* synthetic */ r(v.a aVar, v vVar, PopupWindow popupWindow) {
        this.f44292a = aVar;
        this.f44293b = vVar;
        this.f44294c = popupWindow;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f44292a.q(this.f44293b, this.f44294c, view);
    }
}
