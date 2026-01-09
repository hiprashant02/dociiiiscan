package com.bytedance.sdk.component.ISU.tU;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.tU.Ry.ISU;
import com.bytedance.sdk.component.tU.Ry.KN;
import com.bytedance.sdk.component.tU.Ry.Ry;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.tU.Ry.kj;
import com.bytedance.sdk.component.tU.Ry.pjf;
import com.bytedance.sdk.component.tU.Ry.yN;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class tU extends zJ {
    public static final com.bytedance.sdk.component.tU.Ry.Ry Ry = new Ry.C0210Ry().Ry().tU();
    public static final com.bytedance.sdk.component.tU.Ry.Ry tU = new Ry.C0210Ry().tU();
    private Map<String, String> AC;
    private com.bytedance.sdk.component.tU.Ry.Ry BOt;
    private boolean jOT;

    public tU(jOT jot) {
        super(jot);
        this.BOt = Ry;
        this.jOT = false;
        this.AC = new HashMap();
    }

    public void Ry(String str, String str2) {
        if (str == null) {
            return;
        }
        this.AC.put(str, str2);
    }

    public void Ry(boolean z10) {
        this.jOT = z10;
    }

    public void Ry(final com.bytedance.sdk.component.ISU.Ry.Ry ry) {
        try {
            yN.Ry ry2 = new yN.Ry();
            if (this.jOT) {
                ry2.tU(this.jC);
            } else {
                ISU.Ry ry3 = new ISU.Ry();
                Uri parse = Uri.parse(this.jC);
                ry3.Ry(parse.getScheme());
                ry3.tU(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    ry3.zJ(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.AC.put(str, parse.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.AC.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String encode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        ry3.Ry(encode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                ry2.Ry(ry3.tU());
            }
            Ry(ry2);
            ry2.Ry(this.BOt);
            ry2.Ry((Object) zJ());
            if (!TextUtils.isEmpty(this.QlQ)) {
                ry2.Ry(this.QlQ);
            }
            int i10 = this.KN;
            if (i10 > 0) {
                ry2.Ry(i10);
            }
            this.zJ.Ry(ry2.Ry().tU()).Ry(new com.bytedance.sdk.component.tU.Ry.zJ() { // from class: com.bytedance.sdk.component.ISU.tU.tU.1
                @Override // com.bytedance.sdk.component.tU.Ry.zJ
                public void Ry(com.bytedance.sdk.component.tU.Ry.tU tUVar, IOException iOException) {
                    com.bytedance.sdk.component.ISU.Ry.Ry ry4 = ry;
                    if (ry4 != null) {
                        ry4.Ry(tU.this, iOException);
                    }
                }

                @Override // com.bytedance.sdk.component.tU.Ry.zJ
                public void Ry(com.bytedance.sdk.component.tU.Ry.tU tUVar, kj kjVar) {
                    if (ry != null) {
                        HashMap hashMap = new HashMap();
                        if (kjVar != null) {
                            KN ISU = kjVar.ISU();
                            if (ISU != null) {
                                for (int i11 = 0; i11 < ISU.Ry(); i11++) {
                                    hashMap.put(ISU.Ry(i11), ISU.tU(i11));
                                }
                            }
                            pjf KN = kjVar.KN();
                            ry.Ry(tU.this, new com.bytedance.sdk.component.ISU.tU(kjVar.LbE(), kjVar.zJ(), kjVar.QlQ(), hashMap, KN == null ? "" : KN.tU(), kjVar.tU(), kjVar.Ry()));
                        }
                    }
                }
            });
        } catch (Throwable th2) {
            if (ry != null) {
                ry.Ry(this, new IOException(th2.getMessage()));
            }
        }
    }

    public com.bytedance.sdk.component.ISU.tU Ry() {
        try {
            yN.Ry ry = new yN.Ry();
            String str = "";
            if (this.jOT) {
                ry.tU(this.jC);
            } else {
                ISU.Ry ry2 = new ISU.Ry();
                Uri parse = Uri.parse(this.jC);
                ry2.Ry(parse.getScheme());
                ry2.tU(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    ry2.zJ(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str2 : queryParameterNames) {
                        this.AC.put(str2, parse.getQueryParameter(str2));
                    }
                }
                for (Map.Entry<String, String> entry : this.AC.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String encode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        ry2.Ry(encode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                ry.Ry(ry2.tU());
            }
            Ry(ry);
            ry.Ry(this.BOt);
            ry.Ry((Object) zJ());
            kj tU2 = this.zJ.Ry(ry.Ry().tU()).tU();
            if (tU2 != null) {
                HashMap hashMap = new HashMap();
                KN ISU = tU2.ISU();
                if (ISU != null) {
                    for (int i10 = 0; i10 < ISU.Ry(); i10++) {
                        hashMap.put(ISU.Ry(i10), ISU.tU(i10));
                    }
                }
                pjf KN = tU2.KN();
                if (KN != null) {
                    str = KN.tU();
                }
                return new com.bytedance.sdk.component.ISU.tU(tU2.LbE(), tU2.zJ(), tU2.QlQ(), hashMap, str, tU2.tU(), tU2.Ry());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
