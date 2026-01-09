package com.bytedance.sdk.openadsdk.core.AC.Ry.Ry;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.QlQ;
import com.bytedance.sdk.openadsdk.core.AC.tU.zJ;
import com.bytedance.sdk.openadsdk.core.AC.zJ.Ry;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
/* loaded from: classes.dex */
public class zJ {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
        if (r2.equals("Icons") == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Ry(org.xmlpull.v1.XmlPullParser r8, com.bytedance.sdk.openadsdk.core.AC.Ry r9, int r10, double r11) {
        /*
            r0 = 0
            r1 = r0
        L2:
            int r2 = r8.next()
            r3 = 3
            if (r2 != r3) goto L17
            java.lang.String r2 = r8.getName()
            java.lang.String r4 = "Linear"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L16
            goto L17
        L16:
            return
        L17:
            int r2 = r8.getEventType()
            r4 = 2
            if (r2 != r4) goto L2
            if (r1 == 0) goto L2d
            java.lang.String r2 = r9.ISU()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L2d
            com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.QlQ.Ry(r8)
        L2d:
            java.lang.String r2 = r8.getName()
            r2.hashCode()
            int r5 = r2.hashCode()
            r6 = 1
            r7 = -1
            switch(r5) {
                case -2049897434: goto L69;
                case -1927368268: goto L5e;
                case -385055469: goto L53;
                case 70476538: goto L4a;
                case 611554000: goto L3f;
                default: goto L3d;
            }
        L3d:
            r3 = r7
            goto L73
        L3f:
            java.lang.String r3 = "TrackingEvents"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L48
            goto L3d
        L48:
            r3 = 4
            goto L73
        L4a:
            java.lang.String r4 = "Icons"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L73
            goto L3d
        L53:
            java.lang.String r3 = "MediaFiles"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L5c
            goto L3d
        L5c:
            r3 = r4
            goto L73
        L5e:
            java.lang.String r3 = "Duration"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L67
            goto L3d
        L67:
            r3 = r6
            goto L73
        L69:
            java.lang.String r3 = "VideoClicks"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L72
            goto L3d
        L72:
            r3 = r0
        L73:
            switch(r3) {
                case 0: goto La2;
                case 1: goto L99;
                case 2: goto L93;
                case 3: goto L82;
                case 4: goto L7a;
                default: goto L76;
            }
        L76:
            com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.QlQ.Ry(r8)
            goto L2
        L7a:
            com.bytedance.sdk.openadsdk.core.AC.LbE r2 = r9.Ry()
            Ry(r8, r2)
            goto L2
        L82:
            com.bytedance.sdk.openadsdk.core.AC.tU r2 = Ry(r8)
            if (r2 == 0) goto L2
            com.bytedance.sdk.openadsdk.core.AC.tU r3 = r9.tU()
            if (r3 != 0) goto L2
            r9.Ry(r2)
            goto L2
        L93:
            Ry(r8, r10, r11, r9)
            r1 = r6
            goto L2
        L99:
            double r2 = tU(r8)
            r9.Ry(r2)
            goto L2
        La2:
            Ry(r8, r9)
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.zJ.Ry(org.xmlpull.v1.XmlPullParser, com.bytedance.sdk.openadsdk.core.AC.Ry, int, double):void");
    }

    public static double tU(XmlPullParser xmlPullParser) {
        String[] split = QlQ.tU(xmlPullParser, "Duration").split(":");
        if (split.length == 3) {
            try {
                return (Integer.parseInt(split[0].trim()) * 60 * 60) + (Integer.parseInt(split[1].trim()) * 60) + Float.parseFloat(split[2].trim());
            } catch (Exception unused) {
                return 0.0d;
            }
        }
        return 0.0d;
    }

    private static List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> zJ(XmlPullParser xmlPullParser) {
        return QlQ.Ry(xmlPullParser, "Tracking");
    }

    private static String Ry(XmlPullParser xmlPullParser, int i10, double d10, com.bytedance.sdk.openadsdk.core.AC.Ry ry) {
        double d11 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = QlQ.ISU;
                String attributeValue = xmlPullParser.getAttributeValue(str2, "type");
                int tU = QlQ.tU(xmlPullParser.getAttributeValue(str2, "width"));
                int tU2 = QlQ.tU(xmlPullParser.getAttributeValue(str2, "height"));
                int tU3 = QlQ.tU(xmlPullParser.getAttributeValue(str2, "bitrate"));
                String tU4 = QlQ.tU(xmlPullParser, "MediaFile");
                if (tU > 0 && tU2 > 0 && com.bytedance.sdk.openadsdk.core.AC.zJ.LbE.Ry.contains(attributeValue) && !TextUtils.isEmpty(tU4)) {
                    double Ry = com.bytedance.sdk.openadsdk.core.AC.zJ.LbE.Ry(i10, d10, tU, tU2, tU3, attributeValue);
                    if (Ry > d11) {
                        str = tU4;
                        d11 = Ry;
                        i11 = tU;
                        i12 = tU2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            ry.LbE(str);
            ry.Ry(i11);
            ry.tU(i12);
        }
        return str;
    }

    public static com.bytedance.sdk.openadsdk.core.AC.tU Ry(XmlPullParser xmlPullParser) {
        int i10;
        int i11;
        ArrayList arrayList;
        int i12;
        int i13;
        Ry.EnumC0230Ry enumC0230Ry;
        ArrayList arrayList2;
        com.bytedance.sdk.openadsdk.core.AC.tU tUVar = null;
        while (true) {
            int i14 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("Icons")) {
                return tUVar;
            }
            xmlPullParser.next();
            int i15 = 2;
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Icon")) {
                String str = QlQ.ISU;
                int tU = QlQ.tU(xmlPullParser.getAttributeValue(str, "width"));
                int tU2 = QlQ.tU(xmlPullParser.getAttributeValue(str, "height"));
                if (tU > 0 && tU <= 300 && tU2 > 0 && tU2 <= 300) {
                    int Ry = com.bytedance.sdk.openadsdk.core.AC.tU.Ry.Ry(xmlPullParser.getAttributeValue(str, "offset"));
                    int Ry2 = com.bytedance.sdk.openadsdk.core.AC.tU.Ry.Ry(xmlPullParser.getAttributeValue(str, IronSourceConstants.EVENTS_DURATION));
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    QlQ.Ry ry = null;
                    String str2 = null;
                    while (true) {
                        if (xmlPullParser.next() == i14 && xmlPullParser.getName().equals("Icon")) {
                            if (ry != null && (tUVar == null || TextUtils.isEmpty(tUVar.KN()))) {
                                tUVar = new com.bytedance.sdk.openadsdk.core.AC.tU(tU, tU2, Ry, Ry2, ry.tU, ry.zJ, ry.Ry, arrayList3, arrayList4, str2);
                                QlQ.Ry(xmlPullParser, "Icons", i14);
                            }
                        } else {
                            ArrayList arrayList5 = arrayList3;
                            ArrayList arrayList6 = arrayList4;
                            if (xmlPullParser.getEventType() == i15) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                char c10 = 65535;
                                switch (name.hashCode()) {
                                    case -1044238411:
                                        if (name.equals("IconViewTracking")) {
                                            c10 = 0;
                                            break;
                                        }
                                        break;
                                    case -375340334:
                                        if (name.equals("IFrameResource")) {
                                            c10 = 1;
                                            break;
                                        }
                                        break;
                                    case 676623548:
                                        if (name.equals("StaticResource")) {
                                            c10 = 2;
                                            break;
                                        }
                                        break;
                                    case 1030746596:
                                        if (name.equals("IconClicks")) {
                                            c10 = 3;
                                            break;
                                        }
                                        break;
                                    case 1928285401:
                                        if (name.equals("HTMLResource")) {
                                            c10 = 4;
                                            break;
                                        }
                                        break;
                                }
                                switch (c10) {
                                    case 0:
                                        arrayList3 = arrayList5;
                                        i10 = 3;
                                        i11 = 2;
                                        arrayList = arrayList6;
                                        arrayList.add(new zJ.Ry(QlQ.tU(xmlPullParser, "IconViewTracking")).Ry());
                                        break;
                                    case 1:
                                        arrayList3 = arrayList5;
                                        i12 = 3;
                                        i13 = 2;
                                        if (ry == null) {
                                            ry = new QlQ.Ry(QlQ.tU(xmlPullParser, "IFrameResource"), Ry.EnumC0230Ry.NONE, Ry.tU.IFRAME_RESOURCE);
                                            i14 = i12;
                                            i15 = i13;
                                            arrayList4 = arrayList6;
                                            break;
                                        }
                                        QlQ.Ry(xmlPullParser);
                                        i14 = i12;
                                        i15 = i13;
                                        arrayList4 = arrayList6;
                                    case 2:
                                        arrayList3 = arrayList5;
                                        i12 = 3;
                                        i13 = 2;
                                        Ry.EnumC0230Ry enumC0230Ry2 = Ry.EnumC0230Ry.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(QlQ.ISU, "creativeType").toLowerCase();
                                        Set<String> set = com.bytedance.sdk.openadsdk.core.AC.zJ.Ry.Ry;
                                        String tU3 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.AC.zJ.Ry.tU.contains(lowerCase)) ? QlQ.tU(xmlPullParser, "StaticResource") : null;
                                        if (set.contains(lowerCase)) {
                                            enumC0230Ry = Ry.EnumC0230Ry.IMAGE;
                                        } else {
                                            enumC0230Ry = Ry.EnumC0230Ry.JAVASCRIPT;
                                        }
                                        ry = new QlQ.Ry(tU3, enumC0230Ry, Ry.tU.STATIC_RESOURCE);
                                        i14 = i12;
                                        i15 = i13;
                                        arrayList4 = arrayList6;
                                        break;
                                    case 3:
                                        while (true) {
                                            i12 = 3;
                                            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("IconClicks")) {
                                                arrayList3 = arrayList5;
                                                i13 = 2;
                                                i14 = i12;
                                                i15 = i13;
                                                arrayList4 = arrayList6;
                                                break;
                                            } else {
                                                if (xmlPullParser.getEventType() == 2) {
                                                    if (xmlPullParser.getName().equals("IconClickThrough")) {
                                                        str2 = QlQ.tU(xmlPullParser, "IconClickThrough");
                                                    } else if (xmlPullParser.getName().equals("IconClickTracking")) {
                                                        arrayList2 = arrayList5;
                                                        arrayList2.add(new zJ.Ry(QlQ.tU(xmlPullParser, "IconClickTracking")).Ry());
                                                        arrayList5 = arrayList2;
                                                    }
                                                }
                                                arrayList2 = arrayList5;
                                                arrayList5 = arrayList2;
                                            }
                                        }
                                        break;
                                    case 4:
                                        if (ry == null || ry.zJ == Ry.tU.IFRAME_RESOURCE) {
                                            ry = new QlQ.Ry(QlQ.tU(xmlPullParser, "HTMLResource"), Ry.EnumC0230Ry.NONE, Ry.tU.HTML_RESOURCE);
                                            arrayList3 = arrayList5;
                                            arrayList4 = arrayList6;
                                            i14 = 3;
                                            i15 = 2;
                                            break;
                                        } else {
                                            arrayList3 = arrayList5;
                                            i12 = 3;
                                            i13 = 2;
                                            QlQ.Ry(xmlPullParser);
                                            i14 = i12;
                                            i15 = i13;
                                            arrayList4 = arrayList6;
                                            break;
                                        }
                                    default:
                                        arrayList3 = arrayList5;
                                        i12 = 3;
                                        i13 = 2;
                                        QlQ.Ry(xmlPullParser);
                                        i14 = i12;
                                        i15 = i13;
                                        arrayList4 = arrayList6;
                                        break;
                                }
                            } else {
                                i10 = i14;
                                i11 = i15;
                                arrayList3 = arrayList5;
                                arrayList = arrayList6;
                            }
                            arrayList4 = arrayList;
                            i14 = i10;
                            i15 = i11;
                        }
                    }
                } else {
                    QlQ.Ry(xmlPullParser);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
        if (r0.equals("unmute") == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Ry(org.xmlpull.v1.XmlPullParser r7, com.bytedance.sdk.openadsdk.core.AC.LbE r8) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.zJ.Ry(org.xmlpull.v1.XmlPullParser, com.bytedance.sdk.openadsdk.core.AC.LbE):void");
    }

    private static void Ry(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.AC.Ry ry) {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (name.equals("ClickThrough")) {
                    ry.zJ(QlQ.tU(xmlPullParser, "ClickThrough"));
                } else if (!name.equals("ClickTracking")) {
                    QlQ.Ry(xmlPullParser);
                } else {
                    ry.Ry().ISU(QlQ.Ry(xmlPullParser, "ClickTracking"));
                }
            }
        }
    }
}
