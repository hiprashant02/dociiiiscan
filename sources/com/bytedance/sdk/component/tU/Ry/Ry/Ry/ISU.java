package com.bytedance.sdk.component.tU.Ry.Ry.Ry;

import android.text.TextUtils;
import com.bytedance.sdk.component.tU.Ry.BOt;
import com.bytedance.sdk.component.tU.Ry.kj;
import com.bytedance.sdk.component.tU.Ry.pjf;
import com.bytedance.sdk.component.tU.Ry.yN;
import com.bytedance.sdk.component.utils.AC;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class ISU extends kj {
    public static int Ry = -1;
    int LbE;
    String QlQ;
    HttpURLConnection tU;
    yN zJ;

    public ISU(HttpURLConnection httpURLConnection, yN yNVar) {
        this.LbE = Ry;
        this.tU = httpURLConnection;
        this.zJ = yNVar;
    }

    public yN BOt() {
        return this.zJ;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj
    public com.bytedance.sdk.component.tU.Ry.KN ISU() {
        if (this.tU == null) {
            return new com.bytedance.sdk.component.tU.Ry.KN(new String[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.tU.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!"Content-Range".equalsIgnoreCase(entry.getKey()) || zJ() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new com.bytedance.sdk.component.tU.Ry.KN((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj
    public pjf KN() {
        jC jCVar;
        com.bytedance.sdk.component.zJ.Ry.Ry ry;
        com.bytedance.sdk.component.zJ.Ry.Ry ry2;
        yN yNVar = this.zJ;
        if (yNVar != null && (ry2 = yNVar.tU) != null) {
            ry2.jOT();
        }
        try {
            try {
                jCVar = new jC(this.tU);
            } catch (Exception unused) {
                HttpURLConnection httpURLConnection = this.tU;
                jCVar = new jC(httpURLConnection, httpURLConnection.getErrorStream());
            }
        } catch (Throwable th2) {
            AC.tU(th2.getMessage());
            jCVar = null;
        }
        yN yNVar2 = this.zJ;
        if (yNVar2 != null && (ry = yNVar2.tU) != null) {
            ry.yN();
        }
        return jCVar;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj
    public boolean LbE() {
        if (zJ() >= 200 && zJ() < 300) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj
    public BOt QM() {
        if (BOt() != null && BOt().tU != null) {
            return new BOt(BOt().tU);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj
    public String QlQ() {
        if (!TextUtils.isEmpty(this.QlQ)) {
            return this.QlQ;
        }
        return this.tU.getResponseMessage();
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj
    public long Ry() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            KN().close();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj
    public com.bytedance.sdk.component.tU.Ry.AC jC() {
        return com.bytedance.sdk.component.tU.Ry.AC.HTTP_1_1;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj
    public long tU() {
        return 0L;
    }

    public String toString() {
        return "";
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj
    public int zJ() {
        try {
            return this.tU.getResponseCode();
        } catch (Exception unused) {
            return this.LbE;
        }
    }

    public String Ry(String str) {
        HttpURLConnection httpURLConnection = this.tU;
        return httpURLConnection == null ? "" : httpURLConnection.getHeaderField(str);
    }

    @Override // com.bytedance.sdk.component.tU.Ry.kj
    public String Ry(String str, String str2) {
        return !TextUtils.isEmpty(Ry(str)) ? Ry(str) : str2;
    }

    public ISU(int i10, String str, yN yNVar) {
        this.QlQ = str;
        this.zJ = yNVar;
        this.LbE = i10;
    }
}
