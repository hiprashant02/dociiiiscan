package lb;

import android.view.View;
import androidx.core.view.accessibility.b0;
import com.google.android.material.sidesheet.SideSheetBehavior;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements b0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f48453a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f48454b;

    public /* synthetic */ a(SideSheetBehavior sideSheetBehavior, int i10) {
        this.f48453a = sideSheetBehavior;
        this.f48454b = i10;
    }

    @Override // androidx.core.view.accessibility.b0
    public final boolean a(View view, b0.a aVar) {
        boolean F;
        F = this.f48453a.F(this.f48454b, view, aVar);
        return F;
    }
}
