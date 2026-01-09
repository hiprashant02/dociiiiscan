package r;

import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import androidx.camera.core.impl.Config;
import p.a;
/* compiled from: CaptureRequestParameterCompat.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f51247a = new a();

    private a() {
    }

    public static final void a(a.C0657a options, Config.OptionPriority priority) {
        kotlin.jvm.internal.r.g(options, "options");
        kotlin.jvm.internal.r.g(priority, "priority");
        if (Build.VERSION.SDK_INT >= 34) {
            options.g(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1, priority);
        }
    }
}
