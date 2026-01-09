package com.google.gson.internal;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;
/* compiled from: Streams.java */
/* loaded from: classes2.dex */
public final class l {
    public static com.google.gson.i a(com.google.gson.stream.a aVar) {
        boolean z10;
        try {
            try {
                aVar.peek();
                z10 = false;
            } catch (EOFException e10) {
                e = e10;
                z10 = true;
            }
            try {
                return TypeAdapters.V.read(aVar);
            } catch (EOFException e11) {
                e = e11;
                if (z10) {
                    return com.google.gson.j.f20146a;
                }
                throw new JsonSyntaxException(e);
            }
        } catch (MalformedJsonException e12) {
            throw new JsonSyntaxException(e12);
        } catch (IOException e13) {
            throw new JsonIOException(e13);
        } catch (NumberFormatException e14) {
            throw new JsonSyntaxException(e14);
        }
    }

    public static void b(com.google.gson.i iVar, com.google.gson.stream.b bVar) {
        TypeAdapters.V.write(bVar, iVar);
    }

    public static Writer c(Appendable appendable) {
        if (appendable instanceof Writer) {
            return (Writer) appendable;
        }
        return new b(appendable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Streams.java */
    /* loaded from: classes2.dex */
    public static final class b extends Writer {

        /* renamed from: a  reason: collision with root package name */
        private final Appendable f20124a;

        /* renamed from: b  reason: collision with root package name */
        private final a f20125b = new a();

        /* compiled from: Streams.java */
        /* loaded from: classes2.dex */
        private static class a implements CharSequence {

            /* renamed from: a  reason: collision with root package name */
            private char[] f20126a;

            /* renamed from: b  reason: collision with root package name */
            private String f20127b;

            private a() {
            }

            void a(char[] cArr) {
                this.f20126a = cArr;
                this.f20127b = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i10) {
                return this.f20126a[i10];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f20126a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i10, int i11) {
                return new String(this.f20126a, i10, i11 - i10);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f20127b == null) {
                    this.f20127b = new String(this.f20126a);
                }
                return this.f20127b;
            }
        }

        b(Appendable appendable) {
            this.f20124a = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            this.f20125b.a(cArr);
            this.f20124a.append(this.f20125b, i10, i11 + i10);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) {
            this.f20124a.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i10) {
            this.f20124a.append((char) i10);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i10, int i11) {
            this.f20124a.append(charSequence, i10, i11);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i10, int i11) {
            Objects.requireNonNull(str);
            this.f20124a.append(str, i10, i11 + i10);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }
}
