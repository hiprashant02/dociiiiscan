package com.microsoft.services.msa;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.apache.http.client.HttpClient;
import org.apache.http.impl.client.DefaultHttpClient;
/* compiled from: LiveAuthClient.java */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: h  reason: collision with root package name */
    private static final com.microsoft.services.msa.d f40176h = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Context f40177a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40178b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f40179c;

    /* renamed from: d  reason: collision with root package name */
    private HttpClient f40180d;

    /* renamed from: e  reason: collision with root package name */
    private Set<String> f40181e;

    /* renamed from: f  reason: collision with root package name */
    private final com.microsoft.services.msa.h f40182f;

    /* renamed from: g  reason: collision with root package name */
    private final com.microsoft.services.msa.e f40183g;

    /* compiled from: LiveAuthClient.java */
    /* loaded from: classes4.dex */
    class b implements j {
        b() {
        }

        @Override // com.microsoft.services.msa.j
        public void a(LiveAuthException liveAuthException) {
            c.this.f40179c = false;
        }

        @Override // com.microsoft.services.msa.j
        public void b(k kVar) {
            c.this.f40179c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveAuthClient.java */
    /* renamed from: com.microsoft.services.msa.c$c  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class AsyncTaskC0451c extends AsyncTask<Void, Void, Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f40185a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.microsoft.services.msa.d f40186b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f40187c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Iterable f40188d;

        AsyncTaskC0451c(boolean z10, com.microsoft.services.msa.d dVar, Object obj, Iterable iterable) {
            this.f40185a = z10;
            this.f40186b = dVar;
            this.f40187c = obj;
            this.f40188d = iterable;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            if (!this.f40185a) {
                Log.i("LiveAuthClient", "Access token still valid, so using it.");
                this.f40186b.onAuthComplete(LiveStatus.CONNECTED, c.this.f40183g, this.f40187c);
                return null;
            } else if (c.this.n(this.f40188d).booleanValue()) {
                Log.i("LiveAuthClient", "Used refresh token to refresh access and refresh tokens.");
                this.f40186b.onAuthComplete(LiveStatus.CONNECTED, c.this.f40183g, this.f40187c);
                return null;
            } else {
                Log.i("LiveAuthClient", "All tokens expired, you need to call login() to initiate interactive logon");
                this.f40186b.onAuthComplete(LiveStatus.NOT_CONNECTED, c.this.g(), this.f40187c);
                return null;
            }
        }
    }

    /* compiled from: LiveAuthClient.java */
    /* loaded from: classes4.dex */
    private static class d extends f implements Runnable {

        /* renamed from: c  reason: collision with root package name */
        private final LiveStatus f40190c;

        /* renamed from: d  reason: collision with root package name */
        private final com.microsoft.services.msa.e f40191d;

        public d(com.microsoft.services.msa.d dVar, Object obj, LiveStatus liveStatus, com.microsoft.services.msa.e eVar) {
            super(dVar, obj);
            this.f40190c = liveStatus;
            this.f40191d = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f40193a.onAuthComplete(this.f40190c, this.f40191d, this.f40194b);
        }
    }

    /* compiled from: LiveAuthClient.java */
    /* loaded from: classes4.dex */
    private static class e extends f implements Runnable {

        /* renamed from: c  reason: collision with root package name */
        private final LiveAuthException f40192c;

        public e(com.microsoft.services.msa.d dVar, Object obj, LiveAuthException liveAuthException) {
            super(dVar, obj);
            this.f40192c = liveAuthException;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f40193a.onAuthError(this.f40192c, this.f40194b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveAuthClient.java */
    /* loaded from: classes4.dex */
    public static abstract class f {

        /* renamed from: a  reason: collision with root package name */
        protected final com.microsoft.services.msa.d f40193a;

        /* renamed from: b  reason: collision with root package name */
        protected final Object f40194b;

        public f(com.microsoft.services.msa.d dVar, Object obj) {
            this.f40193a = dVar;
            this.f40194b = obj;
        }
    }

    /* compiled from: LiveAuthClient.java */
    /* loaded from: classes4.dex */
    private class g extends f implements j, l {
        public g(com.microsoft.services.msa.d dVar, Object obj) {
            super(dVar, obj);
        }

        @Override // com.microsoft.services.msa.j
        public void a(LiveAuthException liveAuthException) {
            new e(this.f40193a, this.f40194b, liveAuthException).run();
        }

        @Override // com.microsoft.services.msa.j
        public void b(k kVar) {
            kVar.a(this);
        }

        @Override // com.microsoft.services.msa.l
        public void c(m mVar) {
            c.this.f40183g.e(mVar);
            new d(this.f40193a, this.f40194b, LiveStatus.CONNECTED, c.this.f40183g).run();
        }

        @Override // com.microsoft.services.msa.l
        public void d(com.microsoft.services.msa.i iVar) {
            new e(this.f40193a, this.f40194b, new LiveAuthException(iVar.c().toString().toLowerCase(Locale.US), iVar.d(), iVar.e())).run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveAuthClient.java */
    /* loaded from: classes4.dex */
    public class h implements j, l {
        private h() {
        }

        private boolean e(String str) {
            if (!TextUtils.isEmpty(str)) {
                SharedPreferences.Editor edit = c.this.f40177a.getSharedPreferences("com.microsoft.live", 0).edit();
                edit.putString("refresh_token", str);
                return edit.commit();
            }
            throw new AssertionError();
        }

        @Override // com.microsoft.services.msa.j
        public void b(k kVar) {
            kVar.a(this);
        }

        @Override // com.microsoft.services.msa.l
        public void c(m mVar) {
            String g10 = mVar.g();
            if (!TextUtils.isEmpty(g10)) {
                e(g10);
            }
        }

        @Override // com.microsoft.services.msa.l
        public void d(com.microsoft.services.msa.i iVar) {
            if (iVar.c() == OAuth$ErrorType.INVALID_GRANT) {
                c.this.e();
            }
        }

        /* synthetic */ h(c cVar, a aVar) {
            this();
        }

        @Override // com.microsoft.services.msa.j
        public void a(LiveAuthException liveAuthException) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveAuthClient.java */
    /* loaded from: classes4.dex */
    public static class i implements l {

        /* renamed from: a  reason: collision with root package name */
        private final com.microsoft.services.msa.e f40197a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f40198b;

        public i(com.microsoft.services.msa.e eVar) {
            if (eVar != null) {
                this.f40197a = eVar;
                this.f40198b = false;
                return;
            }
            throw new AssertionError();
        }

        public boolean a() {
            return this.f40198b;
        }

        @Override // com.microsoft.services.msa.l
        public void c(m mVar) {
            this.f40197a.e(mVar);
            this.f40198b = true;
        }

        @Override // com.microsoft.services.msa.l
        public void d(com.microsoft.services.msa.i iVar) {
            this.f40198b = false;
        }
    }

    public c(Context context, String str, Iterable<String> iterable, com.microsoft.services.msa.h hVar) {
        this.f40180d = new DefaultHttpClient();
        this.f40179c = false;
        this.f40183g = new com.microsoft.services.msa.e(this);
        com.microsoft.services.msa.f.a(context, "context");
        com.microsoft.services.msa.f.b(str, "clientId");
        this.f40177a = context.getApplicationContext();
        this.f40178b = str;
        if (hVar == null) {
            this.f40182f = com.microsoft.services.msa.g.a();
        } else {
            this.f40182f = hVar;
        }
        iterable = iterable == null ? Arrays.asList(new String[0]) : iterable;
        this.f40181e = new HashSet();
        for (String str2 : iterable) {
            this.f40181e.add(str2);
        }
        this.f40181e = Collections.unmodifiableSet(this.f40181e);
        String f10 = f();
        if (TextUtils.isEmpty(f10)) {
            return;
        }
        p pVar = new p(new n(this.f40180d, this.f40178b, f10, TextUtils.join(TokenAuthenticationScheme.SCHEME_DELIMITER, this.f40181e), this.f40182f));
        pVar.a(new h(this, null));
        pVar.execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        SharedPreferences.Editor edit = h().edit();
        edit.remove("refresh_token");
        return edit.commit();
    }

    private String f() {
        return h().getString("refresh_token", null);
    }

    private SharedPreferences h() {
        return this.f40177a.getSharedPreferences("com.microsoft.live", 0);
    }

    public com.microsoft.services.msa.e g() {
        return this.f40183g;
    }

    public void i(Activity activity, Iterable<String> iterable, Object obj, String str, com.microsoft.services.msa.d dVar) {
        com.microsoft.services.msa.f.a(activity, "activity");
        if (dVar == null) {
            dVar = f40176h;
        }
        if (!this.f40179c) {
            if (iterable == null && (iterable = this.f40181e) == null) {
                iterable = Arrays.asList(new String[0]);
            }
            if (k(iterable, obj, dVar).booleanValue()) {
                Log.i("LiveAuthClient", "Interactive login not required.");
                return;
            }
            AuthorizationRequest authorizationRequest = new AuthorizationRequest(activity, this.f40180d, this.f40178b, TextUtils.join(TokenAuthenticationScheme.SCHEME_DELIMITER, iterable), str, this.f40182f);
            authorizationRequest.g(new g(dVar, obj));
            authorizationRequest.g(new h(this, null));
            authorizationRequest.g(new b());
            this.f40179c = true;
            authorizationRequest.h();
            return;
        }
        throw new IllegalStateException("Another login operation is already in progress.");
    }

    public Boolean j(com.microsoft.services.msa.d dVar) {
        return k(null, null, dVar);
    }

    public Boolean k(Iterable<String> iterable, Object obj, com.microsoft.services.msa.d dVar) {
        boolean z10;
        if (!this.f40179c) {
            if (iterable == null && (iterable = this.f40181e) == null) {
                iterable = Arrays.asList(new String[0]);
            }
            Iterable<String> iterable2 = iterable;
            if (TextUtils.isEmpty(this.f40183g.c())) {
                this.f40183g.i(f());
            }
            if (!this.f40183g.d() && this.f40183g.a(iterable2)) {
                z10 = false;
            } else {
                z10 = true;
            }
            boolean isEmpty = TextUtils.isEmpty(this.f40183g.c());
            new AsyncTaskC0451c(z10, dVar, obj, iterable2).execute(new Void[0]);
            return Boolean.valueOf(!isEmpty);
        }
        throw new IllegalStateException("Another login operation is already in progress.");
    }

    public void l(com.microsoft.services.msa.d dVar) {
        m(null, dVar);
    }

    public void m(Object obj, com.microsoft.services.msa.d dVar) {
        if (dVar == null) {
            dVar = f40176h;
        }
        this.f40183g.f(null);
        this.f40183g.g(null);
        this.f40183g.i(null);
        this.f40183g.j(null);
        this.f40183g.k(null);
        e();
        CookieSyncManager createInstance = CookieSyncManager.createInstance(this.f40177a);
        CookieManager.getInstance().removeAllCookies(null);
        createInstance.sync();
        dVar.onAuthComplete(LiveStatus.UNKNOWN, null, obj);
    }

    Boolean n(Iterable<String> iterable) {
        String join = TextUtils.join(TokenAuthenticationScheme.SCHEME_DELIMITER, iterable);
        String c10 = this.f40183g.c();
        if (TextUtils.isEmpty(c10)) {
            Log.i("LiveAuthClient", "No refresh token available, sorry!");
            return Boolean.FALSE;
        }
        Log.i("LiveAuthClient", "Refresh token found, attempting to refresh access and refresh tokens.");
        try {
            k b10 = new n(this.f40180d, this.f40178b, c10, join, this.f40182f).b();
            i iVar = new i(this.f40183g);
            b10.a(iVar);
            b10.a(new h(this, null));
            return Boolean.valueOf(iVar.a());
        } catch (LiveAuthException unused) {
            return Boolean.FALSE;
        }
    }

    public c(Context context, String str, Iterable<String> iterable) {
        this(context, str, iterable, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveAuthClient.java */
    /* loaded from: classes4.dex */
    public static class a implements com.microsoft.services.msa.d {
        a() {
        }

        @Override // com.microsoft.services.msa.d
        public void onAuthError(LiveAuthException liveAuthException, Object obj) {
        }

        @Override // com.microsoft.services.msa.d
        public void onAuthComplete(LiveStatus liveStatus, com.microsoft.services.msa.e eVar, Object obj) {
        }
    }
}
