package ri;

import com.yubico.yubikit.android.ui.YubiKeyPromptActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ YubiKeyPromptActivity f51944a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ oi.h f51945b;

    public /* synthetic */ o(YubiKeyPromptActivity yubiKeyPromptActivity, oi.h hVar) {
        this.f51944a = yubiKeyPromptActivity;
        this.f51945b = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f51944a.x(this.f51945b);
    }
}
