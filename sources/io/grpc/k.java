package io.grpc;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
/* compiled from: Codec.java */
/* loaded from: classes5.dex */
public interface k extends m, r {

    /* compiled from: Codec.java */
    /* loaded from: classes5.dex */
    public static final class a implements k {
        @Override // io.grpc.m, io.grpc.r
        public String a() {
            return "gzip";
        }

        @Override // io.grpc.r
        public InputStream b(InputStream inputStream) {
            return new GZIPInputStream(inputStream);
        }

        @Override // io.grpc.m
        public OutputStream c(OutputStream outputStream) {
            return new GZIPOutputStream(outputStream);
        }
    }

    /* compiled from: Codec.java */
    /* loaded from: classes5.dex */
    public static final class b implements k {

        /* renamed from: a  reason: collision with root package name */
        public static final k f46247a = new b();

        private b() {
        }

        @Override // io.grpc.m, io.grpc.r
        public String a() {
            return "identity";
        }

        @Override // io.grpc.r
        public InputStream b(InputStream inputStream) {
            return inputStream;
        }

        @Override // io.grpc.m
        public OutputStream c(OutputStream outputStream) {
            return outputStream;
        }
    }
}
