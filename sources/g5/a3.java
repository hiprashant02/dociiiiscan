package g5;

import android.view.View;
import com.cv.docscanner.model.FilterBatchModel;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a3 implements xg.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g3 f42881a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f42882b;

    public /* synthetic */ a3(g3 g3Var, ArrayList arrayList) {
        this.f42881a = g3Var;
        this.f42882b = arrayList;
    }

    @Override // xg.h
    public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
        boolean x10;
        x10 = this.f42881a.x(this.f42882b, view, cVar, (FilterBatchModel) lVar, i10);
        return x10;
    }
}
