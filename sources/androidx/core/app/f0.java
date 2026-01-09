package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.l;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NotificationCompatBuilder.java */
/* loaded from: classes.dex */
public class f0 implements k {

    /* renamed from: a  reason: collision with root package name */
    private final Context f4443a;

    /* renamed from: b  reason: collision with root package name */
    private final Notification.Builder f4444b;

    /* renamed from: c  reason: collision with root package name */
    private final l.e f4445c;

    /* renamed from: d  reason: collision with root package name */
    private RemoteViews f4446d;

    /* renamed from: e  reason: collision with root package name */
    private RemoteViews f4447e;

    /* renamed from: f  reason: collision with root package name */
    private final List<Bundle> f4448f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final Bundle f4449g = new Bundle();

    /* renamed from: h  reason: collision with root package name */
    private int f4450h;

    /* renamed from: i  reason: collision with root package name */
    private RemoteViews f4451i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(l.e eVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        List<String> list;
        int i10;
        Notification.Builder badgeIconType;
        Notification.Builder settingsText;
        Notification.Builder shortcutId;
        Notification.Builder timeoutAfter;
        this.f4445c = eVar;
        this.f4443a = eVar.f4511a;
        if (Build.VERSION.SDK_INT >= 26) {
            s.a();
            this.f4444b = r.a(eVar.f4511a, eVar.K);
        } else {
            this.f4444b = new Notification.Builder(eVar.f4511a);
        }
        Notification notification = eVar.S;
        Notification.Builder lights = this.f4444b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f4519i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        if ((notification.flags & 2) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z10);
        if ((notification.flags & 8) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z11);
        if ((notification.flags & 16) != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        Notification.Builder deleteIntent = onlyAlertOnce.setAutoCancel(z12).setDefaults(notification.defaults).setContentTitle(eVar.f4515e).setContentText(eVar.f4516f).setContentInfo(eVar.f4521k).setContentIntent(eVar.f4517g).setDeleteIntent(notification.deleteIntent);
        PendingIntent pendingIntent = eVar.f4518h;
        if ((notification.flags & 128) != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        deleteIntent.setFullScreenIntent(pendingIntent, z13).setLargeIcon(eVar.f4520j).setNumber(eVar.f4522l).setProgress(eVar.f4530t, eVar.f4531u, eVar.f4532v);
        this.f4444b.setSubText(eVar.f4527q).setUsesChronometer(eVar.f4525o).setPriority(eVar.f4523m);
        Iterator<l.a> it2 = eVar.f4512b.iterator();
        while (it2.hasNext()) {
            b(it2.next());
        }
        Bundle bundle = eVar.D;
        if (bundle != null) {
            this.f4449g.putAll(bundle);
        }
        int i11 = Build.VERSION.SDK_INT;
        this.f4446d = eVar.H;
        this.f4447e = eVar.I;
        this.f4444b.setShowWhen(eVar.f4524n);
        this.f4444b.setLocalOnly(eVar.f4536z).setGroup(eVar.f4533w).setGroupSummary(eVar.f4534x).setSortKey(eVar.f4535y);
        this.f4450h = eVar.P;
        this.f4444b.setCategory(eVar.C).setColor(eVar.E).setVisibility(eVar.F).setPublicVersion(eVar.G).setSound(notification.sound, notification.audioAttributes);
        if (i11 < 28) {
            list = e(g(eVar.f4513c), eVar.V);
        } else {
            list = eVar.V;
        }
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                this.f4444b.addPerson(str);
            }
        }
        this.f4451i = eVar.J;
        if (eVar.f4514d.size() > 0) {
            Bundle bundle2 = eVar.c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i12 = 0; i12 < eVar.f4514d.size(); i12++) {
                bundle4.putBundle(Integer.toString(i12), g0.a(eVar.f4514d.get(i12)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f4449g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i13 = Build.VERSION.SDK_INT;
        Icon icon = eVar.U;
        if (icon != null) {
            this.f4444b.setSmallIcon(icon);
        }
        this.f4444b.setExtras(eVar.D).setRemoteInputHistory(eVar.f4529s);
        RemoteViews remoteViews = eVar.H;
        if (remoteViews != null) {
            this.f4444b.setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = eVar.I;
        if (remoteViews2 != null) {
            this.f4444b.setCustomBigContentView(remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.J;
        if (remoteViews3 != null) {
            this.f4444b.setCustomHeadsUpContentView(remoteViews3);
        }
        if (i13 >= 26) {
            badgeIconType = this.f4444b.setBadgeIconType(eVar.L);
            settingsText = badgeIconType.setSettingsText(eVar.f4528r);
            shortcutId = settingsText.setShortcutId(eVar.M);
            timeoutAfter = shortcutId.setTimeoutAfter(eVar.O);
            timeoutAfter.setGroupAlertBehavior(eVar.P);
            if (eVar.B) {
                this.f4444b.setColorized(eVar.A);
            }
            if (!TextUtils.isEmpty(eVar.K)) {
                this.f4444b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i13 >= 28) {
            Iterator<k0> it3 = eVar.f4513c.iterator();
            while (it3.hasNext()) {
                this.f4444b.addPerson(it3.next().h());
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 29) {
            this.f4444b.setAllowSystemGeneratedContextualActions(eVar.R);
            this.f4444b.setBubbleMetadata(l.d.a(null));
            androidx.core.content.h hVar = eVar.N;
            if (hVar != null) {
                this.f4444b.setLocusId(hVar.c());
            }
        }
        if (i14 >= 31 && (i10 = eVar.Q) != 0) {
            this.f4444b.setForegroundServiceBehavior(i10);
        }
        if (eVar.T) {
            if (this.f4445c.f4534x) {
                this.f4450h = 2;
            } else {
                this.f4450h = 1;
            }
            this.f4444b.setVibrate(null);
            this.f4444b.setSound(null);
            int i15 = notification.defaults & (-2) & (-3);
            notification.defaults = i15;
            this.f4444b.setDefaults(i15);
            if (i14 >= 26) {
                if (TextUtils.isEmpty(this.f4445c.f4533w)) {
                    this.f4444b.setGroup("silent");
                }
                this.f4444b.setGroupAlertBehavior(this.f4450h);
            }
        }
    }

    private void b(l.a aVar) {
        Icon icon;
        Bundle bundle;
        IconCompat d10 = aVar.d();
        if (d10 != null) {
            icon = d10.t();
        } else {
            icon = null;
        }
        Notification.Action.Builder builder = new Notification.Action.Builder(icon, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : b1.b(aVar.e())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        if (aVar.c() != null) {
            bundle = new Bundle(aVar.c());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i10 = Build.VERSION.SDK_INT;
        builder.setAllowGeneratedReplies(aVar.b());
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i10 >= 28) {
            builder.setSemanticAction(aVar.f());
        }
        if (i10 >= 29) {
            builder.setContextual(aVar.j());
        }
        if (i10 >= 31) {
            builder.setAuthenticationRequired(aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        builder.addExtras(bundle);
        this.f4444b.addAction(builder.build());
    }

    private static List<String> e(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        androidx.collection.b bVar = new androidx.collection.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List<String> g(List<k0> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (k0 k0Var : list) {
            arrayList.add(k0Var.g());
        }
        return arrayList;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults = notification.defaults & (-2) & (-3);
    }

    @Override // androidx.core.app.k
    public Notification.Builder a() {
        return this.f4444b;
    }

    public Notification c() {
        RemoteViews remoteViews;
        Bundle a10;
        RemoteViews f10;
        RemoteViews d10;
        l.f fVar = this.f4445c.f4526p;
        if (fVar != null) {
            fVar.b(this);
        }
        if (fVar != null) {
            remoteViews = fVar.e(this);
        } else {
            remoteViews = null;
        }
        Notification d11 = d();
        if (remoteViews != null) {
            d11.contentView = remoteViews;
        } else {
            RemoteViews remoteViews2 = this.f4445c.H;
            if (remoteViews2 != null) {
                d11.contentView = remoteViews2;
            }
        }
        if (fVar != null && (d10 = fVar.d(this)) != null) {
            d11.bigContentView = d10;
        }
        if (fVar != null && (f10 = this.f4445c.f4526p.f(this)) != null) {
            d11.headsUpContentView = f10;
        }
        if (fVar != null && (a10 = l.a(d11)) != null) {
            fVar.a(a10);
        }
        return d11;
    }

    protected Notification d() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f4444b.build();
        }
        Notification build = this.f4444b.build();
        if (this.f4450h != 0) {
            if (build.getGroup() != null && (build.flags & 512) != 0 && this.f4450h == 2) {
                h(build);
            }
            if (build.getGroup() != null && (build.flags & 512) == 0 && this.f4450h == 1) {
                h(build);
            }
        }
        return build;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context f() {
        return this.f4443a;
    }
}
