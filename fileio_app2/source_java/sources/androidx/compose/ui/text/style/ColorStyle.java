package androidx.compose.ui.text.style;
/* compiled from: TextForegroundStyle.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0012\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0010\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/text/style/ColorStyle;", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "value", "Landroidx/compose/ui/graphics/Color;", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "alpha", "", "getAlpha", "()F", "brush", "Landroidx/compose/ui/graphics/Brush;", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "color", "getColor-0d7_KjU", "()J", "getValue-0d7_KjU", "J", "component1", "component1-0d7_KjU", "copy", "copy-8_81llA", "(J)Landroidx/compose/ui/text/style/ColorStyle;", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ColorStyle implements androidx.compose.ui.text.style.TextForegroundStyle {
    private final long value;

    private ColorStyle(long r3) {
            r2 = this;
            r2.<init>()
            r2.value = r3
            r0 = 16
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto Lc
            return
        Lc:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead."
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public /* synthetic */ ColorStyle(long r1, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    /* renamed from: copy-8_81llA$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.style.ColorStyle m6087copy8_81llA$default(androidx.compose.ui.text.style.ColorStyle r0, long r1, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L6
            long r1 = r0.value
        L6:
            androidx.compose.ui.text.style.ColorStyle r0 = r0.m6089copy8_81llA(r1)
            return r0
    }

    /* renamed from: component1-0d7_KjU  reason: not valid java name */
    public final long m6088component10d7_KjU() {
            r2 = this;
            long r0 = r2.value
            return r0
    }

    /* renamed from: copy-8_81llA  reason: not valid java name */
    public final androidx.compose.ui.text.style.ColorStyle m6089copy8_81llA(long r3) {
            r2 = this;
            androidx.compose.ui.text.style.ColorStyle r0 = new androidx.compose.ui.text.style.ColorStyle
            r1 = 0
            r0.<init>(r3, r1)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.text.style.ColorStyle
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.style.ColorStyle r8 = (androidx.compose.ui.text.style.ColorStyle) r8
            long r3 = r7.value
            long r5 = r8.value
            boolean r8 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r8 != 0) goto L17
            return r2
        L17:
            return r0
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    public float getAlpha() {
            r2 = this;
            long r0 = r2.mo6086getColor0d7_KjU()
            float r0 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r0)
            return r0
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    public androidx.compose.ui.graphics.Brush getBrush() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    /* renamed from: getColor-0d7_KjU */
    public long mo6086getColor0d7_KjU() {
            r2 = this;
            long r0 = r2.value
            return r0
    }

    /* renamed from: getValue-0d7_KjU  reason: not valid java name */
    public final long m6090getValue0d7_KjU() {
            r2 = this;
            long r0 = r2.value
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.value
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ColorStyle(value="
            r0.<init>(r1)
            long r1 = r3.value
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
