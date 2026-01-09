package com.google.firebase.firestore.proto;

import com.google.firestore.v1.Target;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.d1;
import com.google.protobuf.k;
import com.google.protobuf.r1;
import com.google.protobuf.u0;
/* loaded from: classes2.dex */
public final class Target extends GeneratedMessageLite<Target, b> implements u0 {
    private static final Target DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 6;
    public static final int LAST_LIMBO_FREE_SNAPSHOT_VERSION_FIELD_NUMBER = 7;
    public static final int LAST_LISTEN_SEQUENCE_NUMBER_FIELD_NUMBER = 4;
    private static volatile d1<Target> PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 5;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 3;
    public static final int SNAPSHOT_VERSION_FIELD_NUMBER = 2;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    private r1 lastLimboFreeSnapshotVersion_;
    private long lastListenSequenceNumber_;
    private r1 snapshotVersion_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private k resumeToken_ = k.EMPTY;

    /* loaded from: classes2.dex */
    public enum TargetTypeCase {
        QUERY(5),
        DOCUMENTS(6),
        TARGETTYPE_NOT_SET(0);
        
        private final int value;

        TargetTypeCase(int i10) {
            this.value = i10;
        }

        public static TargetTypeCase forNumber(int i10) {
            if (i10 != 0) {
                if (i10 != 5) {
                    if (i10 != 6) {
                        return null;
                    }
                    return DOCUMENTS;
                }
                return QUERY;
            }
            return TARGETTYPE_NOT_SET;
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static TargetTypeCase valueOf(int i10) {
            return forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19143a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f19143a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19143a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19143a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19143a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19143a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19143a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19143a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends GeneratedMessageLite.b<Target, b> implements u0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b b() {
            copyOnWrite();
            ((Target) this.instance).k();
            return this;
        }

        public b c(Target.c cVar) {
            copyOnWrite();
            ((Target) this.instance).v(cVar);
            return this;
        }

        public b d(r1 r1Var) {
            copyOnWrite();
            ((Target) this.instance).w(r1Var);
            return this;
        }

        public b e(long j10) {
            copyOnWrite();
            ((Target) this.instance).x(j10);
            return this;
        }

        public b g(Target.QueryTarget queryTarget) {
            copyOnWrite();
            ((Target) this.instance).y(queryTarget);
            return this;
        }

        public b h(k kVar) {
            copyOnWrite();
            ((Target) this.instance).z(kVar);
            return this;
        }

        public b i(r1 r1Var) {
            copyOnWrite();
            ((Target) this.instance).A(r1Var);
            return this;
        }

        public b j(int i10) {
            copyOnWrite();
            ((Target) this.instance).B(i10);
            return this;
        }

        private b() {
            super(Target.DEFAULT_INSTANCE);
        }
    }

    static {
        Target target = new Target();
        DEFAULT_INSTANCE = target;
        GeneratedMessageLite.registerDefaultInstance(Target.class, target);
    }

    private Target() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(r1 r1Var) {
        r1Var.getClass();
        this.snapshotVersion_ = r1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(int i10) {
        this.targetId_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.lastLimboFreeSnapshotVersion_ = null;
    }

    public static b t() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Target u(byte[] bArr) {
        return (Target) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(Target.c cVar) {
        cVar.getClass();
        this.targetType_ = cVar;
        this.targetTypeCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(r1 r1Var) {
        r1Var.getClass();
        this.lastLimboFreeSnapshotVersion_ = r1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(long j10) {
        this.lastListenSequenceNumber_ = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(Target.QueryTarget queryTarget) {
        queryTarget.getClass();
        this.targetType_ = queryTarget;
        this.targetTypeCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(k kVar) {
        kVar.getClass();
        this.resumeToken_ = kVar;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f19143a[methodToInvoke.ordinal()]) {
            case 1:
                return new Target();
            case 2:
                return new b(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0002\t\u0003\n\u0004\u0002\u0005<\u0000\u0006<\u0000\u0007\t", new Object[]{"targetType_", "targetTypeCase_", "targetId_", "snapshotVersion_", "resumeToken_", "lastListenSequenceNumber_", Target.QueryTarget.class, Target.c.class, "lastLimboFreeSnapshotVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d1<Target> d1Var = PARSER;
                if (d1Var == null) {
                    synchronized (Target.class) {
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

    public Target.c l() {
        if (this.targetTypeCase_ == 6) {
            return (Target.c) this.targetType_;
        }
        return Target.c.f();
    }

    public r1 m() {
        r1 r1Var = this.lastLimboFreeSnapshotVersion_;
        if (r1Var == null) {
            return r1.getDefaultInstance();
        }
        return r1Var;
    }

    public long n() {
        return this.lastListenSequenceNumber_;
    }

    public Target.QueryTarget o() {
        if (this.targetTypeCase_ == 5) {
            return (Target.QueryTarget) this.targetType_;
        }
        return Target.QueryTarget.e();
    }

    public k p() {
        return this.resumeToken_;
    }

    public r1 q() {
        r1 r1Var = this.snapshotVersion_;
        if (r1Var == null) {
            return r1.getDefaultInstance();
        }
        return r1Var;
    }

    public int r() {
        return this.targetId_;
    }

    public TargetTypeCase s() {
        return TargetTypeCase.forNumber(this.targetTypeCase_);
    }
}
