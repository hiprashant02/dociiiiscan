package com.lowagie.text.pdf;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.StringTokenizer;
/* compiled from: SimpleBookmark.java */
/* loaded from: classes4.dex */
public final class v3 {
    static void a(d1 d1Var, Map<String, Object> map, q3 q3Var, boolean z10) {
        String str;
        try {
            String str2 = (String) map.get("Action");
            int i10 = 0;
            if ("GoTo".equals(str2)) {
                String str3 = (String) map.get("Named");
                if (str3 != null) {
                    if (z10) {
                        d1Var.D(a2.E3, new a2(str3));
                        return;
                    } else {
                        d1Var.D(a2.E3, new i3(str3, null));
                        return;
                    }
                }
                String str4 = (String) map.get("Page");
                if (str4 != null) {
                    p0 p0Var = new p0();
                    StringTokenizer stringTokenizer = new StringTokenizer(str4);
                    p0Var.s(q3Var.d0(Integer.parseInt(stringTokenizer.nextToken())));
                    if (!stringTokenizer.hasMoreTokens()) {
                        p0Var.s(a2.f29021bd);
                        p0Var.t(new float[]{0.0f, 10000.0f, 0.0f});
                    } else {
                        String nextToken = stringTokenizer.nextToken();
                        if (nextToken.startsWith("/")) {
                            nextToken = nextToken.substring(1);
                        }
                        p0Var.s(new a2(nextToken));
                        while (i10 < 4 && stringTokenizer.hasMoreTokens()) {
                            String nextToken2 = stringTokenizer.nextToken();
                            if (nextToken2.equals("null")) {
                                p0Var.s(c2.f29378d);
                            } else {
                                p0Var.s(new d2(nextToken2));
                            }
                            i10++;
                        }
                    }
                    d1Var.D(a2.E3, p0Var);
                }
            } else if ("GoToR".equals(str2)) {
                d1 d1Var2 = new d1();
                String str5 = (String) map.get("Named");
                if (str5 != null) {
                    d1Var2.D(a2.f29171o3, new i3(str5, null));
                } else {
                    String str6 = (String) map.get("NamedN");
                    if (str6 != null) {
                        d1Var2.D(a2.f29171o3, new a2(str6));
                    } else {
                        String str7 = (String) map.get("Page");
                        if (str7 != null) {
                            p0 p0Var2 = new p0();
                            StringTokenizer stringTokenizer2 = new StringTokenizer(str7);
                            p0Var2.s(new d2(stringTokenizer2.nextToken()));
                            if (!stringTokenizer2.hasMoreTokens()) {
                                p0Var2.s(a2.f29021bd);
                                p0Var2.t(new float[]{0.0f, 10000.0f, 0.0f});
                            } else {
                                String nextToken3 = stringTokenizer2.nextToken();
                                if (nextToken3.startsWith("/")) {
                                    nextToken3 = nextToken3.substring(1);
                                }
                                p0Var2.s(new a2(nextToken3));
                                while (i10 < 4 && stringTokenizer2.hasMoreTokens()) {
                                    String nextToken4 = stringTokenizer2.nextToken();
                                    if (nextToken4.equals("null")) {
                                        p0Var2.s(c2.f29378d);
                                    } else {
                                        p0Var2.s(new d2(nextToken4));
                                    }
                                    i10++;
                                }
                            }
                            d1Var2.D(a2.f29171o3, p0Var2);
                        }
                    }
                }
                String str8 = (String) map.get("File");
                if (d1Var2.H() <= 0 || str8 == null) {
                    return;
                }
                d1Var2.D(a2.f29094ha, a2.D5);
                d1Var2.D(a2.B4, new i3(str8));
                String str9 = (String) map.get("NewWindow");
                if (str9 != null) {
                    if (str9.equals("true")) {
                        d1Var2.D(a2.M7, q0.f29843e);
                    } else if (str9.equals(TelemetryEventStrings.Value.FALSE)) {
                        d1Var2.D(a2.M7, q0.f29844f);
                    }
                }
                d1Var.D(a2.f29059f, d1Var2);
            } else if ("URI".equals(str2)) {
                String str10 = (String) map.get("URI");
                if (str10 != null) {
                    d1 d1Var3 = new d1();
                    a2 a2Var = a2.f29094ha;
                    a2 a2Var2 = a2.f29057ec;
                    d1Var3.D(a2Var, a2Var2);
                    d1Var3.D(a2Var2, new i3(str10));
                    d1Var.D(a2.f29059f, d1Var3);
                }
            } else if (!"Launch".equals(str2) || (str = (String) map.get("File")) == null) {
            } else {
                d1 d1Var4 = new d1();
                d1Var4.D(a2.f29094ha, a2.Q6);
                d1Var4.D(a2.B4, new i3(str));
                d1Var.D(a2.f29059f, d1Var4);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.lowagie.text.pdf.q3] */
    /* JADX WARN: Type inference failed for: r9v3, types: [int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public static Object[] b(q3 q3Var, u1 u1Var, List<Map<String, Object>> list, boolean z10) {
        Object[] objArr;
        int size = list.size();
        u1[] u1VarArr = new u1[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            u1VarArr[i11] = q3Var.f0();
        }
        ListIterator<Map<String, Object>> listIterator = list.listIterator();
        int i12 = 0;
        int i13 = 0;
        while (listIterator.hasNext()) {
            Map<String, Object> next = listIterator.next();
            List list2 = (List) next.get("Kids");
            if (list2 != null && !list2.isEmpty()) {
                objArr = b(q3Var, u1VarArr[i13], list2, z10);
            } else {
                objArr = null;
            }
            d1 d1Var = new d1();
            i12++;
            if (objArr != null) {
                d1Var.D(a2.O4, (u1) objArr[i10]);
                d1Var.D(a2.N6, (u1) objArr[1]);
                int intValue = ((Integer) objArr[2]).intValue();
                if (TelemetryEventStrings.Value.FALSE.equals(next.get("Open"))) {
                    d1Var.D(a2.f29011b3, new d2(-intValue));
                } else {
                    d1Var.D(a2.f29011b3, new d2(intValue));
                    i12 += intValue;
                }
            }
            d1Var.D(a2.H8, u1Var);
            if (i13 > 0) {
                d1Var.D(a2.f29054e9, u1VarArr[i13 - 1]);
            }
            if (i13 < size - 1) {
                d1Var.D(a2.N7, u1VarArr[i13 + 1]);
            }
            d1Var.D(a2.f29263vb, new i3((String) next.get("Title"), "UnicodeBig"));
            String str = (String) next.get("Color");
            if (str != null) {
                try {
                    p0 p0Var = new p0();
                    StringTokenizer stringTokenizer = new StringTokenizer(str);
                    for (int i14 = i10; i14 < 3; i14++) {
                        float parseFloat = Float.parseFloat(stringTokenizer.nextToken());
                        if (parseFloat < 0.0f) {
                            parseFloat = 0.0f;
                        }
                        if (parseFloat > 1.0f) {
                            parseFloat = 1.0f;
                        }
                        p0Var.s(new d2(parseFloat));
                    }
                    d1Var.D(a2.f29230t0, p0Var);
                } catch (Exception unused) {
                }
            }
            String str2 = (String) next.get("Style");
            if (str2 != null) {
                String lowerCase = str2.toLowerCase();
                boolean contains = lowerCase.contains("italic");
                ?? r92 = contains;
                if (lowerCase.contains("bold")) {
                    r92 = (contains ? 1 : 0) | true;
                }
                if (r92 != 0) {
                    d1Var.D(a2.B4, new d2((int) r92));
                }
            }
            a(d1Var, next, q3Var, z10);
            q3Var.E(d1Var, u1VarArr[i13]);
            i13++;
            i10 = 0;
        }
        return new Object[]{u1VarArr[0], u1VarArr[size - 1], Integer.valueOf(i12)};
    }
}
