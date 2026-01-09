package y5;

import android.widget.CompoundButton;
import y5.a;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a.b f55098a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f55099b;

    public /* synthetic */ e(a.b bVar, a aVar) {
        this.f55098a = bVar;
        this.f55099b = aVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f55098a.q(this.f55099b, compoundButton, z10);
    }
}
