package s8;

import com.dropbox.core.BadResponseException;
import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.InvalidAccessTokenException;
import com.dropbox.core.NetworkIOException;
import com.dropbox.core.RetryException;
import com.dropbox.core.oauth.DbxOAuthException;
import com.dropbox.core.v2.auth.AuthError;
import com.dropbox.core.v2.common.PathRoot;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import n8.e;
import o8.a;
/* compiled from: DbxRawClientV2.java */
/* loaded from: classes2.dex */
public abstract class c {

    /* renamed from: d  reason: collision with root package name */
    private static final JsonFactory f52335d = new JsonFactory();

    /* renamed from: e  reason: collision with root package name */
    private static final Random f52336e = new Random();

    /* renamed from: a  reason: collision with root package name */
    private final e f52337a;

    /* renamed from: b  reason: collision with root package name */
    private final n8.d f52338b;

    /* renamed from: c  reason: collision with root package name */
    private final String f52339c;

    /* JADX INFO: Add missing generic type declarations: [ResT] */
    /* compiled from: DbxRawClientV2.java */
    /* loaded from: classes2.dex */
    class a<ResT> implements InterfaceC0700c<ResT> {

        /* renamed from: a  reason: collision with root package name */
        private String f52340a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f52341b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f52342c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f52343d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f52344e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ byte[] f52345f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ q8.c f52346g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ q8.c f52347h;

