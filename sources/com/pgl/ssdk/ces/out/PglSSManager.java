package com.pgl.ssdk.ces.out;

import android.content.Context;
import android.view.MotionEvent;
import com.pgl.ssdk.ces.b;
import com.pgl.ssdk.o0;
import java.util.Map;
/* loaded from: classes3.dex */
public class PglSSManager {
    public static final int INIT_STATUS_FAIL_CONTEXT_NULL = 4;
    public static final int INIT_STATUS_FAIL_SO_LOADFAIL = 3;
    public static final int INIT_STATUS_FAIL_SO_MISSING = 2;
    public static final int INIT_STATUS_OK = 0;
    public static final int INIT_STATUS_UNINITIALIZE = 1;
    public static final String REPORT_SCENE_ADSHOW = "AdShow";

    /* renamed from: a  reason: collision with root package name */
    private static volatile PglSSManager f40502a;

    /* renamed from: b  reason: collision with root package name */
    private final b f40503b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f40504c = 0;

    /* renamed from: com.pgl.ssdk.ces.out.PglSSManager$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PglSSManager.this.f40503b.b();
        }
    }

    private PglSSManager(Context context, PglSSConfig pglSSConfig) {
        this.f40503b = b.a(context, pglSSConfig.getAppId(), pglSSConfig.getOVRegionType(), pglSSConfig.getCollectMode(), pglSSConfig.getAdSdkVersion());
    }

    public static int getInitStatus() {
        return b.g();
    }

    public static PglSSManager getInstance() {
        return f40502a;
    }

    public static String getLoadError() {
        if (b.i() != null) {
            return b.i().f40576b;
        }
        return null;
    }

    @DungeonFlag
    public static PglSSManager init(Context context, PglSSConfig pglSSConfig, String str, String str2, String str3, String str4) {
        if (context == null && pglSSConfig == null) {
            return null;
        }
        if (f40502a == null) {
            synchronized (PglSSManager.class) {
                if (f40502a == null) {
                    f40502a = new PglSSManager(context, pglSSConfig);
                    if (b.g() == 0) {
                        f40502a.f40503b.a(str, str3, str2, str4);
                    }
                }
            }
        }
        return f40502a;
    }

    public void checkEventVirtual(MotionEvent motionEvent) {
        if (b.g() == 0) {
            this.f40503b.a(motionEvent);
        }
    }

    public long getECForBidding() {
        if (b.g() == 0) {
            return this.f40503b.f();
        }
        return 0L;
    }

    public Map<String, String> getFeatureHash(String str, byte[] bArr) {
        if (b.g() == 0) {
            return this.f40503b.a(str, bArr);
        }
        return null;
    }

    public String getSofChara() {
        if (b.g() == 0) {
            return this.f40503b.j();
        }
        return null;
    }

    public String getToken() {
        if (b.g() == 0) {
            return this.f40503b.k();
        }
        return null;
    }

    public void reportNow(String str, Map<String, Object> map) {
        if (b.g() == 0) {
            if (REPORT_SCENE_ADSHOW.equals(str)) {
                this.f40503b.c();
            }
            if (this.f40504c % 2 == 0) {
                this.f40503b.a(str, map);
            }
            this.f40504c++;
        }
    }

    public void setCustomInfo(Map<String, Object> map) {
        if (b.g() == 0) {
            this.f40503b.a(map);
            o0.b(new AnonymousClass1());
        }
    }

    public void setDeviceId(String str) {
        if (b.g() == 0) {
            this.f40503b.a(str);
        }
    }

    public void setGaid(String str) {
        if (b.g() == 0) {
            this.f40503b.b(str);
        }
    }

    public void setOaid(String str) {
        if (b.g() == 0) {
            this.f40503b.d(str);
        }
    }
}
