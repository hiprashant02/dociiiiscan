package androidx.core.app;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import c.a;
import com.ironsource.b9;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: NotificationManagerCompat.java */
/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: d  reason: collision with root package name */
    private static String f4457d;

    /* renamed from: g  reason: collision with root package name */
    private static c f4460g;

    /* renamed from: a  reason: collision with root package name */
    private final Context f4461a;

    /* renamed from: b  reason: collision with root package name */
    private final NotificationManager f4462b;

    /* renamed from: c  reason: collision with root package name */
    private static final Object f4456c = new Object();

    /* renamed from: e  reason: collision with root package name */
    private static Set<String> f4458e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    private static final Object f4459f = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* loaded from: classes.dex */
    public static class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final String f4463a;

        /* renamed from: b  reason: collision with root package name */
        final int f4464b;

        /* renamed from: c  reason: collision with root package name */
        final String f4465c;

        /* renamed from: d  reason: collision with root package name */
        final Notification f4466d;

        a(String str, int i10, String str2, Notification notification) {
            this.f4463a = str;
            this.f4464b = i10;
            this.f4465c = str2;
            this.f4466d = notification;
        }

        @Override // androidx.core.app.h0.d
        public void a(c.a aVar) {
            aVar.O(this.f4463a, this.f4464b, this.f4465c, this.f4466d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f4463a + ", id:" + this.f4464b + ", tag:" + this.f4465c + b9.i.f23668e;
        }
    }

    /* compiled from: NotificationManagerCompat.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        final ComponentName f4467a;

        /* renamed from: b  reason: collision with root package name */
        final IBinder f4468b;

        b(ComponentName componentName, IBinder iBinder) {
            this.f4467a = componentName;
            this.f4468b = iBinder;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* loaded from: classes.dex */
    public static class c implements Handler.Callback, ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        private final Context f4469a;

        /* renamed from: b  reason: collision with root package name */
        private final HandlerThread f4470b;

        /* renamed from: c  reason: collision with root package name */
        private final Handler f4471c;

        /* renamed from: d  reason: collision with root package name */
        private final Map<ComponentName, a> f4472d = new HashMap();

        /* renamed from: e  reason: collision with root package name */
        private Set<String> f4473e = new HashSet();

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: NotificationManagerCompat.java */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            final ComponentName f4474a;

            /* renamed from: c  reason: collision with root package name */
            c.a f4476c;

            /* renamed from: b  reason: collision with root package name */
            boolean f4475b = false;

            /* renamed from: d  reason: collision with root package name */
            ArrayDeque<d> f4477d = new ArrayDeque<>();

            /* renamed from: e  reason: collision with root package name */
            int f4478e = 0;

            a(ComponentName componentName) {
                this.f4474a = componentName;
            }
        }

        c(Context context) {
            this.f4469a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f4470b = handlerThread;
            handlerThread.start();
            this.f4471c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f4475b) {
                return true;
            }
            boolean bindService = this.f4469a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f4474a), this, 33);
            aVar.f4475b = bindService;
            if (bindService) {
                aVar.f4478e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f4474a);
                this.f4469a.unbindService(this);
            }
            return aVar.f4475b;
        }

        private void b(a aVar) {
            if (aVar.f4475b) {
                this.f4469a.unbindService(this);
                aVar.f4475b = false;
            }
            aVar.f4476c = null;
        }

        private void c(d dVar) {
            j();
            for (a aVar : this.f4472d.values()) {
                aVar.f4477d.add(dVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = this.f4472d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f4472d.get(componentName);
            if (aVar != null) {
                aVar.f4476c = a.AbstractBinderC0121a.T(iBinder);
                aVar.f4478e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = this.f4472d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f4474a + ", " + aVar.f4477d.size() + " queued tasks");
            }
            if (aVar.f4477d.isEmpty()) {
                return;
            }
            if (a(aVar) && aVar.f4476c != null) {
                while (true) {
                    d peek = aVar.f4477d.peek();
                    if (peek == null) {
                        break;
                    }
                    try {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Sending task " + peek);
                        }
                        peek.a(aVar.f4476c);
                        aVar.f4477d.remove();
                    } catch (DeadObjectException unused) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Remote service has died: " + aVar.f4474a);
                        }
                    } catch (RemoteException e10) {
                        Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f4474a, e10);
                    }
                }
                if (!aVar.f4477d.isEmpty()) {
                    i(aVar);
                    return;
                }
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f4471c.hasMessages(3, aVar.f4474a)) {
                return;
            }
            int i10 = aVar.f4478e + 1;
            aVar.f4478e = i10;
            if (i10 > 6) {
                Log.w("NotifManCompat", "Giving up on delivering " + aVar.f4477d.size() + " tasks to " + aVar.f4474a + " after " + aVar.f4478e + " retries");
                aVar.f4477d.clear();
                return;
            }
            int i11 = (1 << (i10 - 1)) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i11 + " ms");
            }
            this.f4471c.sendMessageDelayed(this.f4471c.obtainMessage(3, aVar.f4474a), i11);
        }

        private void j() {
            Set<String> e10 = h0.e(this.f4469a);
            if (e10.equals(this.f4473e)) {
                return;
            }
            this.f4473e = e10;
            List<ResolveInfo> queryIntentServices = this.f4469a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (e10.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f4472d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f4472d.put(componentName2, new a(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, a>> it2 = this.f4472d.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<ComponentName, a> next = it2.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + next.getKey());
                    }
                    b(next.getValue());
                    it2.remove();
                }
            }
        }

        public void h(d dVar) {
            this.f4471c.obtainMessage(0, dVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            return false;
                        }
                        d((ComponentName) message.obj);
                        return true;
                    }
                    f((ComponentName) message.obj);
                    return true;
                }
                b bVar = (b) message.obj;
                e(bVar.f4467a, bVar.f4468b);
                return true;
            }
            c((d) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f4471c.obtainMessage(1, new b(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f4471c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* loaded from: classes.dex */
    public interface d {
        void a(c.a aVar);
    }

    private h0(Context context) {
        this.f4461a = context;
        this.f4462b = (NotificationManager) context.getSystemService("notification");
    }

    public static h0 d(Context context) {
        return new h0(context);
    }

    public static Set<String> e(Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f4456c) {
            if (string != null) {
                if (!string.equals(f4457d)) {
                    String[] split = string.split(":", -1);
                    HashSet hashSet = new HashSet(split.length);
                    for (String str : split) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                        if (unflattenFromString != null) {
                            hashSet.add(unflattenFromString.getPackageName());
                        }
                    }
                    f4458e = hashSet;
                    f4457d = string;
                }
            }
            set = f4458e;
        }
        return set;
    }

    private void h(d dVar) {
        synchronized (f4459f) {
            if (f4460g == null) {
                f4460g = new c(this.f4461a.getApplicationContext());
            }
            f4460g.h(dVar);
        }
    }

    private static boolean i(Notification notification) {
        Bundle a10 = l.a(notification);
        if (a10 != null && a10.getBoolean("android.support.useSideChannel")) {
            return true;
        }
        return false;
    }

    public boolean a() {
        return this.f4462b.areNotificationsEnabled();
    }

    public void b(int i10) {
        c(null, i10);
    }

    public void c(String str, int i10) {
        this.f4462b.cancel(str, i10);
    }

    public void f(int i10, Notification notification) {
        g(null, i10, notification);
    }

    public void g(String str, int i10, Notification notification) {
        if (i(notification)) {
            h(new a(this.f4461a.getPackageName(), i10, str, notification));
            this.f4462b.cancel(str, i10);
            return;
        }
        this.f4462b.notify(str, i10, notification);
    }
}
