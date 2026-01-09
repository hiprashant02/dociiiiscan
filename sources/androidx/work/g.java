package androidx.work;

import android.app.Notification;
/* compiled from: ForegroundInfo.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final int f7029a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7030b;

    /* renamed from: c  reason: collision with root package name */
    private final Notification f7031c;

    public g(int i10, Notification notification) {
        this(i10, notification, 0);
    }

    public int a() {
        return this.f7030b;
    }

    public Notification b() {
        return this.f7031c;
    }

    public int c() {
        return this.f7029a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f7029a != gVar.f7029a || this.f7030b != gVar.f7030b) {
            return false;
        }
        return this.f7031c.equals(gVar.f7031c);
    }

    public int hashCode() {
        return (((this.f7029a * 31) + this.f7030b) * 31) + this.f7031c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f7029a + ", mForegroundServiceType=" + this.f7030b + ", mNotification=" + this.f7031c + '}';
    }

    public g(int i10, Notification notification, int i11) {
        this.f7029a = i10;
        this.f7031c = notification;
        this.f7030b = i11;
    }
}
