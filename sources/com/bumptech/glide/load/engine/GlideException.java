package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class GlideException extends Exception {

    /* renamed from: g  reason: collision with root package name */
    private static final StackTraceElement[] f9622g = new StackTraceElement[0];

    /* renamed from: a  reason: collision with root package name */
    private final List<Throwable> f9623a;

    /* renamed from: b  reason: collision with root package name */
    private b3.b f9624b;

    /* renamed from: c  reason: collision with root package name */
    private DataSource f9625c;

    /* renamed from: d  reason: collision with root package name */
    private Class<?> f9626d;

    /* renamed from: e  reason: collision with root package name */
    private String f9627e;

    /* renamed from: f  reason: collision with root package name */
    private Exception f9628f;

    public GlideException(String str) {
        this(str, Collections.emptyList());
    }

    private void a(Throwable th2, List<Throwable> list) {
        if (th2 instanceof GlideException) {
            for (Throwable th3 : ((GlideException) th2).e()) {
                a(th3, list);
            }
            return;
        }
        list.add(th2);
    }

    private static void b(List<Throwable> list, Appendable appendable) {
        try {
            c(list, appendable);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static void c(List<Throwable> list, Appendable appendable) {
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            appendable.append("Cause (").append(String.valueOf(i11)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th2 = list.get(i10);
            if (th2 instanceof GlideException) {
                ((GlideException) th2).h(appendable);
            } else {
                d(th2, appendable);
            }
            i10 = i11;
        }
    }

    private static void d(Throwable th2, Appendable appendable) {
        try {
            appendable.append(th2.getClass().toString()).append(": ").append(th2.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th2);
        }
    }

    private void h(Appendable appendable) {
        d(this, appendable);
        b(e(), new a(appendable));
    }

    public List<Throwable> e() {
        return this.f9623a;
    }

    public List<Throwable> f() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        return arrayList;
    }

    public void g(String str) {
        List<Throwable> f10 = f();
        int size = f10.size();
        int i10 = 0;
        while (i10 < size) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Root cause (");
            int i11 = i10 + 1;
            sb2.append(i11);
            sb2.append(" of ");
            sb2.append(size);
            sb2.append(")");
            Log.i(str, sb2.toString(), f10.get(i10));
            i10 = i11;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder(71);
        sb2.append(this.f9627e);
        String str3 = "";
        if (this.f9626d == null) {
            str = "";
        } else {
            str = ", " + this.f9626d;
        }
        sb2.append(str);
        if (this.f9625c == null) {
            str2 = "";
        } else {
            str2 = ", " + this.f9625c;
        }
        sb2.append(str2);
        if (this.f9624b != null) {
            str3 = ", " + this.f9624b;
        }
        sb2.append(str3);
        List<Throwable> f10 = f();
        if (f10.isEmpty()) {
            return sb2.toString();
        }
        if (f10.size() == 1) {
            sb2.append("\nThere was 1 root cause:");
        } else {
            sb2.append("\nThere were ");
            sb2.append(f10.size());
            sb2.append(" root causes:");
        }
        for (Throwable th2 : f10) {
            sb2.append('\n');
            sb2.append(th2.getClass().getName());
            sb2.append('(');
            sb2.append(th2.getMessage());
            sb2.append(')');
        }
        sb2.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(b3.b bVar, DataSource dataSource) {
        j(bVar, dataSource, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(b3.b bVar, DataSource dataSource, Class<?> cls) {
        this.f9624b = bVar;
        this.f9625c = dataSource;
        this.f9626d = cls;
    }

    public void k(Exception exc) {
        this.f9628f = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public GlideException(String str, Throwable th2) {
        this(str, Collections.singletonList(th2));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        h(printStream);
    }

    public GlideException(String str, List<Throwable> list) {
        this.f9627e = str;
        setStackTrace(f9622g);
        this.f9623a = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        h(printWriter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a implements Appendable {

        /* renamed from: a  reason: collision with root package name */
        private final Appendable f9629a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f9630b = true;

        a(Appendable appendable) {
            this.f9629a = appendable;
        }

        private CharSequence a(CharSequence charSequence) {
            if (charSequence == null) {
                return "";
            }
            return charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c10) {
            if (this.f9630b) {
                this.f9630b = false;
                this.f9629a.append("  ");
            }
            this.f9630b = c10 == '\n';
            this.f9629a.append(c10);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            CharSequence a10 = a(charSequence);
            return append(a10, 0, a10.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i10, int i11) {
            CharSequence a10 = a(charSequence);
            boolean z10 = false;
            if (this.f9630b) {
                this.f9630b = false;
                this.f9629a.append("  ");
            }
            if (a10.length() > 0 && a10.charAt(i11 - 1) == '\n') {
                z10 = true;
            }
            this.f9630b = z10;
            this.f9629a.append(a10, i10, i11);
            return this;
        }
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
