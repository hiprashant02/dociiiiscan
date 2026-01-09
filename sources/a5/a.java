package a5;

import com.cv.lufick.common.helper.w4;
import com.google.common.primitives.Ints;
import vf.c;
/* compiled from: AppUtility.java */
/* loaded from: classes2.dex */
public class a extends w4 {
    public static int[] H1() {
        return new int[]{78, 121, 109, 93, 109, 107, 120, 120};
    }

    public static int[] I1() {
        return new int[]{111, 124, 59, 60, 61};
    }

    public static int[] J1() {
        return Ints.b(c.d(), H1(), I1());
    }

    public static String K1(int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 : iArr) {
            sb2.append((char) (i10 - 10));
        }
        return sb2.toString();
    }
}
