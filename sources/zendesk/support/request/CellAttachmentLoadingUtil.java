package zendesk.support.request;

import aj.a;
import aj.f;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageView;
import bj.g;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Target;
import com.zendesk.logger.Logger;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$dimen;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zendesk.support.PicassoTransformations;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class CellAttachmentLoadingUtil {
    private static final String LOG_TAG = "AttachmentLoadingUtil";
    private final ImageLoadingLogic imageLoadingLogic;
    private final ImageSizingLogic imageSizingLogic;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.CellAttachmentLoadingUtil$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends f<ImageSizingLogic.ImageDimensions> {
        final /* synthetic */ ImageView val$imageView;
        final /* synthetic */ StateRequestAttachment val$requestAttachment;

        AnonymousClass1(ImageView imageView, StateRequestAttachment stateRequestAttachment) {
            this.val$imageView = imageView;
            this.val$requestAttachment = stateRequestAttachment;
        }

        @Override // aj.f
        public void onSuccess(ImageSizingLogic.ImageDimensions imageDimensions) {
            if (!imageDimensions.areKnown()) {
                Logger.b("RequestActivity", "Unable retrieve image size. Id: %s", Long.valueOf(this.val$requestAttachment.getId()));
                return;
            }
            CellAttachmentLoadingUtil.this.adjustImageViewDimensions(this.val$imageView, imageDimensions);
            CellAttachmentLoadingUtil.this.imageLoadingLogic.loadAttachment(this.val$imageView, this.val$requestAttachment, imageDimensions);
        }

        @Override // aj.f
        public void onError(a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class ImageSizingLogic {
        private static final double ASPECT_RATIO = 1.7777777777777777d;
        private final Map<String, ImageDimensions> cachedDimensions = new HashMap();
        private final ImageDimensions maxSize;
        private final Picasso picasso;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.request.CellAttachmentLoadingUtil$ImageSizingLogic$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends f<ImageDimensions> {
            final /* synthetic */ f val$callback;
            final /* synthetic */ StateRequestAttachment val$requestAttachment;

            AnonymousClass1(StateRequestAttachment stateRequestAttachment, f fVar) {
                this.val$requestAttachment = stateRequestAttachment;
                this.val$callback = fVar;
            }

            @Override // aj.f
            public void onSuccess(ImageDimensions imageDimensions) {
                if (g.b(this.val$requestAttachment.getLocalUri()) && imageDimensions.areKnown()) {
                    ImageSizingLogic.this.cachedDimensions.put(this.val$requestAttachment.getLocalUri(), imageDimensions);
                }
                this.val$callback.onSuccess(imageDimensions);
            }

            @Override // aj.f
            public void onError(a aVar) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes5.dex */
        public static class DefaultStrategy implements DimensionStrategy {
            private DefaultStrategy() {
            }

            /* synthetic */ DefaultStrategy(AnonymousClass1 anonymousClass1) {
                this();
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageSizingLogic.DimensionStrategy
            public void findDimensions(f<ImageDimensions> fVar) {
                fVar.onSuccess(new ImageDimensions());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes5.dex */
        public interface DimensionStrategy {
            void findDimensions(f<ImageDimensions> fVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes5.dex */
        public static class ExistingDimensions implements DimensionStrategy {
            private final int height;
            private final ImageDimensions maxSize;
            private final int width;

            ExistingDimensions(int i10, int i11, ImageDimensions imageDimensions) {
                this.width = i10;
                this.height = i11;
                this.maxSize = imageDimensions;
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageSizingLogic.DimensionStrategy
            public void findDimensions(f<ImageDimensions> fVar) {
                fVar.onSuccess(ImageSizingLogic.determineTargetDimensions(this.width, this.height, this.maxSize.getImageWidth(), this.maxSize.getImageHeight()));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes5.dex */
        public static class ReadFromBitmap implements DimensionStrategy {
            final File file;
            private final ImageDimensions maxSize;

            ReadFromBitmap(File file, ImageDimensions imageDimensions) {
                this.maxSize = imageDimensions;
                this.file = file;
            }

            private ImageDimensions loadImageDimensions(File file) {
                ImageDimensions imageDimensions = new ImageDimensions();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                imageDimensions.setDimensions(options.outWidth, options.outHeight);
                return imageDimensions;
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageSizingLogic.DimensionStrategy
            public void findDimensions(f<ImageDimensions> fVar) {
                ImageDimensions loadImageDimensions = loadImageDimensions(this.file);
                fVar.onSuccess(ImageSizingLogic.determineTargetDimensions(loadImageDimensions.getImageWidth(), loadImageDimensions.getImageHeight(), this.maxSize.getImageWidth(), this.maxSize.getImageHeight()));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes5.dex */
        public static class ReadFromPicasso implements DimensionStrategy {
            private static final List<Target> TARGET_REFERENCE_TRAP = new ArrayList();
            private final ImageDimensions maxSize;
            private final RequestCreator requestCreator;

            /* synthetic */ ReadFromPicasso(RequestCreator requestCreator, ImageDimensions imageDimensions, AnonymousClass1 anonymousClass1) {
                this(requestCreator, imageDimensions);
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageSizingLogic.DimensionStrategy
            public void findDimensions(f<ImageDimensions> fVar) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(fVar);
                TARGET_REFERENCE_TRAP.add(anonymousClass1);
                this.requestCreator.into(anonymousClass1);
            }

            private ReadFromPicasso(RequestCreator requestCreator, ImageDimensions imageDimensions) {
                this.requestCreator = requestCreator;
                this.maxSize = imageDimensions;
            }

            /* renamed from: zendesk.support.request.CellAttachmentLoadingUtil$ImageSizingLogic$ReadFromPicasso$1  reason: invalid class name */
            /* loaded from: classes5.dex */
            class AnonymousClass1 implements Target {
                final /* synthetic */ f val$callback;

                AnonymousClass1(f fVar) {
                    this.val$callback = fVar;
                }

                @Override // com.squareup.picasso.Target
                public void onBitmapFailed(Exception exc, Drawable drawable) {
                    Logger.b("RequestActivity", "Unable to load image.", new Object[0]);
                    this.val$callback.onSuccess(new ImageDimensions());
                    ReadFromPicasso.TARGET_REFERENCE_TRAP.remove(this);
                }

                @Override // com.squareup.picasso.Target
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                    this.val$callback.onSuccess(ImageSizingLogic.determineTargetDimensions(bitmap.getWidth(), bitmap.getHeight(), ReadFromPicasso.this.maxSize.getImageWidth(), ReadFromPicasso.this.maxSize.getImageHeight()));
                    ReadFromPicasso.TARGET_REFERENCE_TRAP.remove(this);
                }

                @Override // com.squareup.picasso.Target
                public void onPrepareLoad(Drawable drawable) {
                }
            }
        }

        ImageSizingLogic(Picasso picasso, Context context) {
            this.picasso = picasso;
            this.maxSize = getMaxSize(context);
        }

        private int calculateMaxWidth(Context context) {
            Resources resources = context.getResources();
            return (resources.getDisplayMetrics().widthPixels - resources.getDimensionPixelSize(R$dimen.zs_request_message_composer_expanded_side_margin)) - resources.getDimensionPixelSize(R$dimen.zs_request_message_margin_side);
        }

        static ImageDimensions determineTargetDimensions(int i10, int i11, int i12, int i13) {
            ImageDimensions imageDimensions = new ImageDimensions();
            int i14 = (int) (i12 / ((i10 * 1.0d) / i11));
            if (i10 > i11) {
                if (i10 > i12) {
                    i10 = i12;
                    i11 = i14;
                }
            } else if (i11 > i14) {
                i10 = Math.min(i12, i10);
                i11 = i14;
            }
            imageDimensions.setDimensions(i10, Math.max(Math.min(i13, i11), 0));
            return imageDimensions;
        }

        private DimensionStrategy getDimensionStrategy(StateRequestAttachment stateRequestAttachment, ImageDimensions imageDimensions) {
            if (stateRequestAttachment.getHeight() > 0 && stateRequestAttachment.getWidth() > 0) {
                return new ExistingDimensions(stateRequestAttachment.getWidth(), stateRequestAttachment.getHeight(), imageDimensions);
            }
            if (g.b(stateRequestAttachment.getLocalUri()) && this.cachedDimensions.containsKey(stateRequestAttachment.getLocalUri())) {
                ImageDimensions imageDimensions2 = this.cachedDimensions.get(stateRequestAttachment.getLocalUri());
                return new ExistingDimensions(imageDimensions2.getImageWidth(), imageDimensions2.getImageHeight(), imageDimensions);
            } else if (stateRequestAttachment.getLocalFile() != null && stateRequestAttachment.getLocalFile().exists() && stateRequestAttachment.getLocalFile().length() > 0) {
                return new ReadFromBitmap(stateRequestAttachment.getLocalFile(), imageDimensions);
            } else {
                if (g.b(stateRequestAttachment.getLocalUri()) && Uri.parse(stateRequestAttachment.getLocalUri()) != null) {
                    return new ReadFromPicasso(this.picasso.load(Uri.parse(stateRequestAttachment.getLocalUri())), imageDimensions, null);
                }
                if (g.b(stateRequestAttachment.getUrl())) {
                    return new ReadFromPicasso(this.picasso.load(stateRequestAttachment.getUrl()), imageDimensions, null);
                }
                Logger.b("RequestActivity", "Can't load dimensions. Id: %s", Long.valueOf(stateRequestAttachment.getId()));
                return new DefaultStrategy(null);
            }
        }

        ImageDimensions getMaxSize() {
            return this.maxSize;
        }

        void loadDimensionsForAttachment(StateRequestAttachment stateRequestAttachment, f<ImageDimensions> fVar) {
            getDimensionStrategy(stateRequestAttachment, this.maxSize).findDimensions(new AnonymousClass1(stateRequestAttachment, fVar));
        }

        private ImageDimensions getMaxSize(Context context) {
            int calculateMaxWidth = calculateMaxWidth(context);
            return new ImageDimensions(calculateMaxWidth, (int) (calculateMaxWidth / ASPECT_RATIO));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes5.dex */
        public static class ImageDimensions {
            private static final int UNKNOWN_DIMENSION = -1;
            private int imageHeight;
            private int imageWidth;

            ImageDimensions(int i10, int i11) {
                this.imageWidth = i10;
                this.imageHeight = i11;
            }

            boolean areKnown() {
                if (this.imageWidth != -1 && this.imageHeight != -1) {
                    return true;
                }
                return false;
            }

            int getImageHeight() {
                return this.imageHeight;
            }

            int getImageWidth() {
                return this.imageWidth;
            }

            void setDimensions(int i10, int i11) {
                this.imageWidth = i10;
                this.imageHeight = i11;
            }

            public String toString() {
                return "ImageDimensions{width=" + this.imageWidth + ", height=" + this.imageHeight + '}';
            }

            ImageDimensions() {
                this.imageWidth = -1;
                this.imageHeight = -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CellAttachmentLoadingUtil(Picasso picasso, Context context) {
        this.imageSizingLogic = new ImageSizingLogic(picasso, context);
        this.imageLoadingLogic = new ImageLoadingLogic(picasso);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustImageViewDimensions(ImageView imageView, ImageSizingLogic.ImageDimensions imageDimensions) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = imageDimensions.getImageWidth();
        layoutParams.height = imageDimensions.getImageHeight();
        imageView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void bindImage(ImageView imageView, StateRequestAttachment stateRequestAttachment) {
        if (!this.imageLoadingLogic.isImageLoading(imageView, stateRequestAttachment)) {
            this.imageLoadingLogic.setImageViewLoading(imageView, stateRequestAttachment);
            adjustImageViewDimensions(imageView, this.imageSizingLogic.getMaxSize());
            this.imageLoadingLogic.initImageView(imageView);
            this.imageSizingLogic.loadDimensionsForAttachment(stateRequestAttachment, new AnonymousClass1(imageView, stateRequestAttachment));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class ImageLoadingLogic {
        private static final int IMAGE_DOWNSCALE_FACTOR = 2;
        private final Picasso picasso;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes5.dex */
        public static class DisplayImageFromLocalSource implements LoadingStrategy {
            private final RequestCreator requestCreator;

            /* synthetic */ DisplayImageFromLocalSource(RequestCreator requestCreator, AnonymousClass1 anonymousClass1) {
                this(requestCreator);
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageLoadingLogic.LoadingStrategy
            public void load(ImageView imageView, ImageSizingLogic.ImageDimensions imageDimensions) {
                ImageLoadingLogic.loadImage(imageView, this.requestCreator.noPlaceholder().noFade(), imageDimensions, null);
            }

            private DisplayImageFromLocalSource(RequestCreator requestCreator) {
                this.requestCreator = requestCreator;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes5.dex */
        public static class DisplayImageFromWeb implements LoadingStrategy {
            final Picasso picasso;
            final String thumbnailUrl;
            final String url;

            /* renamed from: zendesk.support.request.CellAttachmentLoadingUtil$ImageLoadingLogic$DisplayImageFromWeb$1  reason: invalid class name */
            /* loaded from: classes5.dex */
            class AnonymousClass1 implements Callback {
                final /* synthetic */ ImageSizingLogic.ImageDimensions val$imageDimensions;
                final /* synthetic */ ImageView val$imageView;

                AnonymousClass1(ImageView imageView, ImageSizingLogic.ImageDimensions imageDimensions) {
                    this.val$imageView = imageView;
                    this.val$imageDimensions = imageDimensions;
                }

                @Override // com.squareup.picasso.Callback
                public void onError(Exception exc) {
                    Logger.b("RequestActivity", "Unable to load thumbnail. Url: '%s'", DisplayImageFromWeb.this.thumbnailUrl, exc);
                    ImageView imageView = this.val$imageView;
                    DisplayImageFromWeb displayImageFromWeb = DisplayImageFromWeb.this;
                    ImageLoadingLogic.loadImage(imageView, displayImageFromWeb.picasso.load(displayImageFromWeb.url).noPlaceholder(), this.val$imageDimensions, null);
                }

                @Override // com.squareup.picasso.Callback
                public void onSuccess() {
                    ImageView imageView = this.val$imageView;
                    DisplayImageFromWeb displayImageFromWeb = DisplayImageFromWeb.this;
                    ImageLoadingLogic.loadImage(imageView, displayImageFromWeb.picasso.load(displayImageFromWeb.url).noPlaceholder(), this.val$imageDimensions, null);
                }
            }

            /* synthetic */ DisplayImageFromWeb(Picasso picasso, String str, String str2, AnonymousClass1 anonymousClass1) {
                this(picasso, str, str2);
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageLoadingLogic.LoadingStrategy
            public void load(ImageView imageView, ImageSizingLogic.ImageDimensions imageDimensions) {
                ImageLoadingLogic.loadImage(imageView, this.picasso.load(this.thumbnailUrl).transform(PicassoTransformations.getBlurTransformation(imageView.getContext().getApplicationContext())), imageDimensions, new AnonymousClass1(imageView, imageDimensions));
            }

            private DisplayImageFromWeb(Picasso picasso, String str, String str2) {
                this.picasso = picasso;
                this.url = str;
                this.thumbnailUrl = str2;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes5.dex */
        public interface LoadingStrategy {
            void load(ImageView imageView, ImageSizingLogic.ImageDimensions imageDimensions);
        }

        ImageLoadingLogic(Picasso picasso) {
            this.picasso = picasso;
        }

        private LoadingStrategy getLoadingStrategy(StateRequestAttachment stateRequestAttachment) {
            if (stateRequestAttachment.getLocalFile() != null && stateRequestAttachment.getLocalFile().exists() && stateRequestAttachment.getLocalFile().length() > 0) {
                return new DisplayImageFromLocalSource(this.picasso.load(stateRequestAttachment.getLocalFile()), null);
            }
            if (g.b(stateRequestAttachment.getLocalUri()) && Uri.parse(stateRequestAttachment.getLocalUri()) != null) {
                return new DisplayImageFromLocalSource(this.picasso.load(stateRequestAttachment.getParsedLocalUri()), null);
            }
            if (g.b(stateRequestAttachment.getUrl()) && g.b(stateRequestAttachment.getThumbnailUrl())) {
                return new DisplayImageFromWeb(this.picasso, stateRequestAttachment.getUrl(), stateRequestAttachment.getThumbnailUrl(), null);
            }
            Logger.b("RequestActivity", "Can't load image. Id: %s", Long.valueOf(stateRequestAttachment.getId()));
            return new DefaultDisplayStrategy(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void loadImage(ImageView imageView, RequestCreator requestCreator, ImageSizingLogic.ImageDimensions imageDimensions, Callback callback) {
            requestCreator.transform(PicassoTransformations.getRoundedTransformation(imageView.getContext().getResources().getDimensionPixelOffset(R$dimen.zs_request_attachment_corner_radius) / 2)).resize(imageDimensions.getImageWidth() / 2, imageDimensions.getImageHeight() / 2).centerCrop().into(imageView, callback);
        }

        void initImageView(ImageView imageView) {
            this.picasso.cancelRequest(imageView);
            imageView.setImageResource(R$color.zs_color_transparent);
        }

        boolean isImageLoading(ImageView imageView, StateRequestAttachment stateRequestAttachment) {
            Object tag = imageView.getTag();
            if ((tag instanceof StateRequestAttachment) && ((StateRequestAttachment) tag).getId() == stateRequestAttachment.getId()) {
                return true;
            }
            return false;
        }

        void loadAttachment(ImageView imageView, StateRequestAttachment stateRequestAttachment, ImageSizingLogic.ImageDimensions imageDimensions) {
            getLoadingStrategy(stateRequestAttachment).load(imageView, imageDimensions);
        }

        void setImageViewLoading(ImageView imageView, StateRequestAttachment stateRequestAttachment) {
            imageView.setTag(stateRequestAttachment);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes5.dex */
        public static class DefaultDisplayStrategy implements LoadingStrategy {
            private DefaultDisplayStrategy() {
            }

            /* synthetic */ DefaultDisplayStrategy(AnonymousClass1 anonymousClass1) {
                this();
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageLoadingLogic.LoadingStrategy
            public void load(ImageView imageView, ImageSizingLogic.ImageDimensions imageDimensions) {
            }
        }
    }
}
