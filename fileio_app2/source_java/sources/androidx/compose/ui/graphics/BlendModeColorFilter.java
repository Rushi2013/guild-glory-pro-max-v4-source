package androidx.compose.ui.graphics;
/* compiled from: ColorFilter.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B#\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0007\u001a\u00060\bj\u0002`\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/graphics/BlendModeColorFilter;", "Landroidx/compose/ui/graphics/ColorFilter;", "color", "Landroidx/compose/ui/graphics/Color;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "(JILkotlin/jvm/internal/DefaultConstructorMarker;)V", "nativeColorFilter", "Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/NativeColorFilter;", "(JILandroid/graphics/ColorFilter;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBlendMode-0nO6VwU", "()I", "I", "getColor-0d7_KjU", "()J", "J", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BlendModeColorFilter extends androidx.compose.ui.graphics.ColorFilter {
    private final int blendMode;
    private final long color;

    private BlendModeColorFilter(long r7, int r9) {
            r6 = this;
            android.graphics.ColorFilter r4 = androidx.compose.ui.graphics.AndroidColorFilter_androidKt.m3706actualTintColorFilterxETnrds(r7, r9)
            r5 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            r0.<init>(r1, r3, r4, r5)
            return
    }

    private BlendModeColorFilter(long r1, int r3, android.graphics.ColorFilter r4) {
            r0 = this;
            r0.<init>(r4)
            r0.color = r1
            r0.blendMode = r3
            return
    }

    public /* synthetic */ BlendModeColorFilter(long r1, int r3, android.graphics.ColorFilter r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r3, r4)
            return
    }

    public /* synthetic */ BlendModeColorFilter(long r1, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r3)
            return
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.BlendModeColorFilter
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.color
            androidx.compose.ui.graphics.BlendModeColorFilter r8 = (androidx.compose.ui.graphics.BlendModeColorFilter) r8
            long r5 = r8.color
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r7.blendMode
            int r8 = r8.blendMode
            boolean r8 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r8)
            if (r8 != 0) goto L22
            return r2
        L22:
            return r0
    }

    /* renamed from: getBlendMode-0nO6VwU  reason: not valid java name */
    public final int m3784getBlendMode0nO6VwU() {
            r1 = this;
            int r0 = r1.blendMode
            return r0
    }

    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public final long m3785getColor0d7_KjU() {
            r2 = this;
            long r0 = r2.color
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.color
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            int r1 = r2.blendMode
            int r1 = androidx.compose.ui.graphics.BlendMode.m3752hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BlendModeColorFilter(color="
            r0.<init>(r1)
            long r1 = r3.color
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", blendMode="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.blendMode
            java.lang.String r1 = androidx.compose.ui.graphics.BlendMode.m3753toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
