package androidx.compose.ui.graphics.painter;
/* compiled from: ColorPainter.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0014J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u0013\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\f\u0010\u0019\u001a\u00020\u001a*\u00020\u001bH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u00020\rX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/graphics/painter/ColorPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "color", "Landroidx/compose/ui/graphics/Color;", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "alpha", "", "getColor-0d7_KjU", "()J", "J", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "applyAlpha", "", "applyColorFilter", "equals", "other", "", "hashCode", "", "toString", "", "onDraw", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ColorPainter extends androidx.compose.ui.graphics.painter.Painter {
    private float alpha;
    private final long color;
    private androidx.compose.ui.graphics.ColorFilter colorFilter;
    private final long intrinsicSize;

    private ColorPainter(long r1) {
            r0 = this;
            r0.<init>()
            r0.color = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.alpha = r1
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            long r1 = r1.m3676getUnspecifiedNHjbRc()
            r0.intrinsicSize = r1
            return
    }

    public /* synthetic */ ColorPainter(long r1, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1)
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

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.painter.ColorPainter
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.color
            androidx.compose.ui.graphics.painter.ColorPainter r8 = (androidx.compose.ui.graphics.painter.ColorPainter) r8
            long r5 = r8.color
            boolean r8 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r8 != 0) goto L17
            return r2
        L17:
            return r0
    }

    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public final long m4520getColor0d7_KjU() {
            r2 = this;
            long r0 = r2.color
            return r0
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public long mo4516getIntrinsicSizeNHjbRc() {
            r2 = this;
            long r0 = r2.intrinsicSize
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.color
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected void onDraw(androidx.compose.ui.graphics.drawscope.DrawScope r14) {
            r13 = this;
            long r1 = r13.color
            float r7 = r13.alpha
            androidx.compose.ui.graphics.ColorFilter r9 = r13.colorFilter
            r11 = 86
            r12 = 0
            r3 = 0
            r5 = 0
            r8 = 0
            r10 = 0
            r0 = r14
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r0, r1, r3, r5, r7, r8, r9, r10, r11, r12)
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ColorPainter(color="
            r0.<init>(r1)
            long r1 = r3.color
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
