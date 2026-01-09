package bc;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;
import java.util.Map;
/* compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
/* loaded from: classes2.dex */
public interface a {

    /* compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
    @KeepForSdk
    /* renamed from: bc.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0115a {
    }

    /* compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
    @KeepForSdk
    /* loaded from: classes2.dex */
    public interface b {
        @KeepForSdk
        void onMessageTriggered(int i10, Bundle bundle);
    }

    /* compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
    @KeepForSdk
    /* loaded from: classes2.dex */
    public static class c {
        @KeepForSdk

        /* renamed from: a  reason: collision with root package name */
        public String f7628a;
        @KeepForSdk

        /* renamed from: b  reason: collision with root package name */
        public String f7629b;
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public Object f7630c;
        @KeepForSdk

        /* renamed from: d  reason: collision with root package name */
        public String f7631d;
        @KeepForSdk

        /* renamed from: e  reason: collision with root package name */
        public long f7632e;
        @KeepForSdk

        /* renamed from: f  reason: collision with root package name */
        public String f7633f;
        @KeepForSdk

        /* renamed from: g  reason: collision with root package name */
        public Bundle f7634g;
        @KeepForSdk

        /* renamed from: h  reason: collision with root package name */
        public String f7635h;
        @KeepForSdk

        /* renamed from: i  reason: collision with root package name */
        public Bundle f7636i;
        @KeepForSdk

        /* renamed from: j  reason: collision with root package name */
        public long f7637j;
        @KeepForSdk

        /* renamed from: k  reason: collision with root package name */
        public String f7638k;
        @KeepForSdk

        /* renamed from: l  reason: collision with root package name */
        public Bundle f7639l;
        @KeepForSdk

        /* renamed from: m  reason: collision with root package name */
        public long f7640m;
        @KeepForSdk

        /* renamed from: n  reason: collision with root package name */
        public boolean f7641n;
        @KeepForSdk

        /* renamed from: o  reason: collision with root package name */
        public long f7642o;
    }

    @KeepForSdk
    InterfaceC0115a a(String str, b bVar);

    @KeepForSdk
    void b(String str, String str2, Bundle bundle);

    @KeepForSdk
    void c(String str, String str2, Object obj);

    @KeepForSdk
    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    @KeepForSdk
    Map<String, Object> d(boolean z10);

    @KeepForSdk
    void e(c cVar);

    @KeepForSdk
    int f(String str);

    @KeepForSdk
    List<c> g(String str, String str2);
}
