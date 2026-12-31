package androidx.compose.ui.graphics;
/* compiled from: Bezier.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\t\u001a\u0011\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0082\b\u001a?\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0002\u0010\u001b\u001a'\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0002\u0010\u001e\u001a'\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\u0010\u001e\u001aH\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H\u0000\u001a \u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u0018H\u0002\u001a0\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u0018H\u0000\u001a \u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u0003H\u0007\u001a0\u00103\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u0003H\u0002\u001a \u00109\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u0003H\u0002\u001a(\u0010:\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u0003H\u0002\u001a\u0018\u0010;\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0003H\u0002\u001a\u0018\u0010<\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0003H\u0007\u001a\u0018\u0010=\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u00182\u0006\u0010>\u001a\u00020\u0018H\u0002\u001a(\u0010?\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010@\u001a\u00020A2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002\u001a(\u0010B\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0003H\u0007\u001a\u0019\u0010C\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u0003H\u0082\b\u001a \u0010D\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u0003H\u0002\u001a\u0018\u0010E\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\u0003H\u0007\u001a+\u0010G\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0082\b\u001a2\u0010H\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0002\u001a \u0010I\u001a\u00020A2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0003H\u0002\u001a \u0010J\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0003H\u0000\u001a(\u0010K\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010L\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0003H\u0002\u001a0\u0010M\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010L\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0018H\u0002\u001a\u0018\u0010N\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0018H\u0002\u001a0\u0010P\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u0018H\u0000\u001a0\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\u00182\u0006\u0010U\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u00182\u0006\u0010V\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u0003H\u0002\u001a \u0010W\u001a\u00020S2\u0006\u0010T\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u0003H\u0002\u001a\u0018\u0010X\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0003H\u0002\u001a \u0010Y\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002\u001a\u0015\u0010Z\u001a\u00020A*\u00020\u00012\u0006\u0010[\u001a\u00020\u0001H\u0080\b\u001a\u0015\u0010Z\u001a\u00020A*\u00020\u00032\u0006\u0010[\u001a\u00020\u0003H\u0080\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u0005\u001a\u00020\u0003*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0018\u0010\t\u001a\u00020\u0003*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b\"\u0019\u0010\u000b\u001a\u00020\u0003*\u00020\u00068Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\b\"\u0019\u0010\r\u001a\u00020\u0003*\u00020\u00068Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\\"}, d2 = {"Epsilon", "", "FloatEpsilon", "", "Tau", "endX", "Landroidx/compose/ui/graphics/PathSegment;", "getEndX", "(Landroidx/compose/ui/graphics/PathSegment;)F", "endY", "getEndY", "startX", "getStartX", "startY", "getStartY", "clampValidRootInUnitRange", "r", "computeCubicVerticalBounds", "Landroidx/collection/FloatFloatPair;", "p0y", "p1y", "p2y", "p3y", "roots", "", "index", "", "(FFFF[FI)J", "computeHorizontalBounds", "segment", "(Landroidx/compose/ui/graphics/PathSegment;[FI)J", "computeVerticalBounds", "cubicArea", "x0", "y0", "x1", "y1", "x2", "y2", "x3", "y3", "cubicToMonotonicCubics", "cubic", "dst", "tmpRoot", "cubicWinding", "points", "x", "y", "tmpCubics", "tmpRoots", "evaluateCubic", "p1", "p2", "t", "p0", "p3", "evaluateLine", "evaluateQuadratic", "evaluateX", "evaluateY", "findCubicExtremaY", "dstRoots", "findDerivativeRoots", "horizontal", "", "findFirstCubicRoot", "findFirstLineRoot", "findFirstQuadraticRoot", "findFirstRoot", "fraction", "findLineRoot", "findQuadraticRoots", "isQuadraticMonotonic", "lineWinding", "monotonicCubicWinding", "offset", "monotonicQuadraticWinding", "quadraticToMonotonicQuadratics", "quadratic", "quadraticWinding", "tmpQuadratics", "splitCubicAt", "", "src", "srcOffset", "dstOffset", "splitQuadraticAt", "unitDivide", "writeValidRootInUnitRange", "closeTo", "b", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BezierKt {
    private static final double Epsilon = 1.0E-7d;
    private static final float FloatEpsilon = 8.34465E-7f;
    private static final double Tau = 6.283185307179586d;

    /* compiled from: Bezier.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.graphics.PathSegment$Type[] r0 = androidx.compose.ui.graphics.PathSegment.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Move     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Line     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Quadratic     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Conic     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Cubic     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Close     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Done     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                androidx.compose.ui.graphics.BezierKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final /* synthetic */ int access$writeValidRootInUnitRange(float r0, float[] r1, int r2) {
            int r0 = writeValidRootInUnitRange(r0, r1, r2)
            return r0
    }

    private static final float clampValidRootInUnitRange(float r3) {
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r2 = 2143289344(0x7fc00000, float:NaN)
            if (r1 >= 0) goto L11
            r1 = -1251999744(0xffffffffb5600000, float:-8.34465E-7)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 < 0) goto Lf
        Ld:
            r3 = r0
            goto L1f
        Lf:
            r3 = r2
            goto L1f
        L11:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1f
            r1 = 1065353223(0x3f800007, float:1.0000008)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 > 0) goto Lf
            goto Ld
        L1f:
            return r3
    }

    public static final boolean closeTo(double r0, double r2) {
            double r0 = r0 - r2
            double r0 = java.lang.Math.abs(r0)
            r2 = 4502148214488346440(0x3e7ad7f29abcaf48, double:1.0E-7)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
    }

    public static final boolean closeTo(float r0, float r1) {
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            r1 = 895483904(0x35600000, float:8.34465E-7)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    public static final long computeCubicVerticalBounds(float r5, float r6, float r7, float r8, float[] r9, int r10) {
            float r0 = r6 - r5
            r1 = 1077936128(0x40400000, float:3.0)
            float r0 = r0 * r1
            float r2 = r7 - r6
            float r2 = r2 * r1
            float r3 = r8 - r7
            float r3 = r3 * r1
            int r1 = findQuadraticRoots(r0, r2, r3, r9, r10)
            float r0 = r2 - r0
            r4 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 * r4
            float r3 = r3 - r2
            float r3 = r3 * r4
            int r10 = r10 + r1
            float r2 = -r0
            float r3 = r3 - r0
            float r2 = r2 / r3
            int r10 = access$writeValidRootInUnitRange(r2, r9, r10)
            int r1 = r1 + r10
            float r10 = java.lang.Math.min(r5, r8)
            float r0 = java.lang.Math.max(r5, r8)
            r2 = 0
        L28:
            if (r2 >= r1) goto L3b
            r3 = r9[r2]
            float r3 = evaluateCubic(r5, r6, r7, r8, r3)
            float r10 = java.lang.Math.min(r10, r3)
            float r0 = java.lang.Math.max(r0, r3)
            int r2 = r2 + 1
            goto L28
        L3b:
            long r5 = androidx.collection.FloatFloatPair.m12constructorimpl(r10, r0)
            return r5
    }

    public static /* synthetic */ long computeCubicVerticalBounds$default(float r6, float r7, float r8, float r9, float[] r10, int r11, int r12, java.lang.Object r13) {
            r12 = r12 & 32
            if (r12 == 0) goto L5
            r11 = 0
        L5:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            long r6 = computeCubicVerticalBounds(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final long computeHorizontalBounds(androidx.compose.ui.graphics.PathSegment r4, float[] r5, int r6) {
            r0 = 1
            int r6 = findDerivativeRoots(r4, r0, r5, r6)
            float[] r0 = r4.getPoints()
            r1 = 0
            r0 = r0[r1]
            float r2 = getEndX(r4)
            float r0 = java.lang.Math.min(r0, r2)
            float[] r2 = r4.getPoints()
            r2 = r2[r1]
            float r3 = getEndX(r4)
            float r2 = java.lang.Math.max(r2, r3)
        L22:
            if (r1 >= r6) goto L35
            r3 = r5[r1]
            float r3 = evaluateX(r4, r3)
            float r0 = java.lang.Math.min(r0, r3)
            float r2 = java.lang.Math.max(r2, r3)
            int r1 = r1 + 1
            goto L22
        L35:
            long r4 = androidx.collection.FloatFloatPair.m12constructorimpl(r0, r2)
            return r4
    }

    public static /* synthetic */ long computeHorizontalBounds$default(androidx.compose.ui.graphics.PathSegment r0, float[] r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 4
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            long r0 = computeHorizontalBounds(r0, r1, r2)
            return r0
    }

    public static final long computeVerticalBounds(androidx.compose.ui.graphics.PathSegment r4, float[] r5, int r6) {
            r0 = 0
            int r6 = findDerivativeRoots(r4, r0, r5, r6)
            float[] r1 = r4.getPoints()
            r2 = 1
            r1 = r1[r2]
            float r3 = getEndY(r4)
            float r1 = java.lang.Math.min(r1, r3)
            float[] r3 = r4.getPoints()
            r2 = r3[r2]
            float r3 = getEndY(r4)
            float r2 = java.lang.Math.max(r2, r3)
        L22:
            if (r0 >= r6) goto L35
            r3 = r5[r0]
            float r3 = evaluateY(r4, r3)
            float r1 = java.lang.Math.min(r1, r3)
            float r2 = java.lang.Math.max(r2, r3)
            int r0 = r0 + 1
            goto L22
        L35:
            long r4 = androidx.collection.FloatFloatPair.m12constructorimpl(r1, r2)
            return r4
    }

    public static /* synthetic */ long computeVerticalBounds$default(androidx.compose.ui.graphics.PathSegment r0, float[] r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 4
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            long r0 = computeVerticalBounds(r0, r1, r2)
            return r0
    }

    public static final float cubicArea(float r3, float r4, float r5, float r6, float r7, float r8, float r9, float r10) {
            float r0 = r10 - r4
            float r1 = r5 + r7
            float r0 = r0 * r1
            float r1 = r9 - r3
            float r2 = r6 + r8
            float r1 = r1 * r2
            float r0 = r0 - r1
            float r1 = r3 - r7
            float r6 = r6 * r1
            float r0 = r0 + r6
            float r6 = r4 - r8
            float r5 = r5 * r6
            float r0 = r0 - r5
            r5 = 1077936128(0x40400000, float:3.0)
            float r3 = r3 / r5
            float r7 = r7 + r3
            float r10 = r10 * r7
            float r0 = r0 + r10
            float r4 = r4 / r5
            float r8 = r8 + r4
            float r9 = r9 * r8
            float r0 = r0 - r9
            float r0 = r0 * r5
            r3 = 1101004800(0x41a00000, float:20.0)
            float r0 = r0 / r3
            return r0
    }

    private static final int cubicToMonotonicCubics(float[] r7, float[] r8, float[] r9) {
            int r0 = findCubicExtremaY(r7, r9)
            r1 = 0
            if (r0 != 0) goto Ld
            r9 = 8
            kotlin.collections.ArraysKt.copyInto(r7, r8, r1, r1, r9)
            goto L2f
        Ld:
            r2 = 0
            r3 = r1
            r4 = r2
        L10:
            if (r1 >= r0) goto L2f
            r5 = r9[r1]
            float r5 = r5 - r4
            r6 = 1065353216(0x3f800000, float:1.0)
            float r4 = r6 - r4
            float r5 = r5 / r4
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 >= 0) goto L1f
            r5 = r2
        L1f:
            int r4 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r4 <= 0) goto L25
            r4 = r6
            goto L26
        L25:
            r4 = r5
        L26:
            splitCubicAt(r7, r3, r8, r3, r4)
            int r3 = r3 + 6
            int r1 = r1 + 1
            r7 = r8
            goto L10
        L2f:
            return r0
    }

    public static final int cubicWinding(float[] r2, float r3, float r4, float[] r5, float[] r6) {
            int r2 = cubicToMonotonicCubics(r2, r5, r6)
            r6 = 0
            if (r2 < 0) goto L14
            r0 = r6
        L8:
            int r1 = r0 * 6
            int r1 = monotonicCubicWinding(r5, r1, r3, r4)
            int r6 = r6 + r1
            if (r0 == r2) goto L14
            int r0 = r0 + 1
            goto L8
        L14:
            return r6
    }

    public static final float evaluateCubic(float r2, float r3, float r4) {
            r0 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r1 = r2 - r3
            float r1 = r1 + r0
            r0 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 * r2
            float r3 = r3 - r0
            float r1 = r1 * r4
            float r1 = r1 + r3
            float r1 = r1 * r4
            float r1 = r1 + r2
            r2 = 1077936128(0x40400000, float:3.0)
            float r1 = r1 * r2
            float r1 = r1 * r4
            return r1
    }

    private static final float evaluateCubic(float r2, float r3, float r4, float r5, float r6) {
            float r0 = r3 - r4
            r1 = 1077936128(0x40400000, float:3.0)
            float r0 = r0 * r1
            float r5 = r5 + r0
            float r5 = r5 - r2
            r0 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 * r3
            float r4 = r4 - r0
            float r4 = r4 + r2
            float r4 = r4 * r1
            float r3 = r3 - r2
            float r3 = r3 * r1
            float r5 = r5 * r6
            float r5 = r5 + r4
            float r5 = r5 * r6
            float r5 = r5 + r3
            float r5 = r5 * r6
            float r5 = r5 + r2
            return r5
    }

    private static final float evaluateLine(float r0, float r1, float r2) {
            float r1 = r1 - r0
            float r1 = r1 * r2
            float r1 = r1 + r0
            return r1
    }

    private static final float evaluateQuadratic(float r2, float r3, float r4, float r5) {
            float r0 = r3 - r2
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 * r1
            float r3 = r3 * r1
            float r4 = r4 - r3
            float r4 = r4 + r2
            float r4 = r4 * r5
            float r4 = r4 + r0
            float r4 = r4 * r5
            float r4 = r4 + r2
            return r4
    }

    private static final float evaluateX(androidx.compose.ui.graphics.PathSegment r5, float r6) {
            float[] r0 = r5.getPoints()
            androidx.compose.ui.graphics.PathSegment$Type r5 = r5.getType()
            int[] r1 = androidx.compose.ui.graphics.BezierKt.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r1[r5]
            r1 = 4
            r2 = 2143289344(0x7fc00000, float:NaN)
            r3 = 2
            r4 = 0
            switch(r5) {
                case 1: goto L40;
                case 2: goto L37;
                case 3: goto L2c;
                case 4: goto L42;
                case 5: goto L1e;
                case 6: goto L42;
                case 7: goto L42;
                default: goto L18;
            }
        L18:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L1e:
            r5 = r0[r4]
            r2 = r0[r3]
            r1 = r0[r1]
            r3 = 6
            r0 = r0[r3]
            float r2 = evaluateCubic(r5, r2, r1, r0, r6)
            goto L42
        L2c:
            r5 = r0[r4]
            r2 = r0[r3]
            r0 = r0[r1]
            float r2 = evaluateQuadratic(r5, r2, r0, r6)
            goto L42
        L37:
            r5 = r0[r4]
            r0 = r0[r3]
            float r2 = evaluateLine(r5, r0, r6)
            goto L42
        L40:
            r2 = r0[r4]
        L42:
            return r2
    }

    public static final float evaluateY(androidx.compose.ui.graphics.PathSegment r5, float r6) {
            float[] r0 = r5.getPoints()
            androidx.compose.ui.graphics.PathSegment$Type r5 = r5.getType()
            int[] r1 = androidx.compose.ui.graphics.BezierKt.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r1[r5]
            r1 = 5
            r2 = 2143289344(0x7fc00000, float:NaN)
            r3 = 3
            r4 = 1
            switch(r5) {
                case 1: goto L40;
                case 2: goto L37;
                case 3: goto L2c;
                case 4: goto L42;
                case 5: goto L1e;
                case 6: goto L42;
                case 7: goto L42;
                default: goto L18;
            }
        L18:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L1e:
            r5 = r0[r4]
            r2 = r0[r3]
            r1 = r0[r1]
            r3 = 7
            r0 = r0[r3]
            float r2 = evaluateCubic(r5, r2, r1, r0, r6)
            goto L42
        L2c:
            r5 = r0[r4]
            r2 = r0[r3]
            r0 = r0[r1]
            float r2 = evaluateQuadratic(r5, r2, r0, r6)
            goto L42
        L37:
            r5 = r0[r4]
            r0 = r0[r3]
            float r2 = evaluateLine(r5, r0, r6)
            goto L42
        L40:
            r2 = r0[r4]
        L42:
            return r2
    }

    private static final int findCubicExtremaY(float[] r5, float[] r6) {
            r0 = 1
            r0 = r5[r0]
            r1 = 3
            r1 = r5[r1]
            r2 = 5
            r2 = r5[r2]
            r3 = 7
            r5 = r5[r3]
            float r5 = r5 - r0
            r3 = 1077936128(0x40400000, float:3.0)
            float r4 = r1 - r2
            float r4 = r4 * r3
            float r5 = r5 + r4
            float r3 = r0 - r1
            float r3 = r3 - r1
            float r3 = r3 - r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 * r2
            float r1 = r1 - r0
            r0 = 0
            int r5 = findQuadraticRoots(r5, r3, r1, r6, r0)
            return r5
    }

    private static final int findDerivativeRoots(androidx.compose.ui.graphics.PathSegment r4, boolean r5, float[] r6, int r7) {
            r5 = r5 ^ 1
            float[] r0 = r4.getPoints()
            androidx.compose.ui.graphics.PathSegment$Type r4 = r4.getType()
            int[] r1 = androidx.compose.ui.graphics.BezierKt.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r1[r4]
            r1 = 0
            switch(r4) {
                case 1: goto L62;
                case 2: goto L62;
                case 3: goto L4a;
                case 4: goto L62;
                case 5: goto L1c;
                case 6: goto L62;
                case 7: goto L62;
                default: goto L16;
            }
        L16:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L1c:
            int r4 = r5 + 2
            r4 = r0[r4]
            r1 = r0[r5]
            float r1 = r4 - r1
            r2 = 1077936128(0x40400000, float:3.0)
            float r1 = r1 * r2
            int r3 = r5 + 4
            r3 = r0[r3]
            float r4 = r3 - r4
            float r4 = r4 * r2
            int r5 = r5 + 6
            r5 = r0[r5]
            float r5 = r5 - r3
            float r5 = r5 * r2
            int r0 = findQuadraticRoots(r1, r4, r5, r6, r7)
            float r1 = r4 - r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 * r2
            float r5 = r5 - r4
            float r5 = r5 * r2
            int r7 = r7 + r0
            float r4 = -r1
            float r5 = r5 - r1
            float r4 = r4 / r5
            int r4 = access$writeValidRootInUnitRange(r4, r6, r7)
            int r1 = r0 + r4
            goto L62
        L4a:
            r4 = 2
            float r4 = (float) r4
            int r1 = r5 + 2
            r1 = r0[r1]
            r2 = r0[r5]
            float r2 = r1 - r2
            float r2 = r2 * r4
            int r5 = r5 + 4
            r5 = r0[r5]
            float r5 = r5 - r1
            float r4 = r4 * r5
            float r5 = -r2
            float r4 = r4 - r2
            float r5 = r5 / r4
            int r1 = access$writeValidRootInUnitRange(r5, r6, r7)
        L62:
            return r1
    }

    public static final float findFirstCubicRoot(float r22, float r23, float r24, float r25) {
            r0 = r22
            r1 = r23
            r2 = r24
            double r3 = (double) r0
            double r5 = (double) r1
            r7 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r5 = r5 * r7
            double r5 = r3 - r5
            double r9 = (double) r2
            double r5 = r5 + r9
            r9 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r5 = r5 * r9
            float r11 = r1 - r0
            double r11 = (double) r11
            double r11 = r11 * r9
            float r0 = -r0
            double r13 = (double) r0
            float r0 = r1 - r2
            double r0 = (double) r0
            double r0 = r0 * r9
            double r13 = r13 + r0
            r0 = r25
            double r0 = (double) r0
            double r13 = r13 + r0
            r0 = 0
            double r15 = r13 - r0
            double r15 = java.lang.Math.abs(r15)
            r17 = 4502148214488346440(0x3e7ad7f29abcaf48, double:1.0E-7)
            int r2 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            r15 = 1065353223(0x3f800007, float:1.0000008)
            r16 = -1251999744(0xffffffffb5600000, float:-8.34465E-7)
            r19 = 1065353216(0x3f800000, float:1.0)
            r20 = 0
            r21 = 2143289344(0x7fc00000, float:NaN)
            if (r2 >= 0) goto Lbc
            double r9 = r5 - r0
            double r9 = java.lang.Math.abs(r9)
            int r2 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r2 >= 0) goto L6f
            double r0 = r11 - r0
            double r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 >= 0) goto L52
            return r21
        L52:
            double r0 = -r3
            double r0 = r0 / r11
            float r0 = (float) r0
            int r1 = (r0 > r20 ? 1 : (r0 == r20 ? 0 : -1))
            if (r1 >= 0) goto L63
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 < 0) goto L60
            r19 = r20
            goto L6e
        L60:
            r19 = r21
            goto L6e
        L63:
            int r1 = (r0 > r19 ? 1 : (r0 == r19 ? 0 : -1))
            if (r1 <= 0) goto L6c
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 > 0) goto L60
            goto L6e
        L6c:
            r19 = r0
        L6e:
            return r19
        L6f:
            double r0 = r11 * r11
            r9 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r9 = r9 * r5
            double r9 = r9 * r3
            double r0 = r0 - r9
            double r0 = java.lang.Math.sqrt(r0)
            double r5 = r5 * r7
            double r2 = r0 - r11
            double r2 = r2 / r5
            float r2 = (float) r2
            int r3 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r3 >= 0) goto L8d
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 < 0) goto L8a
            r2 = r20
            goto L97
        L8a:
            r2 = r21
            goto L97
        L8d:
            int r3 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r3 <= 0) goto L97
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            if (r2 > 0) goto L8a
            r2 = r19
        L97:
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto L9e
            return r2
        L9e:
            double r2 = -r11
            double r2 = r2 - r0
            double r2 = r2 / r5
            float r0 = (float) r2
            int r1 = (r0 > r20 ? 1 : (r0 == r20 ? 0 : -1))
            if (r1 >= 0) goto Lb0
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 < 0) goto Lad
            r19 = r20
            goto Lbb
        Lad:
            r19 = r21
            goto Lbb
        Lb0:
            int r1 = (r0 > r19 ? 1 : (r0 == r19 ? 0 : -1))
            if (r1 <= 0) goto Lb9
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 > 0) goto Lad
            goto Lbb
        Lb9:
            r19 = r0
        Lbb:
            return r19
        Lbc:
            double r5 = r5 / r13
            double r11 = r11 / r13
            double r3 = r3 / r13
            double r13 = r11 * r9
            double r17 = r5 * r5
            double r13 = r13 - r17
            r17 = 4621256167635550208(0x4022000000000000, double:9.0)
            double r13 = r13 / r17
            double r7 = r7 * r5
            double r7 = r7 * r5
            double r7 = r7 * r5
            double r17 = r17 * r5
            double r17 = r17 * r11
            double r7 = r7 - r17
            r11 = 4628293042053316608(0x403b000000000000, double:27.0)
            double r3 = r3 * r11
            double r7 = r7 + r3
            r2 = 4632796641680687104(0x404b000000000000, double:54.0)
            double r7 = r7 / r2
            double r2 = r7 * r7
            double r11 = r13 * r13
            double r11 = r11 * r13
            double r2 = r2 + r11
            double r5 = r5 / r9
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 >= 0) goto L183
            double r2 = -r11
            double r2 = java.lang.Math.sqrt(r2)
            double r7 = -r7
            double r7 = r7 / r2
            r11 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 >= 0) goto Lf4
            r7 = r11
        Lf4:
            r11 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 <= 0) goto Lfb
            r7 = r11
        Lfb:
            double r7 = java.lang.Math.acos(r7)
            float r0 = (float) r2
            float r0 = androidx.compose.ui.util.MathHelpersKt.fastCbrt(r0)
            float r0 = r0 * r1
            double r0 = (double) r0
            double r2 = r7 / r9
            double r2 = java.lang.Math.cos(r2)
            double r2 = r2 * r0
            double r2 = r2 - r5
            float r2 = (float) r2
            int r3 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r3 >= 0) goto L11d
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 < 0) goto L11a
            r2 = r20
            goto L127
        L11a:
            r2 = r21
            goto L127
        L11d:
            int r3 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r3 <= 0) goto L127
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            if (r2 > 0) goto L11a
            r2 = r19
        L127:
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto L12e
            return r2
        L12e:
            r2 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            double r2 = r2 + r7
            double r2 = r2 / r9
            double r2 = java.lang.Math.cos(r2)
            double r2 = r2 * r0
            double r2 = r2 - r5
            float r2 = (float) r2
            int r3 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r3 >= 0) goto L14a
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 < 0) goto L147
            r2 = r20
            goto L154
        L147:
            r2 = r21
            goto L154
        L14a:
            int r3 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r3 <= 0) goto L154
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            if (r2 > 0) goto L147
            r2 = r19
        L154:
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto L15b
            return r2
        L15b:
            r2 = 4623263855806786840(0x402921fb54442d18, double:12.566370614359172)
            double r7 = r7 + r2
            double r7 = r7 / r9
            double r2 = java.lang.Math.cos(r7)
            double r0 = r0 * r2
            double r0 = r0 - r5
            float r0 = (float) r0
            int r1 = (r0 > r20 ? 1 : (r0 == r20 ? 0 : -1))
            if (r1 >= 0) goto L177
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 < 0) goto L174
            r19 = r20
            goto L182
        L174:
            r19 = r21
            goto L182
        L177:
            int r1 = (r0 > r19 ? 1 : (r0 == r19 ? 0 : -1))
            if (r1 <= 0) goto L180
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 > 0) goto L174
            goto L182
        L180:
            r19 = r0
        L182:
            return r19
        L183:
            if (r0 != 0) goto L1c9
            float r0 = (float) r7
            float r0 = androidx.compose.ui.util.MathHelpersKt.fastCbrt(r0)
            float r0 = -r0
            float r1 = r1 * r0
            float r2 = (float) r5
            float r1 = r1 - r2
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r3 >= 0) goto L19c
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r1 < 0) goto L199
            r1 = r20
            goto L1a6
        L199:
            r1 = r21
            goto L1a6
        L19c:
            int r3 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            if (r3 <= 0) goto L1a6
            int r1 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            if (r1 > 0) goto L199
            r1 = r19
        L1a6:
            boolean r3 = java.lang.Float.isNaN(r1)
            if (r3 != 0) goto L1ad
            return r1
        L1ad:
            float r0 = -r0
            float r0 = r0 - r2
            int r1 = (r0 > r20 ? 1 : (r0 == r20 ? 0 : -1))
            if (r1 >= 0) goto L1bd
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 < 0) goto L1ba
            r19 = r20
            goto L1c8
        L1ba:
            r19 = r21
            goto L1c8
        L1bd:
            int r1 = (r0 > r19 ? 1 : (r0 == r19 ? 0 : -1))
            if (r1 <= 0) goto L1c6
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 > 0) goto L1ba
            goto L1c8
        L1c6:
            r19 = r0
        L1c8:
            return r19
        L1c9:
            double r0 = java.lang.Math.sqrt(r2)
            double r2 = -r7
            double r2 = r2 + r0
            float r2 = (float) r2
            float r2 = androidx.compose.ui.util.MathHelpersKt.fastCbrt(r2)
            double r7 = r7 + r0
            float r0 = (float) r7
            float r0 = androidx.compose.ui.util.MathHelpersKt.fastCbrt(r0)
            float r2 = r2 - r0
            double r0 = (double) r2
            double r0 = r0 - r5
            float r0 = (float) r0
            int r1 = (r0 > r20 ? 1 : (r0 == r20 ? 0 : -1))
            if (r1 >= 0) goto L1ec
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 < 0) goto L1e9
            r19 = r20
            goto L1f7
        L1e9:
            r19 = r21
            goto L1f7
        L1ec:
            int r1 = (r0 > r19 ? 1 : (r0 == r19 ? 0 : -1))
            if (r1 <= 0) goto L1f5
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 > 0) goto L1e9
            goto L1f7
        L1f5:
            r19 = r0
        L1f7:
            return r19
    }

    private static final float findFirstLineRoot(float r2, float r3) {
            float r0 = -r2
            float r3 = r3 - r2
            float r0 = r0 / r3
            r2 = 0
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r3 >= 0) goto L14
            r3 = -1251999744(0xffffffffb5600000, float:-8.34465E-7)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 < 0) goto L12
        L10:
            r0 = r2
            goto L22
        L12:
            r0 = r1
            goto L22
        L14:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L22
            r3 = 1065353223(0x3f800007, float:1.0000008)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 > 0) goto L12
            goto L10
        L22:
            return r0
    }

    private static final float findFirstQuadraticRoot(float r18, float r19, float r20) {
            r0 = r18
            double r0 = (double) r0
            r2 = r19
            double r2 = (double) r2
            r4 = r20
            double r4 = (double) r4
            r6 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r8 = r2 * r6
            double r10 = r0 - r8
            double r10 = r10 + r4
            r12 = 0
            int r12 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            r13 = 1065353223(0x3f800007, float:1.0000008)
            r14 = -1251999744(0xffffffffb5600000, float:-8.34465E-7)
            r15 = 1065353216(0x3f800000, float:1.0)
            r16 = 0
            r17 = 2143289344(0x7fc00000, float:NaN)
            if (r12 != 0) goto L45
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L26
            return r17
        L26:
            double r0 = r8 - r4
            double r4 = r4 * r6
            double r8 = r8 - r4
            double r0 = r0 / r8
            float r0 = (float) r0
            int r1 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r1 >= 0) goto L3a
            int r0 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r0 < 0) goto L37
            r15 = r16
            goto L44
        L37:
            r15 = r17
            goto L44
        L3a:
            int r1 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r1 <= 0) goto L43
            int r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r0 > 0) goto L37
            goto L44
        L43:
            r15 = r0
        L44:
            return r15
        L45:
            double r6 = r2 * r2
            double r4 = r4 * r0
            double r6 = r6 - r4
            double r4 = java.lang.Math.sqrt(r6)
            double r4 = -r4
            double r0 = -r0
            double r0 = r0 + r2
            double r2 = r4 + r0
            double r2 = -r2
            double r2 = r2 / r10
            float r2 = (float) r2
            int r3 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r3 >= 0) goto L63
            int r2 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r2 < 0) goto L60
            r2 = r16
            goto L6c
        L60:
            r2 = r17
            goto L6c
        L63:
            int r3 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            if (r3 <= 0) goto L6c
            int r2 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r2 > 0) goto L60
            r2 = r15
        L6c:
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto L73
            return r2
        L73:
            double r4 = r4 - r0
            double r4 = r4 / r10
            float r0 = (float) r4
            int r1 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r1 >= 0) goto L84
            int r0 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r0 < 0) goto L81
            r15 = r16
            goto L8e
        L81:
            r15 = r17
            goto L8e
        L84:
            int r1 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r1 <= 0) goto L8d
            int r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r0 > 0) goto L81
            goto L8e
        L8d:
            r15 = r0
        L8e:
            return r15
    }

    public static final float findFirstRoot(androidx.compose.ui.graphics.PathSegment r5, float r6) {
            float[] r0 = r5.getPoints()
            androidx.compose.ui.graphics.PathSegment$Type r5 = r5.getType()
            int[] r1 = androidx.compose.ui.graphics.BezierKt.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r1[r5]
            r1 = 4
            r2 = 2
            r3 = 0
            r4 = 2143289344(0x7fc00000, float:NaN)
            switch(r5) {
                case 1: goto L63;
                case 2: goto L3e;
                case 3: goto L30;
                case 4: goto L63;
                case 5: goto L1e;
                case 6: goto L63;
                case 7: goto L63;
                default: goto L18;
            }
        L18:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L1e:
            r5 = r0[r3]
            float r5 = r5 - r6
            r2 = r0[r2]
            float r2 = r2 - r6
            r1 = r0[r1]
            float r1 = r1 - r6
            r3 = 6
            r0 = r0[r3]
            float r0 = r0 - r6
            float r4 = findFirstCubicRoot(r5, r2, r1, r0)
            goto L63
        L30:
            r5 = r0[r3]
            float r5 = r5 - r6
            r2 = r0[r2]
            float r2 = r2 - r6
            r0 = r0[r1]
            float r0 = r0 - r6
            float r4 = findFirstQuadraticRoot(r5, r2, r0)
            goto L63
        L3e:
            r5 = r0[r3]
            float r5 = r5 - r6
            r0 = r0[r2]
            float r0 = r0 - r6
            float r6 = -r5
            float r0 = r0 - r5
            float r6 = r6 / r0
            r5 = 0
            int r0 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r0 >= 0) goto L54
            r0 = -1251999744(0xffffffffb5600000, float:-8.34465E-7)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 < 0) goto L63
        L52:
            r4 = r5
            goto L63
        L54:
            r5 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r0 <= 0) goto L62
            r0 = 1065353223(0x3f800007, float:1.0000008)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 > 0) goto L63
            goto L52
        L62:
            r4 = r6
        L63:
            return r4
    }

    private static final int findLineRoot(float r1, float r2, float[] r3, int r4) {
            float r0 = -r1
            float r2 = r2 - r1
            float r0 = r0 / r2
            int r1 = access$writeValidRootInUnitRange(r0, r3, r4)
            return r1
    }

    static /* synthetic */ int findLineRoot$default(float r0, float r1, float[] r2, int r3, int r4, java.lang.Object r5) {
            r4 = r4 & 8
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            float r4 = -r0
            float r1 = r1 - r0
            float r4 = r4 / r1
            int r0 = access$writeValidRootInUnitRange(r4, r2, r3)
            return r0
    }

    private static final int findQuadraticRoots(float r17, float r18, float r19, float[] r20, int r21) {
            r0 = r20
            r1 = r17
            r2 = r21
            double r3 = (double) r1
            r1 = r18
            double r5 = (double) r1
            r1 = r19
            double r7 = (double) r1
            r9 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r11 = r5 * r9
            double r13 = r3 - r11
            double r13 = r13 + r7
            r15 = 0
            int r1 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r1 != 0) goto L2b
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 != 0) goto L20
            r0 = 0
            goto L63
        L20:
            double r3 = r11 - r7
            double r7 = r7 * r9
            double r11 = r11 - r7
            double r3 = r3 / r11
            float r1 = (float) r3
            int r0 = writeValidRootInUnitRange(r1, r0, r2)
            goto L63
        L2b:
            double r9 = r5 * r5
            double r7 = r7 * r3
            double r9 = r9 - r7
            double r7 = java.lang.Math.sqrt(r9)
            double r7 = -r7
            double r3 = -r3
            double r3 = r3 + r5
            double r5 = r7 + r3
            double r5 = -r5
            double r5 = r5 / r13
            float r1 = (float) r5
            int r1 = writeValidRootInUnitRange(r1, r0, r2)
            double r7 = r7 - r3
            double r7 = r7 / r13
            float r3 = (float) r7
            int r4 = r2 + r1
            int r3 = writeValidRootInUnitRange(r3, r0, r4)
            int r1 = r1 + r3
            r3 = 1
            if (r1 <= r3) goto L62
            r3 = r0[r2]
            int r4 = r2 + 1
            r5 = r0[r4]
            int r6 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r6 <= 0) goto L5b
            r0[r2] = r5
            r0[r4] = r3
            goto L62
        L5b:
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L62
            int r0 = r1 + (-1)
            goto L63
        L62:
            r0 = r1
        L63:
            return r0
    }

    static /* synthetic */ int findQuadraticRoots$default(float r0, float r1, float r2, float[] r3, int r4, int r5, java.lang.Object r6) {
            r5 = r5 & 16
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            int r0 = findQuadraticRoots(r0, r1, r2, r3, r4)
            return r0
    }

    private static final float getEndX(androidx.compose.ui.graphics.PathSegment r3) {
            float[] r0 = r3.getPoints()
            androidx.compose.ui.graphics.PathSegment$Type r3 = r3.getType()
            int[] r1 = androidx.compose.ui.graphics.BezierKt.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r1[r3]
            r1 = 4
            r2 = 0
            switch(r3) {
                case 1: goto L1f;
                case 2: goto L1d;
                case 3: goto L20;
                case 4: goto L20;
                case 5: goto L1b;
                case 6: goto L1f;
                case 7: goto L1f;
                default: goto L15;
            }
        L15:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L1b:
            r1 = 6
            goto L20
        L1d:
            r1 = 2
            goto L20
        L1f:
            r1 = r2
        L20:
            r3 = r0[r1]
            return r3
    }

    private static final float getEndY(androidx.compose.ui.graphics.PathSegment r3) {
            float[] r0 = r3.getPoints()
            androidx.compose.ui.graphics.PathSegment$Type r3 = r3.getType()
            int[] r1 = androidx.compose.ui.graphics.BezierKt.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r1[r3]
            r1 = 5
            r2 = 0
            switch(r3) {
                case 1: goto L1f;
                case 2: goto L1d;
                case 3: goto L20;
                case 4: goto L20;
                case 5: goto L1b;
                case 6: goto L1f;
                case 7: goto L1f;
                default: goto L15;
            }
        L15:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L1b:
            r1 = 7
            goto L20
        L1d:
            r1 = 3
            goto L20
        L1f:
            r1 = r2
        L20:
            r3 = r0[r1]
            return r3
    }

    private static final float getStartX(androidx.compose.ui.graphics.PathSegment r1) {
            float[] r1 = r1.getPoints()
            r0 = 0
            r1 = r1[r0]
            return r1
    }

    private static final float getStartY(androidx.compose.ui.graphics.PathSegment r1) {
            float[] r1 = r1.getPoints()
            r0 = 1
            r1 = r1[r0]
            return r1
    }

    private static final boolean isQuadraticMonotonic(float r0, float r1, float r2) {
            float r0 = r0 - r1
            float r0 = java.lang.Math.signum(r0)
            float r1 = r1 - r2
            float r1 = java.lang.Math.signum(r1)
            float r0 = r0 + r1
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 1
            if (r0 != 0) goto L13
            r0 = r1
            goto L14
        L13:
            r0 = 0
        L14:
            r0 = r0 ^ r1
            return r0
    }

    public static final int lineWinding(float[] r7, float r8, float r9) {
            r0 = 0
            r1 = r7[r0]
            r2 = 1
            r3 = r7[r2]
            r4 = 2
            r4 = r7[r4]
            r5 = 3
            r7 = r7[r5]
            float r5 = r7 - r3
            int r6 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r6 <= 0) goto L16
            r2 = -1
            r6 = r2
            r2 = r3
            goto L19
        L16:
            r6 = r2
            r2 = r7
            r7 = r3
        L19:
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 < 0) goto L37
            int r7 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r7 < 0) goto L22
            goto L37
        L22:
            float r4 = r4 - r1
            float r9 = r9 - r3
            float r4 = r4 * r9
            float r8 = r8 - r1
            float r5 = r5 * r8
            float r4 = r4 - r5
            r7 = 0
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 != 0) goto L2e
            goto L37
        L2e:
            float r7 = java.lang.Math.signum(r4)
            int r7 = (int) r7
            if (r7 != r6) goto L36
            goto L37
        L36:
            r0 = r6
        L37:
            return r0
    }

    private static final int monotonicCubicWinding(float[] r10, int r11, float r12, float r13) {
            int r0 = r11 + 1
            r1 = r10[r0]
            int r2 = r11 + 7
            r3 = r10[r2]
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto L11
            r4 = -1
            r9 = r3
            r3 = r1
            r1 = r9
            goto L12
        L11:
            r4 = 1
        L12:
            int r1 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            r5 = 0
            if (r1 < 0) goto L89
            int r1 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r1 < 0) goto L1c
            goto L89
        L1c:
            r1 = r10[r11]
            int r3 = r11 + 2
            r3 = r10[r3]
            int r6 = r11 + 4
            r6 = r10[r6]
            int r7 = r11 + 6
            r7 = r10[r7]
            float r8 = java.lang.Math.min(r6, r7)
            float r8 = java.lang.Math.min(r3, r8)
            float r8 = java.lang.Math.min(r1, r8)
            int r8 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r8 >= 0) goto L3b
            return r5
        L3b:
            float r8 = java.lang.Math.max(r6, r7)
            float r8 = java.lang.Math.max(r3, r8)
            float r8 = java.lang.Math.max(r1, r8)
            int r8 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r8 <= 0) goto L4c
            return r4
        L4c:
            r0 = r10[r0]
            int r8 = r11 + 3
            r8 = r10[r8]
            int r11 = r11 + 5
            r11 = r10[r11]
            r10 = r10[r2]
            float r0 = r0 - r13
            float r8 = r8 - r13
            float r11 = r11 - r13
            float r2 = r10 - r13
            float r11 = findFirstCubicRoot(r0, r8, r11, r2)
            boolean r0 = java.lang.Float.isNaN(r11)
            if (r0 == 0) goto L68
            return r5
        L68:
            float r11 = evaluateCubic(r1, r3, r6, r7, r11)
            float r0 = r11 - r12
            float r0 = java.lang.Math.abs(r0)
            r1 = 895483904(0x35600000, float:8.34465E-7)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L82
            int r0 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r0 != 0) goto L81
            int r10 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r10 != 0) goto L81
            goto L82
        L81:
            return r5
        L82:
            int r10 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r10 >= 0) goto L87
            goto L88
        L87:
            r4 = r5
        L88:
            return r4
        L89:
            return r5
    }

    private static final int monotonicQuadraticWinding(float[] r14, int r15, float r16, float r17, float[] r18) {
            int r0 = r15 + 1
            r0 = r14[r0]
            int r1 = r15 + 5
            r1 = r14[r1]
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L10
            r2 = -1
            r4 = r0
            r3 = r1
            goto L13
        L10:
            r2 = 1
            r3 = r0
            r4 = r1
        L13:
            int r3 = (r17 > r3 ? 1 : (r17 == r3 ? 0 : -1))
            r5 = 0
            if (r3 < 0) goto L6d
            int r3 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r3 < 0) goto L1d
            goto L6d
        L1d:
            int r3 = r15 + 3
            r3 = r14[r3]
            r4 = 1073741824(0x40000000, float:2.0)
            float r6 = r3 * r4
            float r6 = r0 - r6
            float r7 = r6 + r1
            float r3 = r3 - r0
            float r8 = r3 * r4
            float r9 = r0 - r17
            r12 = 16
            r13 = 0
            r11 = 0
            r10 = r18
            int r0 = findQuadraticRoots$default(r7, r8, r9, r10, r11, r12, r13)
            r3 = 4
            r4 = 2
            if (r0 != 0) goto L42
            int r0 = 1 - r2
            int r0 = r0 * r4
            r0 = r14[r0]
            goto L4e
        L42:
            r0 = r14[r5]
            r4 = r14[r4]
            r6 = r14[r3]
            r7 = r18[r5]
            float r0 = evaluateQuadratic(r0, r4, r6, r7)
        L4e:
            float r4 = r0 - r16
            float r4 = java.lang.Math.abs(r4)
            r6 = 895483904(0x35600000, float:8.34465E-7)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L66
            r3 = r14[r3]
            int r3 = (r16 > r3 ? 1 : (r16 == r3 ? 0 : -1))
            if (r3 != 0) goto L65
            int r1 = (r17 > r1 ? 1 : (r17 == r1 ? 0 : -1))
            if (r1 != 0) goto L65
            goto L66
        L65:
            return r5
        L66:
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 >= 0) goto L6b
            goto L6c
        L6b:
            r2 = r5
        L6c:
            return r2
        L6d:
            return r5
    }

    private static final int quadraticToMonotonicQuadratics(float[] r8, float[] r9) {
            r0 = 1
            r1 = r8[r0]
            r2 = 3
            r3 = r8[r2]
            r4 = 5
            r4 = r8[r4]
            boolean r5 = isQuadraticMonotonic(r1, r3, r4)
            if (r5 != 0) goto L32
            float r5 = r1 - r3
            float r6 = r5 - r3
            float r6 = r6 + r4
            float r6 = unitDivide(r5, r6)
            boolean r7 = java.lang.Float.isNaN(r6)
            if (r7 != 0) goto L22
            splitQuadraticAt(r8, r9, r6)
            return r0
        L22:
            float r0 = java.lang.Math.abs(r5)
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L30
            goto L31
        L30:
            r1 = r4
        L31:
            r3 = r1
        L32:
            r0 = 6
            r1 = 0
            kotlin.collections.ArraysKt.copyInto(r8, r9, r1, r1, r0)
            r9[r2] = r3
            return r1
    }

    public static final int quadraticWinding(float[] r3, float r4, float r5, float[] r6, float[] r7) {
            r0 = 1
            r0 = r3[r0]
            r1 = 3
            r1 = r3[r1]
            r2 = 5
            r2 = r3[r2]
            boolean r0 = isQuadraticMonotonic(r0, r1, r2)
            r1 = 0
            if (r0 == 0) goto L15
            int r3 = monotonicQuadraticWinding(r3, r1, r4, r5, r7)
            return r3
        L15:
            int r3 = quadraticToMonotonicQuadratics(r3, r6)
            int r0 = monotonicQuadraticWinding(r6, r1, r4, r5, r7)
            if (r3 <= 0) goto L25
            r3 = 4
            int r3 = monotonicQuadraticWinding(r6, r3, r4, r5, r7)
            int r0 = r0 + r3
        L25:
            return r0
    }

    private static final void splitCubicAt(float[] r7, int r8, float[] r9, int r10, float r11) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 < 0) goto L2c
            r11 = 8
            kotlin.collections.ArraysKt.copyInto(r7, r9, r10, r8, r11)
            int r11 = r8 + 6
            r11 = r7[r11]
            int r8 = r8 + 7
            r7 = r7[r8]
            int r8 = r10 + 8
            r9[r8] = r11
            int r8 = r10 + 9
            r9[r8] = r7
            int r8 = r10 + 10
            r9[r8] = r11
            int r8 = r10 + 11
            r9[r8] = r7
            int r8 = r10 + 12
            r9[r8] = r11
            int r10 = r10 + 13
            r9[r10] = r7
            return
        L2c:
            r0 = r7[r8]
            int r1 = r8 + 1
            r1 = r7[r1]
            r9[r10] = r0
            int r2 = r10 + 1
            r9[r2] = r1
            int r2 = r8 + 2
            r2 = r7[r2]
            int r3 = r8 + 3
            r3 = r7[r3]
            float r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r2, r11)
            float r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r3, r11)
            int r4 = r10 + 2
            r9[r4] = r0
            int r4 = r10 + 3
            r9[r4] = r1
            int r4 = r8 + 4
            r4 = r7[r4]
            int r5 = r8 + 5
            r5 = r7[r5]
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r4, r11)
            float r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r5, r11)
            float r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r2, r11)
            float r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r3, r11)
            int r6 = r10 + 4
            r9[r6] = r0
            int r6 = r10 + 5
            r9[r6] = r1
            int r6 = r8 + 6
            r6 = r7[r6]
            int r8 = r8 + 7
            r7 = r7[r8]
            float r8 = androidx.compose.ui.util.MathHelpersKt.lerp(r4, r6, r11)
            float r4 = androidx.compose.ui.util.MathHelpersKt.lerp(r5, r7, r11)
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r8, r11)
            float r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r4, r11)
            float r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r2, r11)
            float r11 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r3, r11)
            int r1 = r10 + 6
            r9[r1] = r0
            int r0 = r10 + 7
            r9[r0] = r11
            int r11 = r10 + 8
            r9[r11] = r2
            int r11 = r10 + 9
            r9[r11] = r3
            int r11 = r10 + 10
            r9[r11] = r8
            int r8 = r10 + 11
            r9[r8] = r4
            int r8 = r10 + 12
            r9[r8] = r6
            int r10 = r10 + 13
            r9[r10] = r7
            return
    }

    private static final void splitQuadraticAt(float[] r13, float[] r14, float r15) {
            r0 = 0
            r1 = r13[r0]
            r2 = 1
            r3 = r13[r2]
            r4 = 2
            r5 = r13[r4]
            r6 = 3
            r7 = r13[r6]
            r8 = 4
            r9 = r13[r8]
            r10 = 5
            r13 = r13[r10]
            float r11 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r5, r15)
            float r12 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r7, r15)
            r14[r0] = r1
            r14[r2] = r3
            r14[r4] = r11
            r14[r6] = r12
            float r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r5, r9, r15)
            float r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r7, r13, r15)
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r11, r0, r15)
            float r15 = androidx.compose.ui.util.MathHelpersKt.lerp(r12, r1, r15)
            r14[r8] = r2
            r14[r10] = r15
            r15 = 6
            r14[r15] = r0
            r15 = 7
            r14[r15] = r1
            r15 = 8
            r14[r15] = r9
            r15 = 9
            r14[r15] = r13
            return
    }

    private static final float unitDivide(float r3, float r4) {
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L7
            float r3 = -r3
            float r4 = -r4
        L7:
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r2 = 2143289344(0x7fc00000, float:NaN)
            if (r1 != 0) goto Le
            goto L17
        Le:
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 != 0) goto L13
            goto L17
        L13:
            int r1 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r1 < 0) goto L18
        L17:
            return r2
        L18:
            float r3 = r3 / r4
            int r4 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r3
    }

    private static final int writeValidRootInUnitRange(float r3, float[] r4, int r5) {
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r2 = 2143289344(0x7fc00000, float:NaN)
            if (r1 >= 0) goto L11
            r1 = -1251999744(0xffffffffb5600000, float:-8.34465E-7)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 < 0) goto Lf
        Ld:
            r3 = r0
            goto L1f
        Lf:
            r3 = r2
            goto L1f
        L11:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1f
            r1 = 1065353223(0x3f800007, float:1.0000008)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 > 0) goto Lf
            goto Ld
        L1f:
            r4[r5] = r3
            boolean r3 = java.lang.Float.isNaN(r3)
            r3 = r3 ^ 1
            return r3
    }
}
