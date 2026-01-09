package io.michaelrocks.libphonenumber.android;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: AssetsMetadataLoader.java */
/* loaded from: classes5.dex */
public class c implements e {

    /* renamed from: a  reason: collision with root package name */
    private final AssetManager f46685a;

    public c(AssetManager assetManager) {
        this.f46685a = assetManager;
    }

    @Override // io.michaelrocks.libphonenumber.android.e
    public InputStream a(String str) {
        try {
            return this.f46685a.open(str.substring(1));
        } catch (IOException unused) {
            return null;
        }
    }
}
