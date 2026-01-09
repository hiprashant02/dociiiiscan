package g5;

import android.view.View;
import com.afollestad.materialdialogs.MaterialDialog;
import java.util.List;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n8 implements MaterialDialog.j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f43270a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.misc.l f43271b;

    public /* synthetic */ n8(List list, com.cv.lufick.common.misc.l lVar) {
        this.f43270a = list;
        this.f43271b = lVar;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.j
    public final boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        boolean h10;
        h10 = o8.h(this.f43270a, this.f43271b, materialDialog, view, i10, charSequence);
        return h10;
    }
}
