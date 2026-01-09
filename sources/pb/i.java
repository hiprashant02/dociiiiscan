package pb;

import android.content.Context;
import android.content.IntentFilter;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class i extends qb.o {
    public i(Context context) {
        super(new qb.p("AppUpdateListenerRegistry"), new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), context);
    }
}
