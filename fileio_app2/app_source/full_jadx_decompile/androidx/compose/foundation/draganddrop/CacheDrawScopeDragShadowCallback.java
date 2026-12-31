package androidx.compose.foundation.draganddrop;
/* compiled from: AndroidDragAndDropSource.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/draganddrop/CacheDrawScopeDragShadowCallback;", "", "()V", "cachedPicture", "Landroid/graphics/Picture;", "cachePicture", "Landroidx/compose/ui/draw/DrawResult;", "scope", "Landroidx/compose/ui/draw/CacheDrawScope;", "drawDragShadow", "", "drawScope", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CacheDrawScopeDragShadowCallback {
    private android.graphics.Picture cachedPicture;

    public CacheDrawScopeDragShadowCallback() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.ui.draw.DrawResult cachePicture(androidx.compose.ui.draw.CacheDrawScope r5) {
            r4 = this;
            android.graphics.Picture r0 = new android.graphics.Picture
            r0.<init>()
            r4.cachedPicture = r0
            long r1 = r5.m3489getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            int r1 = (int) r1
            long r2 = r5.m3489getSizeNHjbRc()
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            int r2 = (int) r2
            androidx.compose.foundation.draganddrop.CacheDrawScopeDragShadowCallback$cachePicture$1$1 r3 = new androidx.compose.foundation.draganddrop.CacheDrawScopeDragShadowCallback$cachePicture$1$1
            r3.<init>(r0, r1, r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.draw.DrawResult r5 = r5.onDrawWithContent(r3)
            return r5
    }

    public final void drawDragShadow(androidx.compose.ui.graphics.drawscope.DrawScope r2) {
            r1 = this;
            android.graphics.Picture r0 = r1.cachedPicture
            if (r0 == 0) goto L14
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r2.getDrawContext()
            androidx.compose.ui.graphics.Canvas r2 = r2.getCanvas()
            android.graphics.Canvas r2 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r2)
            r2.drawPicture(r0)
            return
        L14:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "No cached drag shadow. Check if Modifier.cacheDragShadow(painter) was called."
            r2.<init>(r0)
            throw r2
    }
}
