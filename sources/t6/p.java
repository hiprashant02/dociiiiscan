package t6;

import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.misc.ExportModeEnum;
import com.cv.lufick.editor.activity.PESEditActivity;
import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PESEditActivity f52859a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l f52860b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k3 f52861c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ExportModeEnum f52862d;

    public /* synthetic */ p(PESEditActivity pESEditActivity, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l lVar, k3 k3Var, ExportModeEnum exportModeEnum) {
        this.f52859a = pESEditActivity;
        this.f52860b = lVar;
        this.f52861c = k3Var;
        this.f52862d = exportModeEnum;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        File l02;
        l02 = this.f52859a.l0(this.f52860b, this.f52861c, this.f52862d);
        return l02;
    }
}
