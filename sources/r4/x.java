package r4;

import com.cv.docscanner.activity.ImageActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageActivity f51645a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51646b;

    public /* synthetic */ x(ImageActivity imageActivity, String str) {
        this.f51645a = imageActivity;
        this.f51646b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f51645a.w0(this.f51646b);
    }
}
