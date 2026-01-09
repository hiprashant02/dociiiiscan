package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
/* compiled from: DefaultLifecycleObserverAdapter.kt */
/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements i {

    /* renamed from: a  reason: collision with root package name */
    private final c f5642a;

    /* renamed from: b  reason: collision with root package name */
    private final i f5643b;

    /* compiled from: DefaultLifecycleObserverAdapter.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5644a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f5644a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(c defaultLifecycleObserver, i iVar) {
        kotlin.jvm.internal.r.g(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f5642a = defaultLifecycleObserver;
        this.f5643b = iVar;
    }

    @Override // androidx.lifecycle.i
    public void onStateChanged(l source, Lifecycle.Event event) {
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(event, "event");
        switch (a.f5644a[event.ordinal()]) {
            case 1:
                this.f5642a.d(source);
                break;
            case 2:
                this.f5642a.onStart(source);
                break;
            case 3:
                this.f5642a.onResume(source);
                break;
            case 4:
                this.f5642a.onPause(source);
                break;
            case 5:
                this.f5642a.onStop(source);
                break;
            case 6:
                this.f5642a.onDestroy(source);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        i iVar = this.f5643b;
        if (iVar != null) {
            iVar.onStateChanged(source, event);
        }
    }
}
