package androidx.media;

import android.media.AudioAttributes;
/* loaded from: classes.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a  reason: collision with root package name */
    AudioAttributes f5841a;

    /* renamed from: b  reason: collision with root package name */
    int f5842b = -1;

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f5841a.equals(((AudioAttributesImplApi21) obj).f5841a);
    }

    public int hashCode() {
        return this.f5841a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f5841a;
    }
}
