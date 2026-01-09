package g5;

import android.app.Activity;
import android.widget.CheckBox;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r0 f43139a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t0 f43140b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CheckBox f43141c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43142d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.misc.l f43143e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Activity f43144f;

    public /* synthetic */ i(r0 r0Var, t0 t0Var, CheckBox checkBox, ArrayList arrayList, com.cv.lufick.common.misc.l lVar, Activity activity) {
        this.f43139a = r0Var;
        this.f43140b = t0Var;
        this.f43141c = checkBox;
        this.f43142d = arrayList;
        this.f43143e = lVar;
        this.f43144f = activity;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f43139a.B0(this.f43140b, this.f43141c, this.f43142d, this.f43143e, this.f43144f, materialDialog, dialogAction);
    }
}
