package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import b.a;
import java.util.ArrayList;
import java.util.List;
/* compiled from: CustomTabsClient.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final b.b f1956a;

    /* renamed from: b  reason: collision with root package name */
    private final ComponentName f1957b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f1958c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CustomTabsClient.java */
    /* loaded from: classes.dex */
    public class a extends a.AbstractBinderC0108a {

        /* renamed from: a  reason: collision with root package name */
        private Handler f1959a = new Handler(Looper.getMainLooper());

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ androidx.browser.customtabs.b f1960b;

        /* compiled from: CustomTabsClient.java */
        /* renamed from: androidx.browser.customtabs.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0026a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Bundle f1962a;

            RunnableC0026a(Bundle bundle) {
                this.f1962a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1960b.onUnminimized(this.f1962a);
            }
        }

        /* compiled from: CustomTabsClient.java */
        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f1964a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bundle f1965b;

            b(int i10, Bundle bundle) {
                this.f1964a = i10;
                this.f1965b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1960b.onNavigationEvent(this.f1964a, this.f1965b);
            }
        }

        /* compiled from: CustomTabsClient.java */
        /* renamed from: androidx.browser.customtabs.c$a$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0027c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f1967a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bundle f1968b;

            RunnableC0027c(String str, Bundle bundle) {
                this.f1967a = str;
                this.f1968b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1960b.extraCallback(this.f1967a, this.f1968b);
            }
        }

        /* compiled from: CustomTabsClient.java */
        /* loaded from: classes.dex */
        class d implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Bundle f1970a;

            d(Bundle bundle) {
                this.f1970a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1960b.onMessageChannelReady(this.f1970a);
            }
        }

        /* compiled from: CustomTabsClient.java */
        /* loaded from: classes.dex */
        class e implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f1972a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bundle f1973b;

            e(String str, Bundle bundle) {
                this.f1972a = str;
                this.f1973b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1960b.onPostMessage(this.f1972a, this.f1973b);
            }
        }

        /* compiled from: CustomTabsClient.java */
        /* loaded from: classes.dex */
        class f implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f1975a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Uri f1976b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ boolean f1977c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ Bundle f1978d;

            f(int i10, Uri uri, boolean z10, Bundle bundle) {
                this.f1975a = i10;
                this.f1976b = uri;
                this.f1977c = z10;
                this.f1978d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1960b.onRelationshipValidationResult(this.f1975a, this.f1976b, this.f1977c, this.f1978d);
            }
        }

        /* compiled from: CustomTabsClient.java */
        /* loaded from: classes.dex */
        class g implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f1980a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f1981b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Bundle f1982c;

            g(int i10, int i11, Bundle bundle) {
                this.f1980a = i10;
                this.f1981b = i11;
                this.f1982c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1960b.onActivityResized(this.f1980a, this.f1981b, this.f1982c);
            }
        }

        /* compiled from: CustomTabsClient.java */
        /* loaded from: classes.dex */
        class h implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Bundle f1984a;

            h(Bundle bundle) {
                this.f1984a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1960b.onWarmupCompleted(this.f1984a);
            }
        }

        /* compiled from: CustomTabsClient.java */
        /* loaded from: classes.dex */
        class i implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f1986a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f1987b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ int f1988c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ int f1989d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ int f1990e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ Bundle f1991f;

            i(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
                this.f1986a = i10;
                this.f1987b = i11;
                this.f1988c = i12;
                this.f1989d = i13;
                this.f1990e = i14;
                this.f1991f = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1960b.onActivityLayout(this.f1986a, this.f1987b, this.f1988c, this.f1989d, this.f1990e, this.f1991f);
            }
        }

        /* compiled from: CustomTabsClient.java */
        /* loaded from: classes.dex */
        class j implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Bundle f1993a;

            j(Bundle bundle) {
                this.f1993a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1960b.onMinimized(this.f1993a);
            }
        }

        a(androidx.browser.customtabs.b bVar) {
            this.f1960b = bVar;
        }

        @Override // b.a
        public void C(Bundle bundle) {
            if (this.f1960b == null) {
                return;
            }
            this.f1959a.post(new j(bundle));
        }

        @Override // b.a
        public void E(Bundle bundle) {
            if (this.f1960b == null) {
                return;
            }
            this.f1959a.post(new RunnableC0026a(bundle));
        }

        @Override // b.a
        public void I(int i10, int i11, Bundle bundle) {
            if (this.f1960b == null) {
                return;
            }
            this.f1959a.post(new g(i10, i11, bundle));
        }

        @Override // b.a
        public void L(int i10, Bundle bundle) {
            if (this.f1960b == null) {
                return;
            }
            this.f1959a.post(new b(i10, bundle));
        }

        @Override // b.a
        public void M(String str, Bundle bundle) {
            if (this.f1960b == null) {
                return;
            }
            this.f1959a.post(new e(str, bundle));
        }

        @Override // b.a
        public void N(Bundle bundle) {
            if (this.f1960b == null) {
                return;
            }
            this.f1959a.post(new d(bundle));
        }

        @Override // b.a
        public void P(int i10, Uri uri, boolean z10, Bundle bundle) {
            if (this.f1960b == null) {
                return;
            }
            this.f1959a.post(new f(i10, uri, z10, bundle));
        }

        @Override // b.a
        public void h(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
            if (this.f1960b == null) {
                return;
            }
            this.f1959a.post(new i(i10, i11, i12, i13, i14, bundle));
        }

        @Override // b.a
        public Bundle l(String str, Bundle bundle) {
            androidx.browser.customtabs.b bVar = this.f1960b;
            if (bVar == null) {
                return null;
            }
            return bVar.extraCallbackWithResult(str, bundle);
        }

        @Override // b.a
        public void p(String str, Bundle bundle) {
            if (this.f1960b == null) {
                return;
            }
            this.f1959a.post(new RunnableC0027c(str, bundle));
        }

        @Override // b.a
        public void r(Bundle bundle) {
            if (this.f1960b == null) {
                return;
            }
            this.f1959a.post(new h(bundle));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b.b bVar, ComponentName componentName, Context context) {
        this.f1956a = bVar;
        this.f1957b = componentName;
        this.f1958c = context;
    }

    public static boolean a(Context context, String str, e eVar) {
        eVar.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, eVar, 33);
    }

    private a.AbstractBinderC0108a b(b bVar) {
        return new a(bVar);
    }

    public static String c(Context context, List<String> list) {
        return d(context, list, false);
    }

    public static String d(Context context, List<String> list, boolean z10) {
        ArrayList arrayList;
        ResolveInfo resolveActivity;
        PackageManager packageManager = context.getPackageManager();
        if (list == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = list;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z10 && (resolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
            return null;
        }
        return null;
    }

    private i f(b bVar, PendingIntent pendingIntent) {
        boolean D;
        a.AbstractBinderC0108a b10 = b(bVar);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                D = this.f1956a.q(b10, bundle);
            } else {
                D = this.f1956a.D(b10);
            }
            if (!D) {
                return null;
            }
            return new i(this.f1956a, b10, this.f1957b, pendingIntent);
        } catch (RemoteException unused) {
            return null;
        }
    }

    public i e(b bVar) {
        return f(bVar, null);
    }

    public boolean g(long j10) {
        try {
            return this.f1956a.A(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
