package com.bytedance.sdk.openadsdk.core.ISU;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.settings.KN;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
/* loaded from: classes.dex */
public class Ry {
    private static volatile Ry Ry;
    private static volatile boolean tU;
    private static volatile long zJ;
    private Handler QlQ;
    private final Queue<C0231Ry> LbE = new LinkedList();
    private final KN KN = FtF.LbE();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bytedance.sdk.openadsdk.core.ISU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0231Ry {
        private final long Ry;
        private final String tU;

        private C0231Ry(long j10, String str) {
            this.Ry = j10;
            this.tU = str;
        }
    }

    private Ry() {
    }

    private synchronized boolean tU(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        int qv = this.KN.qv();
        long pIU = this.KN.pIU();
        if (this.LbE.size() > 0 && this.LbE.size() >= qv) {
            long abs = Math.abs(currentTimeMillis - this.LbE.peek().Ry);
            if (abs <= pIU) {
                tU(pIU - abs);
                return true;
            }
            this.LbE.poll();
            this.LbE.offer(new C0231Ry(currentTimeMillis, str));
        } else {
            this.LbE.offer(new C0231Ry(currentTimeMillis, str));
        }
        return false;
    }

    public synchronized String zJ() {
        String str;
        HashMap hashMap = new HashMap();
        for (C0231Ry c0231Ry : this.LbE) {
            if (hashMap.containsKey(c0231Ry.tU)) {
                hashMap.put(c0231Ry.tU, Integer.valueOf(((Integer) hashMap.get(c0231Ry.tU)).intValue() + 1));
            } else {
                hashMap.put(c0231Ry.tU, 1);
            }
        }
        str = "";
        int i10 = Integer.MIN_VALUE;
        for (String str2 : hashMap.keySet()) {
            int intValue = ((Integer) hashMap.get(str2)).intValue();
            if (i10 < intValue) {
                str = str2;
                i10 = intValue;
            }
        }
        return str;
    }

    public static Ry Ry() {
        if (Ry == null) {
            synchronized (Ry.class) {
                if (Ry == null) {
                    Ry = new Ry();
                }
            }
        }
        return Ry;
    }

    public synchronized boolean Ry(String str) {
        if (tU(str)) {
            Ry(true);
            Ry(zJ);
        } else {
            Ry(false);
        }
        return tU;
    }

    private synchronized void Ry(long j10) {
        if (this.QlQ == null) {
            this.QlQ = new Handler(Looper.getMainLooper());
        }
        this.QlQ.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ISU.Ry.1
            @Override // java.lang.Runnable
            public void run() {
                Ry.this.Ry(false);
            }
        }, j10);
    }

    public synchronized boolean tU() {
        return tU;
    }

    private synchronized void tU(long j10) {
        zJ = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Ry(boolean z10) {
        tU = z10;
    }
}
