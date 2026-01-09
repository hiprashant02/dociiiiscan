package ng;

import com.ironsource.b9;
import com.microsoft.graph.logger.LoggerLevel;
import java.util.Objects;
import java.util.logging.Logger;
/* compiled from: DefaultLogger.java */
/* loaded from: classes4.dex */
public class a implements b {

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f49261b = Logger.getLogger("global");

    /* renamed from: a  reason: collision with root package name */
    private LoggerLevel f49262a = LoggerLevel.ERROR;

    /* compiled from: DefaultLogger.java */
    /* renamed from: ng.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class C0642a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f49263a;

        static {
            int[] iArr = new int[LoggerLevel.values().length];
            f49263a = iArr;
            try {
                iArr[LoggerLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49263a[LoggerLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private String a() {
        try {
            StringBuilder sb2 = new StringBuilder();
            String className = Thread.currentThread().getStackTrace()[4].getClassName();
            sb2.append(className.substring(className.lastIndexOf(46) + 1));
            sb2.append(b9.i.f23666d);
            sb2.append(Thread.currentThread().getStackTrace()[4].getMethodName());
            sb2.append("] - ");
            sb2.append(Thread.currentThread().getStackTrace()[4].getLineNumber());
            return sb2.toString();
        } catch (Exception e10) {
            f49261b.warning(e10.getMessage());
            return null;
        }
    }

    @Override // ng.b
    public LoggerLevel getLoggingLevel() {
        return this.f49262a;
    }

    @Override // ng.b
    public void logDebug(String str) {
        Objects.requireNonNull(str, "parameter message cannot be null");
        if (this.f49262a == LoggerLevel.DEBUG) {
            for (String str2 : str.split("\n")) {
                f49261b.info(str2);
            }
        }
    }

    @Override // ng.b
    public void logError(String str, Throwable th2) {
        String[] split;
        Objects.requireNonNull(str, "parameter message cannot be null");
        Objects.requireNonNull(th2, "parameter throwable cannot be null");
        int i10 = C0642a.f49263a[this.f49262a.ordinal()];
        for (String str2 : str.split("\n")) {
            f49261b.severe(a() + str2);
        }
        f49261b.severe("Throwable detail: " + th2);
    }
}
