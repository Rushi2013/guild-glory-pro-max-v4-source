package androidx.compose.ui.graphics.vector;
/* compiled from: PathNode.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0013\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B\u001b\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006\u0082\u0001\u0013\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,¨\u0006-"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode;", "", "isCurve", "", "isQuad", "(ZZ)V", "()Z", "ArcTo", "Close", "CurveTo", "HorizontalTo", "LineTo", "MoveTo", "QuadTo", "ReflectiveCurveTo", "ReflectiveQuadTo", "RelativeArcTo", "RelativeCurveTo", "RelativeHorizontalTo", "RelativeLineTo", "RelativeMoveTo", "RelativeQuadTo", "RelativeReflectiveCurveTo", "RelativeReflectiveQuadTo", "RelativeVerticalTo", "VerticalTo", "Landroidx/compose/ui/graphics/vector/PathNode$ArcTo;", "Landroidx/compose/ui/graphics/vector/PathNode$Close;", "Landroidx/compose/ui/graphics/vector/PathNode$CurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$HorizontalTo;", "Landroidx/compose/ui/graphics/vector/PathNode$LineTo;", "Landroidx/compose/ui/graphics/vector/PathNode$MoveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$QuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode$ReflectiveCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$ReflectiveQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeArcTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeHorizontalTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeLineTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeMoveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeReflectiveCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeReflectiveQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeVerticalTo;", "Landroidx/compose/ui/graphics/vector/PathNode$VerticalTo;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class PathNode {
    private final boolean isCurve;
    private final boolean isQuad;

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\""}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$ArcTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "horizontalEllipseRadius", "", "verticalEllipseRadius", "theta", "isMoreThanHalf", "", "isPositiveArc", "arcStartX", "arcStartY", "(FFFZZFF)V", "getArcStartX", "()F", "getArcStartY", "getHorizontalEllipseRadius", "()Z", "getTheta", "getVerticalEllipseRadius", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ArcTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float arcStartX;
        private final float arcStartY;
        private final float horizontalEllipseRadius;
        private final boolean isMoreThanHalf;
        private final boolean isPositiveArc;
        private final float theta;
        private final float verticalEllipseRadius;

        public ArcTo(float r4, float r5, float r6, boolean r7, boolean r8, float r9, float r10) {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                r3.horizontalEllipseRadius = r4
                r3.verticalEllipseRadius = r5
                r3.theta = r6
                r3.isMoreThanHalf = r7
                r3.isPositiveArc = r8
                r3.arcStartX = r9
                r3.arcStartY = r10
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.ArcTo copy$default(androidx.compose.ui.graphics.vector.PathNode.ArcTo r5, float r6, float r7, float r8, boolean r9, boolean r10, float r11, float r12, int r13, java.lang.Object r14) {
                r14 = r13 & 1
                if (r14 == 0) goto L6
                float r6 = r5.horizontalEllipseRadius
            L6:
                r14 = r13 & 2
                if (r14 == 0) goto Lc
                float r7 = r5.verticalEllipseRadius
            Lc:
                r14 = r7
                r7 = r13 & 4
                if (r7 == 0) goto L13
                float r8 = r5.theta
            L13:
                r0 = r8
                r7 = r13 & 8
                if (r7 == 0) goto L1a
                boolean r9 = r5.isMoreThanHalf
            L1a:
                r1 = r9
                r7 = r13 & 16
                if (r7 == 0) goto L21
                boolean r10 = r5.isPositiveArc
            L21:
                r2 = r10
                r7 = r13 & 32
                if (r7 == 0) goto L28
                float r11 = r5.arcStartX
            L28:
                r3 = r11
                r7 = r13 & 64
                if (r7 == 0) goto L2f
                float r12 = r5.arcStartY
            L2f:
                r4 = r12
                r7 = r5
                r8 = r6
                r9 = r14
                r10 = r0
                r11 = r1
                r12 = r2
                r13 = r3
                r14 = r4
                androidx.compose.ui.graphics.vector.PathNode$ArcTo r5 = r7.copy(r8, r9, r10, r11, r12, r13, r14)
                return r5
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.horizontalEllipseRadius
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.verticalEllipseRadius
                return r0
        }

        public final float component3() {
                r1 = this;
                float r0 = r1.theta
                return r0
        }

        public final boolean component4() {
                r1 = this;
                boolean r0 = r1.isMoreThanHalf
                return r0
        }

        public final boolean component5() {
                r1 = this;
                boolean r0 = r1.isPositiveArc
                return r0
        }

        public final float component6() {
                r1 = this;
                float r0 = r1.arcStartX
                return r0
        }

        public final float component7() {
                r1 = this;
                float r0 = r1.arcStartY
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.ArcTo copy(float r10, float r11, float r12, boolean r13, boolean r14, float r15, float r16) {
                r9 = this;
                androidx.compose.ui.graphics.vector.PathNode$ArcTo r8 = new androidx.compose.ui.graphics.vector.PathNode$ArcTo
                r0 = r8
                r1 = r10
                r2 = r11
                r3 = r12
                r4 = r13
                r5 = r14
                r6 = r15
                r7 = r16
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r8
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.ArcTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$ArcTo r5 = (androidx.compose.ui.graphics.vector.PathNode.ArcTo) r5
                float r1 = r4.horizontalEllipseRadius
                float r3 = r5.horizontalEllipseRadius
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.verticalEllipseRadius
                float r3 = r5.verticalEllipseRadius
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.theta
                float r3 = r5.theta
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                boolean r1 = r4.isMoreThanHalf
                boolean r3 = r5.isMoreThanHalf
                if (r1 == r3) goto L34
                return r2
            L34:
                boolean r1 = r4.isPositiveArc
                boolean r3 = r5.isPositiveArc
                if (r1 == r3) goto L3b
                return r2
            L3b:
                float r1 = r4.arcStartX
                float r3 = r5.arcStartX
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L46
                return r2
            L46:
                float r1 = r4.arcStartY
                float r5 = r5.arcStartY
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L51
                return r2
            L51:
                return r0
        }

        public final float getArcStartX() {
                r1 = this;
                float r0 = r1.arcStartX
                return r0
        }

        public final float getArcStartY() {
                r1 = this;
                float r0 = r1.arcStartY
                return r0
        }

        public final float getHorizontalEllipseRadius() {
                r1 = this;
                float r0 = r1.horizontalEllipseRadius
                return r0
        }

        public final float getTheta() {
                r1 = this;
                float r0 = r1.theta
                return r0
        }

        public final float getVerticalEllipseRadius() {
                r1 = this;
                float r0 = r1.verticalEllipseRadius
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.horizontalEllipseRadius
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.verticalEllipseRadius
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.theta
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.isMoreThanHalf
                int r1 = java.lang.Boolean.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.isPositiveArc
                int r1 = java.lang.Boolean.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.arcStartX
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.arcStartY
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public final boolean isMoreThanHalf() {
                r1 = this;
                boolean r0 = r1.isMoreThanHalf
                return r0
        }

        public final boolean isPositiveArc() {
                r1 = this;
                boolean r0 = r1.isPositiveArc
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ArcTo(horizontalEllipseRadius="
                r0.<init>(r1)
                float r1 = r2.horizontalEllipseRadius
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", verticalEllipseRadius="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.verticalEllipseRadius
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", theta="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.theta
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isMoreThanHalf="
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r2.isMoreThanHalf
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isPositiveArc="
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r2.isPositiveArc
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", arcStartX="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.arcStartX
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", arcStartY="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.arcStartY
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$Close;", "Landroidx/compose/ui/graphics/vector/PathNode;", "()V", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Close extends androidx.compose.ui.graphics.vector.PathNode {
        public static final androidx.compose.ui.graphics.vector.PathNode.Close INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.PathNode$Close r0 = new androidx.compose.ui.graphics.vector.PathNode$Close
                r0.<init>()
                androidx.compose.ui.graphics.vector.PathNode.Close.INSTANCE = r0
                return
        }

        private Close() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$CurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "x1", "", "y1", "x2", "y2", "x3", "y3", "(FFFFFF)V", "getX1", "()F", "getX2", "getX3", "getY1", "getY2", "getY3", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class CurveTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float x1;
        private final float x2;
        private final float x3;
        private final float y1;
        private final float y2;
        private final float y3;

        public CurveTo(float r5, float r6, float r7, float r8, float r9, float r10) {
                r4 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                r3 = 0
                r4.<init>(r2, r3, r0, r1)
                r4.x1 = r5
                r4.y1 = r6
                r4.x2 = r7
                r4.y2 = r8
                r4.x3 = r9
                r4.y3 = r10
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.CurveTo copy$default(androidx.compose.ui.graphics.vector.PathNode.CurveTo r4, float r5, float r6, float r7, float r8, float r9, float r10, int r11, java.lang.Object r12) {
                r12 = r11 & 1
                if (r12 == 0) goto L6
                float r5 = r4.x1
            L6:
                r12 = r11 & 2
                if (r12 == 0) goto Lc
                float r6 = r4.y1
            Lc:
                r12 = r6
                r6 = r11 & 4
                if (r6 == 0) goto L13
                float r7 = r4.x2
            L13:
                r0 = r7
                r6 = r11 & 8
                if (r6 == 0) goto L1a
                float r8 = r4.y2
            L1a:
                r1 = r8
                r6 = r11 & 16
                if (r6 == 0) goto L21
                float r9 = r4.x3
            L21:
                r2 = r9
                r6 = r11 & 32
                if (r6 == 0) goto L28
                float r10 = r4.y3
            L28:
                r3 = r10
                r6 = r4
                r7 = r5
                r8 = r12
                r9 = r0
                r10 = r1
                r11 = r2
                r12 = r3
                androidx.compose.ui.graphics.vector.PathNode$CurveTo r4 = r6.copy(r7, r8, r9, r10, r11, r12)
                return r4
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.x1
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.y1
                return r0
        }

        public final float component3() {
                r1 = this;
                float r0 = r1.x2
                return r0
        }

        public final float component4() {
                r1 = this;
                float r0 = r1.y2
                return r0
        }

        public final float component5() {
                r1 = this;
                float r0 = r1.x3
                return r0
        }

        public final float component6() {
                r1 = this;
                float r0 = r1.y3
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.CurveTo copy(float r9, float r10, float r11, float r12, float r13, float r14) {
                r8 = this;
                androidx.compose.ui.graphics.vector.PathNode$CurveTo r7 = new androidx.compose.ui.graphics.vector.PathNode$CurveTo
                r0 = r7
                r1 = r9
                r2 = r10
                r3 = r11
                r4 = r12
                r5 = r13
                r6 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r7
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.CurveTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$CurveTo r5 = (androidx.compose.ui.graphics.vector.PathNode.CurveTo) r5
                float r1 = r4.x1
                float r3 = r5.x1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.y1
                float r3 = r5.y1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.x2
                float r3 = r5.x2
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r1 = r4.y2
                float r3 = r5.y2
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L38
                return r2
            L38:
                float r1 = r4.x3
                float r3 = r5.x3
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L43
                return r2
            L43:
                float r1 = r4.y3
                float r5 = r5.y3
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L4e
                return r2
            L4e:
                return r0
        }

        public final float getX1() {
                r1 = this;
                float r0 = r1.x1
                return r0
        }

        public final float getX2() {
                r1 = this;
                float r0 = r1.x2
                return r0
        }

        public final float getX3() {
                r1 = this;
                float r0 = r1.x3
                return r0
        }

        public final float getY1() {
                r1 = this;
                float r0 = r1.y1
                return r0
        }

        public final float getY2() {
                r1 = this;
                float r0 = r1.y2
                return r0
        }

        public final float getY3() {
                r1 = this;
                float r0 = r1.y3
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.x1
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.y1
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.x2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.y2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.x3
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.y3
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CurveTo(x1="
                r0.<init>(r1)
                float r1 = r2.x1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", y1="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.y1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", x2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.x2
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", y2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.y2
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", x3="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.x3
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", y3="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.y3
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$HorizontalTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "x", "", "(F)V", "getX", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class HorizontalTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float x;

        public HorizontalTo(float r4) {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                r3.x = r4
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.HorizontalTo copy$default(androidx.compose.ui.graphics.vector.PathNode.HorizontalTo r0, float r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                float r1 = r0.x
            L6:
                androidx.compose.ui.graphics.vector.PathNode$HorizontalTo r0 = r0.copy(r1)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.x
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.HorizontalTo copy(float r2) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$HorizontalTo r0 = new androidx.compose.ui.graphics.vector.PathNode$HorizontalTo
                r0.<init>(r2)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.ui.graphics.vector.PathNode.HorizontalTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$HorizontalTo r4 = (androidx.compose.ui.graphics.vector.PathNode.HorizontalTo) r4
                float r1 = r3.x
                float r4 = r4.x
                int r4 = java.lang.Float.compare(r1, r4)
                if (r4 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final float getX() {
                r1 = this;
                float r0 = r1.x
                return r0
        }

        public int hashCode() {
                r1 = this;
                float r0 = r1.x
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HorizontalTo(x="
                r0.<init>(r1)
                float r1 = r2.x
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$LineTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "x", "", "y", "(FF)V", "getX", "()F", "getY", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class LineTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float x;
        private final float y;

        public LineTo(float r4, float r5) {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                r3.x = r4
                r3.y = r5
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.LineTo copy$default(androidx.compose.ui.graphics.vector.PathNode.LineTo r0, float r1, float r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                float r1 = r0.x
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                float r2 = r0.y
            Lc:
                androidx.compose.ui.graphics.vector.PathNode$LineTo r0 = r0.copy(r1, r2)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.x
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.y
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.LineTo copy(float r2, float r3) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$LineTo r0 = new androidx.compose.ui.graphics.vector.PathNode$LineTo
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.LineTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$LineTo r5 = (androidx.compose.ui.graphics.vector.PathNode.LineTo) r5
                float r1 = r4.x
                float r3 = r5.x
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.y
                float r5 = r5.y
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final float getX() {
                r1 = this;
                float r0 = r1.x
                return r0
        }

        public final float getY() {
                r1 = this;
                float r0 = r1.y
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.x
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.y
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "LineTo(x="
                r0.<init>(r1)
                float r1 = r2.x
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", y="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.y
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$MoveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "x", "", "y", "(FF)V", "getX", "()F", "getY", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class MoveTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float x;
        private final float y;

        public MoveTo(float r4, float r5) {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                r3.x = r4
                r3.y = r5
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.MoveTo copy$default(androidx.compose.ui.graphics.vector.PathNode.MoveTo r0, float r1, float r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                float r1 = r0.x
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                float r2 = r0.y
            Lc:
                androidx.compose.ui.graphics.vector.PathNode$MoveTo r0 = r0.copy(r1, r2)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.x
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.y
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.MoveTo copy(float r2, float r3) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$MoveTo r0 = new androidx.compose.ui.graphics.vector.PathNode$MoveTo
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.MoveTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$MoveTo r5 = (androidx.compose.ui.graphics.vector.PathNode.MoveTo) r5
                float r1 = r4.x
                float r3 = r5.x
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.y
                float r5 = r5.y
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final float getX() {
                r1 = this;
                float r0 = r1.x
                return r0
        }

        public final float getY() {
                r1 = this;
                float r0 = r1.y
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.x
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.y
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MoveTo(x="
                r0.<init>(r1)
                float r1 = r2.x
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", y="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.y
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$QuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "x1", "", "y1", "x2", "y2", "(FFFF)V", "getX1", "()F", "getX2", "getY1", "getY2", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class QuadTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float x1;
        private final float x2;
        private final float y1;
        private final float y2;

        public QuadTo(float r4, float r5, float r6, float r7) {
                r3 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3.<init>(r2, r0, r0, r1)
                r3.x1 = r4
                r3.y1 = r5
                r3.x2 = r6
                r3.y2 = r7
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.QuadTo copy$default(androidx.compose.ui.graphics.vector.PathNode.QuadTo r0, float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                float r1 = r0.x1
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                float r2 = r0.y1
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                float r3 = r0.x2
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                float r4 = r0.y2
            L18:
                androidx.compose.ui.graphics.vector.PathNode$QuadTo r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.x1
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.y1
                return r0
        }

        public final float component3() {
                r1 = this;
                float r0 = r1.x2
                return r0
        }

        public final float component4() {
                r1 = this;
                float r0 = r1.y2
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.QuadTo copy(float r2, float r3, float r4, float r5) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$QuadTo r0 = new androidx.compose.ui.graphics.vector.PathNode$QuadTo
                r0.<init>(r2, r3, r4, r5)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.QuadTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$QuadTo r5 = (androidx.compose.ui.graphics.vector.PathNode.QuadTo) r5
                float r1 = r4.x1
                float r3 = r5.x1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.y1
                float r3 = r5.y1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.x2
                float r3 = r5.x2
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r1 = r4.y2
                float r5 = r5.y2
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L38
                return r2
            L38:
                return r0
        }

        public final float getX1() {
                r1 = this;
                float r0 = r1.x1
                return r0
        }

        public final float getX2() {
                r1 = this;
                float r0 = r1.x2
                return r0
        }

        public final float getY1() {
                r1 = this;
                float r0 = r1.y1
                return r0
        }

        public final float getY2() {
                r1 = this;
                float r0 = r1.y2
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.x1
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.y1
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.x2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.y2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "QuadTo(x1="
                r0.<init>(r1)
                float r1 = r2.x1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", y1="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.y1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", x2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.x2
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", y2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.y2
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$ReflectiveCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "x1", "", "y1", "x2", "y2", "(FFFF)V", "getX1", "()F", "getX2", "getY1", "getY2", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ReflectiveCurveTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float x1;
        private final float x2;
        private final float y1;
        private final float y2;

        public ReflectiveCurveTo(float r5, float r6, float r7, float r8) {
                r4 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                r3 = 0
                r4.<init>(r2, r3, r0, r1)
                r4.x1 = r5
                r4.y1 = r6
                r4.x2 = r7
                r4.y2 = r8
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.ReflectiveCurveTo copy$default(androidx.compose.ui.graphics.vector.PathNode.ReflectiveCurveTo r0, float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                float r1 = r0.x1
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                float r2 = r0.y1
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                float r3 = r0.x2
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                float r4 = r0.y2
            L18:
                androidx.compose.ui.graphics.vector.PathNode$ReflectiveCurveTo r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.x1
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.y1
                return r0
        }

        public final float component3() {
                r1 = this;
                float r0 = r1.x2
                return r0
        }

        public final float component4() {
                r1 = this;
                float r0 = r1.y2
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.ReflectiveCurveTo copy(float r2, float r3, float r4, float r5) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$ReflectiveCurveTo r0 = new androidx.compose.ui.graphics.vector.PathNode$ReflectiveCurveTo
                r0.<init>(r2, r3, r4, r5)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.ReflectiveCurveTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$ReflectiveCurveTo r5 = (androidx.compose.ui.graphics.vector.PathNode.ReflectiveCurveTo) r5
                float r1 = r4.x1
                float r3 = r5.x1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.y1
                float r3 = r5.y1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.x2
                float r3 = r5.x2
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r1 = r4.y2
                float r5 = r5.y2
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L38
                return r2
            L38:
                return r0
        }

        public final float getX1() {
                r1 = this;
                float r0 = r1.x1
                return r0
        }

        public final float getX2() {
                r1 = this;
                float r0 = r1.x2
                return r0
        }

        public final float getY1() {
                r1 = this;
                float r0 = r1.y1
                return r0
        }

        public final float getY2() {
                r1 = this;
                float r0 = r1.y2
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.x1
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.y1
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.x2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.y2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ReflectiveCurveTo(x1="
                r0.<init>(r1)
                float r1 = r2.x1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", y1="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.y1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", x2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.x2
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", y2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.y2
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$ReflectiveQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "x", "", "y", "(FF)V", "getX", "()F", "getY", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ReflectiveQuadTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float x;
        private final float y;

        public ReflectiveQuadTo(float r4, float r5) {
                r3 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3.<init>(r2, r0, r0, r1)
                r3.x = r4
                r3.y = r5
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.ReflectiveQuadTo copy$default(androidx.compose.ui.graphics.vector.PathNode.ReflectiveQuadTo r0, float r1, float r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                float r1 = r0.x
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                float r2 = r0.y
            Lc:
                androidx.compose.ui.graphics.vector.PathNode$ReflectiveQuadTo r0 = r0.copy(r1, r2)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.x
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.y
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.ReflectiveQuadTo copy(float r2, float r3) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$ReflectiveQuadTo r0 = new androidx.compose.ui.graphics.vector.PathNode$ReflectiveQuadTo
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.ReflectiveQuadTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$ReflectiveQuadTo r5 = (androidx.compose.ui.graphics.vector.PathNode.ReflectiveQuadTo) r5
                float r1 = r4.x
                float r3 = r5.x
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.y
                float r5 = r5.y
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final float getX() {
                r1 = this;
                float r0 = r1.x
                return r0
        }

        public final float getY() {
                r1 = this;
                float r0 = r1.y
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.x
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.y
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ReflectiveQuadTo(x="
                r0.<init>(r1)
                float r1 = r2.x
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", y="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.y
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\""}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeArcTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "horizontalEllipseRadius", "", "verticalEllipseRadius", "theta", "isMoreThanHalf", "", "isPositiveArc", "arcStartDx", "arcStartDy", "(FFFZZFF)V", "getArcStartDx", "()F", "getArcStartDy", "getHorizontalEllipseRadius", "()Z", "getTheta", "getVerticalEllipseRadius", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RelativeArcTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float arcStartDx;
        private final float arcStartDy;
        private final float horizontalEllipseRadius;
        private final boolean isMoreThanHalf;
        private final boolean isPositiveArc;
        private final float theta;
        private final float verticalEllipseRadius;

        public RelativeArcTo(float r4, float r5, float r6, boolean r7, boolean r8, float r9, float r10) {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                r3.horizontalEllipseRadius = r4
                r3.verticalEllipseRadius = r5
                r3.theta = r6
                r3.isMoreThanHalf = r7
                r3.isPositiveArc = r8
                r3.arcStartDx = r9
                r3.arcStartDy = r10
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.RelativeArcTo copy$default(androidx.compose.ui.graphics.vector.PathNode.RelativeArcTo r5, float r6, float r7, float r8, boolean r9, boolean r10, float r11, float r12, int r13, java.lang.Object r14) {
                r14 = r13 & 1
                if (r14 == 0) goto L6
                float r6 = r5.horizontalEllipseRadius
            L6:
                r14 = r13 & 2
                if (r14 == 0) goto Lc
                float r7 = r5.verticalEllipseRadius
            Lc:
                r14 = r7
                r7 = r13 & 4
                if (r7 == 0) goto L13
                float r8 = r5.theta
            L13:
                r0 = r8
                r7 = r13 & 8
                if (r7 == 0) goto L1a
                boolean r9 = r5.isMoreThanHalf
            L1a:
                r1 = r9
                r7 = r13 & 16
                if (r7 == 0) goto L21
                boolean r10 = r5.isPositiveArc
            L21:
                r2 = r10
                r7 = r13 & 32
                if (r7 == 0) goto L28
                float r11 = r5.arcStartDx
            L28:
                r3 = r11
                r7 = r13 & 64
                if (r7 == 0) goto L2f
                float r12 = r5.arcStartDy
            L2f:
                r4 = r12
                r7 = r5
                r8 = r6
                r9 = r14
                r10 = r0
                r11 = r1
                r12 = r2
                r13 = r3
                r14 = r4
                androidx.compose.ui.graphics.vector.PathNode$RelativeArcTo r5 = r7.copy(r8, r9, r10, r11, r12, r13, r14)
                return r5
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.horizontalEllipseRadius
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.verticalEllipseRadius
                return r0
        }

        public final float component3() {
                r1 = this;
                float r0 = r1.theta
                return r0
        }

        public final boolean component4() {
                r1 = this;
                boolean r0 = r1.isMoreThanHalf
                return r0
        }

        public final boolean component5() {
                r1 = this;
                boolean r0 = r1.isPositiveArc
                return r0
        }

        public final float component6() {
                r1 = this;
                float r0 = r1.arcStartDx
                return r0
        }

        public final float component7() {
                r1 = this;
                float r0 = r1.arcStartDy
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.RelativeArcTo copy(float r10, float r11, float r12, boolean r13, boolean r14, float r15, float r16) {
                r9 = this;
                androidx.compose.ui.graphics.vector.PathNode$RelativeArcTo r8 = new androidx.compose.ui.graphics.vector.PathNode$RelativeArcTo
                r0 = r8
                r1 = r10
                r2 = r11
                r3 = r12
                r4 = r13
                r5 = r14
                r6 = r15
                r7 = r16
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r8
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeArcTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$RelativeArcTo r5 = (androidx.compose.ui.graphics.vector.PathNode.RelativeArcTo) r5
                float r1 = r4.horizontalEllipseRadius
                float r3 = r5.horizontalEllipseRadius
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.verticalEllipseRadius
                float r3 = r5.verticalEllipseRadius
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.theta
                float r3 = r5.theta
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                boolean r1 = r4.isMoreThanHalf
                boolean r3 = r5.isMoreThanHalf
                if (r1 == r3) goto L34
                return r2
            L34:
                boolean r1 = r4.isPositiveArc
                boolean r3 = r5.isPositiveArc
                if (r1 == r3) goto L3b
                return r2
            L3b:
                float r1 = r4.arcStartDx
                float r3 = r5.arcStartDx
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L46
                return r2
            L46:
                float r1 = r4.arcStartDy
                float r5 = r5.arcStartDy
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L51
                return r2
            L51:
                return r0
        }

        public final float getArcStartDx() {
                r1 = this;
                float r0 = r1.arcStartDx
                return r0
        }

        public final float getArcStartDy() {
                r1 = this;
                float r0 = r1.arcStartDy
                return r0
        }

        public final float getHorizontalEllipseRadius() {
                r1 = this;
                float r0 = r1.horizontalEllipseRadius
                return r0
        }

        public final float getTheta() {
                r1 = this;
                float r0 = r1.theta
                return r0
        }

        public final float getVerticalEllipseRadius() {
                r1 = this;
                float r0 = r1.verticalEllipseRadius
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.horizontalEllipseRadius
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.verticalEllipseRadius
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.theta
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.isMoreThanHalf
                int r1 = java.lang.Boolean.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.isPositiveArc
                int r1 = java.lang.Boolean.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.arcStartDx
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.arcStartDy
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public final boolean isMoreThanHalf() {
                r1 = this;
                boolean r0 = r1.isMoreThanHalf
                return r0
        }

        public final boolean isPositiveArc() {
                r1 = this;
                boolean r0 = r1.isPositiveArc
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeArcTo(horizontalEllipseRadius="
                r0.<init>(r1)
                float r1 = r2.horizontalEllipseRadius
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", verticalEllipseRadius="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.verticalEllipseRadius
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", theta="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.theta
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isMoreThanHalf="
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r2.isMoreThanHalf
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isPositiveArc="
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r2.isPositiveArc
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", arcStartDx="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.arcStartDx
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", arcStartDy="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.arcStartDy
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "dx1", "", "dy1", "dx2", "dy2", "dx3", "dy3", "(FFFFFF)V", "getDx1", "()F", "getDx2", "getDx3", "getDy1", "getDy2", "getDy3", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RelativeCurveTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float dx1;
        private final float dx2;
        private final float dx3;
        private final float dy1;
        private final float dy2;
        private final float dy3;

        public RelativeCurveTo(float r5, float r6, float r7, float r8, float r9, float r10) {
                r4 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                r3 = 0
                r4.<init>(r2, r3, r0, r1)
                r4.dx1 = r5
                r4.dy1 = r6
                r4.dx2 = r7
                r4.dy2 = r8
                r4.dx3 = r9
                r4.dy3 = r10
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.RelativeCurveTo copy$default(androidx.compose.ui.graphics.vector.PathNode.RelativeCurveTo r4, float r5, float r6, float r7, float r8, float r9, float r10, int r11, java.lang.Object r12) {
                r12 = r11 & 1
                if (r12 == 0) goto L6
                float r5 = r4.dx1
            L6:
                r12 = r11 & 2
                if (r12 == 0) goto Lc
                float r6 = r4.dy1
            Lc:
                r12 = r6
                r6 = r11 & 4
                if (r6 == 0) goto L13
                float r7 = r4.dx2
            L13:
                r0 = r7
                r6 = r11 & 8
                if (r6 == 0) goto L1a
                float r8 = r4.dy2
            L1a:
                r1 = r8
                r6 = r11 & 16
                if (r6 == 0) goto L21
                float r9 = r4.dx3
            L21:
                r2 = r9
                r6 = r11 & 32
                if (r6 == 0) goto L28
                float r10 = r4.dy3
            L28:
                r3 = r10
                r6 = r4
                r7 = r5
                r8 = r12
                r9 = r0
                r10 = r1
                r11 = r2
                r12 = r3
                androidx.compose.ui.graphics.vector.PathNode$RelativeCurveTo r4 = r6.copy(r7, r8, r9, r10, r11, r12)
                return r4
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.dx1
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.dy1
                return r0
        }

        public final float component3() {
                r1 = this;
                float r0 = r1.dx2
                return r0
        }

        public final float component4() {
                r1 = this;
                float r0 = r1.dy2
                return r0
        }

        public final float component5() {
                r1 = this;
                float r0 = r1.dx3
                return r0
        }

        public final float component6() {
                r1 = this;
                float r0 = r1.dy3
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.RelativeCurveTo copy(float r9, float r10, float r11, float r12, float r13, float r14) {
                r8 = this;
                androidx.compose.ui.graphics.vector.PathNode$RelativeCurveTo r7 = new androidx.compose.ui.graphics.vector.PathNode$RelativeCurveTo
                r0 = r7
                r1 = r9
                r2 = r10
                r3 = r11
                r4 = r12
                r5 = r13
                r6 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r7
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeCurveTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$RelativeCurveTo r5 = (androidx.compose.ui.graphics.vector.PathNode.RelativeCurveTo) r5
                float r1 = r4.dx1
                float r3 = r5.dx1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.dy1
                float r3 = r5.dy1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.dx2
                float r3 = r5.dx2
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r1 = r4.dy2
                float r3 = r5.dy2
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L38
                return r2
            L38:
                float r1 = r4.dx3
                float r3 = r5.dx3
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L43
                return r2
            L43:
                float r1 = r4.dy3
                float r5 = r5.dy3
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L4e
                return r2
            L4e:
                return r0
        }

        public final float getDx1() {
                r1 = this;
                float r0 = r1.dx1
                return r0
        }

        public final float getDx2() {
                r1 = this;
                float r0 = r1.dx2
                return r0
        }

        public final float getDx3() {
                r1 = this;
                float r0 = r1.dx3
                return r0
        }

        public final float getDy1() {
                r1 = this;
                float r0 = r1.dy1
                return r0
        }

        public final float getDy2() {
                r1 = this;
                float r0 = r1.dy2
                return r0
        }

        public final float getDy3() {
                r1 = this;
                float r0 = r1.dy3
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.dx1
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.dy1
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.dx2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.dy2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.dx3
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.dy3
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeCurveTo(dx1="
                r0.<init>(r1)
                float r1 = r2.dx1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dy1="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dy1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dx2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dx2
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dy2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dy2
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dx3="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dx3
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dy3="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dy3
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeHorizontalTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "dx", "", "(F)V", "getDx", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RelativeHorizontalTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float dx;

        public RelativeHorizontalTo(float r4) {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                r3.dx = r4
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.RelativeHorizontalTo copy$default(androidx.compose.ui.graphics.vector.PathNode.RelativeHorizontalTo r0, float r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                float r1 = r0.dx
            L6:
                androidx.compose.ui.graphics.vector.PathNode$RelativeHorizontalTo r0 = r0.copy(r1)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.dx
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.RelativeHorizontalTo copy(float r2) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$RelativeHorizontalTo r0 = new androidx.compose.ui.graphics.vector.PathNode$RelativeHorizontalTo
                r0.<init>(r2)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeHorizontalTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$RelativeHorizontalTo r4 = (androidx.compose.ui.graphics.vector.PathNode.RelativeHorizontalTo) r4
                float r1 = r3.dx
                float r4 = r4.dx
                int r4 = java.lang.Float.compare(r1, r4)
                if (r4 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final float getDx() {
                r1 = this;
                float r0 = r1.dx
                return r0
        }

        public int hashCode() {
                r1 = this;
                float r0 = r1.dx
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeHorizontalTo(dx="
                r0.<init>(r1)
                float r1 = r2.dx
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeLineTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "dx", "", "dy", "(FF)V", "getDx", "()F", "getDy", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RelativeLineTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float dx;
        private final float dy;

        public RelativeLineTo(float r4, float r5) {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                r3.dx = r4
                r3.dy = r5
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.RelativeLineTo copy$default(androidx.compose.ui.graphics.vector.PathNode.RelativeLineTo r0, float r1, float r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                float r1 = r0.dx
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                float r2 = r0.dy
            Lc:
                androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo r0 = r0.copy(r1, r2)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.dx
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.dy
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.RelativeLineTo copy(float r2, float r3) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo r0 = new androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeLineTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo r5 = (androidx.compose.ui.graphics.vector.PathNode.RelativeLineTo) r5
                float r1 = r4.dx
                float r3 = r5.dx
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.dy
                float r5 = r5.dy
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final float getDx() {
                r1 = this;
                float r0 = r1.dx
                return r0
        }

        public final float getDy() {
                r1 = this;
                float r0 = r1.dy
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.dx
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.dy
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeLineTo(dx="
                r0.<init>(r1)
                float r1 = r2.dx
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dy="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dy
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeMoveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "dx", "", "dy", "(FF)V", "getDx", "()F", "getDy", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RelativeMoveTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float dx;
        private final float dy;

        public RelativeMoveTo(float r4, float r5) {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                r3.dx = r4
                r3.dy = r5
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.RelativeMoveTo copy$default(androidx.compose.ui.graphics.vector.PathNode.RelativeMoveTo r0, float r1, float r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                float r1 = r0.dx
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                float r2 = r0.dy
            Lc:
                androidx.compose.ui.graphics.vector.PathNode$RelativeMoveTo r0 = r0.copy(r1, r2)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.dx
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.dy
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.RelativeMoveTo copy(float r2, float r3) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$RelativeMoveTo r0 = new androidx.compose.ui.graphics.vector.PathNode$RelativeMoveTo
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeMoveTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$RelativeMoveTo r5 = (androidx.compose.ui.graphics.vector.PathNode.RelativeMoveTo) r5
                float r1 = r4.dx
                float r3 = r5.dx
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.dy
                float r5 = r5.dy
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final float getDx() {
                r1 = this;
                float r0 = r1.dx
                return r0
        }

        public final float getDy() {
                r1 = this;
                float r0 = r1.dy
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.dx
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.dy
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeMoveTo(dx="
                r0.<init>(r1)
                float r1 = r2.dx
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dy="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dy
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "dx1", "", "dy1", "dx2", "dy2", "(FFFF)V", "getDx1", "()F", "getDx2", "getDy1", "getDy2", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RelativeQuadTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float dx1;
        private final float dx2;
        private final float dy1;
        private final float dy2;

        public RelativeQuadTo(float r4, float r5, float r6, float r7) {
                r3 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3.<init>(r2, r0, r0, r1)
                r3.dx1 = r4
                r3.dy1 = r5
                r3.dx2 = r6
                r3.dy2 = r7
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.RelativeQuadTo copy$default(androidx.compose.ui.graphics.vector.PathNode.RelativeQuadTo r0, float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                float r1 = r0.dx1
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                float r2 = r0.dy1
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                float r3 = r0.dx2
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                float r4 = r0.dy2
            L18:
                androidx.compose.ui.graphics.vector.PathNode$RelativeQuadTo r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.dx1
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.dy1
                return r0
        }

        public final float component3() {
                r1 = this;
                float r0 = r1.dx2
                return r0
        }

        public final float component4() {
                r1 = this;
                float r0 = r1.dy2
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.RelativeQuadTo copy(float r2, float r3, float r4, float r5) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$RelativeQuadTo r0 = new androidx.compose.ui.graphics.vector.PathNode$RelativeQuadTo
                r0.<init>(r2, r3, r4, r5)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeQuadTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$RelativeQuadTo r5 = (androidx.compose.ui.graphics.vector.PathNode.RelativeQuadTo) r5
                float r1 = r4.dx1
                float r3 = r5.dx1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.dy1
                float r3 = r5.dy1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.dx2
                float r3 = r5.dx2
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r1 = r4.dy2
                float r5 = r5.dy2
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L38
                return r2
            L38:
                return r0
        }

        public final float getDx1() {
                r1 = this;
                float r0 = r1.dx1
                return r0
        }

        public final float getDx2() {
                r1 = this;
                float r0 = r1.dx2
                return r0
        }

        public final float getDy1() {
                r1 = this;
                float r0 = r1.dy1
                return r0
        }

        public final float getDy2() {
                r1 = this;
                float r0 = r1.dy2
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.dx1
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.dy1
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.dx2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.dy2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeQuadTo(dx1="
                r0.<init>(r1)
                float r1 = r2.dx1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dy1="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dy1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dx2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dx2
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dy2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dy2
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeReflectiveCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "dx1", "", "dy1", "dx2", "dy2", "(FFFF)V", "getDx1", "()F", "getDx2", "getDy1", "getDy2", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RelativeReflectiveCurveTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float dx1;
        private final float dx2;
        private final float dy1;
        private final float dy2;

        public RelativeReflectiveCurveTo(float r5, float r6, float r7, float r8) {
                r4 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                r3 = 0
                r4.<init>(r2, r3, r0, r1)
                r4.dx1 = r5
                r4.dy1 = r6
                r4.dx2 = r7
                r4.dy2 = r8
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveCurveTo copy$default(androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveCurveTo r0, float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                float r1 = r0.dx1
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                float r2 = r0.dy1
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                float r3 = r0.dx2
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                float r4 = r0.dy2
            L18:
                androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveCurveTo r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.dx1
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.dy1
                return r0
        }

        public final float component3() {
                r1 = this;
                float r0 = r1.dx2
                return r0
        }

        public final float component4() {
                r1 = this;
                float r0 = r1.dy2
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveCurveTo copy(float r2, float r3, float r4, float r5) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveCurveTo r0 = new androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveCurveTo
                r0.<init>(r2, r3, r4, r5)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveCurveTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveCurveTo r5 = (androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveCurveTo) r5
                float r1 = r4.dx1
                float r3 = r5.dx1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.dy1
                float r3 = r5.dy1
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.dx2
                float r3 = r5.dx2
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r1 = r4.dy2
                float r5 = r5.dy2
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L38
                return r2
            L38:
                return r0
        }

        public final float getDx1() {
                r1 = this;
                float r0 = r1.dx1
                return r0
        }

        public final float getDx2() {
                r1 = this;
                float r0 = r1.dx2
                return r0
        }

        public final float getDy1() {
                r1 = this;
                float r0 = r1.dy1
                return r0
        }

        public final float getDy2() {
                r1 = this;
                float r0 = r1.dy2
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.dx1
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.dy1
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.dx2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r1 = r2.dy2
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeReflectiveCurveTo(dx1="
                r0.<init>(r1)
                float r1 = r2.dx1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dy1="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dy1
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dx2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dx2
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dy2="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dy2
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeReflectiveQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "dx", "", "dy", "(FF)V", "getDx", "()F", "getDy", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RelativeReflectiveQuadTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float dx;
        private final float dy;

        public RelativeReflectiveQuadTo(float r4, float r5) {
                r3 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3.<init>(r2, r0, r0, r1)
                r3.dx = r4
                r3.dy = r5
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveQuadTo copy$default(androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveQuadTo r0, float r1, float r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                float r1 = r0.dx
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                float r2 = r0.dy
            Lc:
                androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveQuadTo r0 = r0.copy(r1, r2)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.dx
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.dy
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveQuadTo copy(float r2, float r3) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveQuadTo r0 = new androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveQuadTo
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveQuadTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveQuadTo r5 = (androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveQuadTo) r5
                float r1 = r4.dx
                float r3 = r5.dx
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.dy
                float r5 = r5.dy
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final float getDx() {
                r1 = this;
                float r0 = r1.dx
                return r0
        }

        public final float getDy() {
                r1 = this;
                float r0 = r1.dy
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.dx
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.dy
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeReflectiveQuadTo(dx="
                r0.<init>(r1)
                float r1 = r2.dx
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", dy="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.dy
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeVerticalTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "dy", "", "(F)V", "getDy", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RelativeVerticalTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float dy;

        public RelativeVerticalTo(float r4) {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                r3.dy = r4
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.RelativeVerticalTo copy$default(androidx.compose.ui.graphics.vector.PathNode.RelativeVerticalTo r0, float r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                float r1 = r0.dy
            L6:
                androidx.compose.ui.graphics.vector.PathNode$RelativeVerticalTo r0 = r0.copy(r1)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.dy
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.RelativeVerticalTo copy(float r2) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$RelativeVerticalTo r0 = new androidx.compose.ui.graphics.vector.PathNode$RelativeVerticalTo
                r0.<init>(r2)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeVerticalTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$RelativeVerticalTo r4 = (androidx.compose.ui.graphics.vector.PathNode.RelativeVerticalTo) r4
                float r1 = r3.dy
                float r4 = r4.dy
                int r4 = java.lang.Float.compare(r1, r4)
                if (r4 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final float getDy() {
                r1 = this;
                float r0 = r1.dy
                return r0
        }

        public int hashCode() {
                r1 = this;
                float r0 = r1.dy
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeVerticalTo(dy="
                r0.<init>(r1)
                float r1 = r2.dy
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: PathNode.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$VerticalTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "y", "", "(F)V", "getY", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class VerticalTo extends androidx.compose.ui.graphics.vector.PathNode {
        private final float y;

        public VerticalTo(float r4) {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                r3.y = r4
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.vector.PathNode.VerticalTo copy$default(androidx.compose.ui.graphics.vector.PathNode.VerticalTo r0, float r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                float r1 = r0.y
            L6:
                androidx.compose.ui.graphics.vector.PathNode$VerticalTo r0 = r0.copy(r1)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.y
                return r0
        }

        public final androidx.compose.ui.graphics.vector.PathNode.VerticalTo copy(float r2) {
                r1 = this;
                androidx.compose.ui.graphics.vector.PathNode$VerticalTo r0 = new androidx.compose.ui.graphics.vector.PathNode$VerticalTo
                r0.<init>(r2)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.ui.graphics.vector.PathNode.VerticalTo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.vector.PathNode$VerticalTo r4 = (androidx.compose.ui.graphics.vector.PathNode.VerticalTo) r4
                float r1 = r3.y
                float r4 = r4.y
                int r4 = java.lang.Float.compare(r1, r4)
                if (r4 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final float getY() {
                r1 = this;
                float r0 = r1.y
                return r0
        }

        public int hashCode() {
                r1 = this;
                float r0 = r1.y
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "VerticalTo(y="
                r0.<init>(r1)
                float r1 = r2.y
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    private PathNode(boolean r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.isCurve = r1
            r0.isQuad = r2
            return
    }

    public /* synthetic */ PathNode(boolean r2, boolean r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r4 = 0
            r1.<init>(r2, r3, r4)
            return
    }

    public /* synthetic */ PathNode(boolean r1, boolean r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public final boolean isCurve() {
            r1 = this;
            boolean r0 = r1.isCurve
            return r0
    }

    public final boolean isQuad() {
            r1 = this;
            boolean r0 = r1.isQuad
            return r0
    }
}
