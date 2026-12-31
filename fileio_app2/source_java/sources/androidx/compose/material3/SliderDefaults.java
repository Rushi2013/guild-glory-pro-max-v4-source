package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010!J\u0096\u0001\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0017\u001a\u00020\r2!\b\u0002\u0010\"\u001a\u001b\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0012\u0018\u00010#¢\u0006\u0002\b&2%\b\u0002\u0010'\u001a\u001f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00120(¢\u0006\u0002\b&2\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-J3\u0010\u001e\u001a\u00020\u00122\u0006\u0010.\u001a\u00020/2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u00100J3\u0010\u001e\u001a\u00020\u00122\u0006\u00101\u001a\u0002022\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u00103J\u0096\u0001\u0010\u001e\u001a\u00020\u00122\u0006\u00101\u001a\u0002022\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0017\u001a\u00020\r2!\b\u0002\u0010\"\u001a\u001b\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0012\u0018\u00010#¢\u0006\u0002\b&2%\b\u0002\u0010'\u001a\u001f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00120(¢\u0006\u0002\b&2\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u00104J\r\u0010\u0017\u001a\u00020\rH\u0007¢\u0006\u0002\u00105Jv\u0010\u0017\u001a\u00020\r2\b\b\u0002\u00106\u001a\u00020)2\b\b\u0002\u00107\u001a\u00020)2\b\b\u0002\u00108\u001a\u00020)2\b\b\u0002\u00109\u001a\u00020)2\b\b\u0002\u0010:\u001a\u00020)2\b\b\u0002\u0010;\u001a\u00020)2\b\b\u0002\u0010<\u001a\u00020)2\b\b\u0002\u0010=\u001a\u00020)2\b\b\u0002\u0010>\u001a\u00020)2\b\b\u0002\u0010?\u001a\u00020)H\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ2\u0010\"\u001a\u00020\u00122\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020)H\u0002ø\u0001\u0000¢\u0006\u0004\bF\u0010GJÄ\u0001\u0010H\u001a\u00020\u0012*\u00020$2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020L2\u0006\u00109\u001a\u00020)2\u0006\u00107\u001a\u00020)2\u0006\u0010:\u001a\u00020)2\u0006\u00108\u001a\u00020)2\u0006\u0010N\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u001f\u0010\"\u001a\u001b\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0012\u0018\u00010#¢\u0006\u0002\b&2#\u0010'\u001a\u001f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00120(¢\u0006\u0002\b&2\u0006\u0010Q\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\bR\u0010SJ>\u0010T\u001a\u00020\u0012*\u00020$2\u0006\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020U2\u0006\u0010E\u001a\u00020)2\u0006\u0010V\u001a\u00020L2\u0006\u0010W\u001a\u00020LH\u0002ø\u0001\u0000¢\u0006\u0004\bX\u0010YR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\u00020\r*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Z"}, d2 = {"Landroidx/compose/material3/SliderDefaults;", "", "()V", "TickSize", "Landroidx/compose/ui/unit/Dp;", "getTickSize-D9Ej5fM", "()F", "F", "TrackStopIndicatorSize", "getTrackStopIndicatorSize-D9Ej5fM", "trackPath", "Landroidx/compose/ui/graphics/Path;", "defaultSliderColors", "Landroidx/compose/material3/SliderColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultSliderColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SliderColors;", "Thumb", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "modifier", "Landroidx/compose/ui/Modifier;", "colors", "enabled", "", "thumbSize", "Landroidx/compose/ui/unit/DpSize;", "Thumb-9LiSoMs", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZJLandroidx/compose/runtime/Composer;II)V", "Track", "rangeSliderState", "Landroidx/compose/material3/RangeSliderState;", "(Landroidx/compose/material3/RangeSliderState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "drawStopIndicator", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ExtensionFunctionType;", "drawTick", "Lkotlin/Function3;", "Landroidx/compose/ui/graphics/Color;", "thumbTrackGapSize", "trackInsideCornerSize", "Track-4EFweAY", "(Landroidx/compose/material3/RangeSliderState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SliderColors;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/Composer;II)V", "sliderPositions", "Landroidx/compose/material3/SliderPositions;", "(Landroidx/compose/material3/SliderPositions;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "sliderState", "Landroidx/compose/material3/SliderState;", "(Landroidx/compose/material3/SliderState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/material3/SliderState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SliderColors;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SliderColors;", "thumbColor", "activeTrackColor", "activeTickColor", "inactiveTrackColor", "inactiveTickColor", "disabledThumbColor", "disabledActiveTrackColor", "disabledActiveTickColor", "disabledInactiveTrackColor", "disabledInactiveTickColor", "colors-q0g_0yA", "(JJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SliderColors;", "drawScope", "offset", "size", "color", "drawStopIndicator-x3O1jOs", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFJ)V", "drawTrack", "tickFractions", "", "activeRangeStart", "", "activeRangeEnd", "height", "startThumbWidth", "endThumbWidth", "isRangeSlider", "drawTrack-ngJ0SCU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;[FFFJJJJFFFFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Z)V", "drawTrackPath", "Landroidx/compose/ui/geometry/Size;", "startCornerRadius", "endCornerRadius", "drawTrackPath-Cx2C_VA", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJFF)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SliderDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.SliderDefaults INSTANCE = null;
    private static final float TickSize = 0.0f;
    private static final float TrackStopIndicatorSize = 0.0f;
    private static final androidx.compose.ui.graphics.Path trackPath = null;

    static {
            androidx.compose.material3.SliderDefaults r0 = new androidx.compose.material3.SliderDefaults
            r0.<init>()
            androidx.compose.material3.SliderDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.SliderTokens r0 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r0 = r0.m3179getStopIndicatorSizeD9Ej5fM()
            androidx.compose.material3.SliderDefaults.TrackStopIndicatorSize = r0
            androidx.compose.material3.tokens.SliderTokens r0 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r0 = r0.m3179getStopIndicatorSizeD9Ej5fM()
            androidx.compose.material3.SliderDefaults.TickSize = r0
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            androidx.compose.material3.SliderDefaults.trackPath = r0
            return
    }

    private SliderDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: access$drawStopIndicator-x3O1jOs  reason: not valid java name */
    public static final /* synthetic */ void m2167access$drawStopIndicatorx3O1jOs(androidx.compose.material3.SliderDefaults r0, androidx.compose.ui.graphics.drawscope.DrawScope r1, long r2, float r4, long r5) {
            r0.m2169drawStopIndicatorx3O1jOs(r1, r2, r4, r5)
            return
    }

    /* renamed from: access$drawTrack-ngJ0SCU  reason: not valid java name */
    public static final /* synthetic */ void m2168access$drawTrackngJ0SCU(androidx.compose.material3.SliderDefaults r0, androidx.compose.ui.graphics.drawscope.DrawScope r1, float[] r2, float r3, float r4, long r5, long r7, long r9, long r11, float r13, float r14, float r15, float r16, float r17, kotlin.jvm.functions.Function2 r18, kotlin.jvm.functions.Function3 r19, boolean r20) {
            r0.m2170drawTrackngJ0SCU(r1, r2, r3, r4, r5, r7, r9, r11, r13, r14, r15, r16, r17, r18, r19, r20)
            return
    }

    /* renamed from: drawStopIndicator-x3O1jOs  reason: not valid java name */
    private final void m2169drawStopIndicatorx3O1jOs(androidx.compose.ui.graphics.drawscope.DrawScope r13, long r14, float r16, long r17) {
            r12 = this;
            r0 = r13
            r1 = r16
            float r1 = r13.mo373toPx0680j_4(r1)
            r2 = 1073741824(0x40000000, float:2.0)
            float r3 = r1 / r2
            r10 = 120(0x78, float:1.68E-43)
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r1 = r17
            r4 = r14
            androidx.compose.ui.graphics.drawscope.DrawScope.m4377drawCircleVaOC9Bg$default(r0, r1, r3, r4, r6, r7, r8, r9, r10, r11)
            return
    }

    /* renamed from: drawTrack-ngJ0SCU  reason: not valid java name */
    private final void m2170drawTrackngJ0SCU(androidx.compose.ui.graphics.drawscope.DrawScope r31, float[] r32, float r33, float r34, long r35, long r37, long r39, long r41, float r43, float r44, float r45, float r46, float r47, kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r48, kotlin.jvm.functions.Function3<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.ui.graphics.Color, kotlin.Unit> r49, boolean r50) {
            r30 = this;
            r10 = r31
            r11 = r32
            r0 = r46
            r12 = r48
            long r1 = r31.mo4395getCenterF1C5BW0()
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            r13 = 0
            long r14 = androidx.compose.ui.geometry.OffsetKt.Offset(r13, r1)
            long r1 = r31.mo4396getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            long r2 = r31.mo4395getCenterF1C5BW0()
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            long r16 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r2)
            r1 = r43
            float r9 = r10.mo373toPx0680j_4(r1)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r14)
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r16)
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r14)
            float r2 = r2 - r3
            float r2 = r2 * r34
            float r1 = r1 + r2
            long r2 = r31.mo4395getCenterF1C5BW0()
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            long r18 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r2)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r14)
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r16)
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r14)
            float r2 = r2 - r3
            float r2 = r2 * r33
            float r1 = r1 + r2
            long r2 = r31.mo4395getCenterF1C5BW0()
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            long r20 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r2)
            r1 = 2
            float r1 = (float) r1
            float r22 = r9 / r1
            r2 = r47
            float r23 = r10.mo373toPx0680j_4(r2)
            r8 = 0
            float r2 = (float) r8
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            int r2 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r0, r2)
            if (r2 <= 0) goto L9a
            r2 = r44
            float r2 = r10.mo373toPx0680j_4(r2)
            float r2 = r2 / r1
            float r3 = r10.mo373toPx0680j_4(r0)
            float r2 = r2 + r3
            r3 = r45
            float r3 = r10.mo373toPx0680j_4(r3)
            float r3 = r3 / r1
            float r0 = r10.mo373toPx0680j_4(r0)
            float r3 = r3 + r0
            r24 = r2
            r25 = r3
            goto L9e
        L9a:
            r24 = r13
            r25 = r24
        L9e:
            if (r50 == 0) goto Lef
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r20)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r14)
            float r1 = r1 + r24
            float r1 = r1 + r22
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lef
            float r26 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r14)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r20)
            float r0 = r0 - r24
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r1.m3615getZeroF1C5BW0()
            float r0 = r0 - r26
            long r4 = androidx.compose.ui.geometry.SizeKt.Size(r0, r9)
            r0 = r30
            r1 = r31
            r6 = r35
            r27 = r8
            r8 = r22
            r28 = r9
            r9 = r23
            r0.m2171drawTrackPathCx2C_VA(r1, r2, r4, r6, r8, r9)
            if (r12 == 0) goto Lf3
            float r0 = r26 + r22
            long r1 = r31.mo4395getCenterF1C5BW0()
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
            r12.invoke(r10, r0)
            goto Lf3
        Lef:
            r27 = r8
            r28 = r9
        Lf3:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r18)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r16)
            float r1 = r1 - r25
            float r1 = r1 - r22
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L140
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r18)
            float r0 = r0 + r25
            float r26 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r16)
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r13)
            float r0 = r26 - r0
            r9 = r28
            long r4 = androidx.compose.ui.geometry.SizeKt.Size(r0, r9)
            r0 = r30
            r1 = r31
            r6 = r35
            r8 = r23
            r29 = r9
            r9 = r22
            r0.m2171drawTrackPathCx2C_VA(r1, r2, r4, r6, r8, r9)
            if (r12 == 0) goto L142
            float r0 = r26 - r22
            long r1 = r31.mo4395getCenterF1C5BW0()
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
            r12.invoke(r10, r0)
            goto L142
        L140:
            r29 = r28
        L142:
            if (r50 == 0) goto L14b
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r20)
            float r0 = r0 + r24
            goto L14c
        L14b:
            r0 = r13
        L14c:
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r18)
            float r1 = r1 - r25
            if (r50 == 0) goto L157
            r8 = r23
            goto L159
        L157:
            r8 = r22
        L159:
            float r1 = r1 - r0
            int r2 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r2 <= 0) goto L173
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r13)
            r0 = r29
            long r4 = androidx.compose.ui.geometry.SizeKt.Size(r1, r0)
            r0 = r30
            r1 = r31
            r6 = r37
            r9 = r23
            r0.m2171drawTrackPathCx2C_VA(r1, r2, r4, r6, r8, r9)
        L173:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r14)
            float r0 = r0 + r22
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r14)
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r16)
            float r2 = r2 - r22
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r16)
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r3)
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r20)
            float r4 = r4 - r24
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r20)
            float r5 = r5 + r24
            kotlin.ranges.ClosedFloatingPointRange r4 = kotlin.ranges.RangesKt.rangeTo(r4, r5)
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r18)
            float r5 = r5 - r25
            float r6 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r18)
            float r6 = r6 + r25
            kotlin.ranges.ClosedFloatingPointRange r5 = kotlin.ranges.RangesKt.rangeTo(r5, r6)
            int r6 = r11.length
            r7 = r27
            r8 = r7
        L1b3:
            if (r8 >= r6) goto L221
            r9 = r11[r8]
            int r13 = r7 + 1
            r14 = 1
            if (r12 == 0) goto L1c7
            if (r50 == 0) goto L1c0
            if (r7 == 0) goto L1c4
        L1c0:
            int r15 = r11.length
            int r15 = r15 - r14
            if (r7 != r15) goto L1c7
        L1c4:
            r14 = r49
            goto L21d
        L1c7:
            int r7 = (r9 > r34 ? 1 : (r9 == r34 ? 0 : -1))
            if (r7 > 0) goto L1d2
            int r7 = (r9 > r33 ? 1 : (r9 == r33 ? 0 : -1))
            if (r7 >= 0) goto L1d0
            goto L1d2
        L1d0:
            r14 = r27
        L1d2:
            long r15 = androidx.compose.ui.geometry.OffsetKt.m3622lerpWko1d7g(r0, r2, r9)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r15)
            long r15 = r31.mo4395getCenterF1C5BW0()
            float r9 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r15)
            long r15 = androidx.compose.ui.geometry.OffsetKt.Offset(r7, r9)
            if (r50 == 0) goto L1f8
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r15)
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            java.lang.Comparable r7 = (java.lang.Comparable) r7
            boolean r7 = r4.contains(r7)
            if (r7 != 0) goto L1c4
        L1f8:
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r15)
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            java.lang.Comparable r7 = (java.lang.Comparable) r7
            boolean r7 = r5.contains(r7)
            if (r7 == 0) goto L209
            goto L1c4
        L209:
            androidx.compose.ui.geometry.Offset r7 = androidx.compose.ui.geometry.Offset.m3588boximpl(r15)
            if (r14 == 0) goto L212
            r14 = r39
            goto L214
        L212:
            r14 = r41
        L214:
            androidx.compose.ui.graphics.Color r9 = androidx.compose.ui.graphics.Color.m3830boximpl(r14)
            r14 = r49
            r14.invoke(r10, r7, r9)
        L21d:
            int r8 = r8 + 1
            r7 = r13
            goto L1b3
        L221:
            return
    }

    /* renamed from: drawTrackPath-Cx2C_VA  reason: not valid java name */
    private final void m2171drawTrackPathCx2C_VA(androidx.compose.ui.graphics.drawscope.DrawScope r13, long r14, long r16, long r18, float r20, float r21) {
            r12 = this;
            r0 = r20
            long r7 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r0, r0)
            r0 = r21
            long r5 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r0, r0)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r14)
            r1 = 0
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r16)
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r16)
            long r2 = androidx.compose.ui.geometry.SizeKt.Size(r2, r3)
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r0, r2)
            r1 = r7
            r3 = r5
            androidx.compose.ui.geometry.RoundRect r0 = androidx.compose.ui.geometry.RoundRectKt.m3651RoundRectZAM2FJo(r0, r1, r3, r5, r7)
            androidx.compose.ui.graphics.Path r11 = androidx.compose.material3.SliderDefaults.trackPath
            r1 = 0
            r2 = 2
            androidx.compose.ui.graphics.Path.addRoundRect$default(r11, r0, r1, r2, r1)
            r9 = 60
            r10 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r13
            r2 = r11
            r3 = r18
            androidx.compose.ui.graphics.drawscope.DrawScope.m4386drawPathLG529CI$default(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            r11.rewind()
            return
    }

    /* renamed from: Thumb-9LiSoMs  reason: not valid java name */
    public final void m2172Thumb9LiSoMs(androidx.compose.foundation.interaction.MutableInteractionSource r24, androidx.compose.ui.Modifier r25, androidx.compose.material3.SliderColors r26, boolean r27, long r28, androidx.compose.runtime.Composer r30, int r31, int r32) {
            r23 = this;
            r10 = r23
            r2 = r24
            r8 = r31
            r0 = -290277409(0xffffffffeeb2b7df, float:-2.765531E28)
            r1 = r30
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(Thumb)P(2,3!,4:c#ui.unit.DpSize)947@42562L8,951@42678L46,952@42767L658,952@42733L692,975@43824L5,971@43620L220:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r32 & 1
            if (r3 == 0) goto L1b
            r3 = r8 | 6
            goto L2b
        L1b:
            r3 = r8 & 6
            if (r3 != 0) goto L2a
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L27
            r3 = 4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r8
            goto L2b
        L2a:
            r3 = r8
        L2b:
            r6 = r32 & 2
            if (r6 == 0) goto L32
            r3 = r3 | 48
            goto L45
        L32:
            r7 = r8 & 48
            if (r7 != 0) goto L45
            r7 = r25
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L41
            r9 = 32
            goto L43
        L41:
            r9 = 16
        L43:
            r3 = r3 | r9
            goto L47
        L45:
            r7 = r25
        L47:
            r9 = r8 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L60
            r9 = r32 & 4
            if (r9 != 0) goto L5a
            r9 = r26
            boolean r11 = r1.changed(r9)
            if (r11 == 0) goto L5c
            r11 = 256(0x100, float:3.59E-43)
            goto L5e
        L5a:
            r9 = r26
        L5c:
            r11 = 128(0x80, float:1.8E-43)
        L5e:
            r3 = r3 | r11
            goto L62
        L60:
            r9 = r26
        L62:
            r11 = r32 & 8
            if (r11 == 0) goto L69
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7c
        L69:
            r12 = r8 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L7c
            r12 = r27
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L78
            r13 = 2048(0x800, float:2.87E-42)
            goto L7a
        L78:
            r13 = 1024(0x400, float:1.435E-42)
        L7a:
            r3 = r3 | r13
            goto L7e
        L7c:
            r12 = r27
        L7e:
            r13 = r32 & 16
            if (r13 == 0) goto L85
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L99
        L85:
            r14 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L99
            r14 = r28
            boolean r16 = r1.changed(r14)
            if (r16 == 0) goto L94
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r16 = 8192(0x2000, float:1.148E-41)
        L96:
            r3 = r3 | r16
            goto L9b
        L99:
            r14 = r28
        L9b:
            r16 = r32 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto La4
            r3 = r3 | r17
            goto Lb5
        La4:
            r16 = r8 & r17
            if (r16 != 0) goto Lb5
            boolean r16 = r1.changed(r10)
            if (r16 == 0) goto Lb1
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb3
        Lb1:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb3:
            r3 = r3 | r16
        Lb5:
            r16 = 74899(0x12493, float:1.04956E-40)
            r4 = r3 & r16
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r4 != r5) goto Lcf
            boolean r4 = r1.getSkipping()
            if (r4 != 0) goto Lc6
            goto Lcf
        Lc6:
            r1.skipToGroupEnd()
        Lc9:
            r3 = r7
            r4 = r9
            r5 = r12
            r6 = r14
            goto L1b2
        Lcf:
            r1.startDefaults()
            r4 = r8 & 1
            r5 = 1
            if (r4 == 0) goto Le8
            boolean r4 = r1.getDefaultsInvalid()
            if (r4 == 0) goto Lde
            goto Le8
        Lde:
            r1.skipToGroupEnd()
            r4 = r32 & 4
            if (r4 == 0) goto L108
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L108
        Le8:
            if (r6 == 0) goto Lef
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r7 = r4
        Lef:
            r4 = r32 & 4
            if (r4 == 0) goto Lfe
            int r4 = r3 >> 15
            r4 = r4 & 14
            androidx.compose.material3.SliderColors r4 = r10.colors(r1, r4)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            r9 = r4
        Lfe:
            if (r11 == 0) goto L101
            r12 = r5
        L101:
            if (r13 == 0) goto L108
            long r13 = androidx.compose.material3.SliderKt.access$getThumbSize$p()
            r14 = r13
        L108:
            r1.endDefaults()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L117
            r4 = -1
            java.lang.String r6 = "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r4, r6)
        L117:
            r0 = -1068636116(0xffffffffc04de82c, float:-3.2172956)
            java.lang.String r4 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r4)
            java.lang.Object r0 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L132
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf()
            r1.updateRememberedValue(r0)
        L132:
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = (androidx.compose.runtime.snapshots.SnapshotStateList) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r6 = -1068632656(0xffffffffc04df5b0, float:-3.2181206)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r4)
            r3 = r3 & 14
            r4 = 0
            r6 = 4
            if (r3 != r6) goto L144
            goto L145
        L144:
            r5 = r4
        L145:
            java.lang.Object r6 = r1.rememberedValue()
            r11 = 0
            if (r5 != 0) goto L154
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L15f
        L154:
            androidx.compose.material3.SliderDefaults$Thumb$1$1 r5 = new androidx.compose.material3.SliderDefaults$Thumb$1$1
            r5.<init>(r2, r0, r11)
            r6 = r5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r1.updateRememberedValue(r6)
        L15f:
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r2, r6, r1, r3)
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L187
            float r0 = androidx.compose.ui.unit.DpSize.m6397getWidthD9Ej5fM(r14)
            r3 = 2
            float r5 = (float) r3
            float r0 = r0 / r5
            float r19 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r21 = 2
            r22 = 0
            r20 = 0
            r17 = r14
            long r5 = androidx.compose.ui.unit.DpSize.m6390copyDwJknco$default(r17, r19, r20, r21, r22)
            goto L188
        L187:
            r5 = r14
        L188:
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m727size6HolHcs(r7, r5)
            r3 = 2
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.HoverableKt.hoverable$default(r0, r2, r4, r3, r11)
            long r5 = r9.m2164thumbColorvNxB06k$material3_release(r12)
            androidx.compose.material3.tokens.SliderTokens r3 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r3 = r3.getHandleShape()
            r11 = 6
            androidx.compose.ui.graphics.Shape r3 = androidx.compose.material3.ShapesKt.getValue(r3, r1, r11)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m235backgroundbw27NRU(r0, r5, r3)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r1, r4)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lc9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lc9
        L1b2:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L1cb
            androidx.compose.material3.SliderDefaults$Thumb$2 r12 = new androidx.compose.material3.SliderDefaults$Thumb$2
            r0 = r12
            r1 = r23
            r2 = r24
            r8 = r31
            r9 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L1cb:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the overload that takes `drawStopIndicator`, `drawTick`, `thumbTrackGapSize` and `trackInsideCornerSize`, see `LegacyRangeSliderSample` on how to restore the previous behavior", replaceWith = @kotlin.ReplaceWith(expression = "Track(rangeSliderState, modifier, colors, enabled, drawStopIndicator, drawTick, thumbTrackGapSize, trackInsideCornerSize)", imports = {}))
    public final /* synthetic */ void Track(androidx.compose.material3.RangeSliderState r20, androidx.compose.ui.Modifier r21, androidx.compose.material3.SliderColors r22, boolean r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
            r19 = this;
            r12 = r19
            r13 = r25
            r0 = -1617869097(0xffffffff9f9146d7, float:-6.1527083E-20)
            r1 = r24
            androidx.compose.runtime.Composer r14 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(Track)P(3,2)1187@52807L8,1190@52865L218:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            r1 = r26 & 1
            if (r1 == 0) goto L1b
            r1 = r13 | 6
            r15 = r20
            goto L2d
        L1b:
            r1 = r13 & 6
            r15 = r20
            if (r1 != 0) goto L2c
            boolean r1 = r14.changedInstance(r15)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r13
            goto L2d
        L2c:
            r1 = r13
        L2d:
            r2 = r26 & 2
            if (r2 == 0) goto L34
            r1 = r1 | 48
            goto L47
        L34:
            r3 = r13 & 48
            if (r3 != 0) goto L47
            r3 = r21
            boolean r4 = r14.changed(r3)
            if (r4 == 0) goto L43
            r4 = 32
            goto L45
        L43:
            r4 = 16
        L45:
            r1 = r1 | r4
            goto L49
        L47:
            r3 = r21
        L49:
            r4 = r13 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L62
            r4 = r26 & 4
            if (r4 != 0) goto L5c
            r4 = r22
            boolean r5 = r14.changed(r4)
            if (r5 == 0) goto L5e
            r5 = 256(0x100, float:3.59E-43)
            goto L60
        L5c:
            r4 = r22
        L5e:
            r5 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r5
            goto L64
        L62:
            r4 = r22
        L64:
            r5 = r26 & 8
            if (r5 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r6 = r13 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L7e
            r6 = r23
            boolean r7 = r14.changed(r6)
            if (r7 == 0) goto L7a
            r7 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r7 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r7
            goto L80
        L7e:
            r6 = r23
        L80:
            r7 = r26 & 16
            if (r7 == 0) goto L87
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L87:
            r7 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L97
            boolean r7 = r14.changed(r12)
            if (r7 == 0) goto L94
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r7 = 8192(0x2000, float:1.148E-41)
        L96:
            r1 = r1 | r7
        L97:
            r7 = r1 & 9363(0x2493, float:1.312E-41)
            r8 = 9362(0x2492, float:1.3119E-41)
            if (r7 != r8) goto Laa
            boolean r7 = r14.getSkipping()
            if (r7 != 0) goto La4
            goto Laa
        La4:
            r14.skipToGroupEnd()
            r5 = r6
            goto L140
        Laa:
            r14.startDefaults()
            r7 = r13 & 1
            if (r7 == 0) goto Lc8
            boolean r7 = r14.getDefaultsInvalid()
            if (r7 == 0) goto Lb8
            goto Lc8
        Lb8:
            r14.skipToGroupEnd()
            r2 = r26 & 4
            if (r2 == 0) goto Lc1
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        Lc1:
            r16 = r3
            r17 = r4
        Lc5:
            r18 = r6
            goto Lef
        Lc8:
            if (r2 == 0) goto Lcf
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Ld0
        Lcf:
            r2 = r3
        Ld0:
            r3 = r26 & 4
            if (r3 == 0) goto Ldf
            int r3 = r1 >> 12
            r3 = r3 & 14
            androidx.compose.material3.SliderColors r3 = r12.colors(r14, r3)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            goto Le0
        Ldf:
            r3 = r4
        Le0:
            if (r5 == 0) goto Lea
            r4 = 1
            r16 = r2
            r17 = r3
            r18 = r4
            goto Lef
        Lea:
            r16 = r2
            r17 = r3
            goto Lc5
        Lef:
            r14.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lfe
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1189)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        Lfe:
            float r7 = androidx.compose.material3.SliderKt.access$getThumbTrackGapSize$p()
            float r8 = androidx.compose.material3.SliderKt.access$getTrackInsideCornerSize$p()
            r0 = r1 & 14
            r2 = 14155776(0xd80000, float:1.9836467E-38)
            r0 = r0 | r2
            r2 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            int r2 = r1 >> 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            int r2 = r1 << 3
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r2
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            int r1 = r1 << 12
            r1 = r1 & r2
            r10 = r0 | r1
            r11 = 48
            r5 = 0
            r6 = 0
            r0 = r19
            r1 = r20
            r2 = r16
            r3 = r18
            r4 = r17
            r9 = r14
            r0.m2173Track4EFweAY(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L13a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L13a:
            r3 = r16
            r4 = r17
            r5 = r18
        L140:
            androidx.compose.runtime.ScopeUpdateScope r8 = r14.endRestartGroup()
            if (r8 == 0) goto L159
            androidx.compose.material3.SliderDefaults$Track$8 r9 = new androidx.compose.material3.SliderDefaults$Track$8
            r0 = r9
            r1 = r19
            r2 = r20
            r6 = r25
            r7 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L159:
            return
    }

    @kotlin.Deprecated(message = "Use version that supports slider state")
    public final void Track(androidx.compose.material3.SliderPositions r22, androidx.compose.ui.Modifier r23, androidx.compose.material3.SliderColors r24, boolean r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r21 = this;
            r8 = r21
            r6 = r27
            r0 = -1546713545(0xffffffffa3cf0637, float:-2.2445617E-17)
            r1 = r26
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Track)P(3,2)997@44755L8,1004@45160L1834,1004@45108L1886:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r28 & 1
            if (r2 == 0) goto L1c
            r2 = r6 | 6
            r4 = r2
            r2 = r22
            goto L30
        L1c:
            r2 = r6 & 6
            if (r2 != 0) goto L2d
            r2 = r22
            boolean r4 = r1.changed(r2)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r6
            goto L30
        L2d:
            r2 = r22
            r4 = r6
        L30:
            r5 = r28 & 2
            if (r5 == 0) goto L37
            r4 = r4 | 48
            goto L4a
        L37:
            r7 = r6 & 48
            if (r7 != 0) goto L4a
            r7 = r23
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L46
            r9 = 32
            goto L48
        L46:
            r9 = 16
        L48:
            r4 = r4 | r9
            goto L4c
        L4a:
            r7 = r23
        L4c:
            r9 = r6 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L65
            r9 = r28 & 4
            if (r9 != 0) goto L5f
            r9 = r24
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L61
            r10 = 256(0x100, float:3.59E-43)
            goto L63
        L5f:
            r9 = r24
        L61:
            r10 = 128(0x80, float:1.8E-43)
        L63:
            r4 = r4 | r10
            goto L67
        L65:
            r9 = r24
        L67:
            r10 = r28 & 8
            if (r10 == 0) goto L6e
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L81
        L6e:
            r11 = r6 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L81
            r11 = r25
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L7d
            r12 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7d:
            r12 = 1024(0x400, float:1.435E-42)
        L7f:
            r4 = r4 | r12
            goto L83
        L81:
            r11 = r25
        L83:
            r12 = r28 & 16
            if (r12 == 0) goto L8a
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L8a:
            r12 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9a
            boolean r12 = r1.changed(r8)
            if (r12 == 0) goto L97
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L97:
            r12 = 8192(0x2000, float:1.148E-41)
        L99:
            r4 = r4 | r12
        L9a:
            r12 = r4 & 9363(0x2493, float:1.312E-41)
            r13 = 9362(0x2492, float:1.3119E-41)
            if (r12 != r13) goto Lb0
            boolean r12 = r1.getSkipping()
            if (r12 != 0) goto La7
            goto Lb0
        La7:
            r1.skipToGroupEnd()
            r2 = r1
            r3 = r7
            r4 = r9
            r5 = r11
            goto L186
        Lb0:
            r1.startDefaults()
            r12 = r6 & 1
            r13 = 1
            if (r12 == 0) goto Ld0
            boolean r12 = r1.getDefaultsInvalid()
            if (r12 == 0) goto Lbf
            goto Ld0
        Lbf:
            r1.skipToGroupEnd()
            r5 = r28 & 4
            if (r5 == 0) goto Lc8
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        Lc8:
            r5 = r7
        Lc9:
            r7 = r11
        Lca:
            r20 = r9
            r9 = r4
            r4 = r20
            goto Leb
        Ld0:
            if (r5 == 0) goto Ld7
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            goto Ld8
        Ld7:
            r5 = r7
        Ld8:
            r7 = r28 & 4
            if (r7 == 0) goto Le7
            int r7 = r4 >> 12
            r7 = r7 & 14
            androidx.compose.material3.SliderColors r7 = r8.colors(r1, r7)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            r9 = r7
        Le7:
            if (r10 == 0) goto Lc9
            r7 = r13
            goto Lca
        Leb:
            r1.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Lfa
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.SliderDefaults.Track (Slider.kt:999)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r9, r10, r11)
        Lfa:
            r0 = 0
            long r10 = r4.m2166trackColorWaAFU9c$material3_release(r7, r0)
            long r14 = r4.m2166trackColorWaAFU9c$material3_release(r7, r13)
            r23 = r14
            long r14 = r4.m2165tickColorWaAFU9c$material3_release(r7, r0)
            r26 = r1
            long r0 = r4.m2165tickColorWaAFU9c$material3_release(r7, r13)
            r12 = 0
            r3 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r5, r12, r13, r3)
            float r12 = androidx.compose.material3.SliderKt.getTrackHeight()
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r3, r12)
            r12 = -801023075(0xffffffffd0415b9d, float:-1.2976027E10)
            java.lang.String r13 = "CC(remember):Slider.kt#9igjgp"
            r2 = r26
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r13)
            boolean r12 = r2.changed(r10)
            r9 = r9 & 14
            r13 = 4
            if (r9 != r13) goto L132
            r13 = 1
            goto L133
        L132:
            r13 = 0
        L133:
            r9 = r12 | r13
            r12 = r23
            boolean r16 = r2.changed(r12)
            r9 = r9 | r16
            boolean r16 = r2.changed(r14)
            r9 = r9 | r16
            boolean r16 = r2.changed(r0)
            r9 = r9 | r16
            r23 = r4
            java.lang.Object r4 = r2.rememberedValue()
            if (r9 != 0) goto L159
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r4 != r9) goto L170
        L159:
            androidx.compose.material3.SliderDefaults$Track$1$1 r4 = new androidx.compose.material3.SliderDefaults$Track$1$1
            r9 = r4
            r16 = r12
            r12 = r22
            r18 = r14
            r13 = r16
            r15 = r18
            r17 = r0
            r9.<init>(r10, r12, r13, r15, r17)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r2.updateRememberedValue(r4)
        L170:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r0 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r3, r4, r2, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L182
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L182:
            r4 = r23
            r3 = r5
            r5 = r7
        L186:
            androidx.compose.runtime.ScopeUpdateScope r9 = r2.endRestartGroup()
            if (r9 == 0) goto L19f
            androidx.compose.material3.SliderDefaults$Track$2 r10 = new androidx.compose.material3.SliderDefaults$Track$2
            r0 = r10
            r1 = r21
            r2 = r22
            r6 = r27
            r7 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L19f:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the overload that takes `drawStopIndicator`, `drawTick`, `thumbTrackGapSize` and `trackInsideCornerSize`, see `LegacySliderSample` on how to restore the previous behavior", replaceWith = @kotlin.ReplaceWith(expression = "Track(sliderState, modifier, enabled, colors, drawStopIndicator, drawTick, thumbTrackGapSize, trackInsideCornerSize)", imports = {}))
    public final /* synthetic */ void Track(androidx.compose.material3.SliderState r20, androidx.compose.ui.Modifier r21, androidx.compose.material3.SliderColors r22, boolean r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
            r19 = this;
            r12 = r19
            r13 = r25
            r0 = 593554206(0x2360eb1e, float:1.2192852E-17)
            r1 = r24
            androidx.compose.runtime.Composer r14 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(Track)P(3,2)1079@48295L8,1082@48353L213:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            r1 = r26 & 1
            if (r1 == 0) goto L1b
            r1 = r13 | 6
            r15 = r20
            goto L2d
        L1b:
            r1 = r13 & 6
            r15 = r20
            if (r1 != 0) goto L2c
            boolean r1 = r14.changedInstance(r15)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r13
            goto L2d
        L2c:
            r1 = r13
        L2d:
            r2 = r26 & 2
            if (r2 == 0) goto L34
            r1 = r1 | 48
            goto L47
        L34:
            r3 = r13 & 48
            if (r3 != 0) goto L47
            r3 = r21
            boolean r4 = r14.changed(r3)
            if (r4 == 0) goto L43
            r4 = 32
            goto L45
        L43:
            r4 = 16
        L45:
            r1 = r1 | r4
            goto L49
        L47:
            r3 = r21
        L49:
            r4 = r13 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L62
            r4 = r26 & 4
            if (r4 != 0) goto L5c
            r4 = r22
            boolean r5 = r14.changed(r4)
            if (r5 == 0) goto L5e
            r5 = 256(0x100, float:3.59E-43)
            goto L60
        L5c:
            r4 = r22
        L5e:
            r5 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r5
            goto L64
        L62:
            r4 = r22
        L64:
            r5 = r26 & 8
            if (r5 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r6 = r13 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L7e
            r6 = r23
            boolean r7 = r14.changed(r6)
            if (r7 == 0) goto L7a
            r7 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r7 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r7
            goto L80
        L7e:
            r6 = r23
        L80:
            r7 = r26 & 16
            if (r7 == 0) goto L87
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L87:
            r7 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L97
            boolean r7 = r14.changed(r12)
            if (r7 == 0) goto L94
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r7 = 8192(0x2000, float:1.148E-41)
        L96:
            r1 = r1 | r7
        L97:
            r7 = r1 & 9363(0x2493, float:1.312E-41)
            r8 = 9362(0x2492, float:1.3119E-41)
            if (r7 != r8) goto Laa
            boolean r7 = r14.getSkipping()
            if (r7 != 0) goto La4
            goto Laa
        La4:
            r14.skipToGroupEnd()
            r5 = r6
            goto L140
        Laa:
            r14.startDefaults()
            r7 = r13 & 1
            if (r7 == 0) goto Lc8
            boolean r7 = r14.getDefaultsInvalid()
            if (r7 == 0) goto Lb8
            goto Lc8
        Lb8:
            r14.skipToGroupEnd()
            r2 = r26 & 4
            if (r2 == 0) goto Lc1
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        Lc1:
            r16 = r3
            r17 = r4
        Lc5:
            r18 = r6
            goto Lef
        Lc8:
            if (r2 == 0) goto Lcf
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Ld0
        Lcf:
            r2 = r3
        Ld0:
            r3 = r26 & 4
            if (r3 == 0) goto Ldf
            int r3 = r1 >> 12
            r3 = r3 & 14
            androidx.compose.material3.SliderColors r3 = r12.colors(r14, r3)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            goto Le0
        Ldf:
            r3 = r4
        Le0:
            if (r5 == 0) goto Lea
            r4 = 1
            r16 = r2
            r17 = r3
            r18 = r4
            goto Lef
        Lea:
            r16 = r2
            r17 = r3
            goto Lc5
        Lef:
            r14.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lfe
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1081)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        Lfe:
            float r7 = androidx.compose.material3.SliderKt.access$getThumbTrackGapSize$p()
            float r8 = androidx.compose.material3.SliderKt.access$getTrackInsideCornerSize$p()
            r0 = r1 & 14
            r2 = 14155776(0xd80000, float:1.9836467E-38)
            r0 = r0 | r2
            r2 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            int r2 = r1 >> 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            int r2 = r1 << 3
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r2
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            int r1 = r1 << 12
            r1 = r1 & r2
            r10 = r0 | r1
            r11 = 48
            r5 = 0
            r6 = 0
            r0 = r19
            r1 = r20
            r2 = r16
            r3 = r18
            r4 = r17
            r9 = r14
            r0.m2174Track4EFweAY(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L13a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L13a:
            r3 = r16
            r4 = r17
            r5 = r18
        L140:
            androidx.compose.runtime.ScopeUpdateScope r8 = r14.endRestartGroup()
            if (r8 == 0) goto L159
            androidx.compose.material3.SliderDefaults$Track$3 r9 = new androidx.compose.material3.SliderDefaults$Track$3
            r0 = r9
            r1 = r19
            r2 = r20
            r6 = r25
            r7 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L159:
            return
    }

    /* renamed from: Track-4EFweAY  reason: not valid java name */
    public final void m2173Track4EFweAY(androidx.compose.material3.RangeSliderState r28, androidx.compose.ui.Modifier r29, boolean r30, androidx.compose.material3.SliderColors r31, kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r32, kotlin.jvm.functions.Function3<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.ui.graphics.Color, kotlin.Unit> r33, float r34, float r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r27 = this;
            r12 = r27
            r2 = r28
            r10 = r37
            r11 = r38
            r0 = -541824132(0xffffffffdfb46b7c, float:-2.6001242E19)
            r1 = r36
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(Track)P(5,4,3!3,6:c#ui.unit.Dp,7:c#ui.unit.Dp)1222@54320L8,1223@54389L232,1245@55370L7,1246@55426L706,1241@55223L909:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r11 & 1
            if (r3 == 0) goto L1d
            r3 = r10 | 6
            goto L2d
        L1d:
            r3 = r10 & 6
            if (r3 != 0) goto L2c
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L29
            r3 = 4
            goto L2a
        L29:
            r3 = 2
        L2a:
            r3 = r3 | r10
            goto L2d
        L2c:
            r3 = r10
        L2d:
            r4 = r11 & 2
            if (r4 == 0) goto L34
            r3 = r3 | 48
            goto L47
        L34:
            r5 = r10 & 48
            if (r5 != 0) goto L47
            r5 = r29
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L43
            r6 = 32
            goto L45
        L43:
            r6 = 16
        L45:
            r3 = r3 | r6
            goto L49
        L47:
            r5 = r29
        L49:
            r6 = r11 & 4
            if (r6 == 0) goto L50
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L63
        L50:
            r8 = r10 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L63
            r8 = r30
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L5f
            r9 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r9 = 128(0x80, float:1.8E-43)
        L61:
            r3 = r3 | r9
            goto L65
        L63:
            r8 = r30
        L65:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7e
            r9 = r11 & 8
            if (r9 != 0) goto L78
            r9 = r31
            boolean r14 = r1.changed(r9)
            if (r14 == 0) goto L7a
            r14 = 2048(0x800, float:2.87E-42)
            goto L7c
        L78:
            r9 = r31
        L7a:
            r14 = 1024(0x400, float:1.435E-42)
        L7c:
            r3 = r3 | r14
            goto L80
        L7e:
            r9 = r31
        L80:
            r14 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L9a
            r14 = r11 & 16
            if (r14 != 0) goto L93
            r14 = r32
            boolean r16 = r1.changedInstance(r14)
            if (r16 == 0) goto L95
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L93:
            r14 = r32
        L95:
            r16 = 8192(0x2000, float:1.148E-41)
        L97:
            r3 = r3 | r16
            goto L9c
        L9a:
            r14 = r32
        L9c:
            r16 = r11 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto La7
            r3 = r3 | r17
            r15 = r33
            goto Lba
        La7:
            r17 = r10 & r17
            r15 = r33
            if (r17 != 0) goto Lba
            boolean r18 = r1.changedInstance(r15)
            if (r18 == 0) goto Lb6
            r18 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r18 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r18
        Lba:
            r18 = r11 & 64
            r20 = 1572864(0x180000, float:2.204052E-39)
            if (r18 == 0) goto Lc5
            r3 = r3 | r20
            r0 = r34
            goto Ld8
        Lc5:
            r20 = r10 & r20
            r0 = r34
            if (r20 != 0) goto Ld8
            boolean r21 = r1.changed(r0)
            if (r21 == 0) goto Ld4
            r21 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r21 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r3 = r3 | r21
        Ld8:
            r7 = r11 & 128(0x80, float:1.8E-43)
            r22 = 12582912(0xc00000, float:1.7632415E-38)
            if (r7 == 0) goto Le3
            r3 = r3 | r22
            r13 = r35
            goto Lf6
        Le3:
            r22 = r10 & r22
            r13 = r35
            if (r22 != 0) goto Lf6
            boolean r23 = r1.changed(r13)
            if (r23 == 0) goto Lf2
            r23 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf4
        Lf2:
            r23 = 4194304(0x400000, float:5.877472E-39)
        Lf4:
            r3 = r3 | r23
        Lf6:
            r0 = r11 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto Lfe
            r0 = 100663296(0x6000000, float:2.4074124E-35)
        Lfc:
            r3 = r3 | r0
            goto L10f
        Lfe:
            r0 = 100663296(0x6000000, float:2.4074124E-35)
            r0 = r0 & r10
            if (r0 != 0) goto L10f
            boolean r0 = r1.changed(r12)
            if (r0 == 0) goto L10c
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lfc
        L10c:
            r0 = 33554432(0x2000000, float:9.403955E-38)
            goto Lfc
        L10f:
            r0 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r0 & r3
            r5 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r5) goto L12d
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L11f
            goto L12d
        L11f:
            r1.skipToGroupEnd()
            r3 = r29
            r4 = r8
            r5 = r9
            r9 = r13
            r6 = r14
            r7 = r15
            r8 = r34
            goto L2f2
        L12d:
            r1.startDefaults()
            r0 = r10 & 1
            if (r0 == 0) goto L157
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L13b
            goto L157
        L13b:
            r1.skipToGroupEnd()
            r0 = r11 & 8
            if (r0 == 0) goto L144
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L144:
            r0 = r11 & 16
            if (r0 == 0) goto L14c
            r0 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r0
        L14c:
            r0 = r29
            r4 = r9
            r7 = r13
            r6 = r14
            r9 = r15
            r13 = r3
            r3 = r34
            goto L1de
        L157:
            if (r4 == 0) goto L15e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L160
        L15e:
            r0 = r29
        L160:
            if (r6 == 0) goto L163
            r8 = 1
        L163:
            r4 = r11 & 8
            if (r4 == 0) goto L172
            int r4 = r3 >> 24
            r4 = r4 & 14
            androidx.compose.material3.SliderColors r4 = r12.colors(r1, r4)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L173
        L172:
            r4 = r9
        L173:
            r6 = r11 & 16
            if (r6 == 0) goto L1c2
            r6 = -800729349(0xffffffffd045d6fb, float:-1.3276802E10)
            java.lang.String r9 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r9)
            r6 = r3 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 ^ 3072(0xc00, float:4.305E-42)
            r9 = 2048(0x800, float:2.87E-42)
            if (r6 <= r9) goto L18d
            boolean r6 = r1.changed(r4)
            if (r6 != 0) goto L191
        L18d:
            r6 = r3 & 3072(0xc00, float:4.305E-42)
            if (r6 != r9) goto L193
        L191:
            r6 = 1
            goto L194
        L193:
            r6 = 0
        L194:
            r9 = r3 & 896(0x380, float:1.256E-42)
            r14 = 256(0x100, float:3.59E-43)
            if (r9 != r14) goto L19c
            r9 = 1
            goto L19d
        L19c:
            r9 = 0
        L19d:
            r6 = r6 | r9
            java.lang.Object r9 = r1.rememberedValue()
            if (r6 != 0) goto L1ac
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r9 != r6) goto L1b7
        L1ac:
            androidx.compose.material3.SliderDefaults$Track$9$1 r6 = new androidx.compose.material3.SliderDefaults$Track$9$1
            r6.<init>(r4, r8)
            r9 = r6
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r1.updateRememberedValue(r9)
        L1b7:
            r6 = r9
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r9 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r9
            goto L1c3
        L1c2:
            r6 = r14
        L1c3:
            if (r16 == 0) goto L1ca
            androidx.compose.material3.SliderDefaults$Track$10 r9 = androidx.compose.material3.SliderDefaults$Track$10.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
            goto L1cb
        L1ca:
            r9 = r15
        L1cb:
            if (r18 == 0) goto L1d2
            float r14 = androidx.compose.material3.SliderKt.access$getThumbTrackGapSize$p()
            goto L1d4
        L1d2:
            r14 = r34
        L1d4:
            if (r7 == 0) goto L1db
            float r7 = androidx.compose.material3.SliderKt.access$getTrackInsideCornerSize$p()
            goto L1dc
        L1db:
            r7 = r13
        L1dc:
            r13 = r3
            r3 = r14
        L1de:
            r1.endDefaults()
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L1f0
            r14 = -1
            java.lang.String r15 = "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)"
            r5 = -541824132(0xffffffffdfb46b7c, float:-2.6001242E19)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r13, r14, r15)
        L1f0:
            r5 = 0
            long r14 = r4.m2166trackColorWaAFU9c$material3_release(r8, r5)
            r10 = 1
            long r11 = r4.m2166trackColorWaAFU9c$material3_release(r8, r10)
            r29 = r6
            r30 = r7
            long r6 = r4.m2165tickColorWaAFU9c$material3_release(r8, r5)
            r31 = r6
            long r5 = r4.m2165tickColorWaAFU9c$material3_release(r8, r10)
            r7 = 0
            r33 = r4
            r4 = 0
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r0, r7, r10, r4)
            float r7 = androidx.compose.material3.SliderKt.getTrackHeight()
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r4, r7)
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r10 = 2023513938(0x789c5f52, float:2.5372864E34)
            r34 = r0
            java.lang.String r0 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r0)
            java.lang.Object r0 = r1.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.unit.LayoutDirection r7 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r0 != r7) goto L236
            r0 = 1127481344(0x43340000, float:180.0)
            goto L237
        L236:
            r0 = 0
        L237:
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.RotateKt.rotate(r4, r0)
            r4 = -800695691(0xffffffffd0465a75, float:-1.3311268E10)
            java.lang.String r7 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r7)
            boolean r4 = r1.changedInstance(r2)
            boolean r7 = r1.changed(r14)
            r4 = r4 | r7
            boolean r7 = r1.changed(r11)
            r4 = r4 | r7
            r10 = r8
            r7 = r31
            boolean r18 = r1.changed(r7)
            r4 = r4 | r18
            boolean r18 = r1.changed(r5)
            r4 = r4 | r18
            r18 = 3670016(0x380000, float:5.142788E-39)
            r2 = r13 & r18
            r31 = r10
            r10 = 1048576(0x100000, float:1.469368E-39)
            if (r2 != r10) goto L26c
            r2 = 1
            goto L26d
        L26c:
            r2 = 0
        L26d:
            r2 = r2 | r4
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r13
            r10 = 8388608(0x800000, float:1.1754944E-38)
            if (r4 != r10) goto L277
            r4 = 1
            goto L278
        L277:
            r4 = 0
        L278:
            r2 = r2 | r4
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r13
            r4 = r4 ^ 24576(0x6000, float:3.4438E-41)
            r10 = 16384(0x4000, float:2.2959E-41)
            if (r4 <= r10) goto L28f
            r4 = r29
            boolean r18 = r1.changed(r4)
            if (r18 != 0) goto L28c
            goto L291
        L28c:
            r35 = r14
            goto L297
        L28f:
            r4 = r29
        L291:
            r35 = r14
            r14 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r14 != r10) goto L299
        L297:
            r10 = 1
            goto L29a
        L299:
            r10 = 0
        L29a:
            r2 = r2 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r13
            r13 = 131072(0x20000, float:1.83671E-40)
            if (r10 != r13) goto L2a5
            r16 = 1
            goto L2a7
        L2a5:
            r16 = 0
        L2a7:
            r2 = r2 | r16
            java.lang.Object r10 = r1.rememberedValue()
            if (r2 != 0) goto L2b7
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r10 != r2) goto L2d5
        L2b7:
            androidx.compose.material3.SliderDefaults$Track$11$1 r2 = new androidx.compose.material3.SliderDefaults$Track$11$1
            r13 = r2
            r15 = r35
            r14 = r28
            r17 = r11
            r19 = r7
            r21 = r5
            r23 = r3
            r24 = r30
            r25 = r4
            r26 = r9
            r13.<init>(r14, r15, r17, r19, r21, r23, r24, r25, r26)
            r10 = r2
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r1.updateRememberedValue(r10)
        L2d5:
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r2 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r0, r10, r1, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2e7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2e7:
            r5 = r33
            r8 = r3
            r6 = r4
            r7 = r9
            r9 = r30
            r4 = r31
            r3 = r34
        L2f2:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L30b
            androidx.compose.material3.SliderDefaults$Track$12 r13 = new androidx.compose.material3.SliderDefaults$Track$12
            r0 = r13
            r1 = r27
            r2 = r28
            r10 = r37
            r11 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L30b:
            return
    }

    /* renamed from: Track-4EFweAY  reason: not valid java name */
    public final void m2174Track4EFweAY(androidx.compose.material3.SliderState r28, androidx.compose.ui.Modifier r29, boolean r30, androidx.compose.material3.SliderColors r31, kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r32, kotlin.jvm.functions.Function3<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.ui.graphics.Color, kotlin.Unit> r33, float r34, float r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r27 = this;
            r12 = r27
            r2 = r28
            r10 = r37
            r11 = r38
            r0 = 49984771(0x2fab503, float:3.6838094E-37)
            r1 = r36
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(Track)P(5,4,3!3,6:c#ui.unit.Dp,7:c#ui.unit.Dp)1114@49756L8,1115@49825L232,1137@50806L7,1138@50862L595,1133@50659L798:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r11 & 1
            if (r3 == 0) goto L1d
            r3 = r10 | 6
            goto L2d
        L1d:
            r3 = r10 & 6
            if (r3 != 0) goto L2c
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L29
            r3 = 4
            goto L2a
        L29:
            r3 = 2
        L2a:
            r3 = r3 | r10
            goto L2d
        L2c:
            r3 = r10
        L2d:
            r4 = r11 & 2
            if (r4 == 0) goto L34
            r3 = r3 | 48
            goto L47
        L34:
            r5 = r10 & 48
            if (r5 != 0) goto L47
            r5 = r29
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L43
            r6 = 32
            goto L45
        L43:
            r6 = 16
        L45:
            r3 = r3 | r6
            goto L49
        L47:
            r5 = r29
        L49:
            r6 = r11 & 4
            if (r6 == 0) goto L50
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L63
        L50:
            r8 = r10 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L63
            r8 = r30
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L5f
            r9 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r9 = 128(0x80, float:1.8E-43)
        L61:
            r3 = r3 | r9
            goto L65
        L63:
            r8 = r30
        L65:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7e
            r9 = r11 & 8
            if (r9 != 0) goto L78
            r9 = r31
            boolean r14 = r1.changed(r9)
            if (r14 == 0) goto L7a
            r14 = 2048(0x800, float:2.87E-42)
            goto L7c
        L78:
            r9 = r31
        L7a:
            r14 = 1024(0x400, float:1.435E-42)
        L7c:
            r3 = r3 | r14
            goto L80
        L7e:
            r9 = r31
        L80:
            r14 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L9a
            r14 = r11 & 16
            if (r14 != 0) goto L93
            r14 = r32
            boolean r16 = r1.changedInstance(r14)
            if (r16 == 0) goto L95
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L93:
            r14 = r32
        L95:
            r16 = 8192(0x2000, float:1.148E-41)
        L97:
            r3 = r3 | r16
            goto L9c
        L9a:
            r14 = r32
        L9c:
            r16 = r11 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto La7
            r3 = r3 | r17
            r15 = r33
            goto Lba
        La7:
            r17 = r10 & r17
            r15 = r33
            if (r17 != 0) goto Lba
            boolean r18 = r1.changedInstance(r15)
            if (r18 == 0) goto Lb6
            r18 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r18 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r18
        Lba:
            r18 = r11 & 64
            r20 = 1572864(0x180000, float:2.204052E-39)
            if (r18 == 0) goto Lc5
            r3 = r3 | r20
            r0 = r34
            goto Ld8
        Lc5:
            r20 = r10 & r20
            r0 = r34
            if (r20 != 0) goto Ld8
            boolean r21 = r1.changed(r0)
            if (r21 == 0) goto Ld4
            r21 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r21 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r3 = r3 | r21
        Ld8:
            r7 = r11 & 128(0x80, float:1.8E-43)
            r22 = 12582912(0xc00000, float:1.7632415E-38)
            if (r7 == 0) goto Le3
            r3 = r3 | r22
            r13 = r35
            goto Lf6
        Le3:
            r22 = r10 & r22
            r13 = r35
            if (r22 != 0) goto Lf6
            boolean r23 = r1.changed(r13)
            if (r23 == 0) goto Lf2
            r23 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf4
        Lf2:
            r23 = 4194304(0x400000, float:5.877472E-39)
        Lf4:
            r3 = r3 | r23
        Lf6:
            r0 = r11 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto Lfe
            r0 = 100663296(0x6000000, float:2.4074124E-35)
        Lfc:
            r3 = r3 | r0
            goto L10f
        Lfe:
            r0 = 100663296(0x6000000, float:2.4074124E-35)
            r0 = r0 & r10
            if (r0 != 0) goto L10f
            boolean r0 = r1.changed(r12)
            if (r0 == 0) goto L10c
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lfc
        L10c:
            r0 = 33554432(0x2000000, float:9.403955E-38)
            goto Lfc
        L10f:
            r0 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r0 & r3
            r5 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r5) goto L12d
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L11f
            goto L12d
        L11f:
            r1.skipToGroupEnd()
            r3 = r29
            r4 = r8
            r5 = r9
            r9 = r13
            r6 = r14
            r7 = r15
            r8 = r34
            goto L2f2
        L12d:
            r1.startDefaults()
            r0 = r10 & 1
            if (r0 == 0) goto L157
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L13b
            goto L157
        L13b:
            r1.skipToGroupEnd()
            r0 = r11 & 8
            if (r0 == 0) goto L144
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L144:
            r0 = r11 & 16
            if (r0 == 0) goto L14c
            r0 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r0
        L14c:
            r0 = r29
            r4 = r9
            r7 = r13
            r6 = r14
            r9 = r15
            r13 = r3
            r3 = r34
            goto L1de
        L157:
            if (r4 == 0) goto L15e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L160
        L15e:
            r0 = r29
        L160:
            if (r6 == 0) goto L163
            r8 = 1
        L163:
            r4 = r11 & 8
            if (r4 == 0) goto L172
            int r4 = r3 >> 24
            r4 = r4 & 14
            androidx.compose.material3.SliderColors r4 = r12.colors(r1, r4)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L173
        L172:
            r4 = r9
        L173:
            r6 = r11 & 16
            if (r6 == 0) goto L1c2
            r6 = -800875397(0xffffffffd0439c7b, float:-1.3127249E10)
            java.lang.String r9 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r9)
            r6 = r3 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 ^ 3072(0xc00, float:4.305E-42)
            r9 = 2048(0x800, float:2.87E-42)
            if (r6 <= r9) goto L18d
            boolean r6 = r1.changed(r4)
            if (r6 != 0) goto L191
        L18d:
            r6 = r3 & 3072(0xc00, float:4.305E-42)
            if (r6 != r9) goto L193
        L191:
            r6 = 1
            goto L194
        L193:
            r6 = 0
        L194:
            r9 = r3 & 896(0x380, float:1.256E-42)
            r14 = 256(0x100, float:3.59E-43)
            if (r9 != r14) goto L19c
            r9 = 1
            goto L19d
        L19c:
            r9 = 0
        L19d:
            r6 = r6 | r9
            java.lang.Object r9 = r1.rememberedValue()
            if (r6 != 0) goto L1ac
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r9 != r6) goto L1b7
        L1ac:
            androidx.compose.material3.SliderDefaults$Track$4$1 r6 = new androidx.compose.material3.SliderDefaults$Track$4$1
            r6.<init>(r4, r8)
            r9 = r6
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r1.updateRememberedValue(r9)
        L1b7:
            r6 = r9
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r9 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r9
            goto L1c3
        L1c2:
            r6 = r14
        L1c3:
            if (r16 == 0) goto L1ca
            androidx.compose.material3.SliderDefaults$Track$5 r9 = androidx.compose.material3.SliderDefaults$Track$5.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
            goto L1cb
        L1ca:
            r9 = r15
        L1cb:
            if (r18 == 0) goto L1d2
            float r14 = androidx.compose.material3.SliderKt.access$getThumbTrackGapSize$p()
            goto L1d4
        L1d2:
            r14 = r34
        L1d4:
            if (r7 == 0) goto L1db
            float r7 = androidx.compose.material3.SliderKt.access$getTrackInsideCornerSize$p()
            goto L1dc
        L1db:
            r7 = r13
        L1dc:
            r13 = r3
            r3 = r14
        L1de:
            r1.endDefaults()
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L1f0
            r14 = -1
            java.lang.String r15 = "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)"
            r5 = 49984771(0x2fab503, float:3.6838094E-37)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r13, r14, r15)
        L1f0:
            r5 = 0
            long r14 = r4.m2166trackColorWaAFU9c$material3_release(r8, r5)
            r10 = 1
            long r11 = r4.m2166trackColorWaAFU9c$material3_release(r8, r10)
            r29 = r6
            r30 = r7
            long r6 = r4.m2165tickColorWaAFU9c$material3_release(r8, r5)
            r31 = r6
            long r5 = r4.m2165tickColorWaAFU9c$material3_release(r8, r10)
            r7 = 0
            r33 = r4
            r4 = 0
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r0, r7, r10, r4)
            float r7 = androidx.compose.material3.SliderKt.getTrackHeight()
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r4, r7)
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r10 = 2023513938(0x789c5f52, float:2.5372864E34)
            r34 = r0
            java.lang.String r0 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r0)
            java.lang.Object r0 = r1.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.unit.LayoutDirection r7 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r0 != r7) goto L236
            r0 = 1127481344(0x43340000, float:180.0)
            goto L237
        L236:
            r0 = 0
        L237:
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.RotateKt.rotate(r4, r0)
            r4 = -800841850(0xffffffffd0441f86, float:-1.3161601E10)
            java.lang.String r7 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r7)
            boolean r4 = r1.changedInstance(r2)
            boolean r7 = r1.changed(r14)
            r4 = r4 | r7
            boolean r7 = r1.changed(r11)
            r4 = r4 | r7
            r10 = r8
            r7 = r31
            boolean r18 = r1.changed(r7)
            r4 = r4 | r18
            boolean r18 = r1.changed(r5)
            r4 = r4 | r18
            r18 = 3670016(0x380000, float:5.142788E-39)
            r2 = r13 & r18
            r31 = r10
            r10 = 1048576(0x100000, float:1.469368E-39)
            if (r2 != r10) goto L26c
            r2 = 1
            goto L26d
        L26c:
            r2 = 0
        L26d:
            r2 = r2 | r4
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r13
            r10 = 8388608(0x800000, float:1.1754944E-38)
            if (r4 != r10) goto L277
            r4 = 1
            goto L278
        L277:
            r4 = 0
        L278:
            r2 = r2 | r4
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r13
            r4 = r4 ^ 24576(0x6000, float:3.4438E-41)
            r10 = 16384(0x4000, float:2.2959E-41)
            if (r4 <= r10) goto L28f
            r4 = r29
            boolean r18 = r1.changed(r4)
            if (r18 != 0) goto L28c
            goto L291
        L28c:
            r35 = r14
            goto L297
        L28f:
            r4 = r29
        L291:
            r35 = r14
            r14 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r14 != r10) goto L299
        L297:
            r10 = 1
            goto L29a
        L299:
            r10 = 0
        L29a:
            r2 = r2 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r13
            r13 = 131072(0x20000, float:1.83671E-40)
            if (r10 != r13) goto L2a5
            r16 = 1
            goto L2a7
        L2a5:
            r16 = 0
        L2a7:
            r2 = r2 | r16
            java.lang.Object r10 = r1.rememberedValue()
            if (r2 != 0) goto L2b7
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r10 != r2) goto L2d5
        L2b7:
            androidx.compose.material3.SliderDefaults$Track$6$1 r2 = new androidx.compose.material3.SliderDefaults$Track$6$1
            r13 = r2
            r15 = r35
            r14 = r28
            r17 = r11
            r19 = r7
            r21 = r5
            r23 = r3
            r24 = r30
            r25 = r4
            r26 = r9
            r13.<init>(r14, r15, r17, r19, r21, r23, r24, r25, r26)
            r10 = r2
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r1.updateRememberedValue(r10)
        L2d5:
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r2 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r0, r10, r1, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2e7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2e7:
            r5 = r33
            r8 = r3
            r6 = r4
            r7 = r9
            r9 = r30
            r4 = r31
            r3 = r34
        L2f2:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L30b
            androidx.compose.material3.SliderDefaults$Track$7 r13 = new androidx.compose.material3.SliderDefaults$Track$7
            r0 = r13
            r1 = r27
            r2 = r28
            r10 = r37
            r11 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L30b:
            return
    }

    public final androidx.compose.material3.SliderColors colors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(colors)845@36907L11:Slider.kt#uh7d8r"
            r1 = 1376295968(0x52089c20, float:1.4668372E11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SliderDefaults.colors (Slider.kt:845)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.SliderColors r5 = r3.getDefaultSliderColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: colors-q0g_0yA  reason: not valid java name */
    public final androidx.compose.material3.SliderColors m2175colorsq0g_0yA(long r28, long r30, long r32, long r34, long r36, long r38, long r40, long r42, long r44, long r46, androidx.compose.runtime.Composer r48, int r49, int r50, int r51) {
            r27 = this;
            r0 = r48
            r1 = r51
            java.lang.String r2 = "C(colors)P(9:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.graphics.Color,8:c#ui.graphics.Color,7:c#ui.graphics.Color,6:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color,5:c#ui.graphics.Color,4:c#ui.graphics.Color)887@39230L11:Slider.kt#uh7d8r"
            r3 = 885588574(0x34c9025e, float:3.744089E-7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r28
        L1a:
            r2 = r1 & 2
            if (r2 == 0) goto L26
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r9 = r4
            goto L28
        L26:
            r9 = r30
        L28:
            r2 = r1 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r11 = r4
            goto L36
        L34:
            r11 = r32
        L36:
            r2 = r1 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L44
        L42:
            r13 = r34
        L44:
            r2 = r1 & 16
            if (r2 == 0) goto L50
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r15 = r4
            goto L52
        L50:
            r15 = r36
        L52:
            r2 = r1 & 32
            if (r2 == 0) goto L5f
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r17 = r4
            goto L61
        L5f:
            r17 = r38
        L61:
            r2 = r1 & 64
            if (r2 == 0) goto L6e
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r19 = r4
            goto L70
        L6e:
            r19 = r40
        L70:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L7d
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r21 = r4
            goto L7f
        L7d:
            r21 = r42
        L7f:
            r2 = r1 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L8c
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r23 = r4
            goto L8e
        L8c:
            r23 = r44
        L8e:
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L9b
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            r25 = r1
            goto L9d
        L9b:
            r25 = r46
        L9d:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lac
            java.lang.String r1 = "androidx.compose.material3.SliderDefaults.colors (Slider.kt:887)"
            r2 = r49
            r4 = r50
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r2, r4, r1)
        Lac:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r27
            androidx.compose.material3.SliderColors r6 = r2.getDefaultSliderColors$material3_release(r1)
            androidx.compose.material3.SliderColors r1 = r6.m2153copyK518z4(r7, r9, r11, r13, r15, r17, r19, r21, r23, r25)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lc6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc6:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r48)
            return r1
    }

    public final androidx.compose.material3.SliderColors getDefaultSliderColors$material3_release(androidx.compose.material3.ColorScheme r35) {
            r34 = this;
            r0 = r35
            androidx.compose.material3.SliderColors r1 = r35.getDefaultSliderColorsCached$material3_release()
            if (r1 != 0) goto Ld3
            androidx.compose.material3.SliderColors r1 = new androidx.compose.material3.SliderColors
            r2 = r1
            androidx.compose.material3.tokens.SliderTokens r3 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getHandleColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.SliderTokens r5 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getActiveTrackColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r5)
            androidx.compose.material3.tokens.SliderTokens r7 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getInactiveTrackColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r7)
            androidx.compose.material3.tokens.SliderTokens r9 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getInactiveTrackColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r9)
            androidx.compose.material3.tokens.SliderTokens r11 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r11 = r11.getActiveTrackColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r11)
            androidx.compose.material3.tokens.SliderTokens r13 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r13 = r13.getDisabledHandleColor()
            long r14 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r13)
            androidx.compose.material3.tokens.SliderTokens r13 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r16 = r13.getDisabledHandleOpacity()
            r20 = 14
            r21 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r14, r16, r17, r18, r19, r20, r21)
            r24 = r1
            r25 = r2
            long r1 = r35.m1595getSurface0d7_KjU()
            long r13 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r13, r1)
            androidx.compose.material3.tokens.SliderTokens r1 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledActiveTrackColor()
            long r15 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SliderTokens r1 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r17 = r1.getDisabledActiveTrackOpacity()
            r21 = 14
            r22 = 0
            r20 = 0
            long r15 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r15, r17, r18, r19, r20, r21, r22)
            androidx.compose.material3.tokens.SliderTokens r1 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledInactiveTrackColor()
            long r26 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SliderTokens r1 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r28 = r1.getDisabledInactiveTrackOpacity()
            r32 = 14
            r33 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            long r17 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r26, r28, r29, r30, r31, r32, r33)
            androidx.compose.material3.tokens.SliderTokens r1 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledInactiveTrackColor()
            long r26 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SliderTokens r1 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r28 = r1.getDisabledInactiveTrackOpacity()
            long r19 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r26, r28, r29, r30, r31, r32, r33)
            androidx.compose.material3.tokens.SliderTokens r1 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledActiveTrackColor()
            long r26 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SliderTokens r1 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r28 = r1.getDisabledActiveTrackOpacity()
            long r21 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r26, r28, r29, r30, r31, r32, r33)
            r23 = 0
            r2 = r25
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23)
            r1 = r24
            r0.setDefaultSliderColorsCached$material3_release(r1)
        Ld3:
            return r1
    }

    /* renamed from: getTickSize-D9Ej5fM  reason: not valid java name */
    public final float m2176getTickSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SliderDefaults.TickSize
            return r0
    }

    /* renamed from: getTrackStopIndicatorSize-D9Ej5fM  reason: not valid java name */
    public final float m2177getTrackStopIndicatorSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SliderDefaults.TrackStopIndicatorSize
            return r0
    }
}
