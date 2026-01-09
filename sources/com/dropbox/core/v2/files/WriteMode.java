package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class WriteMode {

    /* renamed from: c  reason: collision with root package name */
    public static final WriteMode f15721c = new WriteMode().d(Tag.ADD);

    /* renamed from: d  reason: collision with root package name */
    public static final WriteMode f15722d = new WriteMode().d(Tag.OVERWRITE);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15723a;

    /* renamed from: b  reason: collision with root package name */
    private String f15724b;

    /* loaded from: classes2.dex */
    public enum Tag {
        ADD,
        OVERWRITE,
        UPDATE
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15725a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15725a = iArr;
            try {
                iArr[Tag.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15725a[Tag.OVERWRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15725a[Tag.UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<WriteMode> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15726b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public WriteMode a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            WriteMode c10;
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
                if ("add".equals(q10)) {
                    c10 = WriteMode.f15721c;
                } else if ("overwrite".equals(q10)) {
                    c10 = WriteMode.f15722d;
                } else if ("update".equals(q10)) {
                    q8.c.f("update", jsonParser);
                    c10 = WriteMode.c(q8.d.f().a(jsonParser));
                } else {
                    throw new JsonParseException(jsonParser, "Unknown tag: " + q10);
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return c10;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(WriteMode writeMode, JsonGenerator jsonGenerator) {
            int i10 = a.f15725a[writeMode.b().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        jsonGenerator.C0();
                        r("update", jsonGenerator);
                        jsonGenerator.t("update");
                        q8.d.f().k(writeMode.f15724b, jsonGenerator);
                        jsonGenerator.s();
                        return;
                    }
                    throw new IllegalArgumentException("Unrecognized tag: " + writeMode.b());
                }
                jsonGenerator.G0("overwrite");
                return;
            }
            jsonGenerator.G0("add");
        }
    }

    private WriteMode() {
    }

    public static WriteMode c(String str) {
        if (str != null) {
            if (str.length() >= 9) {
                if (Pattern.matches("[0-9a-f]+", str)) {
                    return new WriteMode().e(Tag.UPDATE, str);
                }
                throw new IllegalArgumentException("String does not match pattern");
            }
            throw new IllegalArgumentException("String is shorter than 9");
        }
        throw new IllegalArgumentException("Value is null");
    }

    private WriteMode d(Tag tag) {
        WriteMode writeMode = new WriteMode();
        writeMode.f15723a = tag;
        return writeMode;
    }

    private WriteMode e(Tag tag, String str) {
        WriteMode writeMode = new WriteMode();
        writeMode.f15723a = tag;
        writeMode.f15724b = str;
        return writeMode;
    }

    public Tag b() {
        return this.f15723a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof WriteMode)) {
            return false;
        }
        WriteMode writeMode = (WriteMode) obj;
        Tag tag = this.f15723a;
        if (tag != writeMode.f15723a) {
            return false;
        }
        int i10 = a.f15725a[tag.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        String str = this.f15724b;
        String str2 = writeMode.f15724b;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15723a, this.f15724b});
    }

    public String toString() {
        return b.f15726b.j(this, false);
    }
}
