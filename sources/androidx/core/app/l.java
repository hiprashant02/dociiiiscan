package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.R$dimen;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public class l {

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Bundle f4493a;

        /* renamed from: b  reason: collision with root package name */
        private IconCompat f4494b;

        /* renamed from: c  reason: collision with root package name */
        private final b1[] f4495c;

        /* renamed from: d  reason: collision with root package name */
        private final b1[] f4496d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f4497e;

        /* renamed from: f  reason: collision with root package name */
        boolean f4498f;

        /* renamed from: g  reason: collision with root package name */
        private final int f4499g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f4500h;
        @Deprecated

        /* renamed from: i  reason: collision with root package name */
        public int f4501i;

        /* renamed from: j  reason: collision with root package name */
        public CharSequence f4502j;

        /* renamed from: k  reason: collision with root package name */
        public PendingIntent f4503k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f4504l;

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.j(null, "", i10) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f4503k;
        }

        public boolean b() {
            return this.f4497e;
        }

        public Bundle c() {
            return this.f4493a;
        }

        public IconCompat d() {
            int i10;
            if (this.f4494b == null && (i10 = this.f4501i) != 0) {
                this.f4494b = IconCompat.j(null, "", i10);
            }
            return this.f4494b;
        }

        public b1[] e() {
            return this.f4495c;
        }

        public int f() {
            return this.f4499g;
        }

        public boolean g() {
            return this.f4498f;
        }

        public CharSequence h() {
            return this.f4502j;
        }

        public boolean i() {
            return this.f4504l;
        }

        public boolean j() {
            return this.f4500h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, b1[] b1VarArr, b1[] b1VarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f4498f = true;
            this.f4494b = iconCompat;
            if (iconCompat != null && iconCompat.o() == 2) {
                this.f4501i = iconCompat.l();
            }
            this.f4502j = e.d(charSequence);
            this.f4503k = pendingIntent;
            this.f4493a = bundle == null ? new Bundle() : bundle;
            this.f4495c = b1VarArr;
            this.f4496d = b1VarArr2;
            this.f4497e = z10;
            this.f4499g = i10;
            this.f4498f = z11;
            this.f4500h = z12;
            this.f4504l = z13;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static class b extends f {

        /* renamed from: e  reason: collision with root package name */
        private IconCompat f4505e;

        /* renamed from: f  reason: collision with root package name */
        private IconCompat f4506f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f4507g;

        /* renamed from: h  reason: collision with root package name */
        private CharSequence f4508h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f4509i;

        /* compiled from: NotificationCompat.java */
        /* loaded from: classes.dex */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                bigPictureStyle.bigLargeIcon(bitmap);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setSummaryText(charSequence);
            }
        }

        /* compiled from: NotificationCompat.java */
        /* renamed from: androidx.core.app.l$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0047b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* compiled from: NotificationCompat.java */
        /* loaded from: classes.dex */
        private static class c {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        @Override // androidx.core.app.l.f
        public void b(k kVar) {
            Context context;
            int i10 = Build.VERSION.SDK_INT;
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(kVar.a()).setBigContentTitle(this.f4538b);
            IconCompat iconCompat = this.f4505e;
            Context context2 = null;
            if (iconCompat != null) {
                if (i10 >= 31) {
                    if (kVar instanceof f0) {
                        context = ((f0) kVar).f();
                    } else {
                        context = null;
                    }
                    c.a(bigContentTitle, this.f4505e.u(context));
                } else if (iconCompat.o() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f4505e.k());
                }
            }
            if (this.f4507g) {
                if (this.f4506f == null) {
                    a.a(bigContentTitle, null);
                } else {
                    if (kVar instanceof f0) {
                        context2 = ((f0) kVar).f();
                    }
                    C0047b.a(bigContentTitle, this.f4506f.u(context2));
                }
            }
            if (this.f4540d) {
                a.b(bigContentTitle, this.f4539c);
            }
            if (i10 >= 31) {
                c.c(bigContentTitle, this.f4509i);
                c.b(bigContentTitle, this.f4508h);
            }
        }

        @Override // androidx.core.app.l.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            IconCompat g10;
            if (bitmap == null) {
                g10 = null;
            } else {
                g10 = IconCompat.g(bitmap);
            }
            this.f4506f = g10;
            this.f4507g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            IconCompat g10;
            if (bitmap == null) {
                g10 = null;
            } else {
                g10 = IconCompat.g(bitmap);
            }
            this.f4505e = g10;
            return this;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static class c extends f {

        /* renamed from: e  reason: collision with root package name */
        private CharSequence f4510e;

        @Override // androidx.core.app.l.f
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.l.f
        public void b(k kVar) {
            Notification.BigTextStyle bigText = new Notification.BigTextStyle(kVar.a()).setBigContentTitle(this.f4538b).bigText(this.f4510e);
            if (this.f4540d) {
                bigText.setSummaryText(this.f4539c);
            }
        }

        @Override // androidx.core.app.l.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f4510e = e.d(charSequence);
            return this;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static abstract class f {

        /* renamed from: a  reason: collision with root package name */
        protected e f4537a;

        /* renamed from: b  reason: collision with root package name */
        CharSequence f4538b;

        /* renamed from: c  reason: collision with root package name */
        CharSequence f4539c;

        /* renamed from: d  reason: collision with root package name */
        boolean f4540d = false;

        public void a(Bundle bundle) {
            if (this.f4540d) {
                bundle.putCharSequence("android.summaryText", this.f4539c);
            }
            CharSequence charSequence = this.f4538b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String c10 = c();
            if (c10 != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c10);
            }
        }

        public abstract void b(k kVar);

        protected abstract String c();

        public RemoteViews d(k kVar) {
            return null;
        }

        public RemoteViews e(k kVar) {
            return null;
        }

        public RemoteViews f(k kVar) {
            return null;
        }

        public void g(e eVar) {
            if (this.f4537a != eVar) {
                this.f4537a = eVar;
                if (eVar != null) {
                    eVar.y(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static class e {
        boolean A;
        boolean B;
        String C;
        Bundle D;
        int E;
        int F;
        Notification G;
        RemoteViews H;
        RemoteViews I;
        RemoteViews J;
        String K;
        int L;
        String M;
        androidx.core.content.h N;
        long O;
        int P;
        int Q;
        boolean R;
        Notification S;
        boolean T;
        Icon U;
        @Deprecated
        public ArrayList<String> V;

        /* renamed from: a  reason: collision with root package name */
        public Context f4511a;

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<a> f4512b;

        /* renamed from: c  reason: collision with root package name */
        public ArrayList<k0> f4513c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<a> f4514d;

        /* renamed from: e  reason: collision with root package name */
        CharSequence f4515e;

        /* renamed from: f  reason: collision with root package name */
        CharSequence f4516f;

        /* renamed from: g  reason: collision with root package name */
        PendingIntent f4517g;

        /* renamed from: h  reason: collision with root package name */
        PendingIntent f4518h;

        /* renamed from: i  reason: collision with root package name */
        RemoteViews f4519i;

        /* renamed from: j  reason: collision with root package name */
        Bitmap f4520j;

        /* renamed from: k  reason: collision with root package name */
        CharSequence f4521k;

        /* renamed from: l  reason: collision with root package name */
        int f4522l;

        /* renamed from: m  reason: collision with root package name */
        int f4523m;

        /* renamed from: n  reason: collision with root package name */
        boolean f4524n;

        /* renamed from: o  reason: collision with root package name */
        boolean f4525o;

        /* renamed from: p  reason: collision with root package name */
        f f4526p;

        /* renamed from: q  reason: collision with root package name */
        CharSequence f4527q;

        /* renamed from: r  reason: collision with root package name */
        CharSequence f4528r;

        /* renamed from: s  reason: collision with root package name */
        CharSequence[] f4529s;

        /* renamed from: t  reason: collision with root package name */
        int f4530t;

        /* renamed from: u  reason: collision with root package name */
        int f4531u;

        /* renamed from: v  reason: collision with root package name */
        boolean f4532v;

        /* renamed from: w  reason: collision with root package name */
        String f4533w;

        /* renamed from: x  reason: collision with root package name */
        boolean f4534x;

        /* renamed from: y  reason: collision with root package name */
        String f4535y;

        /* renamed from: z  reason: collision with root package name */
        boolean f4536z;

        public e(Context context, String str) {
            this.f4512b = new ArrayList<>();
            this.f4513c = new ArrayList<>();
            this.f4514d = new ArrayList<>();
            this.f4524n = true;
            this.f4536z = false;
            this.E = 0;
            this.F = 0;
            this.L = 0;
            this.P = 0;
            this.Q = 0;
            Notification notification = new Notification();
            this.S = notification;
            this.f4511a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.S.audioStreamType = -1;
            this.f4523m = 0;
            this.V = new ArrayList<>();
            this.R = true;
        }

        protected static CharSequence d(CharSequence charSequence) {
            if (charSequence == null) {
                return charSequence;
            }
            if (charSequence.length() > 5120) {
                return charSequence.subSequence(0, 5120);
            }
            return charSequence;
        }

        private Bitmap e(Bitmap bitmap) {
            if (bitmap != null && Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f4511a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                    return bitmap;
                }
                double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
            }
            return bitmap;
        }

        private void n(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.S;
                notification.flags = i10 | notification.flags;
                return;
            }
            Notification notification2 = this.S;
            notification2.flags = (~i10) & notification2.flags;
        }

        public e A(long[] jArr) {
            this.S.vibrate = jArr;
            return this;
        }

        public e B(int i10) {
            this.F = i10;
            return this;
        }

        public e C(long j10) {
            this.S.when = j10;
            return this;
        }

        public e a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f4512b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new f0(this).c();
        }

        public Bundle c() {
            if (this.D == null) {
                this.D = new Bundle();
            }
            return this.D;
        }

        public e f(boolean z10) {
            n(16, z10);
            return this;
        }

        public e g(String str) {
            this.K = str;
            return this;
        }

        public e h(int i10) {
            this.E = i10;
            return this;
        }

        public e i(PendingIntent pendingIntent) {
            this.f4517g = pendingIntent;
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f4516f = d(charSequence);
            return this;
        }

        public e k(CharSequence charSequence) {
            this.f4515e = d(charSequence);
            return this;
        }

        public e l(int i10) {
            Notification notification = this.S;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e m(PendingIntent pendingIntent) {
            this.S.deleteIntent = pendingIntent;
            return this;
        }

        public e o(Bitmap bitmap) {
            this.f4520j = e(bitmap);
            return this;
        }

        public e p(int i10, int i11, int i12) {
            int i13;
            Notification notification = this.S;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            if (i11 != 0 && i12 != 0) {
                i13 = 1;
            } else {
                i13 = 0;
            }
            notification.flags = i13 | (notification.flags & (-2));
            return this;
        }

        public e q(boolean z10) {
            this.f4536z = z10;
            return this;
        }

        public e r(int i10) {
            this.f4522l = i10;
            return this;
        }

        public e s(boolean z10) {
            n(2, z10);
            return this;
        }

        public e t(int i10) {
            this.f4523m = i10;
            return this;
        }

        public e u(int i10, int i11, boolean z10) {
            this.f4530t = i10;
            this.f4531u = i11;
            this.f4532v = z10;
            return this;
        }

        public e v(boolean z10) {
            this.f4524n = z10;
            return this;
        }

        public e w(int i10) {
            this.S.icon = i10;
            return this;
        }

        public e x(Uri uri) {
            Notification notification = this.S;
            notification.sound = uri;
            notification.audioStreamType = -1;
            notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            return this;
        }

        public e y(f fVar) {
            if (this.f4526p != fVar) {
                this.f4526p = fVar;
                if (fVar != null) {
                    fVar.g(this);
                }
            }
            return this;
        }

        public e z(CharSequence charSequence) {
            this.S.tickerText = d(charSequence);
            return this;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }
    }
}
