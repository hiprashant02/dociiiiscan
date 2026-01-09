package com.bytedance.adsdk.tU.QlQ;

import android.graphics.Path;
import android.util.JsonReader;
import java.util.Collections;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class uV {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.bytedance.adsdk.tU.zJ.tU.kj Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        Path.FillType fillType;
        com.bytedance.adsdk.tU.zJ.Ry.LbE lbE = null;
        String str = null;
        com.bytedance.adsdk.tU.zJ.Ry.Ry ry = null;
        boolean z10 = false;
        boolean z11 = false;
        int i10 = 1;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case -396065730:
                    if (nextName.equals("fillEnabled")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 99:
                    if (nextName.equals("c")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 114:
                    if (nextName.equals("r")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c10 = 5;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    z10 = jsonReader.nextBoolean();
                    break;
                case 1:
                    ry = LbE.ISU(jsonReader, isu);
                    break;
                case 2:
                    lbE = LbE.tU(jsonReader, isu);
                    break;
                case 3:
                    i10 = jsonReader.nextInt();
                    break;
                case 4:
                    z11 = jsonReader.nextBoolean();
                    break;
                case 5:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (lbE == null) {
            lbE = new com.bytedance.adsdk.tU.zJ.Ry.LbE(Collections.singletonList(new com.bytedance.adsdk.tU.ISU.Ry(100)));
        }
        com.bytedance.adsdk.tU.zJ.Ry.LbE lbE2 = lbE;
        if (i10 == 1) {
            fillType = Path.FillType.WINDING;
        } else {
            fillType = Path.FillType.EVEN_ODD;
        }
        return new com.bytedance.adsdk.tU.zJ.tU.kj(str, z10, fillType, ry, lbE2, z11);
    }
}
