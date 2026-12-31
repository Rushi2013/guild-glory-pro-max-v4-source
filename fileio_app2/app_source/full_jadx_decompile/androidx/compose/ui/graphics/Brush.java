package androidx.compose.ui.graphics;
/* compiled from: Brush.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u00020\u0004X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u0012\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/Brush;", "", "()V", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "()J", "J", "applyTo", "", "size", "p", "Landroidx/compose/ui/graphics/Paint;", "alpha", "", "applyTo-Pq9zytI", "(JLandroidx/compose/ui/graphics/Paint;F)V", "Companion", "Landroidx/compose/ui/graphics/ShaderBrush;", "Landroidx/compose/ui/graphics/SolidColor;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class Brush {
    public static final androidx.compose.ui.graphics.Brush.Companion Companion = null;
    private final long intrinsicSize;

    /* compiled from: Brush.kt */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\\\u0010\u0003\u001a\u00020\u00042*\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006\"\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ>\u0010\u0003\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0012J\\\u0010\u0013\u001a\u00020\u00042*\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006\"\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J>\u0010\u0013\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0019J\\\u0010\u001a\u001a\u00020\u00042*\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006\"\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ>\u0010\u001a\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001fJH\u0010 \u001a\u00020\u00042*\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006\"\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J*\u0010 \u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010#J\\\u0010$\u001a\u00020\u00042*\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006\"\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010%\u001a\u00020\b2\b\b\u0002\u0010&\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010\u000fJ>\u0010$\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\b\b\u0002\u0010%\u001a\u00020\b2\b\b\u0002\u0010&\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"Landroidx/compose/ui/graphics/Brush$Companion;", "", "()V", "horizontalGradient", "Landroidx/compose/ui/graphics/Brush;", "colorStops", "", "Lkotlin/Pair;", "", "Landroidx/compose/ui/graphics/Color;", "startX", "endX", "tileMode", "Landroidx/compose/ui/graphics/TileMode;", "horizontalGradient-8A-3gB4", "([Lkotlin/Pair;FFI)Landroidx/compose/ui/graphics/Brush;", "colors", "", "(Ljava/util/List;FFI)Landroidx/compose/ui/graphics/Brush;", "linearGradient", "start", "Landroidx/compose/ui/geometry/Offset;", "end", "linearGradient-mHitzGk", "([Lkotlin/Pair;JJI)Landroidx/compose/ui/graphics/Brush;", "(Ljava/util/List;JJI)Landroidx/compose/ui/graphics/Brush;", "radialGradient", "center", "radius", "radialGradient-P_Vx-Ks", "([Lkotlin/Pair;JFI)Landroidx/compose/ui/graphics/Brush;", "(Ljava/util/List;JFI)Landroidx/compose/ui/graphics/Brush;", "sweepGradient", "sweepGradient-Uv8p0NA", "([Lkotlin/Pair;J)Landroidx/compose/ui/graphics/Brush;", "(Ljava/util/List;J)Landroidx/compose/ui/graphics/Brush;", "verticalGradient", "startY", "endY", "verticalGradient-8A-3gB4", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: horizontalGradient-8A-3gB4$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.Brush m3789horizontalGradient8A3gB4$default(androidx.compose.ui.graphics.Brush.Companion r0, java.util.List r1, float r2, float r3, int r4, int r5, java.lang.Object r6) {
                r6 = r5 & 2
                if (r6 == 0) goto L5
                r2 = 0
            L5:
                r6 = r5 & 4
                if (r6 == 0) goto Lb
                r3 = 2139095040(0x7f800000, float:Infinity)
            Lb:
                r5 = r5 & 8
                if (r5 == 0) goto L15
                androidx.compose.ui.graphics.TileMode$Companion r4 = androidx.compose.ui.graphics.TileMode.Companion
                int r4 = r4.m4213getClamp3opZhB0()
            L15:
                androidx.compose.ui.graphics.Brush r0 = r0.m3799horizontalGradient8A3gB4(r1, r2, r3, r4)
                return r0
        }

        /* renamed from: horizontalGradient-8A-3gB4$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.Brush m3790horizontalGradient8A3gB4$default(androidx.compose.ui.graphics.Brush.Companion r0, kotlin.Pair[] r1, float r2, float r3, int r4, int r5, java.lang.Object r6) {
                r6 = r5 & 2
                if (r6 == 0) goto L5
                r2 = 0
            L5:
                r6 = r5 & 4
                if (r6 == 0) goto Lb
                r3 = 2139095040(0x7f800000, float:Infinity)
            Lb:
                r5 = r5 & 8
                if (r5 == 0) goto L15
                androidx.compose.ui.graphics.TileMode$Companion r4 = androidx.compose.ui.graphics.TileMode.Companion
                int r4 = r4.m4213getClamp3opZhB0()
            L15:
                androidx.compose.ui.graphics.Brush r0 = r0.m3800horizontalGradient8A3gB4(r1, r2, r3, r4)
                return r0
        }

        /* renamed from: linearGradient-mHitzGk$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.Brush m3791linearGradientmHitzGk$default(androidx.compose.ui.graphics.Brush.Companion r7, java.util.List r8, long r9, long r11, int r13, int r14, java.lang.Object r15) {
                r15 = r14 & 2
                if (r15 == 0) goto La
                androidx.compose.ui.geometry.Offset$Companion r9 = androidx.compose.ui.geometry.Offset.Companion
                long r9 = r9.m3615getZeroF1C5BW0()
            La:
                r2 = r9
                r9 = r14 & 4
                if (r9 == 0) goto L15
                androidx.compose.ui.geometry.Offset$Companion r9 = androidx.compose.ui.geometry.Offset.Companion
                long r11 = r9.m3613getInfiniteF1C5BW0()
            L15:
                r4 = r11
                r9 = r14 & 8
                if (r9 == 0) goto L20
                androidx.compose.ui.graphics.TileMode$Companion r9 = androidx.compose.ui.graphics.TileMode.Companion
                int r13 = r9.m4213getClamp3opZhB0()
            L20:
                r6 = r13
                r0 = r7
                r1 = r8
                androidx.compose.ui.graphics.Brush r7 = r0.m3801linearGradientmHitzGk(r1, r2, r4, r6)
                return r7
        }

        /* renamed from: linearGradient-mHitzGk$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.Brush m3792linearGradientmHitzGk$default(androidx.compose.ui.graphics.Brush.Companion r7, kotlin.Pair[] r8, long r9, long r11, int r13, int r14, java.lang.Object r15) {
                r15 = r14 & 2
                if (r15 == 0) goto La
                androidx.compose.ui.geometry.Offset$Companion r9 = androidx.compose.ui.geometry.Offset.Companion
                long r9 = r9.m3615getZeroF1C5BW0()
            La:
                r2 = r9
                r9 = r14 & 4
                if (r9 == 0) goto L15
                androidx.compose.ui.geometry.Offset$Companion r9 = androidx.compose.ui.geometry.Offset.Companion
                long r11 = r9.m3613getInfiniteF1C5BW0()
            L15:
                r4 = r11
                r9 = r14 & 8
                if (r9 == 0) goto L20
                androidx.compose.ui.graphics.TileMode$Companion r9 = androidx.compose.ui.graphics.TileMode.Companion
                int r13 = r9.m4213getClamp3opZhB0()
            L20:
                r6 = r13
                r0 = r7
                r1 = r8
                androidx.compose.ui.graphics.Brush r7 = r0.m3802linearGradientmHitzGk(r1, r2, r4, r6)
                return r7
        }

        /* renamed from: radialGradient-P_Vx-Ks$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.Brush m3793radialGradientP_VxKs$default(androidx.compose.ui.graphics.Brush.Companion r6, java.util.List r7, long r8, float r10, int r11, int r12, java.lang.Object r13) {
                r13 = r12 & 2
                if (r13 == 0) goto La
                androidx.compose.ui.geometry.Offset$Companion r8 = androidx.compose.ui.geometry.Offset.Companion
                long r8 = r8.m3614getUnspecifiedF1C5BW0()
            La:
                r2 = r8
                r8 = r12 & 4
                if (r8 == 0) goto L11
                r10 = 2139095040(0x7f800000, float:Infinity)
            L11:
                r4 = r10
                r8 = r12 & 8
                if (r8 == 0) goto L1c
                androidx.compose.ui.graphics.TileMode$Companion r8 = androidx.compose.ui.graphics.TileMode.Companion
                int r11 = r8.m4213getClamp3opZhB0()
            L1c:
                r5 = r11
                r0 = r6
                r1 = r7
                androidx.compose.ui.graphics.Brush r6 = r0.m3803radialGradientP_VxKs(r1, r2, r4, r5)
                return r6
        }

        /* renamed from: radialGradient-P_Vx-Ks$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.Brush m3794radialGradientP_VxKs$default(androidx.compose.ui.graphics.Brush.Companion r6, kotlin.Pair[] r7, long r8, float r10, int r11, int r12, java.lang.Object r13) {
                r13 = r12 & 2
                if (r13 == 0) goto La
                androidx.compose.ui.geometry.Offset$Companion r8 = androidx.compose.ui.geometry.Offset.Companion
                long r8 = r8.m3614getUnspecifiedF1C5BW0()
            La:
                r2 = r8
                r8 = r12 & 4
                if (r8 == 0) goto L11
                r10 = 2139095040(0x7f800000, float:Infinity)
            L11:
                r4 = r10
                r8 = r12 & 8
                if (r8 == 0) goto L1c
                androidx.compose.ui.graphics.TileMode$Companion r8 = androidx.compose.ui.graphics.TileMode.Companion
                int r11 = r8.m4213getClamp3opZhB0()
            L1c:
                r5 = r11
                r0 = r6
                r1 = r7
                androidx.compose.ui.graphics.Brush r6 = r0.m3804radialGradientP_VxKs(r1, r2, r4, r5)
                return r6
        }

        /* renamed from: sweepGradient-Uv8p0NA$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.Brush m3795sweepGradientUv8p0NA$default(androidx.compose.ui.graphics.Brush.Companion r0, java.util.List r1, long r2, int r4, java.lang.Object r5) {
                r4 = r4 & 2
                if (r4 == 0) goto La
                androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
                long r2 = r2.m3614getUnspecifiedF1C5BW0()
            La:
                androidx.compose.ui.graphics.Brush r0 = r0.m3805sweepGradientUv8p0NA(r1, r2)
                return r0
        }

        /* renamed from: sweepGradient-Uv8p0NA$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.Brush m3796sweepGradientUv8p0NA$default(androidx.compose.ui.graphics.Brush.Companion r0, kotlin.Pair[] r1, long r2, int r4, java.lang.Object r5) {
                r4 = r4 & 2
                if (r4 == 0) goto La
                androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
                long r2 = r2.m3614getUnspecifiedF1C5BW0()
            La:
                androidx.compose.ui.graphics.Brush r0 = r0.m3806sweepGradientUv8p0NA(r1, r2)
                return r0
        }

        /* renamed from: verticalGradient-8A-3gB4$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.Brush m3797verticalGradient8A3gB4$default(androidx.compose.ui.graphics.Brush.Companion r0, java.util.List r1, float r2, float r3, int r4, int r5, java.lang.Object r6) {
                r6 = r5 & 2
                if (r6 == 0) goto L5
                r2 = 0
            L5:
                r6 = r5 & 4
                if (r6 == 0) goto Lb
                r3 = 2139095040(0x7f800000, float:Infinity)
            Lb:
                r5 = r5 & 8
                if (r5 == 0) goto L15
                androidx.compose.ui.graphics.TileMode$Companion r4 = androidx.compose.ui.graphics.TileMode.Companion
                int r4 = r4.m4213getClamp3opZhB0()
            L15:
                androidx.compose.ui.graphics.Brush r0 = r0.m3807verticalGradient8A3gB4(r1, r2, r3, r4)
                return r0
        }

        /* renamed from: verticalGradient-8A-3gB4$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.Brush m3798verticalGradient8A3gB4$default(androidx.compose.ui.graphics.Brush.Companion r0, kotlin.Pair[] r1, float r2, float r3, int r4, int r5, java.lang.Object r6) {
                r6 = r5 & 2
                if (r6 == 0) goto L5
                r2 = 0
            L5:
                r6 = r5 & 4
                if (r6 == 0) goto Lb
                r3 = 2139095040(0x7f800000, float:Infinity)
            Lb:
                r5 = r5 & 8
                if (r5 == 0) goto L15
                androidx.compose.ui.graphics.TileMode$Companion r4 = androidx.compose.ui.graphics.TileMode.Companion
                int r4 = r4.m4213getClamp3opZhB0()
            L15:
                androidx.compose.ui.graphics.Brush r0 = r0.m3808verticalGradient8A3gB4(r1, r2, r3, r4)
                return r0
        }

        /* renamed from: horizontalGradient-8A-3gB4  reason: not valid java name */
        public final androidx.compose.ui.graphics.Brush m3799horizontalGradient8A3gB4(java.util.List<androidx.compose.ui.graphics.Color> r9, float r10, float r11, int r12) {
                r8 = this;
                r0 = 0
                long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r10, r0)
                long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r11, r0)
                r1 = r8
                r2 = r9
                r7 = r12
                androidx.compose.ui.graphics.Brush r9 = r1.m3801linearGradientmHitzGk(r2, r3, r5, r7)
                return r9
        }

        /* renamed from: horizontalGradient-8A-3gB4  reason: not valid java name */
        public final androidx.compose.ui.graphics.Brush m3800horizontalGradient8A3gB4(kotlin.Pair<java.lang.Float, androidx.compose.ui.graphics.Color>[] r8, float r9, float r10, int r11) {
                r7 = this;
                int r0 = r8.length
                java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r0)
                r1 = r8
                kotlin.Pair[] r1 = (kotlin.Pair[]) r1
                r8 = 0
                long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r9, r8)
                long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r10, r8)
                r0 = r7
                r6 = r11
                androidx.compose.ui.graphics.Brush r8 = r0.m3802linearGradientmHitzGk(r1, r2, r4, r6)
                return r8
        }

        /* renamed from: linearGradient-mHitzGk  reason: not valid java name */
        public final androidx.compose.ui.graphics.Brush m3801linearGradientmHitzGk(java.util.List<androidx.compose.ui.graphics.Color> r11, long r12, long r14, int r16) {
                r10 = this;
                androidx.compose.ui.graphics.LinearGradient r9 = new androidx.compose.ui.graphics.LinearGradient
                r2 = 0
                r8 = 0
                r0 = r9
                r1 = r11
                r3 = r12
                r5 = r14
                r7 = r16
                r0.<init>(r1, r2, r3, r5, r7, r8)
                androidx.compose.ui.graphics.Brush r9 = (androidx.compose.ui.graphics.Brush) r9
                return r9
        }

        /* renamed from: linearGradient-mHitzGk  reason: not valid java name */
        public final androidx.compose.ui.graphics.Brush m3802linearGradientmHitzGk(kotlin.Pair<java.lang.Float, androidx.compose.ui.graphics.Color>[] r15, long r16, long r18, int r20) {
                r14 = this;
                r0 = r15
                int r1 = r0.length
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>(r1)
                r3 = 0
                r4 = r3
            L9:
                if (r4 >= r1) goto L21
                r5 = r0[r4]
                java.lang.Object r5 = r5.getSecond()
                androidx.compose.ui.graphics.Color r5 = (androidx.compose.ui.graphics.Color) r5
                long r5 = r5.m3850unboximpl()
                androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
                r2.add(r5)
                int r4 = r4 + 1
                goto L9
            L21:
                r6 = r2
                java.util.List r6 = (java.util.List) r6
                int r1 = r0.length
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>(r1)
            L2a:
                if (r3 >= r1) goto L42
                r4 = r0[r3]
                java.lang.Object r4 = r4.getFirst()
                java.lang.Number r4 = (java.lang.Number) r4
                float r4 = r4.floatValue()
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r2.add(r4)
                int r3 = r3 + 1
                goto L2a
            L42:
                r7 = r2
                java.util.List r7 = (java.util.List) r7
                androidx.compose.ui.graphics.LinearGradient r0 = new androidx.compose.ui.graphics.LinearGradient
                r13 = 0
                r5 = r0
                r8 = r16
                r10 = r18
                r12 = r20
                r5.<init>(r6, r7, r8, r10, r12, r13)
                androidx.compose.ui.graphics.Brush r0 = (androidx.compose.ui.graphics.Brush) r0
                return r0
        }

        /* renamed from: radialGradient-P_Vx-Ks  reason: not valid java name */
        public final androidx.compose.ui.graphics.Brush m3803radialGradientP_VxKs(java.util.List<androidx.compose.ui.graphics.Color> r10, long r11, float r13, int r14) {
                r9 = this;
                androidx.compose.ui.graphics.RadialGradient r8 = new androidx.compose.ui.graphics.RadialGradient
                r2 = 0
                r7 = 0
                r0 = r8
                r1 = r10
                r3 = r11
                r5 = r13
                r6 = r14
                r0.<init>(r1, r2, r3, r5, r6, r7)
                androidx.compose.ui.graphics.Brush r8 = (androidx.compose.ui.graphics.Brush) r8
                return r8
        }

        /* renamed from: radialGradient-P_Vx-Ks  reason: not valid java name */
        public final androidx.compose.ui.graphics.Brush m3804radialGradientP_VxKs(kotlin.Pair<java.lang.Float, androidx.compose.ui.graphics.Color>[] r14, long r15, float r17, int r18) {
                r13 = this;
                r0 = r14
                int r1 = r0.length
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>(r1)
                r3 = 0
                r4 = r3
            L9:
                if (r4 >= r1) goto L21
                r5 = r0[r4]
                java.lang.Object r5 = r5.getSecond()
                androidx.compose.ui.graphics.Color r5 = (androidx.compose.ui.graphics.Color) r5
                long r5 = r5.m3850unboximpl()
                androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
                r2.add(r5)
                int r4 = r4 + 1
                goto L9
            L21:
                r6 = r2
                java.util.List r6 = (java.util.List) r6
                int r1 = r0.length
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>(r1)
            L2a:
                if (r3 >= r1) goto L42
                r4 = r0[r3]
                java.lang.Object r4 = r4.getFirst()
                java.lang.Number r4 = (java.lang.Number) r4
                float r4 = r4.floatValue()
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r2.add(r4)
                int r3 = r3 + 1
                goto L2a
            L42:
                r7 = r2
                java.util.List r7 = (java.util.List) r7
                androidx.compose.ui.graphics.RadialGradient r0 = new androidx.compose.ui.graphics.RadialGradient
                r12 = 0
                r5 = r0
                r8 = r15
                r10 = r17
                r11 = r18
                r5.<init>(r6, r7, r8, r10, r11, r12)
                androidx.compose.ui.graphics.Brush r0 = (androidx.compose.ui.graphics.Brush) r0
                return r0
        }

        /* renamed from: sweepGradient-Uv8p0NA  reason: not valid java name */
        public final androidx.compose.ui.graphics.Brush m3805sweepGradientUv8p0NA(java.util.List<androidx.compose.ui.graphics.Color> r8, long r9) {
                r7 = this;
                androidx.compose.ui.graphics.SweepGradient r6 = new androidx.compose.ui.graphics.SweepGradient
                r4 = 0
                r5 = 0
                r0 = r6
                r1 = r9
                r3 = r8
                r0.<init>(r1, r3, r4, r5)
                androidx.compose.ui.graphics.Brush r6 = (androidx.compose.ui.graphics.Brush) r6
                return r6
        }

        /* renamed from: sweepGradient-Uv8p0NA  reason: not valid java name */
        public final androidx.compose.ui.graphics.Brush m3806sweepGradientUv8p0NA(kotlin.Pair<java.lang.Float, androidx.compose.ui.graphics.Color>[] r11, long r12) {
                r10 = this;
                int r0 = r11.length
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r0)
                r2 = 0
                r3 = r2
            L8:
                if (r3 >= r0) goto L20
                r4 = r11[r3]
                java.lang.Object r4 = r4.getSecond()
                androidx.compose.ui.graphics.Color r4 = (androidx.compose.ui.graphics.Color) r4
                long r4 = r4.m3850unboximpl()
                androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
                r1.add(r4)
                int r3 = r3 + 1
                goto L8
            L20:
                r7 = r1
                java.util.List r7 = (java.util.List) r7
                int r0 = r11.length
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r0)
            L29:
                if (r2 >= r0) goto L41
                r3 = r11[r2]
                java.lang.Object r3 = r3.getFirst()
                java.lang.Number r3 = (java.lang.Number) r3
                float r3 = r3.floatValue()
                java.lang.Float r3 = java.lang.Float.valueOf(r3)
                r1.add(r3)
                int r2 = r2 + 1
                goto L29
            L41:
                r8 = r1
                java.util.List r8 = (java.util.List) r8
                androidx.compose.ui.graphics.SweepGradient r11 = new androidx.compose.ui.graphics.SweepGradient
                r9 = 0
                r4 = r11
                r5 = r12
                r4.<init>(r5, r7, r8, r9)
                androidx.compose.ui.graphics.Brush r11 = (androidx.compose.ui.graphics.Brush) r11
                return r11
        }

        /* renamed from: verticalGradient-8A-3gB4  reason: not valid java name */
        public final androidx.compose.ui.graphics.Brush m3807verticalGradient8A3gB4(java.util.List<androidx.compose.ui.graphics.Color> r9, float r10, float r11, int r12) {
                r8 = this;
                r0 = 0
                long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r10)
                long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r11)
                r1 = r8
                r2 = r9
                r7 = r12
                androidx.compose.ui.graphics.Brush r9 = r1.m3801linearGradientmHitzGk(r2, r3, r5, r7)
                return r9
        }

        /* renamed from: verticalGradient-8A-3gB4  reason: not valid java name */
        public final androidx.compose.ui.graphics.Brush m3808verticalGradient8A3gB4(kotlin.Pair<java.lang.Float, androidx.compose.ui.graphics.Color>[] r8, float r9, float r10, int r11) {
                r7 = this;
                int r0 = r8.length
                java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r0)
                r1 = r8
                kotlin.Pair[] r1 = (kotlin.Pair[]) r1
                r8 = 0
                long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r8, r9)
                long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r8, r10)
                r0 = r7
                r6 = r11
                androidx.compose.ui.graphics.Brush r8 = r0.m3802linearGradientmHitzGk(r1, r2, r4, r6)
                return r8
        }
    }

    static {
            androidx.compose.ui.graphics.Brush$Companion r0 = new androidx.compose.ui.graphics.Brush$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.Brush.Companion = r0
            return
    }

    private Brush() {
            r2 = this;
            r2.<init>()
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3676getUnspecifiedNHjbRc()
            r2.intrinsicSize = r0
            return
    }

    public /* synthetic */ Brush(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: applyTo-Pq9zytI  reason: not valid java name */
    public abstract void mo3787applyToPq9zytI(long r1, androidx.compose.ui.graphics.Paint r3, float r4);

    /* renamed from: getIntrinsicSize-NH-jbRc  reason: not valid java name */
    public long mo3788getIntrinsicSizeNHjbRc() {
            r2 = this;
            long r0 = r2.intrinsicSize
            return r0
    }
}
