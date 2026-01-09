package com.google.protobuf;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ManifestSchemaFactory.java */
/* loaded from: classes2.dex */
public final class l0 implements m1 {
    private static final s0 EMPTY_FACTORY = new a();
    private final s0 messageInfoFactory;

    /* compiled from: ManifestSchemaFactory.java */
    /* loaded from: classes2.dex */
    class a implements s0 {
        a() {
        }

        @Override // com.google.protobuf.s0
        public boolean isSupported(Class<?> cls) {
            return false;
        }

        @Override // com.google.protobuf.s0
        public r0 messageInfoFor(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ManifestSchemaFactory.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$ProtoSyntax;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            $SwitchMap$com$google$protobuf$ProtoSyntax = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ManifestSchemaFactory.java */
    /* loaded from: classes2.dex */
    public static class c implements s0 {
        private s0[] factories;

        c(s0... s0VarArr) {
            this.factories = s0VarArr;
        }

        @Override // com.google.protobuf.s0
        public boolean isSupported(Class<?> cls) {
            for (s0 s0Var : this.factories) {
                if (s0Var.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.protobuf.s0
        public r0 messageInfoFor(Class<?> cls) {
            s0[] s0VarArr;
            for (s0 s0Var : this.factories) {
                if (s0Var.isSupported(cls)) {
                    return s0Var.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public l0() {
        this(getDefaultMessageInfoFactory());
    }

    private static boolean allowExtensions(r0 r0Var) {
        if (b.$SwitchMap$com$google$protobuf$ProtoSyntax[r0Var.getSyntax().ordinal()] != 1) {
            return true;
        }
        return false;
    }

    private static s0 getDefaultMessageInfoFactory() {
        return new c(y.getInstance(), getDescriptorMessageInfoFactory());
    }

    private static s0 getDescriptorMessageInfoFactory() {
        try {
            return (s0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return EMPTY_FACTORY;
        }
    }

    private static <T> l1<T> newSchema(Class<T> cls, r0 r0Var) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            if (allowExtensions(r0Var)) {
                return w0.newSchema(cls, r0Var, a1.lite(), j0.lite(), n1.unknownFieldSetLiteSchema(), u.lite(), q0.lite());
            }
            return w0.newSchema(cls, r0Var, a1.lite(), j0.lite(), n1.unknownFieldSetLiteSchema(), null, q0.lite());
        } else if (allowExtensions(r0Var)) {
            return w0.newSchema(cls, r0Var, a1.full(), j0.full(), n1.unknownFieldSetFullSchema(), u.full(), q0.full());
        } else {
            return w0.newSchema(cls, r0Var, a1.full(), j0.full(), n1.unknownFieldSetFullSchema(), null, q0.full());
        }
    }

    @Override // com.google.protobuf.m1
    public <T> l1<T> createSchema(Class<T> cls) {
        n1.requireGeneratedMessage(cls);
        r0 messageInfoFor = this.messageInfoFactory.messageInfoFor(cls);
        if (messageInfoFor.isMessageSetWireFormat()) {
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                return x0.newSchema(n1.unknownFieldSetLiteSchema(), u.lite(), messageInfoFor.getDefaultInstance());
            }
            return x0.newSchema(n1.unknownFieldSetFullSchema(), u.full(), messageInfoFor.getDefaultInstance());
        }
        return newSchema(cls, messageInfoFor);
    }

    private l0(s0 s0Var) {
        this.messageInfoFactory = (s0) c0.checkNotNull(s0Var, "messageInfoFactory");
    }
}
