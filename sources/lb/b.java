package lb;

import com.google.android.material.sidesheet.SideSheetBehavior;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f48455a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f48456b;

    public /* synthetic */ b(SideSheetBehavior sideSheetBehavior, int i10) {
        this.f48455a = sideSheetBehavior;
        this.f48456b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f48455a.G(this.f48456b);
    }
}
