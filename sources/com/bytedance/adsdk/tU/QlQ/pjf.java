package com.bytedance.adsdk.tU.QlQ;

import android.graphics.Path;
import android.util.JsonReader;
import java.util.Collections;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class pjf {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.bytedance.adsdk.tU.zJ.tU.QlQ Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        com.bytedance.adsdk.tU.zJ.Ry.LbE lbE;
        char c10;
        Path.FillType fillType;
        com.bytedance.adsdk.tU.zJ.tU.ISU isu2;
        com.bytedance.adsdk.tU.zJ.Ry.LbE lbE2 = null;
        Path.FillType fillType2 = Path.FillType.WINDING;
        String str = null;
        com.bytedance.adsdk.tU.zJ.tU.ISU isu3 = null;
        com.bytedance.adsdk.tU.zJ.Ry.zJ zJVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.KN kn2 = null;
        com.bytedance.adsdk.tU.zJ.Ry.KN kn3 = null;
        boolean z10 = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            int i10 = -1;
            switch (nextName.hashCode()) {
                case 101:
                    if (nextName.equals("e")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 103:
                    if (nextName.equals("g")) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 114:
                    if (nextName.equals("r")) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 115:
                    if (nextName.equals("s")) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 116:
                    if (nextName.equals("t")) {
                        c10 = 5;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c10 = 6;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c10 = 7;
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            switch (c10) {
                case 0:
                    kn3 = LbE.zJ(jsonReader, isu);
                    break;
                case 1:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (!nextName2.equals("k")) {
                            if (!nextName2.equals("p")) {
                                jsonReader.skipValue();
                            } else {
                                i10 = jsonReader.nextInt();
                            }
                        } else {
                            zJVar = LbE.Ry(jsonReader, isu, i10);
                        }
                    }
                    jsonReader.endObject();
                    break;
                case 2:
                    lbE2 = LbE.tU(jsonReader, isu);
                    break;
                case 3:
                    if (jsonReader.nextInt() == 1) {
                        fillType = Path.FillType.WINDING;
                    } else {
                        fillType = Path.FillType.EVEN_ODD;
                    }
                    fillType2 = fillType;
                    break;
                case 4:
                    kn2 = LbE.zJ(jsonReader, isu);
                    break;
                case 5:
                    if (jsonReader.nextInt() == 1) {
                        isu2 = com.bytedance.adsdk.tU.zJ.tU.ISU.LINEAR;
                    } else {
                        isu2 = com.bytedance.adsdk.tU.zJ.tU.ISU.RADIAL;
                    }
                    isu3 = isu2;
                    break;
                case 6:
                    z10 = jsonReader.nextBoolean();
                    break;
                case 7:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (lbE2 == null) {
            lbE = new com.bytedance.adsdk.tU.zJ.Ry.LbE(Collections.singletonList(new com.bytedance.adsdk.tU.ISU.Ry(100)));
        } else {
            lbE = lbE2;
        }
        return new com.bytedance.adsdk.tU.zJ.tU.QlQ(str, isu3, fillType2, zJVar, lbE, kn2, kn3, null, null, z10);
    }
}
