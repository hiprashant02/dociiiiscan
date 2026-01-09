package to;

import android.util.Log;
import com.ironsource.b9;
import java.io.PrintStream;
import java.util.logging.Level;
/* compiled from: Logger.java */
/* loaded from: classes5.dex */
public interface f {

    /* compiled from: Logger.java */
    /* loaded from: classes5.dex */
    public static class a implements f {

        /* renamed from: b  reason: collision with root package name */
        static final boolean f53216b;

        /* renamed from: a  reason: collision with root package name */
        private final String f53217a;

        static {
            boolean z10;
            try {
                Class.forName("android.util.Log");
                z10 = true;
            } catch (ClassNotFoundException unused) {
                z10 = false;
            }
            f53216b = z10;
        }

        public a(String str) {
            this.f53217a = str;
        }

        public static boolean c() {
            return f53216b;
        }

        @Override // to.f
        public void a(Level level, String str, Throwable th2) {
            if (level != Level.OFF) {
                int d10 = d(level);
                String str2 = this.f53217a;
                Log.println(d10, str2, str + "\n" + Log.getStackTraceString(th2));
            }
        }

        @Override // to.f
        public void b(Level level, String str) {
            if (level != Level.OFF) {
                Log.println(d(level), this.f53217a, str);
            }
        }

        protected int d(Level level) {
            int intValue = level.intValue();
            if (intValue < 800) {
                if (intValue < 500) {
                    return 2;
                }
                return 3;
            } else if (intValue < 900) {
                return 4;
            } else {
                if (intValue < 1000) {
                    return 5;
                }
                return 6;
            }
        }
    }

    /* compiled from: Logger.java */
    /* loaded from: classes5.dex */
    public static class b implements f {
        @Override // to.f
        public void a(Level level, String str, Throwable th2) {
            PrintStream printStream = System.out;
            printStream.println(b9.i.f23666d + level + "] " + str);
            th2.printStackTrace(System.out);
        }

        @Override // to.f
        public void b(Level level, String str) {
            PrintStream printStream = System.out;
            printStream.println(b9.i.f23666d + level + "] " + str);
        }
    }

    void a(Level level, String str, Throwable th2);

    void b(Level level, String str);
}
