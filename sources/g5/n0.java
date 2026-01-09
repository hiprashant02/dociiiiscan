package g5;

import android.app.Activity;
import android.widget.CheckBox;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n0 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r0 f43254a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CheckBox f43255b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43256c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Activity f43257d;

    public /* synthetic */ n0(r0 r0Var, CheckBox checkBox, ArrayList arrayList, Activity activity) {
        this.f43254a = r0Var;
        this.f43255b = checkBox;
        this.f43256c = arrayList;
        this.f43257d = activity;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f43254a.X0(this.f43255b, this.f43256c, this.f43257d, materialDialog, dialogAction);
    }
}
