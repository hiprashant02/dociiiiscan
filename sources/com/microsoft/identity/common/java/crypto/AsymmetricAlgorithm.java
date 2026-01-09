package com.microsoft.identity.common.java.crypto;

import lombok.NonNull;
/* loaded from: classes4.dex */
public interface AsymmetricAlgorithm extends Algorithm {

    /* loaded from: classes4.dex */
    public static class Builder {

        /* renamed from: com.microsoft.identity.common.java.crypto.AsymmetricAlgorithm$Builder$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements AsymmetricAlgorithm {
            final /* synthetic */ String val$name;

            AnonymousClass1(String str) {
                this.val$name = str;
            }

            @Override // com.microsoft.identity.common.java.crypto.Algorithm
            public String name() {
                return this.val$name;
            }
        }

        public static AsymmetricAlgorithm of(@NonNull String str) {
            if (str != null) {
                return new AnonymousClass1(str);
            }
            throw new NullPointerException("name is marked non-null but is null");
        }
    }
}
