package androidx.core.os;

import android.content.Context;
import android.os.UserManager;
/* compiled from: UserManagerCompat.java */
/* loaded from: classes.dex */
public class q {

    /* compiled from: UserManagerCompat.java */
    /* loaded from: classes.dex */
    static class a {
        static boolean a(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    public static boolean a(Context context) {
        return a.a(context);
    }
}
