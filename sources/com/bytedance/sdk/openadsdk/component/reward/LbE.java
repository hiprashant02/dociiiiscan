package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.Ry;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class LbE {
    private static volatile LbE Ry;
    private final Map<vv, Long> LbE = Collections.synchronizedMap(new HashMap());
    private final Context tU;
    private final Ry.tU zJ;

    private LbE(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = FtF.Ry();
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.tU = applicationContext;
        this.zJ = new Ry.tU("sp_full_screen_video");
    }

    private boolean tU(vv vvVar) {
        if (vvVar != null) {
            if (pIU.zJ(vvVar) || vvVar.Jl() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void Ry(String str, vv vvVar) {
        if (com.bytedance.sdk.openadsdk.common.Ry.Ry()) {
            com.bytedance.sdk.openadsdk.common.Ry.Ry("sp_full_screen_video").Ry(str, vvVar);
        } else if (TextUtils.isEmpty(str)) {
        } else {
            String zJ = this.zJ.zJ(str);
            String Vr = vvVar != null ? vvVar.Vr() : "";
            if (TextUtils.isEmpty(zJ) || TextUtils.isEmpty(Vr) || zJ.equals(Vr)) {
                this.zJ.QM(str);
            }
        }
    }

    public void Ry() {
        File[] listFiles;
        File[] listFiles2;
        if (com.bytedance.sdk.openadsdk.common.Ry.Ry()) {
            com.bytedance.sdk.openadsdk.common.Ry.Ry("sp_full_screen_video").tU();
            return;
        }
        try {
            boolean z10 = com.bytedance.sdk.openadsdk.core.QM.ISU("sp_full_screen_video");
            File file = new File(this.tU.getDataDir(), z10 ? "files" : "shared_prefs");
            if (file.exists() && file.isDirectory() && (listFiles2 = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.LbE.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains("sp_full_screen_video");
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : listFiles2) {
                    if (z10) {
                        try {
                            com.bytedance.sdk.component.utils.KN.zJ(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        this.tU.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File cacheDir = this.tU.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (listFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.LbE.2
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains("full_screen_video_cache");
                    }
                    return false;
                }
            })) == null) {
                return;
            }
            for (File file3 : listFiles) {
                try {
                    com.bytedance.sdk.component.utils.KN.zJ(file3);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void Ry(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        vv KN;
        if (com.bytedance.sdk.openadsdk.common.Ry.Ry()) {
            com.bytedance.sdk.openadsdk.common.Ry.Ry("sp_full_screen_video").Ry(adSlot, ry);
        } else if (ry == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (KN = ry.KN()) == null || KN.aaW() == 2) {
        } else {
            try {
                this.zJ.Ry(adSlot, ry.yN().toString(), ry.tU());
            } catch (Throwable unused) {
            }
        }
    }

    public static LbE Ry(Context context) {
        if (Ry == null) {
            synchronized (LbE.class) {
                if (Ry == null) {
                    Ry = new LbE(context);
                }
            }
        }
        return Ry;
    }

    public String Ry(vv vvVar) {
        if (com.bytedance.sdk.openadsdk.common.Ry.Ry()) {
            return com.bytedance.sdk.openadsdk.common.Ry.Ry("sp_full_screen_video").Ry(vvVar);
        }
        if (vvVar == null || vvVar.Jl() == null || TextUtils.isEmpty(vvVar.Jl().B())) {
            return null;
        }
        return Ry(vvVar.Jl().B(), vvVar.Jl().y(), vvVar.XJ());
    }

    public String Ry(String str, String str2, int i10) {
        if (com.bytedance.sdk.openadsdk.common.Ry.Ry()) {
            return com.bytedance.sdk.openadsdk.common.Ry.Ry("sp_full_screen_video").Ry(str, str2, i10);
        }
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
        if (com.bytedance.sdk.openadsdk.common.Ry.Ry()) {
            com.bytedance.sdk.openadsdk.common.Ry Ry2 = com.bytedance.sdk.openadsdk.common.Ry.Ry("sp_full_screen_video");
            com.bytedance.sdk.openadsdk.core.model.Ry Ry3 = Ry2.Ry(str, 10500000L);
            if (z10 && Ry3 != null && QlQ.tU() == 2 && Ry2.zJ(str)) {
                return null;
            }
            return Ry3;
        }
        long QlQ = this.zJ.QlQ(str);
        boolean KN = this.zJ.KN(str);
        boolean jC = this.zJ.jC(str);
        int tU = QlQ.tU();
        if ((System.currentTimeMillis() - QlQ < 10500000) && !KN && (!z10 || tU != 2 || !jC)) {
            try {
                String tU2 = this.zJ.tU(str);
                if (!TextUtils.isEmpty(tU2)) {
                    JSONObject jSONObject = new JSONObject(tU2);
                    if (jSONObject.has("cypher")) {
                        jSONObject = FtF.zJ().Ry(jSONObject);
                    }
                    if (jSONObject.has("creatives")) {
                        ry = com.bytedance.sdk.openadsdk.core.model.Ry.zJ(jSONObject);
                    } else {
                        vv Ry4 = com.bytedance.sdk.openadsdk.core.tU.Ry(jSONObject);
                        com.bytedance.sdk.openadsdk.core.model.Ry ry2 = new com.bytedance.sdk.openadsdk.core.model.Ry();
                        ry2.Ry(Ry4);
                        ry = ry2;
                    }
                    if (ry != null && ry.QlQ()) {
                        Iterator<vv> it2 = ry.LbE().iterator();
                        while (it2.hasNext()) {
                            if (!tU(it2.next())) {
                                it2.remove();
                            }
                        }
                        if (ry.QlQ()) {
                            return ry;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final boolean z10, final vv vvVar, final long j10, String str) {
        Long remove = this.LbE.remove(vvVar);
        final long elapsedRealtime = remove == null ? 0L : SystemClock.elapsedRealtime() - remove.longValue();
        final String str2 = z10 ? "load_video_success" : "load_video_error";
        final String str3 = (z10 || str == null) ? null : str;
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry(str2, false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.LbE.3
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry(str2).tU(xD.Ry(z10, vvVar, elapsedRealtime, j10, str3).toString());
            }
        });
    }

    public void Ry(final vv vvVar, final Ry.InterfaceC0226Ry<Object> interfaceC0226Ry) {
        if (!com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry()) {
            interfaceC0226Ry.Ry(true, null);
        } else if (com.bytedance.sdk.openadsdk.common.Ry.Ry()) {
            com.bytedance.sdk.openadsdk.common.Ry.Ry("sp_full_screen_video").Ry(vvVar, interfaceC0226Ry);
        } else {
            this.LbE.put(vvVar, Long.valueOf(SystemClock.elapsedRealtime()));
            if (vvVar.Jl() != null && !TextUtils.isEmpty(vvVar.Jl().B())) {
                String B = vvVar.Jl().B();
                File Ry2 = Ry(vvVar.Jl().y(), vvVar.XJ());
                com.bytedance.sdk.component.ISU.tU.Ry LbE = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().LbE();
                LbE.tU(B);
                LbE.Ry(Ry2.getParent(), Ry2.getName());
                LbE.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.LbE.4
                    @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                    public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                        if (tUVar.KN() && tUVar.QlQ() != null && tUVar.QlQ().exists()) {
                            Ry.InterfaceC0226Ry interfaceC0226Ry2 = interfaceC0226Ry;
                            if (interfaceC0226Ry2 != null) {
                                interfaceC0226Ry2.Ry(true, null);
                            }
                            LbE.this.Ry(true, vvVar, tUVar.Ry(), tUVar.tU());
                            return;
                        }
                        Ry.InterfaceC0226Ry interfaceC0226Ry3 = interfaceC0226Ry;
                        if (interfaceC0226Ry3 != null) {
                            interfaceC0226Ry3.Ry(false, null);
                        }
                        LbE.this.Ry(false, vvVar, tUVar.Ry(), tUVar.tU());
                    }

                    @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                    public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                        Ry.InterfaceC0226Ry interfaceC0226Ry2 = interfaceC0226Ry;
                        if (interfaceC0226Ry2 != null) {
                            interfaceC0226Ry2.Ry(false, null);
                        }
                        LbE.this.Ry(false, vvVar, -2L, iOException.getMessage());
                    }
                });
                return;
            }
            if (interfaceC0226Ry != null) {
                interfaceC0226Ry.Ry(false, null);
            }
            Ry(false, vvVar, -1L, null);
        }
    }

    private File Ry(String str, int i10) {
        return new File(CacheDirFactory.getICacheDir(i10).Ry(), str);
    }

    public void Ry(String str) {
        if (com.bytedance.sdk.openadsdk.common.Ry.Ry()) {
            com.bytedance.sdk.openadsdk.common.Ry.Ry("sp_full_screen_video").tU(str);
        } else {
            this.zJ.ISU(str);
        }
    }
}
