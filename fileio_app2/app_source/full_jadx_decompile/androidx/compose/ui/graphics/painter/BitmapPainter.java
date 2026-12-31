package androidx.compose.ui.graphics.painter;
/* compiled from: BitmapPainter.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\nH\u0014J\u0012\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\u0013\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\"\u0010$\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\f\u0010'\u001a\u00020(*\u00020)H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u00020\u000eX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0004\u001a\u00020\u0005X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, d2 = {"Landroidx/compose/ui/graphics/painter/BitmapPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "srcOffset", "Landroidx/compose/ui/unit/IntOffset;", "srcSize", "Landroidx/compose/ui/unit/IntSize;", "(Landroidx/compose/ui/graphics/ImageBitmap;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "filterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "getFilterQuality-f-v9h1I$ui_graphics_release", "()I", "setFilterQuality-vDHp3xo$ui_graphics_release", "(I)V", "I", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "()J", "size", "J", "applyAlpha", "", "applyColorFilter", "equals", "other", "", "hashCode", "", "toString", "", "validateSize", "validateSize-N5eqBDc", "(JJ)J", "onDraw", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BitmapPainter extends androidx.compose.ui.graphics.painter.Painter {
    private float alpha;
    private androidx.compose.ui.graphics.ColorFilter colorFilter;
    private int filterQuality;
    private final androidx.compose.ui.graphics.ImageBitmap image;
    private final long size;
    private final long srcOffset;
    private final long srcSize;

    private BitmapPainter(androidx.compose.ui.graphics.ImageBitmap r1, long r2, long r4) {
            r0 = this;
            r0.<init>()
            r0.image = r1
            r0.srcOffset = r2
            r0.srcSize = r4
            androidx.compose.ui.graphics.FilterQuality$Companion r1 = androidx.compose.ui.graphics.FilterQuality.Companion
            int r1 = r1.m3940getLowfv9h1I()
            r0.filterQuality = r1
            long r1 = r0.m4514validateSizeN5eqBDc(r2, r4)
            r0.size = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.alpha = r1
            return
    }

    public /* synthetic */ BitmapPainter(androidx.compose.ui.graphics.ImageBitmap r8, long r9, long r11, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 2
            if (r14 == 0) goto La
            androidx.compose.ui.unit.IntOffset$Companion r9 = androidx.compose.ui.unit.IntOffset.Companion
            long r9 = r9.m6437getZeronOccac()
        La:
            r2 = r9
            r9 = r13 & 4
            if (r9 == 0) goto L1b
            int r9 = r8.getWidth()
            int r10 = r8.getHeight()
            long r11 = androidx.compose.ui.unit.IntSizeKt.IntSize(r9, r10)
        L1b:
            r4 = r11
            r6 = 0
            r0 = r7
            r1 = r8
            r0.<init>(r1, r2, r4, r6)
            return
    }

    public /* synthetic */ BitmapPainter(androidx.compose.ui.graphics.ImageBitmap r1, long r2, long r4, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r4)
            return
    }

    /* renamed from: validateSize-N5eqBDc  reason: not valid java name */
    private final long m4514validateSizeN5eqBDc(long r2, long r4) {
            r1 = this;
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            if (r0 < 0) goto L31
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r2)
            if (r2 < 0) goto L31
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            if (r2 < 0) goto L31
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            if (r2 < 0) goto L31
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            androidx.compose.ui.graphics.ImageBitmap r3 = r1.image
            int r3 = r3.getWidth()
            if (r2 > r3) goto L31
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            androidx.compose.ui.graphics.ImageBitmap r3 = r1.image
            int r3 = r3.getHeight()
            if (r2 > r3) goto L31
            return r4
        L31:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Failed requirement."
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyAlpha(float r1) {
            r0 = this;
            r0.alpha = r1
            r1 = 1
            return r1
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyColorFilter(androidx.compose.ui.graphics.ColorFilter r1) {
            r0 = this;
            r0.colorFilter = r1
            r1 = 1
            return r1
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.painter.BitmapPainter
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.graphics.ImageBitmap r1 = r7.image
            androidx.compose.ui.graphics.painter.BitmapPainter r8 = (androidx.compose.ui.graphics.painter.BitmapPainter) r8
            androidx.compose.ui.graphics.ImageBitmap r3 = r8.image
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.srcOffset
            long r5 = r8.srcOffset
            boolean r1 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.srcSize
            long r5 = r8.srcSize
            boolean r1 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            int r1 = r7.filterQuality
            int r8 = r8.filterQuality
            boolean r8 = androidx.compose.ui.graphics.FilterQuality.m3935equalsimpl0(r1, r8)
            if (r8 != 0) goto L38
            return r2
        L38:
            return r0
    }

    /* renamed from: getFilterQuality-f-v9h1I$ui_graphics_release  reason: not valid java name */
    public final int m4515getFilterQualityfv9h1I$ui_graphics_release() {
            r1 = this;
            int r0 = r1.filterQuality
            return r0
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc  reason: not valid java name */
    public long mo4516getIntrinsicSizeNHjbRc() {
            r2 = this;
            long r0 = r2.size
            long r0 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r0)
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.ui.graphics.ImageBitmap r0 = r3.image
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.srcOffset
            int r1 = androidx.compose.ui.unit.IntOffset.m6429hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.srcSize
            int r1 = androidx.compose.ui.unit.IntSize.m6470hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.filterQuality
            int r1 = androidx.compose.ui.graphics.FilterQuality.m3936hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected void onDraw(androidx.compose.ui.graphics.drawscope.DrawScope r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            androidx.compose.ui.graphics.ImageBitmap r2 = r0.image
            long r3 = r0.srcOffset
            long r5 = r0.srcSize
            long r7 = r19.mo4396getSizeNHjbRc()
            float r7 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r7)
            int r7 = java.lang.Math.round(r7)
            long r8 = r19.mo4396getSizeNHjbRc()
            float r8 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r8)
            int r8 = java.lang.Math.round(r8)
            long r9 = androidx.compose.ui.unit.IntSizeKt.IntSize(r7, r8)
            float r11 = r0.alpha
            androidx.compose.ui.graphics.ColorFilter r13 = r0.colorFilter
            int r15 = r0.filterQuality
            r16 = 328(0x148, float:4.6E-43)
            r17 = 0
            r7 = 0
            r12 = 0
            r14 = 0
            androidx.compose.ui.graphics.drawscope.DrawScope.m4379drawImageAZ2fEMs$default(r1, r2, r3, r5, r7, r9, r11, r12, r13, r14, r15, r16, r17)
            return
    }

    /* renamed from: setFilterQuality-vDHp3xo$ui_graphics_release  reason: not valid java name */
    public final void m4517setFilterQualityvDHp3xo$ui_graphics_release(int r1) {
            r0 = this;
            r0.filterQuality = r1
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BitmapPainter(image="
            r0.<init>(r1)
            androidx.compose.ui.graphics.ImageBitmap r1 = r3.image
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", srcOffset="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.srcOffset
            java.lang.String r1 = androidx.compose.ui.unit.IntOffset.m6434toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", srcSize="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.srcSize
            java.lang.String r1 = androidx.compose.ui.unit.IntSize.m6472toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", filterQuality="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.filterQuality
            java.lang.String r1 = androidx.compose.ui.graphics.FilterQuality.m3937toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
