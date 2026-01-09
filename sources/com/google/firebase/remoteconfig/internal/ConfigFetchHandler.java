package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.o;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class ConfigFetchHandler {

    /* renamed from: j  reason: collision with root package name */
    public static final long f19701j = TimeUnit.HOURS.toSeconds(12);

    /* renamed from: k  reason: collision with root package name */
    static final int[] f19702k = {2, 4, 8, 16, 32, 64, 128, 256};

    /* renamed from: a  reason: collision with root package name */
    private final bd.e f19703a;

    /* renamed from: b  reason: collision with root package name */
    private final ad.b<bc.a> f19704b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f19705c;

    /* renamed from: d  reason: collision with root package name */
    private final Clock f19706d;

    /* renamed from: e  reason: collision with root package name */
    private final Random f19707e;

    /* renamed from: f  reason: collision with root package name */
    private final f f19708f;

    /* renamed from: g  reason: collision with root package name */
    private final ConfigFetchHttpClient f19709g;

    /* renamed from: h  reason: collision with root package name */
    private final o f19710h;

    /* renamed from: i  reason: collision with root package name */
    private final Map<String, String> f19711i;

    /* loaded from: classes2.dex */
    public enum FetchType {
        BASE("BASE"),
        REALTIME("REALTIME");
        
        private final String value;

        FetchType(String str) {
            this.value = str;
        }

        String getValue() {
            return this.value;
        }
    }

    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Date f19712a;

        /* renamed from: b  reason: collision with root package name */
        private final int f19713b;

        /* renamed from: c  reason: collision with root package name */
        private final g f19714c;

        /* renamed from: d  reason: collision with root package name */
        private final String f19715d;

        private a(Date date, int i10, g gVar, String str) {
            this.f19712a = date;
            this.f19713b = i10;
            this.f19714c = gVar;
            this.f19715d = str;
        }

        public static a a(Date date, g gVar) {
            return new a(date, 1, gVar, null);
        }

        public static a b(g gVar, String str) {
            return new a(gVar.g(), 0, gVar, str);
        }

        public static a c(Date date) {
            return new a(date, 2, null, null);
        }

        public g d() {
            return this.f19714c;
        }

        String e() {
            return this.f19715d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int f() {
            return this.f19713b;
        }
    }

    public ConfigFetchHandler(bd.e eVar, ad.b<bc.a> bVar, Executor executor, Clock clock, Random random, f fVar, ConfigFetchHttpClient configFetchHttpClient, o oVar, Map<String, String> map) {
        this.f19703a = eVar;
        this.f19704b = bVar;
        this.f19705c = executor;
        this.f19706d = clock;
        this.f19707e = random;
        this.f19708f = fVar;
        this.f19709g = configFetchHttpClient;
        this.f19710h = oVar;
        this.f19711i = map;
    }

    private o.a A(int i10, Date date) {
        if (t(i10)) {
            B(date);
        }
        return this.f19710h.a();
    }

    private void B(Date date) {
        int b10 = this.f19710h.a().b() + 1;
        this.f19710h.j(b10, new Date(date.getTime() + q(b10)));
    }

    private void C(Task<a> task, Date date) {
        if (task.isSuccessful()) {
            this.f19710h.p(date);
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            return;
        }
        if (exception instanceof FirebaseRemoteConfigFetchThrottledException) {
            this.f19710h.q();
        } else {
            this.f19710h.o();
        }
    }

    private boolean f(long j10, Date date) {
        Date d10 = this.f19710h.d();
        if (d10.equals(o.f19786e)) {
            return false;
        }
        return date.before(new Date(d10.getTime() + TimeUnit.SECONDS.toMillis(j10)));
    }

    private FirebaseRemoteConfigServerException g(FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) {
        String str;
        int a10 = firebaseRemoteConfigServerException.a();
        if (a10 != 401) {
            if (a10 != 403) {
                if (a10 != 429) {
                    if (a10 != 500) {
                        switch (a10) {
                            case 502:
                            case 503:
                            case PglCryptUtils.BASE64_FAILED /* 504 */:
                                str = "The server is unavailable. Please try again later.";
                                break;
                            default:
                                str = "The server returned an unexpected error.";
                                break;
                        }
                    } else {
                        str = "There was an internal server error.";
                    }
                } else {
                    throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
                }
            } else {
                str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
            }
        } else {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        }
        int a11 = firebaseRemoteConfigServerException.a();
        return new FirebaseRemoteConfigServerException(a11, "Fetch failed: " + str, firebaseRemoteConfigServerException);
    }

    private String h(long j10) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j10)));
    }

    private a k(String str, String str2, Date date, Map<String, String> map) {
        try {
            a fetch = this.f19709g.fetch(this.f19709g.d(), str, str2, s(), this.f19710h.c(), map, p(), date);
            if (fetch.d() != null) {
                this.f19710h.m(fetch.d().i());
            }
            if (fetch.e() != null) {
                this.f19710h.l(fetch.e());
            }
            this.f19710h.h();
            return fetch;
        } catch (FirebaseRemoteConfigServerException e10) {
            o.a A = A(e10.a(), date);
            if (z(A, e10.a())) {
                throw new FirebaseRemoteConfigFetchThrottledException(A.a().getTime());
            }
            throw g(e10);
        }
    }

    private Task<a> l(String str, String str2, Date date, Map<String, String> map) {
        try {
            a k10 = k(str, str2, date, map);
            if (k10.f() != 0) {
                return Tasks.forResult(k10);
            }
            return this.f19708f.k(k10.d()).onSuccessTask(this.f19705c, new l(k10));
        } catch (FirebaseRemoteConfigException e10) {
            return Tasks.forException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public Task<a> u(Task<g> task, long j10, Map<String, String> map) {
        Task continueWithTask;
        Date date = new Date(this.f19706d.currentTimeMillis());
        if (task.isSuccessful() && f(j10, date)) {
            return Tasks.forResult(a.c(date));
        }
        Date o10 = o(date);
        if (o10 != null) {
            continueWithTask = Tasks.forException(new FirebaseRemoteConfigFetchThrottledException(h(o10.getTime() - date.getTime()), o10.getTime()));
        } else {
            Task<String> id2 = this.f19703a.getId();
            Task<com.google.firebase.installations.f> a10 = this.f19703a.a(false);
            continueWithTask = Tasks.whenAllComplete(id2, a10).continueWithTask(this.f19705c, new j(this, id2, a10, date, map));
        }
        return continueWithTask.continueWithTask(this.f19705c, new k(this, date));
    }

    private Date o(Date date) {
        Date a10 = this.f19710h.a().a();
        if (date.before(a10)) {
            return a10;
        }
        return null;
    }

    private Long p() {
        bc.a aVar = this.f19704b.get();
        if (aVar == null) {
            return null;
        }
        return (Long) aVar.d(true).get("_fot");
    }

    private long q(int i10) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = f19702k;
        long millis = timeUnit.toMillis(iArr[Math.min(i10, iArr.length) - 1]);
        return (millis / 2) + this.f19707e.nextInt((int) millis);
    }

    private Map<String, String> s() {
        HashMap hashMap = new HashMap();
        bc.a aVar = this.f19704b.get();
        if (aVar == null) {
            return hashMap;
        }
        for (Map.Entry<String, Object> entry : aVar.d(false).entrySet()) {
            hashMap.put(entry.getKey(), entry.getValue().toString());
        }
        return hashMap;
    }

    private boolean t(int i10) {
        if (i10 != 429 && i10 != 502 && i10 != 503 && i10 != 504) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task w(Task task, Task task2, Date date, Map map, Task task3) {
        if (!task.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", task.getException()));
        }
        if (!task2.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", task2.getException()));
        }
        return l((String) task.getResult(), ((com.google.firebase.installations.f) task2.getResult()).b(), date, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task x(Date date, Task task) {
        C(task, date);
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task y(Map map, Task task) {
        return u(task, 0L, map);
    }

    private boolean z(o.a aVar, int i10) {
        if (aVar.b() > 1 || i10 == 429) {
            return true;
        }
        return false;
    }

    public Task<a> i() {
        return j(this.f19710h.f());
    }

    public Task<a> j(long j10) {
        HashMap hashMap = new HashMap(this.f19711i);
        hashMap.put("X-Firebase-RC-Fetch-Type", FetchType.BASE.getValue() + "/1");
        return this.f19708f.e().continueWithTask(this.f19705c, new i(this, j10, hashMap));
    }

    public Task<a> n(FetchType fetchType, int i10) {
        HashMap hashMap = new HashMap(this.f19711i);
        hashMap.put("X-Firebase-RC-Fetch-Type", fetchType.getValue() + "/" + i10);
        return this.f19708f.e().continueWithTask(this.f19705c, new h(this, hashMap));
    }

    public long r() {
        return this.f19710h.e();
    }
}
