package com.microsoft.identity.common.java.crypto;

import lombok.NonNull;
/* loaded from: classes4.dex */
public interface SymmetricAlgorithm extends Algorithm {

    /* loaded from: classes4.dex */
    public static class Builder {

        /* renamed from: com.microsoft.identity.common.java.crypto.SymmetricAlgorithm$Builder$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements SymmetricAlgorithm {
            final /* synthetic */ String val$name;

            AnonymousClass1(String str) {
                this.val$name = str;
            }

            @Override // com.microsoft.identity.common.java.crypto.SymmetricAlgorithm, com.microsoft.identity.common.java.crypto.Algorithm
            public String name() {
                return this.val$name;
            }
        }

        public static SymmetricAlgorithm of(@NonNull String str) {
            if (str != null) {
                return new AnonymousClass1(str);
            }
            throw new NullPointerException("name is marked non-null but is null");
        }
    }

    @Override // com.microsoft.identity.common.java.crypto.Algorithm
    String name();
}
