package androidx.media;

import androidx.versionedparcelable.VersionedParcel;
/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f5843a = versionedParcel.p(audioAttributesImplBase.f5843a, 1);
        audioAttributesImplBase.f5844b = versionedParcel.p(audioAttributesImplBase.f5844b, 2);
        audioAttributesImplBase.f5845c = versionedParcel.p(audioAttributesImplBase.f5845c, 3);
        audioAttributesImplBase.f5846d = versionedParcel.p(audioAttributesImplBase.f5846d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.F(audioAttributesImplBase.f5843a, 1);
        versionedParcel.F(audioAttributesImplBase.f5844b, 2);
        versionedParcel.F(audioAttributesImplBase.f5845c, 3);
        versionedParcel.F(audioAttributesImplBase.f5846d, 4);
    }
}
