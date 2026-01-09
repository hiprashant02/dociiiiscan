package com.bytedance.sdk.component.ISU.zJ;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.tU.Ry.kj;
import com.bytedance.sdk.component.tU.Ry.yN;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class KN {
    private Context ISU;
    private boolean LbE;
    private tU QlQ;
    private QlQ jC;
    private int vv;
    private Ry zJ;
    private long tU = 0;
    private boolean KN = false;
    private int QM = 0;
    private long BOt = 19700101000L;
    private int jOT = 0;
    private HashMap<String, Integer> AC = new HashMap<>();
    private HashMap<String, Integer> yN = new HashMap<>();
    private int fzd = 0;

    /* renamed from: kj  reason: collision with root package name */
    private HashMap<String, Integer> f10659kj = new HashMap<>();
    private HashMap<String, Integer> pjf = new HashMap<>();
    private boolean FtF = true;
    private Map<String, Integer> ACI = new HashMap();
    Handler Ry = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.sdk.component.ISU.zJ.KN.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z10;
            if (message.what == 10000) {
                if (message.arg1 == 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                KN.this.tU(z10);
            }
        }
    };

    private KN() {
    }

    private void BOt() {
        this.jOT = 0;
        this.AC.clear();
        this.yN.clear();
        this.fzd = 0;
        this.f10659kj.clear();
        this.pjf.clear();
    }

    private void QM() {
        SharedPreferences sharedPreferences = this.ISU.getSharedPreferences(Ry(), 0);
        this.QM = sharedPreferences.getInt("tnc_probe_cmd", 0);
        this.BOt = sharedPreferences.getLong("tnc_probe_version", 19700101000L);
    }

    private boolean Ry(int i10) {
        return i10 >= 200 && i10 < 400;
    }

    public Map<String, String> ISU() {
        LbE KN = KN();
        if (KN != null) {
            return KN.LbE;
        }
        return null;
    }

    public LbE KN() {
        QlQ qlQ = this.jC;
        if (qlQ != null) {
            return qlQ.zJ();
        }
        return null;
    }

    public tU LbE() {
        return this.QlQ;
    }

    public void QlQ() {
        this.ACI.clear();
    }

    public QlQ jC() {
        return this.jC;
    }

    public Ry tU() {
        return this.zJ;
    }

    public boolean zJ() {
        return this.LbE;
    }

    private boolean LbE(String str) {
        Map<String, String> ISU = ISU();
        if (ISU == null) {
            return false;
        }
        String str2 = ISU.get(str);
        return (TextUtils.isEmpty(str2) || this.ACI.get(str2) == null || this.ACI.get(str2).intValue() < 3) ? false : true;
    }

    private void tU(String str) {
        Map<String, String> ISU;
        if (TextUtils.isEmpty(str) || (ISU = ISU()) == null || !ISU.containsValue(str)) {
            return;
        }
        if (this.ACI.get(str) == null) {
            this.ACI.put(str, 1);
        } else {
            this.ACI.put(str, Integer.valueOf(this.ACI.get(str).intValue() + 1));
        }
    }

    private void zJ(String str) {
        if (!TextUtils.isEmpty(str) && this.ACI.containsKey(str)) {
            this.ACI.put(str, 0);
        }
    }

    public String Ry() {
        return "ttnet_tnc_config" + this.vv;
    }

    public void Ry(boolean z10) {
        this.LbE = z10;
    }

    public void Ry(tU tUVar) {
        this.QlQ = tUVar;
    }

    public synchronized void Ry(Context context, boolean z10) {
        if (!this.KN) {
            this.ISU = context;
            this.FtF = z10;
            this.jC = new QlQ(context, z10, this.vv);
            if (z10) {
                QM();
            }
            this.zJ = jC.Ry().Ry(this.vv, this.ISU);
            this.KN = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(boolean z10) {
        LbE KN = KN();
        if (KN == null) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (z10 || this.tU + (KN.jOT * 1000) <= elapsedRealtime) {
            this.tU = elapsedRealtime;
            jC.Ry().Ry(this.vv, this.ISU).zJ();
        }
    }

    private boolean tU(int i10) {
        if (i10 < 100 || i10 >= 1000) {
            return true;
        }
        LbE KN = KN();
        return (KN == null || TextUtils.isEmpty(KN.yN) || !KN.yN.contains(String.valueOf(i10))) ? false : true;
    }

    public String Ry(String str) {
        String str2;
        Map<String, String> ISU;
        if (TextUtils.isEmpty(str) || str.contains("/network/get_network") || str.contains("/get_domains/v4") || str.contains("/ies/speed")) {
            return str;
        }
        String str3 = null;
        try {
            URL url = new URL(str);
            str2 = url.getProtocol();
            try {
                str3 = url.getHost();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        if ((!"http".equals(str2) && !AuthenticationConstants.HTTPS_PROTOCOL_STRING.equals(str2)) || TextUtils.isEmpty(str3) || LbE(str3) || (ISU = ISU()) == null || !ISU.containsKey(str3)) {
            return str;
        }
        String str4 = ISU.get(str3);
        if (TextUtils.isEmpty(str4)) {
            return str;
        }
        String str5 = str2 + "://" + str3;
        return str.startsWith(str5) ? str.replaceFirst(str5, str2 + "://" + str4) : str;
    }

    public KN(int i10) {
        this.vv = i10;
    }

    public synchronized void Ry(yN yNVar, kj kjVar) {
        URL url;
        if (yNVar == null || kjVar == null) {
            return;
        }
        if (this.FtF) {
            if (com.bytedance.sdk.component.ISU.LbE.QlQ.Ry(this.ISU)) {
                try {
                    url = yNVar.tU().Ry();
                } catch (Exception unused) {
                    url = null;
                }
                if (url == null) {
                    return;
                }
                String protocol = url.getProtocol();
                String host = url.getHost();
                String path = url.getPath();
                String Ry = Ry(yNVar);
                int zJ = kjVar.zJ();
                if ("http".equals(protocol) || AuthenticationConstants.HTTPS_PROTOCOL_STRING.equals(protocol)) {
                    if (TextUtils.isEmpty(Ry)) {
                        return;
                    }
                    LbE KN = KN();
                    if (KN != null && KN.tU) {
                        Ry(kjVar, host);
                    }
                    if (KN == null) {
                        return;
                    }
                    this.AC.size();
                    this.yN.size();
                    this.f10659kj.size();
                    this.pjf.size();
                    if (zJ > 0) {
                        if (Ry(zJ)) {
                            if (this.jOT > 0 || this.fzd > 0) {
                                BOt();
                            }
                            zJ(host);
                        } else if (!tU(zJ)) {
                            this.fzd++;
                            this.f10659kj.put(path, 0);
                            this.pjf.put(Ry, 0);
                            if (this.fzd >= KN.jC && this.f10659kj.size() >= KN.QM && this.pjf.size() >= KN.BOt) {
                                Ry(false, 0L);
                                BOt();
                            }
                            tU(host);
                        }
                    }
                }
            }
        }
    }

    private String Ry(yN yNVar) {
        if (yNVar == null || yNVar.tU() == null) {
            return "";
        }
        if (yNVar.tU().Ry() != null) {
            try {
            } catch (Exception unused) {
                return "";
            }
        }
        return InetAddress.getByName(yNVar.tU().Ry().getHost()).getHostAddress();
    }

    public synchronized void Ry(yN yNVar, Exception exc) {
        URL url;
        if (yNVar != null) {
            if (yNVar.tU() != null && exc != null) {
                if (this.FtF) {
                    if (com.bytedance.sdk.component.ISU.LbE.QlQ.Ry(this.ISU)) {
                        try {
                            url = yNVar.tU().Ry();
                        } catch (Exception unused) {
                            url = null;
                        }
                        if (url == null) {
                            return;
                        }
                        String protocol = url.getProtocol();
                        String host = url.getHost();
                        String path = url.getPath();
                        String Ry = Ry(yNVar);
                        if ("http".equals(protocol) || AuthenticationConstants.HTTPS_PROTOCOL_STRING.equals(protocol)) {
                            LbE KN = KN();
                            if (KN == null) {
                                return;
                            }
                            this.AC.size();
                            this.yN.size();
                            this.f10659kj.size();
                            this.pjf.size();
                            this.jOT++;
                            this.AC.put(path, 0);
                            this.yN.put(Ry, 0);
                            if (this.jOT >= KN.QlQ && this.AC.size() >= KN.KN && this.yN.size() >= KN.ISU) {
                                Ry(false, 0L);
                                BOt();
                            }
                            tU(host);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(com.bytedance.sdk.component.tU.Ry.kj r9, java.lang.String r10) {
        /*
            r8 = this;
            if (r9 != 0) goto L3
            return
        L3:
            boolean r10 = r8.FtF
            if (r10 != 0) goto L8
            return
        L8:
            java.lang.String r10 = "tnc-cmd"
            r0 = 0
            java.lang.String r9 = r9.Ry(r10, r0)
            boolean r10 = android.text.TextUtils.isEmpty(r9)
            if (r10 == 0) goto L16
            return
        L16:
            java.lang.String r10 = "@"
            java.lang.String[] r9 = r9.split(r10)
            if (r9 == 0) goto L83
            int r10 = r9.length
            r0 = 2
            if (r10 == r0) goto L23
            goto L83
        L23:
            r10 = 1
            r0 = 0
            r2 = 0
            r3 = r9[r2]     // Catch: java.lang.Throwable -> L34
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Throwable -> L34
            r9 = r9[r10]     // Catch: java.lang.Throwable -> L35
            long r4 = java.lang.Long.parseLong(r9)     // Catch: java.lang.Throwable -> L35
            goto L36
        L34:
            r3 = r2
        L35:
            r4 = r0
        L36:
            long r6 = r8.BOt
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 > 0) goto L3d
            return
        L3d:
            r8.QM = r3
            r8.BOt = r4
            android.content.Context r9 = r8.ISU
            java.lang.String r6 = r8.Ry()
            android.content.SharedPreferences r9 = r9.getSharedPreferences(r6, r2)
            android.content.SharedPreferences$Editor r9 = r9.edit()
            java.lang.String r2 = "tnc_probe_cmd"
            android.content.SharedPreferences$Editor r9 = r9.putInt(r2, r3)
            java.lang.String r2 = "tnc_probe_version"
            android.content.SharedPreferences$Editor r9 = r9.putLong(r2, r4)
            r9.apply()
            int r9 = r8.QM
            r2 = 10000(0x2710, float:1.4013E-41)
            if (r9 != r2) goto L83
            com.bytedance.sdk.component.ISU.zJ.LbE r9 = r8.KN()
            if (r9 != 0) goto L6b
            return
        L6b:
            java.util.Random r2 = new java.util.Random
            long r3 = java.lang.System.currentTimeMillis()
            r2.<init>(r3)
            int r9 = r9.AC
            if (r9 <= 0) goto L80
            int r9 = r2.nextInt(r9)
            long r0 = (long) r9
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
        L80:
            r8.Ry(r10, r0)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ISU.zJ.KN.Ry(com.bytedance.sdk.component.tU.Ry.kj, java.lang.String):void");
    }

    private void Ry(boolean z10, long j10) {
        if (this.Ry.hasMessages(10000)) {
            return;
        }
        Message obtainMessage = this.Ry.obtainMessage();
        obtainMessage.what = 10000;
        obtainMessage.arg1 = z10 ? 1 : 0;
        if (j10 > 0) {
            this.Ry.sendMessageDelayed(obtainMessage, j10);
        } else {
            this.Ry.sendMessage(obtainMessage);
        }
    }
}
