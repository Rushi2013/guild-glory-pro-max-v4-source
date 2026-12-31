package androidx.compose.material3;
/* compiled from: ProgressIndicator.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\u001aR\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\\\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00102\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b3\u00104\u001a0\u0010%\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b5\u00106\u001aD\u0010%\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b7\u00108\u001a8\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001aL\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u0010;\u001aH\u0010<\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001am\u0010<\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00102\u001a\u00020\u00052\u0019\b\u0002\u0010?\u001a\u0013\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020&0@¢\u0006\u0002\bBH\u0007ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001a0\u0010<\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+H\u0007ø\u0001\u0000¢\u0006\u0004\bE\u0010F\u001a:\u0010<\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\bG\u0010H\u001aD\u0010<\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00102\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\bI\u0010J\u001a8\u0010<\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+H\u0007ø\u0001\u0000¢\u0006\u0004\bK\u0010L\u001aB\u0010<\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b=\u0010M\u001a6\u0010N\u001a\u00020&*\u00020A2\u0006\u0010O\u001a\u00020\u00012\u0006\u0010P\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\u0006\u0010Q\u001a\u00020RH\u0002ø\u0001\u0000¢\u0006\u0004\bS\u0010T\u001a&\u0010U\u001a\u00020&*\u00020A2\u0006\u0010*\u001a\u00020+2\u0006\u0010Q\u001a\u00020RH\u0002ø\u0001\u0000¢\u0006\u0004\bV\u0010W\u001a6\u0010X\u001a\u00020&*\u00020A2\u0006\u0010O\u001a\u00020\u00012\u0006\u0010P\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\u0006\u0010Q\u001a\u00020RH\u0002ø\u0001\u0000¢\u0006\u0004\bY\u0010T\u001a>\u0010Z\u001a\u00020&*\u00020A2\u0006\u0010O\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\u0006\u0010Q\u001a\u00020RH\u0002ø\u0001\u0000¢\u0006\u0004\b[\u0010\\\u001a>\u0010]\u001a\u00020&*\u00020A2\u0006\u0010^\u001a\u00020\u00012\u0006\u0010_\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010.\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\b`\u0010a\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\"\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0016\u001a\u00020\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0017\u0010\u0007\"\u0016\u0010\u0018\u001a\u00020\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0019\u0010\u0007\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010#\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u000e\u0010$\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006b"}, d2 = {"BaseRotationAngle", "", "CircularEasing", "Landroidx/compose/animation/core/CubicBezierEasing;", "CircularIndicatorDiameter", "Landroidx/compose/ui/unit/Dp;", "getCircularIndicatorDiameter", "()F", "F", "FirstLineHeadDelay", "", "FirstLineHeadDuration", "FirstLineHeadEasing", "FirstLineTailDelay", "FirstLineTailDuration", "FirstLineTailEasing", "HeadAndTailAnimationDuration", "HeadAndTailDelayDuration", "IncreaseSemanticsBounds", "Landroidx/compose/ui/Modifier;", "JumpRotationAngle", "LinearAnimationDuration", "LinearIndicatorHeight", "getLinearIndicatorHeight", "LinearIndicatorWidth", "getLinearIndicatorWidth", "RotationAngleOffset", "RotationDuration", "RotationsPerCycle", "SecondLineHeadDelay", "SecondLineHeadDuration", "SecondLineHeadEasing", "SecondLineTailDelay", "SecondLineTailDuration", "SecondLineTailEasing", "SemanticsBoundsPadding", "StartAngleOffset", "CircularProgressIndicator", "", "progress", "Lkotlin/Function0;", "modifier", "color", "Landroidx/compose/ui/graphics/Color;", "strokeWidth", "trackColor", "strokeCap", "Landroidx/compose/ui/graphics/StrokeCap;", "CircularProgressIndicator-DUhRLBM", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "gapSize", "CircularProgressIndicator-IyT6zlY", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JFJIFLandroidx/compose/runtime/Composer;II)V", "CircularProgressIndicator-aM-cp0Q", "(Landroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "CircularProgressIndicator-LxG7B9w", "(Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "CircularProgressIndicator-MBs18nI", "(FLandroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "(FLandroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator", "LinearProgressIndicator-_5eSR-E", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "drawStopIndicator", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "LinearProgressIndicator-GJbTh5U", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JJIFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-RIQooxk", "(Landroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-2cYBFYY", "(Landroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-rIrjwxo", "(Landroidx/compose/ui/Modifier;JJIFLandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-eaDK9VM", "(FLandroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "(FLandroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "drawCircularIndicator", "startAngle", "sweep", "stroke", "Landroidx/compose/ui/graphics/drawscope/Stroke;", "drawCircularIndicator-42QJj7c", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawCircularIndicatorTrack", "drawCircularIndicatorTrack-bw27NRU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawDeterminateCircularIndicator", "drawDeterminateCircularIndicator-42QJj7c", "drawIndeterminateCircularIndicator", "drawIndeterminateCircularIndicator-hrjfTZI", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawLinearIndicator", "startFraction", "endFraction", "drawLinearIndicator-qYKTg0g", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJFI)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ProgressIndicatorKt {
    private static final float BaseRotationAngle = 286.0f;
    private static final androidx.compose.animation.core.CubicBezierEasing CircularEasing = null;
    private static final float CircularIndicatorDiameter = 0.0f;
    private static final int FirstLineHeadDelay = 0;
    private static final int FirstLineHeadDuration = 750;
    private static final androidx.compose.animation.core.CubicBezierEasing FirstLineHeadEasing = null;
    private static final int FirstLineTailDelay = 333;
    private static final int FirstLineTailDuration = 850;
    private static final androidx.compose.animation.core.CubicBezierEasing FirstLineTailEasing = null;
    private static final int HeadAndTailAnimationDuration = 666;
    private static final int HeadAndTailDelayDuration = 666;
    private static final androidx.compose.ui.Modifier IncreaseSemanticsBounds = null;
    private static final float JumpRotationAngle = 290.0f;
    private static final int LinearAnimationDuration = 1800;
    private static final float LinearIndicatorHeight = 0.0f;
    private static final float LinearIndicatorWidth = 0.0f;
    private static final float RotationAngleOffset = 216.0f;
    private static final int RotationDuration = 1332;
    private static final int RotationsPerCycle = 5;
    private static final int SecondLineHeadDelay = 1000;
    private static final int SecondLineHeadDuration = 567;
    private static final androidx.compose.animation.core.CubicBezierEasing SecondLineHeadEasing = null;
    private static final int SecondLineTailDelay = 1267;
    private static final int SecondLineTailDuration = 533;
    private static final androidx.compose.animation.core.CubicBezierEasing SecondLineTailEasing = null;
    private static final float SemanticsBoundsPadding = 0.0f;
    private static final float StartAngleOffset = -90.0f;

    static {
            r0 = 10
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ProgressIndicatorKt.SemanticsBoundsPadding = r0
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$1 r2 = androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$1.INSTANCE
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.layout.LayoutModifierKt.layout(r1, r2)
            androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$2 r2 = androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$2.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r3 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r1, r3, r2)
            r2 = 0
            r4 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r1, r4, r0, r3, r2)
            androidx.compose.material3.ProgressIndicatorKt.IncreaseSemanticsBounds = r0
            r0 = 240(0xf0, float:3.36E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ProgressIndicatorKt.LinearIndicatorWidth = r0
            androidx.compose.material3.tokens.ProgressIndicatorTokens r0 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            float r0 = r0.m3148getTrackThicknessD9Ej5fM()
            androidx.compose.material3.ProgressIndicatorKt.LinearIndicatorHeight = r0
            androidx.compose.material3.tokens.ProgressIndicatorTokens r0 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            float r0 = r0.m3145getSizeD9Ej5fM()
            androidx.compose.material3.tokens.ProgressIndicatorTokens r1 = androidx.compose.material3.tokens.ProgressIndicatorTokens.INSTANCE
            float r1 = r1.m3148getTrackThicknessD9Ej5fM()
            r2 = 2
            float r2 = (float) r2
            float r1 = r1 * r2
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            float r0 = r0 - r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ProgressIndicatorKt.CircularIndicatorDiameter = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 1045220557(0x3e4ccccd, float:0.2)
            r2 = 1061997773(0x3f4ccccd, float:0.8)
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1, r4, r2, r3)
            androidx.compose.material3.ProgressIndicatorKt.FirstLineHeadEasing = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r2 = 1053609165(0x3ecccccd, float:0.4)
            r0.<init>(r2, r4, r3, r3)
            androidx.compose.material3.ProgressIndicatorKt.FirstLineTailEasing = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r5 = 1059481190(0x3f266666, float:0.65)
            r0.<init>(r4, r4, r5, r3)
            androidx.compose.material3.ProgressIndicatorKt.SecondLineHeadEasing = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r5 = 1036831949(0x3dcccccd, float:0.1)
            r6 = 1055286886(0x3ee66666, float:0.45)
            r0.<init>(r5, r4, r6, r3)
            androidx.compose.material3.ProgressIndicatorKt.SecondLineTailEasing = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r0.<init>(r2, r4, r1, r3)
            androidx.compose.material3.ProgressIndicatorKt.CircularEasing = r0
            return
    }

    @kotlin.Deprecated(message = "Use the overload that takes `progress` as a lambda", replaceWith = @kotlin.ReplaceWith(expression = "CircularProgressIndicator(\nprogress = { progress },\nmodifier = modifier,\ncolor = color,\nstrokeWidth = strokeWidth,\ntrackColor = trackColor,\nstrokeCap = strokeCap,\n)", imports = {}))
    /* renamed from: CircularProgressIndicator-DUhRLBM  reason: not valid java name */
    public static final void m2044CircularProgressIndicatorDUhRLBM(float r22, androidx.compose.ui.Modifier r23, long r24, float r26, long r27, int r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
            r1 = r22
            r9 = r31
            r0 = -1472321743(0xffffffffa83e2731, float:-1.0555617E-14)
            r2 = r30
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(CircularProgressIndicator)P(2,1,0:c#ui.graphics.Color,4:c#ui.unit.Dp,5:c#ui.graphics.Color,3:c#ui.graphics.StrokeCap)730@30011L13,732@30145L18,736@30302L12,735@30256L216:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r32 & 1
            if (r3 == 0) goto L19
            r3 = r9 | 6
            goto L29
        L19:
            r3 = r9 & 6
            if (r3 != 0) goto L28
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L25
            r3 = 4
            goto L26
        L25:
            r3 = 2
        L26:
            r3 = r3 | r9
            goto L29
        L28:
            r3 = r9
        L29:
            r5 = r32 & 2
            if (r5 == 0) goto L30
            r3 = r3 | 48
            goto L43
        L30:
            r6 = r9 & 48
            if (r6 != 0) goto L43
            r6 = r23
            boolean r7 = r2.changed(r6)
            if (r7 == 0) goto L3f
            r7 = 32
            goto L41
        L3f:
            r7 = 16
        L41:
            r3 = r3 | r7
            goto L45
        L43:
            r6 = r23
        L45:
            r7 = r9 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L5e
            r7 = r32 & 4
            if (r7 != 0) goto L58
            r7 = r24
            boolean r10 = r2.changed(r7)
            if (r10 == 0) goto L5a
            r10 = 256(0x100, float:3.59E-43)
            goto L5c
        L58:
            r7 = r24
        L5a:
            r10 = 128(0x80, float:1.8E-43)
        L5c:
            r3 = r3 | r10
            goto L60
        L5e:
            r7 = r24
        L60:
            r10 = r32 & 8
            if (r10 == 0) goto L67
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7a
        L67:
            r11 = r9 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L7a
            r11 = r26
            boolean r12 = r2.changed(r11)
            if (r12 == 0) goto L76
            r12 = 2048(0x800, float:2.87E-42)
            goto L78
        L76:
            r12 = 1024(0x400, float:1.435E-42)
        L78:
            r3 = r3 | r12
            goto L7c
        L7a:
            r11 = r26
        L7c:
            r12 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L95
            r12 = r32 & 16
            if (r12 != 0) goto L8f
            r12 = r27
            boolean r14 = r2.changed(r12)
            if (r14 == 0) goto L91
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L93
        L8f:
            r12 = r27
        L91:
            r14 = 8192(0x2000, float:1.148E-41)
        L93:
            r3 = r3 | r14
            goto L97
        L95:
            r12 = r27
        L97:
            r14 = r32 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto L9f
            r3 = r3 | r15
            goto Lb2
        L9f:
            r15 = r15 & r9
            if (r15 != 0) goto Lb2
            r15 = r29
            boolean r16 = r2.changed(r15)
            if (r16 == 0) goto Lad
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Laf
        Lad:
            r16 = 65536(0x10000, float:9.1835E-41)
        Laf:
            r3 = r3 | r16
            goto Lb4
        Lb2:
            r15 = r29
        Lb4:
            r16 = 74899(0x12493, float:1.04956E-40)
            r4 = r3 & r16
            r0 = 74898(0x12492, float:1.04954E-40)
            if (r4 != r0) goto Lcd
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto Lc5
            goto Lcd
        Lc5:
            r2.skipToGroupEnd()
            r3 = r7
            r5 = r11
            r8 = r15
            goto L18a
        Lcd:
            r2.startDefaults()
            r0 = r9 & 1
            r4 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto Lf1
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto Lde
            goto Lf1
        Lde:
            r2.skipToGroupEnd()
            r0 = r32 & 4
            if (r0 == 0) goto Le7
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Le7:
            r0 = r32 & 16
            if (r0 == 0) goto Lec
            r3 = r3 & r4
        Lec:
            r10 = r3
            r0 = r11
            r3 = r12
            r5 = r15
            goto L127
        Lf1:
            if (r5 == 0) goto Lf8
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r6 = r0
        Lf8:
            r0 = r32 & 4
            r5 = 6
            if (r0 == 0) goto L105
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r7 = r0.getCircularColor(r2, r5)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L105:
            if (r10 == 0) goto L10e
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r0 = r0.m2040getCircularStrokeWidthD9Ej5fM()
            r11 = r0
        L10e:
            r0 = r32 & 16
            if (r0 == 0) goto L11b
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r12 = r0.getCircularTrackColor(r2, r5)
            r0 = r3 & r4
            r3 = r0
        L11b:
            if (r14 == 0) goto Lec
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r0 = r0.m2037getCircularDeterminateStrokeCapKaPHkGw()
            r5 = r0
            r10 = r3
            r0 = r11
            r3 = r12
        L127:
            r2.endDefaults()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L139
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:735)"
            r13 = -1472321743(0xffffffffa83e2731, float:-1.0555617E-14)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r10, r11, r12)
        L139:
            r11 = -291425076(0xffffffffeea134cc, float:-2.4945457E28)
            java.lang.String r12 = "CC(remember):ProgressIndicator.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r11, r12)
            r11 = r10 & 14
            r12 = 4
            if (r11 != r12) goto L148
            r11 = 1
            goto L149
        L148:
            r11 = 0
        L149:
            java.lang.Object r12 = r2.rememberedValue()
            if (r11 != 0) goto L157
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L162
        L157:
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1 r11 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7$1
            r11.<init>(r1)
            r12 = r11
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            r2.updateRememberedValue(r12)
        L162:
            r11 = r12
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r12 = 524272(0x7fff0, float:7.34662E-40)
            r20 = r10 & r12
            r21 = 64
            r18 = 0
            r10 = r11
            r11 = r6
            r12 = r7
            r14 = r0
            r15 = r3
            r17 = r5
            r19 = r2
            m2046CircularProgressIndicatorIyT6zlY(r10, r11, r12, r14, r15, r17, r18, r19, r20, r21)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L186
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L186:
            r12 = r3
            r3 = r7
            r8 = r5
            r5 = r0
        L18a:
            androidx.compose.runtime.ScopeUpdateScope r11 = r2.endRestartGroup()
            if (r11 == 0) goto L1a3
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8 r14 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
            r0 = r14
            r1 = r22
            r2 = r6
            r6 = r12
            r9 = r31
            r10 = r32
            r0.<init>(r1, r2, r3, r5, r6, r8, r9, r10)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r11.updateScope(r14)
        L1a3:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the overload that takes `gapSize`, see `LegacyCircularProgressIndicatorSample` on how to restore the previous behavior", replaceWith = @kotlin.ReplaceWith(expression = "CircularProgressIndicator(progress, modifier, color, strokeWidth, trackColor, strokeCap, gapSize)", imports = {}))
    /* renamed from: CircularProgressIndicator-DUhRLBM  reason: not valid java name */
    public static final /* synthetic */ void m2045CircularProgressIndicatorDUhRLBM(kotlin.jvm.functions.Function0 r24, androidx.compose.ui.Modifier r25, long r26, float r28, long r29, int r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r9 = r33
            r0 = -761680467(0xffffffffd299adad, float:-3.300219E11)
            r1 = r32
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(CircularProgressIndicator)P(2,1,0:c#ui.graphics.Color,4:c#ui.unit.Dp,5:c#ui.graphics.Color,3:c#ui.graphics.StrokeCap)529@21735L13,531@21869L29,534@21991L217:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r34 & 1
            if (r2 == 0) goto L1a
            r2 = r9 | 6
            r3 = r2
            r2 = r24
            goto L2e
        L1a:
            r2 = r9 & 6
            if (r2 != 0) goto L2b
            r2 = r24
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r9
            goto L2e
        L2b:
            r2 = r24
            r3 = r9
        L2e:
            r4 = r34 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r9 & 48
            if (r5 != 0) goto L48
            r5 = r25
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L44
            r6 = 32
            goto L46
        L44:
            r6 = 16
        L46:
            r3 = r3 | r6
            goto L4a
        L48:
            r5 = r25
        L4a:
            r6 = r9 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L63
            r6 = r34 & 4
            if (r6 != 0) goto L5d
            r6 = r26
            boolean r8 = r1.changed(r6)
            if (r8 == 0) goto L5f
            r8 = 256(0x100, float:3.59E-43)
            goto L61
        L5d:
            r6 = r26
        L5f:
            r8 = 128(0x80, float:1.8E-43)
        L61:
            r3 = r3 | r8
            goto L65
        L63:
            r6 = r26
        L65:
            r8 = r34 & 8
            if (r8 == 0) goto L6c
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7f
        L6c:
            r10 = r9 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L7f
            r10 = r28
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L7b
            r11 = 2048(0x800, float:2.87E-42)
            goto L7d
        L7b:
            r11 = 1024(0x400, float:1.435E-42)
        L7d:
            r3 = r3 | r11
            goto L81
        L7f:
            r10 = r28
        L81:
            r11 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9a
            r11 = r34 & 16
            if (r11 != 0) goto L94
            r11 = r29
            boolean r13 = r1.changed(r11)
            if (r13 == 0) goto L96
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L94:
            r11 = r29
        L96:
            r13 = 8192(0x2000, float:1.148E-41)
        L98:
            r3 = r3 | r13
            goto L9c
        L9a:
            r11 = r29
        L9c:
            r13 = r34 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La4
            r3 = r3 | r14
            goto Lb6
        La4:
            r14 = r14 & r9
            if (r14 != 0) goto Lb6
            r14 = r31
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb2
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb2:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r3 = r3 | r15
            goto Lb8
        Lb6:
            r14 = r31
        Lb8:
            r15 = 74899(0x12493, float:1.04956E-40)
            r15 = r15 & r3
            r0 = 74898(0x12492, float:1.04954E-40)
            if (r15 != r0) goto Ld0
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Lc8
            goto Ld0
        Lc8:
            r1.skipToGroupEnd()
            r3 = r6
            r6 = r11
            r8 = r14
            goto L177
        Ld0:
            r1.startDefaults()
            r0 = r9 & 1
            r15 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto Lf4
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto Le1
            goto Lf4
        Le1:
            r1.skipToGroupEnd()
            r0 = r34 & 4
            if (r0 == 0) goto Lea
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Lea:
            r0 = r34 & 16
            if (r0 == 0) goto Lef
            r3 = r3 & r15
        Lef:
            r0 = r10
            r8 = r14
        Lf1:
            r10 = r3
            r3 = r11
            goto L129
        Lf4:
            if (r4 == 0) goto Lfb
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r5 = r0
        Lfb:
            r0 = r34 & 4
            r4 = 6
            if (r0 == 0) goto L108
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r6 = r0.getCircularColor(r1, r4)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L108:
            if (r8 == 0) goto L111
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r0 = r0.m2040getCircularStrokeWidthD9Ej5fM()
            r10 = r0
        L111:
            r0 = r34 & 16
            if (r0 == 0) goto L11e
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r11 = r0.getCircularDeterminateTrackColor(r1, r4)
            r0 = r3 & r15
            r3 = r0
        L11e:
            if (r13 == 0) goto Lef
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r0 = r0.m2037getCircularDeterminateStrokeCapKaPHkGw()
            r8 = r0
            r0 = r10
            goto Lf1
        L129:
            r1.endDefaults()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L13b
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:533)"
            r13 = -761680467(0xffffffffd299adad, float:-3.300219E11)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r10, r11, r12)
        L13b:
            androidx.compose.material3.ProgressIndicatorDefaults r11 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r18 = r11.m2039getCircularIndicatorTrackGapSizeD9Ej5fM()
            r11 = r10 & 14
            r12 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 | r12
            r12 = r10 & 112(0x70, float:1.57E-43)
            r11 = r11 | r12
            r12 = r10 & 896(0x380, float:1.256E-42)
            r11 = r11 | r12
            r12 = r10 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r10
            r11 = r11 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r12
            r20 = r11 | r10
            r21 = 0
            r10 = r24
            r11 = r5
            r12 = r6
            r14 = r0
            r15 = r3
            r17 = r8
            r19 = r1
            m2046CircularProgressIndicatorIyT6zlY(r10, r11, r12, r14, r15, r17, r18, r19, r20, r21)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L171
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L171:
            r10 = r0
            r22 = r3
            r3 = r6
            r6 = r22
        L177:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L190
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1 r12 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1
            r0 = r12
            r1 = r24
            r2 = r5
            r5 = r10
            r9 = r33
            r10 = r34
            r0.<init>(r1, r2, r3, r5, r6, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L190:
            return
    }

    /* renamed from: CircularProgressIndicator-IyT6zlY  reason: not valid java name */
    public static final void m2046CircularProgressIndicatorIyT6zlY(kotlin.jvm.functions.Function0<java.lang.Float> r32, androidx.compose.ui.Modifier r33, long r34, float r36, long r37, int r39, float r40, androidx.compose.runtime.Composer r41, int r42, int r43) {
            r1 = r32
            r10 = r42
            r0 = -1798883595(0xffffffff94c736f5, float:-2.0115542E-26)
            r2 = r41
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(CircularProgressIndicator)P(3,2,0:c#ui.graphics.Color,5:c#ui.unit.Dp,6:c#ui.graphics.Color,4:c#ui.graphics.StrokeCap,1:c#ui.unit.Dp)575@23884L13,577@24018L29,581@24237L31,*582@24304L7,585@24446L102,589@24600L709,583@24373L936:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r43 & 1
            if (r3 == 0) goto L19
            r3 = r10 | 6
            goto L29
        L19:
            r3 = r10 & 6
            if (r3 != 0) goto L28
            boolean r3 = r2.changedInstance(r1)
            if (r3 == 0) goto L25
            r3 = 4
            goto L26
        L25:
            r3 = 2
        L26:
            r3 = r3 | r10
            goto L29
        L28:
            r3 = r10
        L29:
            r5 = r43 & 2
            if (r5 == 0) goto L30
            r3 = r3 | 48
            goto L43
        L30:
            r6 = r10 & 48
            if (r6 != 0) goto L43
            r6 = r33
            boolean r7 = r2.changed(r6)
            if (r7 == 0) goto L3f
            r7 = 32
            goto L41
        L3f:
            r7 = 16
        L41:
            r3 = r3 | r7
            goto L45
        L43:
            r6 = r33
        L45:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L5c
            r7 = r43 & 4
            r11 = r34
            if (r7 != 0) goto L58
            boolean r7 = r2.changed(r11)
            if (r7 == 0) goto L58
            r7 = 256(0x100, float:3.59E-43)
            goto L5a
        L58:
            r7 = 128(0x80, float:1.8E-43)
        L5a:
            r3 = r3 | r7
            goto L5e
        L5c:
            r11 = r34
        L5e:
            r7 = r43 & 8
            if (r7 == 0) goto L65
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L78
        L65:
            r13 = r10 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L78
            r13 = r36
            boolean r14 = r2.changed(r13)
            if (r14 == 0) goto L74
            r14 = 2048(0x800, float:2.87E-42)
            goto L76
        L74:
            r14 = 1024(0x400, float:1.435E-42)
        L76:
            r3 = r3 | r14
            goto L7a
        L78:
            r13 = r36
        L7a:
            r14 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L92
            r14 = r43 & 16
            r8 = r37
            if (r14 != 0) goto L8d
            boolean r16 = r2.changed(r8)
            if (r16 == 0) goto L8d
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L8f
        L8d:
            r16 = 8192(0x2000, float:1.148E-41)
        L8f:
            r3 = r3 | r16
            goto L94
        L92:
            r8 = r37
        L94:
            r16 = r43 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto L9f
            r3 = r3 | r17
            r15 = r39
            goto Lb2
        L9f:
            r17 = r10 & r17
            r15 = r39
            if (r17 != 0) goto Lb2
            boolean r18 = r2.changed(r15)
            if (r18 == 0) goto Lae
            r18 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lae:
            r18 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r3 = r3 | r18
        Lb2:
            r18 = r43 & 64
            r19 = 1572864(0x180000, float:2.204052E-39)
            if (r18 == 0) goto Lbd
            r3 = r3 | r19
            r14 = r40
            goto Ld0
        Lbd:
            r19 = r10 & r19
            r14 = r40
            if (r19 != 0) goto Ld0
            boolean r20 = r2.changed(r14)
            if (r20 == 0) goto Lcc
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto Lce
        Lcc:
            r20 = 524288(0x80000, float:7.34684E-40)
        Lce:
            r3 = r3 | r20
        Ld0:
            r20 = 599187(0x92493, float:8.3964E-40)
            r4 = r3 & r20
            r0 = 599186(0x92492, float:8.39638E-40)
            if (r4 != r0) goto Lea
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto Le1
            goto Lea
        Le1:
            r2.skipToGroupEnd()
            r7 = r8
            r3 = r11
            r5 = r13
            r9 = r14
            goto L297
        Lea:
            r2.startDefaults()
            r0 = r10 & 1
            r4 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L10b
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto Lfb
            goto L10b
        Lfb:
            r2.skipToGroupEnd()
            r0 = r43 & 4
            if (r0 == 0) goto L104
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L104:
            r0 = r43 & 16
            if (r0 == 0) goto L109
            r3 = r3 & r4
        L109:
            r7 = r8
            goto L149
        L10b:
            if (r5 == 0) goto L112
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r6 = r0
        L112:
            r0 = r43 & 4
            r5 = 6
            if (r0 == 0) goto L11f
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r11 = r0.getCircularColor(r2, r5)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L11f:
            if (r7 == 0) goto L128
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r0 = r0.m2040getCircularStrokeWidthD9Ej5fM()
            r13 = r0
        L128:
            r0 = r43 & 16
            if (r0 == 0) goto L136
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r7 = r0.getCircularDeterminateTrackColor(r2, r5)
            r0 = r3 & r4
            r3 = r0
            goto L137
        L136:
            r7 = r8
        L137:
            if (r16 == 0) goto L140
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r0 = r0.m2037getCircularDeterminateStrokeCapKaPHkGw()
            r15 = r0
        L140:
            if (r18 == 0) goto L149
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r0 = r0.m2039getCircularIndicatorTrackGapSizeD9Ej5fM()
            r14 = r0
        L149:
            r2.endDefaults()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L15b
            r0 = -1
            java.lang.String r4 = "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:580)"
            r5 = -1798883595(0xffffffff94c736f5, float:-2.0115542E-26)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r3, r0, r4)
        L15b:
            r0 = -291619137(0xffffffffee9e3ebf, float:-2.4487243E28)
            java.lang.String r4 = "CC(remember):ProgressIndicator.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r4)
            r0 = r3 & 14
            r5 = 4
            if (r0 != r5) goto L16a
            r0 = 1
            goto L16b
        L16a:
            r0 = 0
        L16b:
            java.lang.Object r5 = r2.rememberedValue()
            if (r0 != 0) goto L179
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto L184
        L179:
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1 r0 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
            r0.<init>(r1)
            r5 = r0
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r2.updateRememberedValue(r5)
        L184:
            r0 = r5
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r9 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r1)
            java.lang.Object r1 = r2.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            androidx.compose.ui.graphics.drawscope.Stroke r5 = new androidx.compose.ui.graphics.drawscope.Stroke
            float r1 = r1.mo373toPx0680j_4(r13)
            r9 = 26
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r33 = r5
            r34 = r1
            r35 = r21
            r36 = r15
            r37 = r22
            r38 = r23
            r39 = r9
            r40 = r20
            r33.<init>(r34, r35, r36, r37, r38, r39, r40)
            r1 = -291612378(0xffffffffee9e5926, float:-2.4503203E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r4)
            boolean r1 = r2.changed(r0)
            java.lang.Object r9 = r2.rememberedValue()
            if (r1 != 0) goto L1dc
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r9 != r1) goto L1e7
        L1dc:
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1 r1 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
            r1.<init>(r0)
            r9 = r1
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r2.updateRememberedValue(r9)
        L1e7:
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r1 = 1
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r6, r1, r9)
            float r1 = androidx.compose.material3.ProgressIndicatorKt.CircularIndicatorDiameter
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r9, r1)
            r9 = -291606843(0xffffffffee9e6ec5, float:-2.4516272E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r4)
            boolean r4 = r2.changed(r0)
            r9 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r3
            r20 = r6
            r6 = 131072(0x20000, float:1.83671E-40)
            if (r9 != r6) goto L20c
            r6 = 1
            goto L20d
        L20c:
            r6 = 0
        L20d:
            r4 = r4 | r6
            r6 = 3670016(0x380000, float:5.142788E-39)
            r6 = r6 & r3
            r9 = 1048576(0x100000, float:1.469368E-39)
            if (r6 != r9) goto L217
            r6 = 1
            goto L218
        L217:
            r6 = 0
        L218:
            r4 = r4 | r6
            r6 = r3 & 7168(0x1c00, float:1.0045E-41)
            r9 = 2048(0x800, float:2.87E-42)
            if (r6 != r9) goto L221
            r6 = 1
            goto L222
        L221:
            r6 = 0
        L222:
            r4 = r4 | r6
            r6 = 57344(0xe000, float:8.0356E-41)
            r6 = r6 & r3
            r6 = r6 ^ 24576(0x6000, float:3.4438E-41)
            r9 = 16384(0x4000, float:2.2959E-41)
            if (r6 <= r9) goto L233
            boolean r6 = r2.changed(r7)
            if (r6 != 0) goto L237
        L233:
            r6 = r3 & 24576(0x6000, float:3.4438E-41)
            if (r6 != r9) goto L239
        L237:
            r6 = 1
            goto L23a
        L239:
            r6 = 0
        L23a:
            r4 = r4 | r6
            boolean r6 = r2.changedInstance(r5)
            r4 = r4 | r6
            r6 = r3 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            r9 = 256(0x100, float:3.59E-43)
            if (r6 <= r9) goto L24e
            boolean r6 = r2.changed(r11)
            if (r6 != 0) goto L252
        L24e:
            r3 = r3 & 384(0x180, float:5.38E-43)
            if (r3 != r9) goto L254
        L252:
            r9 = 1
            goto L255
        L254:
            r9 = 0
        L255:
            r3 = r4 | r9
            java.lang.Object r4 = r2.rememberedValue()
            if (r3 != 0) goto L265
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L280
        L265:
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1 r3 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3$1
            r22 = r3
            r23 = r0
            r24 = r15
            r25 = r14
            r26 = r13
            r27 = r7
            r29 = r5
            r30 = r11
            r22.<init>(r23, r24, r25, r26, r27, r29, r30)
            r4 = r3
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r2.updateRememberedValue(r4)
        L280:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r0 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r1, r4, r2, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L292
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L292:
            r3 = r11
            r5 = r13
            r9 = r14
            r6 = r20
        L297:
            androidx.compose.runtime.ScopeUpdateScope r12 = r2.endRestartGroup()
            if (r12 == 0) goto L2b1
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4 r13 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4
            r0 = r13
            r1 = r32
            r2 = r6
            r6 = r7
            r8 = r15
            r10 = r42
            r11 = r43
            r0.<init>(r1, r2, r3, r5, r6, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L2b1:
            return
    }

    /* renamed from: CircularProgressIndicator-LxG7B9w  reason: not valid java name */
    public static final void m2047CircularProgressIndicatorLxG7B9w(androidx.compose.ui.Modifier r35, long r36, float r38, long r39, int r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r8 = r43
            r0 = -115871647(0xfffffffff917f061, float:-4.930702E34)
            r1 = r42
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(CircularProgressIndicator)P(1,0:c#ui.graphics.Color,3:c#ui.unit.Dp,4:c#ui.graphics.Color,2:c#ui.graphics.StrokeCap)633@26429L13,635@26563L31,*638@26720L7,640@26807L28,643@26972L350,657@27444L208,666@27777L422,679@28240L431,691@28745L628,691@28676L697:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r44 & 1
            r3 = 2
            if (r2 == 0) goto L1b
            r4 = r8 | 6
            r5 = r4
            r4 = r35
            goto L2f
        L1b:
            r4 = r8 & 6
            if (r4 != 0) goto L2c
            r4 = r35
            boolean r5 = r1.changed(r4)
            if (r5 == 0) goto L29
            r5 = 4
            goto L2a
        L29:
            r5 = r3
        L2a:
            r5 = r5 | r8
            goto L2f
        L2c:
            r4 = r35
            r5 = r8
        L2f:
            r6 = r8 & 48
            if (r6 != 0) goto L46
            r6 = r44 & 2
            r9 = r36
            if (r6 != 0) goto L42
            boolean r6 = r1.changed(r9)
            if (r6 == 0) goto L42
            r6 = 32
            goto L44
        L42:
            r6 = 16
        L44:
            r5 = r5 | r6
            goto L48
        L46:
            r9 = r36
        L48:
            r6 = r44 & 4
            if (r6 == 0) goto L4f
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r11 = r8 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L62
            r11 = r38
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L5e
            r12 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r12 = 128(0x80, float:1.8E-43)
        L60:
            r5 = r5 | r12
            goto L64
        L62:
            r11 = r38
        L64:
            r12 = r8 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L7e
            r12 = r44 & 8
            if (r12 != 0) goto L77
            r12 = r39
            boolean r16 = r1.changed(r12)
            if (r16 == 0) goto L79
            r16 = 2048(0x800, float:2.87E-42)
            goto L7b
        L77:
            r12 = r39
        L79:
            r16 = 1024(0x400, float:1.435E-42)
        L7b:
            r5 = r5 | r16
            goto L80
        L7e:
            r12 = r39
        L80:
            r16 = r44 & 16
            if (r16 == 0) goto L87
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto L9b
        L87:
            r14 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L9b
            r14 = r41
            boolean r17 = r1.changed(r14)
            if (r17 == 0) goto L96
            r17 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r17 = 8192(0x2000, float:1.148E-41)
        L98:
            r5 = r5 | r17
            goto L9d
        L9b:
            r14 = r41
        L9d:
            r15 = r5 & 9363(0x2493, float:1.312E-41)
            r7 = 9362(0x2492, float:1.3119E-41)
            if (r15 != r7) goto Lb2
            boolean r7 = r1.getSkipping()
            if (r7 != 0) goto Laa
            goto Lb2
        Laa:
            r1.skipToGroupEnd()
            r2 = r9
            r6 = r11
            r7 = r14
            goto L33b
        Lb2:
            r1.startDefaults()
            r7 = r8 & 1
            if (r7 == 0) goto Ld6
            boolean r7 = r1.getDefaultsInvalid()
            if (r7 == 0) goto Lc0
            goto Ld6
        Lc0:
            r1.skipToGroupEnd()
            r2 = r44 & 2
            if (r2 == 0) goto Lc9
            r5 = r5 & (-113(0xffffffffffffff8f, float:NaN))
        Lc9:
            r2 = r44 & 8
            if (r2 == 0) goto Lcf
            r5 = r5 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lcf:
            r2 = r4
            r6 = r11
            r7 = r14
            r14 = r12
            r13 = r5
        Ld4:
            r4 = r9
            goto L118
        Ld6:
            if (r2 == 0) goto Ldd
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Lde
        Ldd:
            r2 = r4
        Lde:
            r4 = r44 & 2
            r7 = 6
            if (r4 == 0) goto Leb
            androidx.compose.material3.ProgressIndicatorDefaults r4 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r9 = r4.getCircularColor(r1, r7)
            r5 = r5 & (-113(0xffffffffffffff8f, float:NaN))
        Leb:
            if (r6 == 0) goto Lf4
            androidx.compose.material3.ProgressIndicatorDefaults r4 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r4 = r4.m2040getCircularStrokeWidthD9Ej5fM()
            r11 = r4
        Lf4:
            r4 = r44 & 8
            if (r4 == 0) goto L102
            androidx.compose.material3.ProgressIndicatorDefaults r4 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r6 = r4.getCircularIndeterminateTrackColor(r1, r7)
            r4 = r5 & (-7169(0xffffffffffffe3ff, float:NaN))
            r5 = r4
            goto L103
        L102:
            r6 = r12
        L103:
            if (r16 == 0) goto L110
            androidx.compose.material3.ProgressIndicatorDefaults r4 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r4 = r4.m2038getCircularIndeterminateStrokeCapKaPHkGw()
            r13 = r5
            r14 = r6
            r6 = r11
            r7 = r4
            goto Ld4
        L110:
            r13 = r5
            r4 = r9
            r33 = r6
            r6 = r11
            r7 = r14
            r14 = r33
        L118:
            r1.endDefaults()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L127
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:637)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r13, r9, r10)
        L127:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r9 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r10 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r10)
            java.lang.Object r0 = r1.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            androidx.compose.ui.graphics.drawscope.Stroke r12 = new androidx.compose.ui.graphics.drawscope.Stroke
            float r19 = r0.mo373toPx0680j_4(r6)
            r24 = 26
            r25 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r18 = r12
            r21 = r7
            r18.<init>(r19, r20, r21, r22, r23, r24, r25)
            r0 = 0
            r11 = 0
            r10 = 1
            androidx.compose.animation.core.InfiniteTransition r18 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(r0, r1, r11, r10)
            java.lang.Integer r16 = java.lang.Integer.valueOf(r11)
            r9 = 5
            java.lang.Integer r19 = java.lang.Integer.valueOf(r9)
            kotlin.jvm.internal.IntCompanionObject r9 = kotlin.jvm.internal.IntCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r20 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r9)
            r9 = 6660(0x1a04, float:9.333E-42)
            androidx.compose.animation.core.Easing r10 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            androidx.compose.animation.core.TweenSpec r9 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r9, r11, r10, r3, r0)
            androidx.compose.animation.core.DurationBasedAnimationSpec r9 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r9
            r10 = 6
            r21 = 0
            r22 = 0
            r23 = 0
            r36 = r9
            r37 = r22
            r38 = r23
            r40 = r10
            r41 = r21
            androidx.compose.animation.core.InfiniteRepeatableSpec r21 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r36, r37, r38, r40, r41)
            int r9 = androidx.compose.animation.core.InfiniteTransition.$stable
            r9 = r9 | 432(0x1b0, float:6.05E-43)
            int r10 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r10 = r10 << 12
            r22 = r9 | r10
            r23 = 16
            r24 = 0
            r9 = r18
            r25 = 1
            r10 = r16
            r11 = r19
            r29 = r12
            r12 = r20
            r30 = r13
            r13 = r21
            r31 = r14
            r15 = 2048(0x800, float:2.87E-42)
            r14 = r24
            r15 = r1
            r16 = r22
            r17 = r23
            androidx.compose.runtime.State r9 = androidx.compose.animation.core.InfiniteTransitionKt.animateValue(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r10 = 1332(0x534, float:1.867E-42)
            androidx.compose.animation.core.Easing r11 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            r12 = 0
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r10, r12, r11, r3, r0)
            androidx.compose.animation.core.DurationBasedAnimationSpec r0 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r0
            r3 = 6
            r10 = 0
            r11 = 0
            r13 = 0
            r35 = r0
            r36 = r11
            r37 = r13
            r39 = r3
            r40 = r10
            androidx.compose.animation.core.InfiniteRepeatableSpec r0 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r35, r36, r37, r39, r40)
            int r3 = androidx.compose.animation.core.InfiniteTransition.$stable
            r3 = r3 | 432(0x1b0, float:6.05E-43)
            int r10 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r10 = r10 << 9
            r3 = r3 | r10
            r10 = 8
            r11 = 0
            r13 = 1133445120(0x438f0000, float:286.0)
            r14 = 0
            r35 = r18
            r36 = r11
            r37 = r13
            r38 = r0
            r39 = r14
            r40 = r1
            r41 = r3
            r42 = r10
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(r35, r36, r37, r38, r39, r40, r41, r42)
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1 r3 = androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.animation.core.KeyframesSpec r3 = androidx.compose.animation.core.AnimationSpecKt.keyframes(r3)
            androidx.compose.animation.core.DurationBasedAnimationSpec r3 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r3
            r10 = 6
            r11 = 0
            r13 = 0
            r14 = 0
            r35 = r3
            r36 = r13
            r37 = r14
            r39 = r10
            r40 = r11
            androidx.compose.animation.core.InfiniteRepeatableSpec r3 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r35, r36, r37, r39, r40)
            int r10 = androidx.compose.animation.core.InfiniteTransition.$stable
            r10 = r10 | 432(0x1b0, float:6.05E-43)
            int r11 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r11 = r11 << 9
            r10 = r10 | r11
            r11 = 8
            r13 = 0
            r14 = 1133576192(0x43910000, float:290.0)
            r15 = 0
            r35 = r18
            r36 = r13
            r37 = r14
            r38 = r3
            r39 = r15
            r40 = r1
            r41 = r10
            r42 = r11
            androidx.compose.runtime.State r3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(r35, r36, r37, r38, r39, r40, r41, r42)
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1 r10 = androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1.INSTANCE
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            androidx.compose.animation.core.KeyframesSpec r10 = androidx.compose.animation.core.AnimationSpecKt.keyframes(r10)
            androidx.compose.animation.core.DurationBasedAnimationSpec r10 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r10
            r11 = 6
            r13 = 0
            r14 = 0
            r15 = 0
            r35 = r10
            r36 = r14
            r37 = r15
            r39 = r11
            r40 = r13
            androidx.compose.animation.core.InfiniteRepeatableSpec r10 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r35, r36, r37, r39, r40)
            int r11 = androidx.compose.animation.core.InfiniteTransition.$stable
            r11 = r11 | 432(0x1b0, float:6.05E-43)
            int r13 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r13 = r13 << 9
            r11 = r11 | r13
            r13 = 8
            r14 = 0
            r15 = 1133576192(0x43910000, float:290.0)
            r16 = 0
            r35 = r18
            r36 = r14
            r37 = r15
            r38 = r10
            r39 = r16
            r40 = r1
            r41 = r11
            r42 = r13
            androidx.compose.runtime.State r10 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(r35, r36, r37, r38, r39, r40, r41, r42)
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(r2)
            float r13 = androidx.compose.material3.ProgressIndicatorKt.CircularIndicatorDiameter
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r11, r13)
            r13 = -291474284(0xffffffffeea07494, float:-2.4829268E28)
            java.lang.String r14 = "CC(remember):ProgressIndicator.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r14)
            r13 = r30
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r14 = r14 ^ 3072(0xc00, float:4.305E-42)
            r15 = 2048(0x800, float:2.87E-42)
            r12 = r31
            if (r14 <= r15) goto L2a7
            boolean r14 = r1.changed(r12)
            if (r14 != 0) goto L2a2
            goto L2a7
        L2a2:
            r35 = r2
            r14 = r30
            goto L2af
        L2a7:
            r35 = r2
            r14 = r30
            r2 = r14 & 3072(0xc00, float:4.305E-42)
            if (r2 != r15) goto L2b4
        L2af:
            r2 = r25
            r15 = r29
            goto L2b7
        L2b4:
            r15 = r29
            r2 = 0
        L2b7:
            boolean r16 = r1.changedInstance(r15)
            r2 = r2 | r16
            boolean r16 = r1.changed(r9)
            r2 = r2 | r16
            boolean r16 = r1.changed(r3)
            r2 = r2 | r16
            boolean r16 = r1.changed(r10)
            r2 = r2 | r16
            boolean r16 = r1.changed(r0)
            r2 = r2 | r16
            r36 = r7
            r7 = r14 & 896(0x380, float:1.256E-42)
            r8 = 256(0x100, float:3.59E-43)
            if (r7 != r8) goto L2e0
            r7 = r25
            goto L2e1
        L2e0:
            r7 = 0
        L2e1:
            r2 = r2 | r7
            r7 = r14 & 112(0x70, float:1.57E-43)
            r7 = r7 ^ 48
            r8 = 32
            if (r7 <= r8) goto L2f0
            boolean r7 = r1.changed(r4)
            if (r7 != 0) goto L2f7
        L2f0:
            r7 = r14 & 48
            if (r7 != r8) goto L2f5
            goto L2f7
        L2f5:
            r25 = 0
        L2f7:
            r2 = r2 | r25
            java.lang.Object r7 = r1.rememberedValue()
            if (r2 != 0) goto L307
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r7 != r2) goto L324
        L307:
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1 r2 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5$1
            r18 = r2
            r19 = r12
            r21 = r15
            r22 = r9
            r23 = r3
            r24 = r10
            r25 = r0
            r26 = r6
            r27 = r4
            r18.<init>(r19, r21, r22, r23, r24, r25, r26, r27)
            r7 = r2
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r1.updateRememberedValue(r7)
        L324:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r0 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r11, r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L336
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L336:
            r7 = r36
            r2 = r4
            r4 = r35
        L33b:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L353
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6 r11 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6
            r0 = r11
            r1 = r4
            r4 = r6
            r5 = r12
            r8 = r43
            r9 = r44
            r0.<init>(r1, r2, r4, r5, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L353:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* renamed from: CircularProgressIndicator-MBs18nI  reason: not valid java name */
    public static final /* synthetic */ void m2048CircularProgressIndicatorMBs18nI(float r20, androidx.compose.ui.Modifier r21, long r22, float r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r6 = r26
            r0 = 402841196(0x1802de6c, float:1.69144E-24)
            r1 = r25
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(CircularProgressIndicator)P(2,1,0:c#ui.graphics.Color,3:c#ui.unit.Dp)750@30727L13,758@30964L18,753@30818L247:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r27 & 1
            if (r2 == 0) goto L1a
            r2 = r6 | 6
            r3 = r2
            r2 = r20
            goto L2e
        L1a:
            r2 = r6 & 6
            if (r2 != 0) goto L2b
            r2 = r20
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r6
            goto L2e
        L2b:
            r2 = r20
            r3 = r6
        L2e:
            r4 = r27 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r6 & 48
            if (r5 != 0) goto L48
            r5 = r21
            boolean r7 = r1.changed(r5)
            if (r7 == 0) goto L44
            r7 = 32
            goto L46
        L44:
            r7 = 16
        L46:
            r3 = r3 | r7
            goto L4a
        L48:
            r5 = r21
        L4a:
            r7 = r6 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L63
            r7 = r27 & 4
            if (r7 != 0) goto L5d
            r7 = r22
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L5f
            r9 = 256(0x100, float:3.59E-43)
            goto L61
        L5d:
            r7 = r22
        L5f:
            r9 = 128(0x80, float:1.8E-43)
        L61:
            r3 = r3 | r9
            goto L65
        L63:
            r7 = r22
        L65:
            r9 = r27 & 8
            if (r9 == 0) goto L6c
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7f
        L6c:
            r10 = r6 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L7f
            r10 = r24
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L7b
            r11 = 2048(0x800, float:2.87E-42)
            goto L7d
        L7b:
            r11 = 1024(0x400, float:1.435E-42)
        L7d:
            r3 = r3 | r11
            goto L81
        L7f:
            r10 = r24
        L81:
            r11 = r3 & 1171(0x493, float:1.641E-42)
            r12 = 1170(0x492, float:1.64E-42)
            if (r11 != r12) goto L97
            boolean r11 = r1.getSkipping()
            if (r11 != 0) goto L8e
            goto L97
        L8e:
            r1.skipToGroupEnd()
            r4 = r5
            r18 = r7
            r5 = r10
            goto L111
        L97:
            r1.startDefaults()
            r11 = r6 & 1
            r12 = 6
            if (r11 == 0) goto Lb4
            boolean r11 = r1.getDefaultsInvalid()
            if (r11 == 0) goto La6
            goto Lb4
        La6:
            r1.skipToGroupEnd()
            r4 = r27 & 4
            if (r4 == 0) goto Laf
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Laf:
            r4 = r5
        Lb0:
            r18 = r7
            r5 = r10
            goto Ld2
        Lb4:
            if (r4 == 0) goto Lbb
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Lbc
        Lbb:
            r4 = r5
        Lbc:
            r5 = r27 & 4
            if (r5 == 0) goto Lc8
            androidx.compose.material3.ProgressIndicatorDefaults r5 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r7 = r5.getCircularColor(r1, r12)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Lc8:
            if (r9 == 0) goto Lb0
            androidx.compose.material3.ProgressIndicatorDefaults r5 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r5 = r5.m2040getCircularStrokeWidthD9Ej5fM()
            r18 = r7
        Ld2:
            r1.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Le1
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:753)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r7, r8)
        Le1:
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r12 = r0.getCircularTrackColor(r1, r12)
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r14 = r0.m2037getCircularDeterminateStrokeCapKaPHkGw()
            r0 = r3 & 14
            r7 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 | r7
            r7 = r3 & 112(0x70, float:1.57E-43)
            r0 = r0 | r7
            r7 = r3 & 896(0x380, float:1.256E-42)
            r0 = r0 | r7
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r16 = r0 | r3
            r17 = 0
            r7 = r20
            r8 = r4
            r9 = r18
            r11 = r5
            r15 = r1
            m2044CircularProgressIndicatorDUhRLBM(r7, r8, r9, r11, r12, r14, r15, r16, r17)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L111
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L111:
            androidx.compose.runtime.ScopeUpdateScope r8 = r1.endRestartGroup()
            if (r8 == 0) goto L12b
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$9 r9 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$9
            r0 = r9
            r1 = r20
            r2 = r4
            r3 = r18
            r6 = r26
            r7 = r27
            r0.<init>(r1, r2, r3, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L12b:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* renamed from: CircularProgressIndicator-aM-cp0Q  reason: not valid java name */
    public static final /* synthetic */ void m2049CircularProgressIndicatoraMcp0Q(androidx.compose.ui.Modifier r19, long r20, float r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r5 = r24
            r0 = 947193756(0x3875079c, float:5.841964E-5)
            r1 = r23
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(CircularProgressIndicator)P(1,0:c#ui.graphics.Color,2:c#ui.unit.Dp)767@31299L13,774@31518L18,770@31390L231:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r25 & 1
            if (r2 == 0) goto L1a
            r3 = r5 | 6
            r4 = r3
            r3 = r19
            goto L2e
        L1a:
            r3 = r5 & 6
            if (r3 != 0) goto L2b
            r3 = r19
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r5
            goto L2e
        L2b:
            r3 = r19
            r4 = r5
        L2e:
            r6 = r5 & 48
            if (r6 != 0) goto L47
            r6 = r25 & 2
            if (r6 != 0) goto L41
            r6 = r20
            boolean r8 = r1.changed(r6)
            if (r8 == 0) goto L43
            r8 = 32
            goto L45
        L41:
            r6 = r20
        L43:
            r8 = 16
        L45:
            r4 = r4 | r8
            goto L49
        L47:
            r6 = r20
        L49:
            r8 = r25 & 4
            if (r8 == 0) goto L50
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L63
        L50:
            r9 = r5 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L63
            r9 = r22
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L5f
            r10 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r10 = 128(0x80, float:1.8E-43)
        L61:
            r4 = r4 | r10
            goto L65
        L63:
            r9 = r22
        L65:
            r10 = r4 & 147(0x93, float:2.06E-43)
            r11 = 146(0x92, float:2.05E-43)
            if (r10 != r11) goto L79
            boolean r10 = r1.getSkipping()
            if (r10 != 0) goto L72
            goto L79
        L72:
            r1.skipToGroupEnd()
            r2 = r3
            r3 = r6
            goto Lf3
        L79:
            r1.startDefaults()
            r10 = r5 & 1
            r11 = 6
            if (r10 == 0) goto L9a
            boolean r10 = r1.getDefaultsInvalid()
            if (r10 == 0) goto L88
            goto L9a
        L88:
            r1.skipToGroupEnd()
            r2 = r25 & 2
            if (r2 == 0) goto L91
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L91:
            r2 = r3
        L92:
            r16 = r9
        L94:
            r17 = r6
            r6 = r4
            r3 = r17
            goto Lb9
        L9a:
            if (r2 == 0) goto La1
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto La2
        La1:
            r2 = r3
        La2:
            r3 = r25 & 2
            if (r3 == 0) goto Lae
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r6 = r3.getCircularColor(r1, r11)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        Lae:
            if (r8 == 0) goto L92
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r3 = r3.m2040getCircularStrokeWidthD9Ej5fM()
            r16 = r3
            goto L94
        Lb9:
            r1.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lc8
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:770)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r7, r8)
        Lc8:
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r10 = r0.getCircularTrackColor(r1, r11)
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r12 = r0.m2038getCircularIndeterminateStrokeCapKaPHkGw()
            r0 = r6 & 14
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r7 = r6 & 112(0x70, float:1.57E-43)
            r0 = r0 | r7
            r6 = r6 & 896(0x380, float:1.256E-42)
            r14 = r0 | r6
            r15 = 0
            r6 = r2
            r7 = r3
            r9 = r16
            r13 = r1
            m2047CircularProgressIndicatorLxG7B9w(r6, r7, r9, r10, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lf1:
            r9 = r16
        Lf3:
            androidx.compose.runtime.ScopeUpdateScope r7 = r1.endRestartGroup()
            if (r7 == 0) goto L10b
            androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$10 r8 = new androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$10
            r0 = r8
            r1 = r2
            r2 = r3
            r4 = r9
            r5 = r24
            r6 = r25
            r0.<init>(r1, r2, r4, r5, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L10b:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the overload that takes `gapSize`, see `LegacyIndeterminateLinearProgressIndicatorSample` on how to restore the previous behavior", replaceWith = @kotlin.ReplaceWith(expression = "LinearProgressIndicator(modifier, color, trackColor, strokeCap, gapSize)", imports = {}))
    /* renamed from: LinearProgressIndicator-2cYBFYY  reason: not valid java name */
    public static final /* synthetic */ void m2050LinearProgressIndicator2cYBFYY(androidx.compose.ui.Modifier r21, long r22, long r24, int r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
            r7 = r28
            r0 = -476865359(0xffffffffe3939cb1, float:-5.4459244E21)
            r1 = r27
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LinearProgressIndicator)P(1,0:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.StrokeCap)214@9497L11,215@9560L16,218@9656L175:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r29 & 1
            if (r2 == 0) goto L1a
            r3 = r7 | 6
            r4 = r3
            r3 = r21
            goto L2e
        L1a:
            r3 = r7 & 6
            if (r3 != 0) goto L2b
            r3 = r21
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r7
            goto L2e
        L2b:
            r3 = r21
            r4 = r7
        L2e:
            r5 = r7 & 48
            if (r5 != 0) goto L47
            r5 = r29 & 2
            if (r5 != 0) goto L41
            r5 = r22
            boolean r8 = r1.changed(r5)
            if (r8 == 0) goto L43
            r8 = 32
            goto L45
        L41:
            r5 = r22
        L43:
            r8 = 16
        L45:
            r4 = r4 | r8
            goto L49
        L47:
            r5 = r22
        L49:
            r8 = r7 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L62
            r8 = r29 & 4
            if (r8 != 0) goto L5c
            r8 = r24
            boolean r10 = r1.changed(r8)
            if (r10 == 0) goto L5e
            r10 = 256(0x100, float:3.59E-43)
            goto L60
        L5c:
            r8 = r24
        L5e:
            r10 = 128(0x80, float:1.8E-43)
        L60:
            r4 = r4 | r10
            goto L64
        L62:
            r8 = r24
        L64:
            r10 = r29 & 8
            if (r10 == 0) goto L6b
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r11 = r7 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L7e
            r11 = r26
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L7a
            r12 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r12 = 1024(0x400, float:1.435E-42)
        L7c:
            r4 = r4 | r12
            goto L80
        L7e:
            r11 = r26
        L80:
            r12 = r4 & 1171(0x493, float:1.641E-42)
            r13 = 1170(0x492, float:1.64E-42)
            if (r12 != r13) goto L93
            boolean r12 = r1.getSkipping()
            if (r12 != 0) goto L8d
            goto L93
        L8d:
            r1.skipToGroupEnd()
            r2 = r3
            goto L120
        L93:
            r1.startDefaults()
            r12 = r7 & 1
            if (r12 == 0) goto Lb9
            boolean r12 = r1.getDefaultsInvalid()
            if (r12 == 0) goto La1
            goto Lb9
        La1:
            r1.skipToGroupEnd()
            r2 = r29 & 2
            if (r2 == 0) goto Laa
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        Laa:
            r2 = r29 & 4
            if (r2 == 0) goto Lb0
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        Lb0:
            r2 = r3
        Lb1:
            r18 = r11
        Lb3:
            r19 = r8
            r8 = r4
            r3 = r19
            goto Le6
        Lb9:
            if (r2 == 0) goto Lc0
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Lc1
        Lc0:
            r2 = r3
        Lc1:
            r3 = r29 & 2
            r12 = 6
            if (r3 == 0) goto Lce
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r5 = r3.getLinearColor(r1, r12)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        Lce:
            r3 = r29 & 4
            if (r3 == 0) goto Ldb
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r8 = r3.getLinearTrackColor(r1, r12)
            r3 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            r4 = r3
        Ldb:
            if (r10 == 0) goto Lb1
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r3 = r3.m2042getLinearStrokeCapKaPHkGw()
            r18 = r3
            goto Lb3
        Le6:
            r1.endDefaults()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Lf5
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:217)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r9, r10)
        Lf5:
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r14 = r0.m2041getLinearIndicatorTrackGapSizeD9Ej5fM()
            r0 = r8 & 14
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r9 = r8 & 112(0x70, float:1.57E-43)
            r0 = r0 | r9
            r9 = r8 & 896(0x380, float:1.256E-42)
            r0 = r0 | r9
            r8 = r8 & 7168(0x1c00, float:1.0045E-41)
            r16 = r0 | r8
            r17 = 0
            r8 = r2
            r9 = r5
            r11 = r3
            r13 = r18
            r15 = r1
            m2056LinearProgressIndicatorrIrjwxo(r8, r9, r11, r13, r14, r15, r16, r17)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L11d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L11d:
            r8 = r3
            r11 = r18
        L120:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L139
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6 r12 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6
            r0 = r12
            r1 = r2
            r2 = r5
            r4 = r8
            r6 = r11
            r7 = r28
            r8 = r29
            r0.<init>(r1, r2, r4, r6, r7, r8)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r10.updateScope(r12)
        L139:
            return
    }

    /* renamed from: LinearProgressIndicator-GJbTh5U  reason: not valid java name */
    public static final void m2051LinearProgressIndicatorGJbTh5U(kotlin.jvm.functions.Function0<java.lang.Float> r30, androidx.compose.ui.Modifier r31, long r32, long r34, int r36, float r37, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r38, androidx.compose.runtime.Composer r39, int r40, int r41) {
            r1 = r30
            r10 = r40
            r0 = -339970038(0xffffffffebbc780a, float:-4.5568985E26)
            r2 = r39
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(LinearProgressIndicator)P(4,3,0:c#ui.graphics.Color,6:c#ui.graphics.Color,5:c#ui.graphics.StrokeCap,2:c#ui.unit.Dp)140@6419L11,141@6482L16,144@6689L214,153@6935L31,157@7087L102,161@7259L806,154@6971L1094:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r41 & 1
            if (r3 == 0) goto L19
            r3 = r10 | 6
            goto L29
        L19:
            r3 = r10 & 6
            if (r3 != 0) goto L28
            boolean r3 = r2.changedInstance(r1)
            if (r3 == 0) goto L25
            r3 = 4
            goto L26
        L25:
            r3 = 2
        L26:
            r3 = r3 | r10
            goto L29
        L28:
            r3 = r10
        L29:
            r5 = r41 & 2
            if (r5 == 0) goto L30
            r3 = r3 | 48
            goto L43
        L30:
            r6 = r10 & 48
            if (r6 != 0) goto L43
            r6 = r31
            boolean r7 = r2.changed(r6)
            if (r7 == 0) goto L3f
            r7 = 32
            goto L41
        L3f:
            r7 = 16
        L41:
            r3 = r3 | r7
            goto L45
        L43:
            r6 = r31
        L45:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L5c
            r7 = r41 & 4
            r11 = r32
            if (r7 != 0) goto L58
            boolean r7 = r2.changed(r11)
            if (r7 == 0) goto L58
            r7 = 256(0x100, float:3.59E-43)
            goto L5a
        L58:
            r7 = 128(0x80, float:1.8E-43)
        L5a:
            r3 = r3 | r7
            goto L5e
        L5c:
            r11 = r32
        L5e:
            r7 = r10 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L75
            r7 = r41 & 8
            r13 = r34
            if (r7 != 0) goto L71
            boolean r7 = r2.changed(r13)
            if (r7 == 0) goto L71
            r7 = 2048(0x800, float:2.87E-42)
            goto L73
        L71:
            r7 = 1024(0x400, float:1.435E-42)
        L73:
            r3 = r3 | r7
            goto L77
        L75:
            r13 = r34
        L77:
            r7 = r41 & 16
            if (r7 == 0) goto L7e
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L92
        L7e:
            r9 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L92
            r9 = r36
            boolean r16 = r2.changed(r9)
            if (r16 == 0) goto L8d
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L8f
        L8d:
            r16 = 8192(0x2000, float:1.148E-41)
        L8f:
            r3 = r3 | r16
            goto L94
        L92:
            r9 = r36
        L94:
            r16 = r41 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto L9f
            r3 = r3 | r17
            r4 = r37
            goto Lb2
        L9f:
            r17 = r10 & r17
            r4 = r37
            if (r17 != 0) goto Lb2
            boolean r18 = r2.changed(r4)
            if (r18 == 0) goto Lae
            r18 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lae:
            r18 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r3 = r3 | r18
        Lb2:
            r18 = 1572864(0x180000, float:2.204052E-39)
            r19 = r10 & r18
            if (r19 != 0) goto Lcc
            r19 = r41 & 64
            r0 = r38
            if (r19 != 0) goto Lc7
            boolean r20 = r2.changedInstance(r0)
            if (r20 == 0) goto Lc7
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto Lc9
        Lc7:
            r20 = 524288(0x80000, float:7.34684E-40)
        Lc9:
            r3 = r3 | r20
            goto Lce
        Lcc:
            r0 = r38
        Lce:
            r20 = 599187(0x92493, float:8.3964E-40)
            r15 = r3 & r20
            r8 = 599186(0x92492, float:8.39638E-40)
            if (r15 != r8) goto Le9
            boolean r8 = r2.getSkipping()
            if (r8 != 0) goto Ldf
            goto Le9
        Ldf:
            r2.skipToGroupEnd()
            r8 = r4
            r5 = r6
            r7 = r9
            r3 = r11
            r9 = r0
            goto L2b7
        Le9:
            r2.startDefaults()
            r8 = r10 & 1
            java.lang.String r15 = "CC(remember):ProgressIndicator.kt#9igjgp"
            if (r8 == 0) goto L116
            boolean r8 = r2.getDefaultsInvalid()
            if (r8 == 0) goto Lf9
            goto L116
        Lf9:
            r2.skipToGroupEnd()
            r5 = r41 & 4
            if (r5 == 0) goto L102
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L102:
            r5 = r41 & 8
            if (r5 == 0) goto L108
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L108:
            r5 = r41 & 64
            if (r5 == 0) goto L110
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r5
        L110:
            r7 = r38
            r5 = r6
            r6 = r9
            goto L19a
        L116:
            if (r5 == 0) goto L11d
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            goto L11e
        L11d:
            r5 = r6
        L11e:
            r6 = r41 & 4
            r8 = 6
            if (r6 == 0) goto L12b
            androidx.compose.material3.ProgressIndicatorDefaults r6 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r11 = r6.getLinearColor(r2, r8)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L12b:
            r6 = r41 & 8
            if (r6 == 0) goto L137
            androidx.compose.material3.ProgressIndicatorDefaults r6 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r13 = r6.getLinearTrackColor(r2, r8)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L137:
            if (r7 == 0) goto L140
            androidx.compose.material3.ProgressIndicatorDefaults r6 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r6 = r6.m2042getLinearStrokeCapKaPHkGw()
            goto L141
        L140:
            r6 = r9
        L141:
            if (r16 == 0) goto L149
            androidx.compose.material3.ProgressIndicatorDefaults r4 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r4 = r4.m2041getLinearIndicatorTrackGapSizeD9Ej5fM()
        L149:
            r7 = r41 & 64
            if (r7 == 0) goto L198
            r7 = 1144997616(0x443f46f0, float:765.1084)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r7, r15)
            r7 = r3 & 896(0x380, float:1.256E-42)
            r7 = r7 ^ 384(0x180, float:5.38E-43)
            r8 = 256(0x100, float:3.59E-43)
            if (r7 <= r8) goto L161
            boolean r7 = r2.changed(r11)
            if (r7 != 0) goto L165
        L161:
            r7 = r3 & 384(0x180, float:5.38E-43)
            if (r7 != r8) goto L167
        L165:
            r7 = 1
            goto L168
        L167:
            r7 = 0
        L168:
            r8 = 57344(0xe000, float:8.0356E-41)
            r8 = r8 & r3
            r9 = 16384(0x4000, float:2.2959E-41)
            if (r8 != r9) goto L172
            r8 = 1
            goto L173
        L172:
            r8 = 0
        L173:
            r7 = r7 | r8
            java.lang.Object r8 = r2.rememberedValue()
            if (r7 != 0) goto L182
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L18d
        L182:
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1 r7 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
            r7.<init>(r11, r6)
            r8 = r7
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r2.updateRememberedValue(r8)
        L18d:
            r7 = r8
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r8 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r8
            goto L19a
        L198:
            r7 = r38
        L19a:
            r2.endDefaults()
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L1ac
            r8 = -1
            java.lang.String r9 = "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:152)"
            r0 = -339970038(0xffffffffebbc780a, float:-4.5568985E26)
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r8, r9)
        L1ac:
            r0 = 1145005305(0x443f64f9, float:765.5777)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r15)
            r0 = r3 & 14
            r8 = 4
            if (r0 != r8) goto L1b9
            r0 = 1
            goto L1ba
        L1b9:
            r0 = 0
        L1ba:
            java.lang.Object r8 = r2.rememberedValue()
            if (r0 != 0) goto L1c8
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r8 != r0) goto L1d3
        L1c8:
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1 r0 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
            r0.<init>(r1)
            r8 = r0
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            r2.updateRememberedValue(r8)
        L1d3:
            r0 = r8
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.Modifier r8 = androidx.compose.material3.ProgressIndicatorKt.IncreaseSemanticsBounds
            androidx.compose.ui.Modifier r8 = r5.then(r8)
            r9 = 1145010240(0x443f7840, float:765.8789)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r15)
            boolean r9 = r2.changed(r0)
            java.lang.Object r1 = r2.rememberedValue()
            if (r9 != 0) goto L1f7
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r1 != r9) goto L201
        L1f7:
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1 r1 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2.updateRememberedValue(r1)
        L201:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r9 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r8, r9, r1)
            float r8 = androidx.compose.material3.ProgressIndicatorKt.LinearIndicatorWidth
            float r9 = androidx.compose.material3.ProgressIndicatorKt.LinearIndicatorHeight
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m728sizeVpY3zN4(r1, r8, r9)
            r8 = 1145016448(0x443f9080, float:766.2578)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r15)
            r8 = 57344(0xe000, float:8.0356E-41)
            r8 = r8 & r3
            r9 = 16384(0x4000, float:2.2959E-41)
            if (r8 != r9) goto L223
            r8 = 1
            goto L224
        L223:
            r8 = 0
        L224:
            r9 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r3
            r15 = 131072(0x20000, float:1.83671E-40)
            if (r9 != r15) goto L22d
            r9 = 1
            goto L22e
        L22d:
            r9 = 0
        L22e:
            r8 = r8 | r9
            boolean r9 = r2.changed(r0)
            r8 = r8 | r9
            r9 = r3 & 7168(0x1c00, float:1.0045E-41)
            r9 = r9 ^ 3072(0xc00, float:4.305E-42)
            r15 = 2048(0x800, float:2.87E-42)
            if (r9 <= r15) goto L242
            boolean r9 = r2.changed(r13)
            if (r9 != 0) goto L246
        L242:
            r9 = r3 & 3072(0xc00, float:4.305E-42)
            if (r9 != r15) goto L248
        L246:
            r9 = 1
            goto L249
        L248:
            r9 = 0
        L249:
            r8 = r8 | r9
            r9 = r3 & 896(0x380, float:1.256E-42)
            r9 = r9 ^ 384(0x180, float:5.38E-43)
            r15 = 256(0x100, float:3.59E-43)
            if (r9 <= r15) goto L258
            boolean r9 = r2.changed(r11)
            if (r9 != 0) goto L25c
        L258:
            r9 = r3 & 384(0x180, float:5.38E-43)
            if (r9 != r15) goto L25e
        L25c:
            r9 = 1
            goto L25f
        L25e:
            r9 = 0
        L25f:
            r8 = r8 | r9
            r9 = 3670016(0x380000, float:5.142788E-39)
            r9 = r9 & r3
            r9 = r9 ^ r18
            r15 = 1048576(0x100000, float:1.469368E-39)
            if (r9 <= r15) goto L26f
            boolean r9 = r2.changed(r7)
            if (r9 != 0) goto L273
        L26f:
            r3 = r3 & r18
            if (r3 != r15) goto L276
        L273:
            r16 = 1
            goto L278
        L276:
            r16 = 0
        L278:
            r3 = r8 | r16
            java.lang.Object r8 = r2.rememberedValue()
            if (r3 != 0) goto L288
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r8 != r3) goto L2a1
        L288:
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1 r3 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
            r21 = r3
            r22 = r6
            r23 = r4
            r24 = r0
            r25 = r13
            r27 = r11
            r29 = r7
            r21.<init>(r22, r23, r24, r25, r27, r29)
            r8 = r3
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r2.updateRememberedValue(r8)
        L2a1:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r0 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r1, r8, r2, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2b3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2b3:
            r8 = r4
            r9 = r7
            r3 = r11
            r7 = r6
        L2b7:
            androidx.compose.runtime.ScopeUpdateScope r12 = r2.endRestartGroup()
            if (r12 == 0) goto L2d0
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$5 r15 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$5
            r0 = r15
            r1 = r30
            r2 = r5
            r5 = r13
            r10 = r40
            r11 = r41
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r12.updateScope(r15)
        L2d0:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* renamed from: LinearProgressIndicator-RIQooxk  reason: not valid java name */
    public static final /* synthetic */ void m2052LinearProgressIndicatorRIQooxk(androidx.compose.ui.Modifier r19, long r20, long r22, androidx.compose.runtime.Composer r24, int r25, int r26) {
            r6 = r25
            r0 = 585576195(0x22e72f03, float:6.266245E-18)
            r1 = r24
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LinearProgressIndicator)P(1,0:c#ui.graphics.Color,2:c#ui.graphics.Color)418@16922L11,419@16985L16,421@17011L146:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r26 & 1
            if (r2 == 0) goto L1a
            r3 = r6 | 6
            r4 = r3
            r3 = r19
            goto L2e
        L1a:
            r3 = r6 & 6
            if (r3 != 0) goto L2b
            r3 = r19
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r6
            goto L2e
        L2b:
            r3 = r19
            r4 = r6
        L2e:
            r5 = r6 & 48
            if (r5 != 0) goto L45
            r5 = r26 & 2
            r7 = r20
            if (r5 != 0) goto L41
            boolean r5 = r1.changed(r7)
            if (r5 == 0) goto L41
            r5 = 32
            goto L43
        L41:
            r5 = 16
        L43:
            r4 = r4 | r5
            goto L47
        L45:
            r7 = r20
        L47:
            r5 = r6 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L5e
            r5 = r26 & 4
            r9 = r22
            if (r5 != 0) goto L5a
            boolean r5 = r1.changed(r9)
            if (r5 == 0) goto L5a
            r5 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r5 = 128(0x80, float:1.8E-43)
        L5c:
            r4 = r4 | r5
            goto L60
        L5e:
            r9 = r22
        L60:
            r5 = r4 & 147(0x93, float:2.06E-43)
            r11 = 146(0x92, float:2.05E-43)
            if (r5 != r11) goto L74
            boolean r5 = r1.getSkipping()
            if (r5 != 0) goto L6d
            goto L74
        L6d:
            r1.skipToGroupEnd()
            r2 = r3
            r3 = r7
            goto Lee
        L74:
            r1.startDefaults()
            r5 = r6 & 1
            if (r5 == 0) goto L93
            boolean r5 = r1.getDefaultsInvalid()
            if (r5 == 0) goto L82
            goto L93
        L82:
            r1.skipToGroupEnd()
            r2 = r26 & 2
            if (r2 == 0) goto L8b
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L8b:
            r2 = r26 & 4
            if (r2 == 0) goto L91
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L91:
            r2 = r3
            goto Lb4
        L93:
            if (r2 == 0) goto L9a
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L9b
        L9a:
            r2 = r3
        L9b:
            r3 = r26 & 2
            r5 = 6
            if (r3 == 0) goto La8
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r7 = r3.getLinearColor(r1, r5)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        La8:
            r3 = r26 & 4
            if (r3 == 0) goto Lb4
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r9 = r3.getLinearTrackColor(r1, r5)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        Lb4:
            r5 = r4
            r3 = r7
            r17 = r9
            r1.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lc7
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:421)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r7, r8)
        Lc7:
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r12 = r0.m2042getLinearStrokeCapKaPHkGw()
            r0 = r5 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r7 = r5 & 112(0x70, float:1.57E-43)
            r0 = r0 | r7
            r5 = r5 & 896(0x380, float:1.256E-42)
            r15 = r0 | r5
            r16 = 16
            r13 = 0
            r7 = r2
            r8 = r3
            r10 = r17
            r14 = r1
            m2056LinearProgressIndicatorrIrjwxo(r7, r8, r10, r12, r13, r14, r15, r16)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lec
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lec:
            r9 = r17
        Lee:
            androidx.compose.runtime.ScopeUpdateScope r8 = r1.endRestartGroup()
            if (r8 == 0) goto L106
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$12 r11 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$12
            r0 = r11
            r1 = r2
            r2 = r3
            r4 = r9
            r6 = r25
            r7 = r26
            r0.<init>(r1, r2, r4, r6, r7)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r8.updateScope(r11)
        L106:
            return
    }

    @kotlin.Deprecated(message = "Use the overload that takes `progress` as a lambda", replaceWith = @kotlin.ReplaceWith(expression = "LinearProgressIndicator(\nprogress = { progress },\nmodifier = modifier,\ncolor = color,\ntrackColor = trackColor,\nstrokeCap = strokeCap,\n)", imports = {}))
    /* renamed from: LinearProgressIndicator-_5eSR-E  reason: not valid java name */
    public static final void m2053LinearProgressIndicator_5eSRE(float r25, androidx.compose.ui.Modifier r26, long r27, long r29, int r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r1 = r25
            r8 = r33
            r0 = 905419617(0x35f79b61, float:1.8448155E-6)
            r2 = r32
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(LinearProgressIndicator)P(2,1,0:c#ui.graphics.Color,4:c#ui.graphics.Color,3:c#ui.graphics.StrokeCap)385@15871L11,386@15934L16,390@16074L12,389@16030L179:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r34 & 1
            r4 = 4
            if (r3 == 0) goto L1a
            r3 = r8 | 6
            goto L2a
        L1a:
            r3 = r8 & 6
            if (r3 != 0) goto L29
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L26
            r3 = r4
            goto L27
        L26:
            r3 = 2
        L27:
            r3 = r3 | r8
            goto L2a
        L29:
            r3 = r8
        L2a:
            r5 = r34 & 2
            if (r5 == 0) goto L31
            r3 = r3 | 48
            goto L44
        L31:
            r6 = r8 & 48
            if (r6 != 0) goto L44
            r6 = r26
            boolean r7 = r2.changed(r6)
            if (r7 == 0) goto L40
            r7 = 32
            goto L42
        L40:
            r7 = 16
        L42:
            r3 = r3 | r7
            goto L46
        L44:
            r6 = r26
        L46:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L5d
            r7 = r34 & 4
            r9 = r27
            if (r7 != 0) goto L59
            boolean r7 = r2.changed(r9)
            if (r7 == 0) goto L59
            r7 = 256(0x100, float:3.59E-43)
            goto L5b
        L59:
            r7 = 128(0x80, float:1.8E-43)
        L5b:
            r3 = r3 | r7
            goto L5f
        L5d:
            r9 = r27
        L5f:
            r7 = r8 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L76
            r7 = r34 & 8
            r11 = r29
            if (r7 != 0) goto L72
            boolean r7 = r2.changed(r11)
            if (r7 == 0) goto L72
            r7 = 2048(0x800, float:2.87E-42)
            goto L74
        L72:
            r7 = 1024(0x400, float:1.435E-42)
        L74:
            r3 = r3 | r7
            goto L78
        L76:
            r11 = r29
        L78:
            r7 = r34 & 16
            if (r7 == 0) goto L7f
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L92
        L7f:
            r13 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L92
            r13 = r31
            boolean r14 = r2.changed(r13)
            if (r14 == 0) goto L8e
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L90
        L8e:
            r14 = 8192(0x2000, float:1.148E-41)
        L90:
            r3 = r3 | r14
            goto L94
        L92:
            r13 = r31
        L94:
            r14 = r3 & 9363(0x2493, float:1.312E-41)
            r15 = 9362(0x2492, float:1.3119E-41)
            if (r14 != r15) goto Laa
            boolean r14 = r2.getSkipping()
            if (r14 != 0) goto La1
            goto Laa
        La1:
            r2.skipToGroupEnd()
            r3 = r9
            r23 = r11
            r7 = r13
            goto L158
        Laa:
            r2.startDefaults()
            r14 = r8 & 1
            if (r14 == 0) goto Lcd
            boolean r14 = r2.getDefaultsInvalid()
            if (r14 == 0) goto Lb8
            goto Lcd
        Lb8:
            r2.skipToGroupEnd()
            r5 = r34 & 4
            if (r5 == 0) goto Lc1
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Lc1:
            r5 = r34 & 8
            if (r5 == 0) goto Lc7
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lc7:
            r21 = r9
            r23 = r11
            r5 = r13
            goto Lf9
        Lcd:
            if (r5 == 0) goto Ld4
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r6 = r5
        Ld4:
            r5 = r34 & 4
            r14 = 6
            if (r5 == 0) goto Le1
            androidx.compose.material3.ProgressIndicatorDefaults r5 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r9 = r5.getLinearColor(r2, r14)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Le1:
            r5 = r34 & 8
            if (r5 == 0) goto Led
            androidx.compose.material3.ProgressIndicatorDefaults r5 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r11 = r5.getLinearTrackColor(r2, r14)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        Led:
            if (r7 == 0) goto Lc7
            androidx.compose.material3.ProgressIndicatorDefaults r5 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r5 = r5.m2042getLinearStrokeCapKaPHkGw()
            r21 = r9
            r23 = r11
        Lf9:
            r2.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L108
            r7 = -1
            java.lang.String r9 = "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:389)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r7, r9)
        L108:
            r0 = 1145297734(0x4443db46, float:783.42615)
            java.lang.String r7 = "CC(remember):ProgressIndicator.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            r0 = r3 & 14
            if (r0 != r4) goto L116
            r0 = 1
            goto L117
        L116:
            r0 = 0
        L117:
            java.lang.Object r4 = r2.rememberedValue()
            if (r0 != 0) goto L125
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto L130
        L125:
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1 r0 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9$1
            r0.<init>(r1)
            r4 = r0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r2.updateRememberedValue(r4)
        L130:
            r9 = r4
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r0 = 65520(0xfff0, float:9.1813E-41)
            r19 = r3 & r0
            r20 = 96
            r16 = 0
            r17 = 0
            r10 = r6
            r11 = r21
            r13 = r23
            r15 = r5
            r18 = r2
            m2051LinearProgressIndicatorGJbTh5U(r9, r10, r11, r13, r15, r16, r17, r18, r19, r20)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L155
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L155:
            r7 = r5
            r3 = r21
        L158:
            androidx.compose.runtime.ScopeUpdateScope r10 = r2.endRestartGroup()
            if (r10 == 0) goto L172
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$10 r11 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$10
            r0 = r11
            r1 = r25
            r2 = r6
            r5 = r23
            r8 = r33
            r9 = r34
            r0.<init>(r1, r2, r3, r5, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L172:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the overload that takes `gapSize` and `drawStopIndicator`, see `LegacyLinearProgressIndicatorSample` on how to restore the previous behavior", replaceWith = @kotlin.ReplaceWith(expression = "LinearProgressIndicator(progress, modifier, color, trackColor, strokeCap, gapSize, drawStopIndicator)", imports = {}))
    /* renamed from: LinearProgressIndicator-_5eSR-E  reason: not valid java name */
    public static final /* synthetic */ void m2054LinearProgressIndicator_5eSRE(kotlin.jvm.functions.Function0 r23, androidx.compose.ui.Modifier r24, long r25, long r27, int r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
            r8 = r31
            r0 = -1796992155(0xffffffff94e41365, float:-2.3029766E-26)
            r1 = r30
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LinearProgressIndicator)P(2,1,0:c#ui.graphics.Color,4:c#ui.graphics.Color,3:c#ui.graphics.StrokeCap)96@4380L11,97@4443L16,100@4539L192:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r32 & 1
            if (r2 == 0) goto L1a
            r2 = r8 | 6
            r3 = r2
            r2 = r23
            goto L2e
        L1a:
            r2 = r8 & 6
            if (r2 != 0) goto L2b
            r2 = r23
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r8
            goto L2e
        L2b:
            r2 = r23
            r3 = r8
        L2e:
            r4 = r32 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r8 & 48
            if (r5 != 0) goto L48
            r5 = r24
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L44
            r6 = 32
            goto L46
        L44:
            r6 = 16
        L46:
            r3 = r3 | r6
            goto L4a
        L48:
            r5 = r24
        L4a:
            r6 = r8 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L63
            r6 = r32 & 4
            if (r6 != 0) goto L5d
            r6 = r25
            boolean r9 = r1.changed(r6)
            if (r9 == 0) goto L5f
            r9 = 256(0x100, float:3.59E-43)
            goto L61
        L5d:
            r6 = r25
        L5f:
            r9 = 128(0x80, float:1.8E-43)
        L61:
            r3 = r3 | r9
            goto L65
        L63:
            r6 = r25
        L65:
            r9 = r8 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7e
            r9 = r32 & 8
            if (r9 != 0) goto L78
            r9 = r27
            boolean r11 = r1.changed(r9)
            if (r11 == 0) goto L7a
            r11 = 2048(0x800, float:2.87E-42)
            goto L7c
        L78:
            r9 = r27
        L7a:
            r11 = 1024(0x400, float:1.435E-42)
        L7c:
            r3 = r3 | r11
            goto L80
        L7e:
            r9 = r27
        L80:
            r11 = r32 & 16
            if (r11 == 0) goto L87
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r12 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9a
            r12 = r29
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L96
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r13 = 8192(0x2000, float:1.148E-41)
        L98:
            r3 = r3 | r13
            goto L9c
        L9a:
            r12 = r29
        L9c:
            r13 = r3 & 9363(0x2493, float:1.312E-41)
            r14 = 9362(0x2492, float:1.3119E-41)
            if (r13 != r14) goto Laf
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto La9
            goto Laf
        La9:
            r1.skipToGroupEnd()
            r4 = r5
            goto L142
        Laf:
            r1.startDefaults()
            r13 = r8 & 1
            if (r13 == 0) goto Ld1
            boolean r13 = r1.getDefaultsInvalid()
            if (r13 == 0) goto Lbd
            goto Ld1
        Lbd:
            r1.skipToGroupEnd()
            r4 = r32 & 4
            if (r4 == 0) goto Lc6
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Lc6:
            r4 = r32 & 8
            if (r4 == 0) goto Lcc
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lcc:
            r4 = r5
        Lcd:
            r21 = r9
            r5 = r12
            goto Lfd
        Ld1:
            if (r4 == 0) goto Ld8
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Ld9
        Ld8:
            r4 = r5
        Ld9:
            r5 = r32 & 4
            r13 = 6
            if (r5 == 0) goto Le7
            androidx.compose.material3.ProgressIndicatorDefaults r5 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r5 = r5.getLinearColor(r1, r13)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            r6 = r5
        Le7:
            r5 = r32 & 8
            if (r5 == 0) goto Lf3
            androidx.compose.material3.ProgressIndicatorDefaults r5 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r9 = r5.getLinearTrackColor(r1, r13)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lf3:
            if (r11 == 0) goto Lcd
            androidx.compose.material3.ProgressIndicatorDefaults r5 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r5 = r5.m2042getLinearStrokeCapKaPHkGw()
            r21 = r9
        Lfd:
            r1.endDefaults()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L10c
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:99)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r9, r10)
        L10c:
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r16 = r0.m2041getLinearIndicatorTrackGapSizeD9Ej5fM()
            r0 = r3 & 14
            r9 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 | r9
            r9 = r3 & 112(0x70, float:1.57E-43)
            r0 = r0 | r9
            r9 = r3 & 896(0x380, float:1.256E-42)
            r0 = r0 | r9
            r9 = r3 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r9
            r9 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r9
            r19 = r0 | r3
            r20 = 64
            r17 = 0
            r9 = r23
            r10 = r4
            r11 = r6
            r13 = r21
            r15 = r5
            r18 = r1
            m2051LinearProgressIndicatorGJbTh5U(r9, r10, r11, r13, r15, r16, r17, r18, r19, r20)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L13f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L13f:
            r12 = r5
            r9 = r21
        L142:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L15d
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1 r13 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1
            r0 = r13
            r1 = r23
            r2 = r4
            r3 = r6
            r5 = r9
            r7 = r12
            r8 = r31
            r9 = r32
            r0.<init>(r1, r2, r3, r5, r7, r8, r9)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r11.updateScope(r13)
        L15d:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* renamed from: LinearProgressIndicator-eaDK9VM  reason: not valid java name */
    public static final /* synthetic */ void m2055LinearProgressIndicatoreaDK9VM(float r20, androidx.compose.ui.Modifier r21, long r22, long r24, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r7 = r27
            r0 = -372717133(0xffffffffe9c8c9b3, float:-3.0342208E25)
            r1 = r26
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LinearProgressIndicator)P(2,1,0:c#ui.graphics.Color,3:c#ui.graphics.Color)403@16462L11,404@16525L16,406@16551L164:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r28 & 1
            if (r2 == 0) goto L1a
            r2 = r7 | 6
            r3 = r2
            r2 = r20
            goto L2e
        L1a:
            r2 = r7 & 6
            if (r2 != 0) goto L2b
            r2 = r20
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r7
            goto L2e
        L2b:
            r2 = r20
            r3 = r7
        L2e:
            r4 = r28 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r7 & 48
            if (r5 != 0) goto L48
            r5 = r21
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L44
            r6 = 32
            goto L46
        L44:
            r6 = 16
        L46:
            r3 = r3 | r6
            goto L4a
        L48:
            r5 = r21
        L4a:
            r6 = r7 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L61
            r6 = r28 & 4
            r8 = r22
            if (r6 != 0) goto L5d
            boolean r6 = r1.changed(r8)
            if (r6 == 0) goto L5d
            r6 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r6 = 128(0x80, float:1.8E-43)
        L5f:
            r3 = r3 | r6
            goto L63
        L61:
            r8 = r22
        L63:
            r6 = r7 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L7a
            r6 = r28 & 8
            r10 = r24
            if (r6 != 0) goto L76
            boolean r6 = r1.changed(r10)
            if (r6 == 0) goto L76
            r6 = 2048(0x800, float:2.87E-42)
            goto L78
        L76:
            r6 = 1024(0x400, float:1.435E-42)
        L78:
            r3 = r3 | r6
            goto L7c
        L7a:
            r10 = r24
        L7c:
            r6 = r3 & 1171(0x493, float:1.641E-42)
            r12 = 1170(0x492, float:1.64E-42)
            if (r6 != r12) goto L90
            boolean r6 = r1.getSkipping()
            if (r6 != 0) goto L89
            goto L90
        L89:
            r1.skipToGroupEnd()
            r4 = r5
            r5 = r10
            goto L112
        L90:
            r1.startDefaults()
            r6 = r7 & 1
            if (r6 == 0) goto Laf
            boolean r6 = r1.getDefaultsInvalid()
            if (r6 == 0) goto L9e
            goto Laf
        L9e:
            r1.skipToGroupEnd()
            r4 = r28 & 4
            if (r4 == 0) goto La7
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        La7:
            r4 = r28 & 8
            if (r4 == 0) goto Lad
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lad:
            r4 = r5
            goto Ld4
        Laf:
            if (r4 == 0) goto Lb6
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Lb7
        Lb6:
            r4 = r5
        Lb7:
            r5 = r28 & 4
            r6 = 6
            if (r5 == 0) goto Lc4
            androidx.compose.material3.ProgressIndicatorDefaults r5 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r8 = r5.getLinearColor(r1, r6)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Lc4:
            r5 = r28 & 8
            if (r5 == 0) goto Ld4
            androidx.compose.material3.ProgressIndicatorDefaults r5 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r5 = r5.getLinearTrackColor(r1, r6)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            r18 = r5
            r5 = r8
            goto Ld7
        Ld4:
            r5 = r8
            r18 = r10
        Ld7:
            r1.endDefaults()
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Le6
            r8 = -1
            java.lang.String r9 = "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:406)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r8, r9)
        Le6:
            androidx.compose.material3.ProgressIndicatorDefaults r0 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r14 = r0.m2042getLinearStrokeCapKaPHkGw()
            r0 = r3 & 14
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r8 = r3 & 112(0x70, float:1.57E-43)
            r0 = r0 | r8
            r8 = r3 & 896(0x380, float:1.256E-42)
            r0 = r0 | r8
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r16 = r0 | r3
            r17 = 0
            r8 = r20
            r9 = r4
            r10 = r5
            r12 = r18
            r15 = r1
            m2053LinearProgressIndicator_5eSRE(r8, r9, r10, r12, r14, r15, r16, r17)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L10f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L10f:
            r8 = r5
            r5 = r18
        L112:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L12b
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$11 r11 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$11
            r0 = r11
            r1 = r20
            r2 = r4
            r3 = r8
            r7 = r27
            r8 = r28
            r0.<init>(r1, r2, r3, r5, r7, r8)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L12b:
            return
    }

    /* renamed from: LinearProgressIndicator-rIrjwxo  reason: not valid java name */
    public static final void m2056LinearProgressIndicatorrIrjwxo(androidx.compose.ui.Modifier r28, long r29, long r31, int r33, float r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
            r8 = r36
            r0 = 567589233(0x21d4b971, float:1.4414765E-18)
            r1 = r35
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LinearProgressIndicator)P(2,0:c#ui.graphics.Color,4:c#ui.graphics.Color,3:c#ui.graphics.StrokeCap,1:c#ui.unit.Dp)249@11000L11,250@11063L16,254@11257L28,259@11547L396,272@11995L396,285@12444L400,298@12897L400,315@13472L1839,310@13302L2009:ProgressIndicator.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r37 & 1
            if (r2 == 0) goto L1a
            r3 = r8 | 6
            r4 = r3
            r3 = r28
            goto L2e
        L1a:
            r3 = r8 & 6
            if (r3 != 0) goto L2b
            r3 = r28
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r8
            goto L2e
        L2b:
            r3 = r28
            r4 = r8
        L2e:
            r5 = r8 & 48
            if (r5 != 0) goto L45
            r5 = r37 & 2
            r9 = r29
            if (r5 != 0) goto L41
            boolean r5 = r1.changed(r9)
            if (r5 == 0) goto L41
            r5 = 32
            goto L43
        L41:
            r5 = 16
        L43:
            r4 = r4 | r5
            goto L47
        L45:
            r9 = r29
        L47:
            r5 = r8 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L5e
            r5 = r37 & 4
            r11 = r31
            if (r5 != 0) goto L5a
            boolean r5 = r1.changed(r11)
            if (r5 == 0) goto L5a
            r5 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r5 = 128(0x80, float:1.8E-43)
        L5c:
            r4 = r4 | r5
            goto L60
        L5e:
            r11 = r31
        L60:
            r5 = r37 & 8
            if (r5 == 0) goto L67
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7a
        L67:
            r14 = r8 & 3072(0xc00, float:4.305E-42)
            if (r14 != 0) goto L7a
            r14 = r33
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto L76
            r15 = 2048(0x800, float:2.87E-42)
            goto L78
        L76:
            r15 = 1024(0x400, float:1.435E-42)
        L78:
            r4 = r4 | r15
            goto L7c
        L7a:
            r14 = r33
        L7c:
            r15 = r37 & 16
            if (r15 == 0) goto L83
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L83:
            r7 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L97
            r7 = r34
            boolean r16 = r1.changed(r7)
            if (r16 == 0) goto L92
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L92:
            r16 = 8192(0x2000, float:1.148E-41)
        L94:
            r4 = r4 | r16
            goto L99
        L97:
            r7 = r34
        L99:
            r6 = r4 & 9363(0x2493, float:1.312E-41)
            r13 = 9362(0x2492, float:1.3119E-41)
            if (r6 != r13) goto Lad
            boolean r6 = r1.getSkipping()
            if (r6 != 0) goto La6
            goto Lad
        La6:
            r1.skipToGroupEnd()
        La9:
            r4 = r11
            r6 = r14
            goto L2df
        Lad:
            r1.startDefaults()
            r6 = r8 & 1
            if (r6 == 0) goto Lcc
            boolean r6 = r1.getDefaultsInvalid()
            if (r6 == 0) goto Lbb
            goto Lcc
        Lbb:
            r1.skipToGroupEnd()
            r2 = r37 & 2
            if (r2 == 0) goto Lc4
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        Lc4:
            r2 = r37 & 4
            if (r2 == 0) goto Lca
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        Lca:
            r2 = r3
            goto L100
        Lcc:
            if (r2 == 0) goto Ld3
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Ld4
        Ld3:
            r2 = r3
        Ld4:
            r3 = r37 & 2
            r6 = 6
            if (r3 == 0) goto Le1
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r9 = r3.getLinearColor(r1, r6)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        Le1:
            r3 = r37 & 4
            if (r3 == 0) goto Lee
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            long r11 = r3.getLinearTrackColor(r1, r6)
            r3 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            r4 = r3
        Lee:
            if (r5 == 0) goto Lf7
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            int r3 = r3.m2042getLinearStrokeCapKaPHkGw()
            r14 = r3
        Lf7:
            if (r15 == 0) goto L100
            androidx.compose.material3.ProgressIndicatorDefaults r3 = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE
            float r3 = r3.m2041getLinearIndicatorTrackGapSizeD9Ej5fM()
            r7 = r3
        L100:
            r1.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L10f
            r3 = -1
            java.lang.String r5 = "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:253)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r3, r5)
        L10f:
            r0 = 0
            r3 = 0
            r5 = 1
            androidx.compose.animation.core.InfiniteTransition r0 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(r0, r1, r3, r5)
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1 r6 = androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1.INSTANCE
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.animation.core.KeyframesSpec r6 = androidx.compose.animation.core.AnimationSpecKt.keyframes(r6)
            androidx.compose.animation.core.DurationBasedAnimationSpec r6 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r6
            r13 = 6
            r15 = 0
            r17 = 0
            r18 = 0
            r28 = r6
            r29 = r17
            r30 = r18
            r32 = r13
            r33 = r15
            androidx.compose.animation.core.InfiniteRepeatableSpec r6 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r28, r29, r30, r32, r33)
            int r13 = androidx.compose.animation.core.InfiniteTransition.$stable
            r13 = r13 | 432(0x1b0, float:6.05E-43)
            int r15 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r15 = r15 << 9
            r13 = r13 | r15
            r15 = 8
            r17 = 0
            r18 = 1065353216(0x3f800000, float:1.0)
            r19 = 0
            r28 = r0
            r29 = r17
            r30 = r18
            r31 = r6
            r32 = r19
            r33 = r1
            r34 = r13
            r35 = r15
            androidx.compose.runtime.State r6 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(r28, r29, r30, r31, r32, r33, r34, r35)
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1 r13 = androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1.INSTANCE
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            androidx.compose.animation.core.KeyframesSpec r13 = androidx.compose.animation.core.AnimationSpecKt.keyframes(r13)
            androidx.compose.animation.core.DurationBasedAnimationSpec r13 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r13
            r15 = 6
            r17 = 0
            r18 = 0
            r19 = 0
            r28 = r13
            r29 = r18
            r30 = r19
            r32 = r15
            r33 = r17
            androidx.compose.animation.core.InfiniteRepeatableSpec r13 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r28, r29, r30, r32, r33)
            int r15 = androidx.compose.animation.core.InfiniteTransition.$stable
            r15 = r15 | 432(0x1b0, float:6.05E-43)
            int r17 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r17 = r17 << 9
            r15 = r15 | r17
            r17 = 8
            r18 = 0
            r19 = 1065353216(0x3f800000, float:1.0)
            r20 = 0
            r28 = r0
            r29 = r18
            r30 = r19
            r31 = r13
            r32 = r20
            r33 = r1
            r34 = r15
            r35 = r17
            androidx.compose.runtime.State r13 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(r28, r29, r30, r31, r32, r33, r34, r35)
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1 r15 = androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1.INSTANCE
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            androidx.compose.animation.core.KeyframesSpec r15 = androidx.compose.animation.core.AnimationSpecKt.keyframes(r15)
            androidx.compose.animation.core.DurationBasedAnimationSpec r15 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r15
            r17 = 6
            r18 = 0
            r19 = 0
            r20 = 0
            r28 = r15
            r29 = r19
            r30 = r20
            r32 = r17
            r33 = r18
            androidx.compose.animation.core.InfiniteRepeatableSpec r15 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r28, r29, r30, r32, r33)
            int r5 = androidx.compose.animation.core.InfiniteTransition.$stable
            r5 = r5 | 432(0x1b0, float:6.05E-43)
            int r18 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r18 = r18 << 9
            r5 = r5 | r18
            r18 = 8
            r19 = 0
            r20 = 1065353216(0x3f800000, float:1.0)
            r21 = 0
            r28 = r0
            r29 = r19
            r30 = r20
            r31 = r15
            r32 = r21
            r33 = r1
            r34 = r5
            r35 = r18
            androidx.compose.runtime.State r5 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(r28, r29, r30, r31, r32, r33, r34, r35)
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1 r15 = androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1.INSTANCE
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            androidx.compose.animation.core.KeyframesSpec r15 = androidx.compose.animation.core.AnimationSpecKt.keyframes(r15)
            androidx.compose.animation.core.DurationBasedAnimationSpec r15 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r15
            r18 = 6
            r19 = 0
            r20 = 0
            r21 = 0
            r28 = r15
            r29 = r20
            r30 = r21
            r32 = r18
            r33 = r19
            androidx.compose.animation.core.InfiniteRepeatableSpec r15 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r28, r29, r30, r32, r33)
            int r3 = androidx.compose.animation.core.InfiniteTransition.$stable
            r3 = r3 | 432(0x1b0, float:6.05E-43)
            int r18 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r18 = r18 << 9
            r3 = r3 | r18
            r18 = 8
            r19 = 0
            r20 = 1065353216(0x3f800000, float:1.0)
            r21 = 0
            r28 = r0
            r29 = r19
            r30 = r20
            r31 = r15
            r32 = r21
            r33 = r1
            r34 = r3
            r35 = r18
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(r28, r29, r30, r31, r32, r33, r34, r35)
            androidx.compose.ui.Modifier r3 = androidx.compose.material3.ProgressIndicatorKt.IncreaseSemanticsBounds
            androidx.compose.ui.Modifier r3 = r2.then(r3)
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(r3)
            float r15 = androidx.compose.material3.ProgressIndicatorKt.LinearIndicatorWidth
            r28 = r2
            float r2 = androidx.compose.material3.ProgressIndicatorKt.LinearIndicatorHeight
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.m728sizeVpY3zN4(r3, r15, r2)
            r3 = 1145216297(0x44429d29, float:778.4556)
            java.lang.String r15 = "CC(remember):ProgressIndicator.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r15)
            r3 = r4 & 7168(0x1c00, float:1.0045E-41)
            r15 = 2048(0x800, float:2.87E-42)
            if (r3 != r15) goto L24e
            r3 = 1
            goto L24f
        L24e:
            r3 = 0
        L24f:
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r4
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r15 != r8) goto L259
            r8 = 1
            goto L25a
        L259:
            r8 = 0
        L25a:
            r3 = r3 | r8
            boolean r8 = r1.changed(r6)
            r3 = r3 | r8
            r8 = r4 & 896(0x380, float:1.256E-42)
            r8 = r8 ^ 384(0x180, float:5.38E-43)
            r15 = 256(0x100, float:3.59E-43)
            if (r8 <= r15) goto L26e
            boolean r8 = r1.changed(r11)
            if (r8 != 0) goto L272
        L26e:
            r8 = r4 & 384(0x180, float:5.38E-43)
            if (r8 != r15) goto L274
        L272:
            r8 = 1
            goto L275
        L274:
            r8 = 0
        L275:
            r3 = r3 | r8
            boolean r8 = r1.changed(r13)
            r3 = r3 | r8
            r8 = r4 & 112(0x70, float:1.57E-43)
            r8 = r8 ^ 48
            r15 = 32
            if (r8 <= r15) goto L289
            boolean r8 = r1.changed(r9)
            if (r8 != 0) goto L28d
        L289:
            r4 = r4 & 48
            if (r4 != r15) goto L290
        L28d:
            r17 = 1
            goto L292
        L290:
            r17 = 0
        L292:
            r3 = r3 | r17
            boolean r4 = r1.changed(r5)
            r3 = r3 | r4
            boolean r4 = r1.changed(r0)
            r3 = r3 | r4
            java.lang.Object r4 = r1.rememberedValue()
            if (r3 != 0) goto L2ac
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L2c9
        L2ac:
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1 r3 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7$1
            r17 = r3
            r18 = r14
            r19 = r7
            r20 = r6
            r21 = r11
            r23 = r13
            r24 = r9
            r26 = r5
            r27 = r0
            r17.<init>(r18, r19, r20, r21, r23, r24, r26, r27)
            r4 = r3
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r1.updateRememberedValue(r4)
        L2c9:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r0 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r2, r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2db
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2db:
            r3 = r28
            goto La9
        L2df:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L2f6
            androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$8 r12 = new androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$8
            r0 = r12
            r1 = r3
            r2 = r9
            r8 = r36
            r9 = r37
            r0.<init>(r1, r2, r4, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L2f6:
            return
    }

    /* renamed from: access$drawCircularIndicator-42QJj7c  reason: not valid java name */
    public static final /* synthetic */ void m2057access$drawCircularIndicator42QJj7c(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1, float r2, long r3, androidx.compose.ui.graphics.drawscope.Stroke r5) {
            m2062drawCircularIndicator42QJj7c(r0, r1, r2, r3, r5)
            return
    }

    /* renamed from: access$drawCircularIndicatorTrack-bw27NRU  reason: not valid java name */
    public static final /* synthetic */ void m2058access$drawCircularIndicatorTrackbw27NRU(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1, androidx.compose.ui.graphics.drawscope.Stroke r3) {
            m2063drawCircularIndicatorTrackbw27NRU(r0, r1, r3)
            return
    }

    /* renamed from: access$drawDeterminateCircularIndicator-42QJj7c  reason: not valid java name */
    public static final /* synthetic */ void m2059access$drawDeterminateCircularIndicator42QJj7c(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1, float r2, long r3, androidx.compose.ui.graphics.drawscope.Stroke r5) {
            m2064drawDeterminateCircularIndicator42QJj7c(r0, r1, r2, r3, r5)
            return
    }

    /* renamed from: access$drawIndeterminateCircularIndicator-hrjfTZI  reason: not valid java name */
    public static final /* synthetic */ void m2060access$drawIndeterminateCircularIndicatorhrjfTZI(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1, float r2, float r3, long r4, androidx.compose.ui.graphics.drawscope.Stroke r6) {
            m2065drawIndeterminateCircularIndicatorhrjfTZI(r0, r1, r2, r3, r4, r6)
            return
    }

    /* renamed from: access$drawLinearIndicator-qYKTg0g  reason: not valid java name */
    public static final /* synthetic */ void m2061access$drawLinearIndicatorqYKTg0g(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1, float r2, long r3, float r5, int r6) {
            m2066drawLinearIndicatorqYKTg0g(r0, r1, r2, r3, r5, r6)
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.CubicBezierEasing access$getCircularEasing$p() {
            androidx.compose.animation.core.CubicBezierEasing r0 = androidx.compose.material3.ProgressIndicatorKt.CircularEasing
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.CubicBezierEasing access$getFirstLineHeadEasing$p() {
            androidx.compose.animation.core.CubicBezierEasing r0 = androidx.compose.material3.ProgressIndicatorKt.FirstLineHeadEasing
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.CubicBezierEasing access$getFirstLineTailEasing$p() {
            androidx.compose.animation.core.CubicBezierEasing r0 = androidx.compose.material3.ProgressIndicatorKt.FirstLineTailEasing
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.CubicBezierEasing access$getSecondLineHeadEasing$p() {
            androidx.compose.animation.core.CubicBezierEasing r0 = androidx.compose.material3.ProgressIndicatorKt.SecondLineHeadEasing
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.CubicBezierEasing access$getSecondLineTailEasing$p() {
            androidx.compose.animation.core.CubicBezierEasing r0 = androidx.compose.material3.ProgressIndicatorKt.SecondLineTailEasing
            return r0
    }

    public static final /* synthetic */ float access$getSemanticsBoundsPadding$p() {
            float r0 = androidx.compose.material3.ProgressIndicatorKt.SemanticsBoundsPadding
            return r0
    }

    /* renamed from: drawCircularIndicator-42QJj7c  reason: not valid java name */
    private static final void m2062drawCircularIndicator42QJj7c(androidx.compose.ui.graphics.drawscope.DrawScope r19, float r20, float r21, long r22, androidx.compose.ui.graphics.drawscope.Stroke r24) {
            float r0 = r24.getWidth()
            r1 = 2
            float r1 = (float) r1
            float r0 = r0 / r1
            long r2 = r19.mo4396getSizeNHjbRc()
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            float r1 = r1 * r0
            float r2 = r2 - r1
            long r9 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r0)
            long r11 = androidx.compose.ui.geometry.SizeKt.Size(r2, r2)
            r14 = r24
            androidx.compose.ui.graphics.drawscope.DrawStyle r14 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r14
            r17 = 832(0x340, float:1.166E-42)
            r18 = 0
            r8 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r3 = r19
            r4 = r22
            r6 = r20
            r7 = r21
            androidx.compose.ui.graphics.drawscope.DrawScope.m4375drawArcyD3GUKo$default(r3, r4, r6, r7, r8, r9, r11, r13, r14, r15, r16, r17, r18)
            return
    }

    /* renamed from: drawCircularIndicatorTrack-bw27NRU  reason: not valid java name */
    private static final void m2063drawCircularIndicatorTrackbw27NRU(androidx.compose.ui.graphics.drawscope.DrawScope r6, long r7, androidx.compose.ui.graphics.drawscope.Stroke r9) {
            r1 = 0
            r2 = 1135869952(0x43b40000, float:360.0)
            r0 = r6
            r3 = r7
            r5 = r9
            m2062drawCircularIndicator42QJj7c(r0, r1, r2, r3, r5)
            return
    }

    /* renamed from: drawDeterminateCircularIndicator-42QJj7c  reason: not valid java name */
    private static final void m2064drawDeterminateCircularIndicator42QJj7c(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1, float r2, long r3, androidx.compose.ui.graphics.drawscope.Stroke r5) {
            m2062drawCircularIndicator42QJj7c(r0, r1, r2, r3, r5)
            return
    }

    /* renamed from: drawIndeterminateCircularIndicator-hrjfTZI  reason: not valid java name */
    private static final void m2065drawIndeterminateCircularIndicatorhrjfTZI(androidx.compose.ui.graphics.drawscope.DrawScope r6, float r7, float r8, float r9, long r10, androidx.compose.ui.graphics.drawscope.Stroke r12) {
            int r0 = r12.m4465getCapKaPHkGw()
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r1 = r1.m4193getButtKaPHkGw()
            boolean r0 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r0, r1)
            if (r0 == 0) goto L12
            r8 = 0
            goto L23
        L12:
            float r0 = androidx.compose.material3.ProgressIndicatorKt.CircularIndicatorDiameter
            r1 = 2
            float r1 = (float) r1
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r8 = r8 / r0
            r0 = 1113927393(0x42652ee1, float:57.29578)
            float r8 = r8 * r0
            r0 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 / r0
        L23:
            float r1 = r7 + r8
            r7 = 1036831949(0x3dcccccd, float:0.1)
            float r2 = java.lang.Math.max(r9, r7)
            r0 = r6
            r3 = r10
            r5 = r12
            m2062drawCircularIndicator42QJj7c(r0, r1, r2, r3, r5)
            return
    }

    /* renamed from: drawLinearIndicator-qYKTg0g  reason: not valid java name */
    private static final void m2066drawLinearIndicatorqYKTg0g(androidx.compose.ui.graphics.drawscope.DrawScope r22, float r23, float r24, long r25, float r27, int r28) {
            long r0 = r22.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            long r1 = r22.mo4396getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            r2 = 2
            float r2 = (float) r2
            float r3 = r1 / r2
            androidx.compose.ui.unit.LayoutDirection r4 = r22.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r4 != r5) goto L1e
            r4 = 1
            goto L1f
        L1e:
            r4 = 0
        L1f:
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r4 == 0) goto L26
            r6 = r23
            goto L28
        L26:
            float r6 = r5 - r24
        L28:
            float r6 = r6 * r0
            if (r4 == 0) goto L2e
            r5 = r24
            goto L30
        L2e:
            float r5 = r5 - r23
        L30:
            float r5 = r5 * r0
            androidx.compose.ui.graphics.StrokeCap$Companion r4 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r4 = r4.m4193getButtKaPHkGw()
            r15 = r28
            boolean r4 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r15, r4)
            if (r4 != 0) goto L96
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 <= 0) goto L44
            goto L96
        L44:
            float r1 = r27 / r2
            float r0 = r0 - r1
            kotlin.ranges.ClosedFloatingPointRange r0 = kotlin.ranges.RangesKt.rangeTo(r1, r0)
            java.lang.Float r1 = java.lang.Float.valueOf(r6)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            java.lang.Comparable r1 = kotlin.ranges.RangesKt.coerceIn(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Float r2 = java.lang.Float.valueOf(r5)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            java.lang.Comparable r0 = kotlin.ranges.RangesKt.coerceIn(r2, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r2 = r24 - r23
            float r2 = java.lang.Math.abs(r2)
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto Lb4
            long r10 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r3)
            long r12 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r3)
            r20 = 480(0x1e0, float:6.73E-43)
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r7 = r22
            r8 = r25
            r14 = r27
            r15 = r28
            androidx.compose.ui.graphics.drawscope.DrawScope.m4382drawLineNGM6Ib0$default(r7, r8, r10, r12, r14, r15, r16, r17, r18, r19, r20, r21)
            goto Lb4
        L96:
            long r10 = androidx.compose.ui.geometry.OffsetKt.Offset(r6, r3)
            long r12 = androidx.compose.ui.geometry.OffsetKt.Offset(r5, r3)
            r20 = 496(0x1f0, float:6.95E-43)
            r21 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r7 = r22
            r8 = r25
            r14 = r27
            androidx.compose.ui.graphics.drawscope.DrawScope.m4382drawLineNGM6Ib0$default(r7, r8, r10, r12, r14, r15, r16, r17, r18, r19, r20, r21)
        Lb4:
            return
    }

    public static final float getCircularIndicatorDiameter() {
            float r0 = androidx.compose.material3.ProgressIndicatorKt.CircularIndicatorDiameter
            return r0
    }

    public static final float getLinearIndicatorHeight() {
            float r0 = androidx.compose.material3.ProgressIndicatorKt.LinearIndicatorHeight
            return r0
    }

    public static final float getLinearIndicatorWidth() {
            float r0 = androidx.compose.material3.ProgressIndicatorKt.LinearIndicatorWidth
            return r0
    }
}
