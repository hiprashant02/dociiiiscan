package com.bytedance.sdk.openadsdk.core.LbE;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.KN;
import com.bytedance.sdk.component.utils.QlQ;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.yN.zJ.zJ;
import com.bytedance.sdk.openadsdk.fzd.Ry.LbE;
import com.bytedance.sdk.openadsdk.multipro.tU;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private final List<String> Ry = new CopyOnWriteArrayList();
    private final zJ tU = new zJ(5, 5, true);
    private final ConcurrentHashMap<String, Long> zJ = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bytedance.sdk.openadsdk.core.LbE.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0232Ry {
        private static final Ry Ry = new Ry();
    }

    private boolean zJ(String str) {
        return !this.Ry.contains(str);
    }

    public File tU(String str) {
        String str2;
        String Ry = QlQ.Ry(str);
        if (Ry == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (tU.zJ()) {
            str2 = name + "/music/";
        } else {
            str2 = name + "//music/";
        }
        return KN.Ry(FtF.Ry(), tU.zJ(), str2, Ry);
    }

    public void zJ() {
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("music_preload_start", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.core.LbE.Ry.2
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                LbE Ry = LbE.tU().Ry("music_preload_start");
                Ry.Ry();
                return Ry;
            }
        });
    }

    public static Ry Ry() {
        return C0232Ry.Ry;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        List<vv> LbE = ry.LbE();
        if (LbE == null || LbE.size() == 0) {
            return;
        }
        for (int i10 = 0; i10 < LbE.size(); i10++) {
            vv vvVar = LbE.get(i10);
            if (vvVar != null) {
                Ry(vvVar);
            }
        }
    }

    public InputStream Ry(String str) {
        File tU = tU(str);
        if (tU != null && Ry(tU)) {
            try {
                return new FileInputStream(tU);
            } catch (Exception e10) {
                AC.Ry("MusicCacheManager", e10.getMessage());
            }
        }
        return null;
    }

    public void tU() {
        File Ry = Ry(FtF.Ry(), tU.zJ());
        Ry.getAbsolutePath();
        try {
            this.tU.Ry(Ry);
        } catch (IOException e10) {
            AC.Ry("MusicCacheManager", "trimFileCache fail", e10);
        }
    }

    private void Ry(vv vvVar) {
        vv.Ry cm2;
        String jOT;
        if (vvVar == null || (cm2 = vvVar.cm()) == null || (jOT = cm2.jOT()) == null || !jOT.contains("music_url")) {
            return;
        }
        zJ();
        String LbE = cm2.LbE();
        if (TextUtils.isEmpty(LbE)) {
            try {
                new JSONObject().put("result", 0);
            } catch (JSONException e10) {
                AC.Ry("MusicCacheManager", e10.getMessage());
            }
            Ry(0, -1L, Sdk$SDKError.Reason.AD_NO_FILL_VALUE, "music url string is null");
            return;
        }
        File tU = tU(LbE);
        if (tU == null) {
            return;
        }
        tU.getPath();
        if (Ry(tU)) {
            Ry(2, -1L, -1, null);
        } else {
            Ry(vvVar, LbE, tU);
        }
    }

    private boolean Ry(File file) {
        return file.exists() && file.length() != 0;
    }

    private void Ry(vv vvVar, String str, File file) {
        if (zJ(str)) {
            this.zJ.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            com.bytedance.sdk.component.ISU.tU.Ry LbE = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().LbE();
            LbE.tU(str);
            LbE.Ry(file.getParent(), file.getName());
            LbE.zJ(str);
            this.Ry.add(str);
            LbE.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.LbE.Ry.1
                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                    tUVar.zJ();
                    tUVar.Ry();
                    String zJ = zJVar.zJ();
                    Long l10 = (Long) Ry.this.zJ.get(zJ);
                    if (tUVar.KN() && tUVar.QlQ() != null && tUVar.QlQ().exists()) {
                        tUVar.QlQ();
                        if (l10 != null) {
                            Ry.this.zJ.remove(zJ);
                            Ry.this.Ry(1, SystemClock.elapsedRealtime() - l10.longValue(), -1, null);
                        }
                        try {
                            KN.tU(tUVar.QlQ());
                        } catch (IOException e10) {
                            AC.Ry("MusicCacheManager", e10.getMessage());
                        }
                    }
                    if (tUVar.KN() || l10 == null) {
                        return;
                    }
                    Ry.this.Ry(0, SystemClock.elapsedRealtime() - l10.longValue(), -2, "http response status code isn't 200");
                }

                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                    Long l10 = (Long) Ry.this.zJ.get(zJVar.zJ());
                    if (l10 != null) {
                        Ry.this.Ry(0, SystemClock.elapsedRealtime() - l10.longValue(), -2, "http response status code isn't 200");
                    }
                }
            });
        }
    }

    private File Ry(Context context, boolean z10) {
        String str;
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (tU.zJ()) {
            str = name + "/music";
        } else {
            str = name + "//music";
        }
        return KN.Ry(context, z10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final int i10, final long j10, final int i11, final String str) {
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("music_preload_finish", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.core.LbE.Ry.3
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i10);
                long j11 = j10;
                if (j11 != -1) {
                    jSONObject.put("load_duration", j11);
                }
                LbE tU = LbE.tU().Ry("music_preload_finish").tU(jSONObject.toString());
                if (!TextUtils.isEmpty(str)) {
                    tU.tU(i11);
                    tU.KN(str);
                }
                tU.Ry();
                return tU;
            }
        });
    }

    public void Ry(final boolean z10) {
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("music_cache", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.core.LbE.Ry.4
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z10);
                LbE tU = LbE.tU().Ry("music_cache").tU(jSONObject.toString());
                tU.Ry();
                return tU;
            }
        });
    }
}
