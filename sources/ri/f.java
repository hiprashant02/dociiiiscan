package ri;

import android.view.View;
import com.yubico.yubikit.android.ui.YubiKeyPromptActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ YubiKeyPromptActivity f51934a;

    public /* synthetic */ f(YubiKeyPromptActivity yubiKeyPromptActivity) {
        this.f51934a = yubiKeyPromptActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        YubiKeyPromptActivity.e(this.f51934a, view);
    }
}
