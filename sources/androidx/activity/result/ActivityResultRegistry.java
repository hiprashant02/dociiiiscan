package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import com.facebook.spectrum.image.ImageSize;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
/* loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* renamed from: a  reason: collision with root package name */
    private Random f684a = new Random();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, String> f685b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final Map<String, Integer> f686c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, d> f687d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    ArrayList<String> f688e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    final transient Map<String, c<?>> f689f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    final Map<String, Object> f690g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    final Bundle f691h = new Bundle();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [I] */
    /* loaded from: classes.dex */
    public class a<I> extends androidx.activity.result.c<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f696a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f.a f697b;

        a(String str, f.a aVar) {
            this.f696a = str;
            this.f697b = aVar;
        }

        @Override // androidx.activity.result.c
        public void b(I i10, androidx.core.app.c cVar) {
            Integer num = ActivityResultRegistry.this.f686c.get(this.f696a);
            if (num != null) {
                ActivityResultRegistry.this.f688e.add(this.f696a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f697b, i10, cVar);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f688e.remove(this.f696a);
                    throw e10;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f697b + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.c
        public void c() {
            ActivityResultRegistry.this.l(this.f696a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [I] */
    /* loaded from: classes.dex */
    public class b<I> extends androidx.activity.result.c<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f699a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f.a f700b;

        b(String str, f.a aVar) {
            this.f699a = str;
            this.f700b = aVar;
        }

        @Override // androidx.activity.result.c
        public void b(I i10, androidx.core.app.c cVar) {
            Integer num = ActivityResultRegistry.this.f686c.get(this.f699a);
            if (num != null) {
                ActivityResultRegistry.this.f688e.add(this.f699a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f700b, i10, cVar);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f688e.remove(this.f699a);
                    throw e10;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f700b + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.c
        public void c() {
            ActivityResultRegistry.this.l(this.f699a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c<O> {

        /* renamed from: a  reason: collision with root package name */
        final androidx.activity.result.b<O> f702a;

        /* renamed from: b  reason: collision with root package name */
        final f.a<?, O> f703b;

        c(androidx.activity.result.b<O> bVar, f.a<?, O> aVar) {
            this.f702a = bVar;
            this.f703b = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        final Lifecycle f704a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<i> f705b = new ArrayList<>();

        d(Lifecycle lifecycle) {
            this.f704a = lifecycle;
        }

        void a(i iVar) {
            this.f704a.a(iVar);
            this.f705b.add(iVar);
        }

        void b() {
            Iterator<i> it2 = this.f705b.iterator();
            while (it2.hasNext()) {
                this.f704a.d(it2.next());
            }
            this.f705b.clear();
        }
    }

    private void a(int i10, String str) {
        this.f685b.put(Integer.valueOf(i10), str);
        this.f686c.put(str, Integer.valueOf(i10));
    }

    private <O> void d(String str, int i10, Intent intent, c<O> cVar) {
        if (cVar != null && cVar.f702a != null && this.f688e.contains(str)) {
            cVar.f702a.a(cVar.f703b.c(i10, intent));
            this.f688e.remove(str);
            return;
        }
        this.f690g.remove(str);
        this.f691h.putParcelable(str, new androidx.activity.result.a(i10, intent));
    }

    private int e() {
        int nextInt = this.f684a.nextInt(2147418112);
        while (true) {
            int i10 = nextInt + ImageSize.MAX_IMAGE_SIDE_DIMENSION;
            if (this.f685b.containsKey(Integer.valueOf(i10))) {
                nextInt = this.f684a.nextInt(2147418112);
            } else {
                return i10;
            }
        }
    }

    private void k(String str) {
        if (this.f686c.get(str) != null) {
            return;
        }
        a(e(), str);
    }

    public final boolean b(int i10, int i11, Intent intent) {
        String str = this.f685b.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        d(str, i11, intent, this.f689f.get(str));
        return true;
    }

    public final <O> boolean c(int i10, O o10) {
        androidx.activity.result.b<?> bVar;
        String str = this.f685b.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        c<?> cVar = this.f689f.get(str);
        if (cVar != null && (bVar = cVar.f702a) != null) {
            if (this.f688e.remove(str)) {
                bVar.a(o10);
                return true;
            }
            return true;
        }
        this.f691h.remove(str);
        this.f690g.put(str, o10);
        return true;
    }

    public abstract <I, O> void f(int i10, f.a<I, O> aVar, I i11, androidx.core.app.c cVar);

    public final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList != null && integerArrayList != null) {
            this.f688e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            this.f684a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
            this.f691h.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
            for (int i10 = 0; i10 < stringArrayList.size(); i10++) {
                String str = stringArrayList.get(i10);
                if (this.f686c.containsKey(str)) {
                    Integer remove = this.f686c.remove(str);
                    if (!this.f691h.containsKey(str)) {
                        this.f685b.remove(remove);
                    }
                }
                a(integerArrayList.get(i10).intValue(), stringArrayList.get(i10));
            }
        }
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f686c.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f686c.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f688e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f691h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f684a);
    }

    public final <I, O> androidx.activity.result.c<I> i(final String str, l lVar, final f.a<I, O> aVar, final androidx.activity.result.b<O> bVar) {
        Lifecycle lifecycle = lVar.getLifecycle();
        if (!lifecycle.b().isAtLeast(Lifecycle.State.STARTED)) {
            k(str);
            d dVar = this.f687d.get(str);
            if (dVar == null) {
                dVar = new d(lifecycle);
            }
            dVar.a(new i() { // from class: androidx.activity.result.ActivityResultRegistry.1
                @Override // androidx.lifecycle.i
                public void onStateChanged(l lVar2, Lifecycle.Event event) {
                    if (Lifecycle.Event.ON_START.equals(event)) {
                        ActivityResultRegistry.this.f689f.put(str, new c<>(bVar, aVar));
                        if (ActivityResultRegistry.this.f690g.containsKey(str)) {
                            Object obj = ActivityResultRegistry.this.f690g.get(str);
                            ActivityResultRegistry.this.f690g.remove(str);
                            bVar.a(obj);
                        }
                        androidx.activity.result.a aVar2 = (androidx.activity.result.a) ActivityResultRegistry.this.f691h.getParcelable(str);
                        if (aVar2 != null) {
                            ActivityResultRegistry.this.f691h.remove(str);
                            bVar.a(aVar.c(aVar2.e(), aVar2.a()));
                        }
                    } else if (Lifecycle.Event.ON_STOP.equals(event)) {
                        ActivityResultRegistry.this.f689f.remove(str);
                    } else if (Lifecycle.Event.ON_DESTROY.equals(event)) {
                        ActivityResultRegistry.this.l(str);
                    }
                }
            });
            this.f687d.put(str, dVar);
            return new a(str, aVar);
        }
        throw new IllegalStateException("LifecycleOwner " + lVar + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <I, O> androidx.activity.result.c<I> j(String str, f.a<I, O> aVar, androidx.activity.result.b<O> bVar) {
        k(str);
        this.f689f.put(str, new c<>(bVar, aVar));
        if (this.f690g.containsKey(str)) {
            Object obj = this.f690g.get(str);
            this.f690g.remove(str);
            bVar.a(obj);
        }
        androidx.activity.result.a aVar2 = (androidx.activity.result.a) this.f691h.getParcelable(str);
        if (aVar2 != null) {
            this.f691h.remove(str);
            bVar.a(aVar.c(aVar2.e(), aVar2.a()));
        }
        return new b(str, aVar);
    }

    final void l(String str) {
        Integer remove;
        if (!this.f688e.contains(str) && (remove = this.f686c.remove(str)) != null) {
            this.f685b.remove(remove);
        }
        this.f689f.remove(str);
        if (this.f690g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f690g.get(str));
            this.f690g.remove(str);
        }
        if (this.f691h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f691h.getParcelable(str));
            this.f691h.remove(str);
        }
        d dVar = this.f687d.get(str);
        if (dVar != null) {
            dVar.b();
            this.f687d.remove(str);
        }
    }
}