        a(boolean z10, List list, String str, String str2, byte[] bArr, q8.c cVar, q8.c cVar2) {
            this.f52341b = z10;
            this.f52342c = list;
            this.f52343d = str;
            this.f52344e = str2;
            this.f52345f = bArr;
            this.f52346g = cVar;
            this.f52347h = cVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public InterfaceC0700c<ResT> b(String str) {
            this.f52340a = str;
            return this;
        }

        @Override // s8.c.InterfaceC0700c
        public ResT execute() {
            if (!this.f52341b) {
                c.this.b(this.f52342c);
            }
            a.b y10 = com.dropbox.core.c.y(c.this.f52337a, "OfficialDropboxJavaSDKv2", this.f52343d, this.f52344e, this.f52345f, this.f52342c);
            try {
                int d10 = y10.d();
                if (d10 != 200) {
                    if (d10 != 409) {
                        throw com.dropbox.core.c.B(y10, this.f52340a);
                    }
                    throw DbxWrappedException.c(this.f52347h, y10, this.f52340a);
                }
                return (ResT) this.f52346g.b(y10.b());
            } catch (JsonProcessingException e10) {
                String q10 = com.dropbox.core.c.q(y10);
                throw new BadResponseException(q10, "Bad JSON: " + e10.getMessage(), e10);
            } catch (IOException e11) {
                throw new NetworkIOException(e11);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [ResT] */
    /* compiled from: DbxRawClientV2.java */
    /* loaded from: classes2.dex */
    class b<ResT> implements InterfaceC0700c<n8.c<ResT>> {

        /* renamed from: a  reason: collision with root package name */
        private String f52349a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f52350b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f52351c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f52352d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f52353e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ byte[] f52354f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ q8.c f52355g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ q8.c f52356h;

        b(boolean z10, List list, String str, String str2, byte[] bArr, q8.c cVar, q8.c cVar2) {
            this.f52350b = z10;
            this.f52351c = list;
            this.f52352d = str;
            this.f52353e = str2;
            this.f52354f = bArr;
            this.f52355g = cVar;
            this.f52356h = cVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public InterfaceC0700c<n8.c<ResT>> c(String str) {
            this.f52349a = str;
            return this;
        }

        @Override // s8.c.InterfaceC0700c
        /* renamed from: b */
        public n8.c<ResT> execute() {
            if (!this.f52350b) {
                c.this.b(this.f52351c);
            }
            a.b y10 = com.dropbox.core.c.y(c.this.f52337a, "OfficialDropboxJavaSDKv2", this.f52352d, this.f52353e, this.f52354f, this.f52351c);
            String q10 = com.dropbox.core.c.q(y10);
            String n10 = com.dropbox.core.c.n(y10);
            try {
                int d10 = y10.d();
                if (d10 != 200 && d10 != 206) {
                    if (d10 != 409) {
                        throw com.dropbox.core.c.B(y10, this.f52349a);
                    }
                    throw DbxWrappedException.c(this.f52356h, y10, this.f52349a);
                }
                List<String> list = y10.c().get("dropbox-api-result");
                if (list != null) {
                    if (list.size() != 0) {
                        String str = list.get(0);
                        if (str != null) {
                            return new n8.c<>(this.f52355g.c(str), y10.b(), n10);
                        }
                        throw new BadResponseException(q10, "Null Dropbox-API-Result header; " + y10.c());
                    }
                    throw new BadResponseException(q10, "No Dropbox-API-Result header; " + y10.c());
                }
                throw new BadResponseException(q10, "Missing Dropbox-API-Result header; " + y10.c());
            } catch (JsonProcessingException e10) {
                throw new BadResponseException(q10, "Bad JSON: " + e10.getMessage(), e10);
            } catch (IOException e11) {
                throw new NetworkIOException(e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DbxRawClientV2.java */
    /* renamed from: s8.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0700c<T> {
        T execute();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public c(e eVar, n8.d dVar, String str, PathRoot pathRoot) {
        if (eVar != null) {
            if (dVar != null) {
                this.f52337a = eVar;
                this.f52338b = dVar;
                this.f52339c = str;
                return;
            }
            throw new NullPointerException("host");
        }
        throw new NullPointerException("requestConfig");
    }

    private static <T> T e(int i10, InterfaceC0700c<T> interfaceC0700c) {
        if (i10 == 0) {
            return interfaceC0700c.execute();
        }
        int i11 = 0;
        while (true) {
            try {
                return interfaceC0700c.execute();
            } catch (RetryException e10) {
                if (i11 < i10) {
                    i11++;
                    o(e10.a());
                } else {
                    throw e10;
                }
            }
        }
    }

    private <T> T f(int i10, InterfaceC0700c<T> interfaceC0700c) {
        try {
            return (T) e(i10, interfaceC0700c);
        } catch (InvalidAccessTokenException e10) {
            if (e10.getMessage() != null) {
                if (AuthError.f15568g.equals(e10.a()) && c()) {
                    l();
                    return (T) e(i10, interfaceC0700c);
                }
                throw e10;
            }
            throw e10;
        }
    }

    private static <T> String j(q8.c<T> cVar, T t10) {
        StringWriter stringWriter = new StringWriter();
        try {
            JsonGenerator q10 = f52335d.q(stringWriter);
            q10.f(126);
            cVar.k(t10, q10);
            q10.flush();
            return stringWriter.toString();
        } catch (IOException e10) {
            throw r8.c.a("Impossible", e10);
        }
    }

    private void m() {
        if (k()) {
            try {
                l();
            } catch (DbxOAuthException e10) {
                if (!"invalid_grant".equals(e10.a().a())) {
                    throw e10;
                }
            }
        }
    }

    private static void o(long j10) {
        long nextInt = j10 + f52336e.nextInt(1000);
        if (nextInt <= 0) {
            return;
        }
        try {
            Thread.sleep(nextInt);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    private static <T> byte[] q(q8.c<T> cVar, T t10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            cVar.l(t10, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw r8.c.a("Impossible", e10);
        }
    }

    protected abstract void b(List<a.C0650a> list);

    abstract boolean c();

    public <ArgT, ResT, ErrT> n8.c<ResT> d(String str, String str2, ArgT argt, boolean z10, List<a.C0650a> list, q8.c<ArgT> cVar, q8.c<ResT> cVar2, q8.c<ErrT> cVar3) {
        ArrayList arrayList = new ArrayList(list);
        if (!z10) {
            m();
        }
        com.dropbox.core.c.e(arrayList, this.f52337a);
        com.dropbox.core.c.c(arrayList, null);
        arrayList.add(new a.C0650a("Dropbox-API-Arg", j(cVar, argt)));
        arrayList.add(new a.C0650a("Content-Type", ""));
        return (n8.c) f(this.f52337a.c(), new b(z10, arrayList, str, str2, new byte[0], cVar2, cVar3).c(this.f52339c));
    }

    public n8.d g() {
        return this.f52338b;
    }

    public e h() {
        return this.f52337a;
    }

    public String i() {
        return this.f52339c;
    }

    abstract boolean k();

    public abstract p8.c l();

    public <ArgT, ResT, ErrT> ResT n(String str, String str2, ArgT argt, boolean z10, q8.c<ArgT> cVar, q8.c<ResT> cVar2, q8.c<ErrT> cVar3) {
        byte[] q10 = q(cVar, argt);
        ArrayList arrayList = new ArrayList();
        if (!z10) {
            m();
        }
        if (!this.f52338b.j().equals(str)) {
            com.dropbox.core.c.e(arrayList, this.f52337a);
            com.dropbox.core.c.c(arrayList, null);
        }
        arrayList.add(new a.C0650a("Content-Type", "application/json; charset=utf-8"));
        return (ResT) f(this.f52337a.c(), new a(z10, arrayList, str, str2, q10, cVar2, cVar3).b(this.f52339c));
    }

    public <ArgT> a.c p(String str, String str2, ArgT argt, boolean z10, q8.c<ArgT> cVar) {
        String f10 = com.dropbox.core.c.f(str, str2);
        ArrayList arrayList = new ArrayList();
        if (!z10) {
            m();
            b(arrayList);
        }
        com.dropbox.core.c.e(arrayList, this.f52337a);
        com.dropbox.core.c.c(arrayList, null);
        arrayList.add(new a.C0650a("Content-Type", "application/octet-stream"));
        List<a.C0650a> d10 = com.dropbox.core.c.d(arrayList, this.f52337a, "OfficialDropboxJavaSDKv2");
        d10.add(new a.C0650a("Dropbox-API-Arg", j(cVar, argt)));
        try {
            return this.f52337a.b().b(f10, d10);
        } catch (IOException e10) {
            throw new NetworkIOException(e10);
        }
    }
}
