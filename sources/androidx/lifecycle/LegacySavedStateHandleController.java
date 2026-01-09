package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.lifecycle.Lifecycle;
import t1.b;
/* compiled from: LegacySavedStateHandleController.kt */
/* loaded from: classes.dex */
public final class LegacySavedStateHandleController {

    /* renamed from: a  reason: collision with root package name */
    public static final LegacySavedStateHandleController f5645a = new LegacySavedStateHandleController();

    /* compiled from: LegacySavedStateHandleController.kt */
    /* loaded from: classes.dex */
    public static final class a implements b.a {
        @Override // t1.b.a
        public void a(t1.d owner) {
            kotlin.jvm.internal.r.g(owner, "owner");
            if (owner instanceof m0) {
                l0 viewModelStore = ((m0) owner).getViewModelStore();
                t1.b savedStateRegistry = owner.getSavedStateRegistry();
                for (String str : viewModelStore.c()) {
                    i0 b10 = viewModelStore.b(str);
                    kotlin.jvm.internal.r.d(b10);
                    LegacySavedStateHandleController.a(b10, savedStateRegistry, owner.getLifecycle());
                }
                if (!viewModelStore.c().isEmpty()) {
                    savedStateRegistry.i(a.class);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
        }
    }

    private LegacySavedStateHandleController() {
    }

    public static final void a(i0 viewModel, t1.b registry, Lifecycle lifecycle) {
        kotlin.jvm.internal.r.g(viewModel, "viewModel");
        kotlin.jvm.internal.r.g(registry, "registry");
        kotlin.jvm.internal.r.g(lifecycle, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) viewModel.d("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController != null && !savedStateHandleController.e()) {
            savedStateHandleController.b(registry, lifecycle);
            f5645a.c(registry, lifecycle);
        }
    }

    public static final SavedStateHandleController b(t1.b registry, Lifecycle lifecycle, String str, Bundle bundle) {
        kotlin.jvm.internal.r.g(registry, "registry");
        kotlin.jvm.internal.r.g(lifecycle, "lifecycle");
        kotlin.jvm.internal.r.d(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, b0.f5709f.a(registry.b(str), bundle));
        savedStateHandleController.b(registry, lifecycle);
        f5645a.c(registry, lifecycle);
        return savedStateHandleController;
    }

    private final void c(final t1.b bVar, final Lifecycle lifecycle) {
        Lifecycle.State b10 = lifecycle.b();
        if (b10 != Lifecycle.State.INITIALIZED && !b10.isAtLeast(Lifecycle.State.STARTED)) {
            lifecycle.a(new i() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.i
                public void onStateChanged(l source, Lifecycle.Event event) {
                    kotlin.jvm.internal.r.g(source, "source");
                    kotlin.jvm.internal.r.g(event, "event");
                    if (event == Lifecycle.Event.ON_START) {
                        Lifecycle.this.d(this);
                        bVar.i(LegacySavedStateHandleController.a.class);
                    }
                }
            });
        } else {
            bVar.i(a.class);
        }
    }
}
