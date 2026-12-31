package androidx.compose.material3.internal;
/* compiled from: TextFieldImpl.kt */
@kotlin.Metadata(d1 = {"\u0000º\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0002\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00012\u0011\u00102\u001a\r\u0012\u0004\u0012\u00020.03¢\u0006\u0002\b42\u0006\u00105\u001a\u0002062\u0013\u00107\u001a\u000f\u0012\u0004\u0012\u00020.\u0018\u000103¢\u0006\u0002\b42\u0015\b\u0002\u00108\u001a\u000f\u0012\u0004\u0012\u00020.\u0018\u000103¢\u0006\u0002\b42\u0015\b\u0002\u00109\u001a\u000f\u0012\u0004\u0012\u00020.\u0018\u000103¢\u0006\u0002\b42\u0015\b\u0002\u0010:\u001a\u000f\u0012\u0004\u0012\u00020.\u0018\u000103¢\u0006\u0002\b42\u0015\b\u0002\u0010;\u001a\u000f\u0012\u0004\u0012\u00020.\u0018\u000103¢\u0006\u0002\b42\u0015\b\u0002\u0010<\u001a\u000f\u0012\u0004\u0012\u00020.\u0018\u000103¢\u0006\u0002\b42\u0015\b\u0002\u0010=\u001a\u000f\u0012\u0004\u0012\u00020.\u0018\u000103¢\u0006\u0002\b42\b\b\u0002\u0010>\u001a\u00020?2\b\b\u0002\u0010@\u001a\u00020?2\b\b\u0002\u0010A\u001a\u00020?2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0011\u0010H\u001a\r\u0012\u0004\u0012\u00020.03¢\u0006\u0002\b4H\u0001¢\u0006\u0002\u0010I\u001a-\u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020L2\u0011\u0010M\u001a\r\u0012\u0004\u0012\u00020.03¢\u0006\u0002\b4H\u0003ø\u0001\u0000¢\u0006\u0004\bN\u0010O\u001a5\u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020L2\u0006\u0010P\u001a\u00020Q2\u0011\u0010M\u001a\r\u0012\u0004\u0012\u00020.03¢\u0006\u0002\b4H\u0003ø\u0001\u0000¢\u0006\u0004\bR\u0010S\u001a×\u0001\u0010T\u001a\u00020.2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020L2\u0006\u0010X\u001a\u00020L2\u0006\u0010Y\u001a\u00020L2\u0006\u0010Z\u001a\u00020?2\u0099\u0001\u0010M\u001a\u0094\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020]0\\¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(`\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020L0\\¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(a\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020L0\\¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020]0\\¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(c\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020]0\\¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(d\u0012\u0004\u0012\u00020.0[¢\u0006\u0002\b4H\u0083\bø\u0001\u0000¢\u0006\u0004\be\u0010f\u001aH\u0010g\u001a\b\u0012\u0004\u0012\u00020h0\\2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?2\u0006\u0010i\u001a\u00020?2\u0006\u0010F\u001a\u00020G2\u0006\u0010j\u001a\u00020\u00032\u0006\u0010k\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0004\bl\u0010m\u001a\u0012\u0010n\u001a\u00020\u00142\b\u0010o\u001a\u0004\u0018\u00010pH\u0000\u001a\u0012\u0010q\u001a\u00020\u00142\b\u0010o\u001a\u0004\u0018\u00010pH\u0000\u001a\u001c\u0010r\u001a\u00020\b*\u00020\b2\u0006\u0010A\u001a\u00020?2\u0006\u0010s\u001a\u00020\u0001H\u0000\u001a\u001c\u0010t\u001a\u00020\b*\u00020\b2\u0006\u0010u\u001a\u00020v2\u0006\u0010w\u001a\u00020xH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\r\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u000e\u0010\u0005\"\u0016\u0010\u000f\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0010\u0010\u0005\"\u0016\u0010\u0011\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0012\u0010\u0005\"\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0018\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0019\u0010\u0005\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u001c\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u001d\u0010\u0005\"\u000e\u0010\u001e\u001a\u00020\u0014X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010 \u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b!\u0010\u0005\"\u000e\u0010\"\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010#\u001a\u00020$X\u0080\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&\"\u001a\u0010(\u001a\u0004\u0018\u00010)*\u00020*8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006y²\u0006\n\u0010z\u001a\u00020?X\u008a\u0084\u0002²\u0006\n\u0010{\u001a\u00020?X\u008a\u0084\u0002"}, d2 = {"ContainerId", "", "HorizontalIconPadding", "Landroidx/compose/ui/unit/Dp;", "getHorizontalIconPadding", "()F", "F", "IconDefaultSizeModifier", "Landroidx/compose/ui/Modifier;", "getIconDefaultSizeModifier", "()Landroidx/compose/ui/Modifier;", "LabelId", "LeadingId", "MinFocusedLabelLineHeight", "getMinFocusedLabelLineHeight", "MinSupportingTextLineHeight", "getMinSupportingTextLineHeight", "MinTextLineHeight", "getMinTextLineHeight", "PlaceholderAnimationDelayOrDuration", "", "PlaceholderAnimationDuration", "PlaceholderId", "PrefixId", "PrefixSuffixTextPadding", "getPrefixSuffixTextPadding", "SuffixId", "SupportingId", "SupportingTopPadding", "getSupportingTopPadding", "TextFieldAnimationDuration", "TextFieldId", "TextFieldPadding", "getTextFieldPadding", "TrailingId", "ZeroConstraints", "Landroidx/compose/ui/unit/Constraints;", "getZeroConstraints", "()J", "J", "layoutId", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "getLayoutId", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;", "CommonDecorationBox", "", "type", "Landroidx/compose/material3/internal/TextFieldType;", "value", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "singleLine", "", "enabled", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "colors", "Landroidx/compose/material3/TextFieldColors;", "container", "(Landroidx/compose/material3/internal/TextFieldType;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/material3/TextFieldColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Decoration", "contentColor", "Landroidx/compose/ui/graphics/Color;", "content", "Decoration-Iv8Zu3U", "(JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "Decoration-3J-VO9M", "(JLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TextFieldTransitionScope", "inputState", "Landroidx/compose/material3/internal/InputPhase;", "focusedLabelTextStyleColor", "unfocusedLabelTextStyleColor", "labelColor", "showLabel", "Lkotlin/Function5;", "Landroidx/compose/runtime/State;", "", "Lkotlin/ParameterName;", "name", "labelProgress", "labelTextStyleColor", "labelContentColor", "placeholderOpacity", "prefixSuffixOpacity", "TextFieldTransitionScope-Jy8F4Js", "(Landroidx/compose/material3/internal/InputPhase;JJJZLkotlin/jvm/functions/Function7;Landroidx/compose/runtime/Composer;I)V", "animateBorderStrokeAsState", "Landroidx/compose/foundation/BorderStroke;", "focused", "focusedBorderThickness", "unfocusedBorderThickness", "animateBorderStrokeAsState-NuRrP5Q", "(ZZZLandroidx/compose/material3/TextFieldColors;FFLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "heightOrZero", "placeable", "Landroidx/compose/ui/layout/Placeable;", "widthOrZero", "defaultErrorSemantics", "defaultErrorMessage", "textFieldBackground", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "shape", "Landroidx/compose/ui/graphics/Shape;", "material3_release", "showPlaceholder", "showPrefixSuffix"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldImplKt {
    public static final java.lang.String ContainerId = "Container";
    private static final float HorizontalIconPadding = 0.0f;
    private static final androidx.compose.ui.Modifier IconDefaultSizeModifier = null;
    public static final java.lang.String LabelId = "Label";
    public static final java.lang.String LeadingId = "Leading";
    private static final float MinFocusedLabelLineHeight = 0.0f;
    private static final float MinSupportingTextLineHeight = 0.0f;
    private static final float MinTextLineHeight = 0.0f;
    private static final int PlaceholderAnimationDelayOrDuration = 67;
    private static final int PlaceholderAnimationDuration = 83;
    public static final java.lang.String PlaceholderId = "Hint";
    public static final java.lang.String PrefixId = "Prefix";
    private static final float PrefixSuffixTextPadding = 0.0f;
    public static final java.lang.String SuffixId = "Suffix";
    public static final java.lang.String SupportingId = "Supporting";
    private static final float SupportingTopPadding = 0.0f;
    public static final int TextFieldAnimationDuration = 150;
    public static final java.lang.String TextFieldId = "TextField";
    private static final float TextFieldPadding = 0.0f;
    public static final java.lang.String TrailingId = "Trailing";
    private static final long ZeroConstraints = 0;

    /* compiled from: TextFieldImpl.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
                androidx.compose.material3.internal.TextFieldType[] r0 = androidx.compose.material3.internal.TextFieldType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                androidx.compose.material3.internal.TextFieldType r2 = androidx.compose.material3.internal.TextFieldType.Filled     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                androidx.compose.material3.internal.TextFieldType r3 = androidx.compose.material3.internal.TextFieldType.Outlined     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$0 = r0
                androidx.compose.material3.internal.InputPhase[] r0 = androidx.compose.material3.internal.InputPhase.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.material3.internal.InputPhase r3 = androidx.compose.material3.internal.InputPhase.Focused     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                androidx.compose.material3.internal.InputPhase r1 = androidx.compose.material3.internal.InputPhase.UnfocusedEmpty     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                androidx.compose.material3.internal.InputPhase r1 = androidx.compose.material3.internal.InputPhase.UnfocusedNotEmpty     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1 = r0
                return
        }
    }

    static {
            r0 = 0
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r0, r0, r0, r0)
            androidx.compose.material3.internal.TextFieldImplKt.ZeroConstraints = r0
            r0 = 16
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.internal.TextFieldImplKt.TextFieldPadding = r1
            r1 = 12
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.internal.TextFieldImplKt.HorizontalIconPadding = r1
            r1 = 4
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.internal.TextFieldImplKt.SupportingTopPadding = r1
            r1 = 2
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.internal.TextFieldImplKt.PrefixSuffixTextPadding = r1
            r1 = 24
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.internal.TextFieldImplKt.MinTextLineHeight = r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.internal.TextFieldImplKt.MinFocusedLabelLineHeight = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.internal.TextFieldImplKt.MinSupportingTextLineHeight = r0
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 48
            float r1 = (float) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m710defaultMinSizeVpY3zN4(r0, r2, r1)
            androidx.compose.material3.internal.TextFieldImplKt.IconDefaultSizeModifier = r0
            return
    }

    public static final void CommonDecorationBox(androidx.compose.material3.internal.TextFieldType r45, java.lang.String r46, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.ui.text.input.VisualTransformation r48, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r49, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r50, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r52, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r53, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r54, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r55, boolean r56, boolean r57, boolean r58, androidx.compose.foundation.interaction.InteractionSource r59, androidx.compose.foundation.layout.PaddingValues r60, androidx.compose.material3.TextFieldColors r61, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r62, androidx.compose.runtime.Composer r63, int r64, int r65, int r66) {
            r4 = r48
            r5 = r49
            r15 = r59
            r14 = r60
            r13 = r61
            r12 = r62
            r11 = r64
            r10 = r65
            r9 = r66
            r0 = 1514469103(0x5a44f6ef, float:1.386015E16)
            r1 = r63
            androidx.compose.runtime.Composer r0 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(CommonDecorationBox)P(15,16,4,17,7,9,8,14,10,12,13,11,3,6,5,2)98@4054L121,104@4251L25,114@4594L10,121@4911L7503:TextFieldImpl.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r1)
            r1 = r9 & 1
            if (r1 == 0) goto L2a
            r1 = r11 | 6
            r3 = r1
            r1 = r45
            goto L3e
        L2a:
            r1 = r11 & 6
            if (r1 != 0) goto L3b
            r1 = r45
            boolean r3 = r0.changed(r1)
            if (r3 == 0) goto L38
            r3 = 4
            goto L39
        L38:
            r3 = 2
        L39:
            r3 = r3 | r11
            goto L3e
        L3b:
            r1 = r45
            r3 = r11
        L3e:
            r6 = r9 & 2
            if (r6 == 0) goto L45
            r3 = r3 | 48
            goto L58
        L45:
            r6 = r11 & 48
            if (r6 != 0) goto L58
            r6 = r46
            boolean r8 = r0.changed(r6)
            if (r8 == 0) goto L54
            r8 = 32
            goto L56
        L54:
            r8 = 16
        L56:
            r3 = r3 | r8
            goto L5a
        L58:
            r6 = r46
        L5a:
            r8 = r9 & 4
            if (r8 == 0) goto L61
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L75
        L61:
            r8 = r11 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L75
            r8 = r47
            boolean r16 = r0.changedInstance(r8)
            if (r16 == 0) goto L70
            r16 = 256(0x100, float:3.59E-43)
            goto L72
        L70:
            r16 = 128(0x80, float:1.8E-43)
        L72:
            r3 = r3 | r16
            goto L77
        L75:
            r8 = r47
        L77:
            r16 = r9 & 8
            if (r16 == 0) goto L7e
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L8e
        L7e:
            r2 = r11 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L8e
            boolean r2 = r0.changed(r4)
            if (r2 == 0) goto L8b
            r2 = 2048(0x800, float:2.87E-42)
            goto L8d
        L8b:
            r2 = 1024(0x400, float:1.435E-42)
        L8d:
            r3 = r3 | r2
        L8e:
            r2 = r9 & 16
            if (r2 == 0) goto L95
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto La5
        L95:
            r2 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto La5
            boolean r2 = r0.changedInstance(r5)
            if (r2 == 0) goto La2
            r2 = 16384(0x4000, float:2.2959E-41)
            goto La4
        La2:
            r2 = 8192(0x2000, float:1.148E-41)
        La4:
            r3 = r3 | r2
        La5:
            r2 = r9 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r2 == 0) goto Lb0
            r3 = r3 | r17
            r7 = r50
            goto Lc3
        Lb0:
            r17 = r11 & r17
            r7 = r50
            if (r17 != 0) goto Lc3
            boolean r18 = r0.changedInstance(r7)
            if (r18 == 0) goto Lbf
            r18 = 131072(0x20000, float:1.83671E-40)
            goto Lc1
        Lbf:
            r18 = 65536(0x10000, float:9.1835E-41)
        Lc1:
            r3 = r3 | r18
        Lc3:
            r18 = r9 & 64
            r19 = 1572864(0x180000, float:2.204052E-39)
            if (r18 == 0) goto Lce
            r3 = r3 | r19
            r1 = r51
            goto Le1
        Lce:
            r19 = r11 & r19
            r1 = r51
            if (r19 != 0) goto Le1
            boolean r19 = r0.changedInstance(r1)
            if (r19 == 0) goto Ldd
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto Ldf
        Ldd:
            r19 = 524288(0x80000, float:7.34684E-40)
        Ldf:
            r3 = r3 | r19
        Le1:
            r1 = r9 & 128(0x80, float:1.8E-43)
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            if (r1 == 0) goto Lec
            r3 = r3 | r19
            r6 = r52
            goto Lff
        Lec:
            r19 = r11 & r19
            r6 = r52
            if (r19 != 0) goto Lff
            boolean r19 = r0.changedInstance(r6)
            if (r19 == 0) goto Lfb
            r19 = 8388608(0x800000, float:1.1754944E-38)
            goto Lfd
        Lfb:
            r19 = 4194304(0x400000, float:5.877472E-39)
        Lfd:
            r3 = r3 | r19
        Lff:
            r6 = r9 & 256(0x100, float:3.59E-43)
            r19 = 100663296(0x6000000, float:2.4074124E-35)
            if (r6 == 0) goto L10a
            r3 = r3 | r19
            r7 = r53
            goto L11d
        L10a:
            r19 = r11 & r19
            r7 = r53
            if (r19 != 0) goto L11d
            boolean r19 = r0.changedInstance(r7)
            if (r19 == 0) goto L119
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11b
        L119:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        L11b:
            r3 = r3 | r19
        L11d:
            r7 = r9 & 512(0x200, float:7.17E-43)
            r19 = 805306368(0x30000000, float:4.656613E-10)
            if (r7 == 0) goto L128
            r3 = r3 | r19
            r8 = r54
            goto L13b
        L128:
            r19 = r11 & r19
            r8 = r54
            if (r19 != 0) goto L13b
            boolean r19 = r0.changedInstance(r8)
            if (r19 == 0) goto L137
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto L139
        L137:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        L139:
            r3 = r3 | r19
        L13b:
            r8 = r9 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L144
            r19 = r10 | 6
            r11 = r55
            goto L15a
        L144:
            r19 = r10 & 6
            r11 = r55
            if (r19 != 0) goto L158
            boolean r19 = r0.changedInstance(r11)
            if (r19 == 0) goto L153
            r19 = 4
            goto L155
        L153:
            r19 = 2
        L155:
            r19 = r10 | r19
            goto L15a
        L158:
            r19 = r10
        L15a:
            r11 = r9 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L161
            r19 = r19 | 48
            goto L174
        L161:
            r20 = r10 & 48
            r5 = r56
            if (r20 != 0) goto L174
            boolean r20 = r0.changed(r5)
            if (r20 == 0) goto L170
            r20 = 32
            goto L172
        L170:
            r20 = 16
        L172:
            r19 = r19 | r20
        L174:
            r5 = r19
            r4 = r9 & 4096(0x1000, float:5.74E-42)
            if (r4 == 0) goto L17f
            r5 = r5 | 384(0x180, float:5.38E-43)
            r19 = r4
            goto L195
        L17f:
            r19 = r4
            r4 = r10 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L195
            r4 = r57
            boolean r20 = r0.changed(r4)
            if (r20 == 0) goto L190
            r20 = 256(0x100, float:3.59E-43)
            goto L192
        L190:
            r20 = 128(0x80, float:1.8E-43)
        L192:
            r5 = r5 | r20
            goto L197
        L195:
            r4 = r57
        L197:
            r4 = r9 & 8192(0x2000, float:1.148E-41)
            if (r4 == 0) goto L1a0
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            r20 = r4
            goto L1b6
        L1a0:
            r20 = r4
            r4 = r10 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L1b6
            r4 = r58
            boolean r21 = r0.changed(r4)
            if (r21 == 0) goto L1b1
            r21 = 2048(0x800, float:2.87E-42)
            goto L1b3
        L1b1:
            r21 = 1024(0x400, float:1.435E-42)
        L1b3:
            r5 = r5 | r21
            goto L1b8
        L1b6:
            r4 = r58
        L1b8:
            r4 = r9 & 16384(0x4000, float:2.2959E-41)
            if (r4 == 0) goto L1bf
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto L1cf
        L1bf:
            r4 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L1cf
            boolean r4 = r0.changed(r15)
            if (r4 == 0) goto L1cc
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L1ce
        L1cc:
            r4 = 8192(0x2000, float:1.148E-41)
        L1ce:
            r5 = r5 | r4
        L1cf:
            r4 = 32768(0x8000, float:4.5918E-41)
            r4 = r4 & r9
            if (r4 == 0) goto L1d9
            r4 = 196608(0x30000, float:2.75506E-40)
        L1d7:
            r5 = r5 | r4
            goto L1ea
        L1d9:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r10
            if (r4 != 0) goto L1ea
            boolean r4 = r0.changed(r14)
            if (r4 == 0) goto L1e7
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L1d7
        L1e7:
            r4 = 65536(0x10000, float:9.1835E-41)
            goto L1d7
        L1ea:
            r4 = 65536(0x10000, float:9.1835E-41)
            r4 = r4 & r9
            if (r4 == 0) goto L1f3
            r4 = 1572864(0x180000, float:2.204052E-39)
        L1f1:
            r5 = r5 | r4
            goto L204
        L1f3:
            r4 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 & r10
            if (r4 != 0) goto L204
            boolean r4 = r0.changed(r13)
            if (r4 == 0) goto L201
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L1f1
        L201:
            r4 = 524288(0x80000, float:7.34684E-40)
            goto L1f1
        L204:
            r4 = 131072(0x20000, float:1.83671E-40)
            r4 = r4 & r9
            if (r4 == 0) goto L20d
            r4 = 12582912(0xc00000, float:1.7632415E-38)
        L20b:
            r5 = r5 | r4
            goto L21e
        L20d:
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 & r10
            if (r4 != 0) goto L21e
            boolean r4 = r0.changedInstance(r12)
            if (r4 == 0) goto L21b
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto L20b
        L21b:
            r4 = 4194304(0x400000, float:5.877472E-39)
            goto L20b
        L21e:
            r4 = 306783379(0x12492493, float:6.34695E-28)
            r4 = r4 & r3
            r9 = 306783378(0x12492492, float:6.3469493E-28)
            if (r4 != r9) goto L250
            r4 = 4793491(0x492493, float:6.717112E-39)
            r4 = r4 & r5
            r9 = 4793490(0x492492, float:6.71711E-39)
            if (r4 != r9) goto L250
            boolean r4 = r0.getSkipping()
            if (r4 != 0) goto L237
            goto L250
        L237:
            r0.skipToGroupEnd()
            r39 = r50
            r7 = r51
            r8 = r52
            r9 = r53
            r10 = r54
            r11 = r55
            r40 = r57
            r6 = r12
            r15 = r14
            r12 = r56
            r14 = r58
            goto Lb8c
        L250:
            if (r2 == 0) goto L254
            r2 = 0
            goto L256
        L254:
            r2 = r50
        L256:
            if (r18 == 0) goto L25a
            r9 = 0
            goto L25c
        L25a:
            r9 = r51
        L25c:
            if (r1 == 0) goto L260
            r1 = 0
            goto L262
        L260:
            r1 = r52
        L262:
            if (r6 == 0) goto L266
            r6 = 0
            goto L268
        L266:
            r6 = r53
        L268:
            if (r7 == 0) goto L26c
            r7 = 0
            goto L26e
        L26c:
            r7 = r54
        L26e:
            if (r8 == 0) goto L272
            r8 = 0
            goto L274
        L272:
            r8 = r55
        L274:
            if (r11 == 0) goto L278
            r11 = 0
            goto L27a
        L278:
            r11 = r56
        L27a:
            if (r19 == 0) goto L27e
            r4 = 1
            goto L280
        L27e:
            r4 = r57
        L280:
            if (r20 == 0) goto L284
            r10 = 0
            goto L286
        L284:
            r10 = r58
        L286:
            boolean r20 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r33 = r11
            if (r20 == 0) goto L296
            r11 = 1514469103(0x5a44f6ef, float:1.386015E16)
            java.lang.String r12 = "androidx.compose.material3.internal.CommonDecorationBox (TextFieldImpl.kt:96)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r3, r5, r12)
        L296:
            r11 = 318599163(0x12fd6ffb, float:1.599415E-27)
            java.lang.String r12 = "CC(remember):TextFieldImpl.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r11, r12)
            r11 = r3 & 112(0x70, float:1.57E-43)
            r14 = 32
            if (r11 != r14) goto L2a6
            r11 = 1
            goto L2a7
        L2a6:
            r11 = 0
        L2a7:
            r14 = r3 & 7168(0x1c00, float:1.0045E-41)
            r17 = r3
            r3 = 2048(0x800, float:2.87E-42)
            if (r14 != r3) goto L2b1
            r3 = 1
            goto L2b2
        L2b1:
            r3 = 0
        L2b2:
            r3 = r3 | r11
            java.lang.Object r11 = r0.rememberedValue()
            if (r3 != 0) goto L2c6
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r11 != r3) goto L2c2
            goto L2c6
        L2c2:
            r3 = r11
            r11 = r48
            goto L2e6
        L2c6:
            androidx.compose.ui.text.AnnotatedString r3 = new androidx.compose.ui.text.AnnotatedString
            r11 = 6
            r14 = 0
            r16 = 0
            r20 = 0
            r50 = r3
            r51 = r46
            r52 = r16
            r53 = r20
            r54 = r11
            r55 = r14
            r50.<init>(r51, r52, r53, r54, r55)
            r11 = r48
            androidx.compose.ui.text.input.TransformedText r3 = r11.filter(r3)
            r0.updateRememberedValue(r3)
        L2e6:
            androidx.compose.ui.text.input.TransformedText r3 = (androidx.compose.ui.text.input.TransformedText) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.ui.text.AnnotatedString r3 = r3.getText()
            java.lang.String r3 = r3.getText()
            int r14 = r5 >> 12
            r14 = r14 & 14
            androidx.compose.runtime.State r14 = androidx.compose.foundation.interaction.FocusInteractionKt.collectIsFocusedAsState(r15, r0, r14)
            java.lang.Object r14 = r14.getValue()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L30c
            androidx.compose.material3.internal.InputPhase r16 = androidx.compose.material3.internal.InputPhase.Focused
        L309:
            r11 = r16
            goto L31c
        L30c:
            r16 = r3
            java.lang.CharSequence r16 = (java.lang.CharSequence) r16
            int r16 = r16.length()
            if (r16 != 0) goto L319
            androidx.compose.material3.internal.InputPhase r16 = androidx.compose.material3.internal.InputPhase.UnfocusedEmpty
            goto L309
        L319:
            androidx.compose.material3.internal.InputPhase r16 = androidx.compose.material3.internal.InputPhase.UnfocusedNotEmpty
            goto L309
        L31c:
            long r22 = r13.m2336labelColorXeAY9LY$material3_release(r4, r10, r14)
            androidx.compose.material3.MaterialTheme r15 = androidx.compose.material3.MaterialTheme.INSTANCE
            r16 = r5
            r5 = 6
            androidx.compose.material3.Typography r15 = r15.getTypography(r0, r5)
            androidx.compose.ui.text.TextStyle r20 = r15.getBodyLarge()
            androidx.compose.ui.text.TextStyle r15 = r15.getBodySmall()
            r34 = r6
            long r5 = r20.m5814getColor0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r24 = androidx.compose.ui.graphics.Color.Companion
            r36 = r8
            r35 = r9
            long r8 = r24.m3876getUnspecified0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r5, r8)
            if (r5 == 0) goto L357
            long r5 = r15.m5814getColor0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r8 = androidx.compose.ui.graphics.Color.Companion
            long r8 = r8.m3876getUnspecified0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r5, r8)
            if (r5 == 0) goto L377
        L357:
            long r5 = r20.m5814getColor0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r8 = androidx.compose.ui.graphics.Color.Companion
            long r8 = r8.m3876getUnspecified0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r5, r8)
            if (r5 != 0) goto L379
            long r5 = r15.m5814getColor0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r8 = androidx.compose.ui.graphics.Color.Companion
            long r8 = r8.m3876getUnspecified0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r5, r8)
            if (r5 == 0) goto L379
        L377:
            r5 = 1
            goto L37a
        L379:
            r5 = 0
        L37a:
            long r8 = r15.m5814getColor0d7_KjU()
            if (r5 == 0) goto L389
            r24 = 16
            int r6 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            if (r6 == 0) goto L387
            goto L389
        L387:
            r8 = r22
        L389:
            long r24 = r20.m5814getColor0d7_KjU()
            if (r5 == 0) goto L398
            r26 = 16
            int r6 = (r24 > r26 ? 1 : (r24 == r26 ? 0 : -1))
            if (r6 == 0) goto L396
            goto L398
        L396:
            r24 = r22
        L398:
            r26 = r8
            if (r49 == 0) goto L39e
            r6 = 1
            goto L39f
        L39e:
            r6 = 0
        L39f:
            r8 = -1087703202(0xffffffffbf2af75e, float:-0.667837)
            java.lang.String r9 = "CC(TextFieldTransitionScope)P(2,1:c#ui.graphics.Color,5:c#ui.graphics.Color,3:c#ui.graphics.Color,4)349@14528L59,352@14632L334,364@15016L1126,394@16193L363,406@16607L318,418@17028L197,424@17231L150:TextFieldImpl.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r8, r9)
            java.lang.String r8 = "TextFieldInputState"
            r9 = 48
            r37 = r1
            r1 = 0
            androidx.compose.animation.core.Transition r8 = androidx.compose.animation.core.TransitionKt.updateTransition(r11, r8, r0, r9, r1)
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelProgress$1 r1 = androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelProgress$1.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            r11 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            java.lang.String r9 = "CC(animateFloat)P(2)1966@80444L78:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r11, r9)
            kotlin.jvm.internal.FloatCompanionObject r9 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r9 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r9)
            r11 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            r38 = r7
            java.lang.String r7 = "CC(animateValue)P(3,2)1883@77007L32,1884@77062L31,1885@77118L23,1887@77154L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r11, r7)
            java.lang.Object r29 = r8.getCurrentState()
            androidx.compose.material3.internal.InputPhase r29 = (androidx.compose.material3.internal.InputPhase) r29
            r11 = -2036730335(0xffffffff8699f621, float:-5.791386E-35)
            r0.startReplaceGroup(r11)
            java.lang.String r11 = "C:TextFieldImpl.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r31 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r32 = r3
            r3 = -1
            r39 = r2
            if (r31 == 0) goto L3f8
            r2 = -2036730335(0xffffffff8699f621, float:-5.791386E-35)
            r31 = r12
            java.lang.String r12 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)"
            r40 = r4
            r4 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r3, r12)
            goto L3fc
        L3f8:
            r40 = r4
            r31 = r12
        L3fc:
            int[] r2 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r4 = r29.ordinal()
            r2 = r2[r4]
            r12 = 3
            r29 = 1065353216(0x3f800000, float:1.0)
            r4 = 1
            if (r2 == r4) goto L418
            r4 = 2
            if (r2 == r4) goto L416
            if (r2 != r12) goto L410
            goto L418
        L410:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L416:
            r2 = 0
            goto L41a
        L418:
            r2 = r29
        L41a:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L423
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L423:
            r0.endReplaceGroup()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object r4 = r8.getTargetState()
            androidx.compose.material3.internal.InputPhase r4 = (androidx.compose.material3.internal.InputPhase) r4
            r12 = -2036730335(0xffffffff8699f621, float:-5.791386E-35)
            r0.startReplaceGroup(r12)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L44b
            r12 = -2036730335(0xffffffff8699f621, float:-5.791386E-35)
            r41 = r10
            java.lang.String r10 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)"
            r13 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r13, r3, r10)
            goto L44d
        L44b:
            r41 = r10
        L44d:
            int[] r10 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r4 = r4.ordinal()
            r4 = r10[r4]
            r10 = 1
            if (r4 == r10) goto L467
            r10 = 2
            if (r4 == r10) goto L465
            r10 = 3
            if (r4 != r10) goto L45f
            goto L467
        L45f:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L465:
            r4 = 0
            goto L469
        L467:
            r4 = r29
        L469:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L472
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L472:
            r0.endReplaceGroup()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            androidx.compose.animation.core.Transition$Segment r10 = r8.getSegment()
            r12 = 0
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            java.lang.Object r1 = r1.invoke(r10, r0, r13)
            androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
            java.lang.String r10 = "LabelProgress"
            r12 = 196608(0x30000, float:2.75506E-40)
            r50 = r8
            r51 = r2
            r52 = r4
            r53 = r1
            r54 = r9
            r55 = r10
            r56 = r0
            r57 = r12
            androidx.compose.runtime.State r1 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r50, r51, r52, r53, r54, r55, r56, r57)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1 r2 = androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1.INSTANCE
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            r4 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            java.lang.String r9 = "CC(animateFloat)P(2)1966@80444L78:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r9)
            kotlin.jvm.internal.FloatCompanionObject r4 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r4)
            r9 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r9, r7)
            java.lang.Object r9 = r8.getCurrentState()
            androidx.compose.material3.internal.InputPhase r9 = (androidx.compose.material3.internal.InputPhase) r9
            r10 = 1435837472(0x55952420, float:2.0497799E13)
            r0.startReplaceGroup(r10)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L4dc
            r10 = 1435837472(0x55952420, float:2.0497799E13)
            java.lang.String r13 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:386)"
            r12 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r10, r12, r3, r13)
        L4dc:
            int[] r10 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r9 = r9.ordinal()
            r9 = r10[r9]
            r10 = 1
            if (r9 == r10) goto L4f8
            r10 = 2
            if (r9 == r10) goto L4f5
            r10 = 3
            if (r9 != r10) goto L4ef
        L4ed:
            r9 = 0
            goto L4fa
        L4ef:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L4f5:
            if (r6 == 0) goto L4f8
            goto L4ed
        L4f8:
            r9 = r29
        L4fa:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L503
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L503:
            r0.endReplaceGroup()
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            java.lang.Object r10 = r8.getTargetState()
            androidx.compose.material3.internal.InputPhase r10 = (androidx.compose.material3.internal.InputPhase) r10
            r12 = 1435837472(0x55952420, float:2.0497799E13)
            r0.startReplaceGroup(r12)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L52b
            r12 = 1435837472(0x55952420, float:2.0497799E13)
            java.lang.String r13 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:386)"
            r42 = r14
            r14 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r14, r3, r13)
            goto L52d
        L52b:
            r42 = r14
        L52d:
            int[] r12 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r10 = r10.ordinal()
            r10 = r12[r10]
            r12 = 1
            if (r10 == r12) goto L549
            r12 = 2
            if (r10 == r12) goto L546
            r12 = 3
            if (r10 != r12) goto L540
        L53e:
            r10 = 0
            goto L54b
        L540:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L546:
            if (r6 == 0) goto L549
            goto L53e
        L549:
            r10 = r29
        L54b:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L554
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L554:
            r0.endReplaceGroup()
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            androidx.compose.animation.core.Transition$Segment r12 = r8.getSegment()
            r13 = 0
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)
            java.lang.Object r2 = r2.invoke(r12, r0, r14)
            androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
            java.lang.String r12 = "PlaceholderOpacity"
            r50 = r8
            r51 = r9
            r52 = r10
            r53 = r2
            r54 = r4
            r55 = r12
            r56 = r0
            r2 = 196608(0x30000, float:2.75506E-40)
            r57 = r2
            androidx.compose.runtime.State r2 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r50, r51, r52, r53, r54, r55, r56, r57)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1 r4 = androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1.INSTANCE
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            r9 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            java.lang.String r10 = "CC(animateFloat)P(2)1966@80444L78:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r9, r10)
            kotlin.jvm.internal.FloatCompanionObject r9 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r9 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r9)
            r10 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r10, r7)
            java.lang.Object r10 = r8.getCurrentState()
            androidx.compose.material3.internal.InputPhase r10 = (androidx.compose.material3.internal.InputPhase) r10
            r12 = 1128033978(0x433c6eba, float:188.43253)
            r0.startReplaceGroup(r12)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L5be
            r12 = 1128033978(0x433c6eba, float:188.43253)
            java.lang.String r13 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:398)"
            r14 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r14, r3, r13)
        L5be:
            int[] r12 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r10 = r10.ordinal()
            r10 = r12[r10]
            r12 = 1
            if (r10 == r12) goto L5da
            r12 = 2
            if (r10 == r12) goto L5d6
            r12 = 3
            if (r10 != r12) goto L5d0
            goto L5da
        L5d0:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L5d6:
            if (r6 == 0) goto L5da
            r10 = 0
            goto L5dc
        L5da:
            r10 = r29
        L5dc:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L5e5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5e5:
            r0.endReplaceGroup()
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            java.lang.Object r12 = r8.getTargetState()
            androidx.compose.material3.internal.InputPhase r12 = (androidx.compose.material3.internal.InputPhase) r12
            r13 = 1128033978(0x433c6eba, float:188.43253)
            r0.startReplaceGroup(r13)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L60d
            r13 = 1128033978(0x433c6eba, float:188.43253)
            java.lang.String r14 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:398)"
            r43 = r2
            r2 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r2, r3, r14)
            goto L60f
        L60d:
            r43 = r2
        L60f:
            int[] r2 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r12 = r12.ordinal()
            r2 = r2[r12]
            r12 = 1
            if (r2 == r12) goto L62b
            r12 = 2
            if (r2 == r12) goto L627
            r12 = 3
            if (r2 != r12) goto L621
            goto L62b
        L621:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L627:
            if (r6 == 0) goto L62b
            r29 = 0
        L62b:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L634
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L634:
            r0.endReplaceGroup()
            java.lang.Float r2 = java.lang.Float.valueOf(r29)
            androidx.compose.animation.core.Transition$Segment r6 = r8.getSegment()
            r12 = 0
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            java.lang.Object r4 = r4.invoke(r6, r0, r13)
            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
            java.lang.String r6 = "PrefixSuffixOpacity"
            r50 = r8
            r51 = r10
            r52 = r2
            r53 = r4
            r54 = r9
            r55 = r6
            r56 = r0
            r2 = 196608(0x30000, float:2.75506E-40)
            r57 = r2
            androidx.compose.runtime.State r2 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r50, r51, r52, r53, r54, r55, r56, r57)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1 r4 = androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1.INSTANCE
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            r6 = -1939694975(0xffffffff8c629a81, float:-1.7456901E-31)
            java.lang.String r9 = "CC(animateColor)P(2)68@3220L31,69@3287L70,73@3370L70:Transition.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r6, r9)
            java.lang.Object r6 = r8.getTargetState()
            androidx.compose.material3.internal.InputPhase r6 = (androidx.compose.material3.internal.InputPhase) r6
            r9 = -107432127(0xfffffffff998b741, float:-9.911824E34)
            r0.startReplaceGroup(r9)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L68f
            java.lang.String r10 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)"
            r12 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r12, r3, r10)
        L68f:
            int[] r10 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r6 = r6.ordinal()
            r6 = r10[r6]
            r10 = 1
            if (r6 != r10) goto L69d
            r12 = r26
            goto L69f
        L69d:
            r12 = r24
        L69f:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L6a8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6a8:
            r0.endReplaceGroup()
            androidx.compose.ui.graphics.colorspace.ColorSpace r6 = androidx.compose.ui.graphics.Color.m3844getColorSpaceimpl(r12)
            r10 = 1918408083(0x72589593, float:4.2898935E30)
            java.lang.String r12 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r10, r12)
            boolean r10 = r0.changed(r6)
            java.lang.Object r12 = r0.rememberedValue()
            if (r10 != 0) goto L6c9
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r12 != r10) goto L6d9
        L6c9:
            androidx.compose.ui.graphics.Color$Companion r10 = androidx.compose.ui.graphics.Color.Companion
            kotlin.jvm.functions.Function1 r10 = androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(r10)
            java.lang.Object r6 = r10.invoke(r6)
            r12 = r6
            androidx.compose.animation.core.TwoWayConverter r12 = (androidx.compose.animation.core.TwoWayConverter) r12
            r0.updateRememberedValue(r12)
        L6d9:
            r6 = r12
            androidx.compose.animation.core.TwoWayConverter r6 = (androidx.compose.animation.core.TwoWayConverter) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r10 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r10, r7)
            java.lang.Object r10 = r8.getCurrentState()
            androidx.compose.material3.internal.InputPhase r10 = (androidx.compose.material3.internal.InputPhase) r10
            r0.startReplaceGroup(r9)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L6fd
            java.lang.String r12 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)"
            r13 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r13, r3, r12)
        L6fd:
            int[] r12 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r10 = r10.ordinal()
            r10 = r12[r10]
            r12 = 1
            if (r10 != r12) goto L70b
            r12 = r26
            goto L70d
        L70b:
            r12 = r24
        L70d:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L716
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L716:
            r0.endReplaceGroup()
            androidx.compose.ui.graphics.Color r10 = androidx.compose.ui.graphics.Color.m3830boximpl(r12)
            java.lang.Object r12 = r8.getTargetState()
            androidx.compose.material3.internal.InputPhase r12 = (androidx.compose.material3.internal.InputPhase) r12
            r0.startReplaceGroup(r9)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L735
            java.lang.String r13 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)"
            r14 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r14, r3, r13)
        L735:
            int[] r9 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r12 = r12.ordinal()
            r9 = r9[r12]
            r12 = 1
            if (r9 != r12) goto L741
            goto L743
        L741:
            r26 = r24
        L743:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L74c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L74c:
            r0.endReplaceGroup()
            androidx.compose.ui.graphics.Color r9 = androidx.compose.ui.graphics.Color.m3830boximpl(r26)
            androidx.compose.animation.core.Transition$Segment r12 = r8.getSegment()
            r13 = 0
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)
            java.lang.Object r4 = r4.invoke(r12, r0, r14)
            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
            java.lang.String r12 = "LabelTextStyleColor"
            r50 = r8
            r51 = r10
            r52 = r9
            r53 = r4
            r54 = r6
            r55 = r12
            r56 = r0
            r4 = 196608(0x30000, float:2.75506E-40)
            r57 = r4
            androidx.compose.runtime.State r4 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r50, r51, r52, r53, r54, r55, r56, r57)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelContentColor$1 r6 = androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelContentColor$1.INSTANCE
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            r9 = -1939694975(0xffffffff8c629a81, float:-1.7456901E-31)
            java.lang.String r10 = "CC(animateColor)P(2)68@3220L31,69@3287L70,73@3370L70:Transition.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r9, r10)
            java.lang.Object r9 = r8.getTargetState()
            androidx.compose.material3.internal.InputPhase r9 = (androidx.compose.material3.internal.InputPhase) r9
            r9 = 1023351670(0x3cff1b76, float:0.031141024)
            r0.startReplaceGroup(r9)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L7a7
            java.lang.String r10 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)"
            r12 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r12, r3, r10)
        L7a7:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L7b0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7b0:
            r0.endReplaceGroup()
            androidx.compose.ui.graphics.colorspace.ColorSpace r10 = androidx.compose.ui.graphics.Color.m3844getColorSpaceimpl(r22)
            r12 = 1918408083(0x72589593, float:4.2898935E30)
            java.lang.String r13 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r12, r13)
            boolean r12 = r0.changed(r10)
            java.lang.Object r13 = r0.rememberedValue()
            if (r12 != 0) goto L7d1
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r13 != r12) goto L7e1
        L7d1:
            androidx.compose.ui.graphics.Color$Companion r12 = androidx.compose.ui.graphics.Color.Companion
            kotlin.jvm.functions.Function1 r12 = androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(r12)
            java.lang.Object r10 = r12.invoke(r10)
            r13 = r10
            androidx.compose.animation.core.TwoWayConverter r13 = (androidx.compose.animation.core.TwoWayConverter) r13
            r0.updateRememberedValue(r13)
        L7e1:
            r10 = r13
            androidx.compose.animation.core.TwoWayConverter r10 = (androidx.compose.animation.core.TwoWayConverter) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r12 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r12, r7)
            java.lang.Object r7 = r8.getCurrentState()
            androidx.compose.material3.internal.InputPhase r7 = (androidx.compose.material3.internal.InputPhase) r7
            r0.startReplaceGroup(r9)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L805
            java.lang.String r7 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)"
            r12 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r12, r3, r7)
        L805:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L80e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L80e:
            r0.endReplaceGroup()
            androidx.compose.ui.graphics.Color r7 = androidx.compose.ui.graphics.Color.m3830boximpl(r22)
            java.lang.Object r12 = r8.getTargetState()
            androidx.compose.material3.internal.InputPhase r12 = (androidx.compose.material3.internal.InputPhase) r12
            r0.startReplaceGroup(r9)
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r11)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L82e
            java.lang.String r11 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)"
            r12 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r12, r3, r11)
            goto L82f
        L82e:
            r12 = 0
        L82f:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L838
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L838:
            r0.endReplaceGroup()
            androidx.compose.ui.graphics.Color r3 = androidx.compose.ui.graphics.Color.m3830boximpl(r22)
            androidx.compose.animation.core.Transition$Segment r9 = r8.getSegment()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
            java.lang.Object r6 = r6.invoke(r9, r0, r11)
            androidx.compose.animation.core.FiniteAnimationSpec r6 = (androidx.compose.animation.core.FiniteAnimationSpec) r6
            java.lang.String r9 = "LabelContentColor"
            r50 = r8
            r51 = r7
            r52 = r3
            r53 = r6
            r54 = r10
            r55 = r9
            r56 = r0
            r3 = 196608(0x30000, float:2.75506E-40)
            r57 = r3
            androidx.compose.runtime.State r3 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r50, r51, r52, r53, r54, r55, r56, r57)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r6 = -571896332(0xffffffffdde98df4, float:-2.103672E18)
            java.lang.String r7 = "CP(1,2)155@6472L107,172@7259L108:TextFieldImpl.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r6, r7)
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r6 = -156998101(0xfffffffff6a4662b, float:-1.6672049E33)
            r0.startReplaceGroup(r6)
            java.lang.String r6 = "*138@5668L506"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r6)
            r6 = 54
            if (r49 != 0) goto L88e
            r3 = 0
            goto L8ad
        L88e:
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1 r7 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1
            r50 = r7
            r51 = r20
            r52 = r15
            r53 = r1
            r54 = r3
            r55 = r49
            r56 = r5
            r57 = r4
            r50.<init>(r51, r52, r53, r54, r55, r56, r57)
            r3 = -1236585568(0xffffffffb64b33a0, float:-3.0279407E-6)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r4, r7, r0, r6)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
        L8ad:
            r0.endReplaceGroup()
            r13 = r61
            r5 = r40
            r7 = r41
            r4 = r42
            long r8 = r13.m2338placeholderColorXeAY9LY$material3_release(r5, r7, r4)
            r10 = -156971732(0xfffffffff6a4cd2c, float:-1.6712853E33)
            r11 = r31
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r10, r11)
            java.lang.Object r10 = r0.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r10 != r12) goto L8e5
            androidx.compose.runtime.SnapshotMutationPolicy r10 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$showPlaceholder$2$1 r12 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$showPlaceholder$2$1
            r14 = r43
            r12.<init>(r14)
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            androidx.compose.runtime.State r10 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r10, r12)
            r0.updateRememberedValue(r10)
            goto L8e7
        L8e5:
            r14 = r43
        L8e7:
            androidx.compose.runtime.State r10 = (androidx.compose.runtime.State) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r12 = -156965270(0xfffffffff6a4e66a, float:-1.6722852E33)
            r0.startReplaceGroup(r12)
            java.lang.String r12 = "160@6765L362"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r12)
            if (r39 == 0) goto L923
            r12 = r32
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            int r12 = r12.length()
            if (r12 != 0) goto L923
            boolean r10 = CommonDecorationBox$lambda$15$lambda$7(r10)
            if (r10 == 0) goto L923
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1 r10 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1
            r50 = r10
            r51 = r14
            r52 = r8
            r54 = r20
            r55 = r39
            r50.<init>(r51, r52, r54, r55)
            r8 = -660524084(0xffffffffd8a133cc, float:-1.4179507E15)
            r9 = 1
            androidx.compose.runtime.internal.ComposableLambda r8 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r8, r9, r10, r0, r6)
            kotlin.jvm.functions.Function3 r8 = (kotlin.jvm.functions.Function3) r8
            goto L924
        L923:
            r8 = 0
        L924:
            r0.endReplaceGroup()
            long r9 = r13.m2339prefixColorXeAY9LY$material3_release(r5, r7, r4)
            r12 = -156946547(0xfffffffff6a52f8d, float:-1.6751825E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r12, r11)
            java.lang.Object r12 = r0.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r12 != r14) goto L94f
            androidx.compose.runtime.SnapshotMutationPolicy r12 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$showPrefixSuffix$2$1 r14 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$showPrefixSuffix$2$1
            r14.<init>(r2)
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            androidx.compose.runtime.State r12 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r12, r14)
            r0.updateRememberedValue(r12)
        L94f:
            androidx.compose.runtime.State r12 = (androidx.compose.runtime.State) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r14 = -156940524(0xfffffffff6a54714, float:-1.6761145E33)
            r0.startReplaceGroup(r14)
            java.lang.String r14 = "177@7507L341"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r14)
            if (r34 == 0) goto L983
            boolean r14 = CommonDecorationBox$lambda$15$lambda$9(r12)
            if (r14 == 0) goto L983
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1 r14 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1
            r50 = r14
            r51 = r2
            r52 = r9
            r54 = r20
            r55 = r34
            r50.<init>(r51, r52, r54, r55)
            r9 = 274398694(0x105afde6, float:4.3188516E-29)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r9 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r9, r10, r14, r0, r6)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r22 = r9
            goto L985
        L983:
            r22 = 0
        L985:
            r0.endReplaceGroup()
            long r9 = r13.m2340suffixColorXeAY9LY$material3_release(r5, r7, r4)
            r14 = -156921964(0xfffffffff6a58f94, float:-1.6789865E33)
            r0.startReplaceGroup(r14)
            java.lang.String r14 = "191@8087L341"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r14)
            if (r38 == 0) goto L9bb
            boolean r12 = CommonDecorationBox$lambda$15$lambda$9(r12)
            if (r12 == 0) goto L9bb
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1 r12 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1
            r50 = r12
            r51 = r2
            r52 = r9
            r54 = r20
            r55 = r38
            r50.<init>(r51, r52, r54, r55)
            r2 = -1526229403(0xffffffffa5079665, float:-1.1760339E-16)
            r9 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r9, r12, r0, r6)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r23 = r2
            goto L9bd
        L9bb:
            r23 = 0
        L9bd:
            r0.endReplaceGroup()
            long r9 = r13.m2337leadingIconColorXeAY9LY$material3_release(r5, r7, r4)
            r2 = -156902962(0xfffffffff6a5d9ce, float:-1.681927E33)
            r0.startReplaceGroup(r2)
            java.lang.String r2 = "*205@8655L61"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r2)
            if (r35 != 0) goto L9d6
            r12 = r35
            r20 = 0
            goto L9e9
        L9d6:
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1 r2 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1
            r12 = r35
            r2.<init>(r9, r12)
            r9 = -130107406(0xfffffffff83eb7f2, float:-1.5472926E34)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r9, r10, r2, r0, r6)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r20 = r2
        L9e9:
            r0.endReplaceGroup()
            long r9 = r13.m2343trailingIconColorXeAY9LY$material3_release(r5, r7, r4)
            r2 = -156893937(0xfffffffff6a5fd0f, float:-1.6833235E33)
            r0.startReplaceGroup(r2)
            java.lang.String r2 = "*211@8937L62"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r2)
            if (r37 != 0) goto La02
            r14 = r37
            r21 = 0
            goto La15
        La02:
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1 r2 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1
            r14 = r37
            r2.<init>(r9, r14)
            r9 = 2079816678(0x7bf77be6, float:2.5700206E36)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r9, r10, r2, r0, r6)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r21 = r2
        La15:
            r0.endReplaceGroup()
            long r9 = r13.m2341supportingTextColorXeAY9LY$material3_release(r5, r7, r4)
            r2 = -156884470(0xfffffffff6a6220a, float:-1.6847884E33)
            r0.startReplaceGroup(r2)
            java.lang.String r2 = "*217@9228L217"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r2)
            if (r36 != 0) goto La2e
            r4 = r36
            r2 = 0
            r10 = 1
            goto La3f
        La2e:
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedSupporting$1$1 r2 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedSupporting$1$1
            r4 = r36
            r2.<init>(r9, r15, r4)
            r9 = 1263707005(0x4b52a37d, float:1.3804413E7)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r9, r10, r2, r0, r6)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
        La3f:
            r0.endReplaceGroup()
            int[] r9 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$0
            int r15 = r45.ordinal()
            r9 = r9[r15]
            if (r9 == r10) goto Lb17
            r10 = 2
            if (r9 == r10) goto La66
            r1 = -565271199(0xffffffffde4ea561, float:-3.7226036E18)
            r0.startReplaceGroup(r1)
            r0.endReplaceGroup()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r15 = r60
            r6 = r62
            r36 = r4
            r40 = r5
            r41 = r7
            goto Lb71
        La66:
            r9 = -567018607(0xffffffffde33fb91, float:-3.2422797E18)
            r0.startReplaceGroup(r9)
            java.lang.String r9 = "253@10659L38,254@10766L314,275@11639L463,264@11098L1286"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r9)
            r9 = -156837817(0xfffffffff6a6d847, float:-1.6920076E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r9, r11)
            java.lang.Object r9 = r0.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r9 != r10) goto La96
            androidx.compose.ui.geometry.Size$Companion r9 = androidx.compose.ui.geometry.Size.Companion
            long r9 = r9.m3677getZeroNHjbRc()
            androidx.compose.ui.geometry.Size r9 = androidx.compose.ui.geometry.Size.m3656boximpl(r9)
            r10 = 2
            r15 = 0
            androidx.compose.runtime.MutableState r9 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r9, r15, r10, r15)
            r0.updateRememberedValue(r9)
        La96:
            androidx.compose.runtime.MutableState r9 = (androidx.compose.runtime.MutableState) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1 r10 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1
            r15 = r60
            r6 = r62
            r10.<init>(r9, r15, r6)
            r36 = r4
            r4 = 157291737(0x96014d9, float:2.6972822E-33)
            r40 = r5
            r41 = r7
            r5 = 54
            r7 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r7, r10, r0, r5)
            r27 = r4
            kotlin.jvm.functions.Function2 r27 = (kotlin.jvm.functions.Function2) r27
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r5 = -156806032(0xfffffffff6a75470, float:-1.6969261E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r11)
            boolean r5 = r0.changed(r1)
            java.lang.Object r7 = r0.rememberedValue()
            if (r5 != 0) goto Lad4
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r7 != r5) goto Ladf
        Lad4:
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$1$1 r5 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$1$1
            r5.<init>(r1, r9)
            r7 = r5
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r0.updateRememberedValue(r7)
        Ladf:
            r26 = r7
            kotlin.jvm.functions.Function1 r26 = (kotlin.jvm.functions.Function1) r26
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r5 = 3
            int r5 = r17 >> 3
            r5 = r5 & 112(0x70, float:1.57E-43)
            r7 = 6
            r5 = r5 | r7
            int r9 = r16 << 21
            r10 = 234881024(0xe000000, float:1.5777218E-30)
            r9 = r9 & r10
            r31 = r5 | r9
            int r5 = r16 >> 6
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r7 = 48
            r32 = r5 | 48
            r16 = r4
            r17 = r47
            r18 = r8
            r19 = r3
            r24 = r33
            r25 = r1
            r28 = r2
            r29 = r60
            r30 = r0
            androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextFieldLayout(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r0.endReplaceGroup()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto Lb71
        Lb17:
            r15 = r60
            r6 = r62
            r36 = r4
            r40 = r5
            r41 = r7
            r4 = -568105095(0xffffffffde236779, float:-2.9436282E18)
            r0.startReplaceGroup(r4)
            java.lang.String r4 = "228@9583L167,234@9768L769"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r4)
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$containerWithId$1 r4 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$containerWithId$1
            r4.<init>(r6)
            r5 = 1750327932(0x6853e27c, float:4.002389E24)
            r7 = 54
            r9 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r9, r4, r0, r7)
            r26 = r4
            kotlin.jvm.functions.Function2 r26 = (kotlin.jvm.functions.Function2) r26
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r5 = 3
            int r5 = r17 >> 3
            r5 = r5 & 112(0x70, float:1.57E-43)
            r7 = 6
            r5 = r5 | r7
            int r9 = r16 << 21
            r10 = 234881024(0xe000000, float:1.5777218E-30)
            r9 = r9 & r10
            r30 = r5 | r9
            int r5 = r16 >> 9
            r5 = r5 & 896(0x380, float:1.256E-42)
            r31 = r5 | 6
            r16 = r4
            r17 = r47
            r18 = r3
            r19 = r8
            r24 = r33
            r25 = r1
            r27 = r2
            r28 = r60
            r29 = r0
            androidx.compose.material3.TextFieldKt.TextFieldLayout(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r0.endReplaceGroup()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        Lb71:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lb80
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb80:
            r7 = r12
            r8 = r14
            r12 = r33
            r9 = r34
            r11 = r36
            r10 = r38
            r14 = r41
        Lb8c:
            androidx.compose.runtime.ScopeUpdateScope r5 = r0.endRestartGroup()
            if (r5 == 0) goto Lbc0
            androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$4 r22 = new androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$4
            r0 = r22
            r1 = r45
            r2 = r46
            r3 = r47
            r4 = r48
            r44 = r5
            r5 = r49
            r6 = r39
            r13 = r40
            r15 = r59
            r16 = r60
            r17 = r61
            r18 = r62
            r19 = r64
            r20 = r65
            r21 = r66
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r0 = r22
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r44
            r1.updateScope(r0)
        Lbc0:
            return
    }

    private static final boolean CommonDecorationBox$lambda$15$lambda$7(androidx.compose.runtime.State<java.lang.Boolean> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final boolean CommonDecorationBox$lambda$15$lambda$9(androidx.compose.runtime.State<java.lang.Boolean> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    /* renamed from: Decoration-3J-VO9M  reason: not valid java name */
    private static final void m2657Decoration3JVO9M(long r7, androidx.compose.ui.text.TextStyle r9, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.Composer r11, int r12) {
            r0 = 1208685580(0x480b140c, float:142416.19)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(Decoration)P(1:c#ui.graphics.Color,2)298@12599L62:TextFieldImpl.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r12 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r11.changed(r7)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r12
            goto L1c
        L1b:
            r1 = r12
        L1c:
            r2 = r12 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r11.changed(r9)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r12 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r11.changedInstance(r10)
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
            boolean r2 = r11.getSkipping()
            if (r2 != 0) goto L49
            goto L4d
        L49:
            r11.skipToGroupEnd()
            goto L6b
        L4d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L59
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:298)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L59:
            r6 = r1 & 1022(0x3fe, float:1.432E-42)
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            androidx.compose.material3.internal.ProvideContentColorTextStyleKt.m2583ProvideContentColorTextStyle3JVO9M(r1, r3, r4, r5, r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L6b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6b:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto L80
            androidx.compose.material3.internal.TextFieldImplKt$Decoration$1 r6 = new androidx.compose.material3.internal.TextFieldImplKt$Decoration$1
            r0 = r6
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r12
            r0.<init>(r1, r3, r4, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r11.updateScope(r6)
        L80:
            return
    }

    /* renamed from: Decoration-Iv8Zu3U  reason: not valid java name */
    private static final void m2658DecorationIv8Zu3U(long r4, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6, androidx.compose.runtime.Composer r7, int r8) {
            r0 = 660142980(0x2758fb84, float:3.0112369E-15)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            java.lang.String r1 = "C(Decoration)P(1:c#ui.graphics.Color)303@12806L84:TextFieldImpl.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            r1 = r8 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r7.changed(r4)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r8
            goto L1c
        L1b:
            r1 = r8
        L1c:
            r2 = r8 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r7.changedInstance(r6)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L3d
            boolean r2 = r7.getSkipping()
            if (r2 != 0) goto L39
            goto L3d
        L39:
            r7.skipToGroupEnd()
            goto L66
        L3d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L49
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:303)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L49:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r2 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r2)
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r6, r7, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L66
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L66:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto L76
            androidx.compose.material3.internal.TextFieldImplKt$Decoration$2 r0 = new androidx.compose.material3.internal.TextFieldImplKt$Decoration$2
            r0.<init>(r4, r6, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r7.updateScope(r0)
        L76:
            return
    }

    /* renamed from: TextFieldTransitionScope-Jy8F4Js  reason: not valid java name */
    private static final void m2659TextFieldTransitionScopeJy8F4Js(androidx.compose.material3.internal.InputPhase r22, long r23, long r25, long r27, boolean r29, kotlin.jvm.functions.Function7<? super androidx.compose.runtime.State<java.lang.Float>, ? super androidx.compose.runtime.State<androidx.compose.ui.graphics.Color>, ? super androidx.compose.runtime.State<androidx.compose.ui.graphics.Color>, ? super androidx.compose.runtime.State<java.lang.Float>, ? super androidx.compose.runtime.State<java.lang.Float>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.Composer r31, int r32) {
            r8 = r31
            r0 = -1087703202(0xffffffffbf2af75e, float:-0.667837)
            java.lang.String r1 = "CC(TextFieldTransitionScope)P(2,1:c#ui.graphics.Color,5:c#ui.graphics.Color,3:c#ui.graphics.Color,4)349@14528L59,352@14632L334,364@15016L1126,394@16193L363,406@16607L318,418@17028L197,424@17231L150:TextFieldImpl.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r1)
            r0 = r32 & 14
            r0 = r0 | 48
            java.lang.String r1 = "TextFieldInputState"
            r9 = 0
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r2 = r22
            androidx.compose.animation.core.Transition r11 = androidx.compose.animation.core.TransitionKt.updateTransition(r2, r1, r8, r0, r9)
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelProgress$1 r0 = androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelProgress$1.INSTANCE
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r12 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            java.lang.String r13 = "CC(animateFloat)P(2)1966@80444L78:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r12, r13)
            kotlin.jvm.internal.FloatCompanionObject r1 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r14 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r15 = "CC(animateValue)P(3,2)1883@77007L32,1884@77062L31,1885@77118L23,1887@77154L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r14, r15)
            java.lang.Object r1 = r11.getCurrentState()
            androidx.compose.material3.internal.InputPhase r1 = (androidx.compose.material3.internal.InputPhase) r1
            r2 = -2036730335(0xffffffff8699f621, float:-5.791386E-35)
            r8.startReplaceGroup(r2)
            java.lang.String r7 = "C:TextFieldImpl.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r7)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r5 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)"
            r6 = -1
            if (r3 == 0) goto L52
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r6, r5)
        L52:
            int[] r3 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 3
            r14 = 2
            r16 = 0
            r12 = 1
            r17 = 1065353216(0x3f800000, float:1.0)
            if (r1 == r12) goto L71
            if (r1 == r14) goto L6e
            if (r1 != r3) goto L68
            goto L71
        L68:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L6e:
            r1 = r16
            goto L73
        L71:
            r1 = r17
        L73:
            boolean r18 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r18 == 0) goto L7c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7c:
            r31.endReplaceGroup()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object r18 = r11.getTargetState()
            androidx.compose.material3.internal.InputPhase r18 = (androidx.compose.material3.internal.InputPhase) r18
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r7)
            boolean r19 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r19 == 0) goto L98
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r6, r5)
        L98:
            int[] r2 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r5 = r18.ordinal()
            r2 = r2[r5]
            if (r2 == r12) goto Lb0
            if (r2 == r14) goto Lad
            if (r2 != r3) goto La7
            goto Lb0
        La7:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        Lad:
            r2 = r16
            goto Lb2
        Lb0:
            r2 = r17
        Lb2:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto Lbb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbb:
            r31.endReplaceGroup()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            androidx.compose.animation.core.Transition$Segment r5 = r11.getSegment()
            java.lang.Object r0 = r0.invoke(r5, r8, r10)
            r5 = r0
            androidx.compose.animation.core.FiniteAnimationSpec r5 = (androidx.compose.animation.core.FiniteAnimationSpec) r5
            java.lang.String r18 = "LabelProgress"
            r19 = 196608(0x30000, float:2.75506E-40)
            r0 = r11
            r3 = r5
            r5 = r18
            r14 = r6
            r6 = r31
            r12 = r7
            r7 = r19
            androidx.compose.runtime.State r21 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1 r0 = androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1.INSTANCE
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r1 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r13)
            kotlin.jvm.internal.FloatCompanionObject r1 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r15)
            java.lang.Object r1 = r11.getCurrentState()
            androidx.compose.material3.internal.InputPhase r1 = (androidx.compose.material3.internal.InputPhase) r1
            r2 = 1435837472(0x55952420, float:2.0497799E13)
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r5 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:386)"
            if (r3 == 0) goto L115
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r14, r5)
        L115:
            int[] r3 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 == r3) goto L133
            r3 = 2
            if (r1 == r3) goto L12f
            r7 = 3
            if (r1 != r7) goto L129
        L126:
            r1 = r16
            goto L136
        L129:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L12f:
            r7 = 3
            if (r29 == 0) goto L134
            goto L126
        L133:
            r7 = 3
        L134:
            r1 = r17
        L136:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L13f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L13f:
            r31.endReplaceGroup()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object r3 = r11.getTargetState()
            androidx.compose.material3.internal.InputPhase r3 = (androidx.compose.material3.internal.InputPhase) r3
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r12)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L15b
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r14, r5)
        L15b:
            int[] r2 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto L177
            r3 = 2
            if (r2 == r3) goto L174
            if (r2 != r7) goto L16e
        L16b:
            r2 = r16
            goto L179
        L16e:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L174:
            if (r29 == 0) goto L177
            goto L16b
        L177:
            r2 = r17
        L179:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L182
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L182:
            r31.endReplaceGroup()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            androidx.compose.animation.core.Transition$Segment r3 = r11.getSegment()
            java.lang.Object r0 = r0.invoke(r3, r8, r10)
            r3 = r0
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            java.lang.String r5 = "PlaceholderOpacity"
            r0 = r11
            r6 = r31
            r7 = r19
            androidx.compose.runtime.State r20 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1 r0 = androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1.INSTANCE
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r1 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r13)
            kotlin.jvm.internal.FloatCompanionObject r1 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r15)
            java.lang.Object r1 = r11.getCurrentState()
            androidx.compose.material3.internal.InputPhase r1 = (androidx.compose.material3.internal.InputPhase) r1
            r2 = 1128033978(0x433c6eba, float:188.43253)
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r5 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:398)"
            if (r3 == 0) goto L1d5
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r14, r5)
        L1d5:
            int[] r3 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 == r3) goto L1f3
            r3 = 2
            if (r1 == r3) goto L1ed
            r3 = 3
            if (r1 != r3) goto L1e7
            goto L1f4
        L1e7:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L1ed:
            r3 = 3
            if (r29 == 0) goto L1f4
            r1 = r16
            goto L1f6
        L1f3:
            r3 = 3
        L1f4:
            r1 = r17
        L1f6:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L1ff
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ff:
            r31.endReplaceGroup()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object r6 = r11.getTargetState()
            androidx.compose.material3.internal.InputPhase r6 = (androidx.compose.material3.internal.InputPhase) r6
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r12)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L21b
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r14, r5)
        L21b:
            int[] r2 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r5 = r6.ordinal()
            r2 = r2[r5]
            r5 = 1
            if (r2 == r5) goto L235
            r5 = 2
            if (r2 == r5) goto L232
            if (r2 != r3) goto L22c
            goto L235
        L22c:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L232:
            if (r29 == 0) goto L235
            goto L237
        L235:
            r16 = r17
        L237:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L240
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L240:
            r31.endReplaceGroup()
            java.lang.Float r2 = java.lang.Float.valueOf(r16)
            androidx.compose.animation.core.Transition$Segment r3 = r11.getSegment()
            java.lang.Object r0 = r0.invoke(r3, r8, r10)
            r3 = r0
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            java.lang.String r5 = "PrefixSuffixOpacity"
            r0 = r11
            r6 = r31
            r7 = r19
            androidx.compose.runtime.State r13 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1 r0 = androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1.INSTANCE
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r1 = -1939694975(0xffffffff8c629a81, float:-1.7456901E-31)
            java.lang.String r2 = "CC(animateColor)P(2)68@3220L31,69@3287L70,73@3370L70:Transition.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r2)
            java.lang.Object r1 = r11.getTargetState()
            androidx.compose.material3.internal.InputPhase r1 = (androidx.compose.material3.internal.InputPhase) r1
            r2 = -107432127(0xfffffffff998b741, float:-9.911824E34)
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r4 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)"
            if (r3 == 0) goto L289
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r14, r4)
        L289:
            int[] r3 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 != r3) goto L297
            r5 = r23
            goto L299
        L297:
            r5 = r25
        L299:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2a2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2a2:
            r31.endReplaceGroup()
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = androidx.compose.ui.graphics.Color.m3844getColorSpaceimpl(r5)
            r3 = 1918408083(0x72589593, float:4.2898935E30)
            java.lang.String r5 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r3, r5)
            boolean r3 = r8.changed(r1)
            java.lang.Object r5 = r31.rememberedValue()
            if (r3 != 0) goto L2c3
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto L2d3
        L2c3:
            androidx.compose.ui.graphics.Color$Companion r3 = androidx.compose.ui.graphics.Color.Companion
            kotlin.jvm.functions.Function1 r3 = androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(r3)
            java.lang.Object r1 = r3.invoke(r1)
            r5 = r1
            androidx.compose.animation.core.TwoWayConverter r5 = (androidx.compose.animation.core.TwoWayConverter) r5
            r8.updateRememberedValue(r5)
        L2d3:
            androidx.compose.animation.core.TwoWayConverter r5 = (androidx.compose.animation.core.TwoWayConverter) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            r1 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r15)
            java.lang.Object r1 = r11.getCurrentState()
            androidx.compose.material3.internal.InputPhase r1 = (androidx.compose.material3.internal.InputPhase) r1
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L2f3
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r14, r4)
        L2f3:
            int[] r3 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 != r3) goto L301
            r6 = r23
            goto L303
        L301:
            r6 = r25
        L303:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L30c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L30c:
            r31.endReplaceGroup()
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r6)
            java.lang.Object r3 = r11.getTargetState()
            androidx.compose.material3.internal.InputPhase r3 = (androidx.compose.material3.internal.InputPhase) r3
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r12)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L328
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r14, r4)
        L328:
            int[] r2 = androidx.compose.material3.internal.TextFieldImplKt.WhenMappings.$EnumSwitchMapping$1
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 != r3) goto L336
            r2 = r23
            goto L338
        L336:
            r2 = r25
        L338:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L341
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L341:
            r31.endReplaceGroup()
            androidx.compose.ui.graphics.Color r2 = androidx.compose.ui.graphics.Color.m3830boximpl(r2)
            androidx.compose.animation.core.Transition$Segment r3 = r11.getSegment()
            java.lang.Object r0 = r0.invoke(r3, r8, r10)
            r3 = r0
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            java.lang.String r6 = "LabelTextStyleColor"
            r0 = r11
            r4 = r5
            r5 = r6
            r6 = r31
            r7 = r19
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelContentColor$1 r1 = androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelContentColor$1.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            r2 = -1939694975(0xffffffff8c629a81, float:-1.7456901E-31)
            java.lang.String r3 = "CC(animateColor)P(2)68@3220L31,69@3287L70,73@3370L70:Transition.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r3)
            java.lang.Object r2 = r11.getTargetState()
            androidx.compose.material3.internal.InputPhase r2 = (androidx.compose.material3.internal.InputPhase) r2
            r2 = 1023351670(0x3cff1b76, float:0.031141024)
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r4 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)"
            if (r3 == 0) goto L38c
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r14, r4)
        L38c:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L395
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L395:
            r31.endReplaceGroup()
            androidx.compose.ui.graphics.colorspace.ColorSpace r3 = androidx.compose.ui.graphics.Color.m3844getColorSpaceimpl(r27)
            r5 = 1918408083(0x72589593, float:4.2898935E30)
            java.lang.String r6 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r5, r6)
            boolean r5 = r8.changed(r3)
            java.lang.Object r6 = r31.rememberedValue()
            if (r5 != 0) goto L3b6
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L3c6
        L3b6:
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            kotlin.jvm.functions.Function1 r5 = androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(r5)
            java.lang.Object r3 = r5.invoke(r3)
            r6 = r3
            androidx.compose.animation.core.TwoWayConverter r6 = (androidx.compose.animation.core.TwoWayConverter) r6
            r8.updateRememberedValue(r6)
        L3c6:
            r3 = r6
            androidx.compose.animation.core.TwoWayConverter r3 = (androidx.compose.animation.core.TwoWayConverter) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            r5 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r5, r15)
            java.lang.Object r5 = r11.getCurrentState()
            androidx.compose.material3.internal.InputPhase r5 = (androidx.compose.material3.internal.InputPhase) r5
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r12)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L3e7
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r14, r4)
        L3e7:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L3f0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3f0:
            r31.endReplaceGroup()
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r27)
            java.lang.Object r6 = r11.getTargetState()
            androidx.compose.material3.internal.InputPhase r6 = (androidx.compose.material3.internal.InputPhase) r6
            r8.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r12)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L40c
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r14, r4)
        L40c:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L415
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L415:
            r31.endReplaceGroup()
            androidx.compose.ui.graphics.Color r2 = androidx.compose.ui.graphics.Color.m3830boximpl(r27)
            androidx.compose.animation.core.Transition$Segment r4 = r11.getSegment()
            java.lang.Object r1 = r1.invoke(r4, r8, r10)
            androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
            java.lang.String r4 = "LabelContentColor"
            r22 = r11
            r23 = r5
            r24 = r2
            r25 = r1
            r26 = r3
            r27 = r4
            r28 = r31
            r29 = r19
            androidx.compose.runtime.State r1 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r22, r23, r24, r25, r26, r27, r28, r29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            r2 = 458752(0x70000, float:6.42848E-40)
            r2 = r32 & r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r22 = r30
            r23 = r21
            r24 = r0
            r25 = r1
            r26 = r20
            r27 = r13
            r29 = r2
            r22.invoke(r23, r24, r25, r26, r27, r28, r29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            return
    }

    /* renamed from: access$Decoration-3J-VO9M  reason: not valid java name */
    public static final /* synthetic */ void m2660access$Decoration3JVO9M(long r0, androidx.compose.ui.text.TextStyle r2, kotlin.jvm.functions.Function2 r3, androidx.compose.runtime.Composer r4, int r5) {
            m2657Decoration3JVO9M(r0, r2, r3, r4, r5)
            return
    }

    /* renamed from: access$Decoration-Iv8Zu3U  reason: not valid java name */
    public static final /* synthetic */ void m2661access$DecorationIv8Zu3U(long r0, kotlin.jvm.functions.Function2 r2, androidx.compose.runtime.Composer r3, int r4) {
            m2658DecorationIv8Zu3U(r0, r2, r3, r4)
            return
    }

    /* renamed from: animateBorderStrokeAsState-NuRrP5Q  reason: not valid java name */
    public static final androidx.compose.runtime.State<androidx.compose.foundation.BorderStroke> m2662animateBorderStrokeAsStateNuRrP5Q(boolean r16, boolean r17, boolean r18, androidx.compose.material3.TextFieldColors r19, float r20, float r21, androidx.compose.runtime.Composer r22, int r23) {
            r0 = r16
            r1 = r18
            r10 = r22
            r11 = r23
            java.lang.String r2 = "C(animateBorderStrokeAsState)P(1,4,2!1,3:c#ui.unit.Dp,5:c#ui.unit.Dp)458@18252L73:TextFieldImpl.kt#mqatfk"
            r3 = 2047013045(0x7a02f0b5, float:1.6997018E35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r3, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1c
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.internal.animateBorderStrokeAsState (TextFieldImpl.kt:441)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r11, r2, r4)
        L1c:
            r2 = r17
            r3 = r19
            long r2 = r3.m2335indicatorColorXeAY9LY$material3_release(r0, r2, r1)
            r12 = 6
            r13 = 150(0x96, float:2.1E-43)
            r14 = 0
            r15 = 0
            if (r0 == 0) goto L4c
            r4 = 1023053998(0x3cfa90ae, float:0.030586567)
            r10.startReplaceGroup(r4)
            java.lang.String r4 = "445@17754L84"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r4)
            androidx.compose.animation.core.TweenSpec r4 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r13, r15, r14, r12, r14)
            androidx.compose.animation.core.AnimationSpec r4 = (androidx.compose.animation.core.AnimationSpec) r4
            r8 = 48
            r9 = 12
            r5 = 0
            r6 = 0
            r7 = r22
            androidx.compose.runtime.State r2 = androidx.compose.animation.SingleValueAnimationKt.m114animateColorAsStateeuL9pac(r2, r4, r5, r6, r7, r8, r9)
            r22.endReplaceGroup()
            goto L62
        L4c:
            r4 = 1023165505(0x3cfc4441, float:0.030794265)
            r10.startReplaceGroup(r4)
            java.lang.String r4 = "447@17868L33"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r4)
            androidx.compose.ui.graphics.Color r2 = androidx.compose.ui.graphics.Color.m3830boximpl(r2)
            androidx.compose.runtime.State r2 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r2, r10, r15)
            r22.endReplaceGroup()
        L62:
            r7 = r2
            if (r0 == 0) goto L8d
            r0 = 1023269417(0x3cfdda29, float:0.030987816)
            r10.startReplaceGroup(r0)
            java.lang.String r0 = "453@18068L85"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            if (r1 == 0) goto L75
            r0 = r20
            goto L77
        L75:
            r0 = r21
        L77:
            androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r13, r15, r14, r12, r14)
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = 48
            r6 = 12
            r2 = 0
            r3 = 0
            r4 = r22
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.AnimateAsStateKt.m128animateDpAsStateAjpBEmI(r0, r1, r2, r3, r4, r5, r6)
            r22.endReplaceGroup()
            goto La7
        L8d:
            r0 = 1023478388(0x3d010a74, float:0.03150411)
            r10.startReplaceGroup(r0)
            java.lang.String r0 = "455@18183L46"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            androidx.compose.ui.unit.Dp r0 = androidx.compose.ui.unit.Dp.m6297boximpl(r21)
            int r1 = r11 >> 15
            r1 = r1 & 14
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r0, r10, r1)
            r22.endReplaceGroup()
        La7:
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.Dp r0 = (androidx.compose.ui.unit.Dp) r0
            float r0 = r0.m6313unboximpl()
            java.lang.Object r1 = r7.getValue()
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r1 = r1.m3850unboximpl()
            androidx.compose.foundation.BorderStroke r0 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r0, r1)
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r0, r10, r15)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lcc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lcc:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            return r0
    }

    public static final androidx.compose.ui.Modifier defaultErrorSemantics(androidx.compose.ui.Modifier r2, boolean r3, java.lang.String r4) {
            if (r3 == 0) goto L10
            androidx.compose.material3.internal.TextFieldImplKt$defaultErrorSemantics$1 r3 = new androidx.compose.material3.internal.TextFieldImplKt$defaultErrorSemantics$1
            r3.<init>(r4)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r4 = 1
            r0 = 0
            r1 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r2, r1, r3, r4, r0)
        L10:
            return r2
    }

    public static final float getHorizontalIconPadding() {
            float r0 = androidx.compose.material3.internal.TextFieldImplKt.HorizontalIconPadding
            return r0
    }

    public static final androidx.compose.ui.Modifier getIconDefaultSizeModifier() {
            androidx.compose.ui.Modifier r0 = androidx.compose.material3.internal.TextFieldImplKt.IconDefaultSizeModifier
            return r0
    }

    public static final java.lang.Object getLayoutId(androidx.compose.ui.layout.IntrinsicMeasurable r2) {
            java.lang.Object r2 = r2.getParentData()
            boolean r0 = r2 instanceof androidx.compose.ui.layout.LayoutIdParentData
            r1 = 0
            if (r0 == 0) goto Lc
            androidx.compose.ui.layout.LayoutIdParentData r2 = (androidx.compose.ui.layout.LayoutIdParentData) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L13
            java.lang.Object r1 = r2.getLayoutId()
        L13:
            return r1
    }

    public static final float getMinFocusedLabelLineHeight() {
            float r0 = androidx.compose.material3.internal.TextFieldImplKt.MinFocusedLabelLineHeight
            return r0
    }

    public static final float getMinSupportingTextLineHeight() {
            float r0 = androidx.compose.material3.internal.TextFieldImplKt.MinSupportingTextLineHeight
            return r0
    }

    public static final float getMinTextLineHeight() {
            float r0 = androidx.compose.material3.internal.TextFieldImplKt.MinTextLineHeight
            return r0
    }

    public static final float getPrefixSuffixTextPadding() {
            float r0 = androidx.compose.material3.internal.TextFieldImplKt.PrefixSuffixTextPadding
            return r0
    }

    public static final float getSupportingTopPadding() {
            float r0 = androidx.compose.material3.internal.TextFieldImplKt.SupportingTopPadding
            return r0
    }

    public static final float getTextFieldPadding() {
            float r0 = androidx.compose.material3.internal.TextFieldImplKt.TextFieldPadding
            return r0
    }

    public static final long getZeroConstraints() {
            long r0 = androidx.compose.material3.internal.TextFieldImplKt.ZeroConstraints
            return r0
    }

    public static final int heightOrZero(androidx.compose.ui.layout.Placeable r0) {
            if (r0 == 0) goto L7
            int r0 = r0.getHeight()
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    public static final androidx.compose.ui.Modifier textFieldBackground(androidx.compose.ui.Modifier r1, androidx.compose.ui.graphics.ColorProducer r2, androidx.compose.ui.graphics.Shape r3) {
            androidx.compose.material3.internal.TextFieldImplKt$textFieldBackground$1 r0 = new androidx.compose.material3.internal.TextFieldImplKt$textFieldBackground$1
            r0.<init>(r3, r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.draw.DrawModifierKt.drawWithCache(r1, r0)
            return r1
    }

    public static final int widthOrZero(androidx.compose.ui.layout.Placeable r0) {
            if (r0 == 0) goto L7
            int r0 = r0.getWidth()
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }
}
