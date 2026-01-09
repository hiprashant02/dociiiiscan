package com.ironsource.environment;

import android.app.Activity;
import android.content.Context;
import com.ironsource.j;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public class ContextProvider {

    /* renamed from: d  reason: collision with root package name */
    private static volatile ContextProvider f24176d;

    /* renamed from: a  reason: collision with root package name */
    private Activity f24177a;

    /* renamed from: b  reason: collision with root package name */
    private Context f24178b;

    /* renamed from: c  reason: collision with root package name */
    private ConcurrentHashMap<String, a> f24179c = new ConcurrentHashMap<>();

    /* loaded from: classes4.dex */
    public interface a {
        void onPause(Activity activity);

        void onResume(Activity activity);
    }

    private ContextProvider() {
    }

    public static ContextProvider getInstance() {
        if (f24176d == null) {
            synchronized (ContextProvider.class) {
                if (f24176d == null) {
                    f24176d = new ContextProvider();
                }
            }
        }
        return f24176d;
    }

    public Context getApplicationContext() {
        Activity activity;
        Context context = this.f24178b;
        if (context == null && (activity = this.f24177a) != null) {
            return activity.getApplicationContext();
        }
        return context;
    }

    public Activity getCurrentActiveActivity() {
        Activity activity = this.f24177a;
        if (activity != null) {
            return activity;
        }
        return j.f24866a.b();
    }

    public void onPause(Activity activity) {
        if (activity != null) {
            for (a aVar : this.f24179c.values()) {
                aVar.onPause(activity);
            }
        }
    }

    public void onResume(Activity activity) {
        if (activity != null) {
            this.f24177a = activity;
            for (a aVar : this.f24179c.values()) {
                aVar.onResume(this.f24177a);
            }
        }
    }

    public void registerLifeCycleListener(a aVar) {
        this.f24179c.put(aVar.getClass().getSimpleName(), aVar);
    }

    public void updateActivity(Activity activity) {
        if (activity != null) {
            this.f24177a = activity;
        }
    }

    public void updateAppContext(Context context) {
        if (context != null) {
            this.f24178b = context;
        }
    }
}
