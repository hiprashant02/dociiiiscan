package androidx.media;

import java.util.Arrays;
/* loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a  reason: collision with root package name */
    int f5843a = 0;

    /* renamed from: b  reason: collision with root package name */
    int f5844b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f5845c = 0;

    /* renamed from: d  reason: collision with root package name */
    int f5846d = -1;

    public int a() {
        return this.f5844b;
    }

    public int b() {
        int i10 = this.f5845c;
        int c10 = c();
        if (c10 == 6) {
            i10 |= 4;
        } else if (c10 == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int c() {
        int i10 = this.f5846d;
        if (i10 != -1) {
            return i10;
        }
        return AudioAttributesCompat.a(false, this.f5845c, this.f5843a);
    }

    public int d() {
        return this.f5843a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f5844b != audioAttributesImplBase.a() || this.f5845c != audioAttributesImplBase.b() || this.f5843a != audioAttributesImplBase.d() || this.f5846d != audioAttributesImplBase.f5846d) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5844b), Integer.valueOf(this.f5845c), Integer.valueOf(this.f5843a), Integer.valueOf(this.f5846d)});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f5846d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f5846d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.b(this.f5843a));
        sb2.append(" content=");
        sb2.append(this.f5844b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f5845c).toUpperCase());
        return sb2.toString();
    }
}
