package com.microsoft.identity.common.internal.logging;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
@Deprecated
/* loaded from: classes4.dex */
public final class DiagnosticContext extends com.microsoft.identity.common.logging.DiagnosticContext {
    private static final String TAG = "DiagnosticContext";
    private static boolean sLogDeprecationWarning = true;

    /* renamed from: com.microsoft.identity.common.internal.logging.DiagnosticContext$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements IRequestContext {
        final /* synthetic */ com.microsoft.identity.common.java.logging.IRequestContext val$origRc;

        AnonymousClass1(com.microsoft.identity.common.java.logging.IRequestContext iRequestContext) {
            this.val$origRc = iRequestContext;
        }

        @Override // java.util.Map
        public void clear() {
            this.val$origRc.clear();
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            return this.val$origRc.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return this.val$origRc.containsValue(obj);
        }

        @Override // java.util.Map
        public Set<Map.Entry<String, String>> entrySet() {
            return this.val$origRc.entrySet();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.val$origRc.isEmpty();
        }

        @Override // java.util.Map
        public Set<String> keySet() {
            return this.val$origRc.keySet();
        }

        @Override // java.util.Map
        public void putAll(Map<? extends String, ? extends String> map) {
            this.val$origRc.putAll(map);
        }

        @Override // java.util.Map
        public int size() {
            return this.val$origRc.size();
        }

        @Override // com.microsoft.identity.common.java.logging.IRequestContext
        public String toJsonString() {
            return this.val$origRc.toJsonString();
        }

        @Override // java.util.Map
        public Collection<String> values() {
            return this.val$origRc.values();
        }

        @Override // java.util.Map
        public String get(Object obj) {
            return this.val$origRc.get(obj);
        }

        @Override // java.util.Map
        public String put(String str, String str2) {
            return this.val$origRc.put(str, str2);
        }

        @Override // java.util.Map
        public String remove(Object obj) {
            return this.val$origRc.remove(obj);
        }
    }

    public static void clear() {
        logDeprecationWarning();
        com.microsoft.identity.common.logging.DiagnosticContext.clear();
    }

    public static IRequestContext getRequestContext() {
        logDeprecationWarning();
        return new AnonymousClass1(com.microsoft.identity.common.java.logging.DiagnosticContext.INSTANCE.getRequestContext());
    }

    private static void logDeprecationWarning() {
        String str = TAG + ":logDeprecationWarning";
        if (sLogDeprecationWarning) {
            sLogDeprecationWarning = false;
            com.microsoft.identity.common.logging.Logger.warn(str, "This class is deprecated. Migrate usage to: com.microsoft.identity.common.logging.DiagnosticContext");
        }
    }

    public static void setRequestContext(IRequestContext iRequestContext) {
        com.microsoft.identity.common.logging.DiagnosticContext.setRequestContext(iRequestContext);
        logDeprecationWarning();
    }
}
