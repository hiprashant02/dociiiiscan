package y5;

import android.widget.CompoundButton;
import y5.a;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a.b f55103a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f55104b;

    public /* synthetic */ h(a.b bVar, a aVar) {
        this.f55103a = bVar;
        this.f55104b = aVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f55103a.t(this.f55104b, compoundButton, z10);
    }
}
