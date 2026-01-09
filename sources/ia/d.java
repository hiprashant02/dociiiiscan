package ia;

import com.google.android.datatransport.Priority;
import ia.o;
import java.util.Arrays;
/* compiled from: AutoValue_TransportContext.java */
/* loaded from: classes2.dex */
final class d extends o {

    /* renamed from: a  reason: collision with root package name */
    private final String f45096a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f45097b;

    /* renamed from: c  reason: collision with root package name */
    private final Priority f45098c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoValue_TransportContext.java */
    /* loaded from: classes2.dex */
    public static final class b extends o.a {

        /* renamed from: a  reason: collision with root package name */
        private String f45099a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f45100b;

        /* renamed from: c  reason: collision with root package name */
        private Priority f45101c;

        @Override // ia.o.a
        public o a() {
            String str = "";
            if (this.f45099a == null) {
                str = " backendName";
            }
            if (this.f45101c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f45099a, this.f45100b, this.f45101c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ia.o.a
        public o.a b(String str) {
            if (str != null) {
                this.f45099a = str;
                return this;
            }
            throw new NullPointerException("Null backendName");
        }

        @Override // ia.o.a
        public o.a c(byte[] bArr) {
            this.f45100b = bArr;
            return this;
        }

        @Override // ia.o.a
        public o.a d(Priority priority) {
            if (priority != null) {
                this.f45101c = priority;
                return this;
            }
            throw new NullPointerException("Null priority");
        }
    }

    @Override // ia.o
    public String b() {
        return this.f45096a;
    }

    @Override // ia.o
    public byte[] c() {
        return this.f45097b;
    }

    @Override // ia.o
    public Priority d() {
        return this.f45098c;
    }

    public boolean equals(Object obj) {
        byte[] c10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f45096a.equals(oVar.b())) {
            byte[] bArr = this.f45097b;
            if (oVar instanceof d) {
                c10 = ((d) oVar).f45097b;
            } else {
                c10 = oVar.c();
            }
            if (Arrays.equals(bArr, c10) && this.f45098c.equals(oVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f45096a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f45097b)) * 1000003) ^ this.f45098c.hashCode();
    }

    private d(String str, byte[] bArr, Priority priority) {
        this.f45096a = str;
        this.f45097b = bArr;
        this.f45098c = priority;
    }
}
