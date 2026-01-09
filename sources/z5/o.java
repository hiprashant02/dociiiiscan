package z5;

import android.view.View;
import com.cv.lufick.cloudsystem.CloudSyncSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements xg.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.c f55728a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CloudSyncSetting.a f55729b;

    public /* synthetic */ o(androidx.appcompat.app.c cVar, CloudSyncSetting.a aVar) {
        this.f55728a = cVar;
        this.f55729b = aVar;
    }

    @Override // xg.h
    public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
        boolean z10;
        z10 = com.cv.lufick.cloudsystem.c.z(this.f55728a, this.f55729b, view, cVar, lVar, i10);
        return z10;
    }
}
