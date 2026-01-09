package h5;

import android.app.Activity;
import com.cv.lufick.common.helper.k3;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f44166a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f44167b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k3 f44168c;

    public /* synthetic */ a(Activity activity, AtomicBoolean atomicBoolean, k3 k3Var) {
        this.f44166a = activity;
        this.f44167b = atomicBoolean;
        this.f44168c = k3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.cv.docscanner.intents.b.U(this.f44166a, this.f44167b, this.f44168c);
    }
}
