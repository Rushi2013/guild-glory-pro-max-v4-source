package androidx.compose.ui.graphics.painter;
/* compiled from: BrushPainter.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0014J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0013\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\f\u0010\u0019\u001a\u00020\u001a*\u00020\u001bH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/graphics/painter/BrushPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "brush", "Landroidx/compose/ui/graphics/Brush;", "(Landroidx/compose/ui/graphics/Brush;)V", "alpha", "", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "()J", "applyAlpha", "", "applyColorFilter", "equals", "other", "", "hashCode", "", "toString", "", "onDraw", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BrushPainter extends androidx.compose.ui.graphics.painter.Painter {
    private float alpha;
    private final androidx.compose.ui.graphics.Brush brush;
    private androidx.compose.ui.graphics.ColorFilter colorFilter;

    public BrushPainter(androidx.compose.ui.graphics.Brush r1) {
            r0 = this;
            r0.<init>()
            r0.brush = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.alpha = r1
            return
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

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.graphics.painter.BrushPainter
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.graphics.Brush r1 = r3.brush
            androidx.compose.ui.graphics.painter.BrushPainter r4 = (androidx.compose.ui.graphics.painter.BrushPainter) r4
            androidx.compose.ui.graphics.Brush r4 = r4.brush
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final androidx.compose.ui.graphics.Brush getBrush() {
            r1 = this;
            androidx.compose.ui.graphics.Brush r0 = r1.brush
            return r0
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public long mo4516getIntrinsicSizeNHjbRc() {
            r2 = this;
            androidx.compose.ui.graphics.Brush r0 = r2.brush
            long r0 = r0.mo3788getIntrinsicSizeNHjbRc()
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.ui.graphics.Brush r0 = r1.brush
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected void onDraw(androidx.compose.ui.graphics.drawscope.DrawScope r13) {
            r12 = this;
            androidx.compose.ui.graphics.Brush r1 = r12.brush
            float r6 = r12.alpha
            androidx.compose.ui.graphics.ColorFilter r8 = r12.colorFilter
            r10 = 86
            r11 = 0
            r2 = 0
            r4 = 0
            r7 = 0
            r9 = 0
            r0 = r13
            androidx.compose.ui.graphics.drawscope.DrawScope.m4389drawRectAsUm42w$default(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BrushPainter(brush="
            r0.<init>(r1)
            androidx.compose.ui.graphics.Brush r1 = r2.brush
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
