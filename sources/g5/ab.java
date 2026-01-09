package g5;

import android.app.Activity;
import android.view.View;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.model.HelpVideoDialogModel;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab implements xg.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialDialog f42892a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f42893b;

    public /* synthetic */ ab(MaterialDialog materialDialog, Activity activity) {
        this.f42892a = materialDialog;
        this.f42893b = activity;
    }

    @Override // xg.h
    public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
        boolean n10;
        n10 = bb.n(this.f42892a, this.f42893b, view, cVar, (HelpVideoDialogModel) lVar, i10);
        return n10;
    }
}
