package f1;

import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.Violation;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f42481a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Violation f42482b;

    public /* synthetic */ a(String str, Violation violation) {
        this.f42481a = str;
        this.f42482b = violation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentStrictMode.a(this.f42481a, this.f42482b);
    }
}
