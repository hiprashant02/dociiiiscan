package com.bytedance.sdk.component.jC;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.AC;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.b9;
/* loaded from: classes.dex */
class tU implements Comparable, Runnable {
    private Thread LbE = null;
    private jC Ry;
    private Ry tU;
    private long zJ;

    public tU(jC jCVar, Ry ry) {
        this.zJ = 0L;
        this.Ry = jCVar;
        this.tU = ry;
        this.zJ = SystemClock.uptimeMillis();
    }

    private void Ry(String str, String str2, long j10) {
        AC.Ry("DelegateRunnable", "pool is " + str + "  name is " + str2 + "is timeout,cost " + j10);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof tU) {
            return this.Ry.compareTo(((tU) obj).Ry());
        }
        return 0;
    }

    public boolean equals(Object obj) {
        jC jCVar;
        if ((obj instanceof tU) && (jCVar = this.Ry) != null && jCVar.equals(((tU) obj).Ry())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.Ry.hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        String str3;
        String str4;
        long uptimeMillis = SystemClock.uptimeMillis();
        this.LbE = Thread.currentThread();
        jC jCVar = this.Ry;
        if (jCVar != null) {
            jCVar.run();
        }
        long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
        if (this.tU != null) {
            LbE.Ry();
        }
        if (AC.Ry()) {
            Ry ry = this.tU;
            if (ry != null) {
                ry.Ry();
            }
            jC jCVar2 = this.Ry;
            if (jCVar2 != null) {
                jCVar2.getName();
            }
            String Ry = this.tU.Ry();
            Ry.hashCode();
            char c10 = 65535;
            switch (Ry.hashCode()) {
                case 3107:
                    if (Ry.equals("ad")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 3366:
                    if (Ry.equals("io")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 107332:
                    if (Ry.equals("log")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 3237136:
                    if (Ry.equals(b9.a.f23505f)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 212371911:
                    if (Ry.equals("computation")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            String str5 = "null";
            switch (c10) {
                case 0:
                case 3:
                    if (uptimeMillis2 > 2000) {
                        Ry ry2 = this.tU;
                        if (ry2 == null) {
                            str = "null";
                        } else {
                            str = ry2.Ry();
                        }
                        jC jCVar3 = this.Ry;
                        if (jCVar3 != null) {
                            str5 = jCVar3.getName();
                        }
                        Ry(str, str5, uptimeMillis2);
                        return;
                    }
                    return;
                case 1:
                    if (uptimeMillis2 > TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL) {
                        Ry ry3 = this.tU;
                        if (ry3 == null) {
                            str2 = "null";
                        } else {
                            str2 = ry3.Ry();
                        }
                        jC jCVar4 = this.Ry;
                        if (jCVar4 != null) {
                            str5 = jCVar4.getName();
                        }
                        Ry(str2, str5, uptimeMillis2);
                        return;
                    }
                    return;
                case 2:
                    if (uptimeMillis2 > 3000) {
                        Ry ry4 = this.tU;
                        if (ry4 == null) {
                            str3 = "null";
                        } else {
                            str3 = ry4.Ry();
                        }
                        jC jCVar5 = this.Ry;
                        if (jCVar5 != null) {
                            str5 = jCVar5.getName();
                        }
                        Ry(str3, str5, uptimeMillis2);
                        return;
                    }
                    return;
                case 4:
                    if (uptimeMillis2 > 1000) {
                        Ry ry5 = this.tU;
                        if (ry5 == null) {
                            str4 = "null";
                        } else {
                            str4 = ry5.Ry();
                        }
                        jC jCVar6 = this.Ry;
                        if (jCVar6 != null) {
                            str5 = jCVar6.getName();
                        }
                        Ry(str4, str5, uptimeMillis2);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public jC Ry() {
        return this.Ry;
    }
}
