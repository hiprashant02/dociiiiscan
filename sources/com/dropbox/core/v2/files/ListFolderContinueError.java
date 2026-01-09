package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.LookupError;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class ListFolderContinueError {

    /* renamed from: c  reason: collision with root package name */
    public static final ListFolderContinueError f15651c = new ListFolderContinueError().d(Tag.RESET);

    /* renamed from: d  reason: collision with root package name */
    public static final ListFolderContinueError f15652d = new ListFolderContinueError().d(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15653a;

    /* renamed from: b  reason: collision with root package name */
    private LookupError f15654b;

    /* loaded from: classes2.dex */
    public enum Tag {
        PATH,
        RESET,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15655a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15655a = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15655a[Tag.RESET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15655a[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<ListFolderContinueError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15656b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public ListFolderContinueError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            ListFolderContinueError listFolderContinueError;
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
                    listFolderContinueError = ListFolderContinueError.b(LookupError.b.f15675b.a(jsonParser));
                } else if ("reset".equals(q10)) {
                    listFolderContinueError = ListFolderContinueError.f15651c;
                } else {
                    listFolderContinueError = ListFolderContinueError.f15652d;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return listFolderContinueError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(ListFolderContinueError listFolderContinueError, JsonGenerator jsonGenerator) {
            int i10 = a.f15655a[listFolderContinueError.c().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                } else {
                    jsonGenerator.G0("reset");
                    return;
                }
            }
            jsonGenerator.C0();
            r("path", jsonGenerator);
            jsonGenerator.t("path");
            LookupError.b.f15675b.k(listFolderContinueError.f15654b, jsonGenerator);
            jsonGenerator.s();
        }
    }

    private ListFolderContinueError() {
    }

    public static ListFolderContinueError b(LookupError lookupError) {
        if (lookupError != null) {
            return new ListFolderContinueError().e(Tag.PATH, lookupError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private ListFolderContinueError d(Tag tag) {
        ListFolderContinueError listFolderContinueError = new ListFolderContinueError();
        listFolderContinueError.f15653a = tag;
        return listFolderContinueError;
    }

    private ListFolderContinueError e(Tag tag, LookupError lookupError) {
        ListFolderContinueError listFolderContinueError = new ListFolderContinueError();
        listFolderContinueError.f15653a = tag;
        listFolderContinueError.f15654b = lookupError;
        return listFolderContinueError;
    }

    public Tag c() {
        return this.f15653a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof ListFolderContinueError)) {
            return false;
        }
        ListFolderContinueError listFolderContinueError = (ListFolderContinueError) obj;
        Tag tag = this.f15653a;
        if (tag != listFolderContinueError.f15653a) {
            return false;
        }
        int i10 = a.f15655a[tag.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return true;
            }
            return false;
        }
        LookupError lookupError = this.f15654b;
        LookupError lookupError2 = listFolderContinueError.f15654b;
        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15653a, this.f15654b});
    }

    public String toString() {
        return b.f15656b.j(this, false);
    }
}
