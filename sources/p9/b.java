package p9;

import android.content.Context;
import java.io.File;
/* compiled from: ReLinker.java */
/* loaded from: classes2.dex */
public class b {

    /* compiled from: ReLinker.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(Context context, String[] strArr, String str, File file, p9.c cVar);
    }

    /* compiled from: ReLinker.java */
    /* renamed from: p9.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0663b {
        void a(String str);

        String b(String str);

        String c(String str);

        String[] d();

        void e(String str);
    }

    /* compiled from: ReLinker.java */
    /* loaded from: classes2.dex */
    public interface c {
    }

    public static void a(Context context, String str) {
        b(context, str, null, null);
    }

    public static void b(Context context, String str, String str2, c cVar) {
        new p9.c().f(context, str, str2, cVar);
    }
}
