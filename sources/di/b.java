package di;

import java.io.PrintStream;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: LogSupport.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f41500a = false;

    /* renamed from: b  reason: collision with root package name */
    private static Logger f41501b;

    /* renamed from: c  reason: collision with root package name */
    private static final Level f41502c = Level.FINE;

    static {
        try {
            f41500a = Boolean.getBoolean("javax.activation.debug");
        } catch (Throwable unused) {
        }
        f41501b = Logger.getLogger("javax.activation");
    }

    public static boolean a() {
        if (!f41500a && !f41501b.isLoggable(f41502c)) {
            return false;
        }
        return true;
    }

    public static void b(String str) {
        if (f41500a) {
            System.out.println(str);
        }
        f41501b.log(f41502c, str);
    }

    public static void c(String str, Throwable th2) {
        if (f41500a) {
            PrintStream printStream = System.out;
            printStream.println(String.valueOf(str) + "; Exception: " + th2);
        }
        f41501b.log(f41502c, str, th2);
    }
}
