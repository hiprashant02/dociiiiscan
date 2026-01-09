package n5;

import android.app.Activity;
import android.content.DialogInterface;
import android.widget.EditText;
import com.cv.lufick.common.helper.c3;
import com.cv.lufick.common.helper.q2;
import com.cv.lufick.common.model.d0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f49081a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d0 f49082b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q2 f49083c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c3 f49084d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Activity f49085e;

    public /* synthetic */ g(EditText editText, d0 d0Var, q2 q2Var, c3 c3Var, Activity activity) {
        this.f49081a = editText;
        this.f49082b = d0Var;
        this.f49083c = q2Var;
        this.f49084d = c3Var;
        this.f49085e = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        p.t(this.f49081a, this.f49082b, this.f49083c, this.f49084d, this.f49085e, dialogInterface, i10);
    }
}
