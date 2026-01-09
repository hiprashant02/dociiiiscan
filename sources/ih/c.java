package ih;

import android.content.Context;
import android.util.TypedValue;
/* compiled from: Utils.java */
/* loaded from: classes2.dex */
public class c {
    public static int a(Context context, float f10) {
        return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }
}
