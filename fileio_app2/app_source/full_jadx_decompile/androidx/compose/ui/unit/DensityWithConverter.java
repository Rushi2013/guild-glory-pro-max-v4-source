package androidx.compose.ui.unit;
/* compiled from: AndroidDensity.android.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÂ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u0018*\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u0019*\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/unit/DensityWithConverter;", "Landroidx/compose/ui/unit/Density;", "density", "", "fontScale", "converter", "Landroidx/compose/ui/unit/fontscaling/FontScaleConverter;", "(FFLandroidx/compose/ui/unit/fontscaling/FontScaleConverter;)V", "getDensity", "()F", "getFontScale", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "toDp", "Landroidx/compose/ui/unit/Dp;", "Landroidx/compose/ui/unit/TextUnit;", "toDp-GaN1DYA", "(J)F", "toSp", "toSp-0xMU5do", "(F)J", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DensityWithConverter implements androidx.compose.ui.unit.Density {
    private final androidx.compose.ui.unit.fontscaling.FontScaleConverter converter;
    private final float density;
    private final float fontScale;

    public DensityWithConverter(float r1, float r2, androidx.compose.ui.unit.fontscaling.FontScaleConverter r3) {
            r0 = this;
            r0.<init>()
            r0.density = r1
            r0.fontScale = r2
            r0.converter = r3
            return
    }

    private final androidx.compose.ui.unit.fontscaling.FontScaleConverter component3() {
            r1 = this;
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r0 = r1.converter
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.unit.DensityWithConverter copy$default(androidx.compose.ui.unit.DensityWithConverter r0, float r1, float r2, androidx.compose.ui.unit.fontscaling.FontScaleConverter r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            float r1 = r0.density
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            float r2 = r0.fontScale
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r3 = r0.converter
        L12:
            androidx.compose.ui.unit.DensityWithConverter r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.density
            return r0
    }

    public final float component2() {
            r1 = this;
            float r0 = r1.fontScale
            return r0
    }

    public final androidx.compose.ui.unit.DensityWithConverter copy(float r2, float r3, androidx.compose.ui.unit.fontscaling.FontScaleConverter r4) {
            r1 = this;
            androidx.compose.ui.unit.DensityWithConverter r0 = new androidx.compose.ui.unit.DensityWithConverter
            r0.<init>(r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.unit.DensityWithConverter
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.unit.DensityWithConverter r5 = (androidx.compose.ui.unit.DensityWithConverter) r5
            float r1 = r4.density
            float r3 = r5.density
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.fontScale
            float r3 = r5.fontScale
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r1 = r4.converter
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r5 = r5.converter
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            float r0 = r1.density
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            float r0 = r1.fontScale
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.density
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.fontScale
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r1 = r2.converter
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    public float mo368toDpGaN1DYA(long r5) {
            r4 = this;
            long r0 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r5)
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.Companion
            long r2 = r2.m6525getSpUIouoOA()
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            if (r0 == 0) goto L1f
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r0 = r4.converter
            float r5 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r5)
            float r5 = r0.convertSpToDp(r5)
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            return r5
        L1f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Only Sp can convert to Px"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    public long mo375toSp0xMU5do(float r3) {
            r2 = this;
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r0 = r2.converter
            float r3 = r0.convertDpToSp(r3)
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r3)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DensityWithConverter(density="
            r0.<init>(r1)
            float r1 = r2.density
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", fontScale="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.fontScale
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", converter="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r1 = r2.converter
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
