package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;
/* loaded from: classes2.dex */
public final class LogEventDropped {

    /* renamed from: c  reason: collision with root package name */
    private static final LogEventDropped f16584c = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final long f16585a;

    /* renamed from: b  reason: collision with root package name */
    private final Reason f16586b;

    /* loaded from: classes2.dex */
    public enum Reason implements oc.a {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);
        
        private final int number_;

        Reason(int i10) {
            this.number_ = i10;
        }

        @Override // oc.a
        public int getNumber() {
            return this.number_;
        }
    }

    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private long f16587a = 0;

        /* renamed from: b  reason: collision with root package name */
        private Reason f16588b = Reason.REASON_UNKNOWN;

        a() {
        }

        public LogEventDropped a() {
            return new LogEventDropped(this.f16587a, this.f16588b);
        }

        public a b(long j10) {
            this.f16587a = j10;
            return this;
        }

        public a c(Reason reason) {
            this.f16588b = reason;
            return this;
        }
    }

    LogEventDropped(long j10, Reason reason) {
        this.f16585a = j10;
        this.f16586b = reason;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long a() {
        return this.f16585a;
    }

    @Protobuf(tag = 3)
    public Reason b() {
        return this.f16586b;
    }
}
