package com.facebook.spectrum;

import android.graphics.Bitmap;
import android.util.Log;
import com.facebook.spectrum.options.EncodeOptions;
import com.facebook.spectrum.options.TranscodeOptions;
import java.io.Closeable;
import java.io.IOException;
/* compiled from: SpectrumTask.java */
/* loaded from: classes2.dex */
interface e {

    /* compiled from: SpectrumTask.java */
    /* loaded from: classes2.dex */
    public static class a implements e {

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f16054a;

        /* renamed from: b  reason: collision with root package name */
        private final com.facebook.spectrum.a f16055b;

        /* renamed from: c  reason: collision with root package name */
        private final EncodeOptions f16056c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Bitmap bitmap, com.facebook.spectrum.a aVar, EncodeOptions encodeOptions) {
            this.f16054a = bitmap;
            this.f16055b = aVar;
            this.f16056c = encodeOptions;
        }

        @Override // com.facebook.spectrum.e
        public SpectrumResult a(SpectrumHybrid spectrumHybrid) {
            try {
                return spectrumHybrid.a(this.f16054a, this.f16055b.d(), this.f16056c);
            } finally {
                b.a(this.f16055b);
            }
        }
    }

    /* compiled from: SpectrumTask.java */
    /* loaded from: classes2.dex */
    public static class b {
        static void a(Closeable closeable) {
            if (closeable == null) {
                return;
            }
            try {
                closeable.close();
            } catch (IOException e10) {
                Log.e("Spectrum", "Could not close stream", e10);
            }
        }
    }

    /* compiled from: SpectrumTask.java */
    /* loaded from: classes2.dex */
    public static class c implements e {

        /* renamed from: a  reason: collision with root package name */
        private final com.facebook.spectrum.b f16057a;

        /* renamed from: b  reason: collision with root package name */
        private final com.facebook.spectrum.a f16058b;

        /* renamed from: c  reason: collision with root package name */
        private final TranscodeOptions f16059c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(com.facebook.spectrum.b bVar, com.facebook.spectrum.a aVar, TranscodeOptions transcodeOptions) {
            this.f16057a = bVar;
            this.f16058b = aVar;
            this.f16059c = transcodeOptions;
        }

        @Override // com.facebook.spectrum.e
        public SpectrumResult a(SpectrumHybrid spectrumHybrid) {
            try {
                return spectrumHybrid.c(this.f16057a.c(), this.f16058b.d(), this.f16059c);
            } finally {
                b.a(this.f16057a);
                b.a(this.f16058b);
            }
        }
    }

    SpectrumResult a(SpectrumHybrid spectrumHybrid);
}
