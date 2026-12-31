package androidx.compose.ui.graphics.drawscope;
/* compiled from: DrawScope.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0019\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/Stroke;", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "width", "", "miter", "cap", "Landroidx/compose/ui/graphics/StrokeCap;", "join", "Landroidx/compose/ui/graphics/StrokeJoin;", "pathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "(FFIILandroidx/compose/ui/graphics/PathEffect;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCap-KaPHkGw", "()I", "I", "getJoin-LxFBmk8", "getMiter", "()F", "getPathEffect", "()Landroidx/compose/ui/graphics/PathEffect;", "getWidth", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Stroke extends androidx.compose.ui.graphics.drawscope.DrawStyle {
    public static final androidx.compose.ui.graphics.drawscope.Stroke.Companion Companion = null;
    private static final int DefaultCap = 0;
    private static final int DefaultJoin = 0;
    public static final float DefaultMiter = 4.0f;
    public static final float HairlineWidth = 0.0f;
    private final int cap;
    private final int join;
    private final float miter;
    private final androidx.compose.ui.graphics.PathEffect pathEffect;
    private final float width;

    /* compiled from: DrawScope.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\n\u0010\u0006R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/Stroke$Companion;", "", "()V", "DefaultCap", "Landroidx/compose/ui/graphics/StrokeCap;", "getDefaultCap-KaPHkGw", "()I", "I", "DefaultJoin", "Landroidx/compose/ui/graphics/StrokeJoin;", "getDefaultJoin-LxFBmk8", "DefaultMiter", "", "HairlineWidth", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getDefaultCap-KaPHkGw  reason: not valid java name */
        public final int m4467getDefaultCapKaPHkGw() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.drawscope.Stroke.access$getDefaultCap$cp()
                return r0
        }

        /* renamed from: getDefaultJoin-LxFBmk8  reason: not valid java name */
        public final int m4468getDefaultJoinLxFBmk8() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.drawscope.Stroke.access$getDefaultJoin$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.drawscope.Stroke$Companion r0 = new androidx.compose.ui.graphics.drawscope.Stroke$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.drawscope.Stroke.Companion = r0
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r0 = r0.m4193getButtKaPHkGw()
            androidx.compose.ui.graphics.drawscope.Stroke.DefaultCap = r0
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r0 = r0.m4204getMiterLxFBmk8()
            androidx.compose.ui.graphics.drawscope.Stroke.DefaultJoin = r0
            return
    }

    private Stroke(float r2, float r3, int r4, int r5, androidx.compose.ui.graphics.PathEffect r6) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.width = r2
            r1.miter = r3
            r1.cap = r4
            r1.join = r5
            r1.pathEffect = r6
            return
    }

    public /* synthetic */ Stroke(float r8, float r9, int r10, int r11, androidx.compose.ui.graphics.PathEffect r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 1
            if (r14 == 0) goto L5
            r8 = 0
        L5:
            r1 = r8
            r8 = r13 & 2
            if (r8 == 0) goto Lc
            r9 = 1082130432(0x40800000, float:4.0)
        Lc:
            r2 = r9
            r8 = r13 & 4
            if (r8 == 0) goto L13
            int r10 = androidx.compose.ui.graphics.drawscope.Stroke.DefaultCap
        L13:
            r3 = r10
            r8 = r13 & 8
            if (r8 == 0) goto L1a
            int r11 = androidx.compose.ui.graphics.drawscope.Stroke.DefaultJoin
        L1a:
            r4 = r11
            r8 = r13 & 16
            if (r8 == 0) goto L20
            r12 = 0
        L20:
            r5 = r12
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ Stroke(float r1, float r2, int r3, int r4, androidx.compose.ui.graphics.PathEffect r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ int access$getDefaultCap$cp() {
            int r0 = androidx.compose.ui.graphics.drawscope.Stroke.DefaultCap
            return r0
    }

    public static final /* synthetic */ int access$getDefaultJoin$cp() {
            int r0 = androidx.compose.ui.graphics.drawscope.Stroke.DefaultJoin
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.graphics.drawscope.Stroke
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float r1 = r4.width
            androidx.compose.ui.graphics.drawscope.Stroke r5 = (androidx.compose.ui.graphics.drawscope.Stroke) r5
            float r3 = r5.width
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L3e
            float r1 = r4.miter
            float r3 = r5.miter
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L3e
            int r1 = r4.cap
            int r3 = r5.cap
            boolean r1 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r1, r3)
            if (r1 != 0) goto L27
            return r2
        L27:
            int r1 = r4.join
            int r3 = r5.join
            boolean r1 = androidx.compose.ui.graphics.StrokeJoin.m4199equalsimpl0(r1, r3)
            if (r1 != 0) goto L32
            return r2
        L32:
            androidx.compose.ui.graphics.PathEffect r1 = r4.pathEffect
            androidx.compose.ui.graphics.PathEffect r5 = r5.pathEffect
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L3d
            return r2
        L3d:
            return r0
        L3e:
            return r2
    }

    /* renamed from: getCap-KaPHkGw  reason: not valid java name */
    public final int m4465getCapKaPHkGw() {
            r1 = this;
            int r0 = r1.cap
            return r0
    }

    /* renamed from: getJoin-LxFBmk8  reason: not valid java name */
    public final int m4466getJoinLxFBmk8() {
            r1 = this;
            int r0 = r1.join
            return r0
    }

    public final float getMiter() {
            r1 = this;
            float r0 = r1.miter
            return r0
    }

    public final androidx.compose.ui.graphics.PathEffect getPathEffect() {
            r1 = this;
            androidx.compose.ui.graphics.PathEffect r0 = r1.pathEffect
            return r0
    }

    public final float getWidth() {
            r1 = this;
            float r0 = r1.width
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.width
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.miter
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.cap
            int r1 = androidx.compose.ui.graphics.StrokeCap.m4190hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.join
            int r1 = androidx.compose.ui.graphics.StrokeJoin.m4200hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.PathEffect r1 = r2.pathEffect
            if (r1 == 0) goto L2c
            int r1 = r1.hashCode()
            goto L2d
        L2c:
            r1 = 0
        L2d:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Stroke(width="
            r0.<init>(r1)
            float r1 = r2.width
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", miter="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.miter
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", cap="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.cap
            java.lang.String r1 = androidx.compose.ui.graphics.StrokeCap.m4191toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", join="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.join
            java.lang.String r1 = androidx.compose.ui.graphics.StrokeJoin.m4201toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", pathEffect="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.PathEffect r1 = r2.pathEffect
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
