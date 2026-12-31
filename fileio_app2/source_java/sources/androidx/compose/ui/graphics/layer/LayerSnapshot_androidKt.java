package androidx.compose.ui.graphics.layer;
/* compiled from: LayerSnapshot.android.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toBitmap", "Landroid/graphics/Bitmap;", "Landroid/media/Image;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayerSnapshot_androidKt {
    public static final /* synthetic */ android.graphics.Bitmap access$toBitmap(android.media.Image r0) {
            android.graphics.Bitmap r0 = toBitmap(r0)
            return r0
    }

    private static final android.graphics.Bitmap toBitmap(android.media.Image r7) {
            android.media.Image$Plane[] r0 = r7.getPlanes()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1 = 0
            r0 = r0[r1]
            int r2 = r7.getWidth()
            int r3 = r7.getHeight()
            int r2 = r2 * r3
            int[] r3 = new int[r2]
            java.nio.ByteBuffer r0 = r0.getBuffer()
            java.nio.IntBuffer r0 = r0.asIntBuffer()
            r0.get(r3)
        L20:
            if (r1 >= r2) goto L3f
            r0 = r3[r1]
            r4 = r0 & 255(0xff, float:3.57E-43)
            int r5 = r0 >> 8
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r6 = r0 >> 16
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r0 = r0 >> 24
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r4 = androidx.compose.ui.graphics.ColorKt.Color(r4, r5, r6, r0)
            int r0 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r4)
            r3[r1] = r0
            int r1 = r1 + 1
            goto L20
        L3f:
            int r0 = r7.getWidth()
            int r7 = r7.getHeight()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r3, r0, r7, r1)
            return r7
    }
}
