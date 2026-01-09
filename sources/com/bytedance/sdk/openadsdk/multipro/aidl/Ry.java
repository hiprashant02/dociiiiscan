package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.multipro.aidl.Ry.ISU;
import com.bytedance.sdk.openadsdk.multipro.aidl.Ry.KN;
import com.bytedance.sdk.openadsdk.multipro.aidl.Ry.LbE;
import com.bytedance.sdk.openadsdk.multipro.aidl.Ry.QlQ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
/* loaded from: classes.dex */
public class Ry {
    private static final Ry tU = new Ry();
    private IBinderPool Ry;
    private tU zJ;
    private long LbE = 0;
    private final ServiceConnection QlQ = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Ry.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            qi.Ry(new jC("onServiceConnected") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Ry.2.1
                @Override // java.lang.Runnable
                public void run() {
                    Ry.this.Ry = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        Ry.this.Ry.asBinder().linkToDeath(Ry.this.KN, 0);
                    } catch (RemoteException e10) {
                        AC.Ry("TTAD.BinderPool", "onServiceConnected throws :", e10);
                    }
                    System.currentTimeMillis();
                    long unused = Ry.this.LbE;
                    if (Ry.this.zJ != null) {
                        Ry.this.zJ.onServiceConnected();
                    }
                }
            }, 5);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };
    private final IBinder.DeathRecipient KN = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Ry.3
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            qi.Ry(new jC("binderDied") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Ry.3.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Ry.this.Ry.asBinder().isBinderAlive()) {
                            Ry.this.Ry.asBinder().unlinkToDeath(Ry.this.KN, 0);
                        }
                    } catch (Exception e10) {
                        AC.Ry("TTAD.BinderPool", e10.getMessage());
                    }
                    Ry.this.Ry = null;
                    Ry.this.LbE();
                }
            }, 5);
        }
    };

    private Ry() {
        LbE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LbE() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            zJ();
        }
    }

    public void tU() {
        try {
            Context Ry = FtF.Ry();
            Ry.startService(new Intent(Ry, BinderPoolService.class));
        } catch (Exception unused) {
        }
    }

    public void zJ() {
        try {
            Context Ry = FtF.Ry();
            Ry.bindService(new Intent(Ry, BinderPoolService.class), this.QlQ, 1);
            this.LbE = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    public static Ry Ry() {
        return tU;
    }

    public void Ry(tU tUVar) {
        this.zJ = tUVar;
        if (this.Ry != null) {
            qi.Ry(new jC("onServiceConnected2") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    if (Ry.this.zJ != null) {
                        Ry.this.zJ.onServiceConnected();
                    }
                }
            }, 5);
        }
    }

    public IBinder Ry(int i10) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                try {
                    IBinderPool iBinderPool = this.Ry;
                    if (iBinderPool != null) {
                        return iBinderPool.queryBinder(i10);
                    }
                    return null;
                } catch (RemoteException e10) {
                    AC.Ry("TTAD.BinderPool", e10.getMessage());
                    xD.jC("queryBinder error");
                    return null;
                }
            } else if (i10 != 0) {
                if (i10 != 1) {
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
                return QlQ.Ry();
            } else {
                return ISU.Ry();
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
