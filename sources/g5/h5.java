package g5;

import android.graphics.PointF;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* compiled from: EdgeDetectionHelper.java */
/* loaded from: classes2.dex */
public class h5 {

    /* renamed from: a  reason: collision with root package name */
    public static String f43119a = "topLeftX";

    /* renamed from: b  reason: collision with root package name */
    public static String f43120b = "topLeftY";

    /* renamed from: c  reason: collision with root package name */
    public static String f43121c = "topRightX";

    /* renamed from: d  reason: collision with root package name */
    public static String f43122d = "topRightY";

    /* renamed from: e  reason: collision with root package name */
    public static String f43123e = "bottomLeftX";

    /* renamed from: f  reason: collision with root package name */
    public static String f43124f = "bottomLeftY";

    /* renamed from: g  reason: collision with root package name */
    public static String f43125g = "bottomRightX";

    /* renamed from: h  reason: collision with root package name */
    public static String f43126h = "bottomRightY";

    public static Map<Integer, PointF> a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "null")) {
                HashMap hashMap = new HashMap();
                PointF b10 = b(f43119a, f43120b, str);
                PointF b11 = b(f43121c, f43122d, str);
                PointF b12 = b(f43123e, f43124f, str);
                PointF b13 = b(f43125g, f43126h, str);
                if (b10 != null && b11 != null && b12 != null && b13 != null) {
                    hashMap.put(0, b10);
                    hashMap.put(1, b11);
                    hashMap.put(2, b12);
                    hashMap.put(3, b13);
                    return hashMap;
                }
                return null;
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return null;
    }

    private static PointF b(String str, String str2, String str3) {
        try {
            PointF pointF = new PointF();
            JSONObject jSONObject = new JSONObject(str3);
            pointF.set(Float.parseFloat(jSONObject.getString(str)), Float.parseFloat(jSONObject.getString(str2)));
            return pointF;
        } catch (Exception e10) {
            throw o6.a.l(e10);
        }
    }

    public static String c(Map<Integer, PointF> map) {
        if (map == null) {
            return "";
        }
        try {
            if (map.get(0) == null) {
                return "";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(f43119a, map.get(0).x);
            jSONObject.put(f43120b, map.get(0).y);
            jSONObject.put(f43121c, map.get(1).x);
            jSONObject.put(f43122d, map.get(1).y);
            jSONObject.put(f43123e, map.get(2).x);
            jSONObject.put(f43124f, map.get(2).y);
            jSONObject.put(f43125g, map.get(3).x);
            jSONObject.put(f43126h, map.get(3).y);
            return jSONObject.toString();
        } catch (Exception e10) {
            o6.a.h(e10);
            return "";
        }
    }
}
