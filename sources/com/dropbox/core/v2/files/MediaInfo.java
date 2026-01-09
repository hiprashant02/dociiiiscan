package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.u;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class MediaInfo {

    /* renamed from: c  reason: collision with root package name */
    public static final MediaInfo f15676c = new MediaInfo().d(Tag.PENDING);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15677a;

    /* renamed from: b  reason: collision with root package name */
    private u f15678b;

    /* loaded from: classes2.dex */
    public enum Tag {
        PENDING,
        METADATA
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15679a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15679a = iArr;
            try {
                iArr[Tag.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15679a[Tag.METADATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class b extends q8.f<MediaInfo> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15680b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public MediaInfo a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            MediaInfo b10;
            if (jsonParser.s() == JsonToken.VALUE_STRING) {
                q10 = q8.c.i(jsonParser);
                jsonParser.c0();
                z10 = true;
            } else {
                q8.c.h(jsonParser);
                q10 = q8.a.q(jsonParser);
                z10 = false;
            }
            if (q10 != null) {
                if ("pending".equals(q10)) {
                    b10 = MediaInfo.f15676c;
                } else if ("metadata".equals(q10)) {
                    q8.c.f("metadata", jsonParser);
                    b10 = MediaInfo.b(u.a.f15844b.a(jsonParser));
                } else {
                    throw new JsonParseException(jsonParser, "Unknown tag: " + q10);
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return b10;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(MediaInfo mediaInfo, JsonGenerator jsonGenerator) {
            int i10 = a.f15679a[mediaInfo.c().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    jsonGenerator.C0();
                    r("metadata", jsonGenerator);
                    jsonGenerator.t("metadata");
                    u.a.f15844b.k(mediaInfo.f15678b, jsonGenerator);
                    jsonGenerator.s();
                    return;
                }
                throw new IllegalArgumentException("Unrecognized tag: " + mediaInfo.c());
            }
            jsonGenerator.G0("pending");
        }
    }

    private MediaInfo() {
    }

    public static MediaInfo b(u uVar) {
        if (uVar != null) {
            return new MediaInfo().e(Tag.METADATA, uVar);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private MediaInfo d(Tag tag) {
        MediaInfo mediaInfo = new MediaInfo();
        mediaInfo.f15677a = tag;
        return mediaInfo;
    }

    private MediaInfo e(Tag tag, u uVar) {
        MediaInfo mediaInfo = new MediaInfo();
        mediaInfo.f15677a = tag;
        mediaInfo.f15678b = uVar;
        return mediaInfo;
    }

    public Tag c() {
        return this.f15677a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof MediaInfo)) {
            return false;
        }
        MediaInfo mediaInfo = (MediaInfo) obj;
        Tag tag = this.f15677a;
        if (tag != mediaInfo.f15677a) {
            return false;
        }
        int i10 = a.f15679a[tag.ordinal()];
        if (i10 == 1) {
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        u uVar = this.f15678b;
        u uVar2 = mediaInfo.f15678b;
        if (uVar == uVar2 || uVar.equals(uVar2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15677a, this.f15678b});
    }

    public String toString() {
        return b.f15680b.j(this, false);
    }
}
