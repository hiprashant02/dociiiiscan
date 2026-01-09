package t1;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import androidx.savedstate.Recreator;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: SavedStateRegistry.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: g  reason: collision with root package name */
    private static final C0706b f52776g = new C0706b(null);

    /* renamed from: b  reason: collision with root package name */
    private boolean f52778b;

    /* renamed from: c  reason: collision with root package name */
    private Bundle f52779c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f52780d;

    /* renamed from: e  reason: collision with root package name */
    private Recreator.b f52781e;

    /* renamed from: a  reason: collision with root package name */
    private final l.b<String, c> f52777a = new l.b<>();

    /* renamed from: f  reason: collision with root package name */
    private boolean f52782f = true;

    /* compiled from: SavedStateRegistry.kt */
    /* loaded from: classes.dex */
    public interface a {
        void a(d dVar);
    }

    /* compiled from: SavedStateRegistry.kt */
    /* renamed from: t1.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0706b {
        private C0706b() {
        }

        public /* synthetic */ C0706b(j jVar) {
            this();
        }
    }

    /* compiled from: SavedStateRegistry.kt */
    /* loaded from: classes.dex */
    public interface c {
        Bundle saveState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(b this$0, l lVar, Lifecycle.Event event) {
        r.g(this$0, "this$0");
        r.g(lVar, "<anonymous parameter 0>");
        r.g(event, "event");
        if (event == Lifecycle.Event.ON_START) {
            this$0.f52782f = true;
        } else if (event == Lifecycle.Event.ON_STOP) {
            this$0.f52782f = false;
        }
    }

    public final Bundle b(String key) {
        Bundle bundle;
        r.g(key, "key");
        if (this.f52780d) {
            Bundle bundle2 = this.f52779c;
            if (bundle2 == null) {
                return null;
            }
            if (bundle2 != null) {
                bundle = bundle2.getBundle(key);
            } else {
                bundle = null;
            }
            Bundle bundle3 = this.f52779c;
            if (bundle3 != null) {
                bundle3.remove(key);
            }
            Bundle bundle4 = this.f52779c;
            boolean z10 = false;
            if (bundle4 != null && !bundle4.isEmpty()) {
                z10 = true;
            }
            if (!z10) {
                this.f52779c = null;
            }
            return bundle;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
    }

    public final c c(String key) {
        r.g(key, "key");
        Iterator<Map.Entry<String, c>> it2 = this.f52777a.iterator();
        while (it2.hasNext()) {
            Map.Entry<String, c> components = it2.next();
            r.f(components, "components");
            c value = components.getValue();
            if (r.b(components.getKey(), key)) {
                return value;
            }
        }
        return null;
    }

    public final void e(Lifecycle lifecycle) {
        r.g(lifecycle, "lifecycle");
        if (!this.f52778b) {
            lifecycle.a(new t1.a(this));
            this.f52778b = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
    }

    public final void f(Bundle bundle) {
        Bundle bundle2;
        if (this.f52778b) {
            if (!this.f52780d) {
                if (bundle != null) {
                    bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                } else {
                    bundle2 = null;
                }
                this.f52779c = bundle2;
                this.f52780d = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
    }

    public final void g(Bundle outBundle) {
        r.g(outBundle, "outBundle");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f52779c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        l.b<String, c>.d c10 = this.f52777a.c();
        r.f(c10, "this.components.iteratorWithAdditions()");
        while (c10.hasNext()) {
            Map.Entry next = c10.next();
            bundle.putBundle((String) next.getKey(), ((c) next.getValue()).saveState());
        }
        if (!bundle.isEmpty()) {
            outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
    }

    public final void h(String key, c provider) {
        boolean z10;
        r.g(key, "key");
        r.g(provider, "provider");
        if (this.f52777a.f(key, provider) == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
    }

    public final void i(Class<? extends a> clazz) {
        r.g(clazz, "clazz");
        if (this.f52782f) {
            Recreator.b bVar = this.f52781e;
            if (bVar == null) {
                bVar = new Recreator.b(this);
            }
            this.f52781e = bVar;
            try {
                clazz.getDeclaredConstructor(new Class[0]);
                Recreator.b bVar2 = this.f52781e;
                if (bVar2 != null) {
                    String name = clazz.getName();
                    r.f(name, "clazz.name");
                    bVar2.a(name);
                    return;
                }
                return;
            } catch (NoSuchMethodException e10) {
                throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
    }
}
