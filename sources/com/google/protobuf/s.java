package com.google.protobuf;

import com.google.protobuf.w;
import com.google.protobuf.w.c;
import java.util.Map;
/* compiled from: ExtensionSchema.java */
/* loaded from: classes2.dex */
abstract class s<T extends w.c<T>> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int extensionNumber(Map.Entry<?, ?> entry);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Object findExtensionByNumber(r rVar, t0 t0Var, int i10);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract w<T> getExtensions(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract w<T> getMutableExtensions(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean hasExtensions(t0 t0Var);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void makeImmutable(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract <UT, UB> UB parseExtension(Object obj, j1 j1Var, Object obj2, r rVar, w<T> wVar, UB ub2, t1<UT, UB> t1Var);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void parseLengthPrefixedMessageSetItem(j1 j1Var, Object obj, r rVar, w<T> wVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void parseMessageSetItem(k kVar, Object obj, r rVar, w<T> wVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void serializeExtension(Writer writer, Map.Entry<?, ?> entry);

    abstract void setExtensions(Object obj, w<T> wVar);
}
