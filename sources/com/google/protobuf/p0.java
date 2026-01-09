package com.google.protobuf;

import com.google.protobuf.m0;
import java.util.Map;
/* compiled from: MapFieldSchemaLite.java */
/* loaded from: classes2.dex */
class p0 implements o0 {
    private static <K, V> int getSerializedSizeLite(int i10, Object obj, Object obj2) {
        n0 n0Var = (n0) obj;
        m0 m0Var = (m0) obj2;
        int i11 = 0;
        if (n0Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : n0Var.entrySet()) {
            i11 += m0Var.computeMessageSize(i10, entry.getKey(), entry.getValue());
        }
        return i11;
    }

    private static <K, V> n0<K, V> mergeFromLite(Object obj, Object obj2) {
        n0<K, V> n0Var = (n0) obj;
        n0<K, V> n0Var2 = (n0) obj2;
        if (!n0Var2.isEmpty()) {
            if (!n0Var.isMutable()) {
                n0Var = n0Var.mutableCopy();
            }
            n0Var.mergeFrom(n0Var2);
        }
        return n0Var;
    }

    @Override // com.google.protobuf.o0
    public Map<?, ?> forMapData(Object obj) {
        return (n0) obj;
    }

    @Override // com.google.protobuf.o0
    public m0.b<?, ?> forMapMetadata(Object obj) {
        return ((m0) obj).getMetadata();
    }

    @Override // com.google.protobuf.o0
    public Map<?, ?> forMutableMapData(Object obj) {
        return (n0) obj;
    }

    @Override // com.google.protobuf.o0
    public int getSerializedSize(int i10, Object obj, Object obj2) {
        return getSerializedSizeLite(i10, obj, obj2);
    }

    @Override // com.google.protobuf.o0
    public boolean isImmutable(Object obj) {
        return !((n0) obj).isMutable();
    }

    @Override // com.google.protobuf.o0
    public Object mergeFrom(Object obj, Object obj2) {
        return mergeFromLite(obj, obj2);
    }

    @Override // com.google.protobuf.o0
    public Object newMapField(Object obj) {
        return n0.emptyMapField().mutableCopy();
    }

    @Override // com.google.protobuf.o0
    public Object toImmutable(Object obj) {
        ((n0) obj).makeImmutable();
        return obj;
    }
}
