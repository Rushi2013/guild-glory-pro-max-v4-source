package androidx.compose.ui.unit.fontscaling;
/* compiled from: FontScaleConverterTable.android.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/unit/fontscaling/FontScaleConverterTable;", "Landroidx/compose/ui/unit/fontscaling/FontScaleConverter;", "fromSp", "", "toDp", "([F[F)V", "mFromSpValues", "getMFromSpValues$annotations", "()V", "getMFromSpValues", "()[F", "mToDpValues", "getMToDpValues$annotations", "getMToDpValues", "convertDpToSp", "", "dp", "convertSpToDp", "sp", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontScaleConverterTable implements androidx.compose.ui.unit.fontscaling.FontScaleConverter {
    public static final int $stable = 0;
    public static final androidx.compose.ui.unit.fontscaling.FontScaleConverterTable.Companion Companion = null;
    private final float[] mFromSpValues;
    private final float[] mToDpValues;

    /* compiled from: FontScaleConverterTable.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¨\u0006\t"}, d2 = {"Landroidx/compose/ui/unit/fontscaling/FontScaleConverterTable$Companion;", "", "()V", "lookupAndInterpolate", "", "sourceValue", "sourceValues", "", "targetValues", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ float access$lookupAndInterpolate(androidx.compose.ui.unit.fontscaling.FontScaleConverterTable.Companion r0, float r1, float[] r2, float[] r3) {
                float r0 = r0.lookupAndInterpolate(r1, r2, r3)
                return r0
        }

        private final float lookupAndInterpolate(float r8, float[] r9, float[] r10) {
                r7 = this;
                float r5 = java.lang.Math.abs(r8)
                float r6 = java.lang.Math.signum(r8)
                int r0 = java.util.Arrays.binarySearch(r9, r5)
                if (r0 < 0) goto L12
                r8 = r10[r0]
            L10:
                float r6 = r6 * r8
                goto L4d
            L12:
                int r0 = r0 + 1
                int r0 = -r0
                int r1 = r0 + (-1)
                int r2 = r9.length
                int r2 = r2 + (-1)
                r3 = 0
                if (r1 < r2) goto L2f
                int r0 = r9.length
                int r0 = r0 + (-1)
                r0 = r9[r0]
                int r9 = r9.length
                int r9 = r9 + (-1)
                r9 = r10[r9]
                int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r10 != 0) goto L2c
                return r3
            L2c:
                float r9 = r9 / r0
                float r8 = r8 * r9
                return r8
            L2f:
                r8 = -1
                if (r1 != r8) goto L3b
                r8 = 0
                r9 = r9[r8]
                r8 = r10[r8]
                r2 = r8
                r4 = r9
                r1 = r3
                goto L46
            L3b:
                r8 = r9[r1]
                r9 = r9[r0]
                r1 = r10[r1]
                r10 = r10[r0]
                r3 = r8
                r4 = r9
                r2 = r10
            L46:
                androidx.compose.ui.unit.fontscaling.MathUtils r0 = androidx.compose.ui.unit.fontscaling.MathUtils.INSTANCE
                float r8 = r0.constrainedMap(r1, r2, r3, r4, r5)
                goto L10
            L4d:
                return r6
        }
    }

    static {
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable$Companion r0 = new androidx.compose.ui.unit.fontscaling.FontScaleConverterTable$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable.Companion = r0
            r0 = 8
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable.$stable = r0
            return
    }

    public FontScaleConverterTable(float[] r3, float[] r4) {
            r2 = this;
            r2.<init>()
            int r0 = r3.length
            int r1 = r4.length
            if (r0 != r1) goto Lf
            int r0 = r3.length
            if (r0 == 0) goto Lf
            r2.mFromSpValues = r3
            r2.mToDpValues = r4
            return
        Lf:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Array lengths must match and be nonzero"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public static /* synthetic */ void getMFromSpValues$annotations() {
            return
    }

    public static /* synthetic */ void getMToDpValues$annotations() {
            return
    }

    @Override // androidx.compose.ui.unit.fontscaling.FontScaleConverter
    public float convertDpToSp(float r4) {
            r3 = this;
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable$Companion r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterTable.Companion
            float[] r1 = r3.mToDpValues
            float[] r2 = r3.mFromSpValues
            float r4 = androidx.compose.ui.unit.fontscaling.FontScaleConverterTable.Companion.access$lookupAndInterpolate(r0, r4, r1, r2)
            return r4
    }

    @Override // androidx.compose.ui.unit.fontscaling.FontScaleConverter
    public float convertSpToDp(float r4) {
            r3 = this;
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable$Companion r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterTable.Companion
            float[] r1 = r3.mFromSpValues
            float[] r2 = r3.mToDpValues
            float r4 = androidx.compose.ui.unit.fontscaling.FontScaleConverterTable.Companion.access$lookupAndInterpolate(r0, r4, r1, r2)
            return r4
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof androidx.compose.ui.unit.fontscaling.FontScaleConverterTable
            if (r2 != 0) goto Ld
            return r1
        Ld:
            float[] r2 = r4.mFromSpValues
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable r5 = (androidx.compose.ui.unit.fontscaling.FontScaleConverterTable) r5
            float[] r3 = r5.mFromSpValues
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L24
            float[] r2 = r4.mToDpValues
            float[] r5 = r5.mToDpValues
            boolean r5 = java.util.Arrays.equals(r2, r5)
            if (r5 == 0) goto L24
            goto L25
        L24:
            r0 = r1
        L25:
            return r0
    }

    public final float[] getMFromSpValues() {
            r1 = this;
            float[] r0 = r1.mFromSpValues
            return r0
    }

    public final float[] getMToDpValues() {
            r1 = this;
            float[] r0 = r1.mToDpValues
            return r0
    }

    public int hashCode() {
            r2 = this;
            float[] r0 = r2.mFromSpValues
            int r0 = java.util.Arrays.hashCode(r0)
            int r0 = r0 * 31
            float[] r1 = r2.mToDpValues
            int r1 = java.util.Arrays.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FontScaleConverter{fromSpValues="
            r0.<init>(r1)
            float[] r1 = r3.mFromSpValues
            java.lang.String r1 = java.util.Arrays.toString(r1)
            java.lang.String r2 = "toString(this)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", toDpValues="
            java.lang.StringBuilder r0 = r0.append(r1)
            float[] r1 = r3.mToDpValues
            java.lang.String r1 = java.util.Arrays.toString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
