package w9;

import android.content.Context;
import android.util.TypedValue;
/* compiled from: Util.java */
/* loaded from: classes2.dex */
public class d {
    public static int a(Context context, int i10) {
        return (int) TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static boolean b(int i10, int i11) {
        if (i11 >= 0 && i11 < i10) {
            return true;
        }
        return false;
    }
}
