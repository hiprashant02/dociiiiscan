package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.LookupError;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class DownloadError {

    /* renamed from: c  reason: collision with root package name */
    public static final DownloadError f15639c = new DownloadError().e(Tag.UNSUPPORTED_FILE);

    /* renamed from: d  reason: collision with root package name */
    public static final DownloadError f15640d = new DownloadError().e(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15641a;

    /* renamed from: b  reason: collision with root package name */
    private LookupError f15642b;

    /* loaded from: classes2.dex */
    public enum Tag {
        PATH,
        UNSUPPORTED_FILE,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15643a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15643a = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15643a[Tag.UNSUPPORTED_FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15643a[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<DownloadError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15644b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public DownloadError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            DownloadError downloadError;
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
                if ("path".equals(q10)) {
                    q8.c.f("path", jsonParser);
                    downloadError = DownloadError.c(LookupError.b.f15675b.a(jsonParser));
                } else if ("unsupported_file".equals(q10)) {
                    downloadError = DownloadError.f15639c;
                } else {
                    downloadError = DownloadError.f15640d;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return downloadError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(DownloadError downloadError, JsonGenerator jsonGenerator) {
            int i10 = a.f15643a[downloadError.d().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                } else {
                    jsonGenerator.G0("unsupported_file");
                    return;
                }
            }
            jsonGenerator.C0();
            r("path", jsonGenerator);
            jsonGenerator.t("path");
            LookupError.b.f15675b.k(downloadError.f15642b, jsonGenerator);
            jsonGenerator.s();
        }
    }

    private DownloadError() {
    }

    public static DownloadError c(LookupError lookupError) {
        if (lookupError != null) {
            return new DownloadError().f(Tag.PATH, lookupError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private DownloadError e(Tag tag) {
        DownloadError downloadError = new DownloadError();
        downloadError.f15641a = tag;
        return downloadError;
    }

    private DownloadError f(Tag tag, LookupError lookupError) {
        DownloadError downloadError = new DownloadError();
        downloadError.f15641a = tag;
        downloadError.f15642b = lookupError;
        return downloadError;
    }

    public LookupError b() {
        if (this.f15641a == Tag.PATH) {
            return this.f15642b;
        }
        throw new IllegalStateException("Invalid tag: required Tag.PATH, but was Tag." + this.f15641a.name());
    }

    public Tag d() {
        return this.f15641a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof DownloadError)) {
            return false;
        }
        DownloadError downloadError = (DownloadError) obj;
        Tag tag = this.f15641a;
        if (tag != downloadError.f15641a) {
            return false;
        }
        int i10 = a.f15643a[tag.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return true;
            }
            return false;
        }
        LookupError lookupError = this.f15642b;
        LookupError lookupError2 = downloadError.f15642b;
        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15641a, this.f15642b});
    }

    public String toString() {
        return b.f15644b.j(this, false);
    }
}
