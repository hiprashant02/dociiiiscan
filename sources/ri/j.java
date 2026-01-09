package ri;

import android.view.View;
import com.yubico.yubikit.android.ui.YubiKeyPromptActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ YubiKeyPromptActivity f51939a;

    public /* synthetic */ j(YubiKeyPromptActivity yubiKeyPromptActivity) {
        this.f51939a = yubiKeyPromptActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f51939a.u(view);
    }
}
