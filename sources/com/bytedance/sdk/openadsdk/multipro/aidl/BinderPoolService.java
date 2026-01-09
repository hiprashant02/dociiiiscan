package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.multipro.aidl.Ry.ISU;
import com.bytedance.sdk.openadsdk.multipro.aidl.Ry.KN;
import com.bytedance.sdk.openadsdk.multipro.aidl.Ry.LbE;
import com.bytedance.sdk.openadsdk.multipro.aidl.Ry.QlQ;
/* loaded from: classes.dex */
public class BinderPoolService extends Service {
    public static volatile boolean Ry;
    private static boolean zJ;
    private final Binder tU = new Ry();

    /* loaded from: classes.dex */
    public static class Ry extends IBinderPool.Stub {
        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            if (i10 != 6) {
                                if (i10 != 7) {
                                    return null;
                                }
                                return com.bytedance.sdk.openadsdk.multipro.aidl.Ry.tU.Ry();
                            }
                            return LbE.Ry();
                        }
                        return KN.tU();
                    }
                    return com.bytedance.sdk.openadsdk.multipro.aidl.Ry.zJ.Ry();
                }
                return QlQ.Ry();
            }
            return ISU.Ry();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.tU;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        FtF.tU(getApplicationContext());
        Ry = true;
        if (!zJ) {
            com.bytedance.sdk.component.utils.ISU.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService.1
                @Override // java.lang.Runnable
                public void run() {
                    pjf.vIB().Ry(BinderPoolService.this.getApplicationContext());
                }
            });
        }
        zJ = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
