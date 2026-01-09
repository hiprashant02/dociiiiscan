package t;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.core.impl.v1;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* compiled from: TemplateParamsOverride.java */
/* loaded from: classes.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f52773a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f52774b;

    public z(v1 v1Var) {
        this.f52773a = CaptureIntentPreviewQuirk.b(v1Var);
        this.f52774b = v1Var.a(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    public Map<CaptureRequest.Key<?>, Object> a(int i10) {
        if (i10 == 3 && this.f52773a) {
            HashMap hashMap = new HashMap();
            hashMap.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            return Collections.unmodifiableMap(hashMap);
        } else if (i10 == 4 && this.f52774b) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
            return Collections.unmodifiableMap(hashMap2);
        } else {
            return Collections.emptyMap();
        }
    }
}
