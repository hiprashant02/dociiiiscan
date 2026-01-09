package g5;

import android.view.View;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g3 f42930a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f42931b;

    public /* synthetic */ c3(g3 g3Var, ArrayList arrayList) {
        this.f42930a = g3Var;
        this.f42931b = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f42930a.z(this.f42931b, view);
    }
}
