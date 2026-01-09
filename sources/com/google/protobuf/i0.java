package com.google.protobuf;

import java.util.Collection;
import java.util.List;
/* compiled from: LazyStringList.java */
/* loaded from: classes2.dex */
public interface i0 extends h1 {
    void add(k kVar);

    void add(byte[] bArr);

    boolean addAllByteArray(Collection<byte[]> collection);

    boolean addAllByteString(Collection<? extends k> collection);

    List<byte[]> asByteArrayList();

    @Override // com.google.protobuf.h1
    /* synthetic */ List asByteStringList();

    byte[] getByteArray(int i10);

    k getByteString(int i10);

    Object getRaw(int i10);

    List<?> getUnderlyingElements();

    i0 getUnmodifiableView();

    void mergeFrom(i0 i0Var);

    void set(int i10, k kVar);

    void set(int i10, byte[] bArr);
}
