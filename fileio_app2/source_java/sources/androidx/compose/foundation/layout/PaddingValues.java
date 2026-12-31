package androidx.compose.foundation.layout;
/* compiled from: Padding.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0015\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\u0003H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u0005ø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValues;", "", "calculateBottomPadding", "Landroidx/compose/ui/unit/Dp;", "calculateBottomPadding-D9Ej5fM", "()F", "calculateLeftPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "calculateLeftPadding-u2uoSUM", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "calculateRightPadding", "calculateRightPadding-u2uoSUM", "calculateTopPadding", "calculateTopPadding-D9Ej5fM", "Absolute", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PaddingValues {

    /* compiled from: Padding.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\u0003H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u0003H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0010J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0016R\u001e\u0010\u0006\u001a\u00020\u00038\u0002X\u0083\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u0012\u0004\b\b\u0010\tR\u001e\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u0012\u0004\b\u000b\u0010\tR\u001e\u0010\u0005\u001a\u00020\u00038\u0002X\u0083\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u0012\u0004\b\f\u0010\tR\u001e\u0010\u0004\u001a\u00020\u00038\u0002X\u0083\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u0012\u0004\b\r\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/PaddingValues$Absolute;", "Landroidx/compose/foundation/layout/PaddingValues;", "left", "Landroidx/compose/ui/unit/Dp;", "top", "right", "bottom", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBottom-D9Ej5fM$annotations", "()V", "F", "getLeft-D9Ej5fM$annotations", "getRight-D9Ej5fM$annotations", "getTop-D9Ej5fM$annotations", "calculateBottomPadding", "calculateBottomPadding-D9Ej5fM", "()F", "calculateLeftPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "calculateLeftPadding-u2uoSUM", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "calculateRightPadding", "calculateRightPadding-u2uoSUM", "calculateTopPadding", "calculateTopPadding-D9Ej5fM", "equals", "", "other", "", "hashCode", "", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Absolute implements androidx.compose.foundation.layout.PaddingValues {
        public static final int $stable = 0;
        private final float bottom;
        private final float left;
        private final float right;
        private final float top;

        static {
                return
        }

        private Absolute(float r2, float r3, float r4, float r5) {
                r1 = this;
                r1.<init>()
                r1.left = r2
                r1.top = r3
                r1.right = r4
                r1.bottom = r5
                r0 = 0
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 < 0) goto L41
                int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r2 < 0) goto L35
                int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r2 < 0) goto L29
                int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r2 < 0) goto L1d
                return
            L1d:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Bottom padding must be non-negative"
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
            L29:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Right padding must be non-negative"
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
            L35:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Top padding must be non-negative"
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
            L41:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Left padding must be non-negative"
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
        }

        public /* synthetic */ Absolute(float r8, float r9, float r10, float r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
                r7 = this;
                r13 = r12 & 1
                r0 = 0
                if (r13 == 0) goto La
                float r8 = (float) r0
                float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            La:
                r2 = r8
                r8 = r12 & 2
                if (r8 == 0) goto L14
                float r8 = (float) r0
                float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            L14:
                r3 = r9
                r8 = r12 & 4
                if (r8 == 0) goto L1e
                float r8 = (float) r0
                float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            L1e:
                r4 = r10
                r8 = r12 & 8
                if (r8 == 0) goto L28
                float r8 = (float) r0
                float r11 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            L28:
                r5 = r11
                r6 = 0
                r1 = r7
                r1.<init>(r2, r3, r4, r5, r6)
                return
        }

        public /* synthetic */ Absolute(float r1, float r2, float r3, float r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4)
                return
        }

        /* renamed from: getBottom-D9Ej5fM$annotations  reason: not valid java name */
        private static /* synthetic */ void m694getBottomD9Ej5fM$annotations() {
                return
        }

        /* renamed from: getLeft-D9Ej5fM$annotations  reason: not valid java name */
        private static /* synthetic */ void m695getLeftD9Ej5fM$annotations() {
                return
        }

        /* renamed from: getRight-D9Ej5fM$annotations  reason: not valid java name */
        private static /* synthetic */ void m696getRightD9Ej5fM$annotations() {
                return
        }

        /* renamed from: getTop-D9Ej5fM$annotations  reason: not valid java name */
        private static /* synthetic */ void m697getTopD9Ej5fM$annotations() {
                return
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateBottomPadding-D9Ej5fM */
        public float mo631calculateBottomPaddingD9Ej5fM() {
                r1 = this;
                float r0 = r1.bottom
                return r0
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateLeftPadding-u2uoSUM */
        public float mo632calculateLeftPaddingu2uoSUM(androidx.compose.ui.unit.LayoutDirection r1) {
                r0 = this;
                float r1 = r0.left
                return r1
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateRightPadding-u2uoSUM */
        public float mo633calculateRightPaddingu2uoSUM(androidx.compose.ui.unit.LayoutDirection r1) {
                r0 = this;
                float r1 = r0.right
                return r1
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateTopPadding-D9Ej5fM */
        public float mo634calculateTopPaddingD9Ej5fM() {
                r1 = this;
                float r0 = r1.top
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof androidx.compose.foundation.layout.PaddingValues.Absolute
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                float r0 = r3.left
                androidx.compose.foundation.layout.PaddingValues$Absolute r4 = (androidx.compose.foundation.layout.PaddingValues.Absolute) r4
                float r2 = r4.left
                boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r2)
                if (r0 == 0) goto L31
                float r0 = r3.top
                float r2 = r4.top
                boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r2)
                if (r0 == 0) goto L31
                float r0 = r3.right
                float r2 = r4.right
                boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r2)
                if (r0 == 0) goto L31
                float r0 = r3.bottom
                float r4 = r4.bottom
                boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r4)
                if (r4 == 0) goto L31
                r1 = 1
            L31:
                return r1
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.left
                int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
                int r0 = r0 * 31
                float r1 = r2.top
                int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.right
                int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.bottom
                int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PaddingValues.Absolute(left="
                r0.<init>(r1)
                float r1 = r2.left
                java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", top="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.top
                java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", right="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.right
                java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", bottom="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.bottom
                java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* renamed from: calculateBottomPadding-D9Ej5fM */
    float mo631calculateBottomPaddingD9Ej5fM();

    /* renamed from: calculateLeftPadding-u2uoSUM */
    float mo632calculateLeftPaddingu2uoSUM(androidx.compose.ui.unit.LayoutDirection r1);

    /* renamed from: calculateRightPadding-u2uoSUM */
    float mo633calculateRightPaddingu2uoSUM(androidx.compose.ui.unit.LayoutDirection r1);

    /* renamed from: calculateTopPadding-D9Ej5fM */
    float mo634calculateTopPaddingD9Ej5fM();
}
