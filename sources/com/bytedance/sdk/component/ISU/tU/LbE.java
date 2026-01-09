package com.bytedance.sdk.component.ISU.tU;

import android.text.TextUtils;
import com.bytedance.sdk.component.tU.Ry.KN;
import com.bytedance.sdk.component.tU.Ry.QM;
import com.bytedance.sdk.component.tU.Ry.fzd;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.tU.Ry.kj;
import com.bytedance.sdk.component.tU.Ry.pjf;
import com.bytedance.sdk.component.tU.Ry.yN;
import com.bytedance.sdk.component.utils.AC;
import com.ironsource.cc;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE extends zJ {
    fzd Ry;

    public LbE(jOT jot) {
        super(jot);
        this.Ry = null;
    }

    private byte[] QlQ(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] bArr = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    } catch (IOException e10) {
                        e = e10;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e11) {
                AC.Ry("PostExecutor", e11.toString());
            }
            try {
                gZIPOutputStream.write(str.getBytes(cc.N));
                try {
                    gZIPOutputStream.close();
                } catch (IOException e12) {
                    AC.Ry("PostExecutor", e12.toString());
                }
                bArr = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (IOException e13) {
                e = e13;
                gZIPOutputStream2 = gZIPOutputStream;
                AC.Ry("PostExecutor", e.toString());
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e14) {
                        AC.Ry("PostExecutor", e14.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    bArr = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                }
                return bArr;
            } catch (Throwable th3) {
                th = th3;
                gZIPOutputStream2 = gZIPOutputStream;
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e15) {
                        AC.Ry("PostExecutor", e15.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e16) {
                        AC.Ry("PostExecutor", e16.toString());
                    }
                }
                throw th;
            }
        } catch (IOException e17) {
            e = e17;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
        return bArr;
    }

    public void LbE(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "{}";
        }
        this.Ry = fzd.Ry(QM.Ry("application/json; charset=utf-8"), str);
    }

    public fzd LbE() {
        return this.Ry;
    }

    public void Ry(JSONObject jSONObject) {
        this.Ry = fzd.Ry(QM.Ry("application/json; charset=utf-8"), jSONObject != null ? jSONObject.toString() : "{}");
    }

    public void Ry(String str, byte[] bArr) {
        this.Ry = fzd.Ry(QM.Ry(str), bArr);
    }

    public void Ry(final com.bytedance.sdk.component.ISU.Ry.Ry ry) {
        try {
            yN.Ry ry2 = new yN.Ry();
            if (TextUtils.isEmpty(this.jC)) {
                ry.Ry(this, new IOException("Url is Empty"));
                return;
            }
            if (!TextUtils.isEmpty(this.QlQ)) {
                ry2.Ry(this.QlQ);
            }
            int i10 = this.KN;
            if (i10 > 0) {
                ry2.Ry(i10);
            }
            ry2.tU(this.jC);
            if (this.Ry == null) {
                if (ry != null) {
                    ry.Ry(this, new IOException("RequestBody is null, content type is not support!!"));
                    return;
                }
                return;
            }
            Ry(ry2);
            ry2.Ry((Object) zJ());
            this.zJ.Ry(ry2.Ry(this.Ry).tU()).Ry(new com.bytedance.sdk.component.tU.Ry.zJ() { // from class: com.bytedance.sdk.component.ISU.tU.LbE.1
                @Override // com.bytedance.sdk.component.tU.Ry.zJ
                public void Ry(com.bytedance.sdk.component.tU.Ry.tU tUVar, IOException iOException) {
                    com.bytedance.sdk.component.ISU.Ry.Ry ry3 = ry;
                    if (ry3 != null) {
                        ry3.Ry(LbE.this, iOException);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00eb  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00f3  */
                @Override // com.bytedance.sdk.component.tU.Ry.zJ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void Ry(com.bytedance.sdk.component.tU.Ry.tU r14, com.bytedance.sdk.component.tU.Ry.kj r15) {
                    /*
                        Method dump skipped, instructions count: 307
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ISU.tU.LbE.AnonymousClass1.Ry(com.bytedance.sdk.component.tU.Ry.tU, com.bytedance.sdk.component.tU.Ry.kj):void");
                }
            });
        } catch (Throwable th2) {
            ry.Ry(this, new IOException(th2.getMessage()));
        }
    }

    public com.bytedance.sdk.component.ISU.tU Ry() {
        com.bytedance.sdk.component.ISU.tU tUVar;
        try {
            yN.Ry ry = new yN.Ry();
            if (TextUtils.isEmpty(this.jC)) {
                return new com.bytedance.sdk.component.ISU.tU(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            ry.tU(this.jC);
            if (this.Ry == null) {
                return new com.bytedance.sdk.component.ISU.tU(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            Ry(ry);
            ry.Ry((Object) zJ());
            kj tU = this.zJ.Ry(ry.Ry(this.Ry).tU()).tU();
            if (tU != null) {
                HashMap hashMap = new HashMap();
                KN ISU = tU.ISU();
                if (ISU != null) {
                    for (int i10 = 0; i10 < ISU.Ry(); i10++) {
                        String Ry = ISU.Ry(i10);
                        String tU2 = ISU.tU(i10);
                        hashMap.put(Ry, tU2);
                        if (Ry != null && Ry.equalsIgnoreCase("content-type")) {
                            hashMap.put("content-type", tU2 == null ? "" : tU2.toLowerCase());
                        }
                    }
                }
                if (com.bytedance.sdk.component.ISU.LbE.Ry.Ry(hashMap)) {
                    byte[] LbE = tU.KN().LbE();
                    tUVar = new com.bytedance.sdk.component.ISU.tU(tU.LbE(), tU.zJ(), tU.QlQ(), hashMap, null, tU.tU(), tU.Ry());
                    tUVar.Ry(LbE);
                } else if (this.QM) {
                    byte[] LbE2 = tU.KN().LbE();
                    tUVar = new com.bytedance.sdk.component.ISU.tU(tU.LbE(), tU.zJ(), tU.QlQ(), hashMap, new String(LbE2, Ry(Ry(tU.KN()))), tU.tU(), tU.Ry());
                    tUVar.Ry(LbE2);
                } else {
                    tUVar = new com.bytedance.sdk.component.ISU.tU(tU.LbE(), tU.zJ(), tU.QlQ(), hashMap, tU.KN().tU(), tU.tU(), tU.Ry());
                }
                Ry(tUVar, tU);
                return tUVar;
            }
            return null;
        } catch (Throwable th2) {
            return new com.bytedance.sdk.component.ISU.tU(false, IronSourceConstants.errorCode_biddingDataException, th2.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    public void Ry(String str, boolean z10) {
        if (z10) {
            Ry("application/json; charset=utf-8", QlQ(str));
            tU("Content-Encoding", "gzip");
            return;
        }
        LbE(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Charset Ry(QM qm2) {
        try {
            return qm2 != null ? qm2.Ry(com.bytedance.sdk.component.tU.Ry.tU.QM.Ry) : com.bytedance.sdk.component.tU.Ry.tU.QM.Ry;
        } catch (Exception unused) {
            return com.bytedance.sdk.component.tU.Ry.tU.QM.Ry;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QM Ry(pjf pjfVar) {
        try {
            return pjfVar.QlQ();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(com.bytedance.sdk.component.ISU.tU tUVar, kj kjVar) {
        if (tUVar == null || kjVar == null) {
            return;
        }
        tUVar.Ry(kjVar.QM());
    }
}
