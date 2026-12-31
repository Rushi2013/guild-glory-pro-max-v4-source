package androidx.compose.ui.graphics;
/* compiled from: Canvas.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\"\u0010\u0004\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u001a&\u0010\n\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007\u001a,\u0010\f\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u001a\u001b\u0010\u000f\u001a\u00020\u0005*\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0086\b\u001a+\u0010\u0012\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0086\b¨\u0006\u0017"}, d2 = {"Canvas", "Landroidx/compose/ui/graphics/Canvas;", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "rotate", "", "degrees", "", "pivotX", "pivotY", "rotateRad", "radians", "scale", "sx", "sy", "withSave", "block", "Lkotlin/Function0;", "withSaveLayer", "bounds", "Landroidx/compose/ui/geometry/Rect;", "paint", "Landroidx/compose/ui/graphics/Paint;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CanvasKt {
    public static final androidx.compose.ui.graphics.Canvas Canvas(androidx.compose.ui.graphics.ImageBitmap r0) {
            androidx.compose.ui.graphics.Canvas r0 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.ActualCanvas(r0)
            return r0
    }

    public static final void rotate(androidx.compose.ui.graphics.Canvas r1, float r2, float r3, float r4) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L6
            return
        L6:
            r1.translate(r3, r4)
            r1.rotate(r2)
            float r2 = -r3
            float r3 = -r4
            r1.translate(r2, r3)
            return
    }

    public static final void rotateRad(androidx.compose.ui.graphics.Canvas r0, float r1, float r2, float r3) {
            float r1 = androidx.compose.ui.graphics.DegreesKt.degrees(r1)
            rotate(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void rotateRad$default(androidx.compose.ui.graphics.Canvas r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            r0 = 0
            if (r6 == 0) goto L6
            r3 = r0
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r4 = r0
        Lb:
            rotateRad(r1, r2, r3, r4)
            return
    }

    public static final void scale(androidx.compose.ui.graphics.Canvas r2, float r3, float r4, float r5, float r6) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 != 0) goto Lb
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto Lb
            return
        Lb:
            r2.translate(r5, r6)
            r2.scale(r3, r4)
            float r3 = -r5
            float r4 = -r6
            r2.translate(r3, r4)
            return
    }

    public static /* synthetic */ void scale$default(androidx.compose.ui.graphics.Canvas r0, float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r5 = r5 & 2
            if (r5 == 0) goto L5
            r2 = r1
        L5:
            scale(r0, r1, r2, r3, r4)
            return
    }

    public static final void withSave(androidx.compose.ui.graphics.Canvas r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r0 = 1
            r1.save()     // Catch: java.lang.Throwable -> L11
            r2.invoke()     // Catch: java.lang.Throwable -> L11
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            r1.restore()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return
        L11:
            r2 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            r1.restore()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r2
    }

    public static final void withSaveLayer(androidx.compose.ui.graphics.Canvas r1, androidx.compose.ui.geometry.Rect r2, androidx.compose.ui.graphics.Paint r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
            r0 = 1
            r1.saveLayer(r2, r3)     // Catch: java.lang.Throwable -> L11
            r4.invoke()     // Catch: java.lang.Throwable -> L11
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            r1.restore()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return
        L11:
            r2 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            r1.restore()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r2
    }
}
