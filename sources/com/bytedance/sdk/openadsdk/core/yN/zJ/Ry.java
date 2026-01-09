package com.bytedance.sdk.openadsdk.core.yN.zJ;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.KN;
import com.bytedance.sdk.component.utils.QlQ;
import com.bytedance.sdk.component.utils.fzd;
import com.bytedance.sdk.component.utils.utO;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.vv.Ry.LbE;
import com.ironsource.cc;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.vungle.ads.internal.e;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private static volatile Ry Ry;
    private String tU;
    private final Map<vv, tU> zJ = new ConcurrentHashMap();
    private final Map<String, JSONObject> LbE = new ConcurrentHashMap();
    private final AtomicBoolean QlQ = new AtomicBoolean(false);
    private final Set<String> KN = Collections.synchronizedSet(new HashSet());
    private final ConcurrentHashMap<String, com.bytedance.sdk.component.ISU.tU.Ry> ISU = new ConcurrentHashMap<>();
    private final Map<String, String> jC = new ConcurrentHashMap();

    /* renamed from: com.bytedance.sdk.openadsdk.core.yN.zJ.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0253Ry {
    }

    /* loaded from: classes.dex */
    private static class tU {
        long LbE;
        long Ry;
        long tU;
        long zJ;

        private tU() {
        }

        public tU LbE(long j10) {
            this.LbE = j10;
            return this;
        }

        public long Ry() {
            return this.tU - this.Ry;
        }

        public long tU() {
            return this.LbE - this.zJ;
        }

        public tU zJ(long j10) {
            this.zJ = j10;
            return this;
        }

        public tU Ry(long j10) {
            this.Ry = j10;
            return this;
        }

        public tU tU(long j10) {
            this.tU = j10;
            return this;
        }
    }

    private Ry() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File LbE(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return QlQ(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    private boolean QlQ(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    public static void zJ(File file) {
        try {
            if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
                return;
            }
            file.renameTo(file);
            file.lastModified();
        } catch (Throwable unused) {
        }
    }

    public void tU() {
        if (this.QlQ.get()) {
            return;
        }
        qi.Ry(new jC("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.1
            @Override // java.lang.Runnable
            public void run() {
                File[] listFiles;
                try {
                    String LbE = Ry.this.LbE();
                    if (!TextUtils.isEmpty(LbE)) {
                        File file = new File(LbE);
                        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                            for (File file2 : listFiles) {
                                if (file2 != null) {
                                    try {
                                        File Ry2 = Ry.Ry(file2);
                                        if (Ry2 != null && Ry2.exists()) {
                                            Ry.this.jC.put(file2.getName(), Ry2.getAbsolutePath());
                                        }
                                        Ry.this.Ry(Ry.this.LbE(Ry2), true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                com.bytedance.sdk.openadsdk.vv.Ry.zJ.Ry().Ry(Ry.this.jC);
                Ry.this.QlQ.set(true);
            }
        });
    }

    private String QlQ() {
        if (TextUtils.isEmpty(this.tU)) {
            try {
                File file = new File(FtF.Ry().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.tU = file.getAbsolutePath();
            } catch (Throwable th2) {
                AC.Ry("PlayableCache", "init root path error: ".concat(String.valueOf(th2)));
            }
        }
        return this.tU;
    }

    public static void tU(File file) {
        zJ(file);
        try {
            QM.tU().fzd().Ry(file);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String LbE() {
        File file = new File(QlQ(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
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

    public void tU(vv vvVar) {
        if (vvVar == null || vvVar.Jl() == null || TextUtils.isEmpty(vvVar.Jl().K()) || !com.bytedance.sdk.openadsdk.ri.Ry.Ry("can_cancel_playable", false)) {
            return;
        }
        com.bytedance.sdk.component.ISU.tU.Ry ry = this.ISU.get(vvVar.Jl().K());
        if (ry != null) {
            ry.tU();
        }
    }

    public Map<String, String> zJ() {
        return this.jC;
    }

    public boolean Ry(vv vvVar) {
        if (this.QlQ.get() && vvVar != null && vvVar.Jl() != null && vvVar.Jl().K() != null) {
            try {
                if (!TextUtils.isEmpty(this.jC.get(QlQ.Ry(vvVar.Jl().K())))) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject Ry(File file, boolean z10) {
        byte[] LbE;
        String tU2;
        try {
            if (!QlQ(file) || (LbE = KN.LbE(file)) == null || LbE.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                tU2 = com.bytedance.sdk.component.utils.Ry.zJ(new String(LbE));
            } else {
                tU2 = com.bytedance.sdk.component.LbE.Ry.tU(new String(LbE), com.bytedance.sdk.openadsdk.core.Ry.tU());
            }
            if (TextUtils.isEmpty(tU2)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(tU2);
            if (z10 && jSONObject.length() > 0) {
                this.LbE.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public WebResourceResponse Ry(String str, String str2, String str3) {
        WebResourceResponse Ry2;
        File Ry3;
        try {
            Ry2 = com.bytedance.sdk.openadsdk.vv.Ry.zJ.Ry().Ry(str3);
        } catch (Throwable th2) {
            AC.Ry("PlayableCache", "playable intercept error: ", th2);
        }
        if (Ry2 != null) {
            return Ry2;
        }
        if (this.QlQ.get() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                if ((str3.startsWith("http://") || str3.startsWith(AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX)) && str3.contains(MsalUtils.QUERY_STRING_SYMBOL)) {
                    str3 = str3.split("\\?")[0];
                    if (str3.endsWith("/")) {
                        str3 = str3.substring(0, str3.length() - 1);
                    }
                }
            } catch (Throwable unused) {
            }
            String Ry4 = fzd.Ry(FtF.Ry(), str3);
            com.bytedance.sdk.openadsdk.fzd.zJ.zJ(Ry4, str3);
            if (TextUtils.isEmpty(Ry4)) {
                return null;
            }
            String Ry5 = QlQ.Ry(str);
            if (TextUtils.isEmpty(Ry5)) {
                return null;
            }
            String str4 = this.jC.get(Ry5);
            if (!TextUtils.isEmpty(str4)) {
                Ry3 = new File(str4);
            } else {
                Ry3 = Ry(new File(LbE(), Ry5));
                if (Ry3 != null && Ry3.exists()) {
                    this.jC.put(Ry5, Ry3.getAbsolutePath());
                }
            }
            if (Ry3 != null && Ry3.exists()) {
                String Ry6 = Ry(str2);
                if (TextUtils.isEmpty(Ry6)) {
                    return null;
                }
                String replace = str3.replace(Ry6, "");
                if (!TextUtils.isEmpty(replace) && !replace.startsWith(AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX) && !replace.startsWith("http://")) {
                    File file = new File(Ry3, replace);
                    if (file.exists() && Ry(Ry5, replace, file) && file.getCanonicalPath().startsWith(Ry3.getCanonicalPath())) {
                        return new WebResourceResponse(Ry4, cc.N, new FileInputStream(file));
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static File Ry(File file) {
        File[] listFiles;
        if (file != null && file.isDirectory() && (listFiles = file.listFiles()) != null && listFiles.length != 0) {
            for (File file2 : listFiles) {
                if (file2 != null && file2.isFile() && e.AD_INDEX_FILE_NAME.equals(file2.getName())) {
                    return file;
                }
            }
            for (File file3 : listFiles) {
                if (file3 != null && file3.isDirectory()) {
                    return Ry(file3);
                }
            }
        }
        return null;
    }

    private String Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\?");
        if (split != null && split.length == 2) {
            String str2 = split[0];
            if (str2 != null && str2.endsWith("/")) {
                str = str.substring(0, split.length - 1);
            }
            String str3 = split[0];
            if (str3 != null && str3.endsWith(e.AD_INDEX_FILE_NAME)) {
                str = split[0];
            }
        }
        return str.replace(e.AD_INDEX_FILE_NAME, "");
    }

    private boolean Ry(String str, String str2, File file) {
        if (file != null && file.exists()) {
            JSONObject jSONObject = this.LbE.get(str);
            if (jSONObject == null) {
                return true;
            }
            String optString = jSONObject.optString(str2);
            if (optString != null && optString.equalsIgnoreCase(QlQ.Ry(file))) {
                return true;
            }
        }
        return false;
    }

    public void Ry(final vv vvVar, final InterfaceC0253Ry interfaceC0253Ry) {
        File file;
        if (LbE.Ry().tU() && vvVar != null && pIU.KN(vvVar) && vvVar.MSB() != null && !TextUtils.isEmpty(vvVar.MSB().getBidAdm())) {
            com.bytedance.sdk.openadsdk.core.yN.zJ.tU.Ry(vvVar, -705, "server bidding pre render");
            Ry(interfaceC0253Ry, false);
        } else if (vvVar != null && vvVar.Jl() != null && !TextUtils.isEmpty(vvVar.Jl().K())) {
            final String K = vvVar.Jl().K();
            if (this.KN.contains(K)) {
                return;
            }
            this.zJ.put(vvVar, new tU().Ry(System.currentTimeMillis()));
            com.bytedance.sdk.openadsdk.core.yN.zJ.tU.Ry(vvVar);
            String Ry2 = QlQ.Ry(K);
            final File file2 = new File(LbE(), Ry2);
            String str = this.jC.get(Ry2);
            if (TextUtils.isEmpty(str)) {
                file = Ry(file2);
                if (file != null && file.exists()) {
                    this.jC.put(Ry2, file.getAbsolutePath());
                }
            } else {
                file = new File(str);
            }
            if (file != null && file.exists()) {
                com.bytedance.sdk.openadsdk.core.yN.zJ.tU.Ry(vvVar, -702, (String) null);
                zJ(file2);
                this.zJ.remove(vvVar);
                Ry(interfaceC0253Ry, true);
                return;
            }
            try {
                KN.zJ(file2);
            } catch (Throwable unused) {
            }
            this.KN.add(K);
            String QlQ = QlQ();
            File file3 = new File(QlQ, Ry2 + ".zip");
            com.bytedance.sdk.component.ISU.tU.Ry LbE = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().LbE();
            this.ISU.put(K, LbE);
            LbE.tU(K);
            LbE.Ry(file3.getParent(), file3.getName());
            LbE.Ry(7);
            LbE.Ry("playable_download");
            LbE.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.2
                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, final com.bytedance.sdk.component.ISU.tU tUVar) {
                    Ry.this.KN.remove(K);
                    Ry.this.ISU.remove(K);
                    final tU tUVar2 = (tU) Ry.this.zJ.remove(vvVar);
                    if (tUVar2 != null) {
                        tUVar2.tU(System.currentTimeMillis());
                    }
                    if (tUVar.KN() && tUVar.QlQ() != null && tUVar.QlQ().exists()) {
                        qi.tU(new jC("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                boolean z10;
                                long j10;
                                long j11;
                                try {
                                    tU tUVar3 = tUVar2;
                                    if (tUVar3 != null) {
                                        tUVar3.zJ(System.currentTimeMillis());
                                    }
                                    utO.Ry(tUVar.QlQ().getAbsolutePath(), file2.getAbsolutePath());
                                    tU tUVar4 = tUVar2;
                                    if (tUVar4 != null) {
                                        tUVar4.LbE(System.currentTimeMillis());
                                    }
                                    tU tUVar5 = tUVar2;
                                    if (tUVar5 != null) {
                                        j10 = tUVar5.Ry();
                                        j11 = tUVar2.tU();
                                    } else {
                                        j10 = 0;
                                        j11 = 0;
                                    }
                                    com.bytedance.sdk.openadsdk.core.yN.zJ.tU.Ry(vvVar, j10, j11);
                                    Ry.tU(file2);
                                    z10 = true;
                                    try {
                                        File Ry3 = Ry.Ry(file2);
                                        if (Ry3 != null && Ry3.exists()) {
                                            Ry.this.jC.put(file2.getName(), Ry3.getAbsolutePath());
                                        }
                                        Ry.this.Ry(Ry.this.LbE(Ry3), true);
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable th2) {
                                    AC.Ry("PlayableCache", "unzip error: ", th2);
                                    com.bytedance.sdk.openadsdk.core.yN.zJ.tU.Ry(vvVar, -704, th2.getMessage());
                                    z10 = false;
                                }
                                try {
                                    tUVar.QlQ().delete();
                                } catch (Throwable unused3) {
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                Ry.this.Ry(interfaceC0253Ry, z10);
                            }
                        });
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.yN.zJ.tU.Ry(vvVar, tUVar.Ry() != 0 ? tUVar.Ry() : -700, (String) null);
                    Ry.this.Ry(interfaceC0253Ry, false);
                }

                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                    Ry.this.KN.remove(K);
                    Ry.this.ISU.remove(K);
                    Ry.this.zJ.remove(vvVar);
                    com.bytedance.sdk.openadsdk.core.yN.zJ.tU.Ry(vvVar, -700, iOException.getMessage());
                    Ry.this.Ry(interfaceC0253Ry, false);
                }
            });
        } else {
            com.bytedance.sdk.openadsdk.core.yN.zJ.tU.Ry(vvVar, -701, (String) null);
            Ry(interfaceC0253Ry, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final InterfaceC0253Ry interfaceC0253Ry, final boolean z10) {
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.3
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }
}
