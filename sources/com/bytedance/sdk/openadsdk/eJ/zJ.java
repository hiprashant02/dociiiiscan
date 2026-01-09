package com.bytedance.sdk.openadsdk.eJ;

import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    private Ry LbE;
    private tU tU;
    private LbE zJ;
    private final String Ry = "StrategyCenter";
    private int QlQ = 0;
    private Runnable KN = new Runnable() { // from class: com.bytedance.sdk.openadsdk.eJ.zJ.2
        @Override // java.lang.Runnable
        public void run() {
            zJ.this.tU();
        }
    };

    public zJ(LbE lbE) {
        this.tU = null;
        QlQ qlQ = new QlQ(lbE);
        this.zJ = qlQ;
        String zJ = qlQ.zJ();
        if (!TextUtils.isEmpty(zJ) && !zJ.startsWith("pag")) {
            zJ = "pag_".concat(zJ);
        }
        this.tU = new tU(this.zJ.tU(), zJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU() {
        LbE lbE = this.zJ;
        if (lbE == null || lbE.QlQ() == null || this.zJ.KN() == null) {
            return;
        }
        this.zJ.Ry().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.eJ.zJ.1
            @Override // java.lang.Runnable
            public void run() {
                String message;
                HttpURLConnection httpURLConnection;
                OutputStream outputStream;
                zJ.this.QlQ++;
                try {
                    if (zJ.this.LbE != null) {
                        zJ.this.LbE.Ry();
                    }
                    httpURLConnection = (HttpURLConnection) new URL(zJ.this.zJ.QlQ()).openConnection();
                    if (zJ.this.zJ.ISU() != null && zJ.this.zJ.ISU().size() > 0) {
                        for (Map.Entry<String, String> entry : zJ.this.zJ.ISU().entrySet()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    try {
                        outputStream = httpURLConnection.getOutputStream();
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = null;
                    }
                } catch (Throwable th3) {
                    if (th3.getMessage() == null) {
                        message = "error ";
                    } else {
                        message = th3.getMessage();
                    }
                    Log.e("StrategyCenter", message);
                    if (zJ.this.LbE != null) {
                        zJ.this.LbE.Ry(-1, th3.getMessage());
                    }
                }
                try {
                    outputStream.write(zJ.this.zJ.KN().toString().getBytes());
                    outputStream.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    Log.i("StrategyCenter", "executing strategy fetch");
                    if (responseCode == 200) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            stringBuffer.append(readLine);
                        }
                        bufferedReader.close();
                        JSONObject Ry = zJ.this.zJ.Ry(new JSONObject(stringBuffer.toString()));
                        zJ.this.tU.Ry();
                        zJ.this.tU.Ry(Ry);
                        if (zJ.this.LbE != null) {
                            zJ.this.LbE.tU();
                        }
                    } else if (zJ.this.LbE != null) {
                        zJ.this.LbE.Ry(responseCode, httpURLConnection.getResponseMessage());
                    }
                    zJ.this.tU.Ry("local_last_update_time", System.currentTimeMillis());
                    zJ.this.Ry();
                } catch (Throwable th4) {
                    th = th4;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    throw th;
                }
            }
        });
    }

    public void Ry(Ry ry) {
        this.LbE = ry;
    }

    public void Ry() {
        if (this.zJ != null) {
            int i10 = 3600000;
            int Ry = this.tU.Ry("req_interval", 3600000);
            long j10 = 0;
            long tU = this.tU.tU("local_last_update_time", 0L);
            if (Ry >= 600000 && Ry <= 86400000) {
                i10 = Ry;
            }
            long currentTimeMillis = System.currentTimeMillis() - tU;
            Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(currentTimeMillis)));
            if (currentTimeMillis >= 0) {
                long j11 = i10;
                if (currentTimeMillis <= j11) {
                    j10 = j11 - currentTimeMillis;
                }
            }
            Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(j10)));
            this.zJ.LbE().removeCallbacks(this.KN);
            if (this.QlQ > 24) {
                return;
            }
            this.zJ.LbE().postDelayed(this.KN, j10);
        }
    }

    public int Ry(String str, int i10) {
        tU tUVar = this.tU;
        return tUVar == null ? i10 : tUVar.Ry(str, i10);
    }

    public String Ry(String str, String str2) {
        tU tUVar = this.tU;
        return tUVar == null ? str2 : tUVar.Ry(str, str2);
    }

    public boolean Ry(String str, boolean z10) {
        tU tUVar = this.tU;
        return tUVar == null ? z10 : tUVar.Ry(str, z10);
    }
}
