package j5;

import android.view.View;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.lufick.common.helper.u4;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements MaterialDialog.j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f46957a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u4 f46958b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.p f46959c;

    public /* synthetic */ q(s sVar, u4 u4Var, com.cv.lufick.common.model.p pVar) {
        this.f46957a = sVar;
        this.f46958b = u4Var;
        this.f46959c = pVar;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.j
    public final boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        boolean v10;
        v10 = this.f46957a.v(this.f46958b, this.f46959c, materialDialog, view, i10, charSequence);
        return v10;
    }
}
