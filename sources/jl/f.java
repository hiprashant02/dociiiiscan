package jl;

import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
/* compiled from: DisplayUtils.java */
/* loaded from: classes5.dex */
public class f {
    public static int a(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay.getWidth() == defaultDisplay.getHeight()) {
            return 3;
        }
        if (defaultDisplay.getWidth() < defaultDisplay.getHeight()) {
            return 1;
        }
        return 2;
    }
}
