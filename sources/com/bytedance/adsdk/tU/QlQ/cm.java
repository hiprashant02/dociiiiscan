package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
import com.bytedance.adsdk.tU.zJ.tU.ACI;
import com.ironsource.cc;
import java.util.ArrayList;
import java.util.Collections;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class cm {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.bytedance.adsdk.tU.zJ.tU.ACI Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        char c10;
        char c11;
        int i10;
        ArrayList arrayList = new ArrayList();
        float f10 = 0.0f;
        String str = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.Ry ry = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2 = null;
        ACI.Ry ry2 = null;
        ACI.tU tUVar3 = null;
        boolean z10 = false;
        com.bytedance.adsdk.tU.zJ.Ry.LbE lbE = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            int i11 = 1;
            switch (nextName.hashCode()) {
                case 99:
                    if (nextName.equals("c")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 100:
                    if (nextName.equals("d")) {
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
                case 119:
                    if (nextName.equals("w")) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3447:
                    if (nextName.equals("lc")) {
                        c10 = 5;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3454:
                    if (nextName.equals("lj")) {
                        c10 = 6;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3487:
                    if (nextName.equals("ml")) {
                        c10 = 7;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c10 = '\b';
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
                    ry = LbE.ISU(jsonReader, isu);
                    continue;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        String str2 = null;
                        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar4 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            nextName2.hashCode();
                            if (!nextName2.equals(cc.f23844q)) {
                                if (!nextName2.equals("v")) {
                                    jsonReader.skipValue();
                                } else {
                                    tUVar4 = LbE.Ry(jsonReader, isu);
                                }
                            } else {
                                str2 = jsonReader.nextString();
                            }
                        }
                        jsonReader.endObject();
                        str2.hashCode();
                        switch (str2.hashCode()) {
                            case 100:
                                if (str2.equals("d")) {
                                    c11 = 0;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 103:
                                if (str2.equals("g")) {
                                    c11 = 1;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 111:
                                if (str2.equals("o")) {
                                    c11 = 2;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            default:
                                c11 = 65535;
                                break;
                        }
                        switch (c11) {
                            case 0:
                            case 1:
                                i10 = 1;
                                isu.Ry(true);
                                arrayList.add(tUVar4);
                                i11 = i10;
                                break;
                            case 2:
                                tUVar = tUVar4;
                                i11 = 1;
                                break;
                            default:
                                i10 = 1;
                                i11 = i10;
                                break;
                        }
                    }
                    int i12 = i11;
                    jsonReader.endArray();
                    if (arrayList.size() != i12) {
                        break;
                    } else {
                        arrayList.add(arrayList.get(0));
                        continue;
                    }
                case 2:
                    lbE = LbE.tU(jsonReader, isu);
                    continue;
                case 3:
                    tUVar2 = LbE.Ry(jsonReader, isu);
                    continue;
                case 4:
                    z10 = jsonReader.nextBoolean();
                    continue;
                case 5:
                    ry2 = ACI.Ry.values()[jsonReader.nextInt() - 1];
                    continue;
                case 6:
                    tUVar3 = ACI.tU.values()[jsonReader.nextInt() - 1];
                    continue;
                case 7:
                    f10 = (float) jsonReader.nextDouble();
                    continue;
                case '\b':
                    str = jsonReader.nextString();
                    continue;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (lbE == null) {
            lbE = new com.bytedance.adsdk.tU.zJ.Ry.LbE(Collections.singletonList(new com.bytedance.adsdk.tU.ISU.Ry(100)));
        }
        return new com.bytedance.adsdk.tU.zJ.tU.ACI(str, tUVar, arrayList, ry, lbE, tUVar2, ry2, tUVar3, f10, z10);
    }
}
