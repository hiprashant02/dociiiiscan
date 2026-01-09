package com.shockwave.pdfium;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.Surface;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.util.Size;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public class PdfiumCore {
    private static final Class FD_CLASS = FileDescriptor.class;
    private static final String FD_FIELD_NAME = "descriptor";
    private static final String TAG = "com.shockwave.pdfium.PdfiumCore";
    private static final Object lock;
    private static Field mFdField;
    private int mCurrentDpi;

    static {
        try {
            System.loadLibrary("pdfsdk");
            System.loadLibrary("jniPdfium");
        } catch (UnsatisfiedLinkError e10) {
            Log.e(TAG, "Native libraries failed to load - " + e10);
        }
        lock = new Object();
        mFdField = null;
    }

    public PdfiumCore(Context context) {
        this.mCurrentDpi = context.getResources().getDisplayMetrics().densityDpi;
        Log.d(TAG, "Starting PdfiumAndroid ");
    }

    public static int getNumFd(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            if (mFdField == null) {
                Field declaredField = FD_CLASS.getDeclaredField(FD_FIELD_NAME);
                mFdField = declaredField;
                declaredField.setAccessible(true);
            }
            return mFdField.getInt(parcelFileDescriptor.getFileDescriptor());
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
            return -1;
        } catch (NoSuchFieldException e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    public static long getStringChars(String str) {
        long nativeGetStringChars;
        synchronized (lock) {
            nativeGetStringChars = nativeGetStringChars(str);
        }
        return nativeGetStringChars;
    }

    private native void nativeCloseDocument(long j10);

    private native void nativeClosePage(long j10);

    private native void nativeClosePages(long[] jArr);

    private native int nativeCountAndGetRects(long j10, int i10, int i11, int i12, int i13, ArrayList<RectF> arrayList, long j11, int i14, int i15);

    private native int nativeCountRects(long j10, int i10, int i11);

    private native int nativeFindTextPage(long j10, String str, int i10);

    private native void nativeFindTextPageEnd(long j10);

    private native boolean nativeFindTextPageNext(long j10);

    private native long nativeFindTextPageStart(long j10, long j11, int i10, int i11);

    private native long nativeGetBookmarkDestIndex(long j10, long j11);

    private native String nativeGetBookmarkTitle(long j10);

    private native int nativeGetCharIndexAtCoord(long j10, double d10, double d11, long j11, double d12, double d13, double d14, double d15);

    private native int nativeGetCharPos(long j10, int i10, int i11, int i12, int i13, RectF rectF, long j11, int i14, boolean z10);

    private native Integer nativeGetDestPageIndex(long j10, long j11);

    private native String nativeGetDocumentMetaText(long j10, String str);

    private native int nativeGetFindIdx(long j10);

    private native int nativeGetFindLength(long j10);

    private native Long nativeGetFirstChildBookmark(long j10, Long l10);

    private native long nativeGetLinkAtCoord(long j10, double d10, double d11, double d12, double d13);

    private native RectF nativeGetLinkRect(long j10);

    private native String nativeGetLinkTarget(long j10, long j11);

    private native String nativeGetLinkURI(long j10, long j11);

    private native int nativeGetMixedLooseCharPos(long j10, int i10, int i11, int i12, int i13, RectF rectF, long j11, int i14, boolean z10);

    private native int nativeGetPageCount(long j10);

    private native int nativeGetPageHeightPixel(long j10, int i10);

    private native int nativeGetPageHeightPoint(long j10);

    private native long[] nativeGetPageLinks(long j10);

    private native Size nativeGetPageSizeByIndex(long j10, int i10, int i11);

    private native int nativeGetPageWidthPixel(long j10, int i10);

    private native int nativeGetPageWidthPoint(long j10);

    private native boolean nativeGetRect(long j10, int i10, int i11, int i12, int i13, long j11, RectF rectF, int i14);

    private native Long nativeGetSiblingBookmark(long j10, long j11);

    private static native long nativeGetStringChars(String str);

    private native String nativeGetText(long j10);

    private native long nativeLoadPage(long j10, int i10);

    private native long[] nativeLoadPages(long j10, int i10, int i11);

    private native long nativeLoadTextPage(long j10);

    private native long nativeOpenDocument(int i10, String str);

    private native long nativeOpenMemDocument(byte[] bArr, String str);

    private native Point nativePageCoordsToDevice(long j10, int i10, int i11, int i12, int i13, int i14, double d10, double d11);

    private native void nativeRenderPage(long j10, Surface surface, int i10, int i11, int i12, int i13, int i14, boolean z10);

    private native void nativeRenderPageBitmap(long j10, long j11, Bitmap bitmap, int i10, int i11, int i12, int i13, int i14, boolean z10);

    private native void nativeRenderPageBitmap(long j10, Bitmap bitmap, int i10, int i11, int i12, int i13, int i14, boolean z10);

    private void recursiveGetBookmark(List<PdfDocument.Bookmark> list, PdfDocument pdfDocument, long j10) {
        PdfDocument.Bookmark bookmark = new PdfDocument.Bookmark();
        bookmark.mNativePtr = j10;
        bookmark.title = nativeGetBookmarkTitle(j10);
        bookmark.pageIdx = nativeGetBookmarkDestIndex(pdfDocument.mNativeDocPtr, j10);
        list.add(bookmark);
        Long nativeGetFirstChildBookmark = nativeGetFirstChildBookmark(pdfDocument.mNativeDocPtr, Long.valueOf(j10));
        if (nativeGetFirstChildBookmark != null) {
            recursiveGetBookmark(bookmark.getChildren(), pdfDocument, nativeGetFirstChildBookmark.longValue());
        }
        Long nativeGetSiblingBookmark = nativeGetSiblingBookmark(pdfDocument.mNativeDocPtr, j10);
        if (nativeGetSiblingBookmark != null) {
            recursiveGetBookmark(list, pdfDocument, nativeGetSiblingBookmark.longValue());
        }
    }

    public void closeDocument(PdfDocument pdfDocument) {
        synchronized (lock) {
            for (Integer num : pdfDocument.mNativePagesPtr.keySet()) {
                nativeClosePage(pdfDocument.mNativePagesPtr.get(num).longValue());
            }
            pdfDocument.mNativePagesPtr.clear();
            nativeCloseDocument(pdfDocument.mNativeDocPtr);
            ParcelFileDescriptor parcelFileDescriptor = pdfDocument.parcelFileDescriptor;
            if (parcelFileDescriptor != null) {
                try {
                    parcelFileDescriptor.close();
                } catch (IOException unused) {
                }
                pdfDocument.parcelFileDescriptor = null;
            }
        }
    }

    public void closePages(long[] jArr) {
        synchronized (lock) {
            nativeClosePages(jArr);
        }
    }

    public int countRects(long j10, int i10, int i11) {
        int nativeCountRects;
        synchronized (lock) {
            nativeCountRects = nativeCountRects(j10, i10, i11);
        }
        return nativeCountRects;
    }

    public int findTextPage(long j10, String str, int i10) {
        int nativeFindTextPage;
        synchronized (lock) {
            nativeFindTextPage = nativeFindTextPage(j10, str, i10);
        }
        return nativeFindTextPage;
    }

    public void findTextPageEnd(long j10) {
        synchronized (lock) {
            nativeFindTextPageEnd(j10);
        }
    }

    public boolean findTextPageNext(long j10) {
        boolean nativeFindTextPageNext;
        synchronized (lock) {
            nativeFindTextPageNext = nativeFindTextPageNext(j10);
        }
        return nativeFindTextPageNext;
    }

    public long findTextPageStart(long j10, long j11, int i10, int i11) {
        long nativeFindTextPageStart;
        synchronized (lock) {
            nativeFindTextPageStart = nativeFindTextPageStart(j10, j11, i10, i11);
        }
        return nativeFindTextPageStart;
    }

    public int getCharIndexAtCoord(long j10, double d10, double d11, long j11, double d12, double d13, double d14, double d15) {
        int nativeGetCharIndexAtCoord;
        synchronized (lock) {
            nativeGetCharIndexAtCoord = nativeGetCharIndexAtCoord(j10, d10, d11, j11, d12, d13, d14, d15);
        }
        return nativeGetCharIndexAtCoord;
    }

    public int getCharPos(long j10, int i10, int i11, int i12, int i13, RectF rectF, long j11, int i14, boolean z10) {
        int nativeGetCharPos;
        synchronized (lock) {
            nativeGetCharPos = nativeGetCharPos(j10, i10, i11, i12, i13, rectF, j11, i14, z10);
        }
        return nativeGetCharPos;
    }

    public PdfDocument.Meta getDocumentMeta(PdfDocument pdfDocument) {
        PdfDocument.Meta meta;
        synchronized (lock) {
            meta = new PdfDocument.Meta();
            meta.title = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Title");
            meta.author = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Author");
            meta.subject = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Subject");
            meta.keywords = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Keywords");
            meta.creator = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Creator");
            meta.producer = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Producer");
            meta.creationDate = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "CreationDate");
            meta.modDate = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "ModDate");
        }
        return meta;
    }

    public int getFindIdx(long j10) {
        int nativeGetFindIdx;
        synchronized (lock) {
            nativeGetFindIdx = nativeGetFindIdx(j10);
        }
        return nativeGetFindIdx;
    }

    public int getFindLength(long j10) {
        int nativeGetFindLength;
        synchronized (lock) {
            nativeGetFindLength = nativeGetFindLength(j10);
        }
        return nativeGetFindLength;
    }

    public long getLinkAtCoord(long j10, double d10, double d11, double d12, double d13) {
        long nativeGetLinkAtCoord;
        synchronized (lock) {
            nativeGetLinkAtCoord = nativeGetLinkAtCoord(j10, d10, d11, d12, d13);
        }
        return nativeGetLinkAtCoord;
    }

    public String getLinkTarget(long j10, long j11) {
        String nativeGetLinkTarget;
        synchronized (lock) {
            nativeGetLinkTarget = nativeGetLinkTarget(j10, j11);
        }
        return nativeGetLinkTarget;
    }

    public int getMixedLooseCharPos(long j10, int i10, int i11, int i12, int i13, RectF rectF, long j11, int i14, boolean z10) {
        int nativeGetMixedLooseCharPos;
        synchronized (lock) {
            nativeGetMixedLooseCharPos = nativeGetMixedLooseCharPos(j10, i10, i11, i12, i13, rectF, j11, i14, z10);
        }
        return nativeGetMixedLooseCharPos;
    }

    public int getPageCount(PdfDocument pdfDocument) {
        int nativeGetPageCount;
        synchronized (lock) {
            nativeGetPageCount = nativeGetPageCount(pdfDocument.mNativeDocPtr);
        }
        return nativeGetPageCount;
    }

    public int getPageHeight(PdfDocument pdfDocument, int i10) {
        synchronized (lock) {
            Long l10 = pdfDocument.mNativePagesPtr.get(Integer.valueOf(i10));
            if (l10 != null) {
                return nativeGetPageHeightPixel(l10.longValue(), this.mCurrentDpi);
            }
            return 0;
        }
    }

    public int getPageHeightPoint(PdfDocument pdfDocument, int i10) {
        synchronized (lock) {
            Long l10 = pdfDocument.mNativePagesPtr.get(Integer.valueOf(i10));
            if (l10 != null) {
                return nativeGetPageHeightPoint(l10.longValue());
            }
            return 0;
        }
    }

    public List<PdfDocument.Link> getPageLinks(PdfDocument pdfDocument, int i10) {
        long[] nativeGetPageLinks;
        synchronized (lock) {
            ArrayList arrayList = new ArrayList();
            Long l10 = pdfDocument.mNativePagesPtr.get(Integer.valueOf(i10));
            if (l10 == null) {
                return arrayList;
            }
            for (long j10 : nativeGetPageLinks(l10.longValue())) {
                Integer nativeGetDestPageIndex = nativeGetDestPageIndex(pdfDocument.mNativeDocPtr, j10);
                String nativeGetLinkURI = nativeGetLinkURI(pdfDocument.mNativeDocPtr, j10);
                RectF nativeGetLinkRect = nativeGetLinkRect(j10);
                if (nativeGetLinkRect != null && (nativeGetDestPageIndex != null || nativeGetLinkURI != null)) {
                    arrayList.add(new PdfDocument.Link(nativeGetLinkRect, nativeGetDestPageIndex, nativeGetLinkURI));
                }
            }
            return arrayList;
        }
    }

    public Size getPageSize(PdfDocument pdfDocument, int i10) {
        Size nativeGetPageSizeByIndex;
        synchronized (lock) {
            nativeGetPageSizeByIndex = nativeGetPageSizeByIndex(pdfDocument.mNativeDocPtr, i10, this.mCurrentDpi);
        }
        return nativeGetPageSizeByIndex;
    }

    public int getPageWidth(PdfDocument pdfDocument, int i10) {
        synchronized (lock) {
            Long l10 = pdfDocument.mNativePagesPtr.get(Integer.valueOf(i10));
            if (l10 != null) {
                return nativeGetPageWidthPixel(l10.longValue(), this.mCurrentDpi);
            }
            return 0;
        }
    }

    public int getPageWidthPoint(PdfDocument pdfDocument, int i10) {
        synchronized (lock) {
            Long l10 = pdfDocument.mNativePagesPtr.get(Integer.valueOf(i10));
            if (l10 != null) {
                return nativeGetPageWidthPoint(l10.longValue());
            }
            return 0;
        }
    }

    public boolean getRect(long j10, int i10, int i11, int i12, int i13, long j11, RectF rectF, int i14) {
        boolean nativeGetRect;
        synchronized (lock) {
            nativeGetRect = nativeGetRect(j10, i10, i11, i12, i13, j11, rectF, i14);
        }
        return nativeGetRect;
    }

    public List<PdfDocument.Bookmark> getTableOfContents(PdfDocument pdfDocument) {
        ArrayList arrayList;
        synchronized (lock) {
            arrayList = new ArrayList();
            Long nativeGetFirstChildBookmark = nativeGetFirstChildBookmark(pdfDocument.mNativeDocPtr, null);
            if (nativeGetFirstChildBookmark != null) {
                recursiveGetBookmark(arrayList, pdfDocument, nativeGetFirstChildBookmark.longValue());
            }
        }
        return arrayList;
    }

    public String getText(long j10) {
        String nativeGetText;
        synchronized (lock) {
            nativeGetText = nativeGetText(j10);
        }
        return nativeGetText;
    }

    public int getTextRects(long j10, int i10, int i11, Size size, ArrayList<RectF> arrayList, long j11, int i12, int i13) {
        int nativeCountAndGetRects;
        synchronized (lock) {
            nativeCountAndGetRects = nativeCountAndGetRects(j10, i10, i11, size.getWidth(), size.getHeight(), arrayList, j11, i12, i13);
        }
        return nativeCountAndGetRects;
    }

    public Point mapPageCoordsToDevice(PdfDocument pdfDocument, int i10, int i11, int i12, int i13, int i14, int i15, double d10, double d11) {
        return nativePageCoordsToDevice(pdfDocument.mNativePagesPtr.get(Integer.valueOf(i10)).longValue(), i11, i12, i13, i14, i15, d10, d11);
    }

    public RectF mapRectToDevice(PdfDocument pdfDocument, int i10, int i11, int i12, int i13, int i14, int i15, RectF rectF) {
        Point mapPageCoordsToDevice = mapPageCoordsToDevice(pdfDocument, i10, i11, i12, i13, i14, i15, rectF.left, rectF.top);
        Point mapPageCoordsToDevice2 = mapPageCoordsToDevice(pdfDocument, i10, i11, i12, i13, i14, i15, rectF.right, rectF.bottom);
        return new RectF(mapPageCoordsToDevice.x, mapPageCoordsToDevice.y, mapPageCoordsToDevice2.x, mapPageCoordsToDevice2.y);
    }

    public PdfDocument newDocument(ParcelFileDescriptor parcelFileDescriptor) {
        return newDocument(parcelFileDescriptor, (String) null);
    }

    public long openPage(PdfDocument pdfDocument, int i10) {
        long nativeLoadPage;
        synchronized (lock) {
            nativeLoadPage = nativeLoadPage(pdfDocument.mNativeDocPtr, i10);
            pdfDocument.mNativePagesPtr.put(Integer.valueOf(i10), Long.valueOf(nativeLoadPage));
        }
        return nativeLoadPage;
    }

    public long openText(long j10) {
        long nativeLoadTextPage;
        synchronized (lock) {
            nativeLoadTextPage = nativeLoadTextPage(j10);
        }
        return nativeLoadTextPage;
    }

    public void renderPage(PdfDocument pdfDocument, Surface surface, int i10, int i11, int i12, int i13, int i14) {
        renderPage(pdfDocument, surface, i10, i11, i12, i13, i14, false);
    }

    public void renderPageBitmap(long j10, long j11, Bitmap bitmap, int i10, int i11, int i12, int i13, int i14, boolean z10) {
        synchronized (lock) {
            nativeRenderPageBitmap(j10, j11, bitmap, i10, i11, i12, i13, i14, z10);
        }
    }

    public PdfDocument newDocument(ParcelFileDescriptor parcelFileDescriptor, String str) {
        PdfDocument pdfDocument = new PdfDocument();
        pdfDocument.parcelFileDescriptor = parcelFileDescriptor;
        synchronized (lock) {
            pdfDocument.mNativeDocPtr = nativeOpenDocument(getNumFd(parcelFileDescriptor), str);
        }
        return pdfDocument;
    }

    public void renderPage(PdfDocument pdfDocument, Surface surface, int i10, int i11, int i12, int i13, int i14, boolean z10) {
        synchronized (lock) {
            try {
                try {
                    try {
                        nativeRenderPage(pdfDocument.mNativePagesPtr.get(Integer.valueOf(i10)).longValue(), surface, this.mCurrentDpi, i11, i12, i13, i14, z10);
                    } catch (NullPointerException e10) {
                        e = e10;
                        Log.e(TAG, "mContext may be null");
                        e.printStackTrace();
                    } catch (Exception e11) {
                        e = e11;
                        Log.e(TAG, "Exception throw from native");
                        e.printStackTrace();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (NullPointerException e12) {
                e = e12;
            } catch (Exception e13) {
                e = e13;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    public void renderPageBitmap(PdfDocument pdfDocument, Bitmap bitmap, int i10, int i11, int i12, int i13, int i14) {
        renderPageBitmap(pdfDocument, bitmap, i10, i11, i12, i13, i14, false);
    }

    public void renderPageBitmap(PdfDocument pdfDocument, Bitmap bitmap, int i10, int i11, int i12, int i13, int i14, boolean z10) {
        synchronized (lock) {
            try {
                try {
                    try {
                        nativeRenderPageBitmap(pdfDocument.mNativePagesPtr.get(Integer.valueOf(i10)).longValue(), bitmap, this.mCurrentDpi, i11, i12, i13, i14, z10);
                    } catch (NullPointerException e10) {
                        e = e10;
                        Log.e(TAG, "mContext may be null");
                        e.printStackTrace();
                    } catch (Exception e11) {
                        e = e11;
                        Log.e(TAG, "Exception throw from native");
                        e.printStackTrace();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (NullPointerException e12) {
                e = e12;
            } catch (Exception e13) {
                e = e13;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    public long[] openPage(PdfDocument pdfDocument, int i10, int i11) {
        long[] nativeLoadPages;
        synchronized (lock) {
            nativeLoadPages = nativeLoadPages(pdfDocument.mNativeDocPtr, i10, i11);
            for (long j10 : nativeLoadPages) {
                if (i10 > i11) {
                    break;
                }
                pdfDocument.mNativePagesPtr.put(Integer.valueOf(i10), Long.valueOf(j10));
                i10++;
            }
        }
        return nativeLoadPages;
    }

    public PdfDocument newDocument(byte[] bArr) {
        return newDocument(bArr, (String) null);
    }

    public PdfDocument newDocument(byte[] bArr, String str) {
        PdfDocument pdfDocument = new PdfDocument();
        synchronized (lock) {
            pdfDocument.mNativeDocPtr = nativeOpenMemDocument(bArr, str);
        }
        return pdfDocument;
    }
}
