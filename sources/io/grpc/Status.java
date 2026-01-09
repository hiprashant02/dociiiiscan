package io.grpc;

import com.box.androidsdk.content.models.BoxItem;
import com.google.common.base.i;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import io.grpc.p0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public final class Status {

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f45237d = Boolean.parseBoolean(System.getProperty("io.grpc.Status.failOnEqualsForTest", TelemetryEventStrings.Value.FALSE));

    /* renamed from: e  reason: collision with root package name */
    private static final List<Status> f45238e = f();

    /* renamed from: f  reason: collision with root package name */
    public static final Status f45239f = Code.OK.toStatus();

    /* renamed from: g  reason: collision with root package name */
    public static final Status f45240g = Code.CANCELLED.toStatus();

    /* renamed from: h  reason: collision with root package name */
    public static final Status f45241h = Code.UNKNOWN.toStatus();

    /* renamed from: i  reason: collision with root package name */
    public static final Status f45242i = Code.INVALID_ARGUMENT.toStatus();

    /* renamed from: j  reason: collision with root package name */
    public static final Status f45243j = Code.DEADLINE_EXCEEDED.toStatus();

    /* renamed from: k  reason: collision with root package name */
    public static final Status f45244k = Code.NOT_FOUND.toStatus();

    /* renamed from: l  reason: collision with root package name */
    public static final Status f45245l = Code.ALREADY_EXISTS.toStatus();

    /* renamed from: m  reason: collision with root package name */
    public static final Status f45246m = Code.PERMISSION_DENIED.toStatus();

    /* renamed from: n  reason: collision with root package name */
    public static final Status f45247n = Code.UNAUTHENTICATED.toStatus();

    /* renamed from: o  reason: collision with root package name */
    public static final Status f45248o = Code.RESOURCE_EXHAUSTED.toStatus();

    /* renamed from: p  reason: collision with root package name */
    public static final Status f45249p = Code.FAILED_PRECONDITION.toStatus();

    /* renamed from: q  reason: collision with root package name */
    public static final Status f45250q = Code.ABORTED.toStatus();

    /* renamed from: r  reason: collision with root package name */
    public static final Status f45251r = Code.OUT_OF_RANGE.toStatus();

    /* renamed from: s  reason: collision with root package name */
    public static final Status f45252s = Code.UNIMPLEMENTED.toStatus();

    /* renamed from: t  reason: collision with root package name */
    public static final Status f45253t = Code.INTERNAL.toStatus();

    /* renamed from: u  reason: collision with root package name */
    public static final Status f45254u = Code.UNAVAILABLE.toStatus();

    /* renamed from: v  reason: collision with root package name */
    public static final Status f45255v = Code.DATA_LOSS.toStatus();

    /* renamed from: w  reason: collision with root package name */
    static final p0.g<Status> f45256w = p0.g.g("grpc-status", false, new b());

    /* renamed from: x  reason: collision with root package name */
    private static final p0.j<String> f45257x;

    /* renamed from: y  reason: collision with root package name */
    static final p0.g<String> f45258y;

    /* renamed from: a  reason: collision with root package name */
    private final Code f45259a;

    /* renamed from: b  reason: collision with root package name */
    private final String f45260b;

    /* renamed from: c  reason: collision with root package name */
    private final Throwable f45261c;

    /* loaded from: classes5.dex */
    public enum Code {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);
        
        private final int value;
        private final byte[] valueAscii;

        Code(int i10) {
            this.value = i10;
            this.valueAscii = Integer.toString(i10).getBytes(com.google.common.base.c.f18161a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] valueAscii() {
            return this.valueAscii;
        }

        public Status toStatus() {
            return (Status) Status.f45238e.get(this.value);
        }

        public int value() {
            return this.value;
        }
    }

    /* loaded from: classes5.dex */
    private static final class b implements p0.j<Status> {
        private b() {
        }

        @Override // io.grpc.p0.j
        /* renamed from: c */
        public Status b(byte[] bArr) {
            return Status.i(bArr);
        }

        @Override // io.grpc.p0.j
        /* renamed from: d */
        public byte[] a(Status status) {
            return status.m().valueAscii();
        }
    }

    /* loaded from: classes5.dex */
    private static final class c implements p0.j<String> {

        /* renamed from: a  reason: collision with root package name */
        private static final byte[] f45262a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

        private c() {
        }

        private static boolean c(byte b10) {
            if (b10 >= 32 && b10 < 126 && b10 != 37) {
                return false;
            }
            return true;
        }

        private static String e(byte[] bArr) {
            ByteBuffer allocate = ByteBuffer.allocate(bArr.length);
            int i10 = 0;
            while (i10 < bArr.length) {
                if (bArr[i10] == 37 && i10 + 2 < bArr.length) {
                    try {
                        allocate.put((byte) Integer.parseInt(new String(bArr, i10 + 1, 2, com.google.common.base.c.f18161a), 16));
                        i10 += 3;
                    } catch (NumberFormatException unused) {
                    }
                }
                allocate.put(bArr[i10]);
                i10++;
            }
            return new String(allocate.array(), 0, allocate.position(), com.google.common.base.c.f18163c);
        }

        private static byte[] g(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[((bArr.length - i10) * 3) + i10];
            if (i10 != 0) {
                System.arraycopy(bArr, 0, bArr2, 0, i10);
            }
            int i11 = i10;
            while (i10 < bArr.length) {
                byte b10 = bArr[i10];
                if (c(b10)) {
                    bArr2[i11] = 37;
                    byte[] bArr3 = f45262a;
                    bArr2[i11 + 1] = bArr3[(b10 >> 4) & 15];
                    bArr2[i11 + 2] = bArr3[b10 & 15];
                    i11 += 3;
                } else {
                    bArr2[i11] = b10;
                    i11++;
                }
                i10++;
            }
            return Arrays.copyOf(bArr2, i11);
        }

        @Override // io.grpc.p0.j
        /* renamed from: d */
        public String b(byte[] bArr) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                byte b10 = bArr[i10];
                if (b10 < 32 || b10 >= 126 || (b10 == 37 && i10 + 2 < bArr.length)) {
                    return e(bArr);
                }
            }
            return new String(bArr, 0);
        }

        @Override // io.grpc.p0.j
        /* renamed from: f */
        public byte[] a(String str) {
            byte[] bytes = str.getBytes(com.google.common.base.c.f18163c);
            for (int i10 = 0; i10 < bytes.length; i10++) {
                if (c(bytes[i10])) {
                    return g(bytes, i10);
                }
            }
            return bytes;
        }
    }

    static {
        c cVar = new c();
        f45257x = cVar;
        f45258y = p0.g.g("grpc-message", false, cVar);
    }

    private Status(Code code) {
        this(code, null, null);
    }

    private static List<Status> f() {
        Code[] values;
        Status status;
        TreeMap treeMap = new TreeMap();
        for (Code code : Code.values()) {
            if (((Status) treeMap.put(Integer.valueOf(code.value()), new Status(code))) != null) {
                throw new IllegalStateException("Code value duplication between " + status.m().name() + " & " + code.name());
            }
        }
        return Collections.unmodifiableList(new ArrayList(treeMap.values()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String g(Status status) {
        if (status.f45260b == null) {
            return status.f45259a.toString();
        }
        return status.f45259a + ": " + status.f45260b;
    }

    public static Status h(int i10) {
        if (i10 >= 0) {
            List<Status> list = f45238e;
            if (i10 <= list.size()) {
                return list.get(i10);
            }
        }
        Status status = f45241h;
        return status.q("Unknown code " + i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status i(byte[] bArr) {
        if (bArr.length == 1 && bArr[0] == 48) {
            return f45239f;
        }
        return j(bArr);
    }

    private static Status j(byte[] bArr) {
        byte b10;
        int length = bArr.length;
        char c10 = 1;
        int i10 = 0;
        if (length != 1) {
            if (length == 2 && (b10 = bArr[0]) >= 48 && b10 <= 57) {
                i10 = 0 + ((b10 - 48) * 10);
            }
            return f45241h.q("Unknown code " + new String(bArr, com.google.common.base.c.f18161a));
        }
        c10 = 0;
        byte b11 = bArr[c10];
        if (b11 >= 48 && b11 <= 57) {
            int i11 = i10 + (b11 - 48);
            List<Status> list = f45238e;
            if (i11 < list.size()) {
                return list.get(i11);
            }
        }
        return f45241h.q("Unknown code " + new String(bArr, com.google.common.base.c.f18161a));
    }

    public static Status k(Throwable th2) {
        for (Throwable th3 = (Throwable) com.google.common.base.o.o(th2, "t"); th3 != null; th3 = th3.getCause()) {
            if (th3 instanceof StatusException) {
                return ((StatusException) th3).a();
            }
            if (th3 instanceof StatusRuntimeException) {
                return ((StatusRuntimeException) th3).a();
            }
        }
        return f45241h.p(th2);
    }

    public StatusException c() {
        return new StatusException(this);
    }

    public StatusRuntimeException d() {
        return new StatusRuntimeException(this);
    }

    public Status e(String str) {
        if (str == null) {
            return this;
        }
        if (this.f45260b == null) {
            return new Status(this.f45259a, str, this.f45261c);
        }
        Code code = this.f45259a;
        return new Status(code, this.f45260b + "\n" + str, this.f45261c);
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public Throwable l() {
        return this.f45261c;
    }

    public Code m() {
        return this.f45259a;
    }

    public String n() {
        return this.f45260b;
    }

    public boolean o() {
        if (Code.OK == this.f45259a) {
            return true;
        }
        return false;
    }

    public Status p(Throwable th2) {
        if (com.google.common.base.k.a(this.f45261c, th2)) {
            return this;
        }
        return new Status(this.f45259a, this.f45260b, th2);
    }

    public Status q(String str) {
        if (com.google.common.base.k.a(this.f45260b, str)) {
            return this;
        }
        return new Status(this.f45259a, str, this.f45261c);
    }

    public String toString() {
        i.b d10 = com.google.common.base.i.c(this).d("code", this.f45259a.name()).d(BoxItem.FIELD_DESCRIPTION, this.f45260b);
        Throwable th2 = this.f45261c;
        String str = th2;
        if (th2 != null) {
            str = com.google.common.base.v.e(th2);
        }
        return d10.d("cause", str).toString();
    }

    private Status(Code code, String str, Throwable th2) {
        this.f45259a = (Code) com.google.common.base.o.o(code, "code");
        this.f45260b = str;
        this.f45261c = th2;
    }
}
