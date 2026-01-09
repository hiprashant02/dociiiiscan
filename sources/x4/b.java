package x4;

import android.app.Activity;
import com.cv.docscanner.collage.Views.CollageView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f54630a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f54631b;

    public /* synthetic */ b(Activity activity, String str) {
        this.f54630a = activity;
        this.f54631b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CollageView.a(this.f54630a, this.f54631b);
    }
}
