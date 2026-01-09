package w5;

import android.content.DialogInterface;
import com.cv.lufick.advancepdfpreview.activity.PageAdjustmentActivity;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PageAdjustmentActivity f54136a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f54137b;

    public /* synthetic */ m(PageAdjustmentActivity pageAdjustmentActivity, ArrayList arrayList) {
        this.f54136a = pageAdjustmentActivity;
        this.f54137b = arrayList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f54136a.m0(this.f54137b, dialogInterface, i10);
    }
}
