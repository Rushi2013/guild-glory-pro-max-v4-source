package androidx.compose.ui.graphics.painter;
/* compiled from: BitmapPainter.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"BitmapPainter", "Landroidx/compose/ui/graphics/painter/BitmapPainter;", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "srcOffset", "Landroidx/compose/ui/unit/IntOffset;", "srcSize", "Landroidx/compose/ui/unit/IntSize;", "filterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "BitmapPainter-QZhYCtY", "(Landroidx/compose/ui/graphics/ImageBitmap;JJI)Landroidx/compose/ui/graphics/painter/BitmapPainter;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BitmapPainterKt {
    /* renamed from: BitmapPainter-QZhYCtY  reason: not valid java name */
    public static final androidx.compose.ui.graphics.painter.BitmapPainter m4518BitmapPainterQZhYCtY(androidx.compose.ui.graphics.ImageBitmap r8, long r9, long r11, int r13) {
            androidx.compose.ui.graphics.painter.BitmapPainter r7 = new androidx.compose.ui.graphics.painter.BitmapPainter
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r11
            r0.<init>(r1, r2, r4, r6)
            r7.m4517setFilterQualityvDHp3xo$ui_graphics_release(r13)
            return r7
    }

    /* renamed from: BitmapPainter-QZhYCtY$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.graphics.painter.BitmapPainter m4519BitmapPainterQZhYCtY$default(androidx.compose.ui.graphics.ImageBitmap r6, long r7, long r9, int r11, int r12, java.lang.Object r13) {
            r13 = r12 & 2
            if (r13 == 0) goto La
            androidx.compose.ui.unit.IntOffset$Companion r7 = androidx.compose.ui.unit.IntOffset.Companion
            long r7 = r7.m6437getZeronOccac()
        La:
            r1 = r7
            r7 = r12 & 4
            if (r7 == 0) goto L1b
            int r7 = r6.getWidth()
            int r8 = r6.getHeight()
            long r9 = androidx.compose.ui.unit.IntSizeKt.IntSize(r7, r8)
        L1b:
            r3 = r9
            r7 = r12 & 8
            if (r7 == 0) goto L26
            androidx.compose.ui.graphics.FilterQuality$Companion r7 = androidx.compose.ui.graphics.FilterQuality.Companion
            int r11 = r7.m3940getLowfv9h1I()
        L26:
            r5 = r11
            r0 = r6
            androidx.compose.ui.graphics.painter.BitmapPainter r6 = m4518BitmapPainterQZhYCtY(r0, r1, r3, r5)
            return r6
    }
}
