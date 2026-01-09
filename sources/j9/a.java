package j9;

import com.facebook.spectrum.image.ImageSize;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.f;
import l9.e;
import n9.d;
/* compiled from: GeneratorBase.java */
/* loaded from: classes2.dex */
public abstract class a extends JsonGenerator {

    /* renamed from: l  reason: collision with root package name */
    protected static final int f47036l = (JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS.getMask() | JsonGenerator.Feature.ESCAPE_NON_ASCII.getMask()) | JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION.getMask();

    /* renamed from: b  reason: collision with root package name */
    protected final String f47037b = "write a binary value";

    /* renamed from: c  reason: collision with root package name */
    protected final String f47038c = "write a boolean value";

    /* renamed from: d  reason: collision with root package name */
    protected final String f47039d = "write a null";

    /* renamed from: e  reason: collision with root package name */
    protected final String f47040e = "write a number";

    /* renamed from: f  reason: collision with root package name */
    protected final String f47041f = "write a raw (unencoded) value";

    /* renamed from: g  reason: collision with root package name */
    protected final String f47042g = "write a string";

    /* renamed from: h  reason: collision with root package name */
    protected int f47043h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f47044i;

    /* renamed from: j  reason: collision with root package name */
    protected e f47045j;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f47046k;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(int i10, com.fasterxml.jackson.core.e eVar) {
        l9.b bVar;
        this.f47043h = i10;
        if (JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION.enabledIn(i10)) {
            bVar = l9.b.e(this);
        } else {
            bVar = null;
        }
        this.f47045j = e.l(bVar);
        this.f47044i = JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS.enabledIn(i10);
    }

    protected f R0() {
        return new d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int T0(int i10, int i11) {
        if (i11 < 56320 || i11 > 57343) {
            b("Incomplete surrogate pair: first char 0x" + Integer.toHexString(i10) + ", second 0x" + Integer.toHexString(i11));
        }
        return ((i10 - 55296) << 10) + ImageSize.MAX_IMAGE_SIDE_DIMENSION + (i11 - 56320);
    }

    public e X0() {
        return this.f47045j;
    }

    public final boolean Z0(JsonGenerator.Feature feature) {
        if ((feature.getMask() & this.f47043h) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f47046k = true;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public JsonGenerator n() {
        if (d() != null) {
            return this;
        }
        return k(R0());
    }
}
