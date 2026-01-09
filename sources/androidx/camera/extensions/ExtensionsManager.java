package androidx.camera.extensions;

import androidx.camera.core.n1;
import androidx.camera.core.t;
import androidx.camera.extensions.impl.InitializerImpl;
import androidx.concurrent.futures.c;
/* loaded from: classes.dex */
public final class ExtensionsManager {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f3421c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private static ExtensionsManager f3422d;

    /* renamed from: a  reason: collision with root package name */
    private final ExtensionsAvailability f3423a;

    /* renamed from: b  reason: collision with root package name */
    private final b f3424b;

    /* renamed from: androidx.camera.extensions.ExtensionsManager$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements InitializerImpl.OnExtensionsInitializedCallback {
        final /* synthetic */ t val$cameraProvider;
        final /* synthetic */ c.a val$completer;

        AnonymousClass1(c.a aVar, t tVar) {
            this.val$completer = aVar;
            this.val$cameraProvider = tVar;
        }

        public void onFailure(int i10) {
            n1.c("ExtensionsManager", "Failed to initialize extensions");
            this.val$completer.c(ExtensionsManager.a(ExtensionsAvailability.LIBRARY_UNAVAILABLE_ERROR_LOADING, this.val$cameraProvider));
        }

        public void onSuccess() {
            n1.a("ExtensionsManager", "Successfully initialized extensions");
            this.val$completer.c(ExtensionsManager.a(ExtensionsAvailability.LIBRARY_AVAILABLE, this.val$cameraProvider));
        }
    }

    /* renamed from: androidx.camera.extensions.ExtensionsManager$2  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass2 implements InitializerImpl.OnExtensionsDeinitializedCallback {
        final /* synthetic */ c.a val$completer;

        AnonymousClass2(c.a aVar) {
            this.val$completer = aVar;
        }

        public void onFailure(int i10) {
            this.val$completer.f(new Exception("Failed to deinitialize extensions."));
        }

        public void onSuccess() {
            this.val$completer.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum ExtensionsAvailability {
        LIBRARY_AVAILABLE,
        LIBRARY_UNAVAILABLE_ERROR_LOADING,
        LIBRARY_UNAVAILABLE_MISSING_IMPLEMENTATION,
        NONE
    }

    private ExtensionsManager(ExtensionsAvailability extensionsAvailability, t tVar) {
        this.f3423a = extensionsAvailability;
        this.f3424b = new b(tVar);
    }

    static ExtensionsManager a(ExtensionsAvailability extensionsAvailability, t tVar) {
        synchronized (f3421c) {
            ExtensionsManager extensionsManager = f3422d;
            if (extensionsManager != null) {
                return extensionsManager;
            }
            ExtensionsManager extensionsManager2 = new ExtensionsManager(extensionsAvailability, tVar);
            f3422d = extensionsManager2;
            return extensionsManager2;
        }
    }
}
