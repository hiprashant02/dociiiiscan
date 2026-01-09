package ri;

import com.yubico.yubikit.android.ui.YubiKeyPromptActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class g implements wi.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ YubiKeyPromptActivity f51935a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f51936b;

    public /* synthetic */ g(YubiKeyPromptActivity yubiKeyPromptActivity, Runnable runnable) {
        this.f51935a = yubiKeyPromptActivity;
        this.f51936b = runnable;
    }

    @Override // wi.a
    public final void invoke(Object obj) {
        this.f51935a.z(this.f51936b, (wi.c) obj);
    }
}
