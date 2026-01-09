package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import c4.b;
import c4.c;
import com.bytedance.sdk.component.QlQ.jOT;
import com.bytedance.sdk.component.QlQ.pjf;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.Ry;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.Gn;
import com.bytedance.sdk.openadsdk.core.model.eJ;
import com.bytedance.sdk.openadsdk.core.model.kj;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.utils.MSB;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import z3.a;
/* loaded from: classes.dex */
public class KN {
    private static volatile KN Ry;
    private final Context LbE;
    private final Map<String, AtomicInteger> QlQ = new ConcurrentHashMap();
    private final com.bytedance.sdk.openadsdk.tU.tU tU;
    private final vv<com.bytedance.sdk.openadsdk.LbE.Ry> zJ;

    /* loaded from: classes.dex */
    public interface LbE {
        void Ry(Bitmap bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class Ry extends jC {
        private final com.bytedance.sdk.openadsdk.component.QlQ.Ry tU;

        public Ry(com.bytedance.sdk.openadsdk.component.QlQ.Ry ry) {
            super("App Open Ad Write Cache");
            this.tU = ry;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (com.bytedance.sdk.openadsdk.common.Ry.Ry()) {
                    com.bytedance.sdk.openadsdk.common.Ry.Ry("tt_openad_materialMeta").Ry(this.tU.tU().MSB(), this.tU.zJ());
                    return;
                }
                String jSONObject = com.bytedance.sdk.component.utils.Ry.Ry(this.tU.tU().Qd()).toString();
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad_materialMeta", "material" + this.tU.Ry(), jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface tU {
        void Ry();

        void Ry(com.bytedance.sdk.openadsdk.FtF.Ry.tU tUVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface zJ {
        void Ry();

        void Ry(int i10, String str);
    }

    private KN(Context context) {
        if (context != null) {
            this.LbE = context.getApplicationContext();
        } else {
            this.LbE = FtF.Ry();
        }
        this.tU = new com.bytedance.sdk.openadsdk.tU.tU(10, 8, true);
        this.zJ = FtF.zJ();
        com.bytedance.sdk.openadsdk.common.Ry.Ry("tt_openad_materialMeta", new Ry.tU("tt_openad_materialMeta") { // from class: com.bytedance.sdk.openadsdk.component.KN.1
            @Override // com.bytedance.sdk.openadsdk.common.Ry.tU
            public String LbE(String str) {
                return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("tt_openad_materialMeta", "ad_slot".concat(String.valueOf(str)), null);
            }

            @Override // com.bytedance.sdk.openadsdk.common.Ry.tU
            protected String Ry(String str) {
                return "tt_openad_materialMeta";
            }

            @Override // com.bytedance.sdk.openadsdk.common.Ry.tU
            public String tU(String str) {
                return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("tt_openad_materialMeta", "material".concat(String.valueOf(str)), null);
            }

            @Override // com.bytedance.sdk.openadsdk.common.Ry.tU
            public void Ry(AdSlot adSlot, String str, String str2) {
                String codeId = adSlot.getCodeId();
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad_materialMeta", "material".concat(String.valueOf(codeId)), str);
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad_materialMeta", "ad_slot".concat(String.valueOf(codeId)), adSlot.toJsonObj().toString());
            }
        });
    }

    public void ISU(int i10) {
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad_materialMeta", "material".concat(String.valueOf(i10)));
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad", "material_expiration_time".concat(String.valueOf(i10)));
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad", "video_has_cached".concat(String.valueOf(i10)));
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad", "image_has_cached".concat(String.valueOf(i10)));
    }

    public com.bytedance.sdk.openadsdk.core.model.vv KN(int i10) {
        String tU2 = com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("tt_openad_materialMeta", "material".concat(String.valueOf(i10)), null);
        if (!TextUtils.isEmpty(tU2)) {
            try {
                JSONObject Ry2 = FtF.zJ().Ry(new JSONObject(tU2));
                if (Ry2.has("creatives")) {
                    return com.bytedance.sdk.openadsdk.core.model.Ry.zJ(Ry2).KN();
                }
                return com.bytedance.sdk.openadsdk.core.tU.Ry(Ry2);
            } catch (Exception e10) {
                AC.Ry("TTAppOpenAdCacheManager", e10.getMessage());
            }
        }
        return null;
    }

    public boolean LbE(int i10) {
        return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad", "image_has_cached".concat(String.valueOf(i10)), false);
    }

    public com.bytedance.sdk.openadsdk.core.model.vv QlQ(int i10) {
        com.bytedance.sdk.openadsdk.core.model.vv KN;
        if (com.bytedance.sdk.openadsdk.common.Ry.Ry()) {
            com.bytedance.sdk.openadsdk.core.model.Ry Ry2 = com.bytedance.sdk.openadsdk.common.Ry.Ry("tt_openad_materialMeta").Ry(String.valueOf(i10), false);
            if (Ry2 != null) {
                KN = Ry2.KN();
            } else {
                KN = null;
            }
        } else {
            KN = KN(i10);
        }
        long Ry3 = com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad", "material_expiration_time".concat(String.valueOf(i10)), -1L);
        if (System.currentTimeMillis() / 1000 < Ry3 && KN != null) {
            return KN;
        }
        if (KN != null || Ry3 != -1) {
            ISU(i10);
            if (KN != null) {
                com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(KN);
            }
        }
        return null;
    }

    public void zJ(int i10) {
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad", "image_has_cached".concat(String.valueOf(i10)), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.QlQ.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.QlQ.put(adSlot.getCodeId(), atomicInteger);
    }

    private int zJ(AdSlot adSlot) {
        StringBuilder sb2 = new StringBuilder("material_expiration_time");
        sb2.append(adSlot.getCodeId());
        return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad", sb2.toString(), -1L) == -1 ? 0 : 1;
    }

    public static KN Ry(Context context) {
        if (Ry == null) {
            synchronized (KN.class) {
                if (Ry == null) {
                    Ry = new KN(context);
                }
            }
        }
        return Ry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(final com.bytedance.sdk.openadsdk.core.model.vv vvVar, final AdSlot adSlot, final Gn gn2, final com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        final int UMT = vvVar.UMT();
        Ry(vvVar, gn2, new tU() { // from class: com.bytedance.sdk.openadsdk.component.KN.6
            @Override // com.bytedance.sdk.openadsdk.component.KN.tU
            public void Ry(com.bytedance.sdk.openadsdk.FtF.Ry.tU tUVar) {
                com.bytedance.sdk.openadsdk.component.QlQ.Ry ry2 = new com.bytedance.sdk.openadsdk.component.QlQ.Ry(UMT, vvVar, ry);
                KN.this.Ry(ry2);
                com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(ry2.tU(), 1, gn2);
                KN.this.tU(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.KN.tU
            public void Ry() {
                KN.this.tU(adSlot);
            }
        });
    }

    public boolean tU(int i10) {
        return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad", "video_has_cached".concat(String.valueOf(i10)), false);
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, LbE lbE) {
        Ry(vvVar, lbE, 0);
    }

    private void tU(com.bytedance.sdk.openadsdk.component.QlQ.Ry ry) {
        qi.Ry(new Ry(ry), 5);
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, final LbE lbE, final int i10) {
        String c10 = vvVar.Jl().c();
        if (TextUtils.isEmpty(c10)) {
            return;
        }
        com.bytedance.sdk.openadsdk.QM.LbE.Ry(c10).Ry(vvVar.Jl().L()).tU(vvVar.Jl().G()).QlQ(uV.LbE(FtF.Ry())).LbE(uV.zJ(FtF.Ry())).zJ(2).Ry(new com.bytedance.sdk.component.QlQ.jC() { // from class: com.bytedance.sdk.openadsdk.component.KN.3
            @Override // com.bytedance.sdk.component.QlQ.jC
            public Bitmap Ry(Bitmap bitmap) {
                if (i10 <= 0) {
                    return bitmap;
                }
                return com.bytedance.sdk.component.adexpress.LbE.Ry.Ry(FtF.Ry(), bitmap, i10);
            }
        }).Ry(new com.bytedance.sdk.openadsdk.QM.tU(vvVar, c10, new pjf<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.component.KN.2
            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(int i11, String str, Throwable th2) {
            }

            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(jOT<Bitmap> jot) {
                LbE lbE2;
                if (jot == null || jot.tU() == null || jot.zJ() == null || (lbE2 = LbE.this) == null) {
                    return;
                }
                lbE2.Ry(jot.tU());
            }
        }));
    }

    public boolean tU(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar == null || vvVar.fEc() == null || vvVar.fEc().size() == 0 || TextUtils.isEmpty(vvVar.fEc().get(0).Ry())) {
            return false;
        }
        kj kjVar = vvVar.fEc().get(0);
        return Ry(kjVar.Ry(), kjVar.ISU());
    }

    public String tU() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            return name + "/openad_image_cache/";
        }
        return name + "//openad_image_cache/";
    }

    public void Ry(final AdSlot adSlot) {
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        AtomicInteger atomicInteger = this.QlQ.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        if (atomicInteger.get() + zJ(adSlot) > 0) {
            return;
        }
        atomicInteger.incrementAndGet();
        this.QlQ.put(adSlot.getCodeId(), atomicInteger);
        final Gn gn2 = new Gn();
        gn2.Ry(MSB.tU());
        eJ eJVar = new eJ();
        eJVar.BOt = gn2;
        eJVar.LbE = 2;
        eJVar.jC = 2;
        this.zJ.Ry(adSlot, eJVar, 3, new vv.Ry() { // from class: com.bytedance.sdk.openadsdk.component.KN.4
            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(int i10, String str) {
                KN.this.tU(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry, com.bytedance.sdk.openadsdk.core.model.tU tUVar) {
                if (ry != null && ry.LbE() != null && ry.LbE().size() != 0) {
                    com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry.LbE().get(0);
                    if (vvVar != null && vvVar.AK()) {
                        com.bytedance.sdk.openadsdk.component.QlQ.Ry ry2 = new com.bytedance.sdk.openadsdk.component.QlQ.Ry(vvVar.UMT(), vvVar, ry);
                        KN.this.Ry(ry2);
                        com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(ry2.tU(), 1, gn2);
                        KN.this.tU(adSlot);
                        return;
                    } else if (!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(vvVar)) {
                        KN.this.tU(vvVar, adSlot, gn2, ry);
                        return;
                    } else {
                        KN.this.Ry(vvVar, adSlot, gn2, ry);
                        return;
                    }
                }
                tUVar.Ry(-3);
                com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final com.bytedance.sdk.openadsdk.core.model.vv vvVar, final AdSlot adSlot, final Gn gn2, final com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        final int UMT = vvVar.UMT();
        Ry(vvVar, adSlot, gn2, new zJ() { // from class: com.bytedance.sdk.openadsdk.component.KN.5
            @Override // com.bytedance.sdk.openadsdk.component.KN.zJ
            public void Ry() {
                com.bytedance.sdk.openadsdk.component.QlQ.Ry ry2 = new com.bytedance.sdk.openadsdk.component.QlQ.Ry(UMT, vvVar, ry);
                KN.this.Ry(ry2);
                com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(ry2.tU(), 1, gn2);
                KN.this.tU(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.KN.zJ
            public void Ry(int i10, String str) {
                KN.this.tU(adSlot);
            }
        });
    }

    public void Ry(final com.bytedance.sdk.openadsdk.core.model.vv vvVar, AdSlot adSlot, final Gn gn2, final zJ zJVar) {
        final MSB tU2 = MSB.tU();
        final int UMT = vvVar.UMT();
        b Jl = vvVar.Jl();
        String B = Jl.B();
        String y10 = Jl.y();
        if (TextUtils.isEmpty(y10)) {
            y10 = com.bytedance.sdk.component.utils.QlQ.Ry(B);
        }
        final File Ry2 = com.bytedance.sdk.openadsdk.component.ISU.Ry.Ry(y10);
        if (Ry2.exists()) {
            com.bytedance.sdk.openadsdk.component.ISU.Ry.Ry(Ry2);
            Ry(UMT);
            long LbE2 = tU2.LbE();
            if (gn2 != null) {
                gn2.Ry(LbE2);
                gn2.Ry(1);
            }
            zJVar.Ry();
            Ry(vvVar, (LbE) null);
        } else if (FtF.LbE().utO(String.valueOf(UMT)) && !com.bytedance.sdk.component.utils.kj.LbE(FtF.Ry())) {
            zJVar.Ry(100, "OnlyWifi");
        } else {
            com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry3 = com.bytedance.sdk.openadsdk.core.model.vv.Ry(Ry2.getParent(), vvVar);
            Ry3.Ry("material_meta", vvVar);
            Ry3.Ry("ad_slot", adSlot);
            com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry(Ry3, new a.InterfaceC0763a() { // from class: com.bytedance.sdk.openadsdk.component.KN.7
                @Override // z3.a.InterfaceC0763a
                public void Ry(c cVar, int i10) {
                    KN.this.Ry(UMT);
                    long LbE3 = tU2.LbE();
                    com.bytedance.sdk.openadsdk.component.LbE.Ry.tU(vvVar, LbE3, true);
                    Gn gn3 = gn2;
                    if (gn3 != null) {
                        gn3.Ry(LbE3);
                        gn2.Ry(2);
                    }
                    zJVar.Ry();
                    KN.Ry(vvVar, (LbE) null);
                }

                @Override // z3.a.InterfaceC0763a
                public void Ry(c cVar, int i10, String str) {
                    long LbE3 = tU2.LbE();
                    com.bytedance.sdk.openadsdk.component.LbE.Ry.tU(vvVar, LbE3, false);
                    Gn gn3 = gn2;
                    if (gn3 != null) {
                        gn3.Ry(LbE3);
                    }
                    zJVar.Ry(i10, str);
                    try {
                        if (Ry2.exists() && Ry2.isFile()) {
                            com.bytedance.sdk.component.utils.KN.zJ(Ry2);
                        }
                    } catch (Throwable unused) {
                    }
                }

                @Override // z3.a.InterfaceC0763a
                public void tU(c cVar, int i10) {
                }
            });
        }
    }

    public void Ry(final com.bytedance.sdk.openadsdk.core.model.vv vvVar, final Gn gn2, final tU tUVar) {
        final MSB tU2 = MSB.tU();
        final int UMT = vvVar.UMT();
        kj kjVar = vvVar.fEc().get(0);
        String ISU = kjVar.ISU();
        String Ry2 = kjVar.Ry();
        int tU3 = kjVar.tU();
        int zJ2 = kjVar.zJ();
        String Ry3 = TextUtils.isEmpty(ISU) ? com.bytedance.sdk.component.utils.QlQ.Ry(Ry2) : ISU;
        if (TextUtils.isEmpty(Ry3)) {
            if (tUVar != null) {
                tUVar.Ry();
                return;
            }
            return;
        }
        File tU4 = com.bytedance.sdk.openadsdk.component.ISU.Ry.tU(Ry3);
        if (Ry(Ry2, ISU)) {
            zJ(UMT);
            long LbE2 = tU2.LbE();
            if (gn2 != null) {
                gn2.Ry(LbE2);
                gn2.Ry(1);
            }
            tUVar.Ry(null);
            return;
        }
        com.bytedance.sdk.openadsdk.utils.kj.Ry(new com.bytedance.sdk.openadsdk.FtF.Ry(Ry2, kjVar.ISU()), tU3, zJ2, new kj.Ry() { // from class: com.bytedance.sdk.openadsdk.component.KN.8
            @Override // com.bytedance.sdk.openadsdk.utils.kj.Ry
            public void Ry(com.bytedance.sdk.openadsdk.FtF.Ry.tU tUVar2) {
                if (tUVar2.LbE()) {
                    KN.this.zJ(UMT);
                    long LbE3 = tU2.LbE();
                    com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(vvVar, LbE3, true);
                    Gn gn3 = gn2;
                    if (gn3 != null) {
                        gn3.Ry(LbE3);
                        gn2.Ry(2);
                    }
                    tUVar.Ry(tUVar2);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(vvVar, tU2.LbE(), false);
                tUVar.Ry();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.kj.Ry
            public void Ry() {
                com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(vvVar, tU2.LbE(), false);
                tUVar.Ry();
            }
        }, tU4.getParent());
    }

    public void Ry(int i10) {
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad", "video_has_cached".concat(String.valueOf(i10)), Boolean.TRUE);
    }

    public void Ry(com.bytedance.sdk.openadsdk.component.QlQ.Ry ry) {
        if (ry.tU() == null || com.bytedance.sdk.openadsdk.core.model.vv.KN(ry.tU())) {
            return;
        }
        long Kuk = ry.tU().Kuk();
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad", "material_expiration_time" + ry.Ry(), Long.valueOf(Kuk));
        tU(ry);
    }

    public String Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar != null && vvVar.Jl() != null && !TextUtils.isEmpty(vvVar.Jl().B())) {
            String B = vvVar.Jl().B();
            String y10 = vvVar.Jl().y();
            if (TextUtils.isEmpty(y10)) {
                y10 = com.bytedance.sdk.component.utils.QlQ.Ry(B);
            }
            File Ry2 = com.bytedance.sdk.openadsdk.component.ISU.Ry.Ry(y10);
            if (Ry2.exists() && Ry2.isFile()) {
                return Ry2.getAbsolutePath();
            }
        }
        return null;
    }

    public boolean Ry(String str, String str2) {
        boolean z10;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.bytedance.sdk.component.utils.QlQ.Ry(str);
            }
            File tU2 = com.bytedance.sdk.openadsdk.component.ISU.Ry.tU(str2);
            InputStream Ry2 = com.bytedance.sdk.openadsdk.QM.LbE.Ry(str, str2);
            if (Ry2 != null) {
                try {
                    Ry2.close();
                } catch (IOException e10) {
                    AC.Ry("TTAppOpenAdCacheManager", e10.getMessage());
                }
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (com.bytedance.sdk.openadsdk.QM.LbE.Ry(str, str2, tU2.getParent())) {
                    return true;
                }
                if (new File(tU2.getPath() + ".0").exists()) {
                    return true;
                }
            }
            return z10;
        } catch (Exception e11) {
            AC.Ry("TTAppOpenAdCacheManager", e11.getMessage());
            return false;
        }
    }

    public void Ry(File file) {
        try {
            this.tU.Ry(file);
        } catch (IOException e10) {
            AC.Ry("TTAppOpenAdCacheManager", "trimFileCache fail", e10);
        }
    }

    public void Ry() {
        File[] listFiles;
        try {
            com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad_materialMeta");
            com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_openad");
        } catch (Throwable unused) {
        }
        try {
            File cacheDir = this.LbE.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (listFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.KN.9
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file == null) {
                        return false;
                    }
                    String name = file.getName();
                    if (!name.contains("openad_image_cache") && !name.contains("openad_video_cache")) {
                        return false;
                    }
                    return true;
                }
            })) == null) {
                return;
            }
            for (File file : listFiles) {
                try {
                    com.bytedance.sdk.component.utils.KN.zJ(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
