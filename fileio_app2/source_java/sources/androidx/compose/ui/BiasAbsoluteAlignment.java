package androidx.compose.ui;
/* compiled from: Alignment.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J*\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/BiasAbsoluteAlignment;", "Landroidx/compose/ui/Alignment;", "horizontalBias", "", "verticalBias", "(FF)V", "getHorizontalBias", "()F", "getVerticalBias", "align", "Landroidx/compose/ui/unit/IntOffset;", "size", "Landroidx/compose/ui/unit/IntSize;", "space", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "align-KFBX0sM", "(JJLandroidx/compose/ui/unit/LayoutDirection;)J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Horizontal", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BiasAbsoluteAlignment implements androidx.compose.ui.Alignment {
    public static final int $stable = 0;
    private final float horizontalBias;
    private final float verticalBias;

    /* compiled from: Alignment.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\bHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/BiasAbsoluteAlignment$Horizontal;", "Landroidx/compose/ui/Alignment$Horizontal;", "bias", "", "(F)V", "getBias", "()F", "align", "", "size", "space", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Horizontal implements androidx.compose.ui.Alignment.Horizontal {
        public static final int $stable = 0;
        private final float bias;

        static {
                return
        }

        public Horizontal(float r1) {
                r0 = this;
                r0.<init>()
                r0.bias = r1
                return
        }

        public static /* synthetic */ androidx.compose.ui.BiasAbsoluteAlignment.Horizontal copy$default(androidx.compose.ui.BiasAbsoluteAlignment.Horizontal r0, float r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                float r1 = r0.bias
            L6:
                androidx.compose.ui.BiasAbsoluteAlignment$Horizontal r0 = r0.copy(r1)
                return r0
        }

        @Override // androidx.compose.ui.Alignment.Horizontal
        public int align(int r1, int r2, androidx.compose.ui.unit.LayoutDirection r3) {
                r0 = this;
                int r2 = r2 - r1
                float r1 = (float) r2
                r2 = 1073741824(0x40000000, float:2.0)
                float r1 = r1 / r2
                r2 = 1
                float r2 = (float) r2
                float r3 = r0.bias
                float r2 = r2 + r3
                float r1 = r1 * r2
                int r1 = java.lang.Math.round(r1)
                return r1
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.bias
                return r0
        }

        public final androidx.compose.ui.BiasAbsoluteAlignment.Horizontal copy(float r2) {
                r1 = this;
                androidx.compose.ui.BiasAbsoluteAlignment$Horizontal r0 = new androidx.compose.ui.BiasAbsoluteAlignment$Horizontal
                r0.<init>(r2)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.ui.BiasAbsoluteAlignment.Horizontal
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.BiasAbsoluteAlignment$Horizontal r4 = (androidx.compose.ui.BiasAbsoluteAlignment.Horizontal) r4
                float r1 = r3.bias
                float r4 = r4.bias
                int r4 = java.lang.Float.compare(r1, r4)
                if (r4 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final float getBias() {
                r1 = this;
                float r0 = r1.bias
                return r0
        }

        public int hashCode() {
                r1 = this;
                float r0 = r1.bias
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Horizontal(bias="
                r0.<init>(r1)
                float r1 = r2.bias
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            return
    }

    public BiasAbsoluteAlignment(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.horizontalBias = r1
            r0.verticalBias = r2
            return
    }

    public static /* synthetic */ androidx.compose.ui.BiasAbsoluteAlignment copy$default(androidx.compose.ui.BiasAbsoluteAlignment r0, float r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            float r1 = r0.horizontalBias
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            float r2 = r0.verticalBias
        Lc:
            androidx.compose.ui.BiasAbsoluteAlignment r0 = r0.copy(r1, r2)
            return r0
    }

    @Override // androidx.compose.ui.Alignment
    /* renamed from: align-KFBX0sM */
    public long mo3445alignKFBX0sM(long r2, long r4, androidx.compose.ui.unit.LayoutDirection r6) {
            r1 = this;
            int r6 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            int r6 = r6 - r0
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            int r4 = r4 - r2
            long r2 = androidx.compose.ui.unit.IntSizeKt.IntSize(r6, r4)
            int r4 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            float r2 = (float) r2
            float r2 = r2 / r5
            r3 = 1
            float r3 = (float) r3
            float r5 = r1.horizontalBias
            float r5 = r5 + r3
            float r4 = r4 * r5
            float r5 = r1.verticalBias
            float r3 = r3 + r5
            float r2 = r2 * r3
            int r3 = java.lang.Math.round(r4)
            int r2 = java.lang.Math.round(r2)
            long r2 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r3, r2)
            return r2
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.horizontalBias
            return r0
    }

    public final float component2() {
            r1 = this;
            float r0 = r1.verticalBias
            return r0
    }

    public final androidx.compose.ui.BiasAbsoluteAlignment copy(float r2, float r3) {
            r1 = this;
            androidx.compose.ui.BiasAbsoluteAlignment r0 = new androidx.compose.ui.BiasAbsoluteAlignment
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.BiasAbsoluteAlignment
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.BiasAbsoluteAlignment r5 = (androidx.compose.ui.BiasAbsoluteAlignment) r5
            float r1 = r4.horizontalBias
            float r3 = r5.horizontalBias
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.verticalBias
            float r5 = r5.verticalBias
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final float getHorizontalBias() {
            r1 = this;
            float r0 = r1.horizontalBias
            return r0
    }

    public final float getVerticalBias() {
            r1 = this;
            float r0 = r1.verticalBias
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.horizontalBias
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.verticalBias
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BiasAbsoluteAlignment(horizontalBias="
            r0.<init>(r1)
            float r1 = r2.horizontalBias
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", verticalBias="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.verticalBias
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
