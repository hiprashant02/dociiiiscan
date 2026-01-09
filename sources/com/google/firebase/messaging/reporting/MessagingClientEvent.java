package com.google.firebase.messaging.reporting;

import com.google.firebase.encoders.proto.Protobuf;
/* loaded from: classes2.dex */
public final class MessagingClientEvent {

    /* renamed from: p  reason: collision with root package name */
    private static final MessagingClientEvent f19591p = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final long f19592a;

    /* renamed from: b  reason: collision with root package name */
    private final String f19593b;

    /* renamed from: c  reason: collision with root package name */
    private final String f19594c;

    /* renamed from: d  reason: collision with root package name */
    private final MessageType f19595d;

    /* renamed from: e  reason: collision with root package name */
    private final SDKPlatform f19596e;

    /* renamed from: f  reason: collision with root package name */
    private final String f19597f;

    /* renamed from: g  reason: collision with root package name */
    private final String f19598g;

    /* renamed from: h  reason: collision with root package name */
    private final int f19599h;

    /* renamed from: i  reason: collision with root package name */
    private final int f19600i;

    /* renamed from: j  reason: collision with root package name */
    private final String f19601j;

    /* renamed from: k  reason: collision with root package name */
    private final long f19602k;

    /* renamed from: l  reason: collision with root package name */
    private final Event f19603l;

    /* renamed from: m  reason: collision with root package name */
    private final String f19604m;

    /* renamed from: n  reason: collision with root package name */
    private final long f19605n;

    /* renamed from: o  reason: collision with root package name */
    private final String f19606o;

    /* loaded from: classes2.dex */
    public enum Event implements oc.a {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);
        
        private final int number_;

        Event(int i10) {
            this.number_ = i10;
        }

        @Override // oc.a
        public int getNumber() {
            return this.number_;
        }
    }

    /* loaded from: classes2.dex */
    public enum MessageType implements oc.a {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);
        
        private final int number_;

        MessageType(int i10) {
            this.number_ = i10;
        }

        @Override // oc.a
        public int getNumber() {
            return this.number_;
        }
    }

    /* loaded from: classes2.dex */
    public enum SDKPlatform implements oc.a {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);
        
        private final int number_;

        SDKPlatform(int i10) {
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
        private long f19607a = 0;

        /* renamed from: b  reason: collision with root package name */
        private String f19608b = "";

        /* renamed from: c  reason: collision with root package name */
        private String f19609c = "";

        /* renamed from: d  reason: collision with root package name */
        private MessageType f19610d = MessageType.UNKNOWN;

        /* renamed from: e  reason: collision with root package name */
        private SDKPlatform f19611e = SDKPlatform.UNKNOWN_OS;

        /* renamed from: f  reason: collision with root package name */
        private String f19612f = "";

        /* renamed from: g  reason: collision with root package name */
        private String f19613g = "";

        /* renamed from: h  reason: collision with root package name */
        private int f19614h = 0;

        /* renamed from: i  reason: collision with root package name */
        private int f19615i = 0;

        /* renamed from: j  reason: collision with root package name */
        private String f19616j = "";

        /* renamed from: k  reason: collision with root package name */
        private long f19617k = 0;

        /* renamed from: l  reason: collision with root package name */
        private Event f19618l = Event.UNKNOWN_EVENT;

        /* renamed from: m  reason: collision with root package name */
        private String f19619m = "";

        /* renamed from: n  reason: collision with root package name */
        private long f19620n = 0;

        /* renamed from: o  reason: collision with root package name */
        private String f19621o = "";

        a() {
        }

        public MessagingClientEvent a() {
            return new MessagingClientEvent(this.f19607a, this.f19608b, this.f19609c, this.f19610d, this.f19611e, this.f19612f, this.f19613g, this.f19614h, this.f19615i, this.f19616j, this.f19617k, this.f19618l, this.f19619m, this.f19620n, this.f19621o);
        }

        public a b(String str) {
            this.f19619m = str;
            return this;
        }

        public a c(String str) {
            this.f19613g = str;
            return this;
        }

        public a d(String str) {
            this.f19621o = str;
            return this;
        }

        public a e(Event event) {
            this.f19618l = event;
            return this;
        }

        public a f(String str) {
            this.f19609c = str;
            return this;
        }

        public a g(String str) {
            this.f19608b = str;
            return this;
        }

        public a h(MessageType messageType) {
            this.f19610d = messageType;
            return this;
        }

        public a i(String str) {
            this.f19612f = str;
            return this;
        }

        public a j(long j10) {
            this.f19607a = j10;
            return this;
        }

        public a k(SDKPlatform sDKPlatform) {
            this.f19611e = sDKPlatform;
            return this;
        }

        public a l(String str) {
            this.f19616j = str;
            return this;
        }

        public a m(int i10) {
            this.f19615i = i10;
            return this;
        }
    }

    MessagingClientEvent(long j10, String str, String str2, MessageType messageType, SDKPlatform sDKPlatform, String str3, String str4, int i10, int i11, String str5, long j11, Event event, String str6, long j12, String str7) {
        this.f19592a = j10;
        this.f19593b = str;
        this.f19594c = str2;
        this.f19595d = messageType;
        this.f19596e = sDKPlatform;
        this.f19597f = str3;
        this.f19598g = str4;
        this.f19599h = i10;
        this.f19600i = i11;
        this.f19601j = str5;
        this.f19602k = j11;
        this.f19603l = event;
        this.f19604m = str6;
        this.f19605n = j12;
        this.f19606o = str7;
    }

    public static a p() {
        return new a();
    }

    @Protobuf(tag = 13)
    public String a() {
        return this.f19604m;
    }

    @Protobuf(tag = 11)
    public long b() {
        return this.f19602k;
    }

    @Protobuf(tag = 14)
    public long c() {
        return this.f19605n;
    }

    @Protobuf(tag = 7)
    public String d() {
        return this.f19598g;
    }

    @Protobuf(tag = 15)
    public String e() {
        return this.f19606o;
    }

    @Protobuf(tag = 12)
    public Event f() {
        return this.f19603l;
    }

    @Protobuf(tag = 3)
    public String g() {
        return this.f19594c;
    }

    @Protobuf(tag = 2)
    public String h() {
        return this.f19593b;
    }

    @Protobuf(tag = 4)
    public MessageType i() {
        return this.f19595d;
    }

    @Protobuf(tag = 6)
    public String j() {
        return this.f19597f;
    }

    @Protobuf(tag = 8)
    public int k() {
        return this.f19599h;
    }

    @Protobuf(tag = 1)
    public long l() {
        return this.f19592a;
    }

    @Protobuf(tag = 5)
    public SDKPlatform m() {
        return this.f19596e;
    }

    @Protobuf(tag = 10)
    public String n() {
        return this.f19601j;
    }

    @Protobuf(tag = 9)
    public int o() {
        return this.f19600i;
    }
}
