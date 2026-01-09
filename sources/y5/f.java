package y5;

import android.widget.CompoundButton;
import y5.a;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a.b f55100a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f55101b;

    public /* synthetic */ f(a.b bVar, a aVar) {
        this.f55100a = bVar;
        this.f55101b = aVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f55100a.r(this.f55101b, compoundButton, z10);
    }
}
