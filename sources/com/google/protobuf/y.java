package com.google.protobuf;
/* compiled from: GeneratedMessageInfoFactory.java */
/* loaded from: classes2.dex */
class y implements s0 {
    private static final y instance = new y();

    private y() {
    }

    public static y getInstance() {
        return instance;
    }

    @Override // com.google.protobuf.s0
    public boolean isSupported(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // com.google.protobuf.s0
    public r0 messageInfoFor(Class<?> cls) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            try {
                return (r0) GeneratedMessageLite.getDefaultInstance(cls.asSubclass(GeneratedMessageLite.class)).buildMessageInfo();
            } catch (Exception e10) {
                throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
            }
        }
        throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
    }
}
