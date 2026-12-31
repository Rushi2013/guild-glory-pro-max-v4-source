package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0098\u0001\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\u0019\b\u0002\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\u0019\b\u0002\u0010%\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\u0019\b\u0002\u0010&\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$H\u0007¢\u0006\u0002\u0010'\u001aä\u0001\u0010\u0016\u001a\u00020\u00172\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0018\u0010+\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0004\u0012\u00020\u00170#2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00102\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020*0)2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010.2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\u0019\b\u0002\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\u0019\b\u0002\u0010%\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\u0019\b\u0002\u0010&\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\b\b\u0003\u0010/\u001a\u000200H\u0007¢\u0006\u0002\u00101\u001a\u007f\u0010\u0016\u001a\u00020\u00172\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0018\u0010+\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0004\u0012\u00020\u00170#2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00102\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020*0)2\b\b\u0003\u0010/\u001a\u0002002\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010.2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0007¢\u0006\u0002\u00102\u001a\u0080\u0001\u00103\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\u0017\u0010%\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$H\u0003¢\u0006\u0002\u00104\u001as\u00105\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u0002062\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u00107\u001a\u00020 2\u0019\b\u0002\u00108\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\u0019\b\u0002\u0010&\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$H\u0007¢\u0006\u0002\u00109\u001a³\u0001\u00105\u001a\u00020\u00172\u0006\u0010(\u001a\u00020*2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00170#2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00102\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010.2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u00107\u001a\u00020 2\b\b\u0003\u0010/\u001a\u0002002\u0019\b\u0002\u00108\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\u0019\b\u0002\u0010&\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020*0)H\u0007¢\u0006\u0002\u0010:\u001a}\u00105\u001a\u00020\u00172\u0006\u0010(\u001a\u00020*2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00170#2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00102\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020*0)2\b\b\u0003\u0010/\u001a\u0002002\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010.2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u00107\u001a\u00020 H\u0007¢\u0006\u0002\u0010;\u001a_\u0010<\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u0002062\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u00107\u001a\u00020 2\u0017\u00108\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0002\b$H\u0003¢\u0006\u0002\u0010=\u001a\u001d\u0010>\u001a\u00020\u00112\u0006\u0010?\u001a\u00020*2\u0006\u0010@\u001a\u00020*H\u0001¢\u0006\u0002\u0010A\u001a\u001b\u0010>\u001a\u00020\u00112\f\u0010B\u001a\b\u0012\u0004\u0012\u00020*0)H\u0001¢\u0006\u0002\u0010C\u001a \u0010D\u001a\u00020*2\u0006\u0010E\u001a\u00020*2\u0006\u0010F\u001a\u00020*2\u0006\u0010G\u001a\u00020*H\u0002\u001a:\u0010H\u001a\u00020\u00112\u0006\u0010I\u001a\u00020*2\u0006\u0010J\u001a\u00020*2\u0006\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020*2\u0006\u0010M\u001a\u00020*H\u0002ø\u0001\u0000¢\u0006\u0004\bN\u0010O\u001a0\u0010H\u001a\u00020*2\u0006\u0010I\u001a\u00020*2\u0006\u0010J\u001a\u00020*2\u0006\u0010P\u001a\u00020*2\u0006\u0010L\u001a\u00020*2\u0006\u0010M\u001a\u00020*H\u0002\u001a(\u0010Q\u001a\u00020*2\u0006\u0010R\u001a\u00020*2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020*2\u0006\u0010V\u001a\u00020*H\u0002\u001a\u0010\u0010W\u001a\u00020T2\u0006\u0010/\u001a\u000200H\u0002\u001a5\u0010X\u001a\u0010\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020*\u0018\u00010Y*\u00020[2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_H\u0082@ø\u0001\u0000¢\u0006\u0004\b`\u0010a\u001a\u001c\u0010b\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0010H\u0002\u001a,\u0010c\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u0010H\u0003\u001a\u001c\u0010d\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0010H\u0002\u001a\u001c\u0010e\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0018\u001a\u0002062\u0006\u0010\u001c\u001a\u00020\u0010H\u0002\u001a$\u0010f\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0018\u001a\u0002062\u0006\u00107\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u0010H\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007\"\u0010\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0016\u0010\t\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u000b\"\u0016\u0010\f\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\r\u0010\u000b\"\u0010\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u001e\u0010\u000f\u001a\u00020\u0010*\u00020\u00118@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006g"}, d2 = {"SliderRangeTolerance", "", "ThumbHeight", "Landroidx/compose/ui/unit/Dp;", "F", "ThumbSize", "Landroidx/compose/ui/unit/DpSize;", "J", "ThumbTrackGapSize", "ThumbWidth", "getThumbWidth", "()F", "TrackHeight", "getTrackHeight", "TrackInsideCornerSize", "isSpecified", "", "Landroidx/compose/material3/SliderRange;", "isSpecified-If1S1O4$annotations", "(J)V", "isSpecified-If1S1O4", "(J)Z", "RangeSlider", "", "state", "Landroidx/compose/material3/RangeSliderState;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "colors", "Landroidx/compose/material3/SliderColors;", "startInteractionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "endInteractionSource", "startThumb", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "endThumb", "track", "(Landroidx/compose/material3/RangeSliderState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SliderColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "value", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "onValueChange", "valueRange", "onValueChangeFinished", "Lkotlin/Function0;", "steps", "", "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/SliderColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/Composer;III)V", "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material3/SliderColors;Landroidx/compose/runtime/Composer;II)V", "RangeSliderImpl", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/RangeSliderState;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Slider", "Landroidx/compose/material3/SliderState;", "interactionSource", "thumb", "(Landroidx/compose/material3/SliderState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SliderColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/material3/SliderColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;ILkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/Composer;III)V", "(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material3/SliderColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "SliderImpl", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderState;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "SliderRange", "start", "endInclusive", "(FF)J", "range", "(Lkotlin/ranges/ClosedFloatingPointRange;)J", "calcFraction", "a", "b", "pos", "scale", "a1", "b1", "x", "a2", "b2", "scale-ziovWd0", "(FFJFF)J", "x1", "snapValueToTick", "current", "tickFractions", "", "minPx", "maxPx", "stepsToTickFractions", "awaitSlop", "Lkotlin/Pair;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "id", "Landroidx/compose/ui/input/pointer/PointerId;", "type", "Landroidx/compose/ui/input/pointer/PointerType;", "awaitSlop-8vUncbI", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rangeSliderEndThumbSemantics", "rangeSliderPressDragModifier", "rangeSliderStartThumbSemantics", "sliderSemantics", "sliderTapModifier", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SliderKt {
    private static final double SliderRangeTolerance = 1.0E-4d;
    private static final float ThumbHeight = 0.0f;
    private static final long ThumbSize = 0;
    private static final float ThumbTrackGapSize = 0.0f;
    private static final float ThumbWidth = 0.0f;
    private static final float TrackHeight = 0.0f;
    private static final float TrackInsideCornerSize = 0.0f;

    static {
            androidx.compose.material3.tokens.SliderTokens r0 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r0 = r0.m3177getInactiveTrackHeightD9Ej5fM()
            androidx.compose.material3.SliderKt.TrackHeight = r0
            androidx.compose.material3.tokens.SliderTokens r0 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r0 = r0.m3175getHandleWidthD9Ej5fM()
            androidx.compose.material3.SliderKt.ThumbWidth = r0
            androidx.compose.material3.tokens.SliderTokens r1 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r1 = r1.m3174getHandleHeightD9Ej5fM()
            androidx.compose.material3.SliderKt.ThumbHeight = r1
            long r0 = androidx.compose.ui.unit.DpKt.m6321DpSizeYgX7TsA(r0, r1)
            androidx.compose.material3.SliderKt.ThumbSize = r0
            androidx.compose.material3.tokens.SliderTokens r0 = androidx.compose.material3.tokens.SliderTokens.INSTANCE
            float r0 = r0.m3167getActiveHandleLeadingSpaceD9Ej5fM()
            androidx.compose.material3.SliderKt.ThumbTrackGapSize = r0
            r0 = 2
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SliderKt.TrackInsideCornerSize = r0
            return
    }

    public static final void RangeSlider(androidx.compose.material3.RangeSliderState r22, androidx.compose.ui.Modifier r23, boolean r24, androidx.compose.material3.SliderColors r25, androidx.compose.foundation.interaction.MutableInteractionSource r26, androidx.compose.foundation.interaction.MutableInteractionSource r27, kotlin.jvm.functions.Function3<? super androidx.compose.material3.RangeSliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function3<? super androidx.compose.material3.RangeSliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function3<? super androidx.compose.material3.RangeSliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
            r10 = r32
            r11 = r33
            r0 = 511405654(0x1e7b6e56, float:1.3310646E-20)
            r1 = r31
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(RangeSlider)P(7,4,1!1,5!1,6)616@28157L8,617@28222L39,618@28316L39,619@28414L162,626@28633L160,633@28847L175,643@29089L295:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r11 & 1
            if (r2 == 0) goto L1c
            r2 = r10 | 6
            r3 = r2
            r2 = r22
            goto L30
        L1c:
            r2 = r10 & 6
            if (r2 != 0) goto L2d
            r2 = r22
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r10
            goto L30
        L2d:
            r2 = r22
            r3 = r10
        L30:
            r4 = r11 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r5 = r10 & 48
            if (r5 != 0) goto L4a
            r5 = r23
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 32
            goto L48
        L46:
            r6 = 16
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r23
        L4c:
            r6 = r11 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r24
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r7 = r24
        L68:
            r8 = r10 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L81
            r8 = r11 & 8
            if (r8 != 0) goto L7b
            r8 = r25
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L7d
            r9 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7b:
            r8 = r25
        L7d:
            r9 = 1024(0x400, float:1.435E-42)
        L7f:
            r3 = r3 | r9
            goto L83
        L81:
            r8 = r25
        L83:
            r9 = r11 & 16
            if (r9 == 0) goto L8a
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9d
        L8a:
            r12 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9d
            r12 = r26
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L99
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9b
        L99:
            r13 = 8192(0x2000, float:1.148E-41)
        L9b:
            r3 = r3 | r13
            goto L9f
        L9d:
            r12 = r26
        L9f:
            r13 = r11 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La7
            r3 = r3 | r14
            goto Lb9
        La7:
            r14 = r14 & r10
            if (r14 != 0) goto Lb9
            r14 = r27
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb5
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb7
        Lb5:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb7:
            r3 = r3 | r15
            goto Lbb
        Lb9:
            r14 = r27
        Lbb:
            r15 = r11 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lc6
            r3 = r3 | r16
            r0 = r28
            goto Ld9
        Lc6:
            r16 = r10 & r16
            r0 = r28
            if (r16 != 0) goto Ld9
            boolean r17 = r1.changedInstance(r0)
            if (r17 == 0) goto Ld5
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld7
        Ld5:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld7:
            r3 = r3 | r17
        Ld9:
            r0 = r11 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le4
            r3 = r3 | r17
            r2 = r29
            goto Lf7
        Le4:
            r17 = r10 & r17
            r2 = r29
            if (r17 != 0) goto Lf7
            boolean r17 = r1.changedInstance(r2)
            if (r17 == 0) goto Lf3
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf5
        Lf3:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf5:
            r3 = r3 | r17
        Lf7:
            r2 = r11 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r2 == 0) goto L102
            r3 = r3 | r17
            r5 = r30
            goto L115
        L102:
            r17 = r10 & r17
            r5 = r30
            if (r17 != 0) goto L115
            boolean r17 = r1.changedInstance(r5)
            if (r17 == 0) goto L111
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L113
        L111:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L113:
            r3 = r3 | r17
        L115:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r5 = r3 & r17
            r7 = 38347922(0x2492492, float:1.4777643E-37)
            if (r5 != r7) goto L138
            boolean r5 = r1.getSkipping()
            if (r5 != 0) goto L126
            goto L138
        L126:
            r1.skipToGroupEnd()
            r2 = r23
            r3 = r24
            r7 = r28
            r9 = r30
            r4 = r8
            r5 = r12
            r6 = r14
            r8 = r29
            goto L262
        L138:
            r1.startDefaults()
            r5 = r10 & 1
            if (r5 == 0) goto L15f
            boolean r5 = r1.getDefaultsInvalid()
            if (r5 == 0) goto L146
            goto L15f
        L146:
            r1.skipToGroupEnd()
            r0 = r11 & 8
            if (r0 == 0) goto L14f
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L14f:
            r4 = r23
            r6 = r24
            r0 = r28
            r2 = r29
            r5 = r3
            r7 = r8
            r9 = r12
            r8 = r14
        L15b:
            r3 = r30
            goto L206
        L15f:
            if (r4 == 0) goto L166
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L168
        L166:
            r4 = r23
        L168:
            r5 = 1
            if (r6 == 0) goto L16d
            r6 = r5
            goto L16f
        L16d:
            r6 = r24
        L16f:
            r7 = r11 & 8
            if (r7 == 0) goto L17d
            androidx.compose.material3.SliderDefaults r7 = androidx.compose.material3.SliderDefaults.INSTANCE
            r8 = 6
            androidx.compose.material3.SliderColors r7 = r7.colors(r1, r8)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L17e
        L17d:
            r7 = r8
        L17e:
            java.lang.String r8 = "CC(remember):Slider.kt#9igjgp"
            if (r9 == 0) goto L1a1
            r9 = 1661349858(0x63062fe2, float:2.475314E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r8)
            java.lang.Object r9 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r9 != r12) goto L19b
            androidx.compose.foundation.interaction.MutableInteractionSource r9 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r9)
        L19b:
            androidx.compose.foundation.interaction.MutableInteractionSource r9 = (androidx.compose.foundation.interaction.MutableInteractionSource) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            goto L1a2
        L1a1:
            r9 = r12
        L1a2:
            if (r13 == 0) goto L1c3
            r12 = 1661352866(0x63063ba2, float:2.4761607E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r8)
            java.lang.Object r8 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r8 != r12) goto L1bd
            androidx.compose.foundation.interaction.MutableInteractionSource r8 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r8)
        L1bd:
            androidx.compose.foundation.interaction.MutableInteractionSource r8 = (androidx.compose.foundation.interaction.MutableInteractionSource) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            goto L1c4
        L1c3:
            r8 = r14
        L1c4:
            r12 = 54
            if (r15 == 0) goto L1d7
            androidx.compose.material3.SliderKt$RangeSlider$14 r13 = new androidx.compose.material3.SliderKt$RangeSlider$14
            r13.<init>(r9, r7, r6)
            r14 = 1884205643(0x704eb24b, float:2.5587782E29)
            androidx.compose.runtime.internal.ComposableLambda r13 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r5, r13, r1, r12)
            kotlin.jvm.functions.Function3 r13 = (kotlin.jvm.functions.Function3) r13
            goto L1d9
        L1d7:
            r13 = r28
        L1d9:
            if (r0 == 0) goto L1ea
            androidx.compose.material3.SliderKt$RangeSlider$15 r0 = new androidx.compose.material3.SliderKt$RangeSlider$15
            r0.<init>(r8, r7, r6)
            r14 = 1016457138(0x3c95e7b2, float:0.018298957)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r5, r0, r1, r12)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            goto L1ec
        L1ea:
            r0 = r29
        L1ec:
            if (r2 == 0) goto L201
            androidx.compose.material3.SliderKt$RangeSlider$16 r2 = new androidx.compose.material3.SliderKt$RangeSlider$16
            r2.<init>(r6, r7)
            r14 = -1617375262(0xffffffff9f98cfe2, float:-6.471842E-20)
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r5, r2, r1, r12)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            r5 = r3
            r3 = r2
            r2 = r0
            r0 = r13
            goto L206
        L201:
            r2 = r0
            r5 = r3
            r0 = r13
            goto L15b
        L206:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L218
            r12 = -1
            java.lang.String r13 = "androidx.compose.material3.RangeSlider (Slider.kt:640)"
            r14 = 511405654(0x1e7b6e56, float:1.3310646E-20)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r5, r12, r13)
        L218:
            int r12 = r22.getSteps()
            if (r12 < 0) goto L27a
            int r12 = r5 >> 3
            r13 = r12 & 14
            int r14 = r5 << 3
            r14 = r14 & 112(0x70, float:1.57E-43)
            r13 = r13 | r14
            r5 = r5 & 896(0x380, float:1.256E-42)
            r5 = r5 | r13
            r13 = r12 & 7168(0x1c00, float:1.0045E-41)
            r5 = r5 | r13
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r12
            r5 = r5 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r12
            r5 = r5 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r12
            r5 = r5 | r13
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r12 = r12 & r13
            r21 = r5 | r12
            r12 = r4
            r13 = r22
            r14 = r6
            r15 = r9
            r16 = r8
            r17 = r0
            r18 = r2
            r19 = r3
            r20 = r1
            RangeSliderImpl(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L25a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L25a:
            r5 = r9
            r9 = r3
            r3 = r6
            r6 = r8
            r8 = r2
            r2 = r4
            r4 = r7
            r7 = r0
        L262:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L279
            androidx.compose.material3.SliderKt$RangeSlider$18 r13 = new androidx.compose.material3.SliderKt$RangeSlider$18
            r0 = r13
            r1 = r22
            r10 = r32
            r11 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L279:
            return
        L27a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "steps should be >= 0"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static final void RangeSlider(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r29, kotlin.jvm.functions.Function1<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, kotlin.Unit> r30, androidx.compose.ui.Modifier r31, boolean r32, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r33, int r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.material3.SliderColors r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
            r9 = r38
            r10 = r39
            r0 = -743091416(0xffffffffd3b55328, float:-1.5575684E12)
            r1 = r37
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(RangeSlider)P(6,3,2,1,7,5,4)408@18812L8,410@18884L39,411@18981L39,423@19399L186,430@19606L184,437@19808L199,413@19026L987:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1c
            r2 = r9 | 6
            r3 = r2
            r2 = r29
            goto L30
        L1c:
            r2 = r9 & 6
            if (r2 != 0) goto L2d
            r2 = r29
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r9
            goto L30
        L2d:
            r2 = r29
            r3 = r9
        L30:
            r4 = r10 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r4 = r9 & 48
            if (r4 != 0) goto L4a
            r4 = r30
            boolean r5 = r1.changedInstance(r4)
            if (r5 == 0) goto L46
            r5 = 32
            goto L48
        L46:
            r5 = 16
        L48:
            r3 = r3 | r5
            goto L4c
        L4a:
            r4 = r30
        L4c:
            r5 = r10 & 4
            if (r5 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r6 = r9 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L66
            r6 = r31
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L62
            r7 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r7 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r7
            goto L68
        L66:
            r6 = r31
        L68:
            r7 = r10 & 8
            if (r7 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r8 = r9 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L82
            r8 = r32
            boolean r11 = r1.changed(r8)
            if (r11 == 0) goto L7e
            r11 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r11 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r11
            goto L84
        L82:
            r8 = r32
        L84:
            r11 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9d
            r11 = r10 & 16
            if (r11 != 0) goto L97
            r11 = r33
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L99
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L9b
        L97:
            r11 = r33
        L99:
            r12 = 8192(0x2000, float:1.148E-41)
        L9b:
            r3 = r3 | r12
            goto L9f
        L9d:
            r11 = r33
        L9f:
            r12 = r10 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto La7
            r3 = r3 | r13
            goto Lb9
        La7:
            r13 = r13 & r9
            if (r13 != 0) goto Lb9
            r13 = r34
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto Lb5
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb7
        Lb5:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb7:
            r3 = r3 | r14
            goto Lbb
        Lb9:
            r13 = r34
        Lbb:
            r14 = r10 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lc3
            r3 = r3 | r15
            goto Ld6
        Lc3:
            r15 = r15 & r9
            if (r15 != 0) goto Ld6
            r15 = r35
            boolean r16 = r1.changedInstance(r15)
            if (r16 == 0) goto Ld1
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld3
        Ld1:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld3:
            r3 = r3 | r16
            goto Ld8
        Ld6:
            r15 = r35
        Ld8:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r9 & r16
            if (r16 != 0) goto Lf4
            r0 = r10 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto Led
            r0 = r36
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Lef
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf1
        Led:
            r0 = r36
        Lef:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf1:
            r3 = r3 | r17
            goto Lf6
        Lf4:
            r0 = r36
        Lf6:
            r17 = 4793491(0x492493, float:6.717112E-39)
            r0 = r3 & r17
            r2 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r2) goto L113
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L107
            goto L113
        L107:
            r1.skipToGroupEnd()
            r3 = r6
            r4 = r8
            r5 = r11
            r6 = r13
            r7 = r15
            r8 = r36
            goto L23c
        L113:
            r1.startDefaults()
            r0 = r9 & 1
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            r2 = 1
            if (r0 == 0) goto L13d
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L125
            goto L13d
        L125:
            r1.skipToGroupEnd()
            r0 = r10 & 16
            if (r0 == 0) goto L12e
            r3 = r3 & r17
        L12e:
            r0 = r10 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L136
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r0
        L136:
            r7 = r36
        L138:
            r0 = r11
            r5 = r15
            r11 = r3
            r3 = r13
            goto L16e
        L13d:
            if (r5 == 0) goto L144
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r6 = r0
        L144:
            if (r7 == 0) goto L147
            r8 = r2
        L147:
            r0 = r10 & 16
            if (r0 == 0) goto L155
            r0 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.ClosedFloatingPointRange r0 = kotlin.ranges.RangesKt.rangeTo(r0, r5)
            r3 = r3 & r17
            r11 = r0
        L155:
            if (r12 == 0) goto L159
            r0 = 0
            r13 = r0
        L159:
            if (r14 == 0) goto L15d
            r0 = 0
            r15 = r0
        L15d:
            r0 = r10 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L136
            androidx.compose.material3.SliderDefaults r0 = androidx.compose.material3.SliderDefaults.INSTANCE
            r5 = 6
            androidx.compose.material3.SliderColors r0 = r0.colors(r1, r5)
            r5 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r5
            r7 = r0
            goto L138
        L16e:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L180
            r12 = -1
            java.lang.String r13 = "androidx.compose.material3.RangeSlider (Slider.kt:409)"
            r14 = -743091416(0xffffffffd3b55328, float:-1.5575684E12)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r11, r12, r13)
        L180:
            r12 = 1661051042(0x6301a0a2, float:2.3912048E21)
            java.lang.String r13 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r13)
            java.lang.Object r12 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r12 != r14) goto L19b
            androidx.compose.foundation.interaction.MutableInteractionSource r12 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r12)
        L19b:
            r15 = r12
            androidx.compose.foundation.interaction.MutableInteractionSource r15 = (androidx.compose.foundation.interaction.MutableInteractionSource) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r12 = 1661054146(0x6301acc2, float:2.3920785E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r13)
            java.lang.Object r12 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r12 != r13) goto L1ba
            androidx.compose.foundation.interaction.MutableInteractionSource r12 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r12)
        L1ba:
            androidx.compose.foundation.interaction.MutableInteractionSource r12 = (androidx.compose.foundation.interaction.MutableInteractionSource) r12
            r19 = r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.material3.SliderKt$RangeSlider$1 r13 = new androidx.compose.material3.SliderKt$RangeSlider$1
            r13.<init>(r15, r7, r8)
            r14 = -811582901(0xffffffffcfa03a4b, float:-5.3763497E9)
            r4 = 54
            androidx.compose.runtime.internal.ComposableLambda r13 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r2, r13, r1, r4)
            r20 = r13
            kotlin.jvm.functions.Function3 r20 = (kotlin.jvm.functions.Function3) r20
            androidx.compose.material3.SliderKt$RangeSlider$2 r13 = new androidx.compose.material3.SliderKt$RangeSlider$2
            r13.<init>(r12, r7, r8)
            r12 = -1832060001(0xffffffff92ccfb9f, float:-1.2936239E-27)
            androidx.compose.runtime.internal.ComposableLambda r12 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r12, r2, r13, r1, r4)
            r21 = r12
            kotlin.jvm.functions.Function3 r21 = (kotlin.jvm.functions.Function3) r21
            androidx.compose.material3.SliderKt$RangeSlider$3 r12 = new androidx.compose.material3.SliderKt$RangeSlider$3
            r12.<init>(r8, r7)
            r13 = 377064480(0x16798c20, float:2.0158275E-25)
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r13, r2, r12, r1, r4)
            r22 = r2
            kotlin.jvm.functions.Function3 r22 = (kotlin.jvm.functions.Function3) r22
            r2 = r11 & 14
            r12 = 918552576(0x36c00000, float:5.722046E-6)
            r2 = r2 | r12
            r12 = r11 & 112(0x70, float:1.57E-43)
            r2 = r2 | r12
            r12 = r11 & 896(0x380, float:1.256E-42)
            r2 = r2 | r12
            r12 = r11 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r11
            r2 = r2 | r12
            int r12 = r11 >> 3
            r13 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r13
            r25 = r2 | r12
            int r2 = r11 >> 9
            r2 = r2 & 896(0x380, float:1.256E-42)
            r26 = r2 | 54
            r27 = 64
            r17 = 0
            r11 = r29
            r12 = r30
            r13 = r6
            r14 = r8
            r2 = r15
            r15 = r0
            r16 = r5
            r18 = r2
            r23 = r3
            r24 = r1
            RangeSlider(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L233
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L233:
            r4 = r8
            r8 = r7
            r7 = r5
            r5 = r0
            r28 = r6
            r6 = r3
            r3 = r28
        L23c:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L255
            androidx.compose.material3.SliderKt$RangeSlider$4 r12 = new androidx.compose.material3.SliderKt$RangeSlider$4
            r0 = r12
            r1 = r29
            r2 = r30
            r9 = r38
            r10 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L255:
            return
    }

    public static final void RangeSlider(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r27, kotlin.jvm.functions.Function1<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, kotlin.Unit> r28, androidx.compose.ui.Modifier r29, boolean r30, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.material3.SliderColors r33, androidx.compose.foundation.interaction.MutableInteractionSource r34, androidx.compose.foundation.interaction.MutableInteractionSource r35, kotlin.jvm.functions.Function3<? super androidx.compose.material3.RangeSliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, kotlin.jvm.functions.Function3<? super androidx.compose.material3.RangeSliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, kotlin.jvm.functions.Function3<? super androidx.compose.material3.RangeSliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, int r39, androidx.compose.runtime.Composer r40, int r41, int r42, int r43) {
            r2 = r28
            r14 = r41
            r15 = r42
            r13 = r43
            r0 = -1048796133(0xffffffffc17ca41b, float:-15.790065)
            r1 = r40
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(RangeSlider)P(11,5,4,1,12,6!1,7!1,8!1,10)511@23750L8,512@23815L39,513@23909L39,514@24007L162,521@24226L160,528@24440L175,538@24684L237,549@25005L44,553@25142L291:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r13 & 1
            if (r3 == 0) goto L20
            r3 = r14 | 6
            r6 = r3
            r3 = r27
            goto L34
        L20:
            r3 = r14 & 6
            if (r3 != 0) goto L31
            r3 = r27
            boolean r6 = r1.changed(r3)
            if (r6 == 0) goto L2e
            r6 = 4
            goto L2f
        L2e:
            r6 = 2
        L2f:
            r6 = r6 | r14
            goto L34
        L31:
            r3 = r27
            r6 = r14
        L34:
            r7 = r13 & 2
            if (r7 == 0) goto L3b
            r6 = r6 | 48
            goto L4b
        L3b:
            r7 = r14 & 48
            if (r7 != 0) goto L4b
            boolean r7 = r1.changedInstance(r2)
            if (r7 == 0) goto L48
            r7 = 32
            goto L4a
        L48:
            r7 = 16
        L4a:
            r6 = r6 | r7
        L4b:
            r7 = r13 & 4
            if (r7 == 0) goto L52
            r6 = r6 | 384(0x180, float:5.38E-43)
            goto L66
        L52:
            r12 = r14 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L66
            r12 = r29
            boolean r16 = r1.changed(r12)
            if (r16 == 0) goto L61
            r16 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r16 = 128(0x80, float:1.8E-43)
        L63:
            r6 = r6 | r16
            goto L68
        L66:
            r12 = r29
        L68:
            r16 = r13 & 8
            if (r16 == 0) goto L6f
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L83
        L6f:
            r4 = r14 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L83
            r4 = r30
            boolean r17 = r1.changed(r4)
            if (r17 == 0) goto L7e
            r17 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r17 = 1024(0x400, float:1.435E-42)
        L80:
            r6 = r6 | r17
            goto L85
        L83:
            r4 = r30
        L85:
            r5 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L9f
            r5 = r13 & 16
            if (r5 != 0) goto L98
            r5 = r31
            boolean r19 = r1.changed(r5)
            if (r19 == 0) goto L9a
            r19 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L98:
            r5 = r31
        L9a:
            r19 = 8192(0x2000, float:1.148E-41)
        L9c:
            r6 = r6 | r19
            goto La1
        L9f:
            r5 = r31
        La1:
            r19 = r13 & 32
            r20 = 196608(0x30000, float:2.75506E-40)
            if (r19 == 0) goto Lac
            r6 = r6 | r20
            r10 = r32
            goto Lbf
        Lac:
            r20 = r14 & r20
            r10 = r32
            if (r20 != 0) goto Lbf
            boolean r21 = r1.changedInstance(r10)
            if (r21 == 0) goto Lbb
            r21 = 131072(0x20000, float:1.83671E-40)
            goto Lbd
        Lbb:
            r21 = 65536(0x10000, float:9.1835E-41)
        Lbd:
            r6 = r6 | r21
        Lbf:
            r21 = 1572864(0x180000, float:2.204052E-39)
            r21 = r14 & r21
            if (r21 != 0) goto Ld9
            r21 = r13 & 64
            r8 = r33
            if (r21 != 0) goto Ld4
            boolean r22 = r1.changed(r8)
            if (r22 == 0) goto Ld4
            r22 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r22 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r6 = r6 | r22
            goto Ldb
        Ld9:
            r8 = r33
        Ldb:
            r9 = r13 & 128(0x80, float:1.8E-43)
            r23 = 12582912(0xc00000, float:1.7632415E-38)
            if (r9 == 0) goto Le6
            r6 = r6 | r23
            r11 = r34
            goto Lf9
        Le6:
            r23 = r14 & r23
            r11 = r34
            if (r23 != 0) goto Lf9
            boolean r24 = r1.changed(r11)
            if (r24 == 0) goto Lf5
            r24 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf7
        Lf5:
            r24 = 4194304(0x400000, float:5.877472E-39)
        Lf7:
            r6 = r6 | r24
        Lf9:
            r0 = r13 & 256(0x100, float:3.59E-43)
            r25 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L104
            r6 = r6 | r25
            r3 = r35
            goto L117
        L104:
            r25 = r14 & r25
            r3 = r35
            if (r25 != 0) goto L117
            boolean r25 = r1.changed(r3)
            if (r25 == 0) goto L113
            r25 = 67108864(0x4000000, float:1.5046328E-36)
            goto L115
        L113:
            r25 = 33554432(0x2000000, float:9.403955E-38)
        L115:
            r6 = r6 | r25
        L117:
            r3 = r13 & 512(0x200, float:7.17E-43)
            r25 = 805306368(0x30000000, float:4.656613E-10)
            if (r3 == 0) goto L122
            r6 = r6 | r25
            r4 = r36
            goto L135
        L122:
            r25 = r14 & r25
            r4 = r36
            if (r25 != 0) goto L135
            boolean r25 = r1.changedInstance(r4)
            if (r25 == 0) goto L131
            r25 = 536870912(0x20000000, float:1.0842022E-19)
            goto L133
        L131:
            r25 = 268435456(0x10000000, float:2.524355E-29)
        L133:
            r6 = r6 | r25
        L135:
            r4 = r13 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L13e
            r17 = r15 | 6
            r5 = r37
            goto L154
        L13e:
            r25 = r15 & 6
            r5 = r37
            if (r25 != 0) goto L152
            boolean r25 = r1.changedInstance(r5)
            if (r25 == 0) goto L14d
            r17 = 4
            goto L14f
        L14d:
            r17 = 2
        L14f:
            r17 = r15 | r17
            goto L154
        L152:
            r17 = r15
        L154:
            r5 = r13 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L15b
            r17 = r17 | 48
            goto L16e
        L15b:
            r25 = r15 & 48
            r8 = r38
            if (r25 != 0) goto L16e
            boolean r25 = r1.changedInstance(r8)
            if (r25 == 0) goto L16a
            r18 = 32
            goto L16c
        L16a:
            r18 = 16
        L16c:
            r17 = r17 | r18
        L16e:
            r8 = r17
            r10 = r13 & 4096(0x1000, float:5.74E-42)
            if (r10 == 0) goto L177
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L18b
        L177:
            r11 = r15 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L18b
            r11 = r39
            boolean r17 = r1.changed(r11)
            if (r17 == 0) goto L186
            r20 = 256(0x100, float:3.59E-43)
            goto L188
        L186:
            r20 = 128(0x80, float:1.8E-43)
        L188:
            r8 = r8 | r20
            goto L18d
        L18b:
            r11 = r39
        L18d:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r11 = r6 & r17
            r12 = 306783378(0x12492492, float:6.3469493E-28)
            if (r11 != r12) goto L1bf
            r11 = r8 & 147(0x93, float:2.06E-43)
            r12 = 146(0x92, float:2.05E-43)
            if (r11 != r12) goto L1bf
            boolean r11 = r1.getSkipping()
            if (r11 != 0) goto L1a4
            goto L1bf
        L1a4:
            r1.skipToGroupEnd()
            r3 = r29
            r4 = r30
            r5 = r31
            r6 = r32
            r7 = r33
            r8 = r34
            r9 = r35
            r10 = r36
            r11 = r37
            r12 = r38
            r13 = r39
            goto L3ef
        L1bf:
            r1.startDefaults()
            r11 = r14 & 1
            java.lang.String r12 = "CC(remember):Slider.kt#9igjgp"
            if (r11 == 0) goto L1fb
            boolean r11 = r1.getDefaultsInvalid()
            if (r11 == 0) goto L1cf
            goto L1fb
        L1cf:
            r1.skipToGroupEnd()
            r0 = r13 & 16
            if (r0 == 0) goto L1da
            r0 = -57345(0xffffffffffff1fff, float:NaN)
            r6 = r6 & r0
        L1da:
            r0 = r13 & 64
            if (r0 == 0) goto L1e2
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r6 = r6 & r0
        L1e2:
            r0 = r29
            r11 = r30
            r3 = r31
            r14 = r32
            r7 = r33
            r17 = r34
            r4 = r35
            r5 = r36
            r10 = r38
            r13 = r39
            r9 = r6
            r6 = r37
            goto L2d7
        L1fb:
            if (r7 == 0) goto L202
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            goto L204
        L202:
            r7 = r29
        L204:
            if (r16 == 0) goto L208
            r11 = 1
            goto L20a
        L208:
            r11 = r30
        L20a:
            r16 = r13 & 16
            if (r16 == 0) goto L21c
            r14 = 0
            r29 = r7
            r7 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.ClosedFloatingPointRange r7 = kotlin.ranges.RangesKt.rangeTo(r14, r7)
            r14 = -57345(0xffffffffffff1fff, float:NaN)
            r6 = r6 & r14
            goto L220
        L21c:
            r29 = r7
            r7 = r31
        L220:
            if (r19 == 0) goto L224
            r14 = 0
            goto L226
        L224:
            r14 = r32
        L226:
            r17 = r13 & 64
            r30 = r7
            if (r17 == 0) goto L238
            androidx.compose.material3.SliderDefaults r7 = androidx.compose.material3.SliderDefaults.INSTANCE
            r13 = 6
            androidx.compose.material3.SliderColors r7 = r7.colors(r1, r13)
            r13 = -3670017(0xffffffffffc7ffff, float:NaN)
            r6 = r6 & r13
            goto L23a
        L238:
            r7 = r33
        L23a:
            if (r9 == 0) goto L25b
            r9 = 1661208834(0x63040902, float:2.4356193E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r12)
            java.lang.Object r9 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r9 != r13) goto L255
            androidx.compose.foundation.interaction.MutableInteractionSource r9 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r9)
        L255:
            androidx.compose.foundation.interaction.MutableInteractionSource r9 = (androidx.compose.foundation.interaction.MutableInteractionSource) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            goto L25d
        L25b:
            r9 = r34
        L25d:
            if (r0 == 0) goto L27e
            r0 = 1661211842(0x630414c2, float:2.436466E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r12)
            java.lang.Object r0 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r0 != r13) goto L278
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r0)
        L278:
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = (androidx.compose.foundation.interaction.MutableInteractionSource) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            goto L280
        L27e:
            r0 = r35
        L280:
            r13 = 54
            if (r3 == 0) goto L298
            androidx.compose.material3.SliderKt$RangeSlider$7 r3 = new androidx.compose.material3.SliderKt$RangeSlider$7
            r3.<init>(r9, r7, r11)
            r31 = r6
            r6 = -1963073082(0xffffffff8afde1c6, float:-2.444794E-32)
            r17 = r9
            r9 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r9, r3, r1, r13)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            goto L29f
        L298:
            r31 = r6
            r17 = r9
            r9 = 1
            r3 = r36
        L29f:
            if (r4 == 0) goto L2b0
            androidx.compose.material3.SliderKt$RangeSlider$8 r4 = new androidx.compose.material3.SliderKt$RangeSlider$8
            r4.<init>(r0, r7, r11)
            r6 = 1908709951(0x71c49a3f, float:1.9470571E30)
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r9, r4, r1, r13)
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            goto L2b2
        L2b0:
            r4 = r37
        L2b2:
            if (r5 == 0) goto L2c3
            androidx.compose.material3.SliderKt$RangeSlider$9 r5 = new androidx.compose.material3.SliderKt$RangeSlider$9
            r5.<init>(r11, r7)
            r6 = -429193201(0xffffffffe66b080f, float:-2.774762E23)
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r9, r5, r1, r13)
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            goto L2c5
        L2c3:
            r5 = r38
        L2c5:
            r9 = r31
            if (r10 == 0) goto L2cd
            r6 = r4
            r10 = r5
            r13 = 0
            goto L2d1
        L2cd:
            r13 = r39
            r6 = r4
            r10 = r5
        L2d1:
            r4 = r0
            r5 = r3
            r0 = r29
            r3 = r30
        L2d7:
            r1.endDefaults()
            boolean r18 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r18 == 0) goto L2eb
            r18 = r7
            java.lang.String r7 = "androidx.compose.material3.RangeSlider (Slider.kt:536)"
            r15 = -1048796133(0xffffffffc17ca41b, float:-15.790065)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r9, r8, r7)
            goto L2ed
        L2eb:
            r18 = r7
        L2ed:
            r7 = 1661236840(0x63047668, float:2.4435023E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r12)
            r7 = r8 & 896(0x380, float:1.256E-42)
            r15 = 256(0x100, float:3.59E-43)
            if (r7 != r15) goto L2fb
            r7 = 1
            goto L2fc
        L2fb:
            r7 = 0
        L2fc:
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r9
            r15 = r15 ^ 24576(0x6000, float:3.4438E-41)
            r19 = r10
            r10 = 16384(0x4000, float:2.2959E-41)
            if (r15 <= r10) goto L30e
            boolean r15 = r1.changed(r3)
            if (r15 != 0) goto L312
        L30e:
            r15 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r15 != r10) goto L314
        L312:
            r10 = 1
            goto L315
        L314:
            r10 = 0
        L315:
            r7 = r7 | r10
            java.lang.Object r10 = r1.rememberedValue()
            if (r7 != 0) goto L324
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r10 != r7) goto L34c
        L324:
            androidx.compose.material3.RangeSliderState r10 = new androidx.compose.material3.RangeSliderState
            java.lang.Comparable r7 = r27.getStart()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            java.lang.Comparable r15 = r27.getEndInclusive()
            java.lang.Number r15 = (java.lang.Number) r15
            float r15 = r15.floatValue()
            r29 = r10
            r30 = r7
            r31 = r15
            r32 = r13
            r33 = r14
            r34 = r3
            r29.<init>(r30, r31, r32, r33, r34)
            r1.updateRememberedValue(r10)
        L34c:
            r7 = r10
            androidx.compose.material3.RangeSliderState r7 = (androidx.compose.material3.RangeSliderState) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r7.setOnValueChangeFinished(r14)
            r10 = 1661246919(0x63049dc7, float:2.4463393E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r12)
            r10 = r9 & 112(0x70, float:1.57E-43)
            r12 = 32
            if (r10 != r12) goto L363
            r12 = 1
            goto L364
        L363:
            r12 = 0
        L364:
            java.lang.Object r10 = r1.rememberedValue()
            if (r12 != 0) goto L372
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r10 != r12) goto L37c
        L372:
            androidx.compose.material3.SliderKt$RangeSlider$10$1 r10 = new androidx.compose.material3.SliderKt$RangeSlider$10$1
            r10.<init>(r2)
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r1.updateRememberedValue(r10)
        L37c:
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r7.setOnValueChange$material3_release(r10)
            java.lang.Comparable r10 = r27.getStart()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            r7.setActiveRangeStart(r10)
            java.lang.Comparable r10 = r27.getEndInclusive()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            r7.setActiveRangeEnd(r10)
            int r10 = r9 >> 3
            r10 = r10 & 1008(0x3f0, float:1.413E-42)
            int r9 = r9 >> 9
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r9
            r10 = r10 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r9
            r10 = r10 | r12
            r12 = 3670016(0x380000, float:5.142788E-39)
            r9 = r9 & r12
            r9 = r9 | r10
            int r8 = r8 << 21
            r10 = 29360128(0x1c00000, float:7.052966E-38)
            r10 = r10 & r8
            r9 = r9 | r10
            r10 = 234881024(0xe000000, float:1.5777218E-30)
            r8 = r8 & r10
            r8 = r8 | r9
            r9 = 8
            r10 = 0
            r29 = r7
            r30 = r0
            r31 = r11
            r32 = r10
            r33 = r17
            r34 = r4
            r35 = r5
            r36 = r6
            r37 = r19
            r38 = r1
            r39 = r8
            r40 = r9
            RangeSlider(r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L3e2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3e2:
            r9 = r4
            r10 = r5
            r4 = r11
            r8 = r17
            r7 = r18
            r12 = r19
            r5 = r3
            r11 = r6
            r6 = r14
            r3 = r0
        L3ef:
            androidx.compose.runtime.ScopeUpdateScope r15 = r1.endRestartGroup()
            if (r15 == 0) goto L411
            androidx.compose.material3.SliderKt$RangeSlider$11 r17 = new androidx.compose.material3.SliderKt$RangeSlider$11
            r0 = r17
            r1 = r27
            r2 = r28
            r14 = r41
            r26 = r15
            r15 = r42
            r16 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0 = r17
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r26
            r1.updateScope(r0)
        L411:
            return
    }

    private static final void RangeSliderImpl(androidx.compose.ui.Modifier r23, androidx.compose.material3.RangeSliderState r24, boolean r25, androidx.compose.foundation.interaction.MutableInteractionSource r26, androidx.compose.foundation.interaction.MutableInteractionSource r27, kotlin.jvm.functions.Function3<? super androidx.compose.material3.RangeSliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function3<? super androidx.compose.material3.RangeSliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function3<? super androidx.compose.material3.RangeSliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.Composer r31, int r32) {
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r32
            r0 = -1411725677(0xffffffffabdac693, float:-1.5544947E-12)
            r1 = r31
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r10 = "C(RangeSliderImpl)P(3,6!1,4!1,5)736@32503L7,746@32756L35,747@32824L33,784@34404L2230,749@32863L3771:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r10)
            r10 = r9 & 6
            if (r10 != 0) goto L2f
            r10 = r23
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L2c
            r11 = 4
            goto L2d
        L2c:
            r11 = 2
        L2d:
            r11 = r11 | r9
            goto L32
        L2f:
            r10 = r23
            r11 = r9
        L32:
            r12 = r9 & 48
            if (r12 != 0) goto L42
            boolean r12 = r1.changedInstance(r2)
            if (r12 == 0) goto L3f
            r12 = 32
            goto L41
        L3f:
            r12 = 16
        L41:
            r11 = r11 | r12
        L42:
            r12 = r9 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L52
            boolean r12 = r1.changed(r3)
            if (r12 == 0) goto L4f
            r12 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r12 = 128(0x80, float:1.8E-43)
        L51:
            r11 = r11 | r12
        L52:
            r12 = r9 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L62
            boolean r12 = r1.changed(r4)
            if (r12 == 0) goto L5f
            r12 = 2048(0x800, float:2.87E-42)
            goto L61
        L5f:
            r12 = 1024(0x400, float:1.435E-42)
        L61:
            r11 = r11 | r12
        L62:
            r12 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L72
            boolean r12 = r1.changed(r5)
            if (r12 == 0) goto L6f
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r12 = 8192(0x2000, float:1.148E-41)
        L71:
            r11 = r11 | r12
        L72:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r9
            if (r12 != 0) goto L83
            boolean r12 = r1.changedInstance(r6)
            if (r12 == 0) goto L80
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L82
        L80:
            r12 = 65536(0x10000, float:9.1835E-41)
        L82:
            r11 = r11 | r12
        L83:
            r12 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 & r9
            if (r12 != 0) goto L94
            boolean r12 = r1.changedInstance(r7)
            if (r12 == 0) goto L91
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto L93
        L91:
            r12 = 524288(0x80000, float:7.34684E-40)
        L93:
            r11 = r11 | r12
        L94:
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = r12 & r9
            if (r12 != 0) goto La5
            boolean r12 = r1.changedInstance(r8)
            if (r12 == 0) goto La2
            r12 = 8388608(0x800000, float:1.1754944E-38)
            goto La4
        La2:
            r12 = 4194304(0x400000, float:5.877472E-39)
        La4:
            r11 = r11 | r12
        La5:
            r12 = 4793491(0x492493, float:6.717112E-39)
            r12 = r12 & r11
            r13 = 4793490(0x492492, float:6.71711E-39)
            if (r12 != r13) goto Lbb
            boolean r12 = r1.getSkipping()
            if (r12 != 0) goto Lb5
            goto Lbb
        Lb5:
            r1.skipToGroupEnd()
            r9 = r7
            goto L52a
        Lbb:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto Lc7
            r12 = -1
            java.lang.String r13 = "androidx.compose.material3.RangeSliderImpl (Slider.kt:735)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r12, r13)
        Lc7:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r12 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r13 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r13)
            java.lang.Object r0 = r1.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.unit.LayoutDirection r12 = androidx.compose.ui.unit.LayoutDirection.Rtl
            r14 = 0
            if (r0 != r12) goto Le3
            r0 = 1
            goto Le4
        Le3:
            r0 = r14
        Le4:
            r2.setRtl$material3_release(r0)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r0 = rangeSliderPressDragModifier(r0, r2, r4, r5, r3)
            androidx.compose.material3.internal.Strings$Companion r12 = androidx.compose.material3.internal.Strings.Companion
            int r12 = androidx.compose.ui.R.string.range_start
            int r12 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r12)
            java.lang.String r12 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r12, r1, r14)
            androidx.compose.material3.internal.Strings$Companion r15 = androidx.compose.material3.internal.Strings.Companion
            int r15 = androidx.compose.ui.R.string.range_end
            int r15 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r15)
            java.lang.String r15 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r15, r1, r14)
            androidx.compose.ui.Modifier r16 = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(r23)
            float r17 = androidx.compose.material3.SliderKt.ThumbWidth
            float r18 = androidx.compose.material3.SliderKt.TrackHeight
            r21 = 12
            r22 = 0
            r19 = 0
            r20 = 0
            androidx.compose.ui.Modifier r13 = androidx.compose.foundation.layout.SizeKt.m722requiredSizeInqDBjuR0$default(r16, r17, r18, r19, r20, r21, r22)
            androidx.compose.ui.Modifier r0 = r13.then(r0)
            r13 = 1662324209(0x63150df1, float:2.7495695E21)
            java.lang.String r14 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r14)
            boolean r13 = r1.changedInstance(r2)
            java.lang.Object r9 = r1.rememberedValue()
            if (r13 != 0) goto L139
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r9 != r13) goto L143
        L139:
            androidx.compose.material3.SliderKt$RangeSliderImpl$2$1 r9 = new androidx.compose.material3.SliderKt$RangeSliderImpl$2$1
            r9.<init>(r2)
            androidx.compose.ui.layout.MeasurePolicy r9 = (androidx.compose.ui.layout.MeasurePolicy) r9
            r1.updateRememberedValue(r9)
        L143:
            androidx.compose.ui.layout.MeasurePolicy r9 = (androidx.compose.ui.layout.MeasurePolicy) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r13 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r10 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r10)
            r13 = 0
            int r18 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r13)
            androidx.compose.runtime.CompositionLocalMap r13 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r19 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r19.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r5 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r5)
            androidx.compose.runtime.Applier r7 = r1.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto L176
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L176:
            r1.startReusableNode()
            boolean r7 = r1.getInserting()
            if (r7 == 0) goto L183
            r1.createNode(r8)
            goto L186
        L183:
            r1.useNode()
        L186:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r9, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r13, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r9 = r7.getInserting()
            if (r9 != 0) goto L1b6
            java.lang.Object r9 = r7.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r18)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r13)
            if (r9 != 0) goto L1c4
        L1b6:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r18)
            r7.updateRememberedValue(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r18)
            r7.apply(r9, r8)
        L1c4:
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r0, r8)
            r0 = 2110426496(0x7dca8d80, float:3.3654846E37)
            java.lang.String r7 = "C755@33080L46,757@33259L100,751@32893L598,768@33689L44,770@33864L98,764@33504L586,777@34103L79:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r7)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.material3.RangeSliderComponents r7 = androidx.compose.material3.RangeSliderComponents.STARTTHUMB
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r0, r7)
            r7 = 0
            r8 = 3
            r9 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.wrapContentWidth$default(r0, r7, r9, r8, r7)
            r9 = 1176461672(0x461f6168, float:10200.352)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r14)
            boolean r9 = r1.changedInstance(r2)
            java.lang.Object r13 = r1.rememberedValue()
            if (r9 != 0) goto L1fe
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r13 != r9) goto L209
        L1fe:
            androidx.compose.material3.SliderKt$RangeSliderImpl$1$1$1 r9 = new androidx.compose.material3.SliderKt$RangeSliderImpl$1$1$1
            r9.<init>(r2)
            r13 = r9
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r1.updateRememberedValue(r13)
        L209:
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.OnRemeasuredModifierKt.onSizeChanged(r0, r13)
            androidx.compose.ui.Modifier r0 = rangeSliderStartThumbSemantics(r0, r2, r3)
            r9 = 1176467454(0x461f77fe, float:10205.998)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r14)
            boolean r9 = r1.changed(r12)
            java.lang.Object r13 = r1.rememberedValue()
            if (r9 != 0) goto L22e
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r13 != r9) goto L239
        L22e:
            androidx.compose.material3.SliderKt$RangeSliderImpl$1$2$1 r9 = new androidx.compose.material3.SliderKt$RangeSliderImpl$1$2$1
            r9.<init>(r12)
            r13 = r9
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r1.updateRememberedValue(r13)
        L239:
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r9 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r0, r9, r13)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.FocusableKt.focusable(r0, r3, r4)
            r9 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r12 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r12)
            androidx.compose.ui.Alignment$Companion r13 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r13 = r13.getTopStart()
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r13 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r13, r9)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r10)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r21 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r21.getConstructor()
            r4 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r5)
            androidx.compose.runtime.Applier r4 = r1.getApplier()
            boolean r4 = r4 instanceof androidx.compose.runtime.Applier
            if (r4 != 0) goto L283
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L283:
            r1.startReusableNode()
            boolean r4 = r1.getInserting()
            if (r4 == 0) goto L290
            r1.createNode(r8)
            goto L293
        L290:
            r1.useNode()
        L293:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r13, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r9, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r9 = r4.getInserting()
            if (r9 != 0) goto L2c3
            java.lang.Object r9 = r4.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r13)
            if (r9 != 0) goto L2d1
        L2c3:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            r4.updateRememberedValue(r9)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r4.apply(r7, r8)
        L2d1:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r0, r7)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r4 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r4)
            androidx.compose.foundation.layout.BoxScopeInstance r7 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r7 = (androidx.compose.foundation.layout.BoxScope) r7
            r7 = 259534201(0xf782d79, float:1.2236102E-29)
            java.lang.String r8 = "C762@33460L17:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r8)
            int r7 = r11 >> 3
            r7 = r7 & 14
            int r8 = r11 >> 12
            r8 = r8 & 112(0x70, float:1.57E-43)
            r8 = r8 | r7
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r6.invoke(r2, r1, r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.material3.RangeSliderComponents r9 = androidx.compose.material3.RangeSliderComponents.ENDTHUMB
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r8, r9)
            r0 = 0
            r9 = 3
            r13 = 0
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.layout.SizeKt.wrapContentWidth$default(r8, r13, r0, r9, r13)
            r0 = 1176481158(0x461fad86, float:10219.381)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r14)
            boolean r0 = r1.changedInstance(r2)
            java.lang.Object r9 = r1.rememberedValue()
            if (r0 != 0) goto L339
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r9 != r0) goto L344
        L339:
            androidx.compose.material3.SliderKt$RangeSliderImpl$1$4$1 r0 = new androidx.compose.material3.SliderKt$RangeSliderImpl$1$4$1
            r0.<init>(r2)
            r9 = r0
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r1.updateRememberedValue(r9)
        L344:
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.OnRemeasuredModifierKt.onSizeChanged(r8, r9)
            androidx.compose.ui.Modifier r0 = rangeSliderEndThumbSemantics(r0, r2, r3)
            r8 = 1176486812(0x461fc39c, float:10224.902)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r8, r14)
            boolean r8 = r1.changed(r15)
            java.lang.Object r9 = r1.rememberedValue()
            if (r8 != 0) goto L369
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L374
        L369:
            androidx.compose.material3.SliderKt$RangeSliderImpl$1$5$1 r8 = new androidx.compose.material3.SliderKt$RangeSliderImpl$1$5$1
            r8.<init>(r15)
            r9 = r8
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r1.updateRememberedValue(r9)
        L374:
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r8 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r0, r8, r9)
            r8 = r5
            r5 = r27
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.FocusableKt.focusable(r0, r3, r5)
            r9 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r12)
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r9 = r9.getTopStart()
            r13 = 0
            androidx.compose.ui.layout.MeasurePolicy r9 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r9, r13)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r10)
            int r14 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r13)
            androidx.compose.runtime.CompositionLocalMap r13 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r15 = r15.getConstructor()
            r3 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r8)
            androidx.compose.runtime.Applier r3 = r1.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L3bf
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L3bf:
            r1.startReusableNode()
            boolean r3 = r1.getInserting()
            if (r3 == 0) goto L3cc
            r1.createNode(r15)
            goto L3cf
        L3cc:
            r1.useNode()
        L3cf:
            androidx.compose.runtime.Composer r3 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r15 = r15.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r9, r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r13, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r13 = r3.getInserting()
            if (r13 != 0) goto L3ff
            java.lang.Object r13 = r3.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r15)
            if (r13 != 0) goto L40d
        L3ff:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            r3.updateRememberedValue(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            r3.apply(r13, r9)
        L40d:
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r0, r9)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r4)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 260130331(0xf81461b, float:1.2747386E-29)
            java.lang.String r3 = "C775@34061L15:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r3)
            int r0 = r11 >> 15
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r9 = r29
            r3 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r9.invoke(r2, r1, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.material3.RangeSliderComponents r13 = androidx.compose.material3.RangeSliderComponents.TRACK
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r0, r13)
            r13 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r12)
            androidx.compose.ui.Alignment$Companion r12 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r12 = r12.getTopStart()
            r13 = 0
            androidx.compose.ui.layout.MeasurePolicy r12 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r12, r13)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r10)
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r13)
            androidx.compose.runtime.CompositionLocalMap r13 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r14 = r14.getConstructor()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r8)
            androidx.compose.runtime.Applier r3 = r1.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L48c
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L48c:
            r1.startReusableNode()
            boolean r3 = r1.getInserting()
            if (r3 == 0) goto L499
            r1.createNode(r14)
            goto L49c
        L499:
            r1.useNode()
        L49c:
            androidx.compose.runtime.Composer r3 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r12, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r13, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r12 = r3.getInserting()
            if (r12 != 0) goto L4cc
            java.lang.Object r12 = r3.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r10)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 != 0) goto L4da
        L4cc:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            r3.updateRememberedValue(r12)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r3.apply(r10, r8)
        L4da:
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r0, r8)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r4)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 260236382(0xf82e45e, float:1.2906954E-29)
            java.lang.String r3 = "C777@34168L12:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r3)
            int r0 = r11 >> 18
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8 = r30
            r8.invoke(r2, r1, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L52a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L52a:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L54d
            androidx.compose.material3.SliderKt$RangeSliderImpl$3 r11 = new androidx.compose.material3.SliderKt$RangeSliderImpl$3
            r0 = r11
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L54d:
            return
    }

    public static final void Slider(float r22, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r23, androidx.compose.ui.Modifier r24, boolean r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.material3.SliderColors r27, androidx.compose.foundation.interaction.MutableInteractionSource r28, int r29, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r31, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r32, androidx.compose.runtime.Composer r33, int r34, int r35, int r36) {
            r1 = r22
            r2 = r23
            r12 = r34
            r14 = r36
            r0 = 1191170377(0x46ffd149, float:32744.643)
            r3 = r33
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            java.lang.String r4 = "C(Slider)P(9,4,3,1,5)256@12184L8,257@12244L39,259@12372L157,266@12578L114,272@12779L92,278@12998L184:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r14 & 1
            if (r4 == 0) goto L1d
            r4 = r12 | 6
            goto L2d
        L1d:
            r4 = r12 & 6
            if (r4 != 0) goto L2c
            boolean r4 = r3.changed(r1)
            if (r4 == 0) goto L29
            r4 = 4
            goto L2a
        L29:
            r4 = 2
        L2a:
            r4 = r4 | r12
            goto L2d
        L2c:
            r4 = r12
        L2d:
            r7 = r14 & 2
            if (r7 == 0) goto L34
            r4 = r4 | 48
            goto L44
        L34:
            r7 = r12 & 48
            if (r7 != 0) goto L44
            boolean r7 = r3.changedInstance(r2)
            if (r7 == 0) goto L41
            r7 = 32
            goto L43
        L41:
            r7 = 16
        L43:
            r4 = r4 | r7
        L44:
            r7 = r14 & 4
            if (r7 == 0) goto L4b
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L5e
        L4b:
            r8 = r12 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L5e
            r8 = r24
            boolean r9 = r3.changed(r8)
            if (r9 == 0) goto L5a
            r9 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r9 = 128(0x80, float:1.8E-43)
        L5c:
            r4 = r4 | r9
            goto L60
        L5e:
            r8 = r24
        L60:
            r9 = r14 & 8
            if (r9 == 0) goto L67
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7a
        L67:
            r10 = r12 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L7a
            r10 = r25
            boolean r11 = r3.changed(r10)
            if (r11 == 0) goto L76
            r11 = 2048(0x800, float:2.87E-42)
            goto L78
        L76:
            r11 = 1024(0x400, float:1.435E-42)
        L78:
            r4 = r4 | r11
            goto L7c
        L7a:
            r10 = r25
        L7c:
            r11 = r14 & 16
            if (r11 == 0) goto L83
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L96
        L83:
            r13 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L96
            r13 = r26
            boolean r15 = r3.changedInstance(r13)
            if (r15 == 0) goto L92
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L92:
            r15 = 8192(0x2000, float:1.148E-41)
        L94:
            r4 = r4 | r15
            goto L98
        L96:
            r13 = r26
        L98:
            r15 = 196608(0x30000, float:2.75506E-40)
            r15 = r15 & r12
            if (r15 != 0) goto Lb3
            r15 = r14 & 32
            if (r15 != 0) goto Lac
            r15 = r27
            boolean r16 = r3.changed(r15)
            if (r16 == 0) goto Lae
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lac:
            r15 = r27
        Lae:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r4 = r4 | r16
            goto Lb5
        Lb3:
            r15 = r27
        Lb5:
            r16 = r14 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc0
            r4 = r4 | r17
            r6 = r28
            goto Ld3
        Lc0:
            r17 = r12 & r17
            r6 = r28
            if (r17 != 0) goto Ld3
            boolean r17 = r3.changed(r6)
            if (r17 == 0) goto Lcf
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r4 = r4 | r17
        Ld3:
            r0 = r14 & 128(0x80, float:1.8E-43)
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Lde
            r4 = r4 | r19
            r5 = r29
            goto Lf1
        Lde:
            r19 = r12 & r19
            r5 = r29
            if (r19 != 0) goto Lf1
            boolean r20 = r3.changed(r5)
            if (r20 == 0) goto Led
            r20 = 8388608(0x800000, float:1.1754944E-38)
            goto Lef
        Led:
            r20 = 4194304(0x400000, float:5.877472E-39)
        Lef:
            r4 = r4 | r20
        Lf1:
            r5 = r14 & 256(0x100, float:3.59E-43)
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            if (r5 == 0) goto Lfc
            r4 = r4 | r20
            r6 = r30
            goto L10f
        Lfc:
            r20 = r12 & r20
            r6 = r30
            if (r20 != 0) goto L10f
            boolean r20 = r3.changedInstance(r6)
            if (r20 == 0) goto L10b
            r20 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10d
        L10b:
            r20 = 33554432(0x2000000, float:9.403955E-38)
        L10d:
            r4 = r4 | r20
        L10f:
            r6 = r14 & 512(0x200, float:7.17E-43)
            r20 = 805306368(0x30000000, float:4.656613E-10)
            if (r6 == 0) goto L11a
            r4 = r4 | r20
            r8 = r31
            goto L12d
        L11a:
            r20 = r12 & r20
            r8 = r31
            if (r20 != 0) goto L12d
            boolean r20 = r3.changedInstance(r8)
            if (r20 == 0) goto L129
            r20 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12b
        L129:
            r20 = 268435456(0x10000000, float:2.524355E-29)
        L12b:
            r4 = r4 | r20
        L12d:
            r20 = r35 & 6
            if (r20 != 0) goto L147
            r8 = r14 & 1024(0x400, float:1.435E-42)
            if (r8 != 0) goto L140
            r8 = r32
            boolean r20 = r3.changed(r8)
            if (r20 == 0) goto L142
            r20 = 4
            goto L144
        L140:
            r8 = r32
        L142:
            r20 = 2
        L144:
            r20 = r35 | r20
            goto L14b
        L147:
            r8 = r32
            r20 = r35
        L14b:
            r21 = 306783379(0x12492493, float:6.34695E-28)
            r8 = r4 & r21
            r10 = 306783378(0x12492492, float:6.3469493E-28)
            if (r8 != r10) goto L176
            r8 = r20 & 3
            r10 = 2
            if (r8 != r10) goto L176
            boolean r8 = r3.getSkipping()
            if (r8 != 0) goto L161
            goto L176
        L161:
            r3.skipToGroupEnd()
            r7 = r24
            r4 = r25
            r8 = r29
            r9 = r30
            r10 = r31
            r11 = r32
            r5 = r13
            r6 = r15
            r13 = r28
            goto L2e7
        L176:
            r3.startDefaults()
            r8 = r12 & 1
            r18 = 0
            r10 = 1
            if (r8 == 0) goto L1ad
            boolean r8 = r3.getDefaultsInvalid()
            if (r8 == 0) goto L187
            goto L1ad
        L187:
            r3.skipToGroupEnd()
            r0 = r14 & 32
            if (r0 == 0) goto L192
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r0
        L192:
            r0 = r14 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L198
            r20 = r20 & (-15)
        L198:
            r7 = r24
            r8 = r25
            r0 = r29
            r5 = r31
            r6 = r32
            r9 = r13
            r11 = r15
            r10 = r20
            r13 = r28
            r15 = r4
            r4 = r30
            goto L242
        L1ad:
            if (r7 == 0) goto L1b4
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            goto L1b6
        L1b4:
            r7 = r24
        L1b6:
            if (r9 == 0) goto L1ba
            r8 = r10
            goto L1bc
        L1ba:
            r8 = r25
        L1bc:
            if (r11 == 0) goto L1c0
            r9 = 0
            goto L1c1
        L1c0:
            r9 = r13
        L1c1:
            r11 = r14 & 32
            if (r11 == 0) goto L1d1
            androidx.compose.material3.SliderDefaults r11 = androidx.compose.material3.SliderDefaults.INSTANCE
            r13 = 6
            androidx.compose.material3.SliderColors r11 = r11.colors(r3, r13)
            r13 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r13
            goto L1d2
        L1d1:
            r11 = r15
        L1d2:
            if (r16 == 0) goto L1f5
            r13 = -403537365(0xffffffffe7f2822b, float:-2.2904277E24)
            java.lang.String r15 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r13, r15)
            java.lang.Object r13 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            if (r13 != r15) goto L1ef
            androidx.compose.foundation.interaction.MutableInteractionSource r13 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r3.updateRememberedValue(r13)
        L1ef:
            androidx.compose.foundation.interaction.MutableInteractionSource r13 = (androidx.compose.foundation.interaction.MutableInteractionSource) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            goto L1f7
        L1f5:
            r13 = r28
        L1f7:
            if (r0 == 0) goto L1fc
            r0 = r18
            goto L1fe
        L1fc:
            r0 = r29
        L1fe:
            if (r5 == 0) goto L213
            androidx.compose.material3.SliderKt$Slider$6 r5 = new androidx.compose.material3.SliderKt$Slider$6
            r5.<init>(r13, r11, r8)
            r15 = 54
            r24 = r0
            r0 = -1756326375(0xffffffff97509619, float:-6.7397875E-25)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r10, r5, r3, r15)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            goto L217
        L213:
            r24 = r0
            r0 = r30
        L217:
            if (r6 == 0) goto L22a
            androidx.compose.material3.SliderKt$Slider$7 r5 = new androidx.compose.material3.SliderKt$Slider$7
            r5.<init>(r8, r11)
            r6 = 54
            r15 = 2083675534(0x7c325d8e, float:3.7045054E36)
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r15, r10, r5, r3, r6)
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            goto L22c
        L22a:
            r5 = r31
        L22c:
            r6 = r14 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L23a
            r6 = 0
            r15 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.ClosedFloatingPointRange r6 = kotlin.ranges.RangesKt.rangeTo(r6, r15)
            r20 = r20 & (-15)
            goto L23c
        L23a:
            r6 = r32
        L23c:
            r15 = r4
            r10 = r20
            r4 = r0
            r0 = r24
        L242:
            r3.endDefaults()
            boolean r20 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r20 == 0) goto L256
            r20 = r11
            java.lang.String r11 = "androidx.compose.material3.Slider (Slider.kt:270)"
            r12 = 1191170377(0x46ffd149, float:32744.643)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r15, r10, r11)
            goto L258
        L256:
            r20 = r11
        L258:
            r11 = -403520192(0xffffffffe7f2c540, float:-2.2929026E24)
            java.lang.String r12 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r11, r12)
            r11 = 29360128(0x1c00000, float:7.052966E-38)
            r11 = r11 & r15
            r12 = 8388608(0x800000, float:1.1754944E-38)
            if (r11 != r12) goto L269
            r11 = 1
            goto L26b
        L269:
            r11 = r18
        L26b:
            r12 = r10 & 14
            r17 = 6
            r12 = r12 ^ 6
            r14 = 4
            if (r12 <= r14) goto L27a
            boolean r12 = r3.changed(r6)
            if (r12 != 0) goto L27e
        L27a:
            r10 = r10 & 6
            if (r10 != r14) goto L280
        L27e:
            r18 = 1
        L280:
            r10 = r11 | r18
            java.lang.Object r11 = r3.rememberedValue()
            if (r10 != 0) goto L290
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L298
        L290:
            androidx.compose.material3.SliderState r11 = new androidx.compose.material3.SliderState
            r11.<init>(r1, r0, r9, r6)
            r3.updateRememberedValue(r11)
        L298:
            r10 = r11
            androidx.compose.material3.SliderState r10 = (androidx.compose.material3.SliderState) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r10.setOnValueChangeFinished(r9)
            r10.setOnValueChange$material3_release(r2)
            r10.setValue(r1)
            int r11 = r15 >> 3
            r11 = r11 & 1008(0x3f0, float:1.413E-42)
            int r12 = r15 >> 6
            r14 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r14
            r11 = r11 | r12
            int r12 = r15 >> 9
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r12
            r11 = r11 | r14
            r14 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r14
            r11 = r11 | r12
            r12 = 8
            r14 = 0
            r24 = r10
            r25 = r7
            r26 = r8
            r27 = r14
            r28 = r13
            r29 = r4
            r30 = r5
            r31 = r3
            r32 = r11
            r33 = r12
            Slider(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2df
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2df:
            r10 = r5
            r11 = r6
            r5 = r9
            r6 = r20
            r9 = r4
            r4 = r8
            r8 = r0
        L2e7:
            androidx.compose.runtime.ScopeUpdateScope r15 = r3.endRestartGroup()
            if (r15 == 0) goto L307
            androidx.compose.material3.SliderKt$Slider$8 r16 = new androidx.compose.material3.SliderKt$Slider$8
            r0 = r16
            r1 = r22
            r2 = r23
            r3 = r7
            r7 = r13
            r12 = r34
            r13 = r35
            r14 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L307:
            return
    }

    public static final void Slider(float r28, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r29, androidx.compose.ui.Modifier r30, boolean r31, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r32, int r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, androidx.compose.material3.SliderColors r35, androidx.compose.foundation.interaction.MutableInteractionSource r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
            r10 = r38
            r11 = r39
            r0 = -202044027(0xfffffffff3f50d85, float:-3.8830168E31)
            r1 = r37
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Slider)P(7,4,3,1,8,6,5)167@8058L8,168@8118L39,179@8458L181,186@8657L122,170@8166L652:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r11 & 1
            if (r2 == 0) goto L1c
            r2 = r10 | 6
            r3 = r2
            r2 = r28
            goto L30
        L1c:
            r2 = r10 & 6
            if (r2 != 0) goto L2d
            r2 = r28
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r10
            goto L30
        L2d:
            r2 = r28
            r3 = r10
        L30:
            r4 = r11 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r4 = r10 & 48
            if (r4 != 0) goto L4a
            r4 = r29
            boolean r5 = r1.changedInstance(r4)
            if (r5 == 0) goto L46
            r5 = 32
            goto L48
        L46:
            r5 = 16
        L48:
            r3 = r3 | r5
            goto L4c
        L4a:
            r4 = r29
        L4c:
            r5 = r11 & 4
            if (r5 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r6 = r10 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L66
            r6 = r30
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L62
            r7 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r7 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r7
            goto L68
        L66:
            r6 = r30
        L68:
            r7 = r11 & 8
            if (r7 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r8 = r10 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L82
            r8 = r31
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L7e
            r9 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r9 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r9
            goto L84
        L82:
            r8 = r31
        L84:
            r9 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L9d
            r9 = r11 & 16
            if (r9 != 0) goto L97
            r9 = r32
            boolean r12 = r1.changed(r9)
            if (r12 == 0) goto L99
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L9b
        L97:
            r9 = r32
        L99:
            r12 = 8192(0x2000, float:1.148E-41)
        L9b:
            r3 = r3 | r12
            goto L9f
        L9d:
            r9 = r32
        L9f:
            r12 = r11 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto La7
            r3 = r3 | r13
            goto Lb9
        La7:
            r13 = r13 & r10
            if (r13 != 0) goto Lb9
            r13 = r33
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto Lb5
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb7
        Lb5:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb7:
            r3 = r3 | r14
            goto Lbb
        Lb9:
            r13 = r33
        Lbb:
            r14 = r11 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lc3
            r3 = r3 | r15
            goto Ld6
        Lc3:
            r15 = r15 & r10
            if (r15 != 0) goto Ld6
            r15 = r34
            boolean r16 = r1.changedInstance(r15)
            if (r16 == 0) goto Ld1
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld3
        Ld1:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld3:
            r3 = r3 | r16
            goto Ld8
        Ld6:
            r15 = r34
        Ld8:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r10 & r16
            if (r16 != 0) goto Lf4
            r0 = r11 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto Led
            r0 = r35
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Lef
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf1
        Led:
            r0 = r35
        Lef:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf1:
            r3 = r3 | r17
            goto Lf6
        Lf4:
            r0 = r35
        Lf6:
            r0 = r11 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L101
            r3 = r3 | r17
            r2 = r36
            goto L114
        L101:
            r17 = r10 & r17
            r2 = r36
            if (r17 != 0) goto L114
            boolean r17 = r1.changed(r2)
            if (r17 == 0) goto L110
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L112
        L110:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L112:
            r3 = r3 | r17
        L114:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r2 = r3 & r17
            r4 = 38347922(0x2492492, float:1.4777643E-37)
            if (r2 != r4) goto L133
            boolean r2 = r1.getSkipping()
            if (r2 != 0) goto L125
            goto L133
        L125:
            r1.skipToGroupEnd()
            r3 = r6
            r4 = r8
            r5 = r9
            r6 = r13
            r7 = r15
            r8 = r35
            r9 = r36
            goto L241
        L133:
            r1.startDefaults()
            r2 = r10 & 1
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            r4 = 1
            if (r2 == 0) goto L15f
            boolean r2 = r1.getDefaultsInvalid()
            if (r2 == 0) goto L145
            goto L15f
        L145:
            r1.skipToGroupEnd()
            r0 = r11 & 16
            if (r0 == 0) goto L14e
            r3 = r3 & r17
        L14e:
            r0 = r11 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L156
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r0
        L156:
            r5 = r36
            r7 = r3
            r0 = r13
            r2 = r15
            r3 = r35
            goto L1bb
        L15f:
            if (r5 == 0) goto L166
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r6 = r2
        L166:
            if (r7 == 0) goto L169
            r8 = r4
        L169:
            r2 = r11 & 16
            if (r2 == 0) goto L177
            r2 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.ClosedFloatingPointRange r2 = kotlin.ranges.RangesKt.rangeTo(r2, r5)
            r3 = r3 & r17
            r9 = r2
        L177:
            if (r12 == 0) goto L17b
            r2 = 0
            r13 = r2
        L17b:
            if (r14 == 0) goto L17f
            r2 = 0
            r15 = r2
        L17f:
            r2 = r11 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L18f
            androidx.compose.material3.SliderDefaults r2 = androidx.compose.material3.SliderDefaults.INSTANCE
            r5 = 6
            androidx.compose.material3.SliderColors r2 = r2.colors(r1, r5)
            r5 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r5
            goto L191
        L18f:
            r2 = r35
        L191:
            if (r0 == 0) goto L1b5
            r0 = -403669397(0xffffffffe7f07e6b, float:-2.2713999E24)
            java.lang.String r5 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r5)
            java.lang.Object r0 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r0 != r5) goto L1ae
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r0)
        L1ae:
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = (androidx.compose.foundation.interaction.MutableInteractionSource) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r5 = r0
            goto L1b7
        L1b5:
            r5 = r36
        L1b7:
            r7 = r3
            r0 = r13
            r3 = r2
            r2 = r15
        L1bb:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L1cd
            r12 = -1
            java.lang.String r13 = "androidx.compose.material3.Slider (Slider.kt:169)"
            r14 = -202044027(0xfffffffff3f50d85, float:-3.8830168E31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r7, r12, r13)
        L1cd:
            androidx.compose.material3.SliderKt$Slider$2 r12 = new androidx.compose.material3.SliderKt$Slider$2
            r12.<init>(r5, r3, r8)
            r13 = 308249025(0x125f81c1, float:7.0526327E-28)
            r14 = 54
            androidx.compose.runtime.internal.ComposableLambda r12 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r13, r4, r12, r1, r14)
            r20 = r12
            kotlin.jvm.functions.Function3 r20 = (kotlin.jvm.functions.Function3) r20
            androidx.compose.material3.SliderKt$Slider$3 r12 = new androidx.compose.material3.SliderKt$Slider$3
            r12.<init>(r8, r3)
            r13 = -1843234110(0xffffffff92227ac2, float:-5.1269497E-28)
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r13, r4, r12, r1, r14)
            r21 = r4
            kotlin.jvm.functions.Function3 r21 = (kotlin.jvm.functions.Function3) r21
            r4 = r7 & 14
            r12 = 905969664(0x36000000, float:1.9073486E-6)
            r4 = r4 | r12
            r12 = r7 & 112(0x70, float:1.57E-43)
            r4 = r4 | r12
            r12 = r7 & 896(0x380, float:1.256E-42)
            r4 = r4 | r12
            r12 = r7 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r12
            int r12 = r7 >> 6
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r12
            r4 = r4 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r12
            r4 = r4 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r13
            r4 = r4 | r12
            int r12 = r7 << 6
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r12 = r12 & r13
            r24 = r4 | r12
            int r4 = r7 >> 12
            r25 = r4 & 14
            r26 = 0
            r12 = r28
            r13 = r29
            r14 = r6
            r15 = r8
            r16 = r2
            r17 = r3
            r18 = r5
            r19 = r0
            r22 = r9
            r23 = r1
            Slider(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L237
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L237:
            r7 = r2
            r4 = r8
            r8 = r3
            r3 = r6
            r6 = r0
            r27 = r9
            r9 = r5
            r5 = r27
        L241:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L25a
            androidx.compose.material3.SliderKt$Slider$4 r13 = new androidx.compose.material3.SliderKt$Slider$4
            r0 = r13
            r1 = r28
            r2 = r29
            r10 = r38
            r11 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L25a:
            return
    }

    public static final void Slider(androidx.compose.material3.SliderState r18, androidx.compose.ui.Modifier r19, boolean r20, androidx.compose.material3.SliderColors r21, androidx.compose.foundation.interaction.MutableInteractionSource r22, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r8 = r26
            r0 = -1303883986(0xffffffffb2484f2e, float:-1.1659536E-8)
            r1 = r25
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Slider)P(4,3,1)339@15682L8,340@15742L39,341@15830L157,348@16036L114,354@16217L188:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r27 & 1
            if (r2 == 0) goto L1a
            r2 = r8 | 6
            r3 = r2
            r2 = r18
            goto L2e
        L1a:
            r2 = r8 & 6
            if (r2 != 0) goto L2b
            r2 = r18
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
            r2 = r18
            r3 = r8
        L2e:
            r4 = r27 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r8 & 48
            if (r5 != 0) goto L48
            r5 = r19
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
            r5 = r19
        L4a:
            r6 = r27 & 4
            if (r6 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L64
            r7 = r20
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L60
            r9 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r9 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r9
            goto L66
        L64:
            r7 = r20
        L66:
            r9 = r8 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7f
            r9 = r27 & 8
            if (r9 != 0) goto L79
            r9 = r21
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L7b
            r10 = 2048(0x800, float:2.87E-42)
            goto L7d
        L79:
            r9 = r21
        L7b:
            r10 = 1024(0x400, float:1.435E-42)
        L7d:
            r3 = r3 | r10
            goto L81
        L7f:
            r9 = r21
        L81:
            r10 = r27 & 16
            if (r10 == 0) goto L88
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9b
        L88:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9b
            r11 = r22
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L97
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L97:
            r12 = 8192(0x2000, float:1.148E-41)
        L99:
            r3 = r3 | r12
            goto L9d
        L9b:
            r11 = r22
        L9d:
            r12 = r27 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto La5
            r3 = r3 | r13
            goto Lb7
        La5:
            r13 = r13 & r8
            if (r13 != 0) goto Lb7
            r13 = r23
            boolean r14 = r1.changedInstance(r13)
            if (r14 == 0) goto Lb3
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb5
        Lb3:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb5:
            r3 = r3 | r14
            goto Lb9
        Lb7:
            r13 = r23
        Lb9:
            r14 = r27 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lc1
            r3 = r3 | r15
            goto Ld4
        Lc1:
            r15 = r15 & r8
            if (r15 != 0) goto Ld4
            r15 = r24
            boolean r16 = r1.changedInstance(r15)
            if (r16 == 0) goto Lcf
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r3 = r3 | r16
            goto Ld6
        Ld4:
            r15 = r24
        Ld6:
            r16 = 599187(0x92493, float:8.3964E-40)
            r0 = r3 & r16
            r2 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r2) goto Lf2
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le7
            goto Lf2
        Le7:
            r1.skipToGroupEnd()
            r2 = r5
            r3 = r7
            r4 = r9
            r5 = r11
            r6 = r13
            r7 = r15
            goto L1c7
        Lf2:
            r1.startDefaults()
            r0 = r8 & 1
            if (r0 == 0) goto L111
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L100
            goto L111
        L100:
            r1.skipToGroupEnd()
            r0 = r27 & 8
            if (r0 == 0) goto L109
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L109:
            r6 = r3
            r0 = r5
        L10b:
            r2 = r9
            r3 = r11
            r4 = r13
            r5 = r15
            goto L179
        L111:
            if (r4 == 0) goto L118
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L119
        L118:
            r0 = r5
        L119:
            r2 = 1
            if (r6 == 0) goto L11d
            r7 = r2
        L11d:
            r4 = r27 & 8
            if (r4 == 0) goto L12b
            androidx.compose.material3.SliderDefaults r4 = androidx.compose.material3.SliderDefaults.INSTANCE
            r5 = 6
            androidx.compose.material3.SliderColors r4 = r4.colors(r1, r5)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            r9 = r4
        L12b:
            if (r10 == 0) goto L14e
            r4 = -403425429(0xffffffffe7f4376b, float:-2.3065594E24)
            java.lang.String r5 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r5)
            java.lang.Object r4 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L148
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r4)
        L148:
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = (androidx.compose.foundation.interaction.MutableInteractionSource) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r11 = r4
        L14e:
            r4 = 54
            if (r12 == 0) goto L161
            androidx.compose.material3.SliderKt$Slider$10 r5 = new androidx.compose.material3.SliderKt$Slider$10
            r5.<init>(r11, r9, r7)
            r6 = 1426271326(0x55032c5e, float:9.014161E12)
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r2, r5, r1, r4)
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            r13 = r5
        L161:
            if (r14 == 0) goto L177
            androidx.compose.material3.SliderKt$Slider$11 r5 = new androidx.compose.material3.SliderKt$Slider$11
            r5.<init>(r7, r9)
            r6 = 577038345(0x2264e809, float:3.10226E-18)
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r2, r5, r1, r4)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            r5 = r2
            r6 = r3
            r2 = r9
            r3 = r11
            r4 = r13
            goto L179
        L177:
            r6 = r3
            goto L10b
        L179:
            r1.endDefaults()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L18b
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.Slider (Slider.kt:351)"
            r11 = -1303883986(0xffffffffb2484f2e, float:-1.1659536E-8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r6, r9, r10)
        L18b:
            int r9 = r18.getSteps()
            if (r9 < 0) goto L1df
            int r9 = r6 >> 3
            r10 = r9 & 14
            int r11 = r6 << 3
            r11 = r11 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            r6 = r6 & 896(0x380, float:1.256E-42)
            r6 = r6 | r10
            r10 = r9 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 | r10
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r9
            r6 = r6 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r10
            r16 = r6 | r9
            r9 = r0
            r10 = r18
            r11 = r7
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r1
            SliderImpl(r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L1be
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1be:
            r6 = r4
            r4 = r2
            r2 = r0
            r17 = r5
            r5 = r3
            r3 = r7
            r7 = r17
        L1c7:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L1de
            androidx.compose.material3.SliderKt$Slider$13 r11 = new androidx.compose.material3.SliderKt$Slider$13
            r0 = r11
            r1 = r18
            r8 = r26
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L1de:
            return
        L1df:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "steps should be >= 0"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static final void SliderImpl(androidx.compose.ui.Modifier r24, androidx.compose.material3.SliderState r25, boolean r26, androidx.compose.foundation.interaction.MutableInteractionSource r27, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SliderState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.Composer r30, int r31) {
            r2 = r25
            r14 = r26
            r15 = r27
            r1 = r28
            r0 = r29
            r13 = r31
            r3 = 1390990089(0x52e8d309, float:4.999865E11)
            r4 = r30
            androidx.compose.runtime.Composer r12 = r4.startRestartGroup(r3)
            java.lang.String r4 = "C(SliderImpl)P(2,3)665@29717L7,673@30073L28,698@30935L1093,678@30197L1831:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r4)
            r4 = r13 & 6
            r11 = r24
            if (r4 != 0) goto L2b
            boolean r4 = r12.changed(r11)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r13
            goto L2c
        L2b:
            r4 = r13
        L2c:
            r5 = r13 & 48
            if (r5 != 0) goto L3c
            boolean r5 = r12.changedInstance(r2)
            if (r5 == 0) goto L39
            r5 = 32
            goto L3b
        L39:
            r5 = 16
        L3b:
            r4 = r4 | r5
        L3c:
            r5 = r13 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L4c
            boolean r5 = r12.changed(r14)
            if (r5 == 0) goto L49
            r5 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r5 = 128(0x80, float:1.8E-43)
        L4b:
            r4 = r4 | r5
        L4c:
            r5 = r13 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L5c
            boolean r5 = r12.changed(r15)
            if (r5 == 0) goto L59
            r5 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r5 = 1024(0x400, float:1.435E-42)
        L5b:
            r4 = r4 | r5
        L5c:
            r5 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L6c
            boolean r5 = r12.changedInstance(r1)
            if (r5 == 0) goto L69
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r5 = 8192(0x2000, float:1.148E-41)
        L6b:
            r4 = r4 | r5
        L6c:
            r5 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 & r13
            if (r5 != 0) goto L7d
            boolean r5 = r12.changedInstance(r0)
            if (r5 == 0) goto L7a
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L7c
        L7a:
            r5 = 65536(0x10000, float:9.1835E-41)
        L7c:
            r4 = r4 | r5
        L7d:
            r10 = r4
            r4 = 74899(0x12493, float:1.04956E-40)
            r4 = r4 & r10
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r4 != r5) goto L95
            boolean r4 = r12.getSkipping()
            if (r4 != 0) goto L8e
            goto L95
        L8e:
            r12.skipToGroupEnd()
            r3 = r0
            r5 = r12
            goto L3e0
        L95:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto La1
            r4 = -1
            java.lang.String r5 = "androidx.compose.material3.SliderImpl (Slider.kt:664)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r10, r4, r5)
        La1:
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r5 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r4, r5)
            java.lang.Object r3 = r12.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.unit.LayoutDirection r4 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r3 != r4) goto Lbc
            r3 = 1
            goto Lbd
        Lbc:
            r3 = 0
        Lbd:
            r2.setRtl$material3_release(r3)
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.ui.Modifier r8 = sliderTapModifier(r3, r2, r15, r14)
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.foundation.gestures.Orientation r5 = androidx.compose.foundation.gestures.Orientation.Horizontal
            boolean r16 = r25.isRtl$material3_release()
            boolean r17 = r25.isDragging$material3_release()
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r4 = r2
            androidx.compose.foundation.gestures.DraggableState r4 = (androidx.compose.foundation.gestures.DraggableState) r4
            r6 = 174725888(0xa6a1b00, float:1.1271768E-32)
            java.lang.String r7 = "CC(remember):Slider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r6, r7)
            boolean r6 = r12.changedInstance(r2)
            java.lang.Object r9 = r12.rememberedValue()
            r13 = 0
            if (r6 != 0) goto Lf4
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r9 != r6) goto Lff
        Lf4:
            androidx.compose.material3.SliderKt$SliderImpl$drag$1$1 r6 = new androidx.compose.material3.SliderKt$SliderImpl$drag$1$1
            r6.<init>(r2, r13)
            r9 = r6
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
            r12.updateRememberedValue(r9)
        Lff:
            r18 = r9
            kotlin.jvm.functions.Function3 r18 = (kotlin.jvm.functions.Function3) r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r19 = 32
            r20 = 0
            r9 = 0
            r6 = r26
            r21 = r7
            r7 = r27
            r22 = r8
            r8 = r17
            r17 = r10
            r10 = r18
            r11 = r16
            r23 = r12
            r12 = r19
            r0 = r13
            r13 = r20
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.gestures.DraggableKt.draggable$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            androidx.compose.ui.Modifier r4 = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(r24)
            float r5 = androidx.compose.material3.SliderKt.ThumbWidth
            float r6 = androidx.compose.material3.SliderKt.TrackHeight
            r9 = 12
            r10 = 0
            r7 = 0
            r8 = 0
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.SizeKt.m722requiredSizeInqDBjuR0$default(r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.ui.Modifier r4 = sliderSemantics(r4, r2, r14)
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.FocusableKt.focusable(r4, r14, r15)
            r5 = r22
            androidx.compose.ui.Modifier r4 = r4.then(r5)
            androidx.compose.ui.Modifier r3 = r4.then(r3)
            r4 = 174754537(0xa6a8ae9, float:1.1292816E-32)
            r6 = r21
            r5 = r23
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r4, r6)
            boolean r4 = r5.changedInstance(r2)
            java.lang.Object r7 = r5.rememberedValue()
            if (r4 != 0) goto L165
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r7 != r4) goto L170
        L165:
            androidx.compose.material3.SliderKt$SliderImpl$2$1 r4 = new androidx.compose.material3.SliderKt$SliderImpl$2$1
            r4.<init>(r2)
            r7 = r4
            androidx.compose.ui.layout.MeasurePolicy r7 = (androidx.compose.ui.layout.MeasurePolicy) r7
            r5.updateRememberedValue(r7)
        L170:
            androidx.compose.ui.layout.MeasurePolicy r7 = (androidx.compose.ui.layout.MeasurePolicy) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r8 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r4, r8)
            r9 = 0
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r9)
            androidx.compose.runtime.CompositionLocalMap r11 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r13, r4)
            androidx.compose.runtime.Applier r13 = r5.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L1a3
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1a3:
            r5.startReusableNode()
            boolean r13 = r5.getInserting()
            if (r13 == 0) goto L1b0
            r5.createNode(r12)
            goto L1b3
        L1b0:
            r5.useNode()
        L1b3:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r7, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r11, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r11 = r12.getInserting()
            if (r11 != 0) goto L1e3
            java.lang.Object r11 = r12.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r10)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            if (r11 != 0) goto L1f1
        L1e3:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            r12.updateRememberedValue(r11)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r12.apply(r10, r7)
        L1f1:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r3, r7)
            r3 = -610171494(0xffffffffdba1859a, float:-9.0928735E16)
            java.lang.String r7 = "C682@30354L85,680@30227L271,688@30511L74:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r3, r7)
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.material3.SliderComponents r7 = androidx.compose.material3.SliderComponents.THUMB
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r3, r7)
            r7 = 3
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.wrapContentWidth$default(r3, r0, r9, r7, r0)
            r3 = 534510168(0x1fdbfa58, float:9.3164267E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r3, r6)
            boolean r3 = r5.changedInstance(r2)
            java.lang.Object r6 = r5.rememberedValue()
            if (r3 != 0) goto L229
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r6 != r3) goto L234
        L229:
            androidx.compose.material3.SliderKt$SliderImpl$1$1$1 r3 = new androidx.compose.material3.SliderKt$SliderImpl$1$1$1
            r3.<init>(r2)
            r6 = r3
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r5.updateRememberedValue(r6)
        L234:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.OnRemeasuredModifierKt.onSizeChanged(r0, r6)
            r3 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r6 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r3, r6)
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r7 = r7.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r7, r9)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r10, r8)
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r9)
            androidx.compose.runtime.CompositionLocalMap r11 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r13, r4)
            androidx.compose.runtime.Applier r13 = r5.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L278
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L278:
            r5.startReusableNode()
            boolean r13 = r5.getInserting()
            if (r13 == 0) goto L285
            r5.createNode(r12)
            goto L288
        L285:
            r5.useNode()
        L288:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r7, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r11, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r11 = r12.getInserting()
            if (r11 != 0) goto L2b8
            java.lang.Object r11 = r12.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r10)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            if (r11 != 0) goto L2c6
        L2b8:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            r12.updateRememberedValue(r11)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r12.apply(r10, r7)
        L2c6:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r0, r7)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r7 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r7)
            androidx.compose.foundation.layout.BoxScopeInstance r10 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r10 = (androidx.compose.foundation.layout.BoxScope) r10
            r10 = -469300363(0xffffffffe4070b75, float:-9.964544E21)
            java.lang.String r11 = "C686@30472L12:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r10, r11)
            int r10 = r17 >> 3
            r10 = r10 & 14
            int r11 = r17 >> 9
            r11 = r11 & 112(0x70, float:1.57E-43)
            r11 = r11 | r10
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r1.invoke(r2, r5, r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            androidx.compose.material3.SliderComponents r12 = androidx.compose.material3.SliderComponents.TRACK
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r11, r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r3, r6)
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r3 = r3.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r3, r9)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r6, r8)
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r9)
            androidx.compose.runtime.CompositionLocalMap r8 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r12, r4)
            androidx.compose.runtime.Applier r4 = r5.getApplier()
            boolean r4 = r4 instanceof androidx.compose.runtime.Applier
            if (r4 != 0) goto L345
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L345:
            r5.startReusableNode()
            boolean r4 = r5.getInserting()
            if (r4 == 0) goto L352
            r5.createNode(r11)
            goto L355
        L352:
            r5.useNode()
        L355:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r3, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r8, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r8 = r4.getInserting()
            if (r8 != 0) goto L385
            java.lang.Object r8 = r4.rememberedValue()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r6)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r11)
            if (r8 != 0) goto L393
        L385:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            r4.updateRememberedValue(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4.apply(r6, r3)
        L393:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r9, r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r7)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -469202155(0xffffffffe4088b15, float:-1.0075116E22)
            java.lang.String r3 = "C688@30571L12:Slider.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r3)
            int r0 = r17 >> 12
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r10
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3 = r29
            r3.invoke(r2, r5, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L3e0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3e0:
            androidx.compose.runtime.ScopeUpdateScope r8 = r5.endRestartGroup()
            if (r8 == 0) goto L3ff
            androidx.compose.material3.SliderKt$SliderImpl$3 r9 = new androidx.compose.material3.SliderKt$SliderImpl$3
            r0 = r9
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L3ff:
            return
    }

    public static final long SliderRange(float r6, float r7) {
            boolean r0 = java.lang.Float.isNaN(r6)
            if (r0 == 0) goto Ld
            boolean r0 = java.lang.Float.isNaN(r7)
            if (r0 == 0) goto Ld
            goto L19
        Ld:
            double r0 = (double) r6
            double r2 = (double) r7
            r4 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            double r2 = r2 + r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L32
        L19:
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r0 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r7)
            long r6 = (long) r6
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            long r6 = r6 | r0
            long r6 = androidx.compose.material3.SliderRange.m2195constructorimpl(r6)
            return r6
        L32:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "start("
            r0.<init>(r1)
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.String r0 = ") must be <= endInclusive("
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.StringBuilder r6 = r6.append(r7)
            r7 = 41
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    public static final long SliderRange(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r7) {
            java.lang.Comparable r0 = r7.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Comparable r7 = r7.getEndInclusive()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            boolean r1 = java.lang.Float.isNaN(r0)
            if (r1 == 0) goto L21
            boolean r1 = java.lang.Float.isNaN(r7)
            if (r1 == 0) goto L21
            goto L2d
        L21:
            double r1 = (double) r0
            double r3 = (double) r7
            r5 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            double r3 = r3 + r5
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L46
        L2d:
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r2 = (long) r7
            r7 = 32
            long r0 = r0 << r7
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            long r0 = androidx.compose.material3.SliderRange.m2195constructorimpl(r0)
            return r0
        L46:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ClosedFloatingPointRange<Float>.start("
            r1.<init>(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ") must be <= ClosedFloatingPoint.endInclusive("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r7 = r0.append(r7)
            r0 = 41
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
    }

    public static final /* synthetic */ void access$RangeSliderImpl(androidx.compose.ui.Modifier r0, androidx.compose.material3.RangeSliderState r1, boolean r2, androidx.compose.foundation.interaction.MutableInteractionSource r3, androidx.compose.foundation.interaction.MutableInteractionSource r4, kotlin.jvm.functions.Function3 r5, kotlin.jvm.functions.Function3 r6, kotlin.jvm.functions.Function3 r7, androidx.compose.runtime.Composer r8, int r9) {
            RangeSliderImpl(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static final /* synthetic */ void access$SliderImpl(androidx.compose.ui.Modifier r0, androidx.compose.material3.SliderState r1, boolean r2, androidx.compose.foundation.interaction.MutableInteractionSource r3, kotlin.jvm.functions.Function3 r4, kotlin.jvm.functions.Function3 r5, androidx.compose.runtime.Composer r6, int r7) {
            SliderImpl(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    /* renamed from: access$awaitSlop-8vUncbI  reason: not valid java name */
    public static final /* synthetic */ java.lang.Object m2182access$awaitSlop8vUncbI(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1, int r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = m2184awaitSlop8vUncbI(r0, r1, r3, r4)
            return r0
    }

    public static final /* synthetic */ float access$calcFraction(float r0, float r1, float r2) {
            float r0 = calcFraction(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ long access$getThumbSize$p() {
            long r0 = androidx.compose.material3.SliderKt.ThumbSize
            return r0
    }

    public static final /* synthetic */ float access$getThumbTrackGapSize$p() {
            float r0 = androidx.compose.material3.SliderKt.ThumbTrackGapSize
            return r0
    }

    public static final /* synthetic */ float access$getTrackInsideCornerSize$p() {
            float r0 = androidx.compose.material3.SliderKt.TrackInsideCornerSize
            return r0
    }

    public static final /* synthetic */ float access$scale(float r0, float r1, float r2, float r3, float r4) {
            float r0 = scale(r0, r1, r2, r3, r4)
            return r0
    }

    /* renamed from: access$scale-ziovWd0  reason: not valid java name */
    public static final /* synthetic */ long m2183access$scaleziovWd0(float r0, float r1, long r2, float r4, float r5) {
            long r0 = m2187scaleziovWd0(r0, r1, r2, r4, r5)
            return r0
    }

    public static final /* synthetic */ float access$snapValueToTick(float r0, float[] r1, float r2, float r3) {
            float r0 = snapValueToTick(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ float[] access$stepsToTickFractions(int r0) {
            float[] r0 = stepsToTickFractions(r0)
            return r0
    }

    /* renamed from: awaitSlop-8vUncbI  reason: not valid java name */
    private static final java.lang.Object m2184awaitSlop8vUncbI(androidx.compose.ui.input.pointer.AwaitPointerEventScope r8, long r9, int r11, kotlin.coroutines.Continuation<? super kotlin.Pair<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Float>> r12) {
            boolean r0 = r12 instanceof androidx.compose.material3.SliderKt$awaitSlop$1
            if (r0 == 0) goto L14
            r0 = r12
            androidx.compose.material3.SliderKt$awaitSlop$1 r0 = (androidx.compose.material3.SliderKt$awaitSlop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            androidx.compose.material3.SliderKt$awaitSlop$1 r0 = new androidx.compose.material3.SliderKt$awaitSlop$1
            r0.<init>(r12)
        L19:
            r6 = r0
            java.lang.Object r12 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r8 = r6.L$0
            kotlin.jvm.internal.Ref$FloatRef r8 = (kotlin.jvm.internal.Ref.FloatRef) r8
            kotlin.ResultKt.throwOnFailure(r12)
            goto L58
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.jvm.internal.Ref$FloatRef r12 = new kotlin.jvm.internal.Ref$FloatRef
            r12.<init>()
            androidx.compose.material3.SliderKt$awaitSlop$postPointerSlop$1 r1 = new androidx.compose.material3.SliderKt$awaitSlop$postPointerSlop$1
            r1.<init>(r12)
            r5 = r1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6.L$0 = r12
            r6.label = r2
            r1 = r8
            r2 = r9
            r4 = r11
            java.lang.Object r8 = androidx.compose.material3.internal.DragGestureDetectorCopyKt.m2573awaitHorizontalPointerSlopOrCancellationgDDlDlE(r1, r2, r4, r5, r6)
            if (r8 != r0) goto L55
            return r0
        L55:
            r7 = r12
            r12 = r8
            r8 = r7
        L58:
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
            if (r12 == 0) goto L67
            float r8 = r8.element
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r8)
            kotlin.Pair r8 = kotlin.TuplesKt.to(r12, r8)
            goto L68
        L67:
            r8 = 0
        L68:
            return r8
    }

    private static final float calcFraction(float r2, float r3, float r4) {
            float r3 = r3 - r2
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 != 0) goto L8
            r4 = r0
            goto La
        L8:
            float r4 = r4 - r2
            float r4 = r4 / r3
        La:
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = kotlin.ranges.RangesKt.coerceIn(r4, r0, r2)
            return r2
    }

    public static final float getThumbWidth() {
            float r0 = androidx.compose.material3.SliderKt.ThumbWidth
            return r0
    }

    public static final float getTrackHeight() {
            float r0 = androidx.compose.material3.SliderKt.TrackHeight
            return r0
    }

    /* renamed from: isSpecified-If1S1O4  reason: not valid java name */
    public static final boolean m2185isSpecifiedIf1S1O4(long r2) {
            androidx.compose.material3.SliderRange$Companion r0 = androidx.compose.material3.SliderRange.Companion
            long r0 = r0.m2204getUnspecifiedFYbKRX4()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }

    /* renamed from: isSpecified-If1S1O4$annotations  reason: not valid java name */
    public static /* synthetic */ void m2186isSpecifiedIf1S1O4$annotations(long r0) {
            return
    }

    private static final androidx.compose.ui.Modifier rangeSliderEndThumbSemantics(androidx.compose.ui.Modifier r4, androidx.compose.material3.RangeSliderState r5, boolean r6) {
            float r0 = r5.getActiveRangeStart()
            kotlin.ranges.ClosedFloatingPointRange r1 = r5.getValueRange()
            java.lang.Comparable r1 = r1.getEndInclusive()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            kotlin.ranges.ClosedFloatingPointRange r0 = kotlin.ranges.RangesKt.rangeTo(r0, r1)
            androidx.compose.material3.SliderKt$rangeSliderEndThumbSemantics$1 r1 = new androidx.compose.material3.SliderKt$rangeSliderEndThumbSemantics$1
            r1.<init>(r6, r0, r5)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r6 = 1
            r2 = 0
            r3 = 0
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r4, r3, r1, r6, r2)
            androidx.compose.ui.Modifier r6 = androidx.compose.material3.internal.AccessibilityUtilKt.getIncreaseHorizontalSemanticsBounds()
            androidx.compose.ui.Modifier r4 = r4.then(r6)
            float r6 = r5.getActiveRangeEnd()
            int r5 = r5.getEndSteps$material3_release()
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(r4, r6, r0, r5)
            return r4
    }

    private static final androidx.compose.ui.Modifier rangeSliderPressDragModifier(androidx.compose.ui.Modifier r2, androidx.compose.material3.RangeSliderState r3, androidx.compose.foundation.interaction.MutableInteractionSource r4, androidx.compose.foundation.interaction.MutableInteractionSource r5, boolean r6) {
            if (r6 == 0) goto L12
            java.lang.Object[] r6 = new java.lang.Object[]{r4, r5, r3}
            androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1 r0 = new androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1
            r1 = 0
            r0.<init>(r3, r4, r5, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r2, r6, r0)
        L12:
            return r2
    }

    private static final androidx.compose.ui.Modifier rangeSliderStartThumbSemantics(androidx.compose.ui.Modifier r4, androidx.compose.material3.RangeSliderState r5, boolean r6) {
            kotlin.ranges.ClosedFloatingPointRange r0 = r5.getValueRange()
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r1 = r5.getActiveRangeEnd()
            kotlin.ranges.ClosedFloatingPointRange r0 = kotlin.ranges.RangesKt.rangeTo(r0, r1)
            androidx.compose.material3.SliderKt$rangeSliderStartThumbSemantics$1 r1 = new androidx.compose.material3.SliderKt$rangeSliderStartThumbSemantics$1
            r1.<init>(r6, r0, r5)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r6 = 1
            r2 = 0
            r3 = 0
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r4, r3, r1, r6, r2)
            androidx.compose.ui.Modifier r6 = androidx.compose.material3.internal.AccessibilityUtilKt.getIncreaseHorizontalSemanticsBounds()
            androidx.compose.ui.Modifier r4 = r4.then(r6)
            float r6 = r5.getActiveRangeStart()
            int r5 = r5.getStartSteps$material3_release()
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(r4, r6, r0, r5)
            return r4
    }

    private static final float scale(float r0, float r1, float r2, float r3, float r4) {
            float r0 = calcFraction(r0, r1, r2)
            float r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r4, r0)
            return r0
    }

    /* renamed from: scale-ziovWd0  reason: not valid java name */
    private static final long m2187scaleziovWd0(float r1, float r2, long r3, float r5, float r6) {
            float r0 = androidx.compose.material3.SliderRange.m2199getStartimpl(r3)
            float r0 = scale(r1, r2, r0, r5, r6)
            float r3 = androidx.compose.material3.SliderRange.m2198getEndInclusiveimpl(r3)
            float r1 = scale(r1, r2, r3, r5, r6)
            long r1 = SliderRange(r0, r1)
            return r1
    }

    private static final androidx.compose.ui.Modifier sliderSemantics(androidx.compose.ui.Modifier r3, androidx.compose.material3.SliderState r4, boolean r5) {
            androidx.compose.material3.SliderKt$sliderSemantics$1 r0 = new androidx.compose.material3.SliderKt$sliderSemantics$1
            r0.<init>(r5, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r5 = 1
            r1 = 0
            r2 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r3, r2, r0, r5, r1)
            androidx.compose.ui.Modifier r5 = androidx.compose.material3.internal.AccessibilityUtilKt.getIncreaseHorizontalSemanticsBounds()
            androidx.compose.ui.Modifier r3 = r3.then(r5)
            float r5 = r4.getValue()
            kotlin.ranges.ClosedFloatingPointRange r0 = r4.getValueRange()
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            kotlin.ranges.ClosedFloatingPointRange r1 = r4.getValueRange()
            java.lang.Comparable r1 = r1.getEndInclusive()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            kotlin.ranges.ClosedFloatingPointRange r0 = kotlin.ranges.RangesKt.rangeTo(r0, r1)
            int r4 = r4.getSteps()
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(r3, r5, r0, r4)
            return r3
    }

    private static final androidx.compose.ui.Modifier sliderTapModifier(androidx.compose.ui.Modifier r1, androidx.compose.material3.SliderState r2, androidx.compose.foundation.interaction.MutableInteractionSource r3, boolean r4) {
            if (r4 == 0) goto Le
            androidx.compose.material3.SliderKt$sliderTapModifier$1 r4 = new androidx.compose.material3.SliderKt$sliderTapModifier$1
            r0 = 0
            r4.<init>(r2, r0)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r1, r2, r3, r4)
        Le:
            return r1
    }

    private static final float snapValueToTick(float r6, float[] r7, float r8, float r9) {
            int r0 = r7.length
            if (r0 != 0) goto L5
            r7 = 0
            goto L48
        L5:
            r0 = 0
            r0 = r7[r0]
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r7)
            if (r1 != 0) goto L13
            java.lang.Float r7 = java.lang.Float.valueOf(r0)
            goto L48
        L13:
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r8, r9, r0)
            float r2 = r2 - r6
            float r2 = java.lang.Math.abs(r2)
            kotlin.ranges.IntRange r3 = new kotlin.ranges.IntRange
            r4 = 1
            r3.<init>(r4, r1)
            kotlin.collections.IntIterator r1 = r3.iterator()
        L26:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L44
            int r3 = r1.nextInt()
            r3 = r7[r3]
            float r4 = androidx.compose.ui.util.MathHelpersKt.lerp(r8, r9, r3)
            float r4 = r4 - r6
            float r4 = java.lang.Math.abs(r4)
            int r5 = java.lang.Float.compare(r2, r4)
            if (r5 <= 0) goto L26
            r0 = r3
            r2 = r4
            goto L26
        L44:
            java.lang.Float r7 = java.lang.Float.valueOf(r0)
        L48:
            if (r7 == 0) goto L54
            java.lang.Number r7 = (java.lang.Number) r7
            float r6 = r7.floatValue()
            float r6 = androidx.compose.ui.util.MathHelpersKt.lerp(r8, r9, r6)
        L54:
            return r6
    }

    private static final float[] stepsToTickFractions(int r5) {
            r0 = 0
            if (r5 != 0) goto L6
            float[] r5 = new float[r0]
            goto L17
        L6:
            int r1 = r5 + 2
            float[] r2 = new float[r1]
        La:
            if (r0 >= r1) goto L16
            float r3 = (float) r0
            int r4 = r5 + 1
            float r4 = (float) r4
            float r3 = r3 / r4
            r2[r0] = r3
            int r0 = r0 + 1
            goto La
        L16:
            r5 = r2
        L17:
            return r5
    }
}
