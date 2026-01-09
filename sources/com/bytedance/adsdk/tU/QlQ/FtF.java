package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
import com.bytedance.adsdk.tU.zJ.tU.ACI;
import com.ironsource.cc;
import java.util.ArrayList;
import java.util.Collections;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class FtF {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.bytedance.adsdk.tU.zJ.tU.KN Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        char c10;
        ACI.Ry ry;
        ACI.tU tUVar;
        com.bytedance.adsdk.tU.zJ.tU.ISU isu2;
        ArrayList arrayList = new ArrayList();
        float f10 = 0.0f;
        String str = null;
        com.bytedance.adsdk.tU.zJ.tU.ISU isu3 = null;
        com.bytedance.adsdk.tU.zJ.Ry.zJ zJVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.KN kn2 = null;
        com.bytedance.adsdk.tU.zJ.Ry.KN kn3 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2 = null;
        ACI.Ry ry2 = null;
        ACI.tU tUVar3 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar4 = null;
        boolean z10 = false;
        com.bytedance.adsdk.tU.zJ.Ry.LbE lbE = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            boolean z11 = z10;
            com.bytedance.adsdk.tU.zJ.Ry.tU tUVar5 = tUVar4;
            float f11 = f10;
            switch (nextName.hashCode()) {
                case 100:
                    if (nextName.equals("d")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 101:
                    if (nextName.equals("e")) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 103:
                    if (nextName.equals("g")) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 111:
                    if (nextName.equals("o")) {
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
                case 119:
                    if (nextName.equals("w")) {
                        c10 = 6;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c10 = 7;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3447:
                    if (nextName.equals("lc")) {
                        c10 = '\b';
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3454:
                    if (nextName.equals("lj")) {
                        c10 = '\t';
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3487:
                    if (nextName.equals("ml")) {
                        c10 = '\n';
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c10 = 11;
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
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        String str2 = null;
                        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar6 = null;
                        while (jsonReader.hasNext()) {
                            ACI.tU tUVar7 = tUVar3;
                            String nextName2 = jsonReader.nextName();
                            nextName2.hashCode();
                            ACI.Ry ry3 = ry2;
                            if (!nextName2.equals(cc.f23844q)) {
                                if (!nextName2.equals("v")) {
                                    jsonReader.skipValue();
                                } else {
                                    tUVar6 = LbE.Ry(jsonReader, isu);
                                }
                            } else {
                                str2 = jsonReader.nextString();
                            }
                            tUVar3 = tUVar7;
                            ry2 = ry3;
                        }
                        ACI.Ry ry4 = ry2;
                        ACI.tU tUVar8 = tUVar3;
                        jsonReader.endObject();
                        if (str2.equals("o")) {
                            tUVar5 = tUVar6;
                            tUVar3 = tUVar8;
                            ry2 = ry4;
                        } else {
                            if (str2.equals("d") || str2.equals("g")) {
                                isu.Ry(true);
                                arrayList.add(tUVar6);
                            }
                            tUVar3 = tUVar8;
                            ry2 = ry4;
                        }
                    }
                    ry = ry2;
                    tUVar = tUVar3;
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                        z10 = z11;
                        tUVar4 = tUVar5;
                        tUVar3 = tUVar;
                        f10 = f11;
                        ry2 = ry;
                        break;
                    } else {
                        tUVar4 = tUVar5;
                        z10 = z11;
                        tUVar3 = tUVar;
                        f10 = f11;
                        ry2 = ry;
                    }
                    break;
                case 1:
                    kn3 = LbE.zJ(jsonReader, isu);
                    z10 = z11;
                    tUVar4 = tUVar5;
                    f10 = f11;
                    break;
                case 2:
                    jsonReader.beginObject();
                    int i10 = -1;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.hashCode();
                        if (!nextName3.equals("k")) {
                            if (!nextName3.equals("p")) {
                                jsonReader.skipValue();
                            } else {
                                i10 = jsonReader.nextInt();
                            }
                        } else {
                            zJVar = LbE.Ry(jsonReader, isu, i10);
                        }
                    }
                    jsonReader.endObject();
                    z10 = z11;
                    tUVar4 = tUVar5;
                    f10 = f11;
                    break;
                case 3:
                    lbE = LbE.tU(jsonReader, isu);
                    z10 = z11;
                    tUVar4 = tUVar5;
                    f10 = f11;
                    break;
                case 4:
                    kn2 = LbE.zJ(jsonReader, isu);
                    z10 = z11;
                    tUVar4 = tUVar5;
                    f10 = f11;
                    break;
                case 5:
                    if (jsonReader.nextInt() == 1) {
                        isu2 = com.bytedance.adsdk.tU.zJ.tU.ISU.LINEAR;
                    } else {
                        isu2 = com.bytedance.adsdk.tU.zJ.tU.ISU.RADIAL;
                    }
                    isu3 = isu2;
                    z10 = z11;
                    tUVar4 = tUVar5;
                    f10 = f11;
                    break;
                case 6:
                    tUVar2 = LbE.Ry(jsonReader, isu);
                    z10 = z11;
                    tUVar4 = tUVar5;
                    f10 = f11;
                    break;
                case 7:
                    z10 = jsonReader.nextBoolean();
                    tUVar4 = tUVar5;
                    f10 = f11;
                    break;
                case '\b':
                    ry2 = ACI.Ry.values()[jsonReader.nextInt() - 1];
                    z10 = z11;
                    tUVar4 = tUVar5;
                    f10 = f11;
                    break;
                case '\t':
                    tUVar3 = ACI.tU.values()[jsonReader.nextInt() - 1];
                    z10 = z11;
                    tUVar4 = tUVar5;
                    f10 = f11;
                    break;
                case '\n':
                    f10 = (float) jsonReader.nextDouble();
                    z10 = z11;
                    tUVar4 = tUVar5;
                    break;
                case 11:
                    str = jsonReader.nextString();
                    z10 = z11;
                    tUVar4 = tUVar5;
                    f10 = f11;
                    break;
                default:
                    jsonReader.skipValue();
                    ry = ry2;
                    tUVar = tUVar3;
                    tUVar4 = tUVar5;
                    z10 = z11;
                    tUVar3 = tUVar;
                    f10 = f11;
                    ry2 = ry;
                    break;
            }
        }
        ACI.Ry ry5 = ry2;
        ACI.tU tUVar9 = tUVar3;
        float f12 = f10;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar10 = tUVar4;
        boolean z12 = z10;
        if (lbE == null) {
            lbE = new com.bytedance.adsdk.tU.zJ.Ry.LbE(Collections.singletonList(new com.bytedance.adsdk.tU.ISU.Ry(100)));
        }
        return new com.bytedance.adsdk.tU.zJ.tU.KN(str, isu3, zJVar, lbE, kn2, kn3, tUVar2, ry5, tUVar9, f12, arrayList, tUVar10, z12);
    }
}
