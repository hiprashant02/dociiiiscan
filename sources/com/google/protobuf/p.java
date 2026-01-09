package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.t0;
/* compiled from: ExtensionLite.java */
/* loaded from: classes2.dex */
public abstract class p<ContainingType extends t0, Type> {
    public abstract Type getDefaultValue();

    public abstract WireFormat.FieldType getLiteType();

    public abstract t0 getMessageDefaultInstance();

    public abstract int getNumber();

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isLite() {
        return true;
    }

    public abstract boolean isRepeated();
}
