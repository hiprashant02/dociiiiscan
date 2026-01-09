package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: StructuralMessageInfo.java */
/* loaded from: classes2.dex */
final class p1 implements r0 {
    private final int[] checkInitialized;
    private final t0 defaultInstance;
    private final v[] fields;
    private final boolean messageSetWireFormat;
    private final ProtoSyntax syntax;

    p1(ProtoSyntax protoSyntax, boolean z10, int[] iArr, v[] vVarArr, Object obj) {
        this.syntax = protoSyntax;
        this.messageSetWireFormat = z10;
        this.checkInitialized = iArr;
        this.fields = vVarArr;
        this.defaultInstance = (t0) c0.checkNotNull(obj, "defaultInstance");
    }

    public static a newBuilder() {
        return new a();
    }

    public int[] getCheckInitialized() {
        return this.checkInitialized;
    }

    @Override // com.google.protobuf.r0
    public t0 getDefaultInstance() {
        return this.defaultInstance;
    }

    public v[] getFields() {
        return this.fields;
    }

    @Override // com.google.protobuf.r0
    public ProtoSyntax getSyntax() {
        return this.syntax;
    }

    @Override // com.google.protobuf.r0
    public boolean isMessageSetWireFormat() {
        return this.messageSetWireFormat;
    }

    public static a newBuilder(int i10) {
        return new a(i10);
    }

    /* compiled from: StructuralMessageInfo.java */
    /* loaded from: classes2.dex */
    public static final class a {
        private int[] checkInitialized;
        private Object defaultInstance;
        private final List<v> fields;
        private boolean messageSetWireFormat;
        private ProtoSyntax syntax;
        private boolean wasBuilt;

        public a() {
            this.checkInitialized = null;
            this.fields = new ArrayList();
        }

        public p1 build() {
            if (!this.wasBuilt) {
                if (this.syntax != null) {
                    this.wasBuilt = true;
                    Collections.sort(this.fields);
                    return new p1(this.syntax, this.messageSetWireFormat, this.checkInitialized, (v[]) this.fields.toArray(new v[0]), this.defaultInstance);
                }
                throw new IllegalStateException("Must specify a proto syntax");
            }
            throw new IllegalStateException("Builder can only build once");
        }

        public void withCheckInitialized(int[] iArr) {
            this.checkInitialized = iArr;
        }

        public void withDefaultInstance(Object obj) {
            this.defaultInstance = obj;
        }

        public void withField(v vVar) {
            if (!this.wasBuilt) {
                this.fields.add(vVar);
                return;
            }
            throw new IllegalStateException("Builder can only build once");
        }

        public void withMessageSetWireFormat(boolean z10) {
            this.messageSetWireFormat = z10;
        }

        public void withSyntax(ProtoSyntax protoSyntax) {
            this.syntax = (ProtoSyntax) c0.checkNotNull(protoSyntax, "syntax");
        }

        public a(int i10) {
            this.checkInitialized = null;
            this.fields = new ArrayList(i10);
        }
    }
}
