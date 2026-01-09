package com.cv.lufick.common.helper;

import android.text.TextUtils;
import com.cv.docscanner.R;
import com.lowagie.text.PageSize;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PageSizeHelper.java */
/* loaded from: classes2.dex */
public class b3 {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, String> f13321a;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f13321a = linkedHashMap;
        linkedHashMap.put("Auto size", q3.e(R.string.auto_size));
        f13321a.put("A1", "A1");
        f13321a.put("A2", "A2");
        f13321a.put("A3", "A3");
        f13321a.put("A4", "A4");
        f13321a.put("A5", "A5");
        f13321a.put("B3", "B3");
        f13321a.put("B4", "B4");
        f13321a.put("B5", "B5");
        f13321a.put("LETTER", "LETTER");
        f13321a.put("NOTE", "NOTE");
        f13321a.put("LEGAL", "LEGAL");
        f13321a.put("TABLOID", "TABLOID");
        f13321a.put("EXECUTIVE", "EXECUTIVE");
        f13321a.put("POSTCARD", "POSTCARD");
        f13321a = Collections.unmodifiableMap(f13321a);
    }

    public static String a() {
        return "A4";
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            str = a();
        }
        Map<String, String> e10 = e();
        if (e10.containsKey(str)) {
            return e10.get(str);
        }
        return str;
    }

    public static com.lowagie.text.e0 c() {
        String d10 = d();
        try {
            if (!TextUtils.isEmpty(d10) && !TextUtils.equals(d10, "Auto size")) {
                if (TextUtils.equals(d10, "POSTCARD(ISO_A6)")) {
                    return PageSize.POSTCARD;
                }
                return PageSize.getRectangle(d10);
            }
            return PageSize.A4;
        } catch (Exception e10) {
            o6.a.h(e10);
            return PageSize.A4;
        }
    }

    public static String d() {
        return c.d().f().j("pdf_page_size", a());
    }

    public static Map<String, String> e() {
        return f13321a;
    }

    public static String[] f() {
        try {
            return (String[]) e().keySet().toArray(new String[0]);
        } catch (Exception unused) {
            return new String[0];
        }
    }

    public static String[] g() {
        try {
            return (String[]) e().values().toArray(new String[0]);
        } catch (Exception unused) {
            return new String[0];
        }
    }

    public static boolean h() {
        return TextUtils.equals(d(), "Auto size");
    }
}
