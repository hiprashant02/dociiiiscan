package h5;

import android.app.Activity;
import android.content.Intent;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Intent f44169a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f44170b;

    public /* synthetic */ b(Intent intent, Activity activity) {
        this.f44169a = intent;
        this.f44170b = activity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return com.cv.docscanner.intents.b.M(this.f44169a, this.f44170b);
    }
}
