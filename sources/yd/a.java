package yd;

import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final GmsLogger f55192c = new GmsLogger("StreamingFormatChecker", "");

    /* renamed from: a  reason: collision with root package name */
    private final LinkedList f55193a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    private long f55194b = -1;

    @KeepForSdk
    public void a(xd.a aVar) {
        if (aVar.g() != -1) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f55193a.add(Long.valueOf(elapsedRealtime));
        if (this.f55193a.size() > 5) {
            this.f55193a.removeFirst();
        }
        if (this.f55193a.size() == 5 && elapsedRealtime - ((Long) Preconditions.checkNotNull((Long) this.f55193a.peekFirst())).longValue() < TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL) {
            long j10 = this.f55194b;
            if (j10 == -1 || elapsedRealtime - j10 >= TimeUnit.SECONDS.toMillis(5L)) {
                this.f55194b = elapsedRealtime;
                f55192c.w("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
            }
        }
    }
}
