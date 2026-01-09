package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.j0;
import java.lang.reflect.Constructor;
import java.util.List;
/* compiled from: SavedStateViewModelFactory.kt */
/* loaded from: classes.dex */
public final class f0 extends j0.d implements j0.b {

    /* renamed from: b  reason: collision with root package name */
    private Application f5726b;

    /* renamed from: c  reason: collision with root package name */
    private final j0.b f5727c;

    /* renamed from: d  reason: collision with root package name */
    private Bundle f5728d;

    /* renamed from: e  reason: collision with root package name */
    private Lifecycle f5729e;

    /* renamed from: f  reason: collision with root package name */
    private t1.b f5730f;

    public f0(Application application, t1.d owner, Bundle bundle) {
        j0.a aVar;
        kotlin.jvm.internal.r.g(owner, "owner");
        this.f5730f = owner.getSavedStateRegistry();
        this.f5729e = owner.getLifecycle();
        this.f5728d = bundle;
        this.f5726b = application;
        if (application != null) {
            aVar = j0.a.f5747f.b(application);
        } else {
            aVar = new j0.a();
        }
        this.f5727c = aVar;
    }

    @Override // androidx.lifecycle.j0.b
    public <T extends i0> T a(Class<T> modelClass, i1.a extras) {
        List list;
        Constructor c10;
        List list2;
        kotlin.jvm.internal.r.g(modelClass, "modelClass");
        kotlin.jvm.internal.r.g(extras, "extras");
        String str = (String) extras.a(j0.c.f5756d);
        if (str != null) {
            if (extras.a(c0.f5716a) != null && extras.a(c0.f5717b) != null) {
                Application application = (Application) extras.a(j0.a.f5749h);
                boolean isAssignableFrom = a.class.isAssignableFrom(modelClass);
                if (!isAssignableFrom || application == null) {
                    list = g0.f5732b;
                    c10 = g0.c(modelClass, list);
                } else {
                    list2 = g0.f5731a;
                    c10 = g0.c(modelClass, list2);
                }
                if (c10 == null) {
                    return (T) this.f5727c.a(modelClass, extras);
                }
                if (isAssignableFrom && application != null) {
                    return (T) g0.d(modelClass, c10, application, c0.a(extras));
                }
                return (T) g0.d(modelClass, c10, c0.a(extras));
            } else if (this.f5729e != null) {
                return (T) d(str, modelClass);
            } else {
                throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            }
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.lifecycle.j0.b
    public <T extends i0> T b(Class<T> modelClass) {
        kotlin.jvm.internal.r.g(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) d(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.j0.d
    public void c(i0 viewModel) {
        kotlin.jvm.internal.r.g(viewModel, "viewModel");
        if (this.f5729e != null) {
            t1.b bVar = this.f5730f;
            kotlin.jvm.internal.r.d(bVar);
            Lifecycle lifecycle = this.f5729e;
            kotlin.jvm.internal.r.d(lifecycle);
            LegacySavedStateHandleController.a(viewModel, bVar, lifecycle);
        }
    }

    public final <T extends i0> T d(String key, Class<T> modelClass) {
        List list;
        Constructor c10;
        T t10;
        Application application;
        List list2;
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(modelClass, "modelClass");
        Lifecycle lifecycle = this.f5729e;
        if (lifecycle != null) {
            boolean isAssignableFrom = a.class.isAssignableFrom(modelClass);
            if (!isAssignableFrom || this.f5726b == null) {
                list = g0.f5732b;
                c10 = g0.c(modelClass, list);
            } else {
                list2 = g0.f5731a;
                c10 = g0.c(modelClass, list2);
            }
            if (c10 == null) {
                if (this.f5726b != null) {
                    return (T) this.f5727c.b(modelClass);
                }
                return (T) j0.c.f5754b.a().b(modelClass);
            }
            t1.b bVar = this.f5730f;
            kotlin.jvm.internal.r.d(bVar);
            SavedStateHandleController b10 = LegacySavedStateHandleController.b(bVar, lifecycle, key, this.f5728d);
            if (isAssignableFrom && (application = this.f5726b) != null) {
                kotlin.jvm.internal.r.d(application);
                t10 = (T) g0.d(modelClass, c10, application, b10.c());
            } else {
                t10 = (T) g0.d(modelClass, c10, b10.c());
            }
            t10.f("androidx.lifecycle.savedstate.vm.tag", b10);
            return t10;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
