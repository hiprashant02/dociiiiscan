package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.proto.Protobuf;
import java.lang.annotation.Annotation;
/* compiled from: AtProtobuf.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private int f18601a;

    /* renamed from: b  reason: collision with root package name */
    private Protobuf.IntEncoding f18602b = Protobuf.IntEncoding.DEFAULT;

    /* compiled from: AtProtobuf.java */
    /* renamed from: com.google.firebase.encoders.proto.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static final class C0359a implements Protobuf {

        /* renamed from: a  reason: collision with root package name */
        private final int f18603a;

        /* renamed from: b  reason: collision with root package name */
        private final Protobuf.IntEncoding f18604b;

        C0359a(int i10, Protobuf.IntEncoding intEncoding) {
            this.f18603a = i10;
            this.f18604b = intEncoding;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return Protobuf.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Protobuf)) {
                return false;
            }
            Protobuf protobuf = (Protobuf) obj;
            if (this.f18603a == protobuf.tag() && this.f18604b.equals(protobuf.intEncoding())) {
                return true;
            }
            return false;
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f18603a) + (this.f18604b.hashCode() ^ 2041407134);
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public Protobuf.IntEncoding intEncoding() {
            return this.f18604b;
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public int tag() {
            return this.f18603a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f18603a + "intEncoding=" + this.f18604b + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public Protobuf a() {
        return new C0359a(this.f18601a, this.f18602b);
    }

    public a c(int i10) {
        this.f18601a = i10;
        return this;
    }
}
