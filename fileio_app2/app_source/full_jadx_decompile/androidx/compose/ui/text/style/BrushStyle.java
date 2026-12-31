package androidx.compose.ui.text.style;
/* compiled from: TextForegroundStyle.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000e8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/text/style/BrushStyle;", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "value", "Landroidx/compose/ui/graphics/ShaderBrush;", "alpha", "", "(Landroidx/compose/ui/graphics/ShaderBrush;F)V", "getAlpha", "()F", "brush", "Landroidx/compose/ui/graphics/Brush;", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "color", "Landroidx/compose/ui/graphics/Color;", "getColor-0d7_KjU", "()J", "getValue", "()Landroidx/compose/ui/graphics/ShaderBrush;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BrushStyle implements androidx.compose.ui.text.style.TextForegroundStyle {
    private final float alpha;
    private final androidx.compose.ui.graphics.ShaderBrush value;

    public BrushStyle(androidx.compose.ui.graphics.ShaderBrush r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            r0.alpha = r2
            return
    }

    public static /* synthetic */ androidx.compose.ui.text.style.BrushStyle copy$default(androidx.compose.ui.text.style.BrushStyle r0, androidx.compose.ui.graphics.ShaderBrush r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            androidx.compose.ui.graphics.ShaderBrush r1 = r0.value
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            float r2 = r0.alpha
        Lc:
            androidx.compose.ui.text.style.BrushStyle r0 = r0.copy(r1, r2)
            return r0
    }

    public final androidx.compose.ui.graphics.ShaderBrush component1() {
            r1 = this;
            androidx.compose.ui.graphics.ShaderBrush r0 = r1.value
            return r0
    }

    public final float component2() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final androidx.compose.ui.text.style.BrushStyle copy(androidx.compose.ui.graphics.ShaderBrush r2, float r3) {
            r1 = this;
            androidx.compose.ui.text.style.BrushStyle r0 = new androidx.compose.ui.text.style.BrushStyle
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.style.BrushStyle
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.style.BrushStyle r5 = (androidx.compose.ui.text.style.BrushStyle) r5
            androidx.compose.ui.graphics.ShaderBrush r1 = r4.value
            androidx.compose.ui.graphics.ShaderBrush r3 = r5.value
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            float r1 = r4.alpha
            float r5 = r5.alpha
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L22
            return r2
        L22:
            return r0
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    public float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    public androidx.compose.ui.graphics.Brush getBrush() {
            r1 = this;
            androidx.compose.ui.graphics.ShaderBrush r0 = r1.value
            androidx.compose.ui.graphics.Brush r0 = (androidx.compose.ui.graphics.Brush) r0
            return r0
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public long mo6086getColor0d7_KjU() {
            r2 = this;
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3876getUnspecified0d7_KjU()
            return r0
    }

    public final androidx.compose.ui.graphics.ShaderBrush getValue() {
            r1 = this;
            androidx.compose.ui.graphics.ShaderBrush r0 = r1.value
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.graphics.ShaderBrush r0 = r2.value
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float r1 = r2.alpha
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BrushStyle(value="
            r0.<init>(r1)
            androidx.compose.ui.graphics.ShaderBrush r1 = r2.value
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", alpha="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.alpha
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
