package com.dropbox.core.v2.common;

import com.dropbox.core.v2.common.a;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import q8.f;
/* loaded from: classes2.dex */
public final class PathRootError {

    /* renamed from: c  reason: collision with root package name */
    public static final PathRootError f15581c = new PathRootError().d(Tag.NO_PERMISSION);

    /* renamed from: d  reason: collision with root package name */
    public static final PathRootError f15582d = new PathRootError().d(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15583a;

    /* renamed from: b  reason: collision with root package name */
    private com.dropbox.core.v2.common.a f15584b;

    /* loaded from: classes2.dex */
    public enum Tag {
        INVALID_ROOT,
        NO_PERMISSION,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15585a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15585a = iArr;
            try {
                iArr[Tag.INVALID_ROOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15585a[Tag.NO_PERMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15585a[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f<PathRootError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15586b = new b();

        @Override // q8.c
        /* renamed from: s */
        public PathRootError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            PathRootError pathRootError;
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
                if ("invalid_root".equals(q10)) {
                    q8.c.f("invalid_root", jsonParser);
                    pathRootError = PathRootError.b(a.C0308a.f15589b.a(jsonParser));
                } else if ("no_permission".equals(q10)) {
                    pathRootError = PathRootError.f15581c;
                } else {
                    pathRootError = PathRootError.f15582d;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return pathRootError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(PathRootError pathRootError, JsonGenerator jsonGenerator) {
            int i10 = a.f15585a[pathRootError.c().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                } else {
                    jsonGenerator.G0("no_permission");
                    return;
                }
            }
            jsonGenerator.C0();
            r("invalid_root", jsonGenerator);
            jsonGenerator.t("invalid_root");
            a.C0308a.f15589b.k(pathRootError.f15584b, jsonGenerator);
            jsonGenerator.s();
        }
    }

    private PathRootError() {
    }

    public static PathRootError b(com.dropbox.core.v2.common.a aVar) {
        if (aVar != null) {
            return new PathRootError().e(Tag.INVALID_ROOT, aVar);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private PathRootError d(Tag tag) {
        PathRootError pathRootError = new PathRootError();
        pathRootError.f15583a = tag;
        return pathRootError;
    }

    private PathRootError e(Tag tag, com.dropbox.core.v2.common.a aVar) {
        PathRootError pathRootError = new PathRootError();
        pathRootError.f15583a = tag;
        pathRootError.f15584b = aVar;
        return pathRootError;
    }

    public Tag c() {
        return this.f15583a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof PathRootError)) {
            return false;
        }
        PathRootError pathRootError = (PathRootError) obj;
        Tag tag = this.f15583a;
        if (tag != pathRootError.f15583a) {
            return false;
        }
        int i10 = a.f15585a[tag.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return true;
            }
            return false;
        }
        com.dropbox.core.v2.common.a aVar = this.f15584b;
        com.dropbox.core.v2.common.a aVar2 = pathRootError.f15584b;
        if (aVar == aVar2 || aVar.equals(aVar2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15583a, this.f15584b});
    }

    public String toString() {
        return b.f15586b.j(this, false);
    }
}
