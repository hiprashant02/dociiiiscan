package androidx.lifecycle;

import android.app.Application;
import i1.a;
import java.lang.reflect.InvocationTargetException;
/* compiled from: ViewModelProvider.kt */
/* loaded from: classes.dex */
public class j0 {

    /* renamed from: a  reason: collision with root package name */
    private final l0 f5744a;

    /* renamed from: b  reason: collision with root package name */
    private final b f5745b;

    /* renamed from: c  reason: collision with root package name */
    private final i1.a f5746c;

    /* compiled from: ViewModelProvider.kt */
    /* loaded from: classes.dex */
    public interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f5752a = a.f5753a;

        /* compiled from: ViewModelProvider.kt */
        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            static final /* synthetic */ a f5753a = new a();

            private a() {
            }
        }

        default <T extends i0> T a(Class<T> modelClass, i1.a extras) {
            kotlin.jvm.internal.r.g(modelClass, "modelClass");
            kotlin.jvm.internal.r.g(extras, "extras");
            return (T) b(modelClass);
        }

        default <T extends i0> T b(Class<T> modelClass) {
            kotlin.jvm.internal.r.g(modelClass, "modelClass");
            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
        }
    }

    /* compiled from: ViewModelProvider.kt */
    /* loaded from: classes.dex */
    public static class c implements b {

        /* renamed from: c  reason: collision with root package name */
        private static c f5755c;

        /* renamed from: b  reason: collision with root package name */
        public static final a f5754b = new a(null);

        /* renamed from: d  reason: collision with root package name */
        public static final a.b<String> f5756d = a.C0079a.f5757a;

        /* compiled from: ViewModelProvider.kt */
        /* loaded from: classes.dex */
        public static final class a {

            /* compiled from: ViewModelProvider.kt */
            /* renamed from: androidx.lifecycle.j0$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            private static final class C0079a implements a.b<String> {

                /* renamed from: a  reason: collision with root package name */
                public static final C0079a f5757a = new C0079a();

                private C0079a() {
                }
            }

            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final c a() {
                if (c.f5755c == null) {
                    c.f5755c = new c();
                }
                c cVar = c.f5755c;
                kotlin.jvm.internal.r.d(cVar);
                return cVar;
            }
        }

        @Override // androidx.lifecycle.j0.b
        public <T extends i0> T b(Class<T> modelClass) {
            kotlin.jvm.internal.r.g(modelClass, "modelClass");
            try {
                T newInstance = modelClass.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                kotlin.jvm.internal.r.f(newInstance, "{\n                modelC…wInstance()\n            }");
                return newInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e12);
            }
        }
    }

    /* compiled from: ViewModelProvider.kt */
    /* loaded from: classes.dex */
    public static class d {
        public void c(i0 viewModel) {
            kotlin.jvm.internal.r.g(viewModel, "viewModel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j0(l0 store, b factory) {
        this(store, factory, null, 4, null);
        kotlin.jvm.internal.r.g(store, "store");
        kotlin.jvm.internal.r.g(factory, "factory");
    }

    public <T extends i0> T a(Class<T> modelClass) {
        kotlin.jvm.internal.r.g(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public <T extends i0> T b(String key, Class<T> modelClass) {
        T t10;
        d dVar;
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(modelClass, "modelClass");
        T t11 = (T) this.f5744a.b(key);
        if (modelClass.isInstance(t11)) {
            b bVar = this.f5745b;
            if (bVar instanceof d) {
                dVar = (d) bVar;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                kotlin.jvm.internal.r.d(t11);
                dVar.c(t11);
            }
            kotlin.jvm.internal.r.e(t11, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return t11;
        }
        i1.d dVar2 = new i1.d(this.f5746c);
        dVar2.c(c.f5756d, key);
        try {
            t10 = (T) this.f5745b.a(modelClass, dVar2);
        } catch (AbstractMethodError unused) {
            t10 = (T) this.f5745b.b(modelClass);
        }
        this.f5744a.d(key, t10);
        return t10;
    }

    /* compiled from: ViewModelProvider.kt */
    /* loaded from: classes.dex */
    public static class a extends c {

        /* renamed from: g  reason: collision with root package name */
        private static a f5748g;

        /* renamed from: e  reason: collision with root package name */
        private final Application f5750e;

        /* renamed from: f  reason: collision with root package name */
        public static final C0077a f5747f = new C0077a(null);

        /* renamed from: h  reason: collision with root package name */
        public static final a.b<Application> f5749h = C0077a.C0078a.f5751a;

        /* compiled from: ViewModelProvider.kt */
        /* renamed from: androidx.lifecycle.j0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0077a {

            /* compiled from: ViewModelProvider.kt */
            /* renamed from: androidx.lifecycle.j0$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            private static final class C0078a implements a.b<Application> {

                /* renamed from: a  reason: collision with root package name */
                public static final C0078a f5751a = new C0078a();

                private C0078a() {
                }
            }

            private C0077a() {
            }

            public /* synthetic */ C0077a(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final b a(m0 owner) {
                kotlin.jvm.internal.r.g(owner, "owner");
                if (owner instanceof f) {
                    return ((f) owner).getDefaultViewModelProviderFactory();
                }
                return c.f5754b.a();
            }

            public final a b(Application application) {
                kotlin.jvm.internal.r.g(application, "application");
                if (a.f5748g == null) {
                    a.f5748g = new a(application);
                }
                a aVar = a.f5748g;
                kotlin.jvm.internal.r.d(aVar);
                return aVar;
            }
        }

        private a(Application application, int i10) {
            this.f5750e = application;
        }

        private final <T extends i0> T g(Class<T> cls, Application application) {
            if (androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                try {
                    T newInstance = cls.getConstructor(Application.class).newInstance(application);
                    kotlin.jvm.internal.r.f(newInstance, "{\n                try {\n…          }\n            }");
                    return newInstance;
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e10);
                } catch (InstantiationException e11) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e11);
                } catch (NoSuchMethodException e12) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e12);
                } catch (InvocationTargetException e13) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e13);
                }
            }
            return (T) super.b(cls);
        }

        @Override // androidx.lifecycle.j0.b
        public <T extends i0> T a(Class<T> modelClass, i1.a extras) {
            kotlin.jvm.internal.r.g(modelClass, "modelClass");
            kotlin.jvm.internal.r.g(extras, "extras");
            if (this.f5750e != null) {
                return (T) b(modelClass);
            }
            Application application = (Application) extras.a(f5749h);
            if (application != null) {
                return (T) g(modelClass, application);
            }
            if (!androidx.lifecycle.a.class.isAssignableFrom(modelClass)) {
                return (T) super.b(modelClass);
            }
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }

        @Override // androidx.lifecycle.j0.c, androidx.lifecycle.j0.b
        public <T extends i0> T b(Class<T> modelClass) {
            kotlin.jvm.internal.r.g(modelClass, "modelClass");
            Application application = this.f5750e;
            if (application != null) {
                return (T) g(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            kotlin.jvm.internal.r.g(application, "application");
        }
    }

    public j0(l0 store, b factory, i1.a defaultCreationExtras) {
        kotlin.jvm.internal.r.g(store, "store");
        kotlin.jvm.internal.r.g(factory, "factory");
        kotlin.jvm.internal.r.g(defaultCreationExtras, "defaultCreationExtras");
        this.f5744a = store;
        this.f5745b = factory;
        this.f5746c = defaultCreationExtras;
    }

    public /* synthetic */ j0(l0 l0Var, b bVar, i1.a aVar, int i10, kotlin.jvm.internal.j jVar) {
        this(l0Var, bVar, (i10 & 4) != 0 ? a.C0567a.f44737b : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j0(m0 owner) {
        this(owner.getViewModelStore(), a.f5747f.a(owner), k0.a(owner));
        kotlin.jvm.internal.r.g(owner, "owner");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j0(m0 owner, b factory) {
        this(owner.getViewModelStore(), factory, k0.a(owner));
        kotlin.jvm.internal.r.g(owner, "owner");
        kotlin.jvm.internal.r.g(factory, "factory");
    }
}
