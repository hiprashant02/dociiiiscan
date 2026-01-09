package i6;

import com.cv.lufick.common.helper.c;
/* compiled from: ActionCounter.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static int f44895a = 1;

    public static int a() {
        return c.d().f().f("EDITOR_ACTION_COUNTER_KEY", f44895a);
    }

    public static void b() {
        c.d().f().l("EDITOR_ACTION_COUNTER_KEY", a() + 1);
    }
}
