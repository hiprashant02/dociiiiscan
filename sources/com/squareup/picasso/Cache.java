package com.squareup.picasso;

import android.graphics.Bitmap;
/* loaded from: classes3.dex */
public interface Cache {
    public static final Cache NONE = new AnonymousClass1();

    void clear();

    void clearKeyUri(String str);

    Bitmap get(String str);

    int maxSize();

    void set(String str, Bitmap bitmap);

    int size();

    /* renamed from: com.squareup.picasso.Cache$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass1 implements Cache {
        AnonymousClass1() {
        }

        @Override // com.squareup.picasso.Cache
        public Bitmap get(String str) {
            return null;
        }

        @Override // com.squareup.picasso.Cache
        public int maxSize() {
            return 0;
        }

        @Override // com.squareup.picasso.Cache
        public int size() {
            return 0;
        }

        @Override // com.squareup.picasso.Cache
        public void clear() {
        }

        @Override // com.squareup.picasso.Cache
        public void clearKeyUri(String str) {
        }

        @Override // com.squareup.picasso.Cache
        public void set(String str, Bitmap bitmap) {
        }
    }
}
