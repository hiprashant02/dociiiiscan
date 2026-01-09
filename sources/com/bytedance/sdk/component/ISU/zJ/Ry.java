package com.bytedance.sdk.component.ISU.zJ;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.component.ISU.Ry;
import com.bytedance.sdk.component.utils.FtF;
import com.bytedance.sdk.component.utils.qv;
import com.ironsource.zk;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements qv.Ry {
    private static ThreadPoolExecutor BOt;
    private static zJ QM;
    private static boolean jC;
    private final Context AC;
    private com.bytedance.sdk.component.ISU.Ry fzd;

    /* renamed from: kj  reason: collision with root package name */
    private int f10661kj;
    private final boolean tU;
    private volatile boolean zJ = false;
    private boolean LbE = true;
    private boolean QlQ = false;
    private long KN = 0;
    private long ISU = 0;
    private AtomicBoolean jOT = new AtomicBoolean(false);
    private volatile boolean yN = false;
    final qv Ry = com.bytedance.sdk.component.jC.Ry.Ry.Ry().Ry(this, "tt-net");

    public Ry(Context context, int i10) {
        this.AC = context;
        this.tU = FtF.Ry(context);
        this.f10661kj = i10;
    }

    public static ExecutorService ISU() {
        ExecutorService executorService;
        zJ zJVar = QM;
        if (zJVar != null) {
            executorService = zJVar.getThreadPool();
        } else {
            executorService = null;
        }
        if (executorService != null) {
            return executorService;
        }
        if (BOt == null) {
            synchronized (Ry.class) {
                if (BOt == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    BOt = threadPoolExecutor;
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
            }
        }
        return BOt;
    }

    private void LbE(boolean z10) {
        if (this.QlQ) {
            return;
        }
        if (this.LbE) {
            this.LbE = false;
            this.KN = 0L;
            this.ISU = 0L;
        }
        long j10 = z10 ? 360000L : 43200000L;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.KN > j10) {
            if (currentTimeMillis - this.ISU > 120000 || !this.yN) {
                zJ();
            }
        }
    }

    private com.bytedance.sdk.component.ISU.Ry QM() {
        if (this.fzd == null) {
            Ry.C0190Ry c0190Ry = new Ry.C0190Ry();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.fzd = c0190Ry.Ry(10L, timeUnit).tU(10L, timeUnit).zJ(10L, timeUnit).Ry();
        }
        return this.fzd;
    }

    private boolean jC() {
        String[] KN = KN();
        if (KN != null && KN.length != 0) {
            Ry(0);
        }
        return false;
    }

    public String[] KN() {
        String[] strArr;
        if (jC.Ry().Ry(this.f10661kj).LbE() != null) {
            strArr = jC.Ry().Ry(this.f10661kj).LbE().KN();
        } else {
            strArr = null;
        }
        if (strArr == null || strArr.length <= 0) {
            return new String[0];
        }
        return strArr;
    }

    public void QlQ() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            if (this.tU) {
                LbE();
            } else {
                tU();
            }
        } catch (Throwable unused) {
        }
    }

    public boolean zJ() {
        this.jOT.get();
        ISU().execute(new Runnable() { // from class: com.bytedance.sdk.component.ISU.zJ.Ry.2
            @Override // java.lang.Runnable
            public void run() {
                boolean Ry = com.bytedance.sdk.component.ISU.LbE.QlQ.Ry(Ry.this.AC);
                if (Ry) {
                    Ry.this.ISU = System.currentTimeMillis();
                    if (!Ry.this.jOT.compareAndSet(false, true)) {
                        return;
                    }
                    Ry.this.zJ(Ry);
                }
            }
        });
        return true;
    }

    public static void tU(boolean z10) {
        jC = z10;
    }

    void zJ(boolean z10) {
        LbE();
        this.QlQ = true;
        if (!z10) {
            this.Ry.sendEmptyMessage(102);
            return;
        }
        try {
            jC();
        } catch (Exception unused) {
            this.jOT.set(false);
        }
    }

    synchronized void tU() {
        if (System.currentTimeMillis() - this.KN > 3600000) {
            this.KN = System.currentTimeMillis();
            try {
                if (jC.Ry().Ry(this.f10661kj).jC() != null) {
                    jC.Ry().Ry(this.f10661kj).jC().tU();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void Ry() {
        Ry(false);
    }

    public synchronized void Ry(boolean z10) {
        if (this.tU) {
            LbE(z10);
            return;
        }
        if (this.KN <= 0) {
            try {
                ISU().execute(new Runnable() { // from class: com.bytedance.sdk.component.ISU.zJ.Ry.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Ry.this.tU();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized void LbE() {
        if (this.yN) {
            return;
        }
        this.yN = true;
        long j10 = this.AC.getSharedPreferences("ss_app_config", 0).getLong("last_refresh_time", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (j10 > currentTimeMillis) {
            j10 = currentTimeMillis;
        }
        this.KN = j10;
        try {
            if (jC.Ry().Ry(this.f10661kj).jC() != null) {
                jC.Ry().Ry(this.f10661kj).jC().Ry();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(int i10) {
        qv qvVar = this.Ry;
        if (qvVar != null) {
            qvVar.sendEmptyMessage(i10);
        }
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        int i10 = message.what;
        if (i10 == 101) {
            this.QlQ = false;
            this.KN = System.currentTimeMillis();
            if (this.LbE) {
                Ry();
            }
            this.jOT.set(false);
        } else if (i10 != 102) {
        } else {
            this.QlQ = false;
            if (this.LbE) {
                Ry();
            }
            this.jOT.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ry(Object obj) {
        JSONObject jSONObject;
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            jSONObject = new JSONObject(str);
            if (!"success".equals(jSONObject.getString("message"))) {
                return false;
            }
        } else {
            jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        synchronized (this) {
            SharedPreferences.Editor edit = this.AC.getSharedPreferences("ss_app_config", 0).edit();
            edit.putLong("last_refresh_time", System.currentTimeMillis());
            edit.apply();
        }
        if (jC.Ry().Ry(this.f10661kj).jC() != null) {
            jC.Ry().Ry(this.f10661kj).jC().Ry(jSONObject2);
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final int i10) {
        String[] KN = KN();
        if (KN != null && KN.length > i10) {
            String str = KN[i10];
            if (TextUtils.isEmpty(str)) {
                tU(102);
                return;
            }
            try {
                String Ry = Ry(str);
                if (TextUtils.isEmpty(Ry)) {
                    tU(102);
                    return;
                }
                com.bytedance.sdk.component.ISU.tU.tU zJ = QM().zJ();
                zJ.tU(Ry);
                Ry(zJ);
                zJ.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.component.ISU.zJ.Ry.3
                    @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                    public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                        JSONObject jSONObject;
                        if (tUVar != null && tUVar.KN()) {
                            String str2 = null;
                            try {
                                jSONObject = new JSONObject(tUVar.LbE());
                            } catch (Exception unused) {
                                jSONObject = null;
                            }
                            if (jSONObject == null) {
                                Ry.this.Ry(i10 + 1);
                                return;
                            }
                            try {
                                str2 = jSONObject.getString("message");
                            } catch (Exception unused2) {
                            }
                            if (!"success".equals(str2)) {
                                Ry.this.Ry(i10 + 1);
                                return;
                            }
                            try {
                                if (Ry.this.Ry(jSONObject)) {
                                    Ry.this.tU(101);
                                    return;
                                } else {
                                    Ry.this.Ry(i10 + 1);
                                    return;
                                }
                            } catch (Exception unused3) {
                                return;
                            }
                        }
                        Ry.this.Ry(i10 + 1);
                    }

                    @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                    public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                        Ry.this.Ry(i10 + 1);
                    }
                });
                return;
            } catch (Throwable th2) {
                th2.toString();
                return;
            }
        }
        tU(102);
    }

    private String Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX + str + "/get_domains/v4/";
    }

    private void Ry(com.bytedance.sdk.component.ISU.tU.tU tUVar) {
        if (tUVar == null) {
            return;
        }
        Address Ry = jC.Ry().Ry(this.f10661kj).LbE() != null ? jC.Ry().Ry(this.f10661kj).LbE().Ry(this.AC) : null;
        if (Ry != null && Ry.hasLatitude() && Ry.hasLongitude()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Ry.getLatitude());
            tUVar.Ry("latitude", sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Ry.getLongitude());
            tUVar.Ry("longitude", sb3.toString());
            String locality = Ry.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                tUVar.Ry("city", Uri.encode(locality));
            }
        }
        if (this.zJ) {
            tUVar.Ry("force", "1");
        }
        try {
            tUVar.Ry("abi", Build.SUPPORTED_ABIS[0]);
        } catch (Throwable unused) {
        }
        if (jC.Ry().Ry(this.f10661kj).LbE() != null) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(jC.Ry().Ry(this.f10661kj).LbE().Ry());
            tUVar.Ry(zk.f28659b, sb4.toString());
            tUVar.Ry("device_platform", jC.Ry().Ry(this.f10661kj).LbE().zJ());
            tUVar.Ry("channel", jC.Ry().Ry(this.f10661kj).LbE().tU());
            StringBuilder sb5 = new StringBuilder();
            sb5.append(jC.Ry().Ry(this.f10661kj).LbE().LbE());
            tUVar.Ry("version_code", sb5.toString());
            tUVar.Ry("custom_info_1", jC.Ry().Ry(this.f10661kj).LbE().QlQ());
        }
    }

    public static void Ry(zJ zJVar) {
        QM = zJVar;
    }
}
