package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.f0;
import com.google.protobuf.w;
import java.util.Iterator;
import java.util.Map;
/* compiled from: MessageSetSchema.java */
/* loaded from: classes2.dex */
final class x0<T> implements l1<T> {
    private final t0 defaultInstance;
    private final s<?> extensionSchema;
    private final boolean hasExtensions;
    private final t1<?, ?> unknownFieldSchema;

    private x0(t1<?, ?> t1Var, s<?> sVar, t0 t0Var) {
        this.unknownFieldSchema = t1Var;
        this.hasExtensions = sVar.hasExtensions(t0Var);
        this.extensionSchema = sVar;
        this.defaultInstance = t0Var;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(t1<UT, UB> t1Var, T t10) {
        return t1Var.getSerializedSizeAsMessageSet(t1Var.getFromMessage(t10));
    }

    private <UT, UB, ET extends w.c<ET>> void mergeFromHelper(t1<UT, UB> t1Var, s<ET> sVar, T t10, j1 j1Var, r rVar) {
        UB builderFromMessage = t1Var.getBuilderFromMessage(t10);
        w<ET> mutableExtensions = sVar.getMutableExtensions(t10);
        do {
            try {
                if (j1Var.getFieldNumber() == Integer.MAX_VALUE) {
                    return;
                }
            } finally {
                t1Var.setBuilderToMessage(t10, builderFromMessage);
            }
        } while (parseMessageSetItemOrUnknownField(j1Var, rVar, sVar, mutableExtensions, t1Var, builderFromMessage));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> x0<T> newSchema(t1<?, ?> t1Var, s<?> sVar, t0 t0Var) {
        return new x0<>(t1Var, sVar, t0Var);
    }

    private <UT, UB, ET extends w.c<ET>> boolean parseMessageSetItemOrUnknownField(j1 j1Var, r rVar, s<ET> sVar, w<ET> wVar, t1<UT, UB> t1Var, UB ub2) {
        int tag = j1Var.getTag();
        int i10 = 0;
        if (tag != WireFormat.MESSAGE_SET_ITEM_TAG) {
            if (WireFormat.getTagWireType(tag) == 2) {
                Object findExtensionByNumber = sVar.findExtensionByNumber(rVar, this.defaultInstance, WireFormat.getTagFieldNumber(tag));
                if (findExtensionByNumber != null) {
                    sVar.parseLengthPrefixedMessageSetItem(j1Var, findExtensionByNumber, rVar, wVar);
                    return true;
                }
                return t1Var.mergeOneFieldFrom(ub2, j1Var, 0);
            }
            return j1Var.skipField();
        }
        Object obj = null;
        k kVar = null;
        while (j1Var.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = j1Var.getTag();
            if (tag2 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                i10 = j1Var.readUInt32();
                obj = sVar.findExtensionByNumber(rVar, this.defaultInstance, i10);
            } else if (tag2 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                if (obj != null) {
                    sVar.parseLengthPrefixedMessageSetItem(j1Var, obj, rVar, wVar);
                } else {
                    kVar = j1Var.readBytes();
                }
            } else if (!j1Var.skipField()) {
                break;
            }
        }
        if (j1Var.getTag() == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
            if (kVar != null) {
                if (obj != null) {
                    sVar.parseMessageSetItem(kVar, obj, rVar, wVar);
                } else {
                    t1Var.addLengthDelimited(ub2, i10, kVar);
                }
            }
            return true;
        }
        throw InvalidProtocolBufferException.invalidEndTag();
    }

    private <UT, UB> void writeUnknownFieldsHelper(t1<UT, UB> t1Var, T t10, Writer writer) {
        t1Var.writeAsMessageSetTo(t1Var.getFromMessage(t10), writer);
    }

    @Override // com.google.protobuf.l1
    public boolean equals(T t10, T t11) {
        if (!this.unknownFieldSchema.getFromMessage(t10).equals(this.unknownFieldSchema.getFromMessage(t11))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(t10).equals(this.extensionSchema.getExtensions(t11));
        }
        return true;
    }

    @Override // com.google.protobuf.l1
    public int getSerializedSize(T t10) {
        int unknownFieldsSerializedSize = getUnknownFieldsSerializedSize(this.unknownFieldSchema, t10) + 0;
        if (this.hasExtensions) {
            return unknownFieldsSerializedSize + this.extensionSchema.getExtensions(t10).getMessageSetSerializedSize();
        }
        return unknownFieldsSerializedSize;
    }

    @Override // com.google.protobuf.l1
    public int hashCode(T t10) {
        int hashCode = this.unknownFieldSchema.getFromMessage(t10).hashCode();
        if (this.hasExtensions) {
            return (hashCode * 53) + this.extensionSchema.getExtensions(t10).hashCode();
        }
        return hashCode;
    }

    @Override // com.google.protobuf.l1
    public final boolean isInitialized(T t10) {
        return this.extensionSchema.getExtensions(t10).isInitialized();
    }

    @Override // com.google.protobuf.l1
    public void makeImmutable(T t10) {
        this.unknownFieldSchema.makeImmutable(t10);
        this.extensionSchema.makeImmutable(t10);
    }

    @Override // com.google.protobuf.l1
    public void mergeFrom(T t10, T t11) {
        n1.mergeUnknownFields(this.unknownFieldSchema, t10, t11);
        if (this.hasExtensions) {
            n1.mergeExtensions(this.extensionSchema, t10, t11);
        }
    }

    @Override // com.google.protobuf.l1
    public T newInstance() {
        t0 t0Var = this.defaultInstance;
        if (t0Var instanceof GeneratedMessageLite) {
            return (T) ((GeneratedMessageLite) t0Var).newMutableInstance();
        }
        return (T) t0Var.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.l1
    public void writeTo(T t10, Writer writer) {
        Iterator<Map.Entry<?, Object>> it2 = this.extensionSchema.getExtensions(t10).iterator();
        while (it2.hasNext()) {
            Map.Entry<?, Object> next = it2.next();
            w.c cVar = (w.c) next.getKey();
            if (cVar.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !cVar.isRepeated() && !cVar.isPacked()) {
                if (next instanceof f0.b) {
                    writer.writeMessageSetItem(cVar.getNumber(), ((f0.b) next).getField().toByteString());
                } else {
                    writer.writeMessageSetItem(cVar.getNumber(), next.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        writeUnknownFieldsHelper(this.unknownFieldSchema, t10, writer);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb A[EDGE_INSN: B:57:0x00cb->B:34:0x00cb ?: BREAK  , SYNTHETIC] */
    @Override // com.google.protobuf.l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mergeFrom(T r11, byte[] r12, int r13, int r14, com.google.protobuf.g.b r15) {
        /*
            r10 = this;
            r0 = r11
            com.google.protobuf.GeneratedMessageLite r0 = (com.google.protobuf.GeneratedMessageLite) r0
            com.google.protobuf.u1 r1 = r0.unknownFields
            com.google.protobuf.u1 r2 = com.google.protobuf.u1.getDefaultInstance()
            if (r1 != r2) goto L11
            com.google.protobuf.u1 r1 = com.google.protobuf.u1.newInstance()
            r0.unknownFields = r1
        L11:
            com.google.protobuf.GeneratedMessageLite$d r11 = (com.google.protobuf.GeneratedMessageLite.d) r11
            com.google.protobuf.w r11 = r11.ensureExtensionsAreMutable()
            r0 = 0
            r2 = r0
        L19:
            if (r13 >= r14) goto Ld7
            int r4 = com.google.protobuf.g.decodeVarint32(r12, r13, r15)
            int r13 = r15.int1
            int r3 = com.google.protobuf.WireFormat.MESSAGE_SET_ITEM_TAG
            r5 = 2
            if (r13 == r3) goto L6b
            int r3 = com.google.protobuf.WireFormat.getTagWireType(r13)
            if (r3 != r5) goto L66
            com.google.protobuf.s<?> r2 = r10.extensionSchema
            com.google.protobuf.r r3 = r15.extensionRegistry
            com.google.protobuf.t0 r5 = r10.defaultInstance
            int r6 = com.google.protobuf.WireFormat.getTagFieldNumber(r13)
            java.lang.Object r2 = r2.findExtensionByNumber(r3, r5, r6)
            r8 = r2
            com.google.protobuf.GeneratedMessageLite$g r8 = (com.google.protobuf.GeneratedMessageLite.g) r8
            if (r8 == 0) goto L5b
            com.google.protobuf.f1 r13 = com.google.protobuf.f1.getInstance()
            com.google.protobuf.t0 r2 = r8.getMessageDefaultInstance()
            java.lang.Class r2 = r2.getClass()
            com.google.protobuf.l1 r13 = r13.schemaFor(r2)
            int r13 = com.google.protobuf.g.decodeMessageField(r13, r12, r4, r14, r15)
            com.google.protobuf.GeneratedMessageLite$f r2 = r8.descriptor
            java.lang.Object r3 = r15.object1
            r11.setField(r2, r3)
            goto L64
        L5b:
            r2 = r13
            r3 = r12
            r5 = r14
            r6 = r1
            r7 = r15
            int r13 = com.google.protobuf.g.decodeUnknownField(r2, r3, r4, r5, r6, r7)
        L64:
            r2 = r8
            goto L19
        L66:
            int r13 = com.google.protobuf.g.skipField(r13, r12, r4, r14, r15)
            goto L19
        L6b:
            r13 = 0
            r3 = r0
        L6d:
            if (r4 >= r14) goto Lcb
            int r4 = com.google.protobuf.g.decodeVarint32(r12, r4, r15)
            int r6 = r15.int1
            int r7 = com.google.protobuf.WireFormat.getTagFieldNumber(r6)
            int r8 = com.google.protobuf.WireFormat.getTagWireType(r6)
            if (r7 == r5) goto Lac
            r9 = 3
            if (r7 == r9) goto L83
            goto Lc1
        L83:
            if (r2 == 0) goto La1
            com.google.protobuf.f1 r6 = com.google.protobuf.f1.getInstance()
            com.google.protobuf.t0 r7 = r2.getMessageDefaultInstance()
            java.lang.Class r7 = r7.getClass()
            com.google.protobuf.l1 r6 = r6.schemaFor(r7)
            int r4 = com.google.protobuf.g.decodeMessageField(r6, r12, r4, r14, r15)
            com.google.protobuf.GeneratedMessageLite$f r6 = r2.descriptor
            java.lang.Object r7 = r15.object1
            r11.setField(r6, r7)
            goto L6d
        La1:
            if (r8 != r5) goto Lc1
            int r4 = com.google.protobuf.g.decodeBytes(r12, r4, r15)
            java.lang.Object r3 = r15.object1
            com.google.protobuf.k r3 = (com.google.protobuf.k) r3
            goto L6d
        Lac:
            if (r8 != 0) goto Lc1
            int r4 = com.google.protobuf.g.decodeVarint32(r12, r4, r15)
            int r13 = r15.int1
            com.google.protobuf.s<?> r2 = r10.extensionSchema
            com.google.protobuf.r r6 = r15.extensionRegistry
            com.google.protobuf.t0 r7 = r10.defaultInstance
            java.lang.Object r2 = r2.findExtensionByNumber(r6, r7, r13)
            com.google.protobuf.GeneratedMessageLite$g r2 = (com.google.protobuf.GeneratedMessageLite.g) r2
            goto L6d
        Lc1:
            int r7 = com.google.protobuf.WireFormat.MESSAGE_SET_ITEM_END_TAG
            if (r6 != r7) goto Lc6
            goto Lcb
        Lc6:
            int r4 = com.google.protobuf.g.skipField(r6, r12, r4, r14, r15)
            goto L6d
        Lcb:
            if (r3 == 0) goto Ld4
            int r13 = com.google.protobuf.WireFormat.makeTag(r13, r5)
            r1.storeField(r13, r3)
        Ld4:
            r13 = r4
            goto L19
        Ld7:
            if (r13 != r14) goto Lda
            return
        Lda:
            com.google.protobuf.InvalidProtocolBufferException r11 = com.google.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x0.mergeFrom(java.lang.Object, byte[], int, int, com.google.protobuf.g$b):void");
    }

    @Override // com.google.protobuf.l1
    public void mergeFrom(T t10, j1 j1Var, r rVar) {
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, t10, j1Var, rVar);
    }
}
