package com.microsoft.identity.common.java.storage;

import lombok.NonNull;
/* loaded from: classes4.dex */
public interface IGenericTypeStringAdapter<T> {
    public static final IGenericTypeStringAdapter<Long> LongStringAdapter = new AnonymousClass1();

    T adapt(String str);

    String adapt(T t10);

    /* renamed from: com.microsoft.identity.common.java.storage.IGenericTypeStringAdapter$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements IGenericTypeStringAdapter<Long> {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.java.storage.IGenericTypeStringAdapter
        @NonNull
        public String adapt(@NonNull Long l10) {
            if (l10 != null) {
                return String.valueOf(l10);
            }
            throw new NullPointerException("value is marked non-null but is null");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.microsoft.identity.common.java.storage.IGenericTypeStringAdapter
        @NonNull
        public Long adapt(@NonNull String str) {
            if (str != null) {
                return Long.valueOf(Long.parseLong(str));
            }
            throw new NullPointerException("value is marked non-null but is null");
        }
    }
}
