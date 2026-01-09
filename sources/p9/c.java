package p9;

import android.content.Context;
import android.util.Log;
import com.getkeepsafe.relinker.MissingLibraryException;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p9.b;
import q9.i;
/* compiled from: ReLinkerInstance.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected final Set<String> f50088a;

    /* renamed from: b  reason: collision with root package name */
    protected final b.InterfaceC0663b f50089b;

    /* renamed from: c  reason: collision with root package name */
    protected final b.a f50090c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f50091d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f50092e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReLinkerInstance.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f50093a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f50094b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f50095c;

        a(Context context, String str, String str2, b.c cVar) {
            this.f50093a = context;
            this.f50094b = str;
            this.f50095c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.g(this.f50093a, this.f50094b, this.f50095c);
                throw null;
            } catch (MissingLibraryException unused) {
                throw null;
            } catch (UnsatisfiedLinkError unused2) {
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReLinkerInstance.java */
    /* loaded from: classes2.dex */
    public class b implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f50097a;

        b(String str) {
            this.f50097a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f50097a);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public c() {
        this(new d(), new p9.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Context context, String str, String str2) {
        if (this.f50088a.contains(str) && !this.f50091d) {
            i("%s already loaded previously!", str);
            return;
        }
        try {
            this.f50089b.a(str);
            this.f50088a.add(str);
            i("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e10) {
            i("Loading the library normally failed: %s", Log.getStackTraceString(e10));
            i("%s (%s) was not loaded normally, re-linking...", str, str2);
            File d10 = d(context, str, str2);
            if (!d10.exists() || this.f50091d) {
                if (this.f50091d) {
                    i("Forcing a re-link of %s (%s)...", str, str2);
                }
                b(context, str, str2);
                this.f50090c.a(context, this.f50089b.d(), this.f50089b.b(str), d10, this);
            }
            try {
                if (this.f50092e) {
                    i iVar = null;
                    try {
                        i iVar2 = new i(d10);
                        try {
                            List<String> d11 = iVar2.d();
                            iVar2.close();
                            for (String str3 : d11) {
                                e(context, this.f50089b.c(str3));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            iVar = iVar2;
                            iVar.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } catch (IOException unused) {
            }
            this.f50089b.e(d10.getAbsolutePath());
            this.f50088a.add(str);
            i("%s (%s) was re-linked!", str, str2);
        }
    }

    protected void b(Context context, String str, String str2) {
        File c10 = c(context);
        File d10 = d(context, str, str2);
        File[] listFiles = c10.listFiles(new b(this.f50089b.b(str)));
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            if (this.f50091d || !file.getAbsolutePath().equals(d10.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    protected File c(Context context) {
        return context.getDir("lib", 0);
    }

    protected File d(Context context, String str, String str2) {
        String b10 = this.f50089b.b(str);
        if (e.a(str2)) {
            return new File(c(context), b10);
        }
        File c10 = c(context);
        return new File(c10, b10 + "." + str2);
    }

    public void e(Context context, String str) {
        f(context, str, null, null);
    }

    public void f(Context context, String str, String str2, b.c cVar) {
        if (context != null) {
            if (!e.a(str)) {
                i("Beginning load of %s...", str);
                if (cVar == null) {
                    g(context, str, str2);
                    return;
                } else {
                    new Thread(new a(context, str, str2, cVar)).start();
                    return;
                }
            }
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        throw new IllegalArgumentException("Given context is null");
    }

    public void i(String str, Object... objArr) {
        h(String.format(Locale.US, str, objArr));
    }

    protected c(b.InterfaceC0663b interfaceC0663b, b.a aVar) {
        this.f50088a = new HashSet();
        if (interfaceC0663b == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar != null) {
            this.f50089b = interfaceC0663b;
            this.f50090c = aVar;
            return;
        }
        throw new IllegalArgumentException("Cannot pass null library installer");
    }

    public void h(String str) {
    }
}
