package tb;

import android.content.Context;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public class c {
    public static b a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new g(new l(context));
    }
}
