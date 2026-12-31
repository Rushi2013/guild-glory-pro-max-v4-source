package androidx.compose.ui.graphics;
/* compiled from: AndroidCanvas.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0019\u0010\u0002\u001a\u00060\u0001j\u0002`\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006*\n\u0010\f\"\u00020\u00012\u00020\u0001¨\u0006\r"}, d2 = {"EmptyCanvas", "Landroid/graphics/Canvas;", "nativeCanvas", "Landroidx/compose/ui/graphics/NativeCanvas;", "Landroidx/compose/ui/graphics/Canvas;", "getNativeCanvas", "(Landroidx/compose/ui/graphics/Canvas;)Landroid/graphics/Canvas;", "ActualCanvas", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "Canvas", "c", "NativeCanvas", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidCanvas_androidKt {
    private static final android.graphics.Canvas EmptyCanvas = null;

    static {
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>()
            androidx.compose.ui.graphics.AndroidCanvas_androidKt.EmptyCanvas = r0
            return
    }

    public static final androidx.compose.ui.graphics.Canvas ActualCanvas(androidx.compose.ui.graphics.ImageBitmap r2) {
            androidx.compose.ui.graphics.AndroidCanvas r0 = new androidx.compose.ui.graphics.AndroidCanvas
            r0.<init>()
            android.graphics.Canvas r1 = new android.graphics.Canvas
            android.graphics.Bitmap r2 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.asAndroidBitmap(r2)
            r1.<init>(r2)
            r0.setInternalCanvas(r1)
            androidx.compose.ui.graphics.Canvas r0 = (androidx.compose.ui.graphics.Canvas) r0
            return r0
    }

    public static final androidx.compose.ui.graphics.Canvas Canvas(android.graphics.Canvas r1) {
            androidx.compose.ui.graphics.AndroidCanvas r0 = new androidx.compose.ui.graphics.AndroidCanvas
            r0.<init>()
            r0.setInternalCanvas(r1)
            androidx.compose.ui.graphics.Canvas r0 = (androidx.compose.ui.graphics.Canvas) r0
            return r0
    }

    public static final /* synthetic */ android.graphics.Canvas access$getEmptyCanvas$p() {
            android.graphics.Canvas r0 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.EmptyCanvas
            return r0
    }

    public static final android.graphics.Canvas getNativeCanvas(androidx.compose.ui.graphics.Canvas r1) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.ui.graphics.AndroidCanvas r1 = (androidx.compose.ui.graphics.AndroidCanvas) r1
            android.graphics.Canvas r1 = r1.getInternalCanvas()
            return r1
    }
}
