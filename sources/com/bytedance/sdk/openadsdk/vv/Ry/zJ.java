package com.bytedance.sdk.openadsdk.vv.Ry;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.utO;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.vv.tU.Ry;
import com.ironsource.ge;
import com.microsoft.identity.client.internal.MsalUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class zJ {
    private static volatile zJ Ry;
    private String LbE;
    private final Set<String> QlQ = Collections.synchronizedSet(new HashSet());
    private String tU;
    private String zJ;

    private String KN() {
        if (TextUtils.isEmpty(this.LbE)) {
            String str = LbE() + File.separator + "pregames";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.LbE = str;
        }
        return this.LbE;
    }

    private String LbE() {
        if (TextUtils.isEmpty(this.tU)) {
            try {
                File file = new File(FtF.Ry().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.tU = file.getAbsolutePath();
            } catch (Throwable th2) {
                AC.Ry("PlayableResManager", "init root path error: ".concat(String.valueOf(th2)));
            }
        }
        return this.tU;
    }

    private String QlQ() {
        if (TextUtils.isEmpty(this.zJ)) {
            String str = LbE() + File.separator + "common";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.zJ = str;
        }
        return this.zJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ() {
        qi.Ry(new jC("pag_plb_res_check") { // from class: com.bytedance.sdk.openadsdk.vv.Ry.zJ.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.vv.tU.Ry tU = com.bytedance.sdk.openadsdk.vv.tU.Ry.tU(com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("pag_plb_config", ge.B, ""));
                if (tU != null) {
                    zJ.this.Ry(tU, null, 0);
                }
            }
        });
    }

    public void tU() {
        if (com.bytedance.sdk.openadsdk.core.settings.AC.Ry() && com.bytedance.sdk.openadsdk.ri.Ry.Ry("plb_res_enable", 0) == 1) {
            long currentTimeMillis = System.currentTimeMillis() - com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("pag_plb_config", "last_update_time", 0L);
            final String Ry2 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("plb_res", "");
            long Ry3 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("plb_res_fetch_interval", 3600000);
            if (currentTimeMillis < ((Ry3 <= 0 || Ry3 > 259200000) ? 3600000L : 3600000L) || TextUtils.isEmpty(Ry2)) {
                return;
            }
            int Ry4 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("plb_res_delay_fetch_time", 0);
            if (Ry4 <= 0) {
                tU(Ry2);
            } else {
                fzd.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.zJ.3
                    @Override // java.lang.Runnable
                    public void run() {
                        zJ.this.tU(Ry2);
                    }
                }, Ry4);
            }
        }
    }

    private static String zJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf(MsalUtils.QUERY_STRING_SYMBOL);
        if (indexOf != -1) {
            str = str.substring(0, indexOf);
        }
        int lastIndexOf = str.lastIndexOf(".");
        if (lastIndexOf == -1) {
            return "";
        }
        return "." + str.substring(lastIndexOf + 1);
    }

    public static zJ Ry() {
        if (Ry == null) {
            synchronized (zJ.class) {
                if (Ry == null) {
                    Ry = new zJ();
                }
            }
        }
        return Ry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(final String str) {
        qi.Ry(new jC("pag_plb_update_config") { // from class: com.bytedance.sdk.openadsdk.vv.Ry.zJ.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.ISU.tU.tU zJ = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().zJ();
                try {
                    zJ.tU(com.bytedance.sdk.openadsdk.jC.LbE.Ry(zJ, str));
                    com.bytedance.sdk.component.ISU.tU Ry2 = zJ.Ry();
                    if (Ry2 != null && Ry2.KN()) {
                        String LbE = Ry2.LbE();
                        com.bytedance.sdk.openadsdk.vv.tU.Ry tU = com.bytedance.sdk.openadsdk.vv.tU.Ry.tU(LbE);
                        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("pag_plb_config", "last_update_time", Long.valueOf(System.currentTimeMillis()));
                        if (tU != null) {
                            com.bytedance.sdk.openadsdk.vv.tU.Ry tU2 = com.bytedance.sdk.openadsdk.vv.tU.Ry.tU(com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("pag_plb_config", ge.B, ""));
                            if (tU2 == null || !tU.Ry().equals(tU2.Ry())) {
                                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("pag_plb_config", ge.B, LbE);
                                zJ.this.Ry(tU, tU2, 1);
                            }
                        }
                    }
                } catch (Exception e10) {
                    AC.Ry("PlayableResManager", e10.getMessage());
                }
            }
        });
    }

    public void Ry(Map<String, String> map) {
        File[] listFiles;
        if (com.bytedance.sdk.openadsdk.core.settings.AC.Ry() && com.bytedance.sdk.openadsdk.ri.Ry.Ry("plb_res_enable", 0) == 1) {
            String KN = KN();
            if (!TextUtils.isEmpty(KN)) {
                File file = new File(KN);
                if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                    for (File file2 : listFiles) {
                        if (file2 != null) {
                            try {
                                File Ry2 = com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry(file2);
                                if (Ry2 != null && Ry2.exists()) {
                                    map.put(file2.getName(), Ry2.getAbsolutePath());
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
            int Ry3 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("plb_res_delay_fetch_time", 0);
            if (Ry3 <= 0) {
                zJ();
            } else {
                fzd.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.zJ.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zJ.this.zJ();
                    }
                }, Ry3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Ry(com.bytedance.sdk.openadsdk.vv.tU.Ry ry, com.bytedance.sdk.openadsdk.vv.tU.Ry ry2, int i10) {
        List<Ry.C0264Ry> list = null;
        Ry(ry.tU(), ry2 == null ? null : ry2.tU(), 1, i10);
        List<Ry.C0264Ry> zJ = ry.zJ();
        if (ry2 != null) {
            list = ry2.zJ();
        }
        Ry(zJ, list, 2, i10);
    }

    private void Ry(List<Ry.C0264Ry> list, List<Ry.C0264Ry> list2, int i10, int i11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String QlQ = i10 == 1 ? QlQ() : KN();
        for (Ry.C0264Ry c0264Ry : list) {
            String Ry2 = c0264Ry.Ry();
            String Ry3 = com.bytedance.sdk.component.QlQ.zJ.zJ.zJ.Ry(Ry2);
            if (!TextUtils.isEmpty(Ry3)) {
                if (i10 == 1) {
                    Ry3 = Ry3 + zJ(Ry2);
                }
                String str = Ry3;
                File file = new File(QlQ, str);
                boolean exists = file.exists();
                if (i11 == 1) {
                    if (exists && list2 != null && list2.contains(c0264Ry)) {
                        com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.zJ(file);
                    }
                    Ry(Ry2, QlQ, str, i10, file, exists);
                } else if (!exists) {
                    Ry(Ry2, QlQ, str, i10, file, exists);
                }
            }
        }
    }

    private void Ry(final String str, final String str2, final String str3, final int i10, final File file, final boolean z10) {
        String concat;
        if (this.QlQ.contains(str)) {
            return;
        }
        if (i10 == 2) {
            concat = str3 + ".zip";
        } else {
            concat = z10 ? "tmp".concat(String.valueOf(str3)) : str3;
        }
        this.QlQ.add(str);
        com.bytedance.sdk.component.ISU.tU.Ry LbE = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().LbE();
        LbE.tU(str);
        LbE.Ry(str2, concat);
        final com.bytedance.sdk.component.ISU.tU Ry2 = LbE.Ry();
        this.QlQ.remove(str);
        if (Ry2 != null && Ry2.KN() && Ry2.QlQ() != null && Ry2.QlQ().exists()) {
            if (i10 == 2) {
                qi.tU(new jC("downloadZip") { // from class: com.bytedance.sdk.openadsdk.vv.Ry.zJ.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (z10) {
                                file.delete();
                            }
                            String str4 = str2 + File.separator + str3;
                            utO.Ry(Ry2.QlQ().getAbsolutePath(), str4);
                            File file2 = new File(str4);
                            File Ry3 = com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry(file2);
                            if (Ry3 != null && Ry3.exists()) {
                                com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().zJ().put(file2.getName(), Ry3.getAbsolutePath());
                            }
                            com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.tU(file2);
                        } catch (Throwable th2) {
                            AC.Ry("PlayableResManager", "unzip error: ", th2, "tp=", Integer.valueOf(i10), ", url=", str);
                        }
                        try {
                            Ry2.QlQ().delete();
                        } catch (Throwable unused) {
                        }
                    }
                });
                return;
            } else if (z10) {
                file.delete();
                Ry2.QlQ().renameTo(file);
                return;
            } else {
                return;
            }
        }
        File file2 = new File(str2 + File.separator + str3 + ".tmp");
        if (file2.exists()) {
            try {
                file2.delete();
            } catch (Throwable unused) {
            }
        }
    }

    public WebResourceResponse Ry(String str) {
        if (com.bytedance.sdk.openadsdk.core.settings.AC.Ry() && com.bytedance.sdk.openadsdk.ri.Ry.Ry("plb_res_enable", 0) == 1) {
            String Ry2 = com.bytedance.sdk.component.QlQ.zJ.zJ.zJ.Ry(str);
            if (TextUtils.isEmpty(Ry2)) {
                return null;
            }
            String QlQ = QlQ();
            File file = new File(QlQ, Ry2 + zJ(str));
            if (file.exists()) {
                try {
                    return new WebResourceResponse(com.bytedance.sdk.component.utils.fzd.Ry(FtF.Ry(), str), "UTF-8", new FileInputStream(file));
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }
}
