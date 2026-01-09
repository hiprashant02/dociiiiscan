package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.ironsource.ge;
import com.vungle.ads.internal.signals.b;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class kp {
    private static final AtomicInteger LbE;
    private static final AtomicInteger Ry;
    private static final AtomicInteger tU;
    private static final AtomicInteger zJ;

    static {
        AtomicInteger atomicInteger = new AtomicInteger();
        Ry = atomicInteger;
        AtomicInteger atomicInteger2 = new AtomicInteger();
        tU = atomicInteger2;
        AtomicInteger atomicInteger3 = new AtomicInteger();
        zJ = atomicInteger3;
        AtomicInteger atomicInteger4 = new AtomicInteger();
        LbE = atomicInteger4;
        atomicInteger.addAndGet(com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "encrypt_success_count", 0));
        atomicInteger2.addAndGet(com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "encrypt_fail_count", 0));
        atomicInteger3.addAndGet(com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "decrypt_success_count", 0));
        atomicInteger4.addAndGet(com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "decrypt_fail_count", 0));
    }

    public static void Ry() {
        try {
            long Ry2 = com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "upload_time_key", 0L);
            int i10 = (Ry2 > 0L ? 1 : (Ry2 == 0L ? 0 : -1));
            if (i10 > 0 && System.currentTimeMillis() - Ry2 >= b.TWENTY_FOUR_HOURS_MILLIS) {
                tU();
                synchronized (kp.class) {
                    Ry.set(0);
                    tU.set(0);
                    zJ.set(0);
                    LbE.set(0);
                    com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file");
                    com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
                }
            } else if (i10 <= 0 || Ry2 > System.currentTimeMillis()) {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable unused) {
        }
    }

    private static void tU() {
        final int i10 = Ry.get();
        final int i11 = tU.get();
        final int i12 = zJ.get();
        final int i13 = LbE.get();
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("crypt_v4_statistics", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.core.kp.1
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("encrypt_success_count", i10);
                    jSONObject.put("encrypt_fail_count", i11);
                    jSONObject.put("decrypt_success_count", i12);
                    jSONObject.put("decrypt_fail_count", i13);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("crypt_v4_statistics").tU(jSONObject.toString());
            }
        });
    }

    public static synchronized void tU(boolean z10) {
        synchronized (kp.class) {
            if (z10) {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "encrypt_success_count", Integer.valueOf(Ry.incrementAndGet()));
            } else {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "encrypt_fail_count", Integer.valueOf(tU.incrementAndGet()));
            }
        }
    }

    public static void Ry(final int i10, final PangleEncryptConstant.CryptDataScene cryptDataScene, final int i11) {
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("crypt_v4_fail", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.core.kp.2
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crypt", i10);
                    jSONObject.put("scene", cryptDataScene.value());
                    jSONObject.put("reason", i11);
                    if (i11 == 6) {
                        jSONObject.put(ge.B, Build.MODEL);
                        jSONObject.put("vendor", Build.MANUFACTURER);
                    }
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("crypt_v4_fail").tU(jSONObject.toString());
            }
        });
    }

    public static synchronized void Ry(boolean z10) {
        synchronized (kp.class) {
            if (z10) {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "decrypt_success_count", Integer.valueOf(zJ.incrementAndGet()));
            } else {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("encrypt_statistics_file", "decrypt_fail_count", Integer.valueOf(zJ.incrementAndGet()));
            }
        }
    }

    public static void Ry(JSONObject jSONObject) {
        tU(jSONObject != null && jSONObject.optInt("cypher") == 4);
    }
}
