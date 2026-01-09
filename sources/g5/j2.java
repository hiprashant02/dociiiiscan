package g5;

import android.widget.EditText;
import android.widget.RadioButton;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j2 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n2 f43170a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f43171b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ EditText f43172c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ EditText f43173d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ RadioButton f43174e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f43175f;

    public /* synthetic */ j2(n2 n2Var, EditText editText, EditText editText2, EditText editText3, RadioButton radioButton, com.cv.lufick.common.helper.r4 r4Var) {
        this.f43170a = n2Var;
        this.f43171b = editText;
        this.f43172c = editText2;
        this.f43173d = editText3;
        this.f43174e = radioButton;
        this.f43175f = r4Var;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f43170a.l(this.f43171b, this.f43172c, this.f43173d, this.f43174e, this.f43175f, materialDialog, dialogAction);
    }
}
