package g5;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import java.io.File;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class x7 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z7 f43605a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f43606b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ File f43607c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f43608d;

    public /* synthetic */ x7(z7 z7Var, EditText editText, File file, boolean z10) {
        this.f43605a = z7Var;
        this.f43606b = editText;
        this.f43607c = file;
        this.f43608d = z10;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f43605a.l(this.f43606b, this.f43607c, this.f43608d, materialDialog, dialogAction);
    }
}
