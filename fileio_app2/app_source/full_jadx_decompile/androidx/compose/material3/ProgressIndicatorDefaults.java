package androidx.compose.material3;
/* compiled from: ProgressIndicator.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020 2\u0006\u00104\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b5\u00106R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R$\u0010\n\u001a\u00020\u000b8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000f\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0010\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR$\u0010\u0012\u001a\u00020\u000b8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000f\u0012\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\u000eR\u0019\u0010\u0015\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0016\u0010\u0006R$\u0010\u0017\u001a\u00020\u000b8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000f\u0012\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\u00020 8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0017\u0010#\u001a\u00020 8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0017\u0010%\u001a\u00020 8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b&\u0010\"R \u0010'\u001a\u00020 8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b(\u0010\u0002\u001a\u0004\b)\u0010\"R\u0017\u0010*\u001a\u00020 8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b+\u0010\"R\u0017\u0010,\u001a\u00020 8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b-\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00067"}, d2 = {"Landroidx/compose/material3/ProgressIndicatorDefaults;", "", "()V", "CircularDeterminateStrokeCap", "Landroidx/compose/ui/graphics/StrokeCap;", "getCircularDeterminateStrokeCap-KaPHkGw", "()I", "I", "CircularIndeterminateStrokeCap", "getCircularIndeterminateStrokeCap-KaPHkGw", "CircularIndicatorTrackGapSize", "Landroidx/compose/ui/unit/Dp;", "getCircularIndicatorTrackGapSize-D9Ej5fM$annotations", "getCircularIndicatorTrackGapSize-D9Ej5fM", "()F", "F", "CircularStrokeWidth", "getCircularStrokeWidth-D9Ej5fM", "LinearIndicatorTrackGapSize", "getLinearIndicatorTrackGapSize-D9Ej5fM$annotations", "getLinearIndicatorTrackGapSize-D9Ej5fM", "LinearStrokeCap", "getLinearStrokeCap-KaPHkGw", "LinearTrackStopIndicatorSize", "getLinearTrackStopIndicatorSize-D9Ej5fM$annotations", "getLinearTrackStopIndicatorSize-D9Ej5fM", "ProgressAnimationSpec", "Landroidx/compose/animation/core/SpringSpec;", "", "getProgressAnimationSpec", "()Landroidx/compose/animation/core/SpringSpec;", "circularColor", "Landroidx/compose/ui/graphics/Color;", "getCircularColor", "(Landroidx/compose/runtime/Composer;I)J", "circularDeterminateTrackColor", "getCircularDeterminateTrackColor", "circularIndeterminateTrackColor", "getCircularIndeterminateTrackColor", "circularTrackColor", "getCircularTrackColor$annotations", "getCircularTrackColor", "linearColor", "getLinearColor", "linearTrackColor", "getLinearTrackColor", "drawStopIndicator", "", "drawScope", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "stopSize", "color", "strokeCap", "drawStopIndicator-EgI2THU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJI)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ProgressIndicatorDefaults {
    public static final int $stable = 0;
    private static final int CircularDeterminateStrokeCap = 0;
    private static final int CircularIndeterminateStrokeCap = 0;
    private static final float CircularIndicatorTrackGapSize = 0.0f;
    private static final float CircularStrokeWidth = 0.0f;
    public static final androidx.compose.material3.ProgressIndicatorDefaults INSTANCE = null;
    private static final float LinearIndicatorTrackGapSize = 0.0f;
    private static final int LinearStrokeCap = 0;
    private static final float LinearTrackStopIndicatorSize = 0.0f;
    private static final androidx.compose.animation.core.SpringSpec<java.lang.Float> ProgressAnimationSpec = null;

    static {
            androidx.compose.material3.ProgressIndicatorDefaults r0 = new androidx.compose.material3.ProgressIndicatorDefaults
            r0.<init>()
            androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.ProgressIndicatorTokens r0 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            float r0 = r0.m3148getTrackThicknessD9Ej5fM()
            androidx.compose.material3.ProgressIndicatorDefaults.CircularStrokeWidth = r0
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r0 = r0.m4194getRoundKaPHkGw()
            androidx.compose.material3.ProgressIndicatorDefaults.LinearStrokeCap = r0
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r0 = r0.m4194getRoundKaPHkGw()
            androidx.compose.material3.ProgressIndicatorDefaults.CircularDeterminateStrokeCap = r0
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r0 = r0.m4194getRoundKaPHkGw()
            androidx.compose.material3.ProgressIndicatorDefaults.CircularIndeterminateStrokeCap = r0
            androidx.compose.material3.tokens.ProgressIndicatorTokens r0 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            float r0 = r0.m3147getStopSizeD9Ej5fM()
            androidx.compose.material3.ProgressIndicatorDefaults.LinearTrackStopIndicatorSize = r0
            androidx.compose.material3.tokens.ProgressIndicatorTokens r0 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            float r0 = r0.m3144getActiveTrackSpaceD9Ej5fM()
            androidx.compose.material3.ProgressIndicatorDefaults.LinearIndicatorTrackGapSize = r0
            androidx.compose.material3.tokens.ProgressIndicatorTokens r0 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            float r0 = r0.m3144getActiveTrackSpaceD9Ej5fM()
            androidx.compose.material3.ProgressIndicatorDefaults.CircularIndicatorTrackGapSize = r0
            androidx.compose.animation.core.SpringSpec r0 = new androidx.compose.animation.core.SpringSpec
            r1 = 981668463(0x3a83126f, float:0.001)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1112014848(0x42480000, float:50.0)
            r0.<init>(r2, r3, r1)
            androidx.compose.material3.ProgressIndicatorDefaults.ProgressAnimationSpec = r0
            return
    }

    private ProgressIndicatorDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: getCircularIndicatorTrackGapSize-D9Ej5fM$annotations  reason: not valid java name */
    public static /* synthetic */ void m2033getCircularIndicatorTrackGapSizeD9Ej5fM$annotations() {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Renamed to circularDeterminateTrackColor or circularIndeterminateTrackColor", replaceWith = @kotlin.ReplaceWith(expression = "ProgressIndicatorDefaults.circularIndeterminateTrackColor", imports = {}))
    public static /* synthetic */ void getCircularTrackColor$annotations() {
            return
    }

    /* renamed from: getLinearIndicatorTrackGapSize-D9Ej5fM$annotations  reason: not valid java name */
    public static /* synthetic */ void m2034getLinearIndicatorTrackGapSizeD9Ej5fM$annotations() {
            return
    }

    /* renamed from: getLinearTrackStopIndicatorSize-D9Ej5fM$annotations  reason: not valid java name */
    public static /* synthetic */ void m2035getLinearTrackStopIndicatorSizeD9Ej5fM$annotations() {
            return
    }

    /* renamed from: drawStopIndicator-EgI2THU  reason: not valid java name */
    public final void m2036drawStopIndicatorEgI2THU(androidx.compose.ui.graphics.drawscope.DrawScope r17, float r18, long r19, int r21) {
            r16 = this;
            float r0 = r17.mo373toPx0680j_4(r18)
            long r1 = r17.mo4396getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            float r0 = java.lang.Math.min(r0, r1)
            long r1 = r17.mo4396getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            float r1 = r1 - r0
            r2 = 2
            float r2 = (float) r2
            float r1 = r1 / r2
            androidx.compose.ui.graphics.StrokeCap$Companion r2 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r2 = r2.m4194getRoundKaPHkGw()
            r3 = r21
            boolean r2 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r3, r2)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r2 == 0) goto L54
            float r7 = r0 / r3
            long r4 = r17.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)
            float r0 = r0 - r7
            float r0 = r0 - r1
            long r1 = r17.mo4396getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            float r1 = r1 / r3
            long r8 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            r14 = 120(0x78, float:1.68E-43)
            r15 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r4 = r17
            r5 = r19
            androidx.compose.ui.graphics.drawscope.DrawScope.m4377drawCircleVaOC9Bg$default(r4, r5, r7, r8, r10, r11, r12, r13, r14, r15)
            goto L7e
        L54:
            long r4 = r17.mo4396getSizeNHjbRc()
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)
            float r2 = r2 - r0
            float r2 = r2 - r1
            long r4 = r17.mo4396getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            float r1 = r1 - r0
            float r1 = r1 / r3
            long r6 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r1)
            long r8 = androidx.compose.ui.geometry.SizeKt.Size(r0, r0)
            r14 = 120(0x78, float:1.68E-43)
            r15 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r3 = r17
            r4 = r19
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r3, r4, r6, r8, r10, r11, r12, r13, r14, r15)
        L7e:
            return
    }

    public final long getCircularColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C847@34197L5:ProgressIndicator.kt#uh7d8r"
            r1 = 1803349725(0x6b7ceedd, float:3.057773E26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularColor> (ProgressIndicator.kt:847)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ProgressIndicatorTokens r5 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getActiveIndicatorColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getCircularDeterminateStrokeCap-KaPHkGw  reason: not valid java name */
    public final int m2037getCircularDeterminateStrokeCapKaPHkGw() {
            r1 = this;
            int r0 = androidx.compose.material3.ProgressIndicatorDefaults.CircularDeterminateStrokeCap
            return r0
    }

    public final long getCircularDeterminateTrackColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C864@34928L5:ProgressIndicator.kt#uh7d8r"
            r1 = -2143778381(0xffffffff803889b3, float:-5.192185E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularDeterminateTrackColor> (ProgressIndicator.kt:864)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ProgressIndicatorTokens r5 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getTrackColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getCircularIndeterminateStrokeCap-KaPHkGw  reason: not valid java name */
    public final int m2038getCircularIndeterminateStrokeCapKaPHkGw() {
            r1 = this;
            int r0 = androidx.compose.material3.ProgressIndicatorDefaults.CircularIndeterminateStrokeCap
            return r0
    }

    public final long getCircularIndeterminateTrackColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C:ProgressIndicator.kt#uh7d8r"
            r1 = -1947901123(0xffffffff8be5633d, float:-8.835691E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularIndeterminateTrackColor> (ProgressIndicator.kt:868)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r5.m3875getTransparent0d7_KjU()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L23
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L23:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getCircularIndicatorTrackGapSize-D9Ej5fM  reason: not valid java name */
    public final float m2039getCircularIndicatorTrackGapSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.ProgressIndicatorDefaults.CircularIndicatorTrackGapSize
            return r0
    }

    /* renamed from: getCircularStrokeWidth-D9Ej5fM  reason: not valid java name */
    public final float m2040getCircularStrokeWidthD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.ProgressIndicatorDefaults.CircularStrokeWidth
            return r0
    }

    public final long getCircularTrackColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C:ProgressIndicator.kt#uh7d8r"
            r1 = -404222247(0xffffffffe7e80ed9, float:-2.1917258E24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularTrackColor> (ProgressIndicator.kt:860)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r5.m3875getTransparent0d7_KjU()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L23
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L23:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final long getLinearColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C843@34028L5:ProgressIndicator.kt#uh7d8r"
            r1 = -914312983(0xffffffffc980b0e9, float:-1054237.1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearColor> (ProgressIndicator.kt:843)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ProgressIndicatorTokens r5 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getActiveIndicatorColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getLinearIndicatorTrackGapSize-D9Ej5fM  reason: not valid java name */
    public final float m2041getLinearIndicatorTrackGapSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.ProgressIndicatorDefaults.LinearIndicatorTrackGapSize
            return r0
    }

    /* renamed from: getLinearStrokeCap-KaPHkGw  reason: not valid java name */
    public final int m2042getLinearStrokeCapKaPHkGw() {
            r1 = this;
            int r0 = androidx.compose.material3.ProgressIndicatorDefaults.LinearStrokeCap
            return r0
    }

    public final long getLinearTrackColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C851@34363L5:ProgressIndicator.kt#uh7d8r"
            r1 = 1677541593(0x63fd40d9, float:9.343398E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearTrackColor> (ProgressIndicator.kt:851)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ProgressIndicatorTokens r5 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getTrackColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getLinearTrackStopIndicatorSize-D9Ej5fM  reason: not valid java name */
    public final float m2043getLinearTrackStopIndicatorSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.ProgressIndicatorDefaults.LinearTrackStopIndicatorSize
            return r0
    }

    public final androidx.compose.animation.core.SpringSpec<java.lang.Float> getProgressAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.SpringSpec<java.lang.Float> r0 = androidx.compose.material3.ProgressIndicatorDefaults.ProgressAnimationSpec
            return r0
    }
}
