package pb;

import android.app.PendingIntent;
import java.util.Map;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f50178a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50179b;

    /* renamed from: c  reason: collision with root package name */
    private final int f50180c;

    /* renamed from: d  reason: collision with root package name */
    private final int f50181d;

    /* renamed from: e  reason: collision with root package name */
    private final Integer f50182e;

    /* renamed from: f  reason: collision with root package name */
    private final int f50183f;

    /* renamed from: g  reason: collision with root package name */
    private final long f50184g;

    /* renamed from: h  reason: collision with root package name */
    private final long f50185h;

    /* renamed from: i  reason: collision with root package name */
    private final long f50186i;

    /* renamed from: j  reason: collision with root package name */
    private final long f50187j;

    /* renamed from: k  reason: collision with root package name */
    private final PendingIntent f50188k;

    /* renamed from: l  reason: collision with root package name */
    private final PendingIntent f50189l;

    /* renamed from: m  reason: collision with root package name */
    private final PendingIntent f50190m;

    /* renamed from: n  reason: collision with root package name */
    private final PendingIntent f50191n;

    /* renamed from: o  reason: collision with root package name */
    private final Map f50192o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f50193p = false;

    private a(String str, int i10, int i11, int i12, Integer num, int i13, long j10, long j11, long j12, long j13, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        this.f50178a = str;
        this.f50179b = i10;
        this.f50180c = i11;
        this.f50181d = i12;
        this.f50182e = num;
        this.f50183f = i13;
        this.f50184g = j10;
        this.f50185h = j11;
        this.f50186i = j12;
        this.f50187j = j13;
        this.f50188k = pendingIntent;
        this.f50189l = pendingIntent2;
        this.f50190m = pendingIntent3;
        this.f50191n = pendingIntent4;
        this.f50192o = map;
    }

    public static a f(String str, int i10, int i11, int i12, Integer num, int i13, long j10, long j11, long j12, long j13, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        return new a(str, i10, i11, i12, num, i13, j10, j11, j12, j13, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    private final boolean i(d dVar) {
        if (dVar.a() && this.f50186i <= this.f50187j) {
            return true;
        }
        return false;
    }

    public int a() {
        return this.f50179b;
    }

    public boolean b(int i10) {
        if (e(d.c(i10)) != null) {
            return true;
        }
        return false;
    }

    public boolean c(d dVar) {
        if (e(dVar) != null) {
            return true;
        }
        return false;
    }

    public int d() {
        return this.f50180c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final PendingIntent e(d dVar) {
        if (dVar.b() == 0) {
            PendingIntent pendingIntent = this.f50189l;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (!i(dVar)) {
                return null;
            }
            return this.f50191n;
        }
        if (dVar.b() == 1) {
            PendingIntent pendingIntent2 = this.f50188k;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (i(dVar)) {
                return this.f50190m;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g() {
        this.f50193p = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean h() {
        return this.f50193p;
    }
}
