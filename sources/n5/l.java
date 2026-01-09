package n5;

import android.view.KeyEvent;
import android.view.View;
import com.cv.lufick.common.helper.n2;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n2 f49091a;

    public /* synthetic */ l(n2 n2Var) {
        this.f49091a = n2Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        boolean n10;
        n10 = p.n(this.f49091a, view, i10, keyEvent);
        return n10;
    }
}
