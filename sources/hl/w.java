package hl;

import kotlin.KotlinNothingValueException;
/* compiled from: StreamingJsonDecoder.kt */
/* loaded from: classes5.dex */
public final class w extends fl.a {

    /* renamed from: a  reason: collision with root package name */
    private final a f44641a;

    /* renamed from: b  reason: collision with root package name */
    private final il.c f44642b;

    public w(a lexer, kotlinx.serialization.json.a json) {
        kotlin.jvm.internal.r.g(lexer, "lexer");
        kotlin.jvm.internal.r.g(json, "json");
        this.f44641a = lexer;
        this.f44642b = json.a();
    }

    @Override // fl.c
    public int E(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        throw new IllegalStateException("unsupported".toString());
    }

    @Override // fl.a, fl.e
    public byte F() {
        a aVar = this.f44641a;
        String s10 = aVar.s();
        try {
            return kotlin.text.e0.a(s10);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type 'UByte' for input '" + s10 + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // fl.e, fl.c
    public il.c a() {
        return this.f44642b;
    }

    @Override // fl.a, fl.e
    public int g() {
        a aVar = this.f44641a;
        String s10 = aVar.s();
        try {
            return kotlin.text.e0.d(s10);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type 'UInt' for input '" + s10 + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // fl.a, fl.e
    public long j() {
        a aVar = this.f44641a;
        String s10 = aVar.s();
        try {
            return kotlin.text.e0.g(s10);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type 'ULong' for input '" + s10 + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // fl.a, fl.e
    public short p() {
        a aVar = this.f44641a;
        String s10 = aVar.s();
        try {
            return kotlin.text.e0.j(s10);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type 'UShort' for input '" + s10 + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
