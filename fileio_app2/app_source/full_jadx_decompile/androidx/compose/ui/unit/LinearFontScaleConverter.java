package androidx.compose.ui.unit;
/* compiled from: AndroidDensity.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0003HÂ\u0003J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/unit/LinearFontScaleConverter;", "Landroidx/compose/ui/unit/fontscaling/FontScaleConverter;", "fontScale", "", "(F)V", "component1", "convertDpToSp", "dp", "convertSpToDp", "sp", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LinearFontScaleConverter implements androidx.compose.ui.unit.fontscaling.FontScaleConverter {
    private final float fontScale;

    public LinearFontScaleConverter(float r1) {
            r0 = this;
            r0.<init>()
            r0.fontScale = r1
            return
    }

    private final float component1() {
            r1 = this;
            float r0 = r1.fontScale
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.unit.LinearFontScaleConverter copy$default(androidx.compose.ui.unit.LinearFontScaleConverter r0, float r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            float r1 = r0.fontScale
        L6:
            androidx.compose.ui.unit.LinearFontScaleConverter r0 = r0.copy(r1)
            return r0
    }

    @Override // androidx.compose.ui.unit.fontscaling.FontScaleConverter
    public float convertDpToSp(float r2) {
            r1 = this;
            float r0 = r1.fontScale
            float r2 = r2 / r0
            return r2
    }

    @Override // androidx.compose.ui.unit.fontscaling.FontScaleConverter
    public float convertSpToDp(float r2) {
            r1 = this;
            float r0 = r1.fontScale
            float r2 = r2 * r0
            return r2
    }

    public final androidx.compose.ui.unit.LinearFontScaleConverter copy(float r2) {
            r1 = this;
            androidx.compose.ui.unit.LinearFontScaleConverter r0 = new androidx.compose.ui.unit.LinearFontScaleConverter
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.unit.LinearFontScaleConverter
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.unit.LinearFontScaleConverter r4 = (androidx.compose.ui.unit.LinearFontScaleConverter) r4
            float r1 = r3.fontScale
            float r4 = r4.fontScale
            int r4 = java.lang.Float.compare(r1, r4)
            if (r4 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public int hashCode() {
            r1 = this;
            float r0 = r1.fontScale
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LinearFontScaleConverter(fontScale="
            r0.<init>(r1)
            float r1 = r2.fontScale
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
