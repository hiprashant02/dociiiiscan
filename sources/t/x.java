package t;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Comparator;
/* compiled from: SupportedRepeatingSurfaceSize.java */
/* loaded from: classes.dex */
public class x {

    /* renamed from: b  reason: collision with root package name */
    private static final Size f52770b = new Size(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 240);

    /* renamed from: c  reason: collision with root package name */
    private static final Comparator<Size> f52771c = new y.c();

    /* renamed from: a  reason: collision with root package name */
    private final RepeatingStreamConstraintForVideoRecordingQuirk f52772a = (RepeatingStreamConstraintForVideoRecordingQuirk) androidx.camera.camera2.internal.compat.quirk.b.b(RepeatingStreamConstraintForVideoRecordingQuirk.class);

    public Size[] a(Size[] sizeArr) {
        if (this.f52772a != null && RepeatingStreamConstraintForVideoRecordingQuirk.c()) {
            ArrayList arrayList = new ArrayList();
            for (Size size : sizeArr) {
                if (f52771c.compare(size, f52770b) >= 0) {
                    arrayList.add(size);
                }
            }
            return (Size[]) arrayList.toArray(new Size[0]);
        }
        return sizeArr;
    }
}
