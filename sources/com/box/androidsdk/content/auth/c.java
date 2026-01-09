package com.box.androidsdk.content.auth;

import android.content.Context;
import android.content.Intent;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.auth.b;
import com.box.androidsdk.content.g;
import com.box.androidsdk.content.models.BoxEntity;
import com.box.androidsdk.content.models.BoxJsonObject;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.models.BoxUser;
import com.box.androidsdk.content.requests.q;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: BoxAuthentication.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: e  reason: collision with root package name */
    private static final c f9347e = new c();

    /* renamed from: f  reason: collision with root package name */
    private static final ThreadPoolExecutor f9348f = w2.g.b(1, 1, 3600, TimeUnit.SECONDS);

    /* renamed from: g  reason: collision with root package name */
    private static final String f9349g = c.class.getName();

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f9350h = {"type", "id", "name", "login", BoxUser.FIELD_SPACE_AMOUNT, BoxUser.FIELD_SPACE_USED, BoxUser.FIELD_MAX_UPLOAD_SIZE, "status", "enterprise", "created_at"};

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, h> f9352b;

    /* renamed from: a  reason: collision with root package name */
    private ConcurrentLinkedQueue<WeakReference<e>> f9351a = new ConcurrentLinkedQueue<>();

    /* renamed from: c  reason: collision with root package name */
    private final ConcurrentHashMap<String, FutureTask> f9353c = new ConcurrentHashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private f f9354d = new f();

    /* compiled from: BoxAuthentication.java */
    /* loaded from: classes.dex */
    class a implements Callable<h> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f9355a;

        a(h hVar) {
            this.f9355a = hVar;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public h call() {
            return this.f9355a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BoxAuthentication.java */
    /* loaded from: classes.dex */
    public class b implements Callable<h> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BoxSession f9357a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f9358b;

        b(BoxSession boxSession, String str) {
            this.f9357a = boxSession;
            this.f9358b = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public h call() {
            b.C0154b c10 = new com.box.androidsdk.content.auth.b(this.f9357a).c(this.f9358b, this.f9357a.getClientId(), this.f9357a.getClientSecret());
            h hVar = new h();
            h.c(hVar, this.f9357a.getAuthInfo());
            h send = c10.send();
            hVar.h(send.a());
            hVar.m(send.g());
            hVar.k(send.d());
            hVar.l(Long.valueOf(System.currentTimeMillis()));
            hVar.n((BoxUser) new com.box.androidsdk.content.d(new BoxSession(this.f9357a.getApplicationContext(), hVar, (g) null)).c().a(c.f9350h).send());
            c.o().w(hVar, this.f9357a.getApplicationContext());
            return hVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BoxAuthentication.java */
    /* renamed from: com.box.androidsdk.content.auth.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0155c implements g.b<BoxUser> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f9360a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f9361b;

        C0155c(h hVar, Context context) {
            this.f9360a = hVar;
            this.f9361b = context;
        }

        @Override // com.box.androidsdk.content.g.b
        public void a(q<BoxUser> qVar) {
            if (qVar.c()) {
                this.f9360a.n(qVar.b());
                c.o().w(this.f9360a, this.f9361b);
                return;
            }
            c.o().x(this.f9360a, qVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BoxAuthentication.java */
    /* loaded from: classes.dex */
    public class d implements Callable<h> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BoxSession f9363a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f9364b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f9365c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f9366d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f9367e;

        d(BoxSession boxSession, h hVar, String str, String str2, boolean z10) {
            this.f9363a = boxSession;
            this.f9364b = hVar;
            this.f9365c = str;
            this.f9366d = str2;
            this.f9367e = z10;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public h call() {
            String str;
            String str2;
            String str3;
            this.f9363a.getRefreshProvider();
            c.c(c.this);
            if (this.f9364b.g() != null) {
                str = this.f9364b.g();
            } else {
                str = "";
            }
            if (this.f9363a.getClientId() != null) {
                str2 = this.f9363a.getClientId();
            } else {
                str2 = com.box.androidsdk.content.f.f9376c;
            }
            if (this.f9363a.getClientSecret() != null) {
                str3 = this.f9363a.getClientSecret();
            } else {
                str3 = com.box.androidsdk.content.f.f9377d;
            }
            if (!w2.g.f(str2) && !w2.g.f(str3)) {
                try {
                    h send = new com.box.androidsdk.content.auth.b(this.f9363a).f(str, str2, str3).send();
                    if (send != null) {
                        send.l(Long.valueOf(System.currentTimeMillis()));
                    }
                    h.c(this.f9363a.getAuthInfo(), send);
                    if (!this.f9367e) {
                        this.f9363a.getRefreshProvider();
                        c.c(c.this);
                    } else {
                        this.f9364b.n((BoxUser) new com.box.androidsdk.content.d(this.f9363a).c().a(c.f9350h).send());
                    }
                    c.this.m(this.f9363a.getApplicationContext()).put(this.f9364b.getUser().getId(), send);
                    c.this.n().c(c.this.f9352b, this.f9363a.getApplicationContext());
                    Iterator it2 = c.this.f9351a.iterator();
                    while (it2.hasNext()) {
                        e eVar = (e) ((WeakReference) it2.next()).get();
                        if (eVar != null) {
                            eVar.onRefreshed(send);
                        }
                    }
                    if (!this.f9363a.getUserId().equals(this.f9364b.getUser().getId())) {
                        this.f9363a.onAuthFailure(this.f9364b, new BoxException("Session User Id has changed!"));
                    }
                    c.this.f9353c.remove(this.f9365c);
                    return this.f9364b;
                } catch (BoxException e10) {
                    c.this.f9353c.remove(this.f9365c);
                    throw c.this.t(this.f9363a, e10, this.f9364b, this.f9366d);
                }
            }
            throw c.this.t(this.f9363a, new BoxException("client id or secret not specified", 400, "{\"error\": \"bad_request\",\n  \"error_description\": \"client id or secret not specified\"}", null), this.f9364b, this.f9366d);
        }
    }

    /* compiled from: BoxAuthentication.java */
    /* loaded from: classes.dex */
    public interface e {
        void onAuthCreated(h hVar);

        void onAuthFailure(h hVar, Exception exc);

        void onLoggedOut(h hVar, Exception exc);

        void onRefreshed(h hVar);
    }

    /* compiled from: BoxAuthentication.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private static final String f9369a = f.class.getCanonicalName() + "_SharedPref";

        /* renamed from: b  reason: collision with root package name */
        private static final String f9370b = f.class.getCanonicalName() + "_authInfoMap";

        /* renamed from: c  reason: collision with root package name */
        private static final String f9371c = f.class.getCanonicalName() + "_lastAuthUserId";

        protected String a(Context context) {
            return context.getSharedPreferences(f9369a, 0).getString(f9371c, null);
        }

        protected ConcurrentHashMap<String, h> b(Context context) {
            h hVar;
            ConcurrentHashMap<String, h> concurrentHashMap = new ConcurrentHashMap<>();
            String string = context.getSharedPreferences(f9369a, 0).getString(f9370b, "");
            if (string.length() > 0) {
                BoxEntity boxEntity = new BoxEntity();
                boxEntity.createFromJson(string);
                for (String str : boxEntity.getPropertiesKeySet()) {
                    com.eclipsesource.json.g propertyValue = boxEntity.getPropertyValue(str);
                    if (propertyValue.m()) {
                        hVar = new h();
                        hVar.createFromJson(propertyValue.h());
                    } else if (propertyValue.l()) {
                        hVar = new h();
                        hVar.createFromJson(propertyValue.g());
                    } else {
                        hVar = null;
                    }
                    concurrentHashMap.put(str, hVar);
                }
            }
            return concurrentHashMap;
        }

        protected void c(Map<String, h> map, Context context) {
            com.eclipsesource.json.d dVar = new com.eclipsesource.json.d();
            for (Map.Entry<String, h> entry : map.entrySet()) {
                dVar.x(entry.getKey(), entry.getValue().toJsonObject());
            }
            context.getSharedPreferences(f9369a, 0).edit().putString(f9370b, new BoxEntity(dVar).toJson()).commit();
        }

        protected void d(String str, Context context) {
            if (w2.g.g(str)) {
                context.getSharedPreferences(f9369a, 0).edit().remove(f9371c).commit();
            } else {
                context.getSharedPreferences(f9369a, 0).edit().putString(f9371c, str).commit();
            }
        }
    }

    /* compiled from: BoxAuthentication.java */
    /* loaded from: classes.dex */
    public interface g {
    }

    /* compiled from: BoxAuthentication.java */
    /* loaded from: classes.dex */
    public static class h extends BoxJsonObject {

        /* compiled from: BoxAuthentication.java */
        /* loaded from: classes.dex */
        public static class a extends h {
            a(h hVar) {
                super.createFromJson(hVar.toJsonObject());
            }

            @Override // com.box.androidsdk.content.auth.c.h
            public /* bridge */ /* synthetic */ Object clone() {
                return super.clone();
            }

            @Override // com.box.androidsdk.content.models.BoxJsonObject
            public void createFromJson(com.eclipsesource.json.d dVar) {
            }

            @Override // com.box.androidsdk.content.auth.c.h
            public void h(String str) {
                w2.b.c("trying to modify ImmutableBoxAuthenticationInfo", new RuntimeException());
            }

            @Override // com.box.androidsdk.content.auth.c.h
            public void i(String str) {
                w2.b.c("trying to modify ImmutableBoxAuthenticationInfo", new RuntimeException());
            }

            @Override // com.box.androidsdk.content.auth.c.h
            public void j(String str) {
                w2.b.c("trying to modify ImmutableBoxAuthenticationInfo", new RuntimeException());
            }

            @Override // com.box.androidsdk.content.auth.c.h
            public void k(Long l10) {
                w2.b.c("trying to modify ImmutableBoxAuthenticationInfo", new RuntimeException());
            }

            @Override // com.box.androidsdk.content.auth.c.h
            public void l(Long l10) {
                w2.b.c("trying to modify ImmutableBoxAuthenticationInfo", new RuntimeException());
            }

            @Override // com.box.androidsdk.content.auth.c.h
            public void m(String str) {
                w2.b.c("trying to modify ImmutableBoxAuthenticationInfo", new RuntimeException());
            }

            @Override // com.box.androidsdk.content.auth.c.h
            public void n(BoxUser boxUser) {
                w2.b.c("trying to modify ImmutableBoxAuthenticationInfo", new RuntimeException());
            }

            @Override // com.box.androidsdk.content.auth.c.h
            public void p() {
                w2.b.c("trying to modify ImmutableBoxAuthenticationInfo", new RuntimeException());
            }

            @Override // com.box.androidsdk.content.models.BoxJsonObject
            public void createFromJson(String str) {
            }
        }

        public static void c(h hVar, h hVar2) {
            hVar.createFromJson(hVar2.toJsonObject());
        }

        public static h o(h hVar) {
            if (hVar == null) {
                return null;
            }
            return new a(hVar);
        }

        public String a() {
            return getPropertyAsString("access_token");
        }

        @Override // 
        /* renamed from: b */
        public h clone() {
            h hVar = new h();
            c(hVar, this);
            return hVar;
        }

        public Long d() {
            return getPropertyAsLong("expires_in");
        }

        @Deprecated
        public String e() {
            return getPropertyAsString("base_domain");
        }

        public Long f() {
            return getPropertyAsLong("refresh_time");
        }

        public String g() {
            return getPropertyAsString("refresh_token");
        }

        public BoxUser getUser() {
            return (BoxUser) getPropertyAsJsonObject(BoxEntity.getBoxJsonObjectCreator(), BoxUser.TYPE);
        }

        public void h(String str) {
            set("access_token", str);
        }

        @Deprecated
        public void i(String str) {
            set("base_domain", str);
        }

        public void j(String str) {
            set("client_id", str);
        }

        public void k(Long l10) {
            set("expires_in", l10);
        }

        public void l(Long l10) {
            set("refresh_time", l10);
        }

        public void m(String str) {
            set("refresh_token", str);
        }

        public void n(BoxUser boxUser) {
            set(BoxUser.TYPE, boxUser);
        }

        public void p() {
            remove(BoxUser.TYPE);
            remove("client_id");
            remove("access_token");
            remove("refresh_token");
        }
    }

    private c() {
    }

    private synchronized void A(BoxSession boxSession) {
        boolean z10;
        Context applicationContext = boxSession.getApplicationContext();
        if (u(applicationContext) && boxSession.isEnabledBoxAppAuthentication()) {
            z10 = true;
        } else {
            z10 = false;
        }
        Intent j10 = OAuthActivity.j(applicationContext, boxSession, z10);
        j10.addFlags(268435456);
        applicationContext.startActivity(j10);
    }

    static /* synthetic */ g c(c cVar) {
        cVar.getClass();
        return null;
    }

    private FutureTask<h> i(BoxSession boxSession, String str) {
        return new FutureTask<>(new b(boxSession, str));
    }

    private FutureTask<h> j(BoxSession boxSession, h hVar) {
        boolean z10;
        String userId;
        String userId2;
        if (hVar.getUser() == null && boxSession.getUser() == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        if (w2.g.f(boxSession.getUserId()) && z11) {
            userId = hVar.a();
        } else {
            userId = boxSession.getUserId();
        }
        if (hVar.getUser() != null) {
            userId2 = hVar.getUser().getId();
        } else {
            userId2 = boxSession.getUserId();
        }
        FutureTask<h> futureTask = new FutureTask<>(new d(boxSession, hVar, userId, userId2, z11));
        this.f9353c.put(userId, futureTask);
        f9348f.execute(futureTask);
        return futureTask;
    }

    private com.box.androidsdk.content.g<BoxUser> k(Context context, h hVar) {
        com.box.androidsdk.content.g task = new com.box.androidsdk.content.d(new BoxSession(context, hVar.a(), (g) null)).c().a(f9350h).toTask();
        task.addOnCompletedListener(new C0155c(hVar, context));
        f9348f.execute(task);
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ConcurrentHashMap<String, h> m(Context context) {
        if (this.f9352b == null) {
            this.f9352b = this.f9354d.b(context);
        }
        return this.f9352b;
    }

    public static c o() {
        return f9347e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BoxException.RefreshFailure t(BoxSession boxSession, BoxException boxException, h hVar, String str) {
        BoxException.RefreshFailure refreshFailure = new BoxException.RefreshFailure(boxException);
        if (refreshFailure.g() || refreshFailure.c() == BoxException.ErrorType.TERMS_OF_SERVICE_REQUIRED) {
            if (str != null && str.equals(n().a(boxSession.getApplicationContext()))) {
                n().d(null, boxSession.getApplicationContext());
            }
            m(boxSession.getApplicationContext()).remove(str);
            n().c(this.f9352b, boxSession.getApplicationContext());
        }
        o().x(hVar, refreshFailure);
        return refreshFailure;
    }

    public static boolean u(Context context) {
        if (context.getPackageManager().queryIntentActivities(new Intent("com.box.android.action.AUTHENTICATE_VIA_BOX_APP"), 65600).size() > 0) {
            return true;
        }
        return false;
    }

    public synchronized void B(BoxSession boxSession) {
        A(boxSession);
    }

    public synchronized void g(e eVar) {
        if (q().contains(eVar)) {
            return;
        }
        this.f9351a.add(new WeakReference<>(eVar));
    }

    public synchronized FutureTask<h> h(BoxSession boxSession, String str) {
        FutureTask<h> i10;
        i10 = i(boxSession, str);
        f9348f.submit(i10);
        return i10;
    }

    public h l(String str, Context context) {
        if (str == null) {
            return null;
        }
        return m(context).get(str);
    }

    public f n() {
        return this.f9354d;
    }

    public String p(Context context) {
        return this.f9354d.a(context);
    }

    public Set<e> q() {
        LinkedHashSet<e> linkedHashSet = new LinkedHashSet();
        Iterator<WeakReference<e>> it2 = this.f9351a.iterator();
        while (it2.hasNext()) {
            e eVar = it2.next().get();
            if (eVar != null) {
                linkedHashSet.add(eVar);
            }
        }
        if (this.f9351a.size() > linkedHashSet.size()) {
            this.f9351a = new ConcurrentLinkedQueue<>();
            for (e eVar2 : linkedHashSet) {
                this.f9351a.add(new WeakReference<>(eVar2));
            }
        }
        return linkedHashSet;
    }

    public g r() {
        return null;
    }

    public Map<String, h> s(Context context) {
        return m(context);
    }

    public synchronized void v(BoxSession boxSession) {
        BoxUser user = boxSession.getUser();
        if (user == null) {
            return;
        }
        boxSession.clearCache();
        Context applicationContext = boxSession.getApplicationContext();
        String id2 = user.getId();
        m(boxSession.getApplicationContext());
        h hVar = this.f9352b.get(id2);
        try {
            new com.box.androidsdk.content.auth.b(boxSession).g(hVar.g(), boxSession.getClientId(), boxSession.getClientSecret()).send();
            e = null;
        } catch (Exception e10) {
            e = e10;
            w2.b.b(f9349g, "logout", e);
        }
        this.f9352b.remove(id2);
        if (this.f9354d.a(applicationContext) != null) {
            this.f9354d.d(null, applicationContext);
        }
        this.f9354d.c(this.f9352b, applicationContext);
        y(hVar, e);
        hVar.p();
    }

    public void w(h hVar, Context context) {
        h o10 = h.o(hVar);
        if (!w2.g.f(o10.a()) && (o10.getUser() == null || w2.g.f(o10.getUser().getId()))) {
            k(context, o10);
            return;
        }
        m(context).put(o10.getUser().getId(), o10.clone());
        this.f9354d.d(o10.getUser().getId(), context);
        this.f9354d.c(this.f9352b, context);
        for (e eVar : q()) {
            eVar.onAuthCreated(o10);
        }
    }

    public void x(h hVar, Exception exc) {
        Object valueOf;
        String str = "failure:";
        if (n() != null) {
            str = "failure:auth storage :" + n().toString();
        }
        h o10 = h.o(hVar);
        if (o10 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            if (o10.getUser() == null) {
                valueOf = "null user";
            } else if (o10.getUser().getId() == null) {
                valueOf = "null user id";
            } else {
                valueOf = Integer.valueOf(o10.getUser().getId().length());
            }
            sb2.append(valueOf);
            str = sb2.toString();
        }
        w2.b.f("BoxAuthfail", str, exc);
        for (e eVar : q()) {
            eVar.onAuthFailure(o10, exc);
        }
    }

    public void y(h hVar, Exception exc) {
        h o10 = h.o(hVar);
        for (e eVar : q()) {
            eVar.onLoggedOut(o10, exc);
        }
    }

    public synchronized FutureTask<h> z(BoxSession boxSession) {
        BoxUser user = boxSession.getUser();
        if (user == null) {
            return j(boxSession, boxSession.getAuthInfo());
        }
        m(boxSession.getApplicationContext());
        h hVar = this.f9352b.get(user.getId());
        if (hVar == null) {
            this.f9352b.put(user.getId(), boxSession.getAuthInfo());
            hVar = this.f9352b.get(user.getId());
        }
        if (boxSession.getAuthInfo().a() != null && (boxSession.getAuthInfo().a().equals(hVar.a()) || hVar.f() == null || System.currentTimeMillis() - hVar.f().longValue() >= 15000)) {
            FutureTask<h> futureTask = this.f9353c.get(user.getId());
            if (futureTask != null && !futureTask.isCancelled() && !futureTask.isDone()) {
                return futureTask;
            }
            return j(boxSession, hVar);
        }
        h.c(boxSession.getAuthInfo(), hVar);
        FutureTask<h> futureTask2 = new FutureTask<>(new a(hVar));
        f9348f.execute(futureTask2);
        return futureTask2;
    }
}
