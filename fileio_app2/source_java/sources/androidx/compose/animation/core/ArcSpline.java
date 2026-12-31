package androidx.compose.animation.core;
/* compiled from: ArcSpline.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005R\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/animation/core/ArcSpline;", "", "arcModes", "", "timePoints", "", "y", "", "([I[F[[F)V", "arcs", "Landroidx/compose/animation/core/ArcSpline$Arc;", "[[Landroidx/compose/animation/core/ArcSpline$Arc;", "isExtrapolate", "", "getPos", "", "time", "", "v", "getSlope", "Arc", "Companion", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ArcSpline {
    public static final int $stable = 0;
    public static final int ArcAbove = 5;
    public static final int ArcBelow = 4;
    public static final int ArcStartFlip = 3;
    public static final int ArcStartHorizontal = 2;
    public static final int ArcStartLinear = 0;
    public static final int ArcStartVertical = 1;
    public static final androidx.compose.animation.core.ArcSpline.Companion Companion = null;
    private static final int DownArc = 4;
    private static final int StartHorizontal = 2;
    private static final int StartLinear = 3;
    private static final int StartVertical = 1;
    private static final int UpArc = 5;
    private final androidx.compose.animation.core.ArcSpline.Arc[][] arcs;
    private final boolean isExtrapolate;

    /* compiled from: ArcSpline.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B?\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bJ(\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002J\u0006\u0010 \u001a\u00020\u0005J\u0006\u0010!\u001a\u00020\u0005J\u0006\u0010\"\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020\u0005J\u0006\u0010$\u001a\u00020\u0005J\u0006\u0010%\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J\u000e\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0002J\u000e\u0010+\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u0005R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u000e\u0010\u001c\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Landroidx/compose/animation/core/ArcSpline$Arc;", "", "mode", "", "time1", "", "time2", "x1", "y1", "x2", "y2", "(IFFFFFF)V", "arcDistance", "arcVelocity", "ellipseA", "ellipseB", "ellipseCenterX", "ellipseCenterY", "isLinear", "", "()Z", "isVertical", "lut", "", "oneOverDeltaTime", "getTime1", "()F", "getTime2", "tmpCosAngle", "tmpSinAngle", "buildTable", "", "calcDX", "calcDY", "calcX", "calcY", "getLinearDX", "getLinearDY", "getLinearX", "time", "getLinearY", "lookup", "v", "setPoint", "Companion", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Arc {
        public static final int $stable = 0;
        public static final androidx.compose.animation.core.ArcSpline.Arc.Companion Companion = null;
        private static final float Epsilon = 0.001f;
        private static float[] _ourPercent;
        private float arcDistance;
        private final float arcVelocity;
        private final float ellipseA;
        private final float ellipseB;
        private final float ellipseCenterX;
        private final float ellipseCenterY;
        private final boolean isLinear;
        private final boolean isVertical;
        private final float[] lut;
        private final float oneOverDeltaTime;
        private final float time1;
        private final float time2;
        private float tmpCosAngle;
        private float tmpSinAngle;
        private final float x1;
        private final float x2;
        private final float y1;
        private final float y2;

        /* compiled from: ArcSpline.kt */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/animation/core/ArcSpline$Arc$Companion;", "", "()V", "Epsilon", "", "_ourPercent", "", "ourPercent", "getOurPercent", "()[F", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            public static final /* synthetic */ float[] access$getOurPercent(androidx.compose.animation.core.ArcSpline.Arc.Companion r0) {
                    float[] r0 = r0.getOurPercent()
                    return r0
            }

            private final float[] getOurPercent() {
                    r1 = this;
                    float[] r0 = androidx.compose.animation.core.ArcSpline.Arc.access$get_ourPercent$cp()
                    if (r0 == 0) goto Le
                    float[] r0 = androidx.compose.animation.core.ArcSpline.Arc.access$get_ourPercent$cp()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    return r0
                Le:
                    r0 = 91
                    float[] r0 = new float[r0]
                    androidx.compose.animation.core.ArcSpline.Arc.access$set_ourPercent$cp(r0)
                    float[] r0 = androidx.compose.animation.core.ArcSpline.Arc.access$get_ourPercent$cp()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    return r0
            }
        }

        static {
                androidx.compose.animation.core.ArcSpline$Arc$Companion r0 = new androidx.compose.animation.core.ArcSpline$Arc$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.animation.core.ArcSpline.Arc.Companion = r0
                r0 = 8
                androidx.compose.animation.core.ArcSpline.Arc.$stable = r0
                return
        }

        public Arc(int r9, float r10, float r11, float r12, float r13, float r14, float r15) {
                r8 = this;
                r8.<init>()
                r8.time1 = r10
                r8.time2 = r11
                r8.x1 = r12
                r8.y1 = r13
                r8.x2 = r14
                r8.y2 = r15
                float r0 = r14 - r12
                float r1 = r15 - r13
                r2 = 0
                r3 = 1
                if (r9 == r3) goto L29
                r4 = 4
                r5 = 0
                if (r9 == r4) goto L25
                r4 = 5
                if (r9 == r4) goto L20
            L1e:
                r4 = r2
                goto L2a
            L20:
                int r4 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                if (r4 >= 0) goto L1e
                goto L29
            L25:
                int r4 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                if (r4 <= 0) goto L1e
            L29:
                r4 = r3
            L2a:
                r8.isVertical = r4
                float r5 = (float) r3
                float r6 = r11 - r10
                float r5 = r5 / r6
                r8.oneOverDeltaTime = r5
                r6 = 3
                if (r6 != r9) goto L36
                r2 = r3
            L36:
                r9 = 101(0x65, float:1.42E-43)
                if (r2 != 0) goto L7c
                float r6 = java.lang.Math.abs(r0)
                r7 = 981668463(0x3a83126f, float:0.001)
                int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r6 < 0) goto L7c
                float r6 = java.lang.Math.abs(r1)
                int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r6 >= 0) goto L4e
                goto L7c
            L4e:
                float[] r9 = new float[r9]
                r8.lut = r9
                r9 = -1
                if (r4 == 0) goto L57
                r10 = r9
                goto L58
            L57:
                r10 = r3
            L58:
                float r10 = (float) r10
                float r0 = r0 * r10
                r8.ellipseA = r0
                if (r4 == 0) goto L5f
                goto L60
            L5f:
                r3 = r9
            L60:
                float r9 = (float) r3
                float r1 = r1 * r9
                r8.ellipseB = r1
                if (r4 == 0) goto L68
                r9 = r14
                goto L69
            L68:
                r9 = r12
            L69:
                r8.ellipseCenterX = r9
                if (r4 == 0) goto L6f
                r9 = r13
                goto L70
            L6f:
                r9 = r15
            L70:
                r8.ellipseCenterY = r9
                r8.buildTable(r12, r13, r14, r15)
                float r9 = r8.arcDistance
                float r9 = r9 * r5
                r8.arcVelocity = r9
                r3 = r2
                goto L9b
            L7c:
                double r12 = (double) r1
                double r14 = (double) r0
                double r12 = java.lang.Math.hypot(r12, r14)
                float r12 = (float) r12
                r8.arcDistance = r12
                float r12 = r12 * r5
                r8.arcVelocity = r12
                float r12 = r11 - r10
                float r0 = r0 / r12
                r8.ellipseCenterX = r0
                float r11 = r11 - r10
                float r1 = r1 / r11
                r8.ellipseCenterY = r1
                float[] r9 = new float[r9]
                r8.lut = r9
                r9 = 2143289344(0x7fc00000, float:NaN)
                r8.ellipseA = r9
                r8.ellipseB = r9
            L9b:
                r8.isLinear = r3
                return
        }

        public static final /* synthetic */ float[] access$get_ourPercent$cp() {
                float[] r0 = androidx.compose.animation.core.ArcSpline.Arc._ourPercent
                return r0
        }

        public static final /* synthetic */ void access$set_ourPercent$cp(float[] r0) {
                androidx.compose.animation.core.ArcSpline.Arc._ourPercent = r0
                return
        }

        private final void buildTable(float r12, float r13, float r14, float r15) {
                r11 = this;
                float r14 = r14 - r12
                float r13 = r13 - r15
                androidx.compose.animation.core.ArcSpline$Arc$Companion r12 = androidx.compose.animation.core.ArcSpline.Arc.Companion
                float[] r12 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r12)
                int r12 = r12.length
                r15 = 0
                r0 = 0
                r2 = r15
                r3 = r2
                r4 = r3
                r1 = r0
            Lf:
                if (r1 >= r12) goto L4e
                r5 = 4636033603912859648(0x4056800000000000, double:90.0)
                double r7 = (double) r1
                double r7 = r7 * r5
                androidx.compose.animation.core.ArcSpline$Arc$Companion r5 = androidx.compose.animation.core.ArcSpline.Arc.Companion
                float[] r6 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r5)
                int r6 = r6.length
                int r6 = r6 + (-1)
                double r9 = (double) r6
                double r7 = r7 / r9
                double r6 = java.lang.Math.toRadians(r7)
                float r6 = (float) r6
                double r6 = (double) r6
                double r8 = java.lang.Math.sin(r6)
                float r8 = (float) r8
                double r6 = java.lang.Math.cos(r6)
                float r6 = (float) r6
                float r8 = r8 * r14
                float r6 = r6 * r13
                if (r1 <= 0) goto L49
                float r3 = r8 - r3
                double r9 = (double) r3
                float r3 = r6 - r4
                double r3 = (double) r3
                double r3 = java.lang.Math.hypot(r9, r3)
                float r3 = (float) r3
                float r2 = r2 + r3
                float[] r3 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r5)
                r3[r1] = r2
            L49:
                int r1 = r1 + 1
                r4 = r6
                r3 = r8
                goto Lf
            L4e:
                r11.arcDistance = r2
                androidx.compose.animation.core.ArcSpline$Arc$Companion r12 = androidx.compose.animation.core.ArcSpline.Arc.Companion
                float[] r12 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r12)
                int r12 = r12.length
                r13 = r0
            L58:
                if (r13 >= r12) goto L68
                androidx.compose.animation.core.ArcSpline$Arc$Companion r14 = androidx.compose.animation.core.ArcSpline.Arc.Companion
                float[] r14 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r14)
                r1 = r14[r13]
                float r1 = r1 / r2
                r14[r13] = r1
                int r13 = r13 + 1
                goto L58
            L68:
                float[] r12 = r11.lut
                int r12 = r12.length
            L6b:
                if (r0 >= r12) goto Lc9
                float r13 = (float) r0
                float[] r14 = r11.lut
                int r14 = r14.length
                int r14 = r14 + (-1)
                float r14 = (float) r14
                float r13 = r13 / r14
                androidx.compose.animation.core.ArcSpline$Arc$Companion r14 = androidx.compose.animation.core.ArcSpline.Arc.Companion
                float[] r1 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r14)
                r5 = 6
                r6 = 0
                r3 = 0
                r4 = 0
                r2 = r13
                int r1 = kotlin.collections.ArraysKt.binarySearch$default(r1, r2, r3, r4, r5, r6)
                if (r1 < 0) goto L95
                float[] r13 = r11.lut
                float r1 = (float) r1
                float[] r14 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r14)
                int r14 = r14.length
                int r14 = r14 + (-1)
                float r14 = (float) r14
                float r1 = r1 / r14
                r13[r0] = r1
                goto Lc6
            L95:
                r2 = -1
                if (r1 != r2) goto L9d
                float[] r13 = r11.lut
                r13[r0] = r15
                goto Lc6
            L9d:
                int r1 = -r1
                int r2 = r1 + (-2)
                int r1 = r1 + (-1)
                float r3 = (float) r2
                float[] r4 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r14)
                r4 = r4[r2]
                float r13 = r13 - r4
                float[] r4 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r14)
                r1 = r4[r1]
                float[] r4 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r14)
                r2 = r4[r2]
                float r1 = r1 - r2
                float r13 = r13 / r1
                float r3 = r3 + r13
                float[] r13 = androidx.compose.animation.core.ArcSpline.Arc.Companion.access$getOurPercent(r14)
                int r13 = r13.length
                int r13 = r13 + (-1)
                float r13 = (float) r13
                float r3 = r3 / r13
                float[] r13 = r11.lut
                r13[r0] = r3
            Lc6:
                int r0 = r0 + 1
                goto L6b
            Lc9:
                return
        }

        private final float lookup(float r4) {
                r3 = this;
                r0 = 0
                int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r1 > 0) goto L6
                return r0
            L6:
                r0 = 1065353216(0x3f800000, float:1.0)
                int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r1 < 0) goto Ld
                return r0
            Ld:
                float[] r0 = r3.lut
                int r1 = r0.length
                int r1 = r1 + (-1)
                float r1 = (float) r1
                float r4 = r4 * r1
                int r1 = (int) r4
                float r2 = (float) r1
                float r4 = r4 - r2
                r2 = r0[r1]
                int r1 = r1 + 1
                r0 = r0[r1]
                float r0 = r0 - r2
                float r4 = r4 * r0
                float r2 = r2 + r4
                return r2
        }

        public final float calcDX() {
                r7 = this;
                float r0 = r7.ellipseA
                float r1 = r7.tmpCosAngle
                float r0 = r0 * r1
                float r1 = r7.ellipseB
                float r1 = -r1
                float r2 = r7.tmpSinAngle
                float r1 = r1 * r2
                float r2 = r7.arcVelocity
                double r3 = (double) r0
                double r5 = (double) r1
                double r3 = java.lang.Math.hypot(r3, r5)
                float r1 = (float) r3
                float r2 = r2 / r1
                boolean r1 = r7.isVertical
                if (r1 == 0) goto L1a
                float r0 = -r0
            L1a:
                float r0 = r0 * r2
                return r0
        }

        public final float calcDY() {
                r7 = this;
                float r0 = r7.ellipseA
                float r1 = r7.tmpCosAngle
                float r0 = r0 * r1
                float r1 = r7.ellipseB
                float r1 = -r1
                float r2 = r7.tmpSinAngle
                float r1 = r1 * r2
                float r2 = r7.arcVelocity
                double r3 = (double) r0
                double r5 = (double) r1
                double r3 = java.lang.Math.hypot(r3, r5)
                float r0 = (float) r3
                float r2 = r2 / r0
                boolean r0 = r7.isVertical
                if (r0 == 0) goto L1c
                float r0 = -r1
                float r0 = r0 * r2
                goto L1e
            L1c:
                float r0 = r1 * r2
            L1e:
                return r0
        }

        public final float calcX() {
                r3 = this;
                float r0 = r3.ellipseCenterX
                float r1 = r3.ellipseA
                float r2 = r3.tmpSinAngle
                float r1 = r1 * r2
                float r0 = r0 + r1
                return r0
        }

        public final float calcY() {
                r3 = this;
                float r0 = r3.ellipseCenterY
                float r1 = r3.ellipseB
                float r2 = r3.tmpCosAngle
                float r1 = r1 * r2
                float r0 = r0 + r1
                return r0
        }

        public final float getLinearDX() {
                r1 = this;
                float r0 = r1.ellipseCenterX
                return r0
        }

        public final float getLinearDY() {
                r1 = this;
                float r0 = r1.ellipseCenterY
                return r0
        }

        public final float getLinearX(float r3) {
                r2 = this;
                float r0 = r2.time1
                float r3 = r3 - r0
                float r0 = r2.oneOverDeltaTime
                float r3 = r3 * r0
                float r0 = r2.x1
                float r1 = r2.x2
                float r1 = r1 - r0
                float r3 = r3 * r1
                float r0 = r0 + r3
                return r0
        }

        public final float getLinearY(float r3) {
                r2 = this;
                float r0 = r2.time1
                float r3 = r3 - r0
                float r0 = r2.oneOverDeltaTime
                float r3 = r3 * r0
                float r0 = r2.y1
                float r1 = r2.y2
                float r1 = r1 - r0
                float r3 = r3 * r1
                float r0 = r0 + r3
                return r0
        }

        public final float getTime1() {
                r1 = this;
                float r0 = r1.time1
                return r0
        }

        public final float getTime2() {
                r1 = this;
                float r0 = r1.time2
                return r0
        }

        public final boolean isLinear() {
                r1 = this;
                boolean r0 = r1.isLinear
                return r0
        }

        public final void setPoint(float r5) {
                r4 = this;
                boolean r0 = r4.isVertical
                if (r0 == 0) goto L8
                float r0 = r4.time2
                float r0 = r0 - r5
                goto Lc
            L8:
                float r0 = r4.time1
                float r0 = r5 - r0
            Lc:
                float r5 = r4.oneOverDeltaTime
                float r0 = r0 * r5
                r5 = 1070141403(0x3fc90fdb, float:1.5707964)
                float r0 = r4.lookup(r0)
                float r0 = r0 * r5
                double r0 = (double) r0
                double r2 = java.lang.Math.sin(r0)
                float r5 = (float) r2
                r4.tmpSinAngle = r5
                double r0 = java.lang.Math.cos(r0)
                float r5 = (float) r0
                r4.tmpCosAngle = r5
                return
        }
    }

    /* compiled from: ArcSpline.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/animation/core/ArcSpline$Companion;", "", "()V", "ArcAbove", "", "ArcBelow", "ArcStartFlip", "ArcStartHorizontal", "ArcStartLinear", "ArcStartVertical", "DownArc", "StartHorizontal", "StartLinear", "StartVertical", "UpArc", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
    }

    static {
            androidx.compose.animation.core.ArcSpline$Companion r0 = new androidx.compose.animation.core.ArcSpline$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.animation.core.ArcSpline.Companion = r0
            r0 = 8
            androidx.compose.animation.core.ArcSpline.$stable = r0
            return
    }

    public ArcSpline(int[] r24, float[] r25, float[][] r26) {
            r23 = this;
            r0 = r23
            r1 = r25
            r23.<init>()
            r2 = 1
            r0.isExtrapolate = r2
            int r3 = r1.length
            int r3 = r3 - r2
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = new androidx.compose.animation.core.ArcSpline.Arc[r3]
            r5 = 0
            r7 = r2
            r8 = r7
            r6 = r5
        L12:
            if (r6 >= r3) goto L6b
            r9 = r24[r6]
            r10 = 3
            r11 = 2
            if (r9 == 0) goto L2e
            if (r9 == r2) goto L2b
            if (r9 == r11) goto L29
            if (r9 == r10) goto L27
            r10 = 4
            if (r9 == r10) goto L2e
            r10 = 5
            if (r9 == r10) goto L2e
            goto L2f
        L27:
            if (r7 != r2) goto L2b
        L29:
            r7 = r11
            goto L2c
        L2b:
            r7 = r2
        L2c:
            r8 = r7
            goto L2f
        L2e:
            r8 = r10
        L2f:
            r9 = r26[r6]
            int r10 = r9.length
            int r10 = r10 / r11
            int r9 = r9.length
            int r9 = r9 % r11
            int r10 = r10 + r9
            androidx.compose.animation.core.ArcSpline$Arc[] r9 = new androidx.compose.animation.core.ArcSpline.Arc[r10]
            r11 = r5
        L39:
            if (r11 >= r10) goto L66
            int r12 = r11 * 2
            androidx.compose.animation.core.ArcSpline$Arc r20 = new androidx.compose.animation.core.ArcSpline$Arc
            r14 = r1[r6]
            int r13 = r6 + 1
            r15 = r1[r13]
            r16 = r26[r6]
            r17 = r16[r12]
            int r18 = r12 + 1
            r19 = r16[r18]
            r13 = r26[r13]
            r21 = r13[r12]
            r22 = r13[r18]
            r12 = r20
            r13 = r8
            r16 = r17
            r17 = r19
            r18 = r21
            r19 = r22
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r9[r11] = r20
            int r11 = r11 + 1
            goto L39
        L66:
            r4[r6] = r9
            int r6 = r6 + 1
            goto L12
        L6b:
            r0.arcs = r4
            return
    }

    public final void getPos(float r9, float[] r10) {
            r8 = this;
            boolean r0 = r8.isExtrapolate
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Le0
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            r0 = r0[r2]
            r0 = r0[r2]
            float r0 = r0.getTime1()
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 < 0) goto L27
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            r3 = r0
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r3 = r3.length
            int r3 = r3 - r1
            r0 = r0[r3]
            r0 = r0[r2]
            float r0 = r0.getTime2()
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L11a
        L27:
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            r3 = r0
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r3 = r3.length
            int r3 = r3 - r1
            r0 = r0[r3]
            r0 = r0[r2]
            float r0 = r0.getTime2()
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4f
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            r3 = r0
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r3 = r3.length
            int r3 = r3 - r1
            r4 = r0
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r4 = r4.length
            int r4 = r4 - r1
            r0 = r0[r4]
            r0 = r0[r2]
            float r0 = r0.getTime2()
            goto L5a
        L4f:
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            r0 = r0[r2]
            r0 = r0[r2]
            float r0 = r0.getTime1()
            r3 = r2
        L5a:
            float r9 = r9 - r0
            r1 = r2
        L5c:
            int r4 = r10.length
            if (r2 >= r4) goto Ldf
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r1]
            boolean r4 = r4.isLinear()
            if (r4 == 0) goto L9e
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r1]
            float r4 = r4.getLinearX(r0)
            androidx.compose.animation.core.ArcSpline$Arc[][] r5 = r8.arcs
            r5 = r5[r3]
            r5 = r5[r1]
            float r5 = r5.getLinearDX()
            float r5 = r5 * r9
            float r4 = r4 + r5
            r10[r2] = r4
            int r4 = r2 + 1
            androidx.compose.animation.core.ArcSpline$Arc[][] r5 = r8.arcs
            r5 = r5[r3]
            r5 = r5[r1]
            float r5 = r5.getLinearY(r0)
            androidx.compose.animation.core.ArcSpline$Arc[][] r6 = r8.arcs
            r6 = r6[r3]
            r6 = r6[r1]
            float r6 = r6.getLinearDY()
            float r6 = r6 * r9
            float r5 = r5 + r6
            r10[r4] = r5
            goto Ld9
        L9e:
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r1]
            r4.setPoint(r0)
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r1]
            float r4 = r4.calcX()
            androidx.compose.animation.core.ArcSpline$Arc[][] r5 = r8.arcs
            r5 = r5[r3]
            r5 = r5[r1]
            float r5 = r5.calcDX()
            float r5 = r5 * r9
            float r4 = r4 + r5
            r10[r2] = r4
            int r4 = r2 + 1
            androidx.compose.animation.core.ArcSpline$Arc[][] r5 = r8.arcs
            r5 = r5[r3]
            r5 = r5[r1]
            float r5 = r5.calcY()
            androidx.compose.animation.core.ArcSpline$Arc[][] r6 = r8.arcs
            r6 = r6[r3]
            r6 = r6[r1]
            float r6 = r6.calcDY()
            float r6 = r6 * r9
            float r5 = r5 + r6
            r10[r4] = r5
        Ld9:
            int r2 = r2 + 2
            int r1 = r1 + 1
            goto L5c
        Ldf:
            return
        Le0:
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            r0 = r0[r2]
            r0 = r0[r2]
            float r0 = r0.getTime1()
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lf8
            androidx.compose.animation.core.ArcSpline$Arc[][] r9 = r8.arcs
            r9 = r9[r2]
            r9 = r9[r2]
            float r9 = r9.getTime1()
        Lf8:
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            r3 = r0
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r3 = r3.length
            int r3 = r3 - r1
            r0 = r0[r3]
            r0 = r0[r2]
            float r0 = r0.getTime2()
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L11a
            androidx.compose.animation.core.ArcSpline$Arc[][] r9 = r8.arcs
            r0 = r9
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r0 = r0.length
            int r0 = r0 - r1
            r9 = r9[r0]
            r9 = r9[r2]
            float r9 = r9.getTime2()
        L11a:
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r0 = r0.length
            r3 = r2
            r4 = r3
        L121:
            if (r3 >= r0) goto L18c
            r5 = r2
            r6 = r5
        L125:
            int r7 = r10.length
            if (r5 >= r7) goto L186
            androidx.compose.animation.core.ArcSpline$Arc[][] r7 = r8.arcs
            r7 = r7[r3]
            r7 = r7[r6]
            float r7 = r7.getTime2()
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 > 0) goto L181
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r6]
            boolean r4 = r4.isLinear()
            if (r4 == 0) goto L15d
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r6]
            float r4 = r4.getLinearX(r9)
            r10[r5] = r4
            int r4 = r5 + 1
            androidx.compose.animation.core.ArcSpline$Arc[][] r7 = r8.arcs
            r7 = r7[r3]
            r7 = r7[r6]
            float r7 = r7.getLinearY(r9)
            r10[r4] = r7
            goto L180
        L15d:
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r6]
            r4.setPoint(r9)
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r6]
            float r4 = r4.calcX()
            r10[r5] = r4
            int r4 = r5 + 1
            androidx.compose.animation.core.ArcSpline$Arc[][] r7 = r8.arcs
            r7 = r7[r3]
            r7 = r7[r6]
            float r7 = r7.calcY()
            r10[r4] = r7
        L180:
            r4 = r1
        L181:
            int r5 = r5 + 2
            int r6 = r6 + 1
            goto L125
        L186:
            if (r4 == 0) goto L189
            return
        L189:
            int r3 = r3 + 1
            goto L121
        L18c:
            return
    }

    public final void getSlope(float r9, float[] r10) {
            r8 = this;
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            r1 = 0
            r0 = r0[r1]
            r0 = r0[r1]
            float r0 = r0.getTime1()
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r2 = 1
            if (r0 >= 0) goto L1b
            androidx.compose.animation.core.ArcSpline$Arc[][] r9 = r8.arcs
            r9 = r9[r1]
            r9 = r9[r1]
            float r9 = r9.getTime1()
            goto L3d
        L1b:
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            r3 = r0
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r3 = r3.length
            int r3 = r3 - r2
            r0 = r0[r3]
            r0 = r0[r1]
            float r0 = r0.getTime2()
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3d
            androidx.compose.animation.core.ArcSpline$Arc[][] r9 = r8.arcs
            r0 = r9
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r0 = r0.length
            int r0 = r0 - r2
            r9 = r9[r0]
            r9 = r9[r1]
            float r9 = r9.getTime2()
        L3d:
            androidx.compose.animation.core.ArcSpline$Arc[][] r0 = r8.arcs
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r0 = r0.length
            r3 = r1
            r4 = r3
        L44:
            if (r3 >= r0) goto Laf
            r5 = r1
            r6 = r5
        L48:
            int r7 = r10.length
            if (r5 >= r7) goto La9
            androidx.compose.animation.core.ArcSpline$Arc[][] r7 = r8.arcs
            r7 = r7[r3]
            r7 = r7[r6]
            float r7 = r7.getTime2()
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 > 0) goto La4
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r6]
            boolean r4 = r4.isLinear()
            if (r4 == 0) goto L80
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r6]
            float r4 = r4.getLinearDX()
            r10[r5] = r4
            int r4 = r5 + 1
            androidx.compose.animation.core.ArcSpline$Arc[][] r7 = r8.arcs
            r7 = r7[r3]
            r7 = r7[r6]
            float r7 = r7.getLinearDY()
            r10[r4] = r7
            goto La3
        L80:
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r6]
            r4.setPoint(r9)
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = r8.arcs
            r4 = r4[r3]
            r4 = r4[r6]
            float r4 = r4.calcDX()
            r10[r5] = r4
            int r4 = r5 + 1
            androidx.compose.animation.core.ArcSpline$Arc[][] r7 = r8.arcs
            r7 = r7[r3]
            r7 = r7[r6]
            float r7 = r7.calcDY()
            r10[r4] = r7
        La3:
            r4 = r2
        La4:
            int r5 = r5 + 2
            int r6 = r6 + 1
            goto L48
        La9:
            if (r4 == 0) goto Lac
            return
        Lac:
            int r3 = r3 + 1
            goto L44
        Laf:
            return
    }
}
