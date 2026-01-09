package com.bytedance.adsdk.ugeno.ISU;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
/* loaded from: classes.dex */
public class Ry {

    /* renamed from: com.bytedance.adsdk.ugeno.ISU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0172Ry {
        public GradientDrawable.Orientation Ry;
        public int[] tU;
        public float[] zJ;
    }

    public static GradientDrawable.Orientation LbE(String str) {
        int parseInt;
        try {
            if (str.contains("deg")) {
                parseInt = Integer.parseInt(str.substring(0, str.length() - 3).trim());
            } else {
                parseInt = Integer.parseInt(str);
            }
            if (parseInt == 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (parseInt == 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (parseInt == 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            if (parseInt == 135) {
                return GradientDrawable.Orientation.TL_BR;
            }
            if (parseInt == 45) {
                return GradientDrawable.Orientation.BL_TR;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    public static int Ry(String str) {
        return Ry(str, -16777216);
    }

    public static C0172Ry tU(String str) {
        int indexOf;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String substring = str.substring(str.indexOf("(") + 1, str.lastIndexOf(")"));
            if (TextUtils.isEmpty(substring)) {
                return null;
            }
            int Ry = Ry(substring, '%');
            int indexOf2 = substring.indexOf(SchemaConstants.SEPARATOR_COMMA);
            String substring2 = substring.substring(0, indexOf2);
            C0172Ry c0172Ry = new C0172Ry();
            c0172Ry.Ry = LbE(substring2);
            String substring3 = substring.substring(indexOf2 + 1);
            int[] iArr = new int[Ry];
            float[] fArr = new float[Ry];
            for (int i10 = 0; i10 < Ry; i10++) {
                int indexOf3 = substring3.indexOf("%");
                String trim = substring3.substring(0, indexOf3 + 1).trim();
                if (trim.contains("rgba")) {
                    indexOf = trim.indexOf(")");
                } else {
                    indexOf = trim.indexOf(TokenAuthenticationScheme.SCHEME_DELIMITER);
                }
                int i11 = indexOf + 1;
                iArr[i10] = Ry(trim.substring(0, i11).trim());
                fArr[i10] = zJ.Ry(trim.substring(i11, trim.indexOf("%")).trim(), 0.0f) / 100.0f;
                int i12 = indexOf3 + 2;
                if (substring3.length() <= i12) {
                    break;
                }
                substring3 = substring3.substring(i12);
            }
            if (Ry < 2) {
                return null;
            }
            c0172Ry.tU = iArr;
            c0172Ry.zJ = fArr;
            return c0172Ry;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean zJ(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("linear-gradient")) {
            return false;
        }
        return true;
    }

    public static int Ry(String str, int i10) {
        if (TextUtils.isEmpty(str)) {
            return i10;
        }
        if (str.equals(b9.h.T)) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 4) {
            StringBuilder sb2 = new StringBuilder("#");
            char[] charArray = str.toCharArray();
            for (int i11 = 1; i11 < charArray.length; i11++) {
                sb2.append(charArray[i11]);
                sb2.append(charArray[i11]);
            }
            return Color.parseColor(sb2.toString());
        } else if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        } else {
            if (str.charAt(0) == '#' && str.length() == 9) {
                return Color.parseColor(str);
            }
            if (str.startsWith("rgba")) {
                String[] split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(SchemaConstants.SEPARATOR_COMMA);
                if (split == null || split.length != 4) {
                    return i10;
                }
                return (((int) ((Float.parseFloat(split[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(split[0])) << 16) | (((int) Float.parseFloat(split[1])) << 8) | ((int) Float.parseFloat(split[2])) | 0;
            }
            return -16777216;
        }
    }

    public static int Ry(String str, char c10) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) == c10) {
                i10++;
            }
        }
        return i10;
    }

    public static int Ry(int i10, int i11) {
        if (i11 < 0 || i11 > 255) {
            Log.e("ColorUtils", "alpha must be between 0 and 255. ");
            i11 = 255;
        }
        return (i10 & 16777215) | (i11 << 24);
    }
}
