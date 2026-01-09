package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private static final HashMap<String, Ry> Ry = new HashMap<>();
    private static final HashMap<String, tU> tU = new HashMap<>();
    private final Map<vv, Long> KN = Collections.synchronizedMap(new HashMap());
    private final tU LbE;
    private final String QlQ;
    private final Context zJ;

    /* renamed from: com.bytedance.sdk.openadsdk.common.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0226Ry<T> {
        void Ry(boolean z10, T t10);
    }

    private Ry(Context context, String str) {
        this.zJ = context;
        tU tUVar = tU.get(str);
        this.LbE = tUVar == null ? new tU(str) : tUVar;
        this.QlQ = str;
    }

    private String zJ() {
        return CacheDirFactory.getICacheDir(0).Ry();
    }

    public void tU() {
        File[] listFiles;
        try {
            boolean z10 = com.bytedance.sdk.openadsdk.core.QM.ISU(this.QlQ);
            File file = new File(this.zJ.getDataDir(), z10 ? "files" : "shared_prefs");
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.common.Ry.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains(Ry.this.QlQ);
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : listFiles) {
                    if (z10) {
                        try {
                            com.bytedance.sdk.component.utils.KN.zJ(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        this.zJ.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File file3 = new File(zJ());
            if (file3.exists() && file3.isDirectory()) {
                com.bytedance.sdk.component.utils.KN.zJ(file3);
            }
        } catch (Throwable unused3) {
        }
    }

    /* loaded from: classes.dex */
    public static class tU {
        protected final String Ry;
        private final HashSet<String> jC = new HashSet<>();
        String tU = "material_data";
        String zJ = "has_played";
        String LbE = "create_time";
        String QlQ = "in_use_process";
        String KN = "req_id";
        String ISU = "ad_slot";

        public tU(String str) {
            this.Ry = TextUtils.isEmpty(str) ? "" : str;
        }

        public void ISU(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry(str), this.QlQ, com.bytedance.sdk.component.utils.FtF.tU(com.bytedance.sdk.openadsdk.core.FtF.Ry()));
                this.jC.add(str);
            } catch (Throwable unused) {
            }
        }

        public boolean KN(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry(str), this.zJ, true);
            } catch (Throwable unused) {
                return true;
            }
        }

        public String LbE(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU(Ry(str), this.ISU, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public void QM(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry(str));
                this.jC.remove(str);
            } catch (Throwable unused) {
            }
        }

        public long QlQ(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry(str), this.LbE, 0L);
            } catch (Throwable unused) {
                return 0L;
            }
        }

        protected String Ry(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.Ry + "_cache_" + str;
        }

        public boolean jC(String str) {
            String Ry;
            String tU;
            try {
                Ry = Ry(str);
                tU = com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU(Ry, this.QlQ, "");
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(tU)) {
                return false;
            }
            if (tU.equals(com.bytedance.sdk.component.utils.FtF.tU(com.bytedance.sdk.openadsdk.core.FtF.Ry())) && !this.jC.contains(str)) {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry, this.QlQ, "");
                return false;
            }
            return true;
        }

        public String tU(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU(Ry(str), this.tU, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public String zJ(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU(Ry(str), this.KN, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public void Ry(AdSlot adSlot, String str, String str2) {
            try {
                String codeId = adSlot.getCodeId();
                String Ry = Ry(codeId);
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry, this.zJ, Boolean.FALSE);
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry, this.LbE, Long.valueOf(System.currentTimeMillis()));
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry, this.tU, str);
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry, this.QlQ, "");
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry, this.KN, str2);
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry(Ry, this.ISU, adSlot.toJsonObj().toString());
                this.jC.remove(codeId);
            } catch (Throwable unused) {
            }
        }
    }

    public boolean zJ(String str) {
        return this.LbE.jC(str);
    }

    public static boolean Ry() {
        return com.bytedance.sdk.openadsdk.ri.Ry.Ry("material_cache_disk_format", 0) == 1;
    }

    public static Ry Ry(String str) {
        Ry ry;
        HashMap<String, Ry> hashMap = Ry;
        Ry ry2 = hashMap.get(str);
        if (ry2 == null) {
            synchronized (Ry.class) {
                ry = hashMap.get(str);
                if (ry == null) {
                    ry = new Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), str);
                    hashMap.put(str, ry);
                }
            }
            return ry;
        }
        return ry2;
    }

    public static void Ry(String str, tU tUVar) {
        tU.put(str, tUVar);
    }

    public void Ry(String str, vv vvVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String zJ = this.LbE.zJ(str);
        String Vr = vvVar != null ? vvVar.Vr() : "";
        if (TextUtils.isEmpty(zJ) || TextUtils.isEmpty(Vr) || zJ.equals(Vr)) {
            this.LbE.QM(str);
        }
    }

    private boolean tU(vv vvVar) {
        if (vvVar != null) {
            return pIU.ACI(vvVar) || vvVar.Jl() != null;
        }
        return false;
    }

    public void tU(String str) {
        this.LbE.ISU(str);
    }

    public void Ry(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        vv KN;
        if (ry == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (KN = ry.KN()) == null || KN.aaW() == 2) {
            return;
        }
        try {
            this.LbE.Ry(adSlot, ry.fzd(), ry.tU());
        } catch (Throwable unused) {
        }
    }

    public String Ry(vv vvVar) {
        if (vvVar == null || vvVar.Jl() == null || TextUtils.isEmpty(vvVar.Jl().B())) {
            return null;
        }
        return Ry(vvVar.Jl().B(), vvVar.Jl().y(), vvVar.XJ());
    }

    public String Ry(String str, String str2, int i10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.component.utils.QlQ.Ry(str);
        }
        File Ry2 = Ry(str2, i10);
        if (Ry2 == null || !Ry2.exists() || !Ry2.isFile() || Ry2.length() <= 0) {
            return null;
        }
        return Ry2.getAbsolutePath();
    }

    public com.bytedance.sdk.openadsdk.core.model.Ry Ry(String str, boolean z10) {
        com.bytedance.sdk.openadsdk.core.model.Ry ry;
        AdSlot tU2;
        vv KN;
        try {
            String tU3 = this.LbE.tU(str);
            if (!TextUtils.isEmpty(tU3)) {
                JSONObject jSONObject = new JSONObject(tU3);
                if (jSONObject.has("cypher")) {
                    jSONObject = com.bytedance.sdk.openadsdk.core.FtF.zJ().Ry(jSONObject);
                }
                if (jSONObject.has("creatives")) {
                    ry = com.bytedance.sdk.openadsdk.core.model.Ry.zJ(jSONObject);
                } else {
                    vv Ry2 = com.bytedance.sdk.openadsdk.core.tU.Ry(jSONObject);
                    com.bytedance.sdk.openadsdk.core.model.Ry ry2 = new com.bytedance.sdk.openadsdk.core.model.Ry();
                    ry2.Ry(Ry2);
                    ry = ry2;
                }
                if (ry != null && ry.QlQ()) {
                    if (z10) {
                        Iterator<vv> it2 = ry.LbE().iterator();
                        while (it2.hasNext()) {
                            if (!tU(it2.next())) {
                                it2.remove();
                            }
                        }
                    }
                    if (ry.QlQ()) {
                        String LbE = this.LbE.LbE(str);
                        if (!TextUtils.isEmpty(LbE) && (tU2 = com.bytedance.sdk.openadsdk.core.tU.tU(new JSONObject(LbE))) != null && (KN = ry.KN()) != null) {
                            KN.Ry(tU2);
                        }
                        return ry;
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.model.Ry Ry(String str, long j10) {
        long QlQ = this.LbE.QlQ(str);
        boolean KN = this.LbE.KN(str);
        if (!(System.currentTimeMillis() - QlQ < j10) || KN) {
            return null;
        }
        return Ry(str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final boolean z10, final vv vvVar, final long j10, String str) {
        Long remove = this.KN.remove(vvVar);
        final long elapsedRealtime = remove == null ? 0L : SystemClock.elapsedRealtime() - remove.longValue();
        final String str2 = z10 ? "load_video_success" : "load_video_error";
        final String str3 = (z10 || str == null) ? null : str;
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry(str2, false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.common.Ry.2
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry(str2).tU(xD.Ry(z10, vvVar, elapsedRealtime, j10, str3).toString());
            }
        });
    }

    public void Ry(final vv vvVar, final InterfaceC0226Ry<Object> interfaceC0226Ry) {
        this.KN.put(vvVar, Long.valueOf(SystemClock.elapsedRealtime()));
        if (vvVar.Jl() != null && !TextUtils.isEmpty(vvVar.Jl().B())) {
            String B = vvVar.Jl().B();
            File Ry2 = Ry(vvVar.Jl().y(), vvVar.XJ());
            com.bytedance.sdk.component.ISU.tU.Ry LbE = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().LbE();
            LbE.tU(B);
            LbE.Ry(Ry2.getParent(), Ry2.getName());
            LbE.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.common.Ry.3
                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                    if (tUVar.KN() && tUVar.QlQ() != null && tUVar.QlQ().exists()) {
                        InterfaceC0226Ry interfaceC0226Ry2 = interfaceC0226Ry;
                        if (interfaceC0226Ry2 != null) {
                            interfaceC0226Ry2.Ry(true, null);
                        }
                        Ry.this.Ry(true, vvVar, tUVar.Ry(), tUVar.tU());
                        return;
                    }
                    InterfaceC0226Ry interfaceC0226Ry3 = interfaceC0226Ry;
                    if (interfaceC0226Ry3 != null) {
                        interfaceC0226Ry3.Ry(false, null);
                    }
                    Ry.this.Ry(false, vvVar, tUVar.Ry(), tUVar.tU());
                }

                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                    InterfaceC0226Ry interfaceC0226Ry2 = interfaceC0226Ry;
                    if (interfaceC0226Ry2 != null) {
                        interfaceC0226Ry2.Ry(false, null);
                    }
                    Ry.this.Ry(false, vvVar, -2L, iOException.getMessage());
                }
            });
            return;
        }
        if (interfaceC0226Ry != null) {
            interfaceC0226Ry.Ry(false, null);
        }
        Ry(false, vvVar, -1L, null);
    }

    private File Ry(String str, int i10) {
        return new File(CacheDirFactory.getICacheDir(i10).Ry(), str);
    }
}
