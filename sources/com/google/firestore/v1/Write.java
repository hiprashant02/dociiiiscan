package com.google.firestore.v1;

import com.google.firestore.v1.DocumentTransform;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.c0;
import com.google.protobuf.d1;
import com.google.protobuf.u0;
import java.util.List;
/* loaded from: classes2.dex */
public final class Write extends GeneratedMessageLite<Write, b> implements u0 {
    public static final int CURRENT_DOCUMENT_FIELD_NUMBER = 4;
    private static final Write DEFAULT_INSTANCE;
    public static final int DELETE_FIELD_NUMBER = 2;
    private static volatile d1<Write> PARSER = null;
    public static final int TRANSFORM_FIELD_NUMBER = 6;
    public static final int UPDATE_FIELD_NUMBER = 1;
    public static final int UPDATE_MASK_FIELD_NUMBER = 3;
    public static final int UPDATE_TRANSFORMS_FIELD_NUMBER = 7;
    public static final int VERIFY_FIELD_NUMBER = 5;
    private Precondition currentDocument_;
    private Object operation_;
    private f updateMask_;
    private int operationCase_ = 0;
    private c0.i<DocumentTransform.FieldTransform> updateTransforms_ = GeneratedMessageLite.emptyProtobufList();

    /* loaded from: classes2.dex */
    public enum OperationCase {
        UPDATE(1),
        DELETE(2),
        VERIFY(5),
        TRANSFORM(6),
        OPERATION_NOT_SET(0);
        
        private final int value;

        OperationCase(int i10) {
            this.value = i10;
        }

        public static OperationCase forNumber(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 5) {
                            if (i10 != 6) {
                                return null;
                            }
                            return TRANSFORM;
                        }
                        return VERIFY;
                    }
                    return DELETE;
                }
                return UPDATE;
            }
            return OPERATION_NOT_SET;
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static OperationCase valueOf(int i10) {
            return forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19853a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f19853a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19853a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19853a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19853a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19853a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19853a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19853a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends GeneratedMessageLite.b<Write, b> implements u0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b b(DocumentTransform.FieldTransform fieldTransform) {
            copyOnWrite();
            ((Write) this.instance).i(fieldTransform);
            return this;
        }

        public b c(Precondition precondition) {
            copyOnWrite();
            ((Write) this.instance).z(precondition);
            return this;
        }

        public b d(String str) {
            copyOnWrite();
            ((Write) this.instance).A(str);
            return this;
        }

        public b e(c cVar) {
            copyOnWrite();
            ((Write) this.instance).B(cVar);
            return this;
        }

        public b g(f fVar) {
            copyOnWrite();
            ((Write) this.instance).C(fVar);
            return this;
        }

        public b h(String str) {
            copyOnWrite();
            ((Write) this.instance).D(str);
            return this;
        }

        private b() {
            super(Write.DEFAULT_INSTANCE);
        }
    }

    static {
        Write write = new Write();
        DEFAULT_INSTANCE = write;
        GeneratedMessageLite.registerDefaultInstance(Write.class, write);
    }

    private Write() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(String str) {
        str.getClass();
        this.operationCase_ = 2;
        this.operation_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(c cVar) {
        cVar.getClass();
        this.operation_ = cVar;
        this.operationCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(f fVar) {
        fVar.getClass();
        this.updateMask_ = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(String str) {
        str.getClass();
        this.operationCase_ = 5;
        this.operation_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(DocumentTransform.FieldTransform fieldTransform) {
        fieldTransform.getClass();
        j();
        this.updateTransforms_.add(fieldTransform);
    }

    private void j() {
        c0.i<DocumentTransform.FieldTransform> iVar = this.updateTransforms_;
        if (!iVar.isModifiable()) {
            this.updateTransforms_ = GeneratedMessageLite.mutableCopy(iVar);
        }
    }

    public static b w() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static b x(Write write) {
        return DEFAULT_INSTANCE.createBuilder(write);
    }

    public static Write y(byte[] bArr) {
        return (Write) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(Precondition precondition) {
        precondition.getClass();
        this.currentDocument_ = precondition;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f19853a[methodToInvoke.ordinal()]) {
            case 1:
                return new Write();
            case 2:
                return new b(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003\t\u0004\t\u0005Ȼ\u0000\u0006<\u0000\u0007\u001b", new Object[]{"operation_", "operationCase_", c.class, "updateMask_", "currentDocument_", DocumentTransform.class, "updateTransforms_", DocumentTransform.FieldTransform.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d1<Write> d1Var = PARSER;
                if (d1Var == null) {
                    synchronized (Write.class) {
                        d1Var = PARSER;
                        if (d1Var == null) {
                            d1Var = new GeneratedMessageLite.c<>(DEFAULT_INSTANCE);
                            PARSER = d1Var;
                        }
                    }
                }
                return d1Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public Precondition k() {
        Precondition precondition = this.currentDocument_;
        if (precondition == null) {
            return Precondition.f();
        }
        return precondition;
    }

    public String l() {
        if (this.operationCase_ == 2) {
            return (String) this.operation_;
        }
        return "";
    }

    public OperationCase m() {
        return OperationCase.forNumber(this.operationCase_);
    }

    public DocumentTransform n() {
        if (this.operationCase_ == 6) {
            return (DocumentTransform) this.operation_;
        }
        return DocumentTransform.c();
    }

    public c o() {
        if (this.operationCase_ == 1) {
            return (c) this.operation_;
        }
        return c.f();
    }

    public f p() {
        f fVar = this.updateMask_;
        if (fVar == null) {
            return f.f();
        }
        return fVar;
    }

    public List<DocumentTransform.FieldTransform> q() {
        return this.updateTransforms_;
    }

    public String r() {
        if (this.operationCase_ == 5) {
            return (String) this.operation_;
        }
        return "";
    }

    public boolean s() {
        if (this.currentDocument_ != null) {
            return true;
        }
        return false;
    }

    public boolean t() {
        if (this.operationCase_ == 6) {
            return true;
        }
        return false;
    }

    public boolean u() {
        if (this.operationCase_ == 1) {
            return true;
        }
        return false;
    }

    public boolean v() {
        if (this.updateMask_ != null) {
            return true;
        }
        return false;
    }
}
