package androidx.compose.ui.graphics;
/* compiled from: ColorFilter.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001d\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0002\u0010\bJ\u001a\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0015\u0010\u0014\u001a\u00020\u0003H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/graphics/ColorMatrixColorFilter;", "Landroidx/compose/ui/graphics/ColorFilter;", "colorMatrix", "Landroidx/compose/ui/graphics/ColorMatrix;", "([FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "nativeColorFilter", "Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/NativeColorFilter;", "([FLandroid/graphics/ColorFilter;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "[F", "copyColorMatrix", "targetColorMatrix", "copyColorMatrix-gBh15pI", "([F)[F", "equals", "", "other", "", "hashCode", "", "obtainColorMatrix", "obtainColorMatrix-p10-uLo", "()[F", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ColorMatrixColorFilter extends androidx.compose.ui.graphics.ColorFilter {
    private float[] colorMatrix;

    private ColorMatrixColorFilter(float[] r3) {
            r2 = this;
            android.graphics.ColorFilter r0 = androidx.compose.ui.graphics.AndroidColorFilter_androidKt.m3704actualColorMatrixColorFilterjHGOpc(r3)
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    private ColorMatrixColorFilter(float[] r1, android.graphics.ColorFilter r2) {
            r0 = this;
            r0.<init>(r2)
            r0.colorMatrix = r1
            return
    }

    public /* synthetic */ ColorMatrixColorFilter(float[] r1, android.graphics.ColorFilter r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public /* synthetic */ ColorMatrixColorFilter(float[] r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    /* renamed from: copyColorMatrix-gBh15pI$default  reason: not valid java name */
    public static /* synthetic */ float[] m3917copyColorMatrixgBh15pI$default(androidx.compose.ui.graphics.ColorMatrixColorFilter r0, float[] r1, int r2, java.lang.Object r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L9
            r1 = 0
            float[] r1 = androidx.compose.ui.graphics.ColorMatrix.m3897constructorimpl$default(r1, r3, r1)
        L9:
            float[] r0 = r0.m3919copyColorMatrixgBh15pI(r1)
            return r0
    }

    /* renamed from: obtainColorMatrix-p10-uLo  reason: not valid java name */
    private final float[] m3918obtainColorMatrixp10uLo() {
            r1 = this;
            float[] r0 = r1.colorMatrix
            if (r0 != 0) goto Le
            android.graphics.ColorFilter r0 = r1.getNativeColorFilter$ui_graphics_release()
            float[] r0 = androidx.compose.ui.graphics.AndroidColorFilter_androidKt.actualColorMatrixFromFilter(r0)
            r1.colorMatrix = r0
        Le:
            return r0
    }

    /* renamed from: copyColorMatrix-gBh15pI  reason: not valid java name */
    public final float[] m3919copyColorMatrixgBh15pI(float[] r8) {
            r7 = this;
            float[] r0 = r7.m3918obtainColorMatrixp10uLo()
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            kotlin.collections.ArraysKt.copyInto$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.graphics.ColorMatrixColorFilter
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float[] r1 = r3.m3918obtainColorMatrixp10uLo()
            androidx.compose.ui.graphics.ColorMatrixColorFilter r4 = (androidx.compose.ui.graphics.ColorMatrixColorFilter) r4
            float[] r4 = r4.m3918obtainColorMatrixp10uLo()
            boolean r4 = java.util.Arrays.equals(r1, r4)
            if (r4 != 0) goto L1b
            return r2
        L1b:
            return r0
    }

    public int hashCode() {
            r1 = this;
            float[] r0 = r1.colorMatrix
            if (r0 == 0) goto L9
            int r0 = androidx.compose.ui.graphics.ColorMatrix.m3904hashCodeimpl(r0)
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ColorMatrixColorFilter(colorMatrix="
            r0.<init>(r1)
            float[] r1 = r2.colorMatrix
            if (r1 != 0) goto Le
            java.lang.String r1 = "null"
            goto L12
        Le:
            java.lang.String r1 = androidx.compose.ui.graphics.ColorMatrix.m3915toStringimpl(r1)
        L12:
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
