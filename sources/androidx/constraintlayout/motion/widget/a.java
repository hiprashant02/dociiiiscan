package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.view.View;
import com.microsoft.identity.client.internal.MsalUtils;
/* compiled from: Debug.java */
/* loaded from: classes.dex */
public class a {
    public static String a(Context context, int i10) {
        if (i10 != -1) {
            try {
                return context.getResources().getResourceEntryName(i10);
            } catch (Exception unused) {
                return MsalUtils.QUERY_STRING_SYMBOL + i10;
            }
        }
        return "UNKNOWN";
    }

    public static String b(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }
}
