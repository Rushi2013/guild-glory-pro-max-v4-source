package androidx.compose.ui.graphics;
/* compiled from: ImageBitmap.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\bf\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cJ\b\u0010\u0013\u001a\u00020\u0014H&JL\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u000fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\tR\u0012\u0010\u0011\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\tø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/ImageBitmap;", "", "colorSpace", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "getColorSpace", "()Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "config", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "getConfig-_sVssgQ", "()I", "hasAlpha", "", "getHasAlpha", "()Z", "height", "", "getHeight", "width", "getWidth", "prepareToDraw", "", "readPixels", "buffer", "", "startX", "startY", "bufferOffset", "stride", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ImageBitmap {
    public static final androidx.compose.ui.graphics.ImageBitmap.Companion Companion = null;

    /* compiled from: ImageBitmap.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/ImageBitmap$Companion;", "", "()V", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.graphics.ImageBitmap.Companion $$INSTANCE = null;

        static {
                androidx.compose.ui.graphics.ImageBitmap$Companion r0 = new androidx.compose.ui.graphics.ImageBitmap$Companion
                r0.<init>()
                androidx.compose.ui.graphics.ImageBitmap.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* compiled from: ImageBitmap.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void readPixels$default(androidx.compose.ui.graphics.ImageBitmap r0, int[] r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, java.lang.Object r9) {
                androidx.compose.ui.graphics.ImageBitmap.readPixels$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return
        }
    }

    static {
            androidx.compose.ui.graphics.ImageBitmap$Companion r0 = androidx.compose.ui.graphics.ImageBitmap.Companion.$$INSTANCE
            androidx.compose.ui.graphics.ImageBitmap.Companion = r0
            return
    }

    static /* synthetic */ void readPixels$default(androidx.compose.ui.graphics.ImageBitmap r6, int[] r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, java.lang.Object r15) {
            if (r15 != 0) goto L3e
            r0 = r14 & 2
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r1
            goto La
        L9:
            r0 = r8
        La:
            r2 = r14 & 4
            if (r2 == 0) goto L10
            r2 = r1
            goto L11
        L10:
            r2 = r9
        L11:
            r3 = r14 & 8
            if (r3 == 0) goto L1a
            int r3 = r6.getWidth()
            goto L1b
        L1a:
            r3 = r10
        L1b:
            r4 = r14 & 16
            if (r4 == 0) goto L24
            int r4 = r6.getHeight()
            goto L25
        L24:
            r4 = r11
        L25:
            r5 = r14 & 32
            if (r5 == 0) goto L2a
            goto L2b
        L2a:
            r1 = r12
        L2b:
            r5 = r14 & 64
            if (r5 == 0) goto L31
            r5 = r3
            goto L32
        L31:
            r5 = r13
        L32:
            r8 = r6
            r9 = r7
            r10 = r0
            r11 = r2
            r12 = r3
            r13 = r4
            r14 = r1
            r15 = r5
            r8.readPixels(r9, r10, r11, r12, r13, r14, r15)
            return
        L3e:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: readPixels"
            r0.<init>(r1)
            throw r0
    }

    androidx.compose.ui.graphics.colorspace.ColorSpace getColorSpace();

    /* renamed from: getConfig-_sVssgQ */
    int mo3707getConfig_sVssgQ();

    boolean getHasAlpha();

    int getHeight();

    int getWidth();

    void prepareToDraw();

    void readPixels(int[] r1, int r2, int r3, int r4, int r5, int r6, int r7);
}
