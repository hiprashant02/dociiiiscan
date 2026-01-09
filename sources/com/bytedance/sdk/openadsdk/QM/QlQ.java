package com.bytedance.sdk.openadsdk.QM;

import com.bytedance.sdk.component.QlQ.QM;
import com.bytedance.sdk.component.QlQ.ri;
import com.ironsource.b9;
/* loaded from: classes.dex */
public class QlQ implements ri {
    private static int Ry;
    private boolean LbE;
    private final String QlQ;
    private long tU = 0;
    private long zJ;

    public QlQ() {
        Ry++;
        this.QlQ = "image_request_" + Ry;
    }

    private String zJ(String str, QM qm2) {
        com.bytedance.sdk.component.QlQ.zJ.Ry ACI;
        String str2;
        if (str != null) {
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1867169789:
                    if (str.equals("success")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1584526165:
                    if (str.equals("raw_cache")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1442758754:
                    if (str.equals("image_type")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -1428113824:
                    if (str.equals("disk_cache")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -1335717394:
                    if (str.equals("decode")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case -1281977283:
                    if (str.equals("failed")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case -1076854124:
                    if (str.equals("check_duplicate")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 1017400004:
                    if (str.equals("memory_cache")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 1478448621:
                    if (str.equals("net_request")) {
                        c10 = '\b';
                        break;
                    }
                    break;
                case 1718821013:
                    if (str.equals("generate_key")) {
                        c10 = '\t';
                        break;
                    }
                    break;
                case 2067979407:
                    if (str.equals("cache_policy")) {
                        c10 = '\n';
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    return "success";
                case 1:
                    return "raw cache";
                case 2:
                    return "image type：";
                case 3:
                    return "disk cache";
                case 4:
                    return "decode";
                case 5:
                    if ((qm2 instanceof com.bytedance.sdk.component.QlQ.zJ.zJ) && (ACI = ((com.bytedance.sdk.component.QlQ.zJ.zJ) qm2).ACI()) != null) {
                        Throwable zJ = ACI.zJ();
                        StringBuilder sb2 = new StringBuilder("fail：code:");
                        sb2.append(ACI.Ry());
                        sb2.append(", msg:");
                        sb2.append(ACI.tU());
                        sb2.append(", exception:");
                        if (zJ != null) {
                            str2 = zJ.getMessage();
                        } else {
                            str2 = "null \r\n";
                        }
                        sb2.append(str2);
                        return sb2.toString();
                    }
                    return b9.f.f23576e;
                case 6:
                    return "duplicate request";
                case 7:
                    return "memory cache";
                case '\b':
                    return "net request";
                case '\t':
                    return "generate key:" + qm2.QlQ();
                case '\n':
                    return "cache policy";
            }
        }
        return str;
    }

    @Override // com.bytedance.sdk.component.QlQ.ri
    public void Ry(String str, QM qm2) {
        if (!this.LbE) {
            qm2.Ry();
            qm2.tU();
            qm2.zJ();
            this.LbE = true;
        }
        this.tU = System.currentTimeMillis();
        zJ(str, qm2);
    }

    @Override // com.bytedance.sdk.component.QlQ.ri
    public void tU(String str, QM qm2) {
        this.zJ += System.currentTimeMillis() - this.tU;
        zJ(str, qm2);
    }
}
