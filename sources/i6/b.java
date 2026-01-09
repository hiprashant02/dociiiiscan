package i6;

import com.cv.lufick.common.helper.c;
/* compiled from: ActionCounter.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static int f44896a = 1;

    private static int a() {
        return c.d().f().f("SHARE_ACTION_COUNTER_KEY", f44896a);
    }

    public static void b() {
        c.d().f().l("SHARE_ACTION_COUNTER_KEY", a() + 1);
    }
}
