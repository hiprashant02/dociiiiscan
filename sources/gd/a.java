package gd;

import com.google.firebase.encoders.proto.Protobuf;
import com.google.firebase.messaging.i0;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
/* compiled from: MessagingClientEventExtension.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: b  reason: collision with root package name */
    private static final a f43755b = new C0549a().a();

    /* renamed from: a  reason: collision with root package name */
    private final MessagingClientEvent f43756a;

    /* compiled from: MessagingClientEventExtension.java */
    /* renamed from: gd.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0549a {

        /* renamed from: a  reason: collision with root package name */
        private MessagingClientEvent f43757a = null;

        C0549a() {
        }

        public a a() {
            return new a(this.f43757a);
        }

        public C0549a b(MessagingClientEvent messagingClientEvent) {
            this.f43757a = messagingClientEvent;
            return this;
        }
    }

    a(MessagingClientEvent messagingClientEvent) {
        this.f43756a = messagingClientEvent;
    }

    public static C0549a b() {
        return new C0549a();
    }

    @Protobuf(tag = 1)
    public MessagingClientEvent a() {
        return this.f43756a;
    }

    public byte[] c() {
        return i0.a(this);
    }
}
