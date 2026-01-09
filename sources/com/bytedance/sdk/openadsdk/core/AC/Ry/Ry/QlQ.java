package com.bytedance.sdk.openadsdk.core.AC.Ry.Ry;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.AC.Ry.tU;
import com.bytedance.sdk.openadsdk.core.AC.tU.zJ;
import com.bytedance.sdk.openadsdk.core.AC.zJ.Ry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
/* loaded from: classes.dex */
public class QlQ extends com.bytedance.sdk.openadsdk.core.AC.Ry.tU {
    public static final String ISU = null;

    public QlQ(Context context, int i10, int i11) {
        super(context, i10, i11);
    }

    private static List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> LbE(String str) {
        return Ry(str, false);
    }

    public static int tU(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    private void zJ(String str) {
        com.bytedance.sdk.openadsdk.core.AC.Ry.Ry ry;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List singletonList = Collections.singletonList(new zJ.Ry(str).Ry());
        if (this.Ry > 0) {
            ry = com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.NO_ADS_VAST_RESPONSE;
        } else {
            ry = com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.UNDEFINED_ERROR;
        }
        com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(singletonList, ry, -1L, null), (zJ.tU) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.AC.Ry.tU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.openadsdk.core.AC.Ry Ry(java.lang.String r6, java.util.List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "UTF-8"
            r1 = 0
            r5.QlQ = r1
            android.content.Context r2 = r5.tU
            r3 = 0
            if (r2 != 0) goto Le
            r6 = -1
            r5.QlQ = r6
            return r3
        Le:
            boolean r2 = android.text.TextUtils.isEmpty(r6)
            if (r2 == 0) goto L18
            r6 = -2
            r5.QlQ = r6
            return r3
        L18:
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            byte[] r6 = r6.getBytes(r0)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            org.xmlpull.v1.XmlPullParser r6 = android.util.Xml.newPullParser()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            java.lang.String r4 = "http://xmlpull.org/v1/doc/features.html#process-namespaces"
            r6.setFeature(r4, r1)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            r6.setInput(r2, r0)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            r6.nextTag()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            com.bytedance.sdk.openadsdk.core.AC.Ry r6 = r5.Ry(r6, r7)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            r5.Ry(r6)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            r2.close()     // Catch: java.io.IOException -> L3a
        L3a:
            return r6
        L3b:
            r6 = move-exception
            goto L4c
        L3d:
            r2 = r3
        L3e:
            r6 = -3
            r5.QlQ = r6     // Catch: java.lang.Throwable -> L4a
            r5.Ry(r3)     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L49
            r2.close()     // Catch: java.io.IOException -> L49
        L49:
            return r3
        L4a:
            r6 = move-exception
            r3 = r2
        L4c:
            if (r3 == 0) goto L51
            r3.close()     // Catch: java.io.IOException -> L51
        L51:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.QlQ.Ry(java.lang.String, java.util.List):com.bytedance.sdk.openadsdk.core.AC.Ry");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Ry {
        String LbE;
        String Ry;
        Ry.EnumC0230Ry tU;
        Ry.tU zJ;
        final List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> QlQ = new ArrayList();
        final List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> KN = new ArrayList();
        float ISU = Float.MIN_VALUE;

        public Ry() {
        }

        public void Ry(String str, Ry.EnumC0230Ry enumC0230Ry, Ry.tU tUVar) {
            this.Ry = str;
            this.tU = enumC0230Ry;
            this.zJ = tUVar;
        }

        public void tU(String str) {
            this.KN.add(new zJ.Ry(str).Ry());
        }

        public void Ry(String str) {
            this.QlQ.add(new zJ.Ry(str).Ry());
        }

        public Ry(String str, Ry.EnumC0230Ry enumC0230Ry, Ry.tU tUVar) {
            Ry(str, enumC0230Ry, tUVar);
        }
    }

    public static String tU(XmlPullParser xmlPullParser, String str) {
        String str2;
        String str3 = ISU;
        xmlPullParser.require(2, str3, str);
        if (xmlPullParser.next() == 4) {
            str2 = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            str2 = "";
        }
        xmlPullParser.require(3, str3, str);
        return str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
        if (r8.equals("TrackingEvents") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0017, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.sdk.openadsdk.core.AC.Ry tU(org.xmlpull.v1.XmlPullParser r18, java.util.List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            int r3 = r0.Ry
            r4 = 0
            r5 = 5
            if (r3 < r5) goto L10
            Ry(r18)
            return r4
        L10:
            com.bytedance.sdk.openadsdk.core.AC.LbE r3 = new com.bytedance.sdk.openadsdk.core.AC.LbE
            r3.<init>(r4)
            r6 = r4
            r7 = r6
        L17:
            int r8 = r18.getEventType()
            java.lang.String r9 = "Wrapper"
            r10 = 3
            if (r8 != r10) goto L42
            java.lang.String r8 = r18.getName()
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L2b
            goto L42
        L2b:
            com.bytedance.sdk.openadsdk.core.AC.Ry r1 = r0.Ry(r6, r2)
            if (r1 == 0) goto L41
            com.bytedance.sdk.openadsdk.core.AC.zJ r2 = r1.zJ()
            if (r2 != 0) goto L3a
            r1.Ry(r7)
        L3a:
            com.bytedance.sdk.openadsdk.core.AC.LbE r2 = r1.Ry()
            r2.Ry(r3)
        L41:
            return r1
        L42:
            r18.next()
            int r8 = r18.getEventType()
            r11 = 2
            if (r8 != r11) goto L17
            java.lang.String r8 = r18.getName()
            r8.hashCode()
            int r12 = r8.hashCode()
            java.lang.String r13 = "ClickTracking"
            java.lang.String r14 = "Error"
            java.lang.String r15 = "VASTAdTagURI"
            r16 = -1
            switch(r12) {
                case -587420703: goto L96;
                case 67232232: goto L8d;
                case 611554000: goto L84;
                case 1150879268: goto L79;
                case 2107600959: goto L70;
                case 2114088489: goto L65;
                default: goto L62;
            }
        L62:
            r11 = r16
            goto L9e
        L65:
            java.lang.String r11 = "Impression"
            boolean r11 = r8.equals(r11)
            if (r11 != 0) goto L6e
            goto L62
        L6e:
            r11 = r5
            goto L9e
        L70:
            boolean r11 = r8.equals(r13)
            if (r11 != 0) goto L77
            goto L62
        L77:
            r11 = 4
            goto L9e
        L79:
            java.lang.String r11 = "CompanionAds"
            boolean r11 = r8.equals(r11)
            if (r11 != 0) goto L82
            goto L62
        L82:
            r11 = r10
            goto L9e
        L84:
            java.lang.String r12 = "TrackingEvents"
            boolean r12 = r8.equals(r12)
            if (r12 != 0) goto L9e
            goto L62
        L8d:
            boolean r11 = r8.equals(r14)
            if (r11 != 0) goto L94
            goto L62
        L94:
            r11 = 1
            goto L9e
        L96:
            boolean r11 = r8.equals(r15)
            if (r11 != 0) goto L9d
            goto L62
        L9d:
            r11 = 0
        L9e:
            switch(r11) {
                case 0: goto Ld4;
                case 1: goto Lc2;
                case 2: goto Lbd;
                case 3: goto Lb5;
                case 4: goto Lac;
                case 5: goto La3;
                default: goto La1;
            }
        La1:
            goto L17
        La3:
            java.util.List r8 = Ry(r1, r8)
            r3.Ry(r8)
            goto L17
        Lac:
            java.util.List r8 = Ry(r1, r13)
            r3.ISU(r8)
            goto L17
        Lb5:
            android.content.Context r7 = r0.tU
            com.bytedance.sdk.openadsdk.core.AC.zJ r7 = com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.Ry.Ry(r7, r1)
            goto L17
        Lbd:
            com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.zJ.Ry(r1, r3)
            goto L17
        Lc2:
            com.bytedance.sdk.openadsdk.core.AC.tU.zJ$Ry r8 = new com.bytedance.sdk.openadsdk.core.AC.tU.zJ$Ry
            java.lang.String r9 = tU(r1, r14)
            r8.<init>(r9)
            com.bytedance.sdk.openadsdk.core.AC.tU.zJ r8 = r8.Ry()
            r2.add(r8)
            goto L17
        Ld4:
            java.lang.String r6 = tU(r1, r15)
            java.lang.String r6 = r0.tU(r6, r2)
            boolean r8 = android.text.TextUtils.isEmpty(r6)
            if (r8 == 0) goto L17
            Ry(r1, r9, r10)
            r1 = -2
            r0.QlQ = r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.QlQ.tU(org.xmlpull.v1.XmlPullParser, java.util.List):com.bytedance.sdk.openadsdk.core.AC.Ry");
    }

    private void Ry(com.bytedance.sdk.openadsdk.core.AC.Ry ry) {
        if (this.KN == null) {
            this.KN = new tU.Ry();
        }
        tU.Ry ry2 = this.KN;
        ry2.Ry = this.QlQ;
        ry2.tU = this.Ry;
        if (ry != null) {
            ry2.zJ = ry.Ry().tU.size() <= 0;
        }
    }

    private com.bytedance.sdk.openadsdk.core.AC.Ry Ry(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        xmlPullParser.require(2, ISU, "VAST");
        boolean z10 = false;
        String str = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    str = tU(xmlPullParser, name);
                } else if ("Ad".equals(name)) {
                    if (Ry(xmlPullParser.getAttributeValue(ISU, "sequence"))) {
                        while (true) {
                            if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                break;
                            } else if (xmlPullParser.getEventType() == 2) {
                                String name2 = xmlPullParser.getName();
                                if ("InLine".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.AC.Ry Ry2 = tU.Ry(this.tU, xmlPullParser, list, this.zJ, this.LbE);
                                    if (Ry2 != null) {
                                        if (TextUtils.isEmpty(Ry2.ISU())) {
                                            this.QlQ = -6;
                                            return null;
                                        }
                                        return Ry2;
                                    }
                                } else if ("Wrapper".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.AC.Ry tU = tU(xmlPullParser, list);
                                    if (tU != null) {
                                        return tU;
                                    }
                                } else {
                                    Ry(xmlPullParser);
                                }
                            }
                        }
                    } else {
                        Ry(xmlPullParser);
                    }
                    z10 = true;
                } else {
                    Ry(xmlPullParser);
                }
            }
        }
        if (!z10) {
            this.QlQ = -4;
            zJ(str);
        }
        if (this.QlQ == 0) {
            this.QlQ = -5;
        }
        return null;
    }

    public static List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> Ry(XmlPullParser xmlPullParser, String str) {
        return LbE(tU(xmlPullParser, str));
    }

    public static void Ry(XmlPullParser xmlPullParser) {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i10 = 1;
        while (i10 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    public static void Ry(XmlPullParser xmlPullParser, String str, int i10) {
        while (xmlPullParser.getEventType() != 1) {
            if (str.equals(xmlPullParser.getName()) && xmlPullParser.getEventType() == i10) {
                return;
            }
            xmlPullParser.next();
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> Ry(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Collections.singletonList(new zJ.Ry(str).Ry(z10).Ry());
    }
}
