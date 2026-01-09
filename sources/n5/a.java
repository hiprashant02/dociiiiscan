package n5;

import android.app.Activity;
import android.content.DialogInterface;
import com.cv.lufick.common.helper.c3;
import com.cv.lufick.common.helper.q2;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f49065a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q2 f49066b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c3 f49067c;

    public /* synthetic */ a(Activity activity, q2 q2Var, c3 c3Var) {
        this.f49065a = activity;
        this.f49066b = q2Var;
        this.f49067c = c3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        p.C(this.f49065a, this.f49066b, this.f49067c);
    }
}
