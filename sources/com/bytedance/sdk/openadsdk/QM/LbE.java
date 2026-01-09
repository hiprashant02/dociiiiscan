package com.bytedance.sdk.openadsdk.QM;

import android.content.Context;
import com.bytedance.sdk.component.QlQ.BOt;
import com.bytedance.sdk.component.QlQ.eJ;
import com.bytedance.sdk.component.QlQ.kj;
import com.bytedance.sdk.component.QlQ.zJ.QlQ;
import com.bytedance.sdk.component.tU.Ry.KN;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.tU.Ry.yN;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.utils.kV;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class LbE {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Ry {
        private static final kj Ry = Ry(FtF.Ry());

        /* JADX INFO: Access modifiers changed from: private */
        public static BOt tU(String str) {
            return Ry(Ry.Ry(str).QlQ(uV.LbE(FtF.Ry())).LbE(uV.zJ(FtF.Ry())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static BOt tU(com.bytedance.sdk.openadsdk.core.model.kj kjVar) {
            return Ry(Ry.Ry(kjVar.Ry()).Ry(kjVar.tU()).tU(kjVar.zJ()).QlQ(uV.LbE(FtF.Ry())).LbE(uV.zJ(FtF.Ry())).Ry(kjVar.ISU()));
        }

        private static kj Ry(Context context) {
            return com.bytedance.sdk.component.QlQ.zJ.tU.Ry(context, new QlQ.Ry().Ry(new com.bytedance.sdk.component.QlQ.zJ.Ry.Ry(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 83886080), (int) MediaHttpUploader.DEFAULT_CHUNK_SIZE), 41943040L, new File(CacheDirFactory.getImageCacheDir()))).Ry(new eJ() { // from class: com.bytedance.sdk.openadsdk.QM.LbE.Ry.2
                @Override // com.bytedance.sdk.component.QlQ.eJ
                public ExecutorService Ry() {
                    return qi.tU();
                }
            }).Ry(new com.bytedance.sdk.component.QlQ.LbE() { // from class: com.bytedance.sdk.openadsdk.QM.LbE.Ry.1
                @Override // com.bytedance.sdk.component.QlQ.LbE
                /* renamed from: tU */
                public com.bytedance.sdk.component.QlQ.tU.LbE Ry(com.bytedance.sdk.component.QlQ.QlQ qlQ) {
                    com.bytedance.sdk.component.QlQ.tU.QlQ qlQ2;
                    jOT QlQ = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().QlQ();
                    yN tU = new yN.Ry().tU(qlQ.Ry()).Ry().tU();
                    com.bytedance.sdk.component.tU.Ry.kj kjVar = null;
                    if (qlQ.zJ()) {
                        qlQ2 = new com.bytedance.sdk.component.QlQ.tU.QlQ();
                    } else {
                        qlQ2 = null;
                    }
                    if (qlQ2 != null) {
                        qlQ2.Ry(System.currentTimeMillis());
                    }
                    try {
                        kjVar = QlQ.Ry(tU).tU();
                        if (qlQ2 != null) {
                            qlQ2.tU(System.currentTimeMillis());
                        }
                        Map<String, String> Ry2 = Ry(qlQ, kjVar);
                        byte[] LbE = kjVar.KN().LbE();
                        if (qlQ2 != null) {
                            qlQ2.zJ(System.currentTimeMillis());
                        }
                        com.bytedance.sdk.component.QlQ.tU.LbE lbE = new com.bytedance.sdk.component.QlQ.tU.LbE(kjVar.zJ(), LbE, "", Ry2);
                        lbE.Ry(qlQ2);
                        return lbE;
                    } catch (Throwable th2) {
                        try {
                            return Ry(qlQ2, th2);
                        } finally {
                            com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(kjVar);
                        }
                    }
                }

                private Map<String, String> Ry(com.bytedance.sdk.component.QlQ.QlQ qlQ, com.bytedance.sdk.component.tU.Ry.kj kjVar) {
                    if (qlQ.tU()) {
                        KN ISU = kjVar.ISU();
                        HashMap hashMap = new HashMap();
                        int Ry2 = ISU.Ry();
                        for (int i10 = 0; i10 < Ry2; i10++) {
                            String Ry3 = ISU.Ry(i10);
                            String tU = ISU.tU(i10);
                            if (Ry3 != null) {
                                hashMap.put(Ry3, tU);
                            }
                        }
                        return hashMap;
                    }
                    return null;
                }

                private com.bytedance.sdk.component.QlQ.tU.LbE Ry(com.bytedance.sdk.component.QlQ.tU.QlQ qlQ, Throwable th2) {
                    th2.getMessage();
                    if (qlQ != null) {
                        qlQ.zJ(System.currentTimeMillis());
                    }
                    com.bytedance.sdk.component.QlQ.tU.LbE lbE = new com.bytedance.sdk.component.QlQ.tU.LbE(98765, th2, "net failed");
                    lbE.Ry(qlQ);
                    return lbE;
                }
            }).Ry());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static InputStream tU(String str, String str2) {
            return Ry.Ry(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean tU(String str, String str2, String str3) {
            return Ry.Ry(str, str2, str3);
        }

        private static BOt Ry(BOt bOt) {
            return kV.Ry() ? bOt.Ry(new QlQ()) : bOt;
        }
    }

    public static BOt Ry(String str) {
        return Ry.tU(str);
    }

    public static BOt Ry(com.bytedance.sdk.openadsdk.core.model.kj kjVar) {
        return Ry.tU(kjVar);
    }

    public static InputStream Ry(String str, String str2) {
        return Ry.tU(str, str2);
    }

    public static boolean Ry(String str, String str2, String str3) {
        return Ry.tU(str, str2, str3);
    }

    public static kj Ry() {
        return Ry.Ry;
    }
}
