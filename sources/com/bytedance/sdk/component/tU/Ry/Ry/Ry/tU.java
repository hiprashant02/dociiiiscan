package com.bytedance.sdk.component.tU.Ry.Ry.Ry;

import android.text.TextUtils;
import com.bytedance.sdk.component.tU.Ry.fzd;
import com.bytedance.sdk.component.tU.Ry.jC;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.tU.Ry.kj;
import com.bytedance.sdk.component.tU.Ry.yN;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class tU implements com.bytedance.sdk.component.tU.Ry.tU {
    yN Ry;
    com.bytedance.sdk.component.tU.Ry.LbE tU;
    private AtomicBoolean zJ = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public tU(yN yNVar, com.bytedance.sdk.component.tU.Ry.LbE lbE) {
        this.Ry = yNVar;
        this.tU = lbE;
    }

    private boolean QlQ() {
        if (this.Ry.LbE() == null) {
            return false;
        }
        return this.Ry.LbE().containsKey("Content-Type");
    }

    /* renamed from: LbE */
    public com.bytedance.sdk.component.tU.Ry.tU clone() {
        return new tU(this.Ry, this.tU);
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU
    public yN Ry() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU
    public kj tU() {
        List<com.bytedance.sdk.component.tU.Ry.jC> list;
        com.bytedance.sdk.component.zJ.Ry.Ry ry;
        yN yNVar = this.Ry;
        if (yNVar != null && (ry = yNVar.tU) != null) {
            if (ry.fzd() == 0) {
                this.Ry.tU.kj();
            }
            this.Ry.tU.Ry();
        }
        this.tU.zJ().remove(this);
        this.tU.LbE().add(this);
        com.bytedance.sdk.component.tU.Ry.LbE lbE = this.tU;
        if ((lbE instanceof QlQ) && (lbE.zJ().size() + this.tU.LbE().size() > this.tU.Ry() || this.zJ.get())) {
            this.tU.LbE().remove(this);
            return new ISU(ISU.Ry, "Maximum number of requests exceeded", this.Ry);
        }
        try {
            jOT jot = this.Ry.Ry;
            if (jot != null && (list = jot.Ry) != null && list.size() > 0) {
                ArrayList arrayList = new ArrayList(this.Ry.Ry.Ry);
                arrayList.add(new com.bytedance.sdk.component.tU.Ry.jC() { // from class: com.bytedance.sdk.component.tU.Ry.Ry.Ry.tU.1
                    @Override // com.bytedance.sdk.component.tU.Ry.jC
                    public kj Ry(jC.Ry ry2) {
                        return tU.this.Ry(ry2.Ry());
                    }
                });
                return ((com.bytedance.sdk.component.tU.Ry.jC) arrayList.get(0)).Ry(new zJ(arrayList, this.Ry));
            }
            return Ry(this.Ry);
        } catch (Throwable th2) {
            throw new IOException(th2.getMessage());
        }
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU
    public void zJ() {
        this.zJ.set(true);
    }

    private boolean Ry(fzd fzdVar) {
        yN yNVar;
        byte[] bArr;
        return fzdVar != null && (yNVar = this.Ry) != null && "POST".equalsIgnoreCase(yNVar.zJ()) && fzdVar.KN == fzd.Ry.BYTE_ARRAY_TYPE && (bArr = fzdVar.QlQ) != null && bArr.length > 0;
    }

    public kj Ry(yN yNVar) {
        HttpURLConnection httpURLConnection;
        String obj;
        int i10 = ISU.Ry;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(yNVar.tU().Ry().toString()).openConnection();
                try {
                    if (yNVar.LbE() != null && yNVar.LbE().size() > 0) {
                        for (Map.Entry<String, List<String>> entry : yNVar.LbE().entrySet()) {
                            String key = entry.getKey();
                            for (String str : entry.getValue()) {
                                if ("_disable_retry".equals(key) && "1".equals(str)) {
                                    Ry(httpURLConnection);
                                } else {
                                    httpURLConnection.addRequestProperty(key, str);
                                }
                            }
                        }
                    }
                    jOT jot = yNVar.Ry;
                    if (jot != null) {
                        TimeUnit timeUnit = jot.zJ;
                        if (timeUnit != null) {
                            httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(jot.tU));
                        }
                        jOT jot2 = yNVar.Ry;
                        if (jot2.zJ != null) {
                            httpURLConnection.setReadTimeout((int) jot2.QlQ.toMillis(jot2.LbE));
                        }
                    }
                    if (yNVar.jC() == null) {
                        httpURLConnection.setRequestMethod("GET");
                    } else {
                        if (!QlQ() && yNVar.jC().zJ != null) {
                            httpURLConnection.addRequestProperty("Content-Type", yNVar.jC().zJ.Ry());
                        }
                        httpURLConnection.setRequestMethod(yNVar.zJ());
                        if ("POST".equalsIgnoreCase(yNVar.zJ())) {
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            if (Ry(yNVar.jC())) {
                                outputStream.write(yNVar.jC().QlQ);
                            } else if (tU(yNVar.jC())) {
                                outputStream.write(yNVar.jC().LbE.getBytes());
                            }
                            outputStream.flush();
                            outputStream.close();
                        }
                    }
                    com.bytedance.sdk.component.zJ.Ry.Ry ry = yNVar.tU;
                    if (ry != null) {
                        ry.tU();
                    }
                    httpURLConnection.connect();
                    com.bytedance.sdk.component.zJ.Ry.Ry ry2 = yNVar.tU;
                    if (ry2 != null) {
                        ry2.zJ();
                    }
                    i10 = httpURLConnection.getResponseCode();
                    com.bytedance.sdk.component.zJ.Ry.Ry ry3 = yNVar.tU;
                    if (ry3 != null) {
                        ry3.QlQ();
                    }
                } catch (Exception e10) {
                    obj = httpURLConnection.getErrorStream().toString();
                    return new ISU(i10, obj, yNVar);
                }
            } catch (Exception e11) {
                httpURLConnection = null;
            }
            if (this.zJ.get()) {
                httpURLConnection.disconnect();
                this.tU.LbE().remove(this);
                obj = "internal error";
                return new ISU(i10, obj, yNVar);
            }
            return new ISU(httpURLConnection, yNVar);
        } finally {
            this.tU.LbE().remove(this);
        }
    }

    private boolean tU(fzd fzdVar) {
        yN yNVar;
        return (fzdVar == null || (yNVar = this.Ry) == null || !"POST".equalsIgnoreCase(yNVar.zJ()) || fzdVar.KN != fzd.Ry.STRING_TYPE || TextUtils.isEmpty(fzdVar.LbE)) ? false : true;
    }

    private static void Ry(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            obj2.getClass().getDeclaredMethod("setRetryOnConnectionFailure", Boolean.TYPE).invoke(obj2, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU
    public void Ry(final com.bytedance.sdk.component.tU.Ry.zJ zJVar) {
        com.bytedance.sdk.component.zJ.Ry.Ry ry;
        yN yNVar = this.Ry;
        if (yNVar != null && (ry = yNVar.tU) != null) {
            ry.kj();
        }
        this.tU.tU().submit(new com.bytedance.sdk.component.jC.zJ.tU(this.Ry.ISU(), this.Ry.KN()) { // from class: com.bytedance.sdk.component.tU.Ry.Ry.Ry.tU.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    kj tU = tU.this.tU();
                    if (tU == null) {
                        zJVar.Ry(tU.this, new IOException("response is null"));
                    } else {
                        zJVar.Ry(tU.this, tU);
                    }
                } catch (IOException e10) {
                    zJVar.Ry(tU.this, e10);
                }
            }
        });
    }
}
