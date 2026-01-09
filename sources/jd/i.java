package jd;

import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
/* compiled from: FirebaseRemoteConfigSettings.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private final long f47124a;

    /* renamed from: b  reason: collision with root package name */
    private final long f47125b;

    /* compiled from: FirebaseRemoteConfigSettings.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private long f47126a = 60;

        /* renamed from: b  reason: collision with root package name */
        private long f47127b = ConfigFetchHandler.f19701j;

        public i c() {
            return new i(this);
        }

        public b d(long j10) {
            if (j10 >= 0) {
                this.f47127b = j10;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j10 + " is an invalid argument");
        }
    }

    public long a() {
        return this.f47124a;
    }

    public long b() {
        return this.f47125b;
    }

    private i(b bVar) {
        this.f47124a = bVar.f47126a;
        this.f47125b = bVar.f47127b;
    }
}
