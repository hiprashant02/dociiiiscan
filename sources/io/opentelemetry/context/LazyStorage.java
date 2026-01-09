package io.opentelemetry.context;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ServiceLoader;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class LazyStorage {
    private static final String CONTEXT_STORAGE_PROVIDER_PROPERTY = "io.opentelemetry.context.contextStorageProvider";
    private static final String ENABLE_STRICT_CONTEXT_PROVIDER_PROPERTY = "io.opentelemetry.context.enableStrictContext";
    private static final String ENFORCE_DEFAULT_STORAGE_VALUE = "default";
    private static final Logger logger = Logger.getLogger(LazyStorage.class.getName());
    private static final ContextStorage storage;

    static {
        AtomicReference atomicReference = new AtomicReference();
        ContextStorage createStorage = createStorage(atomicReference);
        if (Boolean.getBoolean(ENABLE_STRICT_CONTEXT_PROVIDER_PROPERTY)) {
            createStorage = StrictContextStorage.create(createStorage);
        }
        for (Function<? super ContextStorage, ? extends ContextStorage> function : ContextStorageWrappers.getWrappers()) {
            createStorage = function.apply(createStorage);
        }
        storage = createStorage;
        ContextStorageWrappers.setStorageInitialized();
        Throwable th2 = (Throwable) atomicReference.get();
        if (th2 != null) {
            logger.log(Level.WARNING, "ContextStorageProvider initialized failed. Using default", th2);
        }
    }

    private LazyStorage() {
    }

    static ContextStorage createStorage(AtomicReference<Throwable> atomicReference) {
        String property = System.getProperty(CONTEXT_STORAGE_PROVIDER_PROPERTY, "");
        if (ENFORCE_DEFAULT_STORAGE_VALUE.equals(property)) {
            return ContextStorage.defaultStorage();
        }
        ArrayList<ContextStorageProvider> arrayList = new ArrayList();
        Iterator it2 = ServiceLoader.load(ContextStorageProvider.class).iterator();
        while (it2.hasNext()) {
            ContextStorageProvider contextStorageProvider = (ContextStorageProvider) it2.next();
            if (contextStorageProvider.getClass().getName().equals("io.opentelemetry.sdk.testing.context.SettableContextStorageProvider")) {
                return contextStorageProvider.get();
            }
            arrayList.add(contextStorageProvider);
        }
        if (arrayList.isEmpty()) {
            return ContextStorage.defaultStorage();
        }
        if (property.isEmpty()) {
            if (arrayList.size() == 1) {
                return ((ContextStorageProvider) arrayList.get(0)).get();
            }
            atomicReference.set(new IllegalStateException("Found multiple ContextStorageProvider. Set the io.opentelemetry.context.ContextStorageProvider property to the fully qualified class name of the provider to use. Falling back to default ContextStorage. Found providers: " + arrayList));
            return ContextStorage.defaultStorage();
        }
        for (ContextStorageProvider contextStorageProvider2 : arrayList) {
            if (contextStorageProvider2.getClass().getName().equals(property)) {
                return contextStorageProvider2.get();
            }
        }
        atomicReference.set(new IllegalStateException("io.opentelemetry.context.ContextStorageProvider property set but no matching class could be found, requested: " + property + " but found providers: " + arrayList));
        return ContextStorage.defaultStorage();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ContextStorage get() {
        return storage;
    }
}
