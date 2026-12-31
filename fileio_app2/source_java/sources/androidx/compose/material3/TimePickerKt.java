package androidx.compose.material3;
/* compiled from: TimePicker.kt */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u001a7\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00012\u0011\u0010'\u001a\r\u0012\u0004\u0012\u00020#0(¢\u0006\u0002\b)H\u0003ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a\u001d\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/H\u0003¢\u0006\u0002\u00100\u001a%\u00101\u001a\u00020#2\u0006\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/2\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\u00104\u001a-\u00105\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010-\u001a\u00020\u001f2\u0006\u00106\u001a\u00020\u00192\u0006\u00102\u001a\u000203H\u0003¢\u0006\u0002\u00107\u001a\u0015\u00108\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u00109\u001a\u001d\u0010:\u001a\u00020#2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/H\u0003¢\u0006\u0002\u00100\u001a%\u0010;\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/H\u0003¢\u0006\u0002\u0010<\u001a1\u0010=\u001a\u00020#2\u0006\u0010-\u001a\u00020\u001f2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010.\u001a\u00020/2\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\u0010>\u001a=\u0010?\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020CH\u0003¢\u0006\u0002\u0010E\u001a)\u0010F\u001a\u00020#2\u0006\u0010-\u001a\u00020\u001a2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010.\u001a\u00020/H\u0007¢\u0006\u0002\u0010G\u001a%\u0010H\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010.\u001a\u00020/2\u0006\u0010-\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010I\u001a8\u0010J\u001a\u00020#2\u0006\u0010-\u001a\u00020\u001a2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u0010K\u001a\u00020LH\u0007ø\u0001\u0000¢\u0006\u0004\bM\u0010N\u001a \u0010O\u001a\u00020\u001a2\u0006\u0010P\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020\u00192\u0006\u0010R\u001a\u000203H\u0007\u001ab\u0010S\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u00106\u001a\u00020T2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020#0V2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010W\u001a\u00020X2\b\b\u0002\u0010Y\u001a\u00020Z2\b\b\u0002\u0010[\u001a\u00020\\2\u0006\u0010.\u001a\u00020/H\u0003ø\u0001\u0000¢\u0006\u0004\b]\u0010^\u001a:\u0010_\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u00106\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010W\u001a\u00020X2\u0006\u0010.\u001a\u00020/H\u0003ø\u0001\u0000¢\u0006\u0004\b`\u0010a\u001aQ\u0010b\u001a\u00020#2\u0006\u0010c\u001a\u0002032\u0006\u0010d\u001a\u00020C2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020#0(2\u0006\u0010.\u001a\u00020/2\u001c\u0010'\u001a\u0018\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020#0V¢\u0006\u0002\b)¢\u0006\u0002\bgH\u0003¢\u0006\u0002\u0010h\u001a\u001d\u0010i\u001a\u00020#2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/H\u0003¢\u0006\u0002\u00100\u001a%\u0010j\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/H\u0003¢\u0006\u0002\u0010<\u001a1\u0010k\u001a\u00020#2\u0006\u0010-\u001a\u00020\u001f2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010.\u001a\u00020/2\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\u0010>\u001a\u0018\u0010l\u001a\u00020\b2\u0006\u0010m\u001a\u00020\b2\u0006\u0010n\u001a\u00020\bH\u0002\u001a(\u0010o\u001a\u00020\b2\u0006\u0010p\u001a\u00020\b2\u0006\u0010q\u001a\u00020\b2\u0006\u0010r\u001a\u00020\u00192\u0006\u0010s\u001a\u00020\u0019H\u0002\u001a*\u0010t\u001a\u00020u2\u0006\u0010W\u001a\u00020X2\u0006\u0010R\u001a\u0002032\u0006\u0010v\u001a\u00020\u0019H\u0001ø\u0001\u0000¢\u0006\u0004\bw\u0010x\u001a+\u0010y\u001a\u00020\u001a2\b\b\u0002\u0010P\u001a\u00020\u00192\b\b\u0002\u0010Q\u001a\u00020\u00192\b\b\u0002\u0010R\u001a\u000203H\u0007¢\u0006\u0002\u0010z\u001a`\u0010{\u001a\u00020#2\u0006\u0010W\u001a\u00020X2\u0006\u0010-\u001a\u00020\u001a2\u0006\u00106\u001a\u00020T2\u0006\u0010|\u001a\u00020T2\u0006\u0010}\u001a\u00020\u00192\"\u0010~\u001a\u001e\u0012\u0014\u0012\u00120T¢\u0006\r\b\u007f\u0012\t\b\u0080\u0001\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020#0VH\u0002ø\u0001\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u001d\u0010\u0083\u0001\u001a\u00020%*\u00020%2\u0006\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/H\u0002\u001a<\u0010\u0084\u0001\u001a\u00020#*\u00020\u001a2\u0006\u0010n\u001a\u00020\b2\u0006\u0010m\u001a\u00020\b2\u0007\u0010\u0085\u0001\u001a\u00020\b2\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0002ø\u0001\u0000¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001\u001aE\u0010\u008a\u0001\u001a\u00020#*\u00020\u001f2\u0006\u0010n\u001a\u00020\b2\u0006\u0010m\u001a\u00020\b2\u0007\u0010\u0085\u0001\u001a\u00020\b2\u0006\u00102\u001a\u0002032\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0082@ø\u0001\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0016\u0010\u008d\u0001\u001a\u00020%*\u00020%2\u0007\u0010\u008d\u0001\u001a\u000203H\u0003\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\r\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0016\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0017\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0018\u0010\u0018\u001a\u00020\u0019*\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0018\u0010\u001d\u001a\u00020\u001e*\u00020\u001f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u008e\u0001²\u0006\u000b\u0010\u008f\u0001\u001a\u000203X\u008a\u0084\u0002²\u0006\u000b\u0010\u0090\u0001\u001a\u00020TX\u008a\u008e\u0002²\u0006\u000b\u0010\u0091\u0001\u001a\u00020TX\u008a\u008e\u0002²\u0006\f\u0010\u0086\u0001\u001a\u00030\u0092\u0001X\u008a\u008e\u0002²\u0006\f\u0010\u0093\u0001\u001a\u00030\u0087\u0001X\u008a\u008e\u0002"}, d2 = {"ClockDisplayBottomMargin", "Landroidx/compose/ui/unit/Dp;", "F", "ClockFaceBottomMargin", "DisplaySeparatorWidth", "ExtraHours", "Landroidx/collection/IntList;", "FullCircle", "", "HalfCircle", "Hours", "InnerCircleRadius", "MaxDistance", "MinimumInteractiveSize", "Minutes", "OuterCircleSizeRadius", "PeriodToggleMargin", "QuarterCircle", "", "RadiansPerHour", "RadiansPerMinute", "SeparatorZIndex", "SupportLabelTop", "TimeInputBottomPadding", "hourForDisplay", "", "Landroidx/compose/material3/TimePickerState;", "getHourForDisplay", "(Landroidx/compose/material3/TimePickerState;)I", "selectorPos", "Landroidx/compose/ui/unit/DpOffset;", "Landroidx/compose/material3/AnalogTimePickerState;", "getSelectorPos", "(Landroidx/compose/material3/AnalogTimePickerState;)J", "CircularLayout", "", "modifier", "Landroidx/compose/ui/Modifier;", "radius", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "CircularLayout-uFdPcIQ", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ClockDisplayNumbers", "state", "colors", "Landroidx/compose/material3/TimePickerColors;", "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;I)V", "ClockFace", "autoSwitchToMinute", "", "(Landroidx/compose/material3/AnalogTimePickerState;Landroidx/compose/material3/TimePickerColors;ZLandroidx/compose/runtime/Composer;I)V", "ClockText", "value", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/AnalogTimePickerState;IZLandroidx/compose/runtime/Composer;I)V", "DisplaySeparator", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "HorizontalClockDisplay", "HorizontalPeriodToggle", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerState;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;I)V", "HorizontalTimePicker", "(Landroidx/compose/material3/AnalogTimePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;ZLandroidx/compose/runtime/Composer;II)V", "PeriodToggleImpl", "measurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "startShape", "Landroidx/compose/ui/graphics/Shape;", "endShape", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerState;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;I)V", "TimeInput", "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;II)V", "TimeInputImpl", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/material3/TimePickerState;Landroidx/compose/runtime/Composer;I)V", "TimePicker", "layoutType", "Landroidx/compose/material3/TimePickerLayoutType;", "TimePicker-mT9BvqQ", "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;ILandroidx/compose/runtime/Composer;II)V", "TimePickerState", "initialHour", "initialMinute", "is24Hour", "TimePickerTextField", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "selection", "Landroidx/compose/material3/TimePickerSelectionMode;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "TimePickerTextField-1vLObsk", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/TimePickerState;ILandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;II)V", "TimeSelector", "TimeSelector-SAnMeKU", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/material3/TimePickerState;ILandroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;I)V", "ToggleItem", "checked", "shape", "onClick", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "(ZLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/TimePickerColors;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "VerticalClockDisplay", "VerticalPeriodToggle", "VerticalTimePicker", "atan", "y", "x", "dist", "x1", "y1", "x2", "y2", "numberContentDescription", "", "number", "numberContentDescription-dSwYdS4", "(IZILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "rememberTimePickerState", "(IIZLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TimePickerState;", "timeInputOnChange", "prevValue", "max", "onNewValue", "Lkotlin/ParameterName;", "name", "timeInputOnChange-z7XvuPQ", "(ILandroidx/compose/material3/TimePickerState;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/TextFieldValue;ILkotlin/jvm/functions/Function1;)V", "drawSelector", "moveSelector", "maxDist", "center", "Landroidx/compose/ui/unit/IntOffset;", "moveSelector-d3b8Pxo", "(Landroidx/compose/material3/TimePickerState;FFFJ)V", "onTap", "onTap-rOwcSBo", "(Landroidx/compose/material3/AnalogTimePickerState;FFFZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visible", "material3_release", "a11yServicesEnabled", "hourValue", "minuteValue", "Landroidx/compose/ui/geometry/Offset;", "parentCenter"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TimePickerKt {
    private static final float ClockDisplayBottomMargin = 0.0f;
    private static final float ClockFaceBottomMargin = 0.0f;
    private static final float DisplaySeparatorWidth = 0.0f;
    private static final androidx.collection.IntList ExtraHours = null;
    private static final float FullCircle = 6.2831855f;
    private static final float HalfCircle = 3.1415927f;
    private static final androidx.collection.IntList Hours = null;
    private static final float InnerCircleRadius = 0.0f;
    private static final float MaxDistance = 0.0f;
    private static final float MinimumInteractiveSize = 0.0f;
    private static final androidx.collection.IntList Minutes = null;
    private static final float OuterCircleSizeRadius = 0.0f;
    private static final float PeriodToggleMargin = 0.0f;
    private static final double QuarterCircle = 1.5707963267948966d;
    private static final float RadiansPerHour = 0.5235988f;
    private static final float RadiansPerMinute = 0.10471976f;
    private static final float SeparatorZIndex = 2.0f;
    private static final float SupportLabelTop = 0.0f;
    private static final float TimeInputBottomPadding = 0.0f;

    static {
            r0 = 101(0x65, float:1.42E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TimePickerKt.OuterCircleSizeRadius = r0
            r0 = 69
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TimePickerKt.InnerCircleRadius = r0
            r0 = 36
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TimePickerKt.ClockDisplayBottomMargin = r0
            r0 = 24
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TimePickerKt.ClockFaceBottomMargin = r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TimePickerKt.DisplaySeparatorWidth = r1
            r1 = 7
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.TimePickerKt.SupportLabelTop = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TimePickerKt.TimeInputBottomPadding = r0
            r0 = 74
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TimePickerKt.MaxDistance = r0
            r0 = 48
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TimePickerKt.MinimumInteractiveSize = r0
            r0 = 12
            int[] r1 = new int[r0]
            r1 = {x0088: FILL_ARRAY_DATA  , data: [0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55} // fill-array
            androidx.collection.IntList r1 = androidx.collection.IntListKt.intListOf(r1)
            androidx.compose.material3.TimePickerKt.Minutes = r1
            int[] r1 = new int[r0]
            r1 = {x00a4: FILL_ARRAY_DATA  , data: [12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11} // fill-array
            androidx.collection.IntList r1 = androidx.collection.IntListKt.intListOf(r1)
            androidx.compose.material3.TimePickerKt.Hours = r1
            androidx.collection.MutableIntList r2 = new androidx.collection.MutableIntList
            int r3 = r1.getSize()
            r2.<init>(r3)
            int[] r3 = r1.content
            int r1 = r1._size
            r4 = 0
        L70:
            if (r4 >= r1) goto L7c
            r5 = r3[r4]
            int r5 = r5 % r0
            int r5 = r5 + r0
            r2.add(r5)
            int r4 = r4 + 1
            goto L70
        L7c:
            androidx.collection.IntList r2 = (androidx.collection.IntList) r2
            androidx.compose.material3.TimePickerKt.ExtraHours = r2
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TimePickerKt.PeriodToggleMargin = r0
            return
    }

    /* renamed from: CircularLayout-uFdPcIQ  reason: not valid java name */
    private static final void m2399CircularLayoutuFdPcIQ(androidx.compose.ui.Modifier r8, float r9, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            r0 = 1548175696(0x5c474950, float:2.2437651E17)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(CircularLayout)P(1,2:c#ui.unit.Dp)1871@72466L1666,1871@72419L1713:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L13
            r2 = r12 | 6
            goto L23
        L13:
            r2 = r12 & 6
            if (r2 != 0) goto L22
            boolean r2 = r11.changed(r8)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r12
            goto L23
        L22:
            r2 = r12
        L23:
            r3 = r13 & 2
            r4 = 32
            if (r3 == 0) goto L2c
            r2 = r2 | 48
            goto L3b
        L2c:
            r3 = r12 & 48
            if (r3 != 0) goto L3b
            boolean r3 = r11.changed(r9)
            if (r3 == 0) goto L38
            r3 = r4
            goto L3a
        L38:
            r3 = 16
        L3a:
            r2 = r2 | r3
        L3b:
            r3 = r13 & 4
            if (r3 == 0) goto L42
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L52
        L42:
            r3 = r12 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L52
            boolean r3 = r11.changedInstance(r10)
            if (r3 == 0) goto L4f
            r3 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r3 = 128(0x80, float:1.8E-43)
        L51:
            r2 = r2 | r3
        L52:
            r3 = r2 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r3 != r5) goto L65
            boolean r3 = r11.getSkipping()
            if (r3 != 0) goto L5f
            goto L65
        L5f:
            r11.skipToGroupEnd()
        L62:
            r2 = r8
            goto L157
        L65:
            if (r1 == 0) goto L6b
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L6b:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L77
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.CircularLayout (TimePicker.kt:1870)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        L77:
            r0 = -328610546(0xffffffffec69cd0e, float:-1.13059224E27)
            java.lang.String r1 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            r0 = r2 & 112(0x70, float:1.57E-43)
            r1 = 0
            if (r0 != r4) goto L86
            r0 = 1
            goto L87
        L86:
            r0 = r1
        L87:
            java.lang.Object r3 = r11.rememberedValue()
            if (r0 != 0) goto L95
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto La0
        L95:
            androidx.compose.material3.TimePickerKt$CircularLayout$1$1 r0 = new androidx.compose.material3.TimePickerKt$CircularLayout$1$1
            r0.<init>(r9)
            r3 = r0
            androidx.compose.ui.layout.MeasurePolicy r3 = (androidx.compose.ui.layout.MeasurePolicy) r3
            r11.updateRememberedValue(r3)
        La0:
            androidx.compose.ui.layout.MeasurePolicy r3 = (androidx.compose.ui.layout.MeasurePolicy) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            int r0 = r2 >> 6
            r0 = r0 & 14
            int r2 = r2 << 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r4)
            int r1 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r1)
            androidx.compose.runtime.CompositionLocalMap r2 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            int r0 = r0 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | 6
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r7)
            androidx.compose.runtime.Applier r6 = r11.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto Le1
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Le1:
            r11.startReusableNode()
            boolean r6 = r11.getInserting()
            if (r6 == 0) goto Lee
            r11.createNode(r5)
            goto Lf1
        Lee:
            r11.useNode()
        Lf1:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r3, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r3 = r5.getInserting()
            if (r3 != 0) goto L121
            java.lang.Object r3 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r3 != 0) goto L12f
        L121:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r5.updateRememberedValue(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.apply(r1, r2)
        L12f:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r1)
            int r0 = r0 >> 6
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r10.invoke(r11, r0)
            r11.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L62
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L62
        L157:
            androidx.compose.runtime.ScopeUpdateScope r8 = r11.endRestartGroup()
            if (r8 == 0) goto L16c
            androidx.compose.material3.TimePickerKt$CircularLayout$2 r11 = new androidx.compose.material3.TimePickerKt$CircularLayout$2
            r1 = r11
            r3 = r9
            r4 = r10
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r8.updateScope(r11)
        L16c:
            return
    }

    private static final void ClockDisplayNumbers(androidx.compose.material3.TimePickerState r5, androidx.compose.material3.TimePickerColors r6, androidx.compose.runtime.Composer r7, int r8) {
            r0 = -934561141(0xffffffffc84bba8b, float:-208618.17)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            java.lang.String r1 = "C(ClockDisplayNumbers)P(1)1128@47738L5,1131@47873L775,1127@47654L994:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            r1 = r8 & 6
            r2 = 2
            if (r1 != 0) goto L25
            r1 = r8 & 8
            if (r1 != 0) goto L1a
            boolean r1 = r7.changed(r5)
            goto L1e
        L1a:
            boolean r1 = r7.changedInstance(r5)
        L1e:
            if (r1 == 0) goto L22
            r1 = 4
            goto L23
        L22:
            r1 = r2
        L23:
            r1 = r1 | r8
            goto L26
        L25:
            r1 = r8
        L26:
            r3 = r8 & 48
            if (r3 != 0) goto L36
            boolean r3 = r7.changed(r6)
            if (r3 == 0) goto L33
            r3 = 32
            goto L35
        L33:
            r3 = 16
        L35:
            r1 = r1 | r3
        L36:
            r3 = r1 & 19
            r4 = 18
            if (r3 != r4) goto L47
            boolean r3 = r7.getSkipping()
            if (r3 != 0) goto L43
            goto L47
        L43:
            r7.skipToGroupEnd()
            goto L98
        L47:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L53
            r3 = -1
            java.lang.String r4 = "androidx.compose.material3.ClockDisplayNumbers (TimePicker.kt:1126)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L53:
            androidx.compose.runtime.ProvidedValue[] r0 = new androidx.compose.runtime.ProvidedValue[r2]
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.TextKt.getLocalTextStyle()
            androidx.compose.material3.tokens.TimePickerTokens r2 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r2 = r2.getTimeSelectorLabelTextFont()
            r3 = 6
            androidx.compose.ui.text.TextStyle r2 = androidx.compose.material3.TypographyKt.getValue(r2, r7, r3)
            androidx.compose.runtime.ProvidedValue r1 = r1.provides(r2)
            r2 = 0
            r0[r2] = r1
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.unit.LayoutDirection.Ltr
            androidx.compose.runtime.ProvidedValue r1 = r1.provides(r2)
            r2 = 1
            r0[r2] = r1
            androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$1 r1 = new androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$1
            r1.<init>(r5, r6)
            r3 = 54
            r4 = -477913269(0xffffffffe3839f4b, float:-4.8560035E21)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r2, r1, r7, r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r2 = r2 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r1, r7, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L98
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L98:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto La8
            androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$2 r0 = new androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$2
            r0.<init>(r5, r6, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r7.updateScope(r0)
        La8:
            return
    }

    public static final void ClockFace(androidx.compose.material3.AnalogTimePickerState r9, androidx.compose.material3.TimePickerColors r10, boolean r11, androidx.compose.runtime.Composer r12, int r13) {
            r0 = -1170157036(0xffffffffba40d214, float:-7.355523E-4)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(ClockFace)P(2,1)1521@60272L2018,1513@59878L2412:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r13 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r12.changedInstance(r9)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r13
            goto L1c
        L1b:
            r1 = r13
        L1c:
            r2 = r13 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r12.changed(r10)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r13 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r12.changed(r11)
            if (r2 == 0) goto L39
            r2 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r2 = 128(0x80, float:1.8E-43)
        L3b:
            r1 = r1 | r2
        L3c:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L4d
            boolean r2 = r12.getSkipping()
            if (r2 != 0) goto L49
            goto L4d
        L49:
            r12.skipToGroupEnd()
            goto Lbc
        L4d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L59
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.ClockFace (TimePicker.kt:1512)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L59:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.foundation.shape.RoundedCornerShape r1 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            long r2 = r10.m2379getClockDialColor0d7_KjU()
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m235backgroundbw27NRU(r0, r2, r1)
            androidx.compose.material3.ClockDialModifier r1 = new androidx.compose.material3.ClockDialModifier
            int r2 = r9.mo1438getSelectionyecRtBI()
            r3 = 0
            r1.<init>(r9, r11, r2, r3)
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r0 = r0.then(r1)
            androidx.compose.material3.tokens.TimePickerTokens r1 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            float r1 = r1.m3219getClockDialContainerSizeD9Ej5fM()
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r0, r1)
            androidx.compose.ui.Modifier r2 = drawSelector(r0, r9, r10)
            androidx.collection.IntList r1 = r9.getClockFaceValues()
            r0 = 200(0xc8, float:2.8E-43)
            r4 = 0
            r5 = 6
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r0, r4, r3, r5, r3)
            r3 = r0
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            androidx.compose.material3.TimePickerKt$ClockFace$1 r0 = new androidx.compose.material3.TimePickerKt$ClockFace$1
            r0.<init>(r10, r9, r11)
            r4 = 54
            r5 = -1022006568(0xffffffffc3156ad8, float:-149.41736)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r6, r0, r12, r4)
            r5 = r0
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            r7 = 24960(0x6180, float:3.4976E-41)
            r8 = 8
            r4 = 0
            r6 = r12
            androidx.compose.animation.CrossfadeKt.Crossfade(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lbc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbc:
            androidx.compose.runtime.ScopeUpdateScope r12 = r12.endRestartGroup()
            if (r12 == 0) goto Lcc
            androidx.compose.material3.TimePickerKt$ClockFace$2 r0 = new androidx.compose.material3.TimePickerKt$ClockFace$2
            r0.<init>(r9, r10, r11, r13)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r12.updateScope(r0)
        Lcc:
            return
    }

    private static final void ClockText(androidx.compose.ui.Modifier r38, androidx.compose.material3.AnalogTimePickerState r39, int r40, boolean r41, androidx.compose.runtime.Composer r42, int r43) {
            r8 = r39
            r9 = r40
            r10 = r43
            r0 = -206784607(0xfffffffff3acb7a1, float:-2.7368149E31)
            r1 = r42
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ClockText)P(1,2,3)1639@64421L5,*1640@64463L7,1641@64513L40,1642@64578L43,1643@64638L24,1645@64700L142,1665@65318L163,1670@65563L503,1659@65093L1182:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r10 & 6
            r2 = 2
            r15 = r38
            if (r1 != 0) goto L26
            boolean r1 = r11.changed(r15)
            if (r1 == 0) goto L23
            r1 = 4
            goto L24
        L23:
            r1 = r2
        L24:
            r1 = r1 | r10
            goto L27
        L26:
            r1 = r10
        L27:
            r3 = r10 & 48
            if (r3 != 0) goto L37
            boolean r3 = r11.changedInstance(r8)
            if (r3 == 0) goto L34
            r3 = 32
            goto L36
        L34:
            r3 = 16
        L36:
            r1 = r1 | r3
        L37:
            r3 = r10 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L47
            boolean r3 = r11.changed(r9)
            if (r3 == 0) goto L44
            r3 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r3 = 128(0x80, float:1.8E-43)
        L46:
            r1 = r1 | r3
        L47:
            r3 = r10 & 3072(0xc00, float:4.305E-42)
            r13 = r41
            if (r3 != 0) goto L59
            boolean r3 = r11.changed(r13)
            if (r3 == 0) goto L56
            r3 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r3 = 1024(0x400, float:1.435E-42)
        L58:
            r1 = r1 | r3
        L59:
            r7 = r1
            r1 = r7 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r1 != r3) goto L6d
            boolean r1 = r11.getSkipping()
            if (r1 != 0) goto L67
            goto L6d
        L67:
            r11.skipToGroupEnd()
            r0 = r11
            goto L35a
        L6d:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L79
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.ClockText (TimePicker.kt:1638)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r1, r3)
        L79:
            androidx.compose.material3.tokens.TimePickerTokens r0 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r0 = r0.getClockDialLabelTextFont()
            r1 = 6
            androidx.compose.ui.text.TextStyle r31 = androidx.compose.material3.TypographyKt.getValue(r0, r11, r1)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r3)
            java.lang.Object r0 = r11.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            float r1 = androidx.compose.material3.TimePickerKt.MaxDistance
            float r12 = r0.mo373toPx0680j_4(r1)
            r0 = 297230880(0x11b76220, float:2.8932783E-28)
            java.lang.String r14 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r14)
            java.lang.Object r0 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            r5 = 0
            if (r0 != r1) goto Lc7
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r5, r2, r5)
            r11.updateRememberedValue(r0)
        Lc7:
            r4 = r0
            androidx.compose.runtime.MutableState r4 = (androidx.compose.runtime.MutableState) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r0 = 297232963(0x11b76a43, float:2.8937798E-28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r14)
            java.lang.Object r0 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto Lf0
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r0.m6437getZeronOccac()
            androidx.compose.ui.unit.IntOffset r0 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r0)
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r5, r2, r5)
            r11.updateRememberedValue(r0)
        Lf0:
            r3 = r0
            androidx.compose.runtime.MutableState r3 = (androidx.compose.runtime.MutableState) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r0 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r1 = "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            r0 = -954363344(0xffffffffc71d9230, float:-40338.188)
            java.lang.String r1 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            java.lang.Object r0 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L123
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r11)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r1 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r1.<init>(r0)
            r11.updateRememberedValue(r1)
            r0 = r1
        L123:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r0 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            kotlinx.coroutines.CoroutineScope r2 = r0.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            int r0 = r39.mo1438getSelectionyecRtBI()
            boolean r1 = r39.is24hour()
            r5 = r7 & 896(0x380, float:1.256E-42)
            java.lang.String r5 = m2410numberContentDescriptiondSwYdS4(r0, r1, r9, r11, r5)
            r16 = 7
            r17 = 0
            r1 = 0
            r18 = 0
            r19 = 0
            r0 = r40
            r6 = r2
            r2 = r18
            r36 = r3
            r3 = r19
            r37 = r4
            r4 = r16
            r9 = r5
            r10 = 0
            r5 = r17
            java.lang.String r5 = androidx.compose.material3.CalendarLocale_jvmKt.toLocalString$default(r0, r1, r2, r3, r4, r5)
            int r0 = r39.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r1 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r1 = r1.m2432getMinuteyecRtBI()
            boolean r0 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r0, r1)
            if (r0 == 0) goto L182
            int r21 = r39.getMinute()
            r25 = 7
            r26 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            java.lang.String r0 = androidx.compose.material3.CalendarLocale_jvmKt.toLocalString$default(r21, r22, r23, r24, r25, r26)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            goto L198
        L182:
            int r21 = r39.getHour()
            r25 = 7
            r26 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            java.lang.String r0 = androidx.compose.material3.CalendarLocale_jvmKt.toLocalString$default(r21, r22, r23, r24, r25, r26)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
        L198:
            r1 = r0
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r0.getCenter()
            androidx.compose.ui.Modifier r0 = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(r38)
            float r2 = androidx.compose.material3.TimePickerKt.MinimumInteractiveSize
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r0, r2)
            r2 = 297256763(0x11b7c73b, float:2.8995094E-28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r14)
            java.lang.Object r2 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L1ca
            androidx.compose.material3.TimePickerKt$ClockText$1$1 r2 = new androidx.compose.material3.TimePickerKt$ClockText$1$1
            r10 = r36
            r3 = r37
            r2.<init>(r10, r3)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r11.updateRememberedValue(r2)
            goto L1ce
        L1ca:
            r10 = r36
            r3 = r37
        L1ce:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r0, r2)
            r2 = 3
            r13 = 0
            r37 = r3
            r3 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.FocusableKt.focusable$default(r0, r13, r3, r2, r3)
            r0 = 297264943(0x11b7e72f, float:2.9014787E-28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r14)
            boolean r0 = r11.changedInstance(r6)
            boolean r2 = r11.changedInstance(r8)
            r0 = r0 | r2
            boolean r2 = r11.changed(r12)
            r0 = r0 | r2
            r2 = r7 & 7168(0x1c00, float:1.0045E-41)
            r7 = 2048(0x800, float:2.87E-42)
            if (r2 != r7) goto L1fc
            r2 = 1
            goto L1fd
        L1fc:
            r2 = r13
        L1fd:
            r0 = r0 | r2
            boolean r2 = r11.changed(r1)
            r0 = r0 | r2
            java.lang.Object r2 = r11.rememberedValue()
            if (r0 != 0) goto L218
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L212
            goto L218
        L212:
            r12 = r3
            r8 = r4
            r32 = r5
            r13 = 1
            goto L235
        L218:
            androidx.compose.material3.TimePickerKt$ClockText$2$1 r16 = new androidx.compose.material3.TimePickerKt$ClockText$2$1
            r0 = r16
            r2 = r6
            r7 = r3
            r6 = r37
            r3 = r39
            r8 = r4
            r4 = r12
            r32 = r5
            r5 = r41
            r12 = r7
            r13 = 1
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r2 = r16
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r11.updateRememberedValue(r2)
        L235:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r12, r13, r2)
            r1 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r2 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r2)
            r1 = 0
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r8, r1)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r4)
            int r1 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r1)
            androidx.compose.runtime.CompositionLocalMap r3 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r4 = r4.getConstructor()
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r5, r6)
            androidx.compose.runtime.Applier r5 = r11.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L278
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L278:
            r11.startReusableNode()
            boolean r5 = r11.getInserting()
            if (r5 == 0) goto L285
            r11.createNode(r4)
            goto L288
        L285:
            r11.useNode()
        L288:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r2, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r3, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r3 = r4.getInserting()
            if (r3 != 0) goto L2b8
            java.lang.Object r3 = r4.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 != 0) goto L2c6
        L2b8:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r4.updateRememberedValue(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4.apply(r1, r2)
        L2c6:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 1481062706(0x58473932, float:8.7619386E14)
            java.lang.String r1 = "C1688@66158L48,1686@66083L186:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 879062471(0x34656dc7, float:2.1367224E-7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r14)
            boolean r1 = r11.changed(r9)
            java.lang.Object r2 = r11.rememberedValue()
            if (r1 != 0) goto L2ff
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L30a
        L2ff:
            androidx.compose.material3.TimePickerKt$ClockText$3$1$1 r1 = new androidx.compose.material3.TimePickerKt$ClockText$3$1$1
            r1.<init>(r9)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r11.updateRememberedValue(r2)
        L30a:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier r12 = androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(r0, r2)
            r34 = 0
            r35 = 65532(0xfffc, float:9.183E-41)
            r13 = 0
            r0 = 0
            r15 = r0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r33 = 0
            r0 = r11
            r11 = r32
            r32 = r0
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r11, r12, r13, r15, r17, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r0.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L35a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L35a:
            androidx.compose.runtime.ScopeUpdateScope r6 = r0.endRestartGroup()
            if (r6 == 0) goto L375
            androidx.compose.material3.TimePickerKt$ClockText$4 r7 = new androidx.compose.material3.TimePickerKt$ClockText$4
            r0 = r7
            r1 = r38
            r2 = r39
            r3 = r40
            r4 = r41
            r5 = r43
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r6.updateScope(r7)
        L375:
            return
    }

    private static final long ClockText$lambda$29(androidx.compose.runtime.MutableState<androidx.compose.ui.geometry.Offset> r2) {
            androidx.compose.runtime.State r2 = (androidx.compose.runtime.State) r2
            java.lang.Object r2 = r2.getValue()
            androidx.compose.ui.geometry.Offset r2 = (androidx.compose.ui.geometry.Offset) r2
            long r0 = r2.m3609unboximpl()
            return r0
    }

    private static final void ClockText$lambda$30(androidx.compose.runtime.MutableState<androidx.compose.ui.geometry.Offset> r0, long r1) {
            androidx.compose.ui.geometry.Offset r1 = androidx.compose.ui.geometry.Offset.m3588boximpl(r1)
            r0.setValue(r1)
            return
    }

    private static final long ClockText$lambda$32(androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntOffset> r2) {
            androidx.compose.runtime.State r2 = (androidx.compose.runtime.State) r2
            java.lang.Object r2 = r2.getValue()
            androidx.compose.ui.unit.IntOffset r2 = (androidx.compose.ui.unit.IntOffset) r2
            long r0 = r2.m6436unboximpl()
            return r0
    }

    private static final void ClockText$lambda$33(androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntOffset> r0, long r1) {
            androidx.compose.ui.unit.IntOffset r1 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r1)
            r0.setValue(r1)
            return
    }

    private static final void DisplaySeparator(androidx.compose.ui.Modifier r48, androidx.compose.runtime.Composer r49, int r50) {
            r0 = r48
            r1 = r50
            r2 = 2100674302(0x7d35befe, float:1.5098872E37)
            r3 = r49
            androidx.compose.runtime.Composer r15 = r3.startRestartGroup(r2)
            java.lang.String r3 = "C(DisplaySeparator)1326@54104L7,1335@54375L172:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r3)
            r3 = r1 & 6
            r4 = 2
            if (r3 != 0) goto L22
            boolean r3 = r15.changed(r0)
            if (r3 == 0) goto L1f
            r3 = 4
            goto L20
        L1f:
            r3 = r4
        L20:
            r3 = r3 | r1
            goto L23
        L22:
            r3 = r1
        L23:
            r5 = r3 & 3
            if (r5 != r4) goto L35
            boolean r4 = r15.getSkipping()
            if (r4 != 0) goto L2e
            goto L35
        L2e:
            r15.skipToGroupEnd()
            r28 = r15
            goto L1a9
        L35:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L41
            r4 = -1
            java.lang.String r5 = "androidx.compose.material3.DisplaySeparator (TimePicker.kt:1324)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r3, r4, r5)
        L41:
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.material3.TextKt.getLocalTextStyle()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r4)
            java.lang.Object r2 = r15.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r16 = r2
            androidx.compose.ui.text.TextStyle r16 = (androidx.compose.ui.text.TextStyle) r16
            androidx.compose.ui.text.style.TextAlign$Companion r2 = androidx.compose.ui.text.style.TextAlign.Companion
            int r36 = r2.m6188getCentere0LSkKk()
            androidx.compose.ui.text.style.LineHeightStyle r2 = new androidx.compose.ui.text.style.LineHeightStyle
            r42 = r2
            androidx.compose.ui.text.style.LineHeightStyle$Alignment$Companion r3 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.Companion
            float r3 = r3.m6165getCenterPIaL0Z0()
            androidx.compose.ui.text.style.LineHeightStyle$Trim$Companion r4 = androidx.compose.ui.text.style.LineHeightStyle.Trim.Companion
            int r4 = r4.m6177getBothEVpEnUU()
            r5 = 0
            r2.<init>(r3, r4, r5)
            r46 = 15695871(0xef7fff, float:2.19946E-38)
            r47 = 0
            r17 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r37 = 0
            r38 = 0
            r40 = 0
            r41 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            androidx.compose.ui.text.TextStyle r23 = androidx.compose.ui.text.TextStyle.m5797copyp1EtxEg$default(r16, r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35, r36, r37, r38, r40, r41, r42, r43, r44, r45, r46, r47)
            androidx.compose.material3.TimePickerKt$DisplaySeparator$1 r2 = androidx.compose.material3.TimePickerKt$DisplaySeparator$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(r0, r2)
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r3 = r3.getCenter()
            r4 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r5 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r4, r5)
            r4 = 0
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r3, r4)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r6 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r5, r6)
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r4)
            androidx.compose.runtime.CompositionLocalMap r5 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r6.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r8 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r7, r8)
            androidx.compose.runtime.Applier r7 = r15.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto Lf1
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Lf1:
            r15.startReusableNode()
            boolean r7 = r15.getInserting()
            if (r7 == 0) goto Lfe
            r15.createNode(r6)
            goto L101
        Lfe:
            r15.useNode()
        L101:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r3, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r5, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r5 = r6.getInserting()
            if (r5 != 0) goto L131
            java.lang.Object r5 = r6.rememberedValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)
            if (r5 != 0) goto L13f
        L131:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r6.updateRememberedValue(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r6.apply(r4, r3)
        L13f:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r2, r3)
            r2 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r3 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r3)
            androidx.compose.foundation.layout.BoxScopeInstance r2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r2 = (androidx.compose.foundation.layout.BoxScope) r2
            r2 = -789568360(0xffffffffd0f02498, float:-3.223144E10)
            java.lang.String r3 = "C1336@54520L5,1336@54471L70:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r3)
            androidx.compose.material3.tokens.TimeInputTokens r2 = androidx.compose.material3.tokens.TimeInputTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getTimeFieldSeparatorColor()
            r3 = 6
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r15, r3)
            r26 = 0
            r27 = 65530(0xfffa, float:9.1827E-41)
            java.lang.String r3 = ":"
            r4 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r2 = 0
            r28 = r15
            r15 = r2
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r25 = 6
            r24 = r28
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            r28.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1a9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1a9:
            androidx.compose.runtime.ScopeUpdateScope r2 = r28.endRestartGroup()
            if (r2 == 0) goto L1b9
            androidx.compose.material3.TimePickerKt$DisplaySeparator$3 r3 = new androidx.compose.material3.TimePickerKt$DisplaySeparator$3
            r3.<init>(r0, r1)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r2.updateScope(r3)
        L1b9:
            return
    }

    private static final void HorizontalClockDisplay(androidx.compose.material3.TimePickerState r23, androidx.compose.material3.TimePickerColors r24, androidx.compose.runtime.Composer r25, int r26) {
            r0 = r23
            r1 = r24
            r2 = r26
            r3 = 755539561(0x2d089e69, float:7.765879E-12)
            r4 = r25
            androidx.compose.runtime.Composer r4 = r4.startRestartGroup(r3)
            java.lang.String r5 = "C(HorizontalClockDisplay)P(1)1087@46270L590:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r5)
            r5 = r2 & 6
            if (r5 != 0) goto L2c
            r5 = r2 & 8
            if (r5 != 0) goto L21
            boolean r5 = r4.changed(r0)
            goto L25
        L21:
            boolean r5 = r4.changedInstance(r0)
        L25:
            if (r5 == 0) goto L29
            r5 = 4
            goto L2a
        L29:
            r5 = 2
        L2a:
            r5 = r5 | r2
            goto L2d
        L2c:
            r5 = r2
        L2d:
            r6 = r2 & 48
            if (r6 != 0) goto L3d
            boolean r6 = r4.changed(r1)
            if (r6 == 0) goto L3a
            r6 = 32
            goto L3c
        L3a:
            r6 = 16
        L3c:
            r5 = r5 | r6
        L3d:
            r6 = r5 & 19
            r7 = 18
            if (r6 != r7) goto L4f
            boolean r6 = r4.getSkipping()
            if (r6 != 0) goto L4a
            goto L4f
        L4a:
            r4.skipToGroupEnd()
            goto L22f
        L4f:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L5b
            r6 = -1
            java.lang.String r7 = "androidx.compose.material3.HorizontalClockDisplay (TimePicker.kt:1086)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r6, r7)
        L5b:
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r3 = r3.getCenter()
            androidx.compose.foundation.layout.Arrangement$Vertical r3 = (androidx.compose.foundation.layout.Arrangement.Vertical) r3
            r6 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r7 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r6, r7)
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r7 = r7.getStart()
            r8 = 6
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r3, r7, r4, r8)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r9 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r7, r9)
            r10 = 0
            int r11 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r4, r10)
            androidx.compose.runtime.CompositionLocalMap r12 = r4.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r4, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r13.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r15 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r14, r15)
            androidx.compose.runtime.Applier r8 = r4.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto La8
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        La8:
            r4.startReusableNode()
            boolean r8 = r4.getInserting()
            if (r8 == 0) goto Lb5
            r4.createNode(r13)
            goto Lb8
        Lb5:
            r4.useNode()
        Lb8:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r3, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r12, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r12 = r8.getInserting()
            if (r12 != 0) goto Le8
            java.lang.Object r12 = r8.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 != 0) goto Lf6
        Le8:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            r8.updateRememberedValue(r12)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r8.apply(r11, r3)
        Lf6:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r6, r3)
            r3 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            java.lang.String r6 = "C87@4365L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r6)
            androidx.compose.foundation.layout.ColumnScopeInstance r3 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r3 = (androidx.compose.foundation.layout.ColumnScope) r3
            r3 = -1556019140(0xffffffffa341083c, float:-1.0464295E-17)
            java.lang.String r6 = "C1088@46329L34:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r6)
            r3 = r5 & 126(0x7e, float:1.77E-43)
            ClockDisplayNumbers(r0, r1, r4, r3)
            r3 = 919638492(0x36d091dc, float:6.2158633E-6)
            r4.startReplaceGroup(r3)
            java.lang.String r3 = "1090@46407L437"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r3)
            boolean r3 = r23.is24hour()
            if (r3 != 0) goto L211
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            r16 = r3
            androidx.compose.ui.Modifier r16 = (androidx.compose.ui.Modifier) r16
            float r18 = androidx.compose.material3.TimePickerKt.PeriodToggleMargin
            r21 = 13
            r22 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r16, r17, r18, r19, r20, r21, r22)
            r6 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r8 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r6, r8)
            androidx.compose.ui.Alignment$Companion r6 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r6 = r6.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r6 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r6, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r7, r9)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r4, r10)
            androidx.compose.runtime.CompositionLocalMap r8 = r4.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r4, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r9 = r9.getConstructor()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r14, r15)
            androidx.compose.runtime.Applier r10 = r4.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto L174
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L174:
            r4.startReusableNode()
            boolean r10 = r4.getInserting()
            if (r10 == 0) goto L181
            r4.createNode(r9)
            goto L184
        L181:
            r4.useNode()
        L184:
            androidx.compose.runtime.Composer r9 = androidx.compose.runtime.Updater.m3333constructorimpl(r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r6, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r8, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetCompositeKeyHash()
            boolean r8 = r9.getInserting()
            if (r8 != 0) goto L1b4
            java.lang.Object r8 = r9.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r8 != 0) goto L1c2
        L1b4:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r9.updateRememberedValue(r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9.apply(r7, r6)
        L1c2:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r3, r6)
            r3 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r6 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r6)
            androidx.compose.foundation.layout.BoxScopeInstance r3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r3 = (androidx.compose.foundation.layout.BoxScope) r3
            r3 = -743649264(0xffffffffd3acd010, float:-1.4844502E12)
            java.lang.String r6 = "C1091@46484L346:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r6)
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.material3.tokens.TimePickerTokens r6 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            float r6 = r6.m3225getPeriodSelectorHorizontalContainerWidthD9Ej5fM()
            androidx.compose.material3.tokens.TimePickerTokens r7 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            float r7 = r7.m3224getPeriodSelectorHorizontalContainerHeightD9Ej5fM()
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.m728sizeVpY3zN4(r3, r6, r7)
            int r5 = r5 << 3
            r6 = r5 & 112(0x70, float:1.57E-43)
            r7 = 6
            r6 = r6 | r7
            r5 = r5 & 896(0x380, float:1.256E-42)
            r5 = r5 | r6
            HorizontalPeriodToggle(r3, r0, r1, r4, r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r4.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
        L211:
            r4.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r4.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L22f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L22f:
            androidx.compose.runtime.ScopeUpdateScope r3 = r4.endRestartGroup()
            if (r3 == 0) goto L23f
            androidx.compose.material3.TimePickerKt$HorizontalClockDisplay$2 r4 = new androidx.compose.material3.TimePickerKt$HorizontalClockDisplay$2
            r4.<init>(r0, r1, r2)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r3.updateScope(r4)
        L23f:
            return
    }

    private static final void HorizontalPeriodToggle(androidx.compose.ui.Modifier r9, androidx.compose.material3.TimePickerState r10, androidx.compose.material3.TimePickerColors r11, androidx.compose.runtime.Composer r12, int r13) {
            r0 = 1261215927(0x4b2ca0b7, float:1.1313335E7)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(HorizontalPeriodToggle)P(1,2)1160@48810L1014,1188@49871L5,1190@49902L206:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r13 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r12.changed(r9)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r13
            goto L1c
        L1b:
            r1 = r13
        L1c:
            r2 = r13 & 48
            if (r2 != 0) goto L35
            r2 = r13 & 64
            if (r2 != 0) goto L29
            boolean r2 = r12.changed(r10)
            goto L2d
        L29:
            boolean r2 = r12.changedInstance(r10)
        L2d:
            if (r2 == 0) goto L32
            r2 = 32
            goto L34
        L32:
            r2 = 16
        L34:
            r1 = r1 | r2
        L35:
            r2 = r13 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L45
            boolean r2 = r12.changed(r11)
            if (r2 == 0) goto L42
            r2 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r2 = 128(0x80, float:1.8E-43)
        L44:
            r1 = r1 | r2
        L45:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L56
            boolean r2 = r12.getSkipping()
            if (r2 != 0) goto L52
            goto L56
        L52:
            r12.skipToGroupEnd()
            goto Lbe
        L56:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L62
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.HorizontalPeriodToggle (TimePicker.kt:1159)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L62:
            r0 = 2071625362(0x7b7a7e92, float:1.3006414E36)
            java.lang.String r2 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            java.lang.Object r0 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L7d
            androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1 r0 = androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
            r12.updateRememberedValue(r0)
        L7d:
            r4 = r0
            androidx.compose.ui.layout.MeasurePolicy r4 = (androidx.compose.ui.layout.MeasurePolicy) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.material3.tokens.TimePickerTokens r0 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r0 = r0.getPeriodSelectorContainerShape()
            r2 = 6
            androidx.compose.ui.graphics.Shape r0 = androidx.compose.material3.ShapesKt.getValue(r0, r12, r2)
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            androidx.compose.foundation.shape.CornerBasedShape r0 = (androidx.compose.foundation.shape.CornerBasedShape) r0
            androidx.compose.foundation.shape.CornerBasedShape r2 = androidx.compose.material3.ShapesKt.start(r0)
            r5 = r2
            androidx.compose.ui.graphics.Shape r5 = (androidx.compose.ui.graphics.Shape) r5
            androidx.compose.foundation.shape.CornerBasedShape r0 = androidx.compose.material3.ShapesKt.end(r0)
            r6 = r0
            androidx.compose.ui.graphics.Shape r6 = (androidx.compose.ui.graphics.Shape) r6
            r0 = r1 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r2 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            r1 = r1 & 896(0x380, float:1.256E-42)
            r8 = r0 | r1
            r1 = r9
            r2 = r10
            r3 = r11
            r7 = r12
            PeriodToggleImpl(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lbe
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbe:
            androidx.compose.runtime.ScopeUpdateScope r12 = r12.endRestartGroup()
            if (r12 == 0) goto Lce
            androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$1 r0 = new androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$1
            r0.<init>(r9, r10, r11, r13)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r12.updateScope(r0)
        Lce:
            return
    }

    public static final void HorizontalTimePicker(androidx.compose.material3.AnalogTimePickerState r18, androidx.compose.ui.Modifier r19, androidx.compose.material3.TimePickerColors r20, boolean r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
            r1 = r18
            r4 = r21
            r5 = r23
            r0 = 1432307537(0x555f4751, float:1.5343587E13)
            r2 = r22
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(HorizontalTimePicker)P(3,2,1)945@40787L8,948@40837L309:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r24 & 1
            if (r3 == 0) goto L1b
            r3 = r5 | 6
            goto L2b
        L1b:
            r3 = r5 & 6
            if (r3 != 0) goto L2a
            boolean r3 = r2.changedInstance(r1)
            if (r3 == 0) goto L27
            r3 = 4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r5
            goto L2b
        L2a:
            r3 = r5
        L2b:
            r6 = r24 & 2
            if (r6 == 0) goto L32
            r3 = r3 | 48
            goto L45
        L32:
            r7 = r5 & 48
            if (r7 != 0) goto L45
            r7 = r19
            boolean r8 = r2.changed(r7)
            if (r8 == 0) goto L41
            r8 = 32
            goto L43
        L41:
            r8 = 16
        L43:
            r3 = r3 | r8
            goto L47
        L45:
            r7 = r19
        L47:
            r8 = r5 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L60
            r8 = r24 & 4
            if (r8 != 0) goto L5a
            r8 = r20
            boolean r9 = r2.changed(r8)
            if (r9 == 0) goto L5c
            r9 = 256(0x100, float:3.59E-43)
            goto L5e
        L5a:
            r8 = r20
        L5c:
            r9 = 128(0x80, float:1.8E-43)
        L5e:
            r3 = r3 | r9
            goto L62
        L60:
            r8 = r20
        L62:
            r9 = r24 & 8
            if (r9 == 0) goto L69
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L79
        L69:
            r9 = r5 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L79
            boolean r9 = r2.changed(r4)
            if (r9 == 0) goto L76
            r9 = 2048(0x800, float:2.87E-42)
            goto L78
        L76:
            r9 = 1024(0x400, float:1.435E-42)
        L78:
            r3 = r3 | r9
        L79:
            r9 = r3 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r9 != r10) goto L8d
            boolean r9 = r2.getSkipping()
            if (r9 != 0) goto L86
            goto L8d
        L86:
            r2.skipToGroupEnd()
            r6 = r7
        L8a:
            r3 = r8
            goto L1c9
        L8d:
            r2.startDefaults()
            r9 = r5 & 1
            r10 = 6
            if (r9 == 0) goto La7
            boolean r9 = r2.getDefaultsInvalid()
            if (r9 == 0) goto L9c
            goto La7
        L9c:
            r2.skipToGroupEnd()
            r6 = r24 & 4
            if (r6 == 0) goto La5
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        La5:
            r6 = r7
            goto Lbc
        La7:
            if (r6 == 0) goto Lae
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto Laf
        Lae:
            r6 = r7
        Laf:
            r7 = r24 & 4
            if (r7 == 0) goto Lbc
            androidx.compose.material3.TimePickerDefaults r7 = androidx.compose.material3.TimePickerDefaults.INSTANCE
            androidx.compose.material3.TimePickerColors r7 = r7.colors(r2, r10)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            r8 = r7
        Lbc:
            r2.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lcb
            r7 = -1
            java.lang.String r9 = "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:947)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r7, r9)
        Lcb:
            float r15 = androidx.compose.material3.TimePickerKt.ClockFaceBottomMargin
            r16 = 7
            r17 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r11 = r6
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r11, r12, r13, r14, r15, r16, r17)
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r7 = r7.getCenterVertically()
            r9 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r11 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r11)
            androidx.compose.foundation.layout.Arrangement r9 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r9 = r9.getStart()
            r11 = 48
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r9, r7, r2, r11)
            r9 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r11 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r11)
            r9 = 0
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r9)
            androidx.compose.runtime.CompositionLocalMap r11 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r14 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r13, r14)
            androidx.compose.runtime.Applier r13 = r2.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L121
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L121:
            r2.startReusableNode()
            boolean r13 = r2.getInserting()
            if (r13 == 0) goto L12e
            r2.createNode(r12)
            goto L131
        L12e:
            r2.useNode()
        L131:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r7, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r11, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r11 = r12.getInserting()
            if (r11 != 0) goto L161
            java.lang.Object r11 = r12.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            if (r11 != 0) goto L16f
        L161:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r9)
            r12.updateRememberedValue(r11)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r12.apply(r9, r7)
        L16f:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r0, r7)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r7 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
            r0 = 157723300(0x966aaa4, float:2.7765478E-33)
            java.lang.String r7 = "C952@40982L37,953@41028L59,954@41096L44:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            r0 = r1
            androidx.compose.material3.TimePickerState r0 = (androidx.compose.material3.TimePickerState) r0
            r7 = r3 & 14
            int r3 = r3 >> 3
            r9 = r3 & 112(0x70, float:1.57E-43)
            r7 = r7 | r9
            HorizontalClockDisplay(r0, r8, r2, r7)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            float r9 = androidx.compose.material3.TimePickerKt.ClockDisplayBottomMargin
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r0, r9)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r2, r10)
            r0 = r3 & 896(0x380, float:1.256E-42)
            r0 = r0 | r7
            ClockFace(r1, r8, r4, r2, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L8a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8a
        L1c9:
            androidx.compose.runtime.ScopeUpdateScope r7 = r2.endRestartGroup()
            if (r7 == 0) goto L1e3
            androidx.compose.material3.TimePickerKt$HorizontalTimePicker$2 r8 = new androidx.compose.material3.TimePickerKt$HorizontalTimePicker$2
            r0 = r8
            r1 = r18
            r2 = r6
            r4 = r21
            r5 = r23
            r6 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L1e3:
            return
    }

    private static final void PeriodToggleImpl(androidx.compose.ui.Modifier r20, androidx.compose.material3.TimePickerState r21, androidx.compose.material3.TimePickerColors r22, androidx.compose.ui.layout.MeasurePolicy r23, androidx.compose.ui.graphics.Shape r24, androidx.compose.ui.graphics.Shape r25, androidx.compose.runtime.Composer r26, int r27) {
            r1 = r20
            r2 = r21
            r4 = r23
            r7 = r27
            r0 = 1374241901(0x51e9446d, float:1.2523442E11)
            r3 = r26
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            java.lang.String r5 = "C(PeriodToggleImpl)P(3,5!1,2,4)1258@51953L5,1259@52008L41,1263@52129L128,1260@52054L1189:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r5)
            r5 = r7 & 6
            if (r5 != 0) goto L25
            boolean r5 = r3.changed(r1)
            if (r5 == 0) goto L22
            r5 = 4
            goto L23
        L22:
            r5 = 2
        L23:
            r5 = r5 | r7
            goto L26
        L25:
            r5 = r7
        L26:
            r6 = r7 & 48
            if (r6 != 0) goto L3f
            r6 = r7 & 64
            if (r6 != 0) goto L33
            boolean r6 = r3.changed(r2)
            goto L37
        L33:
            boolean r6 = r3.changedInstance(r2)
        L37:
            if (r6 == 0) goto L3c
            r6 = 32
            goto L3e
        L3c:
            r6 = 16
        L3e:
            r5 = r5 | r6
        L3f:
            r6 = r7 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L52
            r6 = r22
            boolean r8 = r3.changed(r6)
            if (r8 == 0) goto L4e
            r8 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r8 = 128(0x80, float:1.8E-43)
        L50:
            r5 = r5 | r8
            goto L54
        L52:
            r6 = r22
        L54:
            r8 = r7 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L64
            boolean r8 = r3.changed(r4)
            if (r8 == 0) goto L61
            r8 = 2048(0x800, float:2.87E-42)
            goto L63
        L61:
            r8 = 1024(0x400, float:1.435E-42)
        L63:
            r5 = r5 | r8
        L64:
            r8 = r7 & 24576(0x6000, float:3.4438E-41)
            r14 = r24
            if (r8 != 0) goto L76
            boolean r8 = r3.changed(r14)
            if (r8 == 0) goto L73
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L75
        L73:
            r8 = 8192(0x2000, float:1.148E-41)
        L75:
            r5 = r5 | r8
        L76:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r7
            r13 = r25
            if (r8 != 0) goto L89
            boolean r8 = r3.changed(r13)
            if (r8 == 0) goto L86
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L88
        L86:
            r8 = 65536(0x10000, float:9.1835E-41)
        L88:
            r5 = r5 | r8
        L89:
            r8 = 74899(0x12493, float:1.04956E-40)
            r8 = r8 & r5
            r9 = 74898(0x12492, float:1.04954E-40)
            if (r8 != r9) goto L9e
            boolean r8 = r3.getSkipping()
            if (r8 != 0) goto L99
            goto L9e
        L99:
            r3.skipToGroupEnd()
            goto L28d
        L9e:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Laa
            r8 = -1
            java.lang.String r9 = "androidx.compose.material3.PeriodToggleImpl (TimePicker.kt:1254)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r8, r9)
        Laa:
            androidx.compose.material3.tokens.TimePickerTokens r0 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            float r0 = r0.m3226getPeriodSelectorOutlineWidthD9Ej5fM()
            long r8 = r22.m2383getPeriodSelectorBorderColor0d7_KjU()
            androidx.compose.foundation.BorderStroke r0 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r0, r8)
            androidx.compose.material3.tokens.TimePickerTokens r8 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r8 = r8.getPeriodSelectorContainerShape()
            r9 = 6
            androidx.compose.ui.graphics.Shape r8 = androidx.compose.material3.ShapesKt.getValue(r8, r3, r9)
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r9)
            androidx.compose.foundation.shape.CornerBasedShape r8 = (androidx.compose.foundation.shape.CornerBasedShape) r8
            androidx.compose.material3.internal.Strings$Companion r9 = androidx.compose.material3.internal.Strings.Companion
            int r9 = androidx.compose.material3.R.string.m3c_time_picker_period_toggle_description
            int r9 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r9)
            r12 = 0
            java.lang.String r9 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r9, r3, r12)
            r10 = -2132305224(0xffffffff80e79ab8, float:-2.1269502E-38)
            java.lang.String r11 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r10, r11)
            boolean r10 = r3.changed(r9)
            java.lang.Object r15 = r3.rememberedValue()
            if (r10 != 0) goto Lf1
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r15 != r10) goto Lfc
        Lf1:
            androidx.compose.material3.TimePickerKt$PeriodToggleImpl$1$1 r10 = new androidx.compose.material3.TimePickerKt$PeriodToggleImpl$1$1
            r10.<init>(r9)
            r15 = r10
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            r3.updateRememberedValue(r15)
        Lfc:
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r10 = 1
            r9 = 0
            androidx.compose.ui.Modifier r15 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r1, r12, r15, r10, r9)
            androidx.compose.ui.Modifier r15 = androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup(r15)
            androidx.compose.ui.graphics.Shape r8 = (androidx.compose.ui.graphics.Shape) r8
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BorderKt.border(r15, r0, r8)
            r8 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r15 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r8, r15)
            int r8 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r12)
            androidx.compose.runtime.CompositionLocalMap r15 = r3.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r9 = r16.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r10 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r12, r10)
            androidx.compose.runtime.Applier r10 = r3.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto L13e
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L13e:
            r3.startReusableNode()
            boolean r10 = r3.getInserting()
            if (r10 == 0) goto L14b
            r3.createNode(r9)
            goto L14e
        L14b:
            r3.useNode()
        L14e:
            androidx.compose.runtime.Composer r9 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r4, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r15, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetCompositeKeyHash()
            boolean r12 = r9.getInserting()
            if (r12 != 0) goto L17e
            java.lang.Object r12 = r9.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r8)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r15)
            if (r12 != 0) goto L18c
        L17e:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            r9.updateRememberedValue(r12)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9.apply(r8, r10)
        L18c:
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r0, r8)
            r0 = 822309452(0x3103724c, float:1.912798E-9)
            java.lang.String r8 = "C1274@52547L29,1271@52427L283,1279@52723L219,1288@53072L28,1285@52955L272:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r8)
            boolean r0 = r21.isAfternoon()
            r10 = 1
            r8 = r0 ^ 1
            r0 = -250565484(0xfffffffff110ac94, float:-7.163916E29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r11)
            r0 = r5 & 112(0x70, float:1.57E-43)
            r9 = 32
            if (r0 == r9) goto L1bd
            r9 = r5 & 64
            if (r9 == 0) goto L1bb
            boolean r9 = r3.changedInstance(r2)
            if (r9 == 0) goto L1bb
            goto L1bd
        L1bb:
            r9 = 0
            goto L1be
        L1bd:
            r9 = r10
        L1be:
            java.lang.Object r12 = r3.rememberedValue()
            if (r9 != 0) goto L1cc
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r12 != r9) goto L1d7
        L1cc:
            androidx.compose.material3.TimePickerKt$PeriodToggleImpl$2$1$1 r9 = new androidx.compose.material3.TimePickerKt$PeriodToggleImpl$2$1$1
            r9.<init>(r2)
            r12 = r9
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            r3.updateRememberedValue(r12)
        L1d7:
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.material3.ComposableSingletons$TimePickerKt r9 = androidx.compose.material3.ComposableSingletons$TimePickerKt.INSTANCE
            kotlin.jvm.functions.Function3 r15 = r9.m1669getLambda1$material3_release()
            int r9 = r5 >> 9
            r9 = r9 & 112(0x70, float:1.57E-43)
            r9 = r9 | 24576(0x6000, float:3.4438E-41)
            int r10 = r5 << 3
            r10 = r10 & 7168(0x1c00, float:1.0045E-41)
            r18 = r9 | r10
            r1 = 0
            r9 = r24
            r17 = r10
            r4 = 1
            r10 = r12
            r12 = r11
            r11 = r22
            r19 = r12
            r12 = r15
            r13 = r3
            r14 = r18
            ToggleItem(r8, r9, r10, r11, r12, r13, r14)
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            java.lang.String r9 = "Spacer"
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r8, r9)
            r9 = 1073741824(0x40000000, float:2.0)
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.ZIndexModifierKt.zIndex(r8, r9)
            r9 = 0
            androidx.compose.ui.Modifier r10 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r8, r9, r4, r1)
            long r11 = r22.m2383getPeriodSelectorBorderColor0d7_KjU()
            r14 = 2
            r15 = 0
            r13 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r10, r11, r13, r14, r15)
            r8 = 0
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r3, r8)
            boolean r1 = r21.isAfternoon()
            r9 = -250548685(0xfffffffff110ee33, float:-7.176609E29)
            r10 = r19
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r9, r10)
            r9 = 32
            if (r0 == r9) goto L242
            r0 = r5 & 64
            if (r0 == 0) goto L240
            boolean r0 = r3.changedInstance(r2)
            if (r0 == 0) goto L240
            goto L242
        L240:
            r12 = r8
            goto L243
        L242:
            r12 = r4
        L243:
            java.lang.Object r0 = r3.rememberedValue()
            if (r12 != 0) goto L251
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r0 != r4) goto L25b
        L251:
            androidx.compose.material3.TimePickerKt$PeriodToggleImpl$2$2$1 r0 = new androidx.compose.material3.TimePickerKt$PeriodToggleImpl$2$2$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r3.updateRememberedValue(r0)
        L25b:
            r10 = r0
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.material3.ComposableSingletons$TimePickerKt r0 = androidx.compose.material3.ComposableSingletons$TimePickerKt.INSTANCE
            kotlin.jvm.functions.Function3 r12 = r0.m1670getLambda2$material3_release()
            int r0 = r5 >> 12
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r14 = r0 | r17
            r8 = r1
            r9 = r25
            r11 = r22
            r13 = r3
            ToggleItem(r8, r9, r10, r11, r12, r13, r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28d:
            androidx.compose.runtime.ScopeUpdateScope r8 = r3.endRestartGroup()
            if (r8 == 0) goto L2ac
            androidx.compose.material3.TimePickerKt$PeriodToggleImpl$3 r9 = new androidx.compose.material3.TimePickerKt$PeriodToggleImpl$3
            r0 = r9
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L2ac:
            return
    }

    public static final void TimeInput(androidx.compose.material3.TimePickerState r7, androidx.compose.ui.Modifier r8, androidx.compose.material3.TimePickerColors r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = -760850373(0xffffffffd2a6583b, float:-3.5722242E11)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(TimeInput)P(2,1)259@12999L8,261@13017L38:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L13
            r1 = r11 | 6
            goto L2c
        L13:
            r1 = r11 & 6
            if (r1 != 0) goto L2b
            r1 = r11 & 8
            if (r1 != 0) goto L20
            boolean r1 = r10.changed(r7)
            goto L24
        L20:
            boolean r1 = r10.changedInstance(r7)
        L24:
            if (r1 == 0) goto L28
            r1 = 4
            goto L29
        L28:
            r1 = 2
        L29:
            r1 = r1 | r11
            goto L2c
        L2b:
            r1 = r11
        L2c:
            r2 = r12 & 2
            if (r2 == 0) goto L33
            r1 = r1 | 48
            goto L43
        L33:
            r3 = r11 & 48
            if (r3 != 0) goto L43
            boolean r3 = r10.changed(r8)
            if (r3 == 0) goto L40
            r3 = 32
            goto L42
        L40:
            r3 = 16
        L42:
            r1 = r1 | r3
        L43:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L57
            r3 = r12 & 4
            if (r3 != 0) goto L54
            boolean r3 = r10.changed(r9)
            if (r3 == 0) goto L54
            r3 = 256(0x100, float:3.59E-43)
            goto L56
        L54:
            r3 = 128(0x80, float:1.8E-43)
        L56:
            r1 = r1 | r3
        L57:
            r3 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L6a
            boolean r3 = r10.getSkipping()
            if (r3 != 0) goto L64
            goto L6a
        L64:
            r10.skipToGroupEnd()
        L67:
            r3 = r8
            r4 = r9
            goto Lb7
        L6a:
            r10.startDefaults()
            r3 = r11 & 1
            r4 = 6
            if (r3 == 0) goto L81
            boolean r3 = r10.getDefaultsInvalid()
            if (r3 == 0) goto L79
            goto L81
        L79:
            r10.skipToGroupEnd()
            r2 = r12 & 4
            if (r2 == 0) goto L93
            goto L91
        L81:
            if (r2 == 0) goto L87
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L87:
            r2 = r12 & 4
            if (r2 == 0) goto L93
            androidx.compose.material3.TimePickerDefaults r9 = androidx.compose.material3.TimePickerDefaults.INSTANCE
            androidx.compose.material3.TimePickerColors r9 = r9.colors(r10, r4)
        L91:
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L93:
            r10.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto La2
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.TimeInput (TimePicker.kt:260)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        La2:
            int r0 = r1 >> 3
            r0 = r0 & 126(0x7e, float:1.77E-43)
            int r1 = r1 << r4
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            TimeInputImpl(r8, r9, r7, r10, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L67
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L67
        Lb7:
            androidx.compose.runtime.ScopeUpdateScope r8 = r10.endRestartGroup()
            if (r8 == 0) goto Lcb
            androidx.compose.material3.TimePickerKt$TimeInput$1 r9 = new androidx.compose.material3.TimePickerKt$TimeInput$1
            r1 = r9
            r2 = r7
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        Lcb:
            return
    }

    private static final void TimeInputImpl(androidx.compose.ui.Modifier r50, androidx.compose.material3.TimePickerColors r51, androidx.compose.material3.TimePickerState r52, androidx.compose.runtime.Composer r53, int r54) {
            r7 = r50
            r8 = r51
            r9 = r52
            r10 = r54
            r0 = -475657989(0xffffffffe3a608fb, float:-6.125613E21)
            r1 = r53
            androidx.compose.runtime.Composer r6 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(TimeInputImpl)P(1)965@41356L112,965@41304L164,969@41552L104,969@41500L156,972@41661L4502:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r10 & 6
            r5 = 2
            if (r1 != 0) goto L26
            boolean r1 = r6.changed(r7)
            if (r1 == 0) goto L23
            r1 = 4
            goto L24
        L23:
            r1 = r5
        L24:
            r1 = r1 | r10
            goto L27
        L26:
            r1 = r10
        L27:
            r2 = r10 & 48
            if (r2 != 0) goto L37
            boolean r2 = r6.changed(r8)
            if (r2 == 0) goto L34
            r2 = 32
            goto L36
        L34:
            r2 = 16
        L36:
            r1 = r1 | r2
        L37:
            r2 = r10 & 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L51
            r2 = r10 & 512(0x200, float:7.17E-43)
            if (r2 != 0) goto L46
            boolean r2 = r6.changed(r9)
            goto L4a
        L46:
            boolean r2 = r6.changedInstance(r9)
        L4a:
            if (r2 == 0) goto L4e
            r2 = r3
            goto L50
        L4e:
            r2 = 128(0x80, float:1.8E-43)
        L50:
            r1 = r1 | r2
        L51:
            r4 = r1
            r1 = r4 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L65
            boolean r1 = r6.getSkipping()
            if (r1 != 0) goto L5f
            goto L65
        L5f:
            r6.skipToGroupEnd()
            r13 = r6
            goto L36c
        L65:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L71
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.TimeInputImpl (TimePicker.kt:963)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r1, r2)
        L71:
            r2 = 0
            java.lang.Object[] r11 = new java.lang.Object[r2]
            androidx.compose.ui.text.input.TextFieldValue$Companion r0 = androidx.compose.ui.text.input.TextFieldValue.Companion
            androidx.compose.runtime.saveable.Saver r12 = r0.getSaver()
            r0 = 339122986(0x14369b2a, float:9.2192525E-27)
            java.lang.String r1 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r0, r1)
            r0 = r4 & 896(0x380, float:1.256E-42)
            r15 = 1
            if (r0 == r3) goto L94
            r13 = r4 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L92
            boolean r13 = r6.changedInstance(r9)
            if (r13 == 0) goto L92
            goto L94
        L92:
            r13 = r2
            goto L95
        L94:
            r13 = r15
        L95:
            java.lang.Object r14 = r6.rememberedValue()
            if (r13 != 0) goto La3
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r14 != r13) goto Lae
        La3:
            androidx.compose.material3.TimePickerKt$TimeInputImpl$hourValue$2$1 r13 = new androidx.compose.material3.TimePickerKt$TimeInputImpl$hourValue$2$1
            r13.<init>(r9)
            r14 = r13
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            r6.updateRememberedValue(r14)
        Lae:
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r16 = 0
            r17 = 4
            r13 = 0
            r15 = r6
            androidx.compose.runtime.MutableState r15 = androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable(r11, r12, r13, r14, r15, r16, r17)
            java.lang.Object[] r11 = new java.lang.Object[r2]
            androidx.compose.ui.text.input.TextFieldValue$Companion r12 = androidx.compose.ui.text.input.TextFieldValue.Companion
            androidx.compose.runtime.saveable.Saver r12 = r12.getSaver()
            r13 = 339129250(0x1436b3a2, float:9.224078E-27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r13, r1)
            if (r0 == r3) goto Lda
            r0 = r4 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto Ld8
            boolean r0 = r6.changedInstance(r9)
            if (r0 == 0) goto Ld8
            goto Lda
        Ld8:
            r0 = r2
            goto Ldb
        Lda:
            r0 = 1
        Ldb:
            java.lang.Object r1 = r6.rememberedValue()
            if (r0 != 0) goto Le9
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto Lf4
        Le9:
            androidx.compose.material3.TimePickerKt$TimeInputImpl$minuteValue$2$1 r0 = new androidx.compose.material3.TimePickerKt$TimeInputImpl$minuteValue$2$1
            r0.<init>(r9)
            r1 = r0
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r6.updateRememberedValue(r1)
        Lf4:
            r14 = r1
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r16 = 0
            r17 = 4
            r13 = 0
            r3 = r15
            r15 = r6
            androidx.compose.runtime.MutableState r11 = androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable(r11, r12, r13, r14, r15, r16, r17)
            float r12 = androidx.compose.material3.TimePickerKt.TimeInputBottomPadding
            r13 = 7
            r14 = 0
            r1 = 0
            r15 = 0
            r16 = 0
            r0 = r50
            r2 = r15
            r15 = r3
            r3 = r16
            r16 = r4
            r4 = r12
            r12 = r5
            r5 = r13
            r13 = r6
            r6 = r14
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getTop()
            r2 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r3 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r3)
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r2 = r2.getStart()
            r3 = 48
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r2, r1, r13, r3)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r4)
            r5 = 0
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r5)
            androidx.compose.runtime.CompositionLocalMap r14 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r17 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r2 = r17.getConstructor()
            r3 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r5 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r5)
            androidx.compose.runtime.Applier r3 = r13.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L166
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L166:
            r13.startReusableNode()
            boolean r3 = r13.getInserting()
            if (r3 == 0) goto L173
            r13.createNode(r2)
            goto L176
        L173:
            r13.useNode()
        L176:
            androidx.compose.runtime.Composer r2 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r1, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r2.getInserting()
            if (r3 != 0) goto L1a6
            java.lang.Object r3 = r2.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r6)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r14)
            if (r3 != 0) goto L1b4
        L1a6:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r2.updateRememberedValue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r2.apply(r3, r1)
        L1b4:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r0, r1)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r1 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
            r0 = -1328966913(0xffffffffb0c992ff, float:-1.4666454E-9)
            java.lang.String r1 = "C977@41861L5,986@42225L3553,982@42004L3774:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            androidx.compose.material3.tokens.TimeInputTokens r0 = androidx.compose.material3.tokens.TimeInputTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r0 = r0.getTimeFieldLabelTextFont()
            r1 = 6
            androidx.compose.ui.text.TextStyle r18 = androidx.compose.material3.TypographyKt.getValue(r0, r13, r1)
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r38 = r0.m6188getCentere0LSkKk()
            r0 = 1
            long r19 = r8.m2396timeSelectorContentColorvNxB06k$material3_release(r0)
            r48 = 16744446(0xff7ffe, float:2.3463966E-38)
            r49 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r39 = 0
            r40 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            androidx.compose.ui.text.TextStyle r2 = androidx.compose.ui.text.TextStyle.m5797copyp1EtxEg$default(r18, r19, r21, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r35, r36, r37, r38, r39, r40, r42, r43, r44, r45, r46, r47, r48, r49)
            androidx.compose.runtime.ProvidedValue[] r3 = new androidx.compose.runtime.ProvidedValue[r12]
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.material3.TextKt.getLocalTextStyle()
            androidx.compose.runtime.ProvidedValue r2 = r6.provides(r2)
            r6 = 0
            r3[r6] = r2
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r6 = androidx.compose.ui.unit.LayoutDirection.Ltr
            androidx.compose.runtime.ProvidedValue r2 = r2.provides(r6)
            r3[r0] = r2
            androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1 r2 = new androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1
            r2.<init>(r15, r9, r8, r11)
            r6 = 54
            r11 = 1306700887(0x4de2ac57, float:4.7536816E8)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r0, r2, r13, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r6 = 48
            r2 = r2 | r6
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r3, r0, r13, r2)
            r0 = 511443242(0x1e7c012a, float:1.334101E-20)
            r13.startReplaceGroup(r0)
            java.lang.String r0 = "1073@45823L324"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r0)
            boolean r0 = r52.is24hour()
            if (r0 != 0) goto L34e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            r18 = r0
            androidx.compose.ui.Modifier r18 = (androidx.compose.ui.Modifier) r18
            float r19 = androidx.compose.material3.TimePickerKt.PeriodToggleMargin
            r23 = 14
            r24 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r18, r19, r20, r21, r22, r23, r24)
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r3)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            r3 = 0
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r2, r3)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r6, r4)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r3)
            androidx.compose.runtime.CompositionLocalMap r4 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r6.getConstructor()
            r11 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r11, r5)
            androidx.compose.runtime.Applier r5 = r13.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L2b0
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L2b0:
            r13.startReusableNode()
            boolean r5 = r13.getInserting()
            if (r5 == 0) goto L2bd
            r13.createNode(r6)
            goto L2c0
        L2bd:
            r13.useNode()
        L2c0:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L2f0
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L2fe
        L2f0:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r2)
        L2fe:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r2)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -415465671(0xffffffffe73c7f39, float:-8.9015174E23)
            java.lang.String r2 = "C1074@45891L242:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r2)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.material3.tokens.TimeInputTokens r2 = androidx.compose.material3.tokens.TimeInputTokens.INSTANCE
            float r2 = r2.m3214getPeriodSelectorContainerWidthD9Ej5fM()
            androidx.compose.material3.tokens.TimeInputTokens r3 = androidx.compose.material3.tokens.TimeInputTokens.INSTANCE
            float r3 = r3.m3213getPeriodSelectorContainerHeightD9Ej5fM()
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m728sizeVpY3zN4(r0, r2, r3)
            int r2 = r16 >> 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            int r2 = r16 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            VerticalPeriodToggle(r0, r9, r8, r13, r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
        L34e:
            r13.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L36c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L36c:
            androidx.compose.runtime.ScopeUpdateScope r0 = r13.endRestartGroup()
            if (r0 == 0) goto L37c
            androidx.compose.material3.TimePickerKt$TimeInputImpl$2 r1 = new androidx.compose.material3.TimePickerKt$TimeInputImpl$2
            r1.<init>(r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0.updateScope(r1)
        L37c:
            return
    }

    private static final void TimeInputImpl$lambda$10(androidx.compose.runtime.MutableState<androidx.compose.ui.text.input.TextFieldValue> r0, androidx.compose.ui.text.input.TextFieldValue r1) {
            r0.setValue(r1)
            return
    }

    private static final androidx.compose.ui.text.input.TextFieldValue TimeInputImpl$lambda$6(androidx.compose.runtime.MutableState<androidx.compose.ui.text.input.TextFieldValue> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.input.TextFieldValue r0 = (androidx.compose.ui.text.input.TextFieldValue) r0
            return r0
    }

    private static final void TimeInputImpl$lambda$7(androidx.compose.runtime.MutableState<androidx.compose.ui.text.input.TextFieldValue> r0, androidx.compose.ui.text.input.TextFieldValue r1) {
            r0.setValue(r1)
            return
    }

    private static final androidx.compose.ui.text.input.TextFieldValue TimeInputImpl$lambda$9(androidx.compose.runtime.MutableState<androidx.compose.ui.text.input.TextFieldValue> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.input.TextFieldValue r0 = (androidx.compose.ui.text.input.TextFieldValue) r0
            return r0
    }

    /* renamed from: TimePicker-mT9BvqQ  reason: not valid java name */
    public static final void m2400TimePickermT9BvqQ(androidx.compose.material3.TimePickerState r8, androidx.compose.ui.Modifier r9, androidx.compose.material3.TimePickerColors r10, int r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = -619286452(0xffffffffdb16704c, float:-4.234472E16)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(TimePicker)P(3,2!,1:c#material3.TimePickerLayoutType)218@11441L8,219@11509L12,221@11558L35,222@11616L48:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            r2 = 4
            if (r1 == 0) goto L14
            r1 = r13 | 6
            goto L2d
        L14:
            r1 = r13 & 6
            if (r1 != 0) goto L2c
            r1 = r13 & 8
            if (r1 != 0) goto L21
            boolean r1 = r12.changed(r8)
            goto L25
        L21:
            boolean r1 = r12.changedInstance(r8)
        L25:
            if (r1 == 0) goto L29
            r1 = r2
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r13
            goto L2d
        L2c:
            r1 = r13
        L2d:
            r3 = r14 & 2
            if (r3 == 0) goto L34
            r1 = r1 | 48
            goto L44
        L34:
            r4 = r13 & 48
            if (r4 != 0) goto L44
            boolean r4 = r12.changed(r9)
            if (r4 == 0) goto L41
            r4 = 32
            goto L43
        L41:
            r4 = 16
        L43:
            r1 = r1 | r4
        L44:
            r4 = r13 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L58
            r4 = r14 & 4
            if (r4 != 0) goto L55
            boolean r4 = r12.changed(r10)
            if (r4 == 0) goto L55
            r4 = 256(0x100, float:3.59E-43)
            goto L57
        L55:
            r4 = 128(0x80, float:1.8E-43)
        L57:
            r1 = r1 | r4
        L58:
            r4 = r13 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L6c
            r4 = r14 & 8
            if (r4 != 0) goto L69
            boolean r4 = r12.changed(r11)
            if (r4 == 0) goto L69
            r4 = 2048(0x800, float:2.87E-42)
            goto L6b
        L69:
            r4 = 1024(0x400, float:1.435E-42)
        L6b:
            r1 = r1 | r4
        L6c:
            r4 = r1 & 1171(0x493, float:1.641E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r4 != r5) goto L81
            boolean r4 = r12.getSkipping()
            if (r4 != 0) goto L79
            goto L81
        L79:
            r12.skipToGroupEnd()
        L7c:
            r3 = r9
            r4 = r10
            r5 = r11
            goto L158
        L81:
            r12.startDefaults()
            r4 = r13 & 1
            if (r4 == 0) goto L9d
            boolean r4 = r12.getDefaultsInvalid()
            if (r4 == 0) goto L8f
            goto L9d
        L8f:
            r12.skipToGroupEnd()
            r3 = r14 & 4
            if (r3 == 0) goto L98
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L98:
            r3 = r14 & 8
            if (r3 == 0) goto Lbc
            goto Lba
        L9d:
            if (r3 == 0) goto La3
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
        La3:
            r3 = r14 & 4
            r4 = 6
            if (r3 == 0) goto Lb0
            androidx.compose.material3.TimePickerDefaults r10 = androidx.compose.material3.TimePickerDefaults.INSTANCE
            androidx.compose.material3.TimePickerColors r10 = r10.colors(r12, r4)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        Lb0:
            r3 = r14 & 8
            if (r3 == 0) goto Lbc
            androidx.compose.material3.TimePickerDefaults r11 = androidx.compose.material3.TimePickerDefaults.INSTANCE
            int r11 = r11.m2398layoutTypesDNSZnc(r12, r4)
        Lba:
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lbc:
            r12.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lcb
            r3 = -1
            java.lang.String r4 = "androidx.compose.material3.TimePicker (TimePicker.kt:220)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        Lcb:
            r0 = 3
            r3 = 0
            androidx.compose.runtime.State r0 = androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt.rememberAccessibilityServiceState(r3, r3, r12, r3, r0)
            r4 = -2089091954(0xffffffff837afc8e, float:-7.3758315E-37)
            java.lang.String r5 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r4, r5)
            r4 = r1 & 14
            r5 = 1
            if (r4 == r2) goto Le8
            r2 = r1 & 8
            if (r2 == 0) goto Le9
            boolean r2 = r12.changed(r8)
            if (r2 == 0) goto Le9
        Le8:
            r3 = r5
        Le9:
            java.lang.Object r2 = r12.rememberedValue()
            if (r3 != 0) goto Lf7
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto Lff
        Lf7:
            androidx.compose.material3.AnalogTimePickerState r2 = new androidx.compose.material3.AnalogTimePickerState
            r2.<init>(r8)
            r12.updateRememberedValue(r2)
        Lff:
            androidx.compose.material3.AnalogTimePickerState r2 = (androidx.compose.material3.AnalogTimePickerState) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.material3.TimePickerLayoutType$Companion r3 = androidx.compose.material3.TimePickerLayoutType.Companion
            int r3 = r3.m2423getVerticalQJTpgSE()
            boolean r3 = androidx.compose.material3.TimePickerLayoutType.m2418equalsimpl0(r11, r3)
            if (r3 == 0) goto L12f
            r3 = -337235422(0xffffffffebe63222, float:-5.5657937E26)
            r12.startReplaceGroup(r3)
            java.lang.String r3 = "224@11728L178"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r3)
            boolean r0 = TimePicker_mT9BvqQ$lambda$0(r0)
            r4 = r0 ^ 1
            r6 = r1 & 1008(0x3f0, float:1.413E-42)
            r7 = 0
            r1 = r2
            r2 = r9
            r3 = r10
            r5 = r12
            VerticalTimePicker(r1, r2, r3, r4, r5, r6, r7)
            r12.endReplaceGroup()
            goto L14d
        L12f:
            r3 = -337036960(0xffffffffebe93960, float:-5.6390132E26)
            r12.startReplaceGroup(r3)
            java.lang.String r3 = "231@11928L180"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r3)
            boolean r0 = TimePicker_mT9BvqQ$lambda$0(r0)
            r4 = r0 ^ 1
            r6 = r1 & 1008(0x3f0, float:1.413E-42)
            r7 = 0
            r1 = r2
            r2 = r9
            r3 = r10
            r5 = r12
            HorizontalTimePicker(r1, r2, r3, r4, r5, r6, r7)
            r12.endReplaceGroup()
        L14d:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L7c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L7c
        L158:
            androidx.compose.runtime.ScopeUpdateScope r9 = r12.endRestartGroup()
            if (r9 == 0) goto L16c
            androidx.compose.material3.TimePickerKt$TimePicker$1 r10 = new androidx.compose.material3.TimePickerKt$TimePicker$1
            r1 = r10
            r2 = r8
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L16c:
            return
    }

    public static final androidx.compose.material3.TimePickerState TimePickerState(int r1, int r2, boolean r3) {
            androidx.compose.material3.TimePickerStateImpl r0 = new androidx.compose.material3.TimePickerStateImpl
            r0.<init>(r1, r2, r3)
            androidx.compose.material3.TimePickerState r0 = (androidx.compose.material3.TimePickerState) r0
            return r0
    }

    /* renamed from: TimePickerTextField-1vLObsk  reason: not valid java name */
    private static final void m2401TimePickerTextField1vLObsk(androidx.compose.ui.Modifier r119, androidx.compose.ui.text.input.TextFieldValue r120, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r121, androidx.compose.material3.TimePickerState r122, int r123, androidx.compose.foundation.text.KeyboardOptions r124, androidx.compose.foundation.text.KeyboardActions r125, androidx.compose.material3.TimePickerColors r126, androidx.compose.runtime.Composer r127, int r128, int r129) {
            r1 = r119
            r0 = r120
            r15 = r122
            r9 = r123
            r14 = r126
            r13 = r128
            r12 = r129
            r2 = 1299172990(0x4d6fce7e, float:2.5145546E8)
            r3 = r127
            androidx.compose.runtime.Composer r11 = r3.startRestartGroup(r2)
            java.lang.String r3 = "C(TimePickerTextField)P(3,7,4,6,5:c#material3.TimePickerSelectionMode,2,1)1762@68219L39,1763@68284L29,1765@68374L243,1771@68670L3410,1857@72118L103,1857@72086L135:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r3)
            r3 = r12 & 1
            r110 = 2
            if (r3 == 0) goto L25
            r3 = r13 | 6
            goto L36
        L25:
            r3 = r13 & 6
            if (r3 != 0) goto L35
            boolean r3 = r11.changed(r1)
            if (r3 == 0) goto L31
            r3 = 4
            goto L33
        L31:
            r3 = r110
        L33:
            r3 = r3 | r13
            goto L36
        L35:
            r3 = r13
        L36:
            r4 = r12 & 2
            if (r4 == 0) goto L3d
            r3 = r3 | 48
            goto L4d
        L3d:
            r4 = r13 & 48
            if (r4 != 0) goto L4d
            boolean r4 = r11.changed(r0)
            if (r4 == 0) goto L4a
            r4 = 32
            goto L4c
        L4a:
            r4 = 16
        L4c:
            r3 = r3 | r4
        L4d:
            r4 = r12 & 4
            if (r4 == 0) goto L56
            r3 = r3 | 384(0x180, float:5.38E-43)
            r8 = r121
            goto L68
        L56:
            r4 = r13 & 384(0x180, float:5.38E-43)
            r8 = r121
            if (r4 != 0) goto L68
            boolean r4 = r11.changedInstance(r8)
            if (r4 == 0) goto L65
            r4 = 256(0x100, float:3.59E-43)
            goto L67
        L65:
            r4 = 128(0x80, float:1.8E-43)
        L67:
            r3 = r3 | r4
        L68:
            r4 = r12 & 8
            if (r4 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L88
        L6f:
            r4 = r13 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L88
            r4 = r13 & 4096(0x1000, float:5.74E-42)
            if (r4 != 0) goto L7c
            boolean r4 = r11.changed(r15)
            goto L80
        L7c:
            boolean r4 = r11.changedInstance(r15)
        L80:
            if (r4 == 0) goto L85
            r4 = 2048(0x800, float:2.87E-42)
            goto L87
        L85:
            r4 = 1024(0x400, float:1.435E-42)
        L87:
            r3 = r3 | r4
        L88:
            r4 = r12 & 16
            if (r4 == 0) goto L8f
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9f
        L8f:
            r4 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L9f
            boolean r4 = r11.changed(r9)
            if (r4 == 0) goto L9c
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L9e
        L9c:
            r4 = 8192(0x2000, float:1.148E-41)
        L9e:
            r3 = r3 | r4
        L9f:
            r4 = r12 & 32
            r5 = 196608(0x30000, float:2.75506E-40)
            if (r4 == 0) goto La7
            r3 = r3 | r5
            goto Lba
        La7:
            r5 = r5 & r13
            if (r5 != 0) goto Lba
            r5 = r124
            boolean r16 = r11.changed(r5)
            if (r16 == 0) goto Lb5
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb7
        Lb5:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb7:
            r3 = r3 | r16
            goto Lbc
        Lba:
            r5 = r124
        Lbc:
            r16 = r12 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc7
            r3 = r3 | r17
            r6 = r125
            goto Lda
        Lc7:
            r17 = r13 & r17
            r6 = r125
            if (r17 != 0) goto Lda
            boolean r17 = r11.changed(r6)
            if (r17 == 0) goto Ld6
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld8
        Ld6:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld8:
            r3 = r3 | r17
        Lda:
            r7 = r12 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r7 == 0) goto Le3
            r3 = r3 | r17
            goto Lf3
        Le3:
            r7 = r13 & r17
            if (r7 != 0) goto Lf3
            boolean r7 = r11.changed(r14)
            if (r7 == 0) goto Lf0
            r7 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf2
        Lf0:
            r7 = 4194304(0x400000, float:5.877472E-39)
        Lf2:
            r3 = r3 | r7
        Lf3:
            r7 = r3
            r3 = 4793491(0x492493, float:6.717112E-39)
            r3 = r3 & r7
            r10 = 4793490(0x492492, float:6.71711E-39)
            if (r3 != r10) goto L10e
            boolean r3 = r11.getSkipping()
            if (r3 != 0) goto L104
            goto L10e
        L104:
            r11.skipToGroupEnd()
            r7 = r6
            r1 = r9
            r2 = r11
            r6 = r5
            r5 = r15
            goto L659
        L10e:
            if (r4 == 0) goto L119
            androidx.compose.foundation.text.KeyboardOptions$Companion r3 = androidx.compose.foundation.text.KeyboardOptions.Companion
            androidx.compose.foundation.text.KeyboardOptions r3 = r3.getDefault()
            r111 = r3
            goto L11b
        L119:
            r111 = r5
        L11b:
            if (r16 == 0) goto L126
            androidx.compose.foundation.text.KeyboardActions$Companion r3 = androidx.compose.foundation.text.KeyboardActions.Companion
            androidx.compose.foundation.text.KeyboardActions r3 = r3.getDefault()
            r112 = r3
            goto L128
        L126:
            r112 = r6
        L128:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L134
            r3 = -1
            java.lang.String r4 = "androidx.compose.material3.TimePickerTextField (TimePicker.kt:1761)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r7, r3, r4)
        L134:
            r2 = 882970966(0x34a11156, float:3.00012E-7)
            java.lang.String r10 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r10)
            java.lang.Object r2 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L14f
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r11.updateRememberedValue(r2)
        L14f:
            r6 = r2
            androidx.compose.foundation.interaction.MutableInteractionSource r6 = (androidx.compose.foundation.interaction.MutableInteractionSource) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r2 = 882973036(0x34a1196c, float:3.0007084E-7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r10)
            java.lang.Object r2 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L16f
            androidx.compose.ui.focus.FocusRequester r2 = new androidx.compose.ui.focus.FocusRequester
            r2.<init>()
            r11.updateRememberedValue(r2)
        L16f:
            r5 = r2
            androidx.compose.ui.focus.FocusRequester r5 = (androidx.compose.ui.focus.FocusRequester) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.material3.OutlinedTextFieldDefaults r16 = androidx.compose.material3.OutlinedTextFieldDefaults.INSTANCE
            r4 = 1
            long r25 = r14.m2395timeSelectorContainerColorvNxB06k$material3_release(r4)
            long r27 = r14.m2395timeSelectorContainerColorvNxB06k$material3_release(r4)
            long r17 = r14.m2396timeSelectorContentColorvNxB06k$material3_release(r4)
            r108 = 2147483598(0x7fffffce, float:NaN)
            r109 = 4095(0xfff, float:5.738E-42)
            r19 = 0
            r21 = 0
            r23 = 0
            r29 = 0
            r31 = 0
            r33 = 0
            r35 = 0
            r37 = 0
            r38 = 0
            r40 = 0
            r42 = 0
            r44 = 0
            r46 = 0
            r48 = 0
            r50 = 0
            r52 = 0
            r54 = 0
            r56 = 0
            r58 = 0
            r60 = 0
            r62 = 0
            r64 = 0
            r66 = 0
            r68 = 0
            r70 = 0
            r72 = 0
            r74 = 0
            r76 = 0
            r78 = 0
            r80 = 0
            r82 = 0
            r84 = 0
            r86 = 0
            r88 = 0
            r90 = 0
            r92 = 0
            r94 = 0
            r96 = 0
            r98 = 0
            r100 = 0
            r103 = 0
            r104 = 0
            r105 = 0
            r106 = 0
            r107 = 3072(0xc00, float:4.305E-42)
            r102 = r11
            androidx.compose.material3.TextFieldColors r3 = r16.m2023colors0hiis_0(r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r74, r76, r78, r80, r82, r84, r86, r88, r90, r92, r94, r96, r98, r100, r102, r103, r104, r105, r106, r107, r108, r109)
            int r2 = r122.mo1438getSelectionyecRtBI()
            boolean r2 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r9, r2)
            r4 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            r125 = r3
            java.lang.String r3 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r4, r3)
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r3 = r3.getTop()
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r4 = r4.getStart()
            r14 = 0
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r3, r4, r11, r14)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r16 = r5
            java.lang.String r5 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r4, r5)
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r14)
            androidx.compose.runtime.CompositionLocalMap r5 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r17 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r1 = r17.getConstructor()
            r17 = r6
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r8 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r8)
            androidx.compose.runtime.Applier r6 = r11.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L23d
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L23d:
            r11.startReusableNode()
            boolean r6 = r11.getInserting()
            if (r6 == 0) goto L24a
            r11.createNode(r1)
            goto L24d
        L24a:
            r11.useNode()
        L24d:
            androidx.compose.runtime.Composer r1 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r3, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r5, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r5 = r1.getInserting()
            if (r5 != 0) goto L27d
            java.lang.Object r5 = r1.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 != 0) goto L28b
        L27d:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r1.updateRememberedValue(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.apply(r4, r3)
        L28b:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r14, r3)
            r1 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            java.lang.String r3 = "C87@4365L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r3)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            r1 = -2071429233(0xffffffff84887f8f, float:-3.209059E-36)
            java.lang.String r3 = "C1788@69244L240,1796@69494L2047,1845@71677L244,1852@71988L5,1853@72059L5,1842@71551L523:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r3)
            r1 = 2011386807(0x77e353b7, float:9.221479E33)
            r11.startReplaceGroup(r1)
            java.lang.String r1 = "1773@68737L450"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = 6
            if (r2 != 0) goto L309
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.material3.tokens.TimeInputTokens r4 = androidx.compose.material3.tokens.TimeInputTokens.INSTANCE
            float r4 = r4.m3217getTimeFieldContainerWidthD9Ej5fM()
            androidx.compose.material3.tokens.TimeInputTokens r5 = androidx.compose.material3.tokens.TimeInputTokens.INSTANCE
            float r5 = r5.m3216getTimeFieldContainerHeightD9Ej5fM()
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.m728sizeVpY3zN4(r3, r4, r5)
            androidx.compose.material3.TimePickerSelectionMode$Companion r4 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r4 = r4.m2431getHouryecRtBI()
            boolean r4 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r9, r4)
            if (r4 == 0) goto L2db
            int r4 = getHourForDisplay(r122)
            goto L2df
        L2db:
            int r4 = r122.getMinute()
        L2df:
            int r5 = r7 >> 3
            r6 = r5 & 896(0x380, float:1.256E-42)
            r6 = r6 | r1
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r5 = r5 | r6
            int r6 = r7 >> 9
            r8 = 57344(0xe000, float:8.0356E-41)
            r6 = r6 & r8
            r8 = r5 | r6
            r14 = r2
            r2 = r3
            r6 = r125
            r3 = r4
            r5 = 1
            r4 = r122
            r12 = r5
            r13 = r16
            r5 = r123
            r114 = r6
            r113 = r17
            r6 = r126
            r115 = r7
            r7 = r11
            m2402TimeSelectorSAnMeKU(r2, r3, r4, r5, r6, r7, r8)
            goto L313
        L309:
            r114 = r125
            r14 = r2
            r115 = r7
            r13 = r16
            r113 = r17
            r12 = 1
        L313:
            r11.endReplaceGroup()
            androidx.compose.material3.TimePickerSelectionMode$Companion r2 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r2 = r2.m2432getMinuteyecRtBI()
            boolean r2 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r9, r2)
            if (r2 == 0) goto L32b
            androidx.compose.material3.internal.Strings$Companion r2 = androidx.compose.material3.internal.Strings.Companion
            int r2 = androidx.compose.material3.R.string.m3c_time_picker_minute_text_field
            int r2 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r2)
            goto L333
        L32b:
            androidx.compose.material3.internal.Strings$Companion r2 = androidx.compose.material3.internal.Strings.Companion
            int r2 = androidx.compose.material3.R.string.m3c_time_picker_hour_text_field
            int r2 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r2)
        L333:
            r3 = 0
            java.lang.String r2 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r2, r11, r3)
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            androidx.compose.ui.Modifier r4 = visible(r4, r14)
            r5 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r6 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r5, r6)
            androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r5 = r5.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r5 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r5, r3)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r7 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r7)
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r3)
            androidx.compose.runtime.CompositionLocalMap r3 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r7.getConstructor()
            r8 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r14 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r8, r14)
            androidx.compose.runtime.Applier r8 = r11.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto L37f
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L37f:
            r11.startReusableNode()
            boolean r8 = r11.getInserting()
            if (r8 == 0) goto L38c
            r11.createNode(r7)
            goto L38f
        L38c:
            r11.useNode()
        L38f:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r5, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r3, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r5 = r7.getInserting()
            if (r5 != 0) goto L3bf
            java.lang.Object r5 = r7.rememberedValue()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r8)
            if (r5 != 0) goto L3cd
        L3bf:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            r7.updateRememberedValue(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            r7.apply(r5, r3)
        L3cd:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r4, r3)
            r3 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r4 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r4)
            androidx.compose.foundation.layout.BoxScopeInstance r3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r3 = (androidx.compose.foundation.layout.BoxScope) r3
            r3 = -1024044049(0xffffffffc2f653ef, float:-123.16393)
            java.lang.String r4 = "C1803@69837L48,1807@70087L7,1814@70388L11,1815@70456L11,1819@70616L915,1797@69540L1991:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r4)
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(r3, r13)
            androidx.compose.material3.tokens.TimeInputTokens r4 = androidx.compose.material3.tokens.TimeInputTokens.INSTANCE
            float r4 = r4.m3217getTimeFieldContainerWidthD9Ej5fM()
            androidx.compose.material3.tokens.TimeInputTokens r5 = androidx.compose.material3.tokens.TimeInputTokens.INSTANCE
            float r5 = r5.m3216getTimeFieldContainerHeightD9Ej5fM()
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.m728sizeVpY3zN4(r3, r4, r5)
            r4 = -1002857443(0xffffffffc4399c1d, float:-742.4393)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r4, r10)
            boolean r4 = r11.changed(r2)
            java.lang.Object r5 = r11.rememberedValue()
            if (r4 != 0) goto L41a
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L425
        L41a:
            androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1 r4 = new androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
            r4.<init>(r2)
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r11.updateRememberedValue(r5)
        L425:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r8 = 0
            r2 = 0
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r3, r2, r5, r12, r8)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.material3.TextKt.getLocalTextStyle()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r5 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r5)
            java.lang.Object r2 = r11.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r7 = r2
            androidx.compose.ui.text.TextStyle r7 = (androidx.compose.ui.text.TextStyle) r7
            androidx.compose.ui.graphics.Brush$Companion r19 = androidx.compose.ui.graphics.Brush.Companion
            kotlin.Pair[] r2 = new kotlin.Pair[r1]
            r3 = 0
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r5.m3875getTransparent0d7_KjU()
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r5)
            r14 = 0
            r2[r14] = r3
            r3 = 1036831949(0x3dcccccd, float:0.1)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r5.m3875getTransparent0d7_KjU()
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r5)
            r2[r12] = r3
            r3 = 1036831949(0x3dcccccd, float:0.1)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r11, r1)
            long r5 = r5.m1590getPrimary0d7_KjU()
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r5)
            r2[r110] = r3
            r3 = 1063675494(0x3f666666, float:0.9)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r11, r1)
            long r5 = r5.m1590getPrimary0d7_KjU()
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r5)
            r5 = 3
            r2[r5] = r3
            r3 = 1063675494(0x3f666666, float:0.9)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r5.m3875getTransparent0d7_KjU()
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r5)
            r5 = 4
            r2[r5] = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r5.m3875getTransparent0d7_KjU()
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r5)
            r5 = 5
            r2[r5] = r3
            r24 = 14
            r25 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r20 = r2
            androidx.compose.ui.graphics.Brush r16 = androidx.compose.ui.graphics.Brush.Companion.m3798verticalGradient8A3gB4$default(r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2 r2 = new androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
            r3 = r113
            r5 = r114
            r2.<init>(r0, r3, r5)
            r5 = 54
            r6 = 825138052(0x312e9b84, float:2.5408733E-9)
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r12, r2, r11, r5)
            r17 = r2
            kotlin.jvm.functions.Function3 r17 = (kotlin.jvm.functions.Function3) r17
            r2 = r115
            int r5 = r2 >> 3
            r6 = r5 & 14
            r18 = 100666368(0x6000c00, float:2.408294E-35)
            r6 = r6 | r18
            r5 = r5 & 112(0x70, float:1.57E-43)
            r5 = r5 | r6
            int r6 = r2 << 3
            r18 = 3670016(0x380000, float:5.142788E-39)
            r18 = r6 & r18
            r5 = r5 | r18
            r18 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r6 & r18
            r19 = r5 | r6
            r20 = 199680(0x30c00, float:2.79811E-40)
            r21 = 7696(0x1e10, float:1.0784E-41)
            r5 = 1
            r6 = 0
            r18 = 1
            r116 = r10
            r10 = r18
            r18 = 0
            r124 = r11
            r11 = r18
            r1 = r12
            r12 = r18
            r18 = 0
            r117 = r13
            r13 = r18
            r14 = r18
            r118 = r2
            r2 = r120
            r18 = r3
            r3 = r121
            r8 = r111
            r9 = r112
            r15 = r18
            r18 = r124
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r124)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r124)
            r124.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r124)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r124)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r124)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r3 = 0
            float r4 = androidx.compose.material3.TimePickerKt.SupportLabelTop
            r15 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.OffsetKt.m642offsetVpY3zN4$default(r2, r3, r4, r1, r15)
            androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2 r3 = androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(r2, r3)
            androidx.compose.material3.TimePickerSelectionMode$Companion r2 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r2 = r2.m2431getHouryecRtBI()
            r14 = r123
            boolean r2 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r14, r2)
            if (r2 == 0) goto L58f
            androidx.compose.material3.internal.Strings$Companion r2 = androidx.compose.material3.internal.Strings.Companion
            int r2 = androidx.compose.material3.R.string.m3c_time_picker_hour
            int r2 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r2)
            goto L597
        L58f:
            androidx.compose.material3.internal.Strings$Companion r2 = androidx.compose.material3.internal.Strings.Companion
            int r2 = androidx.compose.material3.R.string.m3c_time_picker_minute
            int r2 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r2)
        L597:
            r12 = r124
            r13 = 0
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r2, r12, r13)
            androidx.compose.material3.tokens.TimeInputTokens r2 = androidx.compose.material3.tokens.TimeInputTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getTimeFieldSupportingTextColor()
            r7 = 6
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r12, r7)
            androidx.compose.material3.tokens.TimeInputTokens r2 = androidx.compose.material3.tokens.TimeInputTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r2 = r2.getTimeFieldSupportingTextFont()
            androidx.compose.ui.text.TextStyle r23 = androidx.compose.material3.TypographyKt.getValue(r2, r12, r7)
            r26 = 0
            r27 = 65528(0xfff8, float:9.1824E-41)
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r16 = 0
            r2 = r12
            r1 = r13
            r12 = r16
            r16 = 0
            r1 = r14
            r14 = r16
            r15 = r16
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r25 = 0
            r24 = r2
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            int r3 = r122.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode r3 = androidx.compose.material3.TimePickerSelectionMode.m2424boximpl(r3)
            r4 = 883095798(0x34a2f8f6, float:3.0355994E-7)
            r5 = r116
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r5)
            r4 = r118
            r5 = r4 & 7168(0x1c00, float:1.0045E-41)
            r6 = 2048(0x800, float:2.87E-42)
            if (r5 == r6) goto L618
            r5 = r4 & 4096(0x1000, float:5.74E-42)
            if (r5 == 0) goto L614
            r5 = r122
            boolean r6 = r2.changedInstance(r5)
            if (r6 == 0) goto L616
            goto L61a
        L614:
            r5 = r122
        L616:
            r6 = 0
            goto L61b
        L618:
            r5 = r122
        L61a:
            r6 = 1
        L61b:
            r7 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r7
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r4 != r7) goto L625
            r4 = 1
            goto L626
        L625:
            r4 = 0
        L626:
            r4 = r4 | r6
            java.lang.Object r6 = r2.rememberedValue()
            if (r4 != 0) goto L635
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r6 != r4) goto L643
        L635:
            androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1 r4 = new androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1
            r6 = r117
            r7 = 0
            r4.<init>(r5, r1, r6, r7)
            r6 = r4
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r2.updateRememberedValue(r6)
        L643:
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r4 = 0
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r3, r6, r2, r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L655
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L655:
            r6 = r111
            r7 = r112
        L659:
            androidx.compose.runtime.ScopeUpdateScope r11 = r2.endRestartGroup()
            if (r11 == 0) goto L67a
            androidx.compose.material3.TimePickerKt$TimePickerTextField$3 r12 = new androidx.compose.material3.TimePickerKt$TimePickerTextField$3
            r0 = r12
            r1 = r119
            r2 = r120
            r3 = r121
            r4 = r122
            r5 = r123
            r8 = r126
            r9 = r128
            r10 = r129
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L67a:
            return
    }

    private static final boolean TimePicker_mT9BvqQ$lambda$0(androidx.compose.runtime.State<java.lang.Boolean> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    /* renamed from: TimeSelector-SAnMeKU  reason: not valid java name */
    private static final void m2402TimeSelectorSAnMeKU(androidx.compose.ui.Modifier r31, int r32, androidx.compose.material3.TimePickerState r33, int r34, androidx.compose.material3.TimePickerColors r35, androidx.compose.runtime.Composer r36, int r37) {
            r1 = r31
            r8 = r33
            r9 = r34
            r10 = r35
            r11 = r37
            r0 = -1148055889(0xffffffffbb920eaf, float:-0.004457317)
            r2 = r36
            androidx.compose.runtime.Composer r14 = r2.startRestartGroup(r0)
            java.lang.String r2 = "C(TimeSelector)P(1,4,3,2:c#material3.TimePickerSelectionMode)1351@54864L214,1363@55302L124,1373@55637L5,1367@55446L117,1375@55682L497,1361@55218L961:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r2)
            r2 = r11 & 6
            if (r2 != 0) goto L27
            boolean r2 = r14.changed(r1)
            if (r2 == 0) goto L24
            r2 = 4
            goto L25
        L24:
            r2 = 2
        L25:
            r2 = r2 | r11
            goto L28
        L27:
            r2 = r11
        L28:
            r3 = r11 & 48
            r12 = r32
            if (r3 != 0) goto L3a
            boolean r3 = r14.changed(r12)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r2 = r2 | r3
        L3a:
            r3 = r11 & 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r3 != 0) goto L54
            r3 = r11 & 512(0x200, float:7.17E-43)
            if (r3 != 0) goto L49
            boolean r3 = r14.changed(r8)
            goto L4d
        L49:
            boolean r3 = r14.changedInstance(r8)
        L4d:
            if (r3 == 0) goto L51
            r3 = r4
            goto L53
        L51:
            r3 = 128(0x80, float:1.8E-43)
        L53:
            r2 = r2 | r3
        L54:
            r3 = r11 & 3072(0xc00, float:4.305E-42)
            r5 = 2048(0x800, float:2.87E-42)
            if (r3 != 0) goto L65
            boolean r3 = r14.changed(r9)
            if (r3 == 0) goto L62
            r3 = r5
            goto L64
        L62:
            r3 = 1024(0x400, float:1.435E-42)
        L64:
            r2 = r2 | r3
        L65:
            r3 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L75
            boolean r3 = r14.changed(r10)
            if (r3 == 0) goto L72
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L74
        L72:
            r3 = 8192(0x2000, float:1.148E-41)
        L74:
            r2 = r2 | r3
        L75:
            r3 = r2 & 9363(0x2493, float:1.312E-41)
            r6 = 9362(0x2492, float:1.3119E-41)
            if (r3 != r6) goto L88
            boolean r3 = r14.getSkipping()
            if (r3 != 0) goto L82
            goto L88
        L82:
            r14.skipToGroupEnd()
            r0 = r14
            goto L180
        L88:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L94
            r3 = -1
            java.lang.String r6 = "androidx.compose.material3.TimeSelector (TimePicker.kt:1348)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r3, r6)
        L94:
            int r0 = r33.mo1438getSelectionyecRtBI()
            boolean r0 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r0, r9)
            androidx.compose.material3.TimePickerSelectionMode$Companion r3 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r3 = r3.m2431getHouryecRtBI()
            boolean r3 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r9, r3)
            if (r3 == 0) goto Lb1
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_time_picker_hour_selection
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            goto Lb9
        Lb1:
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_time_picker_minute_selection
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
        Lb9:
            r6 = 0
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r3, r14, r6)
            long r17 = r10.m2395timeSelectorContainerColorvNxB06k$material3_release(r0)
            long r15 = r10.m2396timeSelectorContentColorvNxB06k$material3_release(r0)
            r7 = 1840519339(0x6db418ab, float:6.9671404E27)
            java.lang.String r13 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r7, r13)
            boolean r7 = r14.changed(r3)
            java.lang.Object r6 = r14.rememberedValue()
            if (r7 != 0) goto Le0
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r6 != r7) goto Lea
        Le0:
            androidx.compose.material3.TimePickerKt$TimeSelector$1$1 r6 = new androidx.compose.material3.TimePickerKt$TimeSelector$1$1
            r6.<init>(r3)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r14.updateRememberedValue(r6)
        Lea:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r7 = 1
            androidx.compose.ui.Modifier r26 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r1, r7, r6)
            androidx.compose.material3.tokens.TimePickerTokens r3 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r3 = r3.getTimeSelectorContainerShape()
            r6 = 6
            androidx.compose.ui.graphics.Shape r30 = androidx.compose.material3.ShapesKt.getValue(r3, r14, r6)
            r3 = 1840523940(0x6db42aa4, float:6.9698564E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r13)
            r3 = r2 & 7168(0x1c00, float:1.0045E-41)
            if (r3 != r5) goto L10b
            r3 = r7
            goto L10c
        L10b:
            r3 = 0
        L10c:
            r5 = r2 & 896(0x380, float:1.256E-42)
            if (r5 == r4) goto L11d
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L11b
            boolean r2 = r14.changedInstance(r8)
            if (r2 == 0) goto L11b
            goto L11d
        L11b:
            r6 = 0
            goto L11e
        L11d:
            r6 = r7
        L11e:
            r2 = r3 | r6
            java.lang.Object r3 = r14.rememberedValue()
            if (r2 != 0) goto L12e
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L139
        L12e:
            androidx.compose.material3.TimePickerKt$TimeSelector$2$1 r2 = new androidx.compose.material3.TimePickerKt$TimeSelector$2$1
            r2.<init>(r9, r8)
            r3 = r2
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r14.updateRememberedValue(r3)
        L139:
            r13 = r3
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.material3.TimePickerKt$TimeSelector$3 r6 = new androidx.compose.material3.TimePickerKt$TimeSelector$3
            r2 = r6
            r3 = r34
            r4 = r33
            r5 = r32
            r1 = r6
            r8 = r7
            r6 = r15
            r2.<init>(r3, r4, r5, r6)
            r2 = 54
            r3 = -1477282471(0xffffffffa7f27559, float:-6.729572E-15)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r8, r1, r14, r2)
            r25 = r1
            kotlin.jvm.functions.Function2 r25 = (kotlin.jvm.functions.Function2) r25
            r28 = 48
            r29 = 1992(0x7c8, float:2.791E-42)
            r15 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r27 = 0
            r12 = r0
            r0 = r14
            r14 = r26
            r16 = r30
            r26 = r0
            androidx.compose.material3.SurfaceKt.m2224Surfaced85dljk(r12, r13, r14, r15, r16, r17, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L180
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L180:
            androidx.compose.runtime.ScopeUpdateScope r7 = r0.endRestartGroup()
            if (r7 == 0) goto L19d
            androidx.compose.material3.TimePickerKt$TimeSelector$4 r8 = new androidx.compose.material3.TimePickerKt$TimeSelector$4
            r0 = r8
            r1 = r31
            r2 = r32
            r3 = r33
            r4 = r34
            r5 = r35
            r6 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L19d:
            return
    }

    private static final void ToggleItem(boolean r23, androidx.compose.ui.graphics.Shape r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.material3.TimePickerColors r26, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.Composer r28, int r29) {
            r1 = r23
            r4 = r26
            r6 = r29
            r0 = -1937408098(0xffffffff8c857f9e, float:-2.0568701E-31)
            r2 = r28
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(ToggleItem)P(!1,4,3)1310@53677L22,1316@53868L124,1308@53569L429:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r6 & 6
            if (r3 != 0) goto L23
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L20
            r3 = 4
            goto L21
        L20:
            r3 = 2
        L21:
            r3 = r3 | r6
            goto L24
        L23:
            r3 = r6
        L24:
            r7 = r6 & 48
            r14 = r24
            if (r7 != 0) goto L36
            boolean r7 = r2.changed(r14)
            if (r7 == 0) goto L33
            r7 = 32
            goto L35
        L33:
            r7 = 16
        L35:
            r3 = r3 | r7
        L36:
            r7 = r6 & 384(0x180, float:5.38E-43)
            r15 = r25
            if (r7 != 0) goto L48
            boolean r7 = r2.changedInstance(r15)
            if (r7 == 0) goto L45
            r7 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r7 = 128(0x80, float:1.8E-43)
        L47:
            r3 = r3 | r7
        L48:
            r7 = r6 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L58
            boolean r7 = r2.changed(r4)
            if (r7 == 0) goto L55
            r7 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r7 = 1024(0x400, float:1.435E-42)
        L57:
            r3 = r3 | r7
        L58:
            r7 = r6 & 24576(0x6000, float:3.4438E-41)
            r12 = r27
            if (r7 != 0) goto L6a
            boolean r7 = r2.changedInstance(r12)
            if (r7 == 0) goto L67
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L69
        L67:
            r7 = 8192(0x2000, float:1.148E-41)
        L69:
            r3 = r3 | r7
        L6a:
            r7 = r3 & 9363(0x2493, float:1.312E-41)
            r8 = 9362(0x2492, float:1.3119E-41)
            if (r7 != r8) goto L7c
            boolean r7 = r2.getSkipping()
            if (r7 != 0) goto L77
            goto L7c
        L77:
            r2.skipToGroupEnd()
            goto L125
        L7c:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L88
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.ToggleItem (TimePicker.kt:1304)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r7, r8)
        L88:
            long r10 = r4.m2394periodSelectorContentColorvNxB06k$material3_release(r1)
            long r8 = r4.m2393periodSelectorContainerColorvNxB06k$material3_release(r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r7 = 0
            if (r1 == 0) goto L99
            r13 = r7
            goto L9b
        L99:
            r13 = 1065353216(0x3f800000, float:1.0)
        L9b:
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ZIndexModifierKt.zIndex(r0, r13)
            r13 = 1
            r5 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r0, r7, r13, r5)
            r7 = -857429536(0xffffffffcce4a9e0, float:-1.1988557E8)
            java.lang.String r5 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r7, r5)
            r5 = r3 & 14
            r7 = 4
            if (r5 != r7) goto Lb4
            r5 = r13
            goto Lb5
        Lb4:
            r5 = 0
        Lb5:
            java.lang.Object r7 = r2.rememberedValue()
            if (r5 != 0) goto Lc3
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r7 != r5) goto Lce
        Lc3:
            androidx.compose.material3.TimePickerKt$ToggleItem$1$1 r5 = new androidx.compose.material3.TimePickerKt$ToggleItem$1$1
            r5.<init>(r1)
            r7 = r5
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r2.updateRememberedValue(r7)
        Lce:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r1 = 0
            r5 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r0, r1, r7, r13, r5)
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.foundation.layout.PaddingValues r1 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r1)
            androidx.compose.material3.ButtonDefaults r7 = androidx.compose.material3.ButtonDefaults.INSTANCE
            r17 = 24576(0x6000, float:3.4438E-41)
            r18 = 12
            r19 = 0
            r21 = 0
            r12 = r19
            r14 = r21
            r16 = r2
            androidx.compose.material3.ButtonColors r11 = r7.m1499textButtonColorsro_MJ88(r8, r10, r12, r14, r16, r17, r18)
            int r5 = r3 >> 6
            r5 = r5 & 14
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r5 = r5 | r7
            int r7 = r3 << 6
            r7 = r7 & 7168(0x1c00, float:1.0045E-41)
            r5 = r5 | r7
            int r3 = r3 << 15
            r7 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r3 & r7
            r18 = r5 | r3
            r19 = 356(0x164, float:4.99E-43)
            r9 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r7 = r25
            r8 = r0
            r10 = r24
            r14 = r1
            r16 = r27
            r17 = r2
            androidx.compose.material3.ButtonKt.TextButton(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L125
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L125:
            androidx.compose.runtime.ScopeUpdateScope r7 = r2.endRestartGroup()
            if (r7 == 0) goto L142
            androidx.compose.material3.TimePickerKt$ToggleItem$2 r8 = new androidx.compose.material3.TimePickerKt$ToggleItem$2
            r0 = r8
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L142:
            return
    }

    private static final void VerticalClockDisplay(androidx.compose.material3.TimePickerState r23, androidx.compose.material3.TimePickerColors r24, androidx.compose.runtime.Composer r25, int r26) {
            r0 = r23
            r1 = r24
            r2 = r26
            r3 = 2054675515(0x7a77dc3b, float:3.2174103E35)
            r4 = r25
            androidx.compose.runtime.Composer r4 = r4.startRestartGroup(r3)
            java.lang.String r5 = "C(VerticalClockDisplay)P(1)1107@46965L585:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r5)
            r5 = r2 & 6
            if (r5 != 0) goto L2c
            r5 = r2 & 8
            if (r5 != 0) goto L21
            boolean r5 = r4.changed(r0)
            goto L25
        L21:
            boolean r5 = r4.changedInstance(r0)
        L25:
            if (r5 == 0) goto L29
            r5 = 4
            goto L2a
        L29:
            r5 = 2
        L2a:
            r5 = r5 | r2
            goto L2d
        L2c:
            r5 = r2
        L2d:
            r6 = r2 & 48
            if (r6 != 0) goto L3d
            boolean r6 = r4.changed(r1)
            if (r6 == 0) goto L3a
            r6 = 32
            goto L3c
        L3a:
            r6 = 16
        L3c:
            r5 = r5 | r6
        L3d:
            r6 = r5 & 19
            r7 = 18
            if (r6 != r7) goto L4f
            boolean r6 = r4.getSkipping()
            if (r6 != 0) goto L4a
            goto L4f
        L4a:
            r4.skipToGroupEnd()
            goto L22f
        L4f:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L5b
            r6 = -1
            java.lang.String r7 = "androidx.compose.material3.VerticalClockDisplay (TimePicker.kt:1106)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r6, r7)
        L5b:
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r3 = r3.getCenter()
            androidx.compose.foundation.layout.Arrangement$Horizontal r3 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r3
            r6 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r7 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r6, r7)
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r7 = r7.getTop()
            r8 = 6
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r3, r7, r4, r8)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r9 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r7, r9)
            r10 = 0
            int r11 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r4, r10)
            androidx.compose.runtime.CompositionLocalMap r12 = r4.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r4, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r13.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r15 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r14, r15)
            androidx.compose.runtime.Applier r8 = r4.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto La8
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        La8:
            r4.startReusableNode()
            boolean r8 = r4.getInserting()
            if (r8 == 0) goto Lb5
            r4.createNode(r13)
            goto Lb8
        Lb5:
            r4.useNode()
        Lb8:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r3, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r12, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r12 = r8.getInserting()
            if (r12 != 0) goto Le8
            java.lang.Object r12 = r8.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 != 0) goto Lf6
        Le8:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            r8.updateRememberedValue(r12)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r8.apply(r11, r3)
        Lf6:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r6, r3)
            r3 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r6 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r6)
            androidx.compose.foundation.layout.RowScopeInstance r3 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r3 = (androidx.compose.foundation.layout.RowScope) r3
            r3 = -519240274(0xffffffffe10d05ae, float:-1.6258751E20)
            java.lang.String r6 = "C1108@47023L34:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r6)
            r3 = r5 & 126(0x7e, float:1.77E-43)
            ClockDisplayNumbers(r0, r1, r4, r3)
            r3 = -709485014(0xffffffffd5b61e2a, float:-2.5030084E13)
            r4.startReplaceGroup(r3)
            java.lang.String r3 = "1110@47101L433"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r3)
            boolean r3 = r23.is24hour()
            if (r3 != 0) goto L211
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            r16 = r3
            androidx.compose.ui.Modifier r16 = (androidx.compose.ui.Modifier) r16
            float r17 = androidx.compose.material3.TimePickerKt.PeriodToggleMargin
            r21 = 14
            r22 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r16, r17, r18, r19, r20, r21, r22)
            r6 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r8 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r6, r8)
            androidx.compose.ui.Alignment$Companion r6 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r6 = r6.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r6 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r6, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r7, r9)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r4, r10)
            androidx.compose.runtime.CompositionLocalMap r8 = r4.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r4, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r9 = r9.getConstructor()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r14, r15)
            androidx.compose.runtime.Applier r10 = r4.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto L174
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L174:
            r4.startReusableNode()
            boolean r10 = r4.getInserting()
            if (r10 == 0) goto L181
            r4.createNode(r9)
            goto L184
        L181:
            r4.useNode()
        L184:
            androidx.compose.runtime.Composer r9 = androidx.compose.runtime.Updater.m3333constructorimpl(r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r6, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r8, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetCompositeKeyHash()
            boolean r8 = r9.getInserting()
            if (r8 != 0) goto L1b4
            java.lang.Object r8 = r9.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r8 != 0) goto L1c2
        L1b4:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r9.updateRememberedValue(r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9.apply(r7, r6)
        L1c2:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r3, r6)
            r3 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r6 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r6)
            androidx.compose.foundation.layout.BoxScopeInstance r3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r3 = (androidx.compose.foundation.layout.BoxScope) r3
            r3 = 204292100(0xc2d4004, float:1.3346699E-31)
            java.lang.String r6 = "C1111@47180L340:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r6)
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.material3.tokens.TimePickerTokens r6 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            float r6 = r6.m3228getPeriodSelectorVerticalContainerWidthD9Ej5fM()
            androidx.compose.material3.tokens.TimePickerTokens r7 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            float r7 = r7.m3227getPeriodSelectorVerticalContainerHeightD9Ej5fM()
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.m728sizeVpY3zN4(r3, r6, r7)
            int r5 = r5 << 3
            r6 = r5 & 112(0x70, float:1.57E-43)
            r7 = 6
            r6 = r6 | r7
            r5 = r5 & 896(0x380, float:1.256E-42)
            r5 = r5 | r6
            VerticalPeriodToggle(r3, r0, r1, r4, r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r4.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
        L211:
            r4.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r4.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L22f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L22f:
            androidx.compose.runtime.ScopeUpdateScope r3 = r4.endRestartGroup()
            if (r3 == 0) goto L23f
            androidx.compose.material3.TimePickerKt$VerticalClockDisplay$2 r4 = new androidx.compose.material3.TimePickerKt$VerticalClockDisplay$2
            r4.<init>(r0, r1, r2)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r3.updateScope(r4)
        L23f:
            return
    }

    private static final void VerticalPeriodToggle(androidx.compose.ui.Modifier r9, androidx.compose.material3.TimePickerState r10, androidx.compose.material3.TimePickerColors r11, androidx.compose.runtime.Composer r12, int r13) {
            r0 = -1898918107(0xffffffff8ed0cf25, float:-5.147543E-30)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(VerticalPeriodToggle)P(1,2)1206@50268L1021,1234@51336L5,1236@51367L207:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r13 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r12.changed(r9)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r13
            goto L1c
        L1b:
            r1 = r13
        L1c:
            r2 = r13 & 48
            if (r2 != 0) goto L35
            r2 = r13 & 64
            if (r2 != 0) goto L29
            boolean r2 = r12.changed(r10)
            goto L2d
        L29:
            boolean r2 = r12.changedInstance(r10)
        L2d:
            if (r2 == 0) goto L32
            r2 = 32
            goto L34
        L32:
            r2 = 16
        L34:
            r1 = r1 | r2
        L35:
            r2 = r13 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L45
            boolean r2 = r12.changed(r11)
            if (r2 == 0) goto L42
            r2 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r2 = 128(0x80, float:1.8E-43)
        L44:
            r1 = r1 | r2
        L45:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L56
            boolean r2 = r12.getSkipping()
            if (r2 != 0) goto L52
            goto L56
        L52:
            r12.skipToGroupEnd()
            goto Lbe
        L56:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L62
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.VerticalPeriodToggle (TimePicker.kt:1205)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L62:
            r0 = 1491514731(0x58e6b56b, float:2.0293349E15)
            java.lang.String r2 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            java.lang.Object r0 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L7d
            androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1 r0 = androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
            r12.updateRememberedValue(r0)
        L7d:
            r4 = r0
            androidx.compose.ui.layout.MeasurePolicy r4 = (androidx.compose.ui.layout.MeasurePolicy) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.material3.tokens.TimePickerTokens r0 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r0 = r0.getPeriodSelectorContainerShape()
            r2 = 6
            androidx.compose.ui.graphics.Shape r0 = androidx.compose.material3.ShapesKt.getValue(r0, r12, r2)
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            androidx.compose.foundation.shape.CornerBasedShape r0 = (androidx.compose.foundation.shape.CornerBasedShape) r0
            androidx.compose.foundation.shape.CornerBasedShape r2 = androidx.compose.material3.ShapesKt.top(r0)
            r5 = r2
            androidx.compose.ui.graphics.Shape r5 = (androidx.compose.ui.graphics.Shape) r5
            androidx.compose.foundation.shape.CornerBasedShape r0 = androidx.compose.material3.ShapesKt.bottom(r0)
            r6 = r0
            androidx.compose.ui.graphics.Shape r6 = (androidx.compose.ui.graphics.Shape) r6
            r0 = r1 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r2 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            r1 = r1 & 896(0x380, float:1.256E-42)
            r8 = r0 | r1
            r1 = r9
            r2 = r10
            r3 = r11
            r7 = r12
            PeriodToggleImpl(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lbe
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbe:
            androidx.compose.runtime.ScopeUpdateScope r12 = r12.endRestartGroup()
            if (r12 == 0) goto Lce
            androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$1 r0 = new androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$1
            r0.<init>(r9, r10, r11, r13)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r12.updateScope(r0)
        Lce:
            return
    }

    public static final void VerticalTimePicker(androidx.compose.material3.AnalogTimePickerState r9, androidx.compose.ui.Modifier r10, androidx.compose.material3.TimePickerColors r11, boolean r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r0 = 1249591487(0x4a7b40bf, float:4116527.8)
            androidx.compose.runtime.Composer r13 = r13.startRestartGroup(r0)
            java.lang.String r1 = "C(VerticalTimePicker)P(3,2,1)927@40188L8,930@40238L379:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            r1 = r15 & 1
            if (r1 == 0) goto L13
            r1 = r14 | 6
            goto L23
        L13:
            r1 = r14 & 6
            if (r1 != 0) goto L22
            boolean r1 = r13.changedInstance(r9)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r14
            goto L23
        L22:
            r1 = r14
        L23:
            r2 = r15 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r3 = r14 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r13.changed(r10)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r1 = r1 | r3
        L3a:
            r3 = r14 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L4e
            r3 = r15 & 4
            if (r3 != 0) goto L4b
            boolean r3 = r13.changed(r11)
            if (r3 == 0) goto L4b
            r3 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r3 = 128(0x80, float:1.8E-43)
        L4d:
            r1 = r1 | r3
        L4e:
            r3 = r15 & 8
            if (r3 == 0) goto L55
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L65
        L55:
            r3 = r14 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L65
            boolean r3 = r13.changed(r12)
            if (r3 == 0) goto L62
            r3 = 2048(0x800, float:2.87E-42)
            goto L64
        L62:
            r3 = 1024(0x400, float:1.435E-42)
        L64:
            r1 = r1 | r3
        L65:
            r3 = r1 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r3 != r4) goto L79
            boolean r3 = r13.getSkipping()
            if (r3 != 0) goto L72
            goto L79
        L72:
            r13.skipToGroupEnd()
        L75:
            r3 = r10
            r4 = r11
            goto L1b8
        L79:
            r13.startDefaults()
            r3 = r14 & 1
            r4 = 6
            if (r3 == 0) goto L90
            boolean r3 = r13.getDefaultsInvalid()
            if (r3 == 0) goto L88
            goto L90
        L88:
            r13.skipToGroupEnd()
            r2 = r15 & 4
            if (r2 == 0) goto La2
            goto La0
        L90:
            if (r2 == 0) goto L96
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
        L96:
            r2 = r15 & 4
            if (r2 == 0) goto La2
            androidx.compose.material3.TimePickerDefaults r11 = androidx.compose.material3.TimePickerDefaults.INSTANCE
            androidx.compose.material3.TimePickerColors r11 = r11.colors(r13, r4)
        La0:
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        La2:
            r13.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lb1
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:929)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        Lb1:
            androidx.compose.material3.TimePickerKt$VerticalTimePicker$1 r0 = androidx.compose.material3.TimePickerKt$VerticalTimePicker$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2 = 0
            r3 = 0
            r5 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r10, r3, r0, r5, r2)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r2 = r2.getCenterHorizontally()
            r5 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r6 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r5, r6)
            androidx.compose.foundation.layout.Arrangement r5 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r5 = r5.getTop()
            r6 = 48
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r5, r2, r13, r6)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r6 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r5, r6)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r3)
            androidx.compose.runtime.CompositionLocalMap r5 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r6.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r8 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r7, r8)
            androidx.compose.runtime.Applier r7 = r13.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto L103
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L103:
            r13.startReusableNode()
            boolean r7 = r13.getInserting()
            if (r7 == 0) goto L110
            r13.createNode(r6)
            goto L113
        L110:
            r13.useNode()
        L113:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r2, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r5, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r5 = r6.getInserting()
            if (r5 != 0) goto L143
            java.lang.Object r5 = r6.rememberedValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)
            if (r5 != 0) goto L151
        L143:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            r6.updateRememberedValue(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r6.apply(r3, r2)
        L151:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r0, r2)
            r0 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            java.lang.String r2 = "C87@4365L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r2)
            androidx.compose.foundation.layout.ColumnScopeInstance r0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r0 = (androidx.compose.foundation.layout.ColumnScope) r0
            r0 = 1628603633(0x611284f1, float:1.6892525E20)
            java.lang.String r2 = "C934@40388L35,935@40432L60,936@40501L44,937@40554L57:TimePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r2)
            r0 = r9
            androidx.compose.material3.TimePickerState r0 = (androidx.compose.material3.TimePickerState) r0
            r2 = r1 & 14
            int r1 = r1 >> 3
            r3 = r1 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            VerticalClockDisplay(r0, r11, r13, r2)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            float r3 = androidx.compose.material3.TimePickerKt.ClockDisplayBottomMargin
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r3)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r13, r4)
            r0 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            ClockFace(r9, r11, r12, r13, r0)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            float r1 = androidx.compose.material3.TimePickerKt.ClockFaceBottomMargin
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r1)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r13, r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L75
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L75
        L1b8:
            androidx.compose.runtime.ScopeUpdateScope r10 = r13.endRestartGroup()
            if (r10 == 0) goto L1cd
            androidx.compose.material3.TimePickerKt$VerticalTimePicker$3 r11 = new androidx.compose.material3.TimePickerKt$VerticalTimePicker$3
            r1 = r11
            r2 = r9
            r5 = r12
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L1cd:
            return
    }

    /* renamed from: access$CircularLayout-uFdPcIQ  reason: not valid java name */
    public static final /* synthetic */ void m2403access$CircularLayoutuFdPcIQ(androidx.compose.ui.Modifier r0, float r1, kotlin.jvm.functions.Function2 r2, androidx.compose.runtime.Composer r3, int r4, int r5) {
            m2399CircularLayoutuFdPcIQ(r0, r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ void access$ClockDisplayNumbers(androidx.compose.material3.TimePickerState r0, androidx.compose.material3.TimePickerColors r1, androidx.compose.runtime.Composer r2, int r3) {
            ClockDisplayNumbers(r0, r1, r2, r3)
            return
    }

    public static final /* synthetic */ void access$ClockText(androidx.compose.ui.Modifier r0, androidx.compose.material3.AnalogTimePickerState r1, int r2, boolean r3, androidx.compose.runtime.Composer r4, int r5) {
            ClockText(r0, r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ long access$ClockText$lambda$29(androidx.compose.runtime.MutableState r2) {
            long r0 = ClockText$lambda$29(r2)
            return r0
    }

    public static final /* synthetic */ void access$ClockText$lambda$30(androidx.compose.runtime.MutableState r0, long r1) {
            ClockText$lambda$30(r0, r1)
            return
    }

    public static final /* synthetic */ long access$ClockText$lambda$32(androidx.compose.runtime.MutableState r2) {
            long r0 = ClockText$lambda$32(r2)
            return r0
    }

    public static final /* synthetic */ void access$ClockText$lambda$33(androidx.compose.runtime.MutableState r0, long r1) {
            ClockText$lambda$33(r0, r1)
            return
    }

    public static final /* synthetic */ void access$DisplaySeparator(androidx.compose.ui.Modifier r0, androidx.compose.runtime.Composer r1, int r2) {
            DisplaySeparator(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$HorizontalClockDisplay(androidx.compose.material3.TimePickerState r0, androidx.compose.material3.TimePickerColors r1, androidx.compose.runtime.Composer r2, int r3) {
            HorizontalClockDisplay(r0, r1, r2, r3)
            return
    }

    public static final /* synthetic */ void access$HorizontalPeriodToggle(androidx.compose.ui.Modifier r0, androidx.compose.material3.TimePickerState r1, androidx.compose.material3.TimePickerColors r2, androidx.compose.runtime.Composer r3, int r4) {
            HorizontalPeriodToggle(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ void access$PeriodToggleImpl(androidx.compose.ui.Modifier r0, androidx.compose.material3.TimePickerState r1, androidx.compose.material3.TimePickerColors r2, androidx.compose.ui.layout.MeasurePolicy r3, androidx.compose.ui.graphics.Shape r4, androidx.compose.ui.graphics.Shape r5, androidx.compose.runtime.Composer r6, int r7) {
            PeriodToggleImpl(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static final /* synthetic */ void access$TimeInputImpl(androidx.compose.ui.Modifier r0, androidx.compose.material3.TimePickerColors r1, androidx.compose.material3.TimePickerState r2, androidx.compose.runtime.Composer r3, int r4) {
            TimeInputImpl(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ void access$TimeInputImpl$lambda$10(androidx.compose.runtime.MutableState r0, androidx.compose.ui.text.input.TextFieldValue r1) {
            TimeInputImpl$lambda$10(r0, r1)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.input.TextFieldValue access$TimeInputImpl$lambda$6(androidx.compose.runtime.MutableState r0) {
            androidx.compose.ui.text.input.TextFieldValue r0 = TimeInputImpl$lambda$6(r0)
            return r0
    }

    public static final /* synthetic */ void access$TimeInputImpl$lambda$7(androidx.compose.runtime.MutableState r0, androidx.compose.ui.text.input.TextFieldValue r1) {
            TimeInputImpl$lambda$7(r0, r1)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.input.TextFieldValue access$TimeInputImpl$lambda$9(androidx.compose.runtime.MutableState r0) {
            androidx.compose.ui.text.input.TextFieldValue r0 = TimeInputImpl$lambda$9(r0)
            return r0
    }

    /* renamed from: access$TimePickerTextField-1vLObsk  reason: not valid java name */
    public static final /* synthetic */ void m2404access$TimePickerTextField1vLObsk(androidx.compose.ui.Modifier r0, androidx.compose.ui.text.input.TextFieldValue r1, kotlin.jvm.functions.Function1 r2, androidx.compose.material3.TimePickerState r3, int r4, androidx.compose.foundation.text.KeyboardOptions r5, androidx.compose.foundation.text.KeyboardActions r6, androidx.compose.material3.TimePickerColors r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
            m2401TimePickerTextField1vLObsk(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    /* renamed from: access$TimeSelector-SAnMeKU  reason: not valid java name */
    public static final /* synthetic */ void m2405access$TimeSelectorSAnMeKU(androidx.compose.ui.Modifier r0, int r1, androidx.compose.material3.TimePickerState r2, int r3, androidx.compose.material3.TimePickerColors r4, androidx.compose.runtime.Composer r5, int r6) {
            m2402TimeSelectorSAnMeKU(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ void access$ToggleItem(boolean r0, androidx.compose.ui.graphics.Shape r1, kotlin.jvm.functions.Function0 r2, androidx.compose.material3.TimePickerColors r3, kotlin.jvm.functions.Function3 r4, androidx.compose.runtime.Composer r5, int r6) {
            ToggleItem(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ void access$VerticalClockDisplay(androidx.compose.material3.TimePickerState r0, androidx.compose.material3.TimePickerColors r1, androidx.compose.runtime.Composer r2, int r3) {
            VerticalClockDisplay(r0, r1, r2, r3)
            return
    }

    public static final /* synthetic */ void access$VerticalPeriodToggle(androidx.compose.ui.Modifier r0, androidx.compose.material3.TimePickerState r1, androidx.compose.material3.TimePickerColors r2, androidx.compose.runtime.Composer r3, int r4) {
            VerticalPeriodToggle(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ float access$atan(float r0, float r1) {
            float r0 = atan(r0, r1)
            return r0
    }

    public static final /* synthetic */ float access$getDisplaySeparatorWidth$p() {
            float r0 = androidx.compose.material3.TimePickerKt.DisplaySeparatorWidth
            return r0
    }

    public static final /* synthetic */ androidx.collection.IntList access$getExtraHours$p() {
            androidx.collection.IntList r0 = androidx.compose.material3.TimePickerKt.ExtraHours
            return r0
    }

    public static final /* synthetic */ androidx.collection.IntList access$getHours$p() {
            androidx.collection.IntList r0 = androidx.compose.material3.TimePickerKt.Hours
            return r0
    }

    public static final /* synthetic */ float access$getInnerCircleRadius$p() {
            float r0 = androidx.compose.material3.TimePickerKt.InnerCircleRadius
            return r0
    }

    public static final /* synthetic */ float access$getMaxDistance$p() {
            float r0 = androidx.compose.material3.TimePickerKt.MaxDistance
            return r0
    }

    public static final /* synthetic */ androidx.collection.IntList access$getMinutes$p() {
            androidx.collection.IntList r0 = androidx.compose.material3.TimePickerKt.Minutes
            return r0
    }

    public static final /* synthetic */ float access$getOuterCircleSizeRadius$p() {
            float r0 = androidx.compose.material3.TimePickerKt.OuterCircleSizeRadius
            return r0
    }

    /* renamed from: access$moveSelector-d3b8Pxo  reason: not valid java name */
    public static final /* synthetic */ void m2406access$moveSelectord3b8Pxo(androidx.compose.material3.TimePickerState r0, float r1, float r2, float r3, long r4) {
            m2409moveSelectord3b8Pxo(r0, r1, r2, r3, r4)
            return
    }

    /* renamed from: access$onTap-rOwcSBo  reason: not valid java name */
    public static final /* synthetic */ java.lang.Object m2407access$onTaprOwcSBo(androidx.compose.material3.AnalogTimePickerState r0, float r1, float r2, float r3, boolean r4, long r5, kotlin.coroutines.Continuation r7) {
            java.lang.Object r0 = m2411onTaprOwcSBo(r0, r1, r2, r3, r4, r5, r7)
            return r0
    }

    /* renamed from: access$timeInputOnChange-z7XvuPQ  reason: not valid java name */
    public static final /* synthetic */ void m2408access$timeInputOnChangez7XvuPQ(int r0, androidx.compose.material3.TimePickerState r1, androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.ui.text.input.TextFieldValue r3, int r4, kotlin.jvm.functions.Function1 r5) {
            m2412timeInputOnChangez7XvuPQ(r0, r1, r2, r3, r4, r5)
            return
    }

    private static final float atan(float r2, float r3) {
            double r0 = (double) r2
            double r2 = (double) r3
            double r2 = java.lang.Math.atan2(r0, r2)
            float r2 = (float) r2
            r3 = 1070141403(0x3fc90fdb, float:1.5707964)
            float r2 = r2 - r3
            r3 = 0
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 >= 0) goto L14
            r3 = 1086918619(0x40c90fdb, float:6.2831855)
            float r2 = r2 + r3
        L14:
            return r2
    }

    private static final float dist(float r2, float r3, int r4, int r5) {
            float r4 = (float) r4
            float r4 = r4 - r2
            float r2 = (float) r5
            float r2 = r2 - r3
            double r3 = (double) r4
            double r0 = (double) r2
            double r2 = java.lang.Math.hypot(r3, r0)
            float r2 = (float) r2
            return r2
    }

    private static final androidx.compose.ui.Modifier drawSelector(androidx.compose.ui.Modifier r1, androidx.compose.material3.AnalogTimePickerState r2, androidx.compose.material3.TimePickerColors r3) {
            androidx.compose.material3.TimePickerKt$drawSelector$1 r0 = new androidx.compose.material3.TimePickerKt$drawSelector$1
            r0.<init>(r2, r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.draw.DrawModifierKt.drawWithContent(r1, r0)
            return r1
    }

    public static final int getHourForDisplay(androidx.compose.material3.TimePickerState r2) {
            boolean r0 = r2.is24hour()
            if (r0 == 0) goto Ld
            int r2 = r2.getHour()
            int r2 = r2 % 24
            goto L28
        Ld:
            int r0 = r2.getHour()
            r1 = 12
            int r0 = r0 % r1
            if (r0 != 0) goto L18
            r2 = r1
            goto L28
        L18:
            boolean r0 = r2.isAfternoon()
            if (r0 == 0) goto L24
            int r2 = r2.getHour()
            int r2 = r2 - r1
            goto L28
        L24:
            int r2 = r2.getHour()
        L28:
            return r2
    }

    public static final long getSelectorPos(androidx.compose.material3.AnalogTimePickerState r5) {
            androidx.compose.material3.tokens.TimePickerTokens r0 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            float r0 = r0.m3221getClockDialSelectorHandleContainerSizeD9Ej5fM()
            r1 = 2
            float r1 = (float) r1
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            boolean r2 = r5.is24hour()
            if (r2 == 0) goto L2c
            boolean r2 = r5.isAfternoon()
            if (r2 == 0) goto L2c
            int r2 = r5.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r3 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r3 = r3.m2431getHouryecRtBI()
            boolean r2 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r2, r3)
            if (r2 == 0) goto L2c
            float r2 = androidx.compose.material3.TimePickerKt.InnerCircleRadius
            goto L2e
        L2c:
            float r2 = androidx.compose.material3.TimePickerKt.OuterCircleSizeRadius
        L2e:
            float r2 = r2 - r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            float r2 = r2 + r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            float r2 = r5.getCurrentAngle()
            double r2 = (double) r2
            double r2 = java.lang.Math.cos(r2)
            float r2 = (float) r2
            float r2 = r2 * r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.material3.tokens.TimePickerTokens r3 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            float r3 = r3.m3219getClockDialContainerSizeD9Ej5fM()
            float r3 = r3 / r1
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            float r2 = r2 + r3
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            float r5 = r5.getCurrentAngle()
            double r3 = (double) r5
            double r3 = java.lang.Math.sin(r3)
            float r5 = (float) r3
            float r0 = r0 * r5
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.tokens.TimePickerTokens r0 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
            float r0 = r0.m3219getClockDialContainerSizeD9Ej5fM()
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r5 = r5 + r0
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            long r0 = androidx.compose.ui.unit.DpKt.m6320DpOffsetYgX7TsA(r2, r5)
            return r0
    }

    /* renamed from: moveSelector-d3b8Pxo  reason: not valid java name */
    private static final void m2409moveSelectord3b8Pxo(androidx.compose.material3.TimePickerState r2, float r3, float r4, float r5, long r6) {
            int r0 = r2.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r1 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r1 = r1.m2431getHouryecRtBI()
            boolean r0 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r0, r1)
            if (r0 == 0) goto L2c
            boolean r0 = r2.is24hour()
            if (r0 == 0) goto L2c
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r6)
            int r6 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r6)
            float r3 = dist(r3, r4, r0, r6)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L28
            r3 = 1
            goto L29
        L28:
            r3 = 0
        L29:
            r2.setAfternoon(r3)
        L2c:
            return
    }

    /* renamed from: numberContentDescription-dSwYdS4  reason: not valid java name */
    public static final java.lang.String m2410numberContentDescriptiondSwYdS4(int r3, boolean r4, int r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "C(numberContentDescription)P(2:c#material3.TimePickerSelectionMode)1924@74567L21:TimePicker.kt#uh7d8r"
            r1 = 194237364(0xb93d3b4, float:5.6940876E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.numberContentDescription (TimePicker.kt:1914)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            androidx.compose.material3.TimePickerSelectionMode$Companion r7 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r7 = r7.m2432getMinuteyecRtBI()
            boolean r3 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r3, r7)
            if (r3 == 0) goto L29
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_time_picker_minute_suffix
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            goto L3c
        L29:
            if (r4 == 0) goto L34
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_time_picker_hour_24h_suffix
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            goto L3c
        L34:
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_time_picker_hour_suffix
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
        L3c:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r5 = 0
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2656getStringqBjtwXw(r3, r4, r6, r5)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L52
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L52:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return r3
    }

    /* renamed from: onTap-rOwcSBo  reason: not valid java name */
    private static final java.lang.Object m2411onTaprOwcSBo(androidx.compose.material3.AnalogTimePickerState r14, float r15, float r16, float r17, boolean r18, long r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
            r0 = r14
            r1 = r21
            boolean r2 = r1 instanceof androidx.compose.material3.TimePickerKt$onTap$1
            if (r2 == 0) goto L17
            r2 = r1
            androidx.compose.material3.TimePickerKt$onTap$1 r2 = (androidx.compose.material3.TimePickerKt$onTap$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L17
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1c
        L17:
            androidx.compose.material3.TimePickerKt$onTap$1 r2 = new androidx.compose.material3.TimePickerKt$onTap$1
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L4c
            if (r4 == r6) goto L3f
            if (r4 != r5) goto L37
            boolean r0 = r2.Z$0
            java.lang.Object r2 = r2.L$0
            androidx.compose.material3.AnalogTimePickerState r2 = (androidx.compose.material3.AnalogTimePickerState) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lca
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            boolean r0 = r2.Z$0
            java.lang.Object r4 = r2.L$0
            androidx.compose.material3.AnalogTimePickerState r4 = (androidx.compose.material3.AnalogTimePickerState) r4
            kotlin.ResultKt.throwOnFailure(r1)
            r13 = r4
            r4 = r0
            r0 = r13
            goto La7
        L4c:
            kotlin.ResultKt.throwOnFailure(r1)
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r19)
            float r1 = (float) r1
            float r1 = r16 - r1
            int r4 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r19)
            float r4 = (float) r4
            float r4 = r15 - r4
            float r1 = atan(r1, r4)
            int r4 = r14.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r7 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r7 = r7.m2432getMinuteyecRtBI()
            boolean r4 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r4, r7)
            if (r4 == 0) goto L80
            r4 = 1037465424(0x3dd67750, float:0.10471976)
            float r1 = r1 / r4
            r7 = 1084227584(0x40a00000, float:5.0)
            float r1 = r1 / r7
            double r8 = (double) r1
            double r8 = java.lang.Math.rint(r8)
            float r1 = (float) r8
            float r1 = r1 * r7
            goto L8a
        L80:
            r4 = 1057360530(0x3f060a92, float:0.5235988)
            float r1 = r1 / r4
            double r7 = (double) r1
            double r7 = java.lang.Math.rint(r7)
            float r1 = (float) r7
        L8a:
            float r1 = r1 * r4
            r7 = r0
            androidx.compose.material3.TimePickerState r7 = (androidx.compose.material3.TimePickerState) r7
            r8 = r15
            r9 = r16
            r10 = r17
            r11 = r19
            m2409moveSelectord3b8Pxo(r7, r8, r9, r10, r11)
            r2.L$0 = r0
            r4 = r18
            r2.Z$0 = r4
            r2.label = r6
            java.lang.Object r1 = r14.rotateTo(r1, r6, r2)
            if (r1 != r3) goto La7
            return r3
        La7:
            int r1 = r0.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r6 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r6 = r6.m2431getHouryecRtBI()
            boolean r1 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r1, r6)
            if (r1 == 0) goto Lcc
            if (r4 == 0) goto Lcc
            r2.L$0 = r0
            r2.Z$0 = r4
            r2.label = r5
            r5 = 100
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r5, r2)
            if (r1 != r3) goto Lc8
            return r3
        Lc8:
            r2 = r0
            r0 = r4
        Lca:
            r4 = r0
            r0 = r2
        Lcc:
            if (r4 == 0) goto Ld7
            androidx.compose.material3.TimePickerSelectionMode$Companion r1 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r1 = r1.m2432getMinuteyecRtBI()
            r0.mo1439setSelection6_8s6DQ(r1)
        Ld7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final androidx.compose.material3.TimePickerState rememberTimePickerState(int r12, int r13, boolean r14, androidx.compose.runtime.Composer r15, int r16, int r17) {
            r7 = r15
            r0 = r16
            java.lang.String r1 = "C(rememberTimePickerState)572@28878L14,575@29014L185,575@28960L239:TimePicker.kt#uh7d8r"
            r2 = 1237715277(0x49c6094d, float:1622313.6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r1)
            r1 = r17 & 1
            r3 = 0
            if (r1 == 0) goto L12
            r1 = r3
            goto L13
        L12:
            r1 = r12
        L13:
            r4 = r17 & 2
            if (r4 == 0) goto L19
            r4 = r3
            goto L1a
        L19:
            r4 = r13
        L1a:
            r5 = 4
            r6 = r17 & 4
            if (r6 == 0) goto L24
            boolean r6 = androidx.compose.material3.TimeFormat_androidKt.is24HourFormat(r15, r3)
            goto L25
        L24:
            r6 = r14
        L25:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L31
            r8 = -1
            java.lang.String r9 = "androidx.compose.material3.rememberTimePickerState (TimePicker.kt:573)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r8, r9)
        L31:
            java.lang.Object[] r2 = new java.lang.Object[r3]
            androidx.compose.material3.TimePickerStateImpl$Companion r8 = androidx.compose.material3.TimePickerStateImpl.Companion
            androidx.compose.runtime.saveable.Saver r8 = r8.Saver()
            r9 = -1964549601(0xffffffff8ae75a1f, float:-2.227839E-32)
            java.lang.String r10 = "CC(remember):TimePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r9, r10)
            r9 = r0 & 14
            r9 = r9 ^ 6
            r10 = 1
            if (r9 <= r5) goto L4e
            boolean r9 = r15.changed(r1)
            if (r9 != 0) goto L52
        L4e:
            r9 = r0 & 6
            if (r9 != r5) goto L54
        L52:
            r5 = r10
            goto L55
        L54:
            r5 = r3
        L55:
            r9 = r0 & 112(0x70, float:1.57E-43)
            r9 = r9 ^ 48
            r11 = 32
            if (r9 <= r11) goto L63
            boolean r9 = r15.changed(r4)
            if (r9 != 0) goto L67
        L63:
            r9 = r0 & 48
            if (r9 != r11) goto L69
        L67:
            r9 = r10
            goto L6a
        L69:
            r9 = r3
        L6a:
            r5 = r5 | r9
            r9 = r0 & 896(0x380, float:1.256E-42)
            r9 = r9 ^ 384(0x180, float:5.38E-43)
            r11 = 256(0x100, float:3.59E-43)
            if (r9 <= r11) goto L79
            boolean r9 = r15.changed(r6)
            if (r9 != 0) goto L7d
        L79:
            r0 = r0 & 384(0x180, float:5.38E-43)
            if (r0 != r11) goto L7e
        L7d:
            r3 = r10
        L7e:
            r0 = r5 | r3
            java.lang.Object r3 = r15.rememberedValue()
            if (r0 != 0) goto L8e
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto L99
        L8e:
            androidx.compose.material3.TimePickerKt$rememberTimePickerState$state$1$1 r0 = new androidx.compose.material3.TimePickerKt$rememberTimePickerState$state$1$1
            r0.<init>(r1, r4, r6)
            r3 = r0
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r15.updateRememberedValue(r3)
        L99:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r5 = 0
            r6 = 4
            r4 = 0
            r0 = r2
            r1 = r8
            r2 = r4
            r4 = r15
            java.lang.Object r0 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.TimePickerStateImpl r0 = (androidx.compose.material3.TimePickerStateImpl) r0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lb4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb4:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.material3.TimePickerState r0 = (androidx.compose.material3.TimePickerState) r0
            return r0
    }

    /* renamed from: timeInputOnChange-z7XvuPQ  reason: not valid java name */
    private static final void m2412timeInputOnChangez7XvuPQ(int r8, androidx.compose.material3.TimePickerState r9, androidx.compose.ui.text.input.TextFieldValue r10, androidx.compose.ui.text.input.TextFieldValue r11, int r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r13) {
            java.lang.String r0 = r10.getText()
            java.lang.String r11 = r11.getText()
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            if (r11 == 0) goto L12
            r13.invoke(r10)
            return
        L12:
            java.lang.String r11 = r10.getText()
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            int r11 = r11.length()
            r0 = 0
            if (r11 != 0) goto L42
            androidx.compose.material3.TimePickerSelectionMode$Companion r11 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r11 = r11.m2431getHouryecRtBI()
            boolean r8 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r8, r11)
            if (r8 == 0) goto L2f
            r9.setHour(r0)
            goto L32
        L2f:
            r9.setMinute(r0)
        L32:
            r6 = 6
            r7 = 0
            java.lang.String r2 = ""
            r3 = 0
            r5 = 0
            r1 = r10
            androidx.compose.ui.text.input.TextFieldValue r8 = androidx.compose.ui.text.input.TextFieldValue.m6027copy3r_uNRQ$default(r1, r2, r3, r5, r6, r7)
            r13.invoke(r8)
            return
        L42:
            java.lang.String r11 = r10.getText()     // Catch: java.lang.Throwable -> Lb8
            int r11 = r11.length()     // Catch: java.lang.Throwable -> Lb8
            r1 = 3
            r2 = 1
            if (r11 != r1) goto L65
            long r3 = r10.m6031getSelectiond9O1mEE()     // Catch: java.lang.Throwable -> Lb8
            int r11 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)     // Catch: java.lang.Throwable -> Lb8
            if (r11 != r2) goto L65
            java.lang.String r11 = r10.getText()     // Catch: java.lang.Throwable -> Lb8
            char r11 = r11.charAt(r0)     // Catch: java.lang.Throwable -> Lb8
            int r11 = kotlin.text.CharsKt.digitToInt(r11)     // Catch: java.lang.Throwable -> Lb8
            goto L6d
        L65:
            java.lang.String r11 = r10.getText()     // Catch: java.lang.Throwable -> Lb8
            int r11 = java.lang.Integer.parseInt(r11)     // Catch: java.lang.Throwable -> Lb8
        L6d:
            if (r11 > r12) goto Lb8
            androidx.compose.material3.TimePickerSelectionMode$Companion r12 = androidx.compose.material3.TimePickerSelectionMode.Companion     // Catch: java.lang.Throwable -> Lb8
            int r12 = r12.m2431getHouryecRtBI()     // Catch: java.lang.Throwable -> Lb8
            boolean r8 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r8, r12)     // Catch: java.lang.Throwable -> Lb8
            if (r8 == 0) goto L90
            r9.setHour(r11)     // Catch: java.lang.Throwable -> Lb8
            if (r11 <= r2) goto L93
            boolean r8 = r9.is24hour()     // Catch: java.lang.Throwable -> Lb8
            if (r8 != 0) goto L93
            androidx.compose.material3.TimePickerSelectionMode$Companion r8 = androidx.compose.material3.TimePickerSelectionMode.Companion     // Catch: java.lang.Throwable -> Lb8
            int r8 = r8.m2432getMinuteyecRtBI()     // Catch: java.lang.Throwable -> Lb8
            r9.mo1439setSelection6_8s6DQ(r8)     // Catch: java.lang.Throwable -> Lb8
            goto L93
        L90:
            r9.setMinute(r11)     // Catch: java.lang.Throwable -> Lb8
        L93:
            java.lang.String r8 = r10.getText()     // Catch: java.lang.Throwable -> Lb8
            int r8 = r8.length()     // Catch: java.lang.Throwable -> Lb8
            r9 = 2
            if (r8 > r9) goto L9f
            goto Lb5
        L9f:
            java.lang.String r8 = r10.getText()     // Catch: java.lang.Throwable -> Lb8
            char r8 = r8.charAt(r0)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r1 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> Lb8
            r5 = 6
            r6 = 0
            r2 = 0
            r4 = 0
            r0 = r10
            androidx.compose.ui.text.input.TextFieldValue r10 = androidx.compose.ui.text.input.TextFieldValue.m6027copy3r_uNRQ$default(r0, r1, r2, r4, r5, r6)     // Catch: java.lang.Throwable -> Lb8
        Lb5:
            r13.invoke(r10)     // Catch: java.lang.Throwable -> Lb8
        Lb8:
            return
    }

    private static final androidx.compose.ui.Modifier visible(androidx.compose.ui.Modifier r2, boolean r3) {
            androidx.compose.material3.VisibleModifier r0 = new androidx.compose.material3.VisibleModifier
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.material3.TimePickerKt$visible$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.material3.TimePickerKt$visible$$inlined$debugInspectorInfo$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r0.<init>(r3, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }
}
