package com.zendesk.logger;

import android.util.Log;
import bj.g;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationErrorResponse;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
/* loaded from: classes5.dex */
public class Logger {

    /* renamed from: a  reason: collision with root package name */
    private static final TimeZone f41240a = TimeZone.getTimeZone("UTC");

    /* renamed from: b  reason: collision with root package name */
    private static final List<c> f41241b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private static c f41242c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f41243d;

    /* loaded from: classes5.dex */
    public enum Priority {
        VERBOSE(2),
        DEBUG(3),
        INFO(4),
        WARN(5),
        ERROR(6);
        
        private final int priority;

        Priority(int i10) {
            this.priority = i10;
        }
    }

    /* loaded from: classes5.dex */
    static class a implements c {
        a() {
        }

        private boolean b(String str) {
            if (g.b(str) && (str.endsWith("Provider") || str.endsWith("Service"))) {
                return true;
            }
            return false;
        }

        @Override // com.zendesk.logger.Logger.c
        public void a(Priority priority, String str, String str2, Throwable th2) {
            Priority priority2;
            SimpleDateFormat simpleDateFormat;
            String a10 = com.zendesk.logger.a.a(str);
            if (b(str) && (priority2 = Priority.ERROR) == priority) {
                new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).setTimeZone(Logger.f41240a);
                Log.println(priority2.priority, a10, "Time in UTC: " + simpleDateFormat.format(new Date()));
            }
            if (th2 != null) {
                str2 = str2 + g.f7718b + Log.getStackTraceString(th2);
            }
            for (String str3 : com.zendesk.logger.a.c(str2, 4000)) {
                Log.println(priority == null ? Priority.INFO.priority : priority.priority, a10, str3);
            }
        }
    }

    /* loaded from: classes5.dex */
    static class b implements c {
        b() {
        }

        @Override // com.zendesk.logger.Logger.c
        public void a(Priority priority, String str, String str2, Throwable th2) {
            char b10;
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(b9.i.f23666d);
            sb2.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).format(new Date()));
            sb2.append(b9.i.f23668e);
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
            if (priority == null) {
                b10 = com.zendesk.logger.a.b(Priority.INFO.priority);
            } else {
                b10 = com.zendesk.logger.a.b(priority.priority);
            }
            sb2.append(b10);
            sb2.append("/");
            if (!g.b(str)) {
                str = "UNKNOWN";
            }
            sb2.append(str);
            sb2.append(": ");
            sb2.append(str2);
            System.out.println(sb2.toString());
            if (th2 != null) {
                th2.printStackTrace(System.out);
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface c {
        void a(Priority priority, String str, String str2, Throwable th2);
    }

    static {
        try {
            Class.forName("android.os.Build");
            f41242c = new a();
        } catch (ClassNotFoundException unused) {
            if (f41242c == null) {
                f41242c = new b();
            }
        } catch (Throwable th2) {
            if (f41242c == null) {
                f41242c = new b();
            }
            throw th2;
        }
        f41243d = false;
    }

    public static void b(String str, String str2, Object... objArr) {
        i(Priority.DEBUG, str, str2, null, objArr);
    }

    public static void c(String str, aj.a aVar) {
        StringBuilder sb2 = new StringBuilder();
        if (aVar != null) {
            sb2.append("Network Error: ");
            sb2.append(aVar.a());
            sb2.append(", Status Code: ");
            sb2.append(aVar.getStatus());
            if (g.b(aVar.getReason())) {
                sb2.append(", Reason: ");
                sb2.append(aVar.getReason());
            }
        }
        String sb3 = sb2.toString();
        Priority priority = Priority.ERROR;
        if (!g.b(sb3)) {
            sb3 = MicrosoftAuthorizationErrorResponse.UNKNOWN_ERROR;
        }
        i(priority, str, sb3, null, new Object[0]);
    }

    public static void d(String str, String str2, Throwable th2, Object... objArr) {
        i(Priority.ERROR, str, str2, th2, objArr);
    }

    public static void e(String str, String str2, Object... objArr) {
        i(Priority.ERROR, str, str2, null, objArr);
    }

    public static void f(String str, String str2, Throwable th2, Object... objArr) {
        i(Priority.INFO, str, str2, th2, objArr);
    }

    public static void g(String str, String str2, Object... objArr) {
        i(Priority.INFO, str, str2, null, objArr);
    }

    public static boolean h() {
        return f41243d;
    }

    private static void i(Priority priority, String str, String str2, Throwable th2, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str2 = String.format(Locale.US, str2, objArr);
        }
        if (f41243d) {
            f41242c.a(priority, str, str2, th2);
            for (c cVar : f41241b) {
                cVar.a(priority, str, str2, th2);
            }
        }
    }

    public static void j(String str, String str2, Throwable th2, Object... objArr) {
        i(Priority.WARN, str, str2, th2, objArr);
    }

    public static void k(String str, String str2, Object... objArr) {
        i(Priority.WARN, str, str2, null, objArr);
    }
}
