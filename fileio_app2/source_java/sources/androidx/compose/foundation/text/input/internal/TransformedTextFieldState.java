package androidx.compose.foundation.text.input.internal;
/* compiled from: TransformedTextFieldState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u0000 ]2\u00020\u0001:\u0002]^B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0086@¢\u0006\u0002\u0010'J\u0006\u0010(\u001a\u00020!J,\u0010)\u001a\u00020!2\b\b\u0002\u0010*\u001a\u00020+2\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020!0-¢\u0006\u0002\b/H\u0086\bJ\u0013\u00100\u001a\u00020+2\b\u00101\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u00102\u001a\u000203H\u0016J \u00104\u001a\u00020!2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u0018\u0010;\u001a\u0002082\u0006\u0010<\u001a\u000208ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u001b\u0010;\u001a\u0002082\u0006\u0010?\u001a\u000203ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u0018\u0010B\u001a\u0002082\u0006\u0010<\u001a\u000208ø\u0001\u0000¢\u0006\u0004\bC\u0010>J\u001b\u0010B\u001a\u0002082\u0006\u0010?\u001a\u000203ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010AJ\u000e\u0010E\u001a\u00020!2\u0006\u0010F\u001a\u000203J\u0006\u0010G\u001a\u00020!J\u000e\u0010H\u001a\u00020!2\u0006\u0010I\u001a\u00020JJ\"\u0010K\u001a\u00020!2\u0006\u0010I\u001a\u00020J2\b\b\u0002\u0010L\u001a\u00020+2\b\b\u0002\u0010M\u001a\u00020NJ4\u0010O\u001a\u00020!2\u0006\u0010I\u001a\u00020J2\u0006\u0010<\u001a\u0002082\b\b\u0002\u0010M\u001a\u00020N2\b\b\u0002\u0010*\u001a\u00020+ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ\u0006\u0010R\u001a\u00020!J\u0018\u0010S\u001a\u00020!2\u0006\u00107\u001a\u000208ø\u0001\u0000¢\u0006\u0004\bT\u0010UJ\u0018\u0010V\u001a\u00020!2\u0006\u0010W\u001a\u000208ø\u0001\u0000¢\u0006\u0004\bX\u0010UJ\b\u0010Y\u001a\u00020ZH\u0016J\u0006\u0010[\u001a\u00020!J\u0010\u0010\\\u001a\u00020!2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0011\u0010\u001e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006_"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "", "textFieldState", "Landroidx/compose/foundation/text/input/TextFieldState;", "inputTransformation", "Landroidx/compose/foundation/text/input/InputTransformation;", "codepointTransformation", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "outputTransformation", "Landroidx/compose/foundation/text/input/OutputTransformation;", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/internal/CodepointTransformation;Landroidx/compose/foundation/text/input/OutputTransformation;)V", "codepointTransformedText", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$TransformedText;", "outputText", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "getOutputText", "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "outputTransformedText", "<set-?>", "Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;", "selectionWedgeAffinity", "getSelectionWedgeAffinity", "()Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;", "setSelectionWedgeAffinity", "(Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;)V", "selectionWedgeAffinity$delegate", "Landroidx/compose/runtime/MutableState;", "untransformedText", "getUntransformedText", "visualText", "getVisualText", "collapseSelectionToEnd", "", "collapseSelectionToMax", "collectImeNotifications", "", "notifyImeListener", "Landroidx/compose/foundation/text/input/TextFieldState$NotifyImeListener;", "(Landroidx/compose/foundation/text/input/TextFieldState$NotifyImeListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSelectedText", "editUntransformedTextAsUser", "restartImeIfContentChanges", "", "block", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/internal/EditingBuffer;", "Lkotlin/ExtensionFunctionType;", "equals", "other", "hashCode", "", "highlightCharsIn", "type", "Landroidx/compose/foundation/text/input/TextHighlightType;", "transformedRange", "Landroidx/compose/ui/text/TextRange;", "highlightCharsIn-7RAjNK8", "(IJ)V", "mapFromTransformed", "range", "mapFromTransformed-GEjPoXI", "(J)J", "offset", "mapFromTransformed--jx7JFs", "(I)J", "mapToTransformed", "mapToTransformed-GEjPoXI", "mapToTransformed--jx7JFs", "placeCursorBeforeCharAt", "transformedOffset", "redo", "replaceAll", "newText", "", "replaceSelectedText", "clearComposition", "undoBehavior", "Landroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;", "replaceText", "replaceText-M8tDOmk", "(Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;Z)V", "selectAll", "selectCharsIn", "selectCharsIn-5zc-tL8", "(J)V", "selectUntransformedCharsIn", "untransformedRange", "selectUntransformedCharsIn-5zc-tL8", "toString", "", "undo", "update", "Companion", "TransformedText", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransformedTextFieldState {
    public static final int $stable = 0;
    private static final androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion Companion = null;
    private final androidx.compose.foundation.text.input.internal.CodepointTransformation codepointTransformation;
    private final androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText> codepointTransformedText;
    private androidx.compose.foundation.text.input.InputTransformation inputTransformation;
    private final androidx.compose.foundation.text.input.OutputTransformation outputTransformation;
    private final androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText> outputTransformedText;
    private final androidx.compose.runtime.MutableState selectionWedgeAffinity$delegate;
    private final androidx.compose.foundation.text.input.TextFieldState textFieldState;

    /* compiled from: TransformedTextFieldState.kt */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0003J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0003J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J.\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$Companion;", "", "()V", "calculateTransformedText", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$TransformedText;", "untransformedValue", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "outputTransformation", "Landroidx/compose/foundation/text/input/OutputTransformation;", "wedgeAffinity", "Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;", "codepointTransformation", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "mapFromTransformed", "Landroidx/compose/ui/text/TextRange;", "range", "mapping", "Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "mapFromTransformed-xdX6-G0", "(JLandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;)J", "mapToTransformed", "mapToTransformed-XGyztTk", "(JLandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Companion {

        /* compiled from: TransformedTextFieldState.kt */
        @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    androidx.compose.foundation.text.input.internal.WedgeAffinity[] r0 = androidx.compose.foundation.text.input.internal.WedgeAffinity.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.compose.foundation.text.input.internal.WedgeAffinity r1 = androidx.compose.foundation.text.input.internal.WedgeAffinity.Start     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    androidx.compose.foundation.text.input.internal.WedgeAffinity r1 = androidx.compose.foundation.text.input.internal.WedgeAffinity.End     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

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

        public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText access$calculateTransformedText(androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion r0, androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.OutputTransformation r2, androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r3) {
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = r0.calculateTransformedText(r1, r2, r3)
                return r0
        }

        public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText access$calculateTransformedText(androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion r0, androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.internal.CodepointTransformation r2, androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r3) {
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = r0.calculateTransformedText(r1, r2, r3)
                return r0
        }

        /* renamed from: access$mapFromTransformed-xdX6-G0  reason: not valid java name */
        public static final /* synthetic */ long m1235access$mapFromTransformedxdX6G0(androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion r0, long r1, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r3) {
                long r0 = r0.m1237mapFromTransformedxdX6G0(r1, r3)
                return r0
        }

        /* renamed from: access$mapToTransformed-XGyztTk  reason: not valid java name */
        public static final /* synthetic */ long m1236access$mapToTransformedXGyztTk(androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion r0, long r1, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r3, androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r4) {
                long r0 = r0.m1238mapToTransformedXGyztTk(r1, r3, r4)
                return r0
        }

        @kotlin.jvm.JvmStatic
        private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText calculateTransformedText(androidx.compose.foundation.text.input.TextFieldCharSequence r10, androidx.compose.foundation.text.input.OutputTransformation r11, androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r12) {
                r9 = this;
                androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r7 = new androidx.compose.foundation.text.input.internal.OffsetMappingCalculator
                r7.<init>()
                androidx.compose.foundation.text.input.TextFieldBuffer r8 = new androidx.compose.foundation.text.input.TextFieldBuffer
                r5 = 6
                r6 = 0
                r2 = 0
                r3 = 0
                r0 = r8
                r1 = r10
                r4 = r7
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r11.transformOutput(r8)
                androidx.compose.foundation.text.input.TextFieldBuffer$ChangeList r11 = r8.getChanges()
                int r11 = r11.getChangeCount()
                r0 = 0
                if (r11 != 0) goto L20
                return r0
            L20:
                long r1 = r10.m1108getSelectiond9O1mEE()
                long r1 = r9.m1238mapToTransformedXGyztTk(r1, r7, r12)
                androidx.compose.ui.text.TextRange r10 = r10.m1107getCompositionMzsxiRA()
                if (r10 == 0) goto L3e
                long r10 = r10.m5788unboximpl()
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r0 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getCompanion$p()
                long r10 = r0.m1238mapToTransformedXGyztTk(r10, r7, r12)
                androidx.compose.ui.text.TextRange r0 = androidx.compose.ui.text.TextRange.m5772boximpl(r10)
            L3e:
                androidx.compose.foundation.text.input.TextFieldCharSequence r10 = r8.m1104toTextFieldCharSequenceudt6zUU$foundation_release(r1, r0)
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r11 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText
                r11.<init>(r10, r7)
                return r11
        }

        @kotlin.jvm.JvmStatic
        private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText calculateTransformedText(androidx.compose.foundation.text.input.TextFieldCharSequence r10, androidx.compose.foundation.text.input.internal.CodepointTransformation r11, androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r12) {
                r9 = this;
                androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r0 = new androidx.compose.foundation.text.input.internal.OffsetMappingCalculator
                r0.<init>()
                java.lang.CharSequence r2 = androidx.compose.foundation.text.input.internal.CodepointTransformationKt.toVisualText(r10, r11, r0)
                r11 = 0
                if (r2 != r10) goto Ld
                return r11
            Ld:
                long r3 = r10.m1108getSelectiond9O1mEE()
                long r3 = r9.m1238mapToTransformedXGyztTk(r3, r0, r12)
                androidx.compose.ui.text.TextRange r10 = r10.m1107getCompositionMzsxiRA()
                if (r10 == 0) goto L2d
                long r10 = r10.m5788unboximpl()
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r1 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getCompanion$p()
                long r10 = r1.m1238mapToTransformedXGyztTk(r10, r0, r12)
                androidx.compose.ui.text.TextRange r10 = androidx.compose.ui.text.TextRange.m5772boximpl(r10)
                r5 = r10
                goto L2e
            L2d:
                r5 = r11
            L2e:
                androidx.compose.foundation.text.input.TextFieldCharSequence r10 = new androidx.compose.foundation.text.input.TextFieldCharSequence
                r6 = 0
                r7 = 8
                r8 = 0
                r1 = r10
                r1.<init>(r2, r3, r5, r6, r7, r8)
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r11 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText
                r11.<init>(r10, r0)
                return r11
        }

        @kotlin.jvm.JvmStatic
        /* renamed from: mapFromTransformed-xdX6-G0  reason: not valid java name */
        private final long m1237mapFromTransformedxdX6G0(long r6, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r8) {
                r5 = this;
                int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r6)
                long r0 = r8.m1179mapFromDestjx7JFs(r0)
                boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r6)
                if (r2 == 0) goto L10
                r2 = r0
                goto L18
            L10:
                int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r6)
                long r2 = r8.m1179mapFromDestjx7JFs(r2)
            L18:
                int r8 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
                int r4 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
                int r8 = java.lang.Math.min(r8, r4)
                int r0 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
                int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
                int r0 = java.lang.Math.max(r0, r1)
                boolean r6 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r6)
                if (r6 == 0) goto L3b
                long r6 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r8)
                goto L3f
            L3b:
                long r6 = androidx.compose.ui.text.TextRangeKt.TextRange(r8, r0)
            L3f:
                return r6
        }

        @kotlin.jvm.JvmStatic
        /* renamed from: mapToTransformed-XGyztTk  reason: not valid java name */
        private final long m1238mapToTransformedXGyztTk(long r6, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r8, androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r9) {
                r5 = this;
                int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r6)
                long r0 = r8.m1180mapFromSourcejx7JFs(r0)
                boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r6)
                if (r2 == 0) goto L10
                r2 = r0
                goto L18
            L10:
                int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r6)
                long r2 = r8.m1180mapFromSourcejx7JFs(r2)
            L18:
                int r8 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
                int r4 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
                int r8 = java.lang.Math.min(r8, r4)
                int r0 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
                int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
                int r0 = java.lang.Math.max(r0, r1)
                boolean r1 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r6)
                if (r1 == 0) goto L3b
                long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r8)
                goto L3f
            L3b:
                long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r8, r0)
            L3f:
                boolean r6 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r6)
                if (r6 == 0) goto L7f
                boolean r6 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
                if (r6 != 0) goto L7f
                if (r9 == 0) goto L52
                androidx.compose.foundation.text.input.internal.WedgeAffinity r6 = r9.getStartAffinity()
                goto L53
            L52:
                r6 = 0
            L53:
                r7 = -1
                if (r6 != 0) goto L58
                r6 = r7
                goto L60
            L58:
                int[] r8 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.WhenMappings.$EnumSwitchMapping$0
                int r6 = r6.ordinal()
                r6 = r8[r6]
            L60:
                if (r6 == r7) goto L7f
                r7 = 1
                if (r6 == r7) goto L77
                r7 = 2
                if (r6 != r7) goto L71
                int r6 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
                long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r6)
                goto L7f
            L71:
                kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
                r6.<init>()
                throw r6
            L77:
                int r6 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
                long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r6)
            L7f:
                return r0
        }

        /* renamed from: mapToTransformed-XGyztTk$default  reason: not valid java name */
        static /* synthetic */ long m1239mapToTransformedXGyztTk$default(androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion r0, long r1, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r3, androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r4, int r5, java.lang.Object r6) {
                r5 = r5 & 4
                if (r5 == 0) goto L5
                r4 = 0
            L5:
                long r0 = r0.m1238mapToTransformedXGyztTk(r1, r3, r4)
                return r0
        }
    }

    /* compiled from: TransformedTextFieldState.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$TransformedText;", "", "text", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "offsetMapping", "Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;)V", "getOffsetMapping", "()Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "getText", "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class TransformedText {
        private final androidx.compose.foundation.text.input.internal.OffsetMappingCalculator offsetMapping;
        private final androidx.compose.foundation.text.input.TextFieldCharSequence text;

        public TransformedText(androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r2) {
                r0 = this;
                r0.<init>()
                r0.text = r1
                r0.offsetMapping = r2
                return
        }

        public static /* synthetic */ androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText copy$default(androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText r0, androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r0.text
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r2 = r0.offsetMapping
            Lc:
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = r0.copy(r1, r2)
                return r0
        }

        public final androidx.compose.foundation.text.input.TextFieldCharSequence component1() {
                r1 = this;
                androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r1.text
                return r0
        }

        public final androidx.compose.foundation.text.input.internal.OffsetMappingCalculator component2() {
                r1 = this;
                androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r0 = r1.offsetMapping
                return r0
        }

        public final androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText copy(androidx.compose.foundation.text.input.TextFieldCharSequence r2, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r3) {
                r1 = this;
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r5 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r5
                androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r4.text
                androidx.compose.foundation.text.input.TextFieldCharSequence r3 = r5.text
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r1 = r4.offsetMapping
                androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r5 = r5.offsetMapping
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final androidx.compose.foundation.text.input.internal.OffsetMappingCalculator getOffsetMapping() {
                r1 = this;
                androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r0 = r1.offsetMapping
                return r0
        }

        public final androidx.compose.foundation.text.input.TextFieldCharSequence getText() {
                r1 = this;
                androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r1.text
                return r0
        }

        public int hashCode() {
                r2 = this;
                androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r2.text
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r1 = r2.offsetMapping
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "TransformedText(text="
                r0.<init>(r1)
                androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r2.text
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", offsetMapping="
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r1 = r2.offsetMapping
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r0 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion = r0
            return
    }

    public TransformedTextFieldState(androidx.compose.foundation.text.input.TextFieldState r1, androidx.compose.foundation.text.input.InputTransformation r2, androidx.compose.foundation.text.input.internal.CodepointTransformation r3, androidx.compose.foundation.text.input.OutputTransformation r4) {
            r0 = this;
            r0.<init>()
            r0.textFieldState = r1
            r0.inputTransformation = r2
            r0.codepointTransformation = r3
            r0.outputTransformation = r4
            r1 = 0
            if (r4 == 0) goto L1a
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$outputTransformedText$1$1 r2 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$outputTransformedText$1$1
            r2.<init>(r0, r4)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.State r2 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r2)
            goto L1b
        L1a:
            r2 = r1
        L1b:
            r0.outputTransformedText = r2
            if (r3 == 0) goto L2b
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$codepointTransformedText$1$1 r2 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$codepointTransformedText$1$1
            r2.<init>(r0, r3)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.State r2 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r2)
            goto L2c
        L2b:
            r2 = r1
        L2c:
            r0.codepointTransformedText = r2
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r2 = new androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity
            androidx.compose.foundation.text.input.internal.WedgeAffinity r3 = androidx.compose.foundation.text.input.internal.WedgeAffinity.Start
            r2.<init>(r3)
            r3 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r1, r3, r1)
            r0.selectionWedgeAffinity$delegate = r1
            return
    }

    public /* synthetic */ TransformedTextFieldState(androidx.compose.foundation.text.input.TextFieldState r2, androidx.compose.foundation.text.input.InputTransformation r3, androidx.compose.foundation.text.input.internal.CodepointTransformation r4, androidx.compose.foundation.text.input.OutputTransformation r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r1 = this;
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r7 = r6 & 4
            if (r7 == 0) goto Lb
            r4 = r0
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L10
            r5 = r0
        L10:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion access$getCompanion$p() {
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r0 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.InputTransformation access$getInputTransformation$p(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0) {
            androidx.compose.foundation.text.input.InputTransformation r0 = r0.inputTransformation
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.State access$getOutputTransformedText$p(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0) {
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r0 = r0.outputTransformedText
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.TextFieldState access$getTextFieldState$p(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0) {
            androidx.compose.foundation.text.input.TextFieldState r0 = r0.textFieldState
            return r0
    }

    @kotlin.jvm.JvmStatic
    private static final androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText calculateTransformedText(androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.OutputTransformation r2, androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r3) {
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r0 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r1 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.access$calculateTransformedText(r0, r1, r2, r3)
            return r1
    }

    @kotlin.jvm.JvmStatic
    private static final androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText calculateTransformedText(androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.internal.CodepointTransformation r2, androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r3) {
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r0 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r1 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.access$calculateTransformedText(r0, r1, r2, r3)
            return r1
    }

    public static /* synthetic */ void editUntransformedTextAsUser$default(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1, boolean r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto L5
            r2 = r5
        L5:
            androidx.compose.foundation.text.input.TextFieldState r4 = access$getTextFieldState$p(r1)
            androidx.compose.foundation.text.input.InputTransformation r1 = access$getInputTransformation$p(r1)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r5 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r4.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = r0.getChangeTracker()
            r0.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r4.getMainBuffer$foundation_release()
            r3.invoke(r0)
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r4, r1, r2, r5)
            return
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: mapFromTransformed-xdX6-G0  reason: not valid java name */
    private static final long m1224mapFromTransformedxdX6G0(long r1, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r3) {
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r0 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            long r1 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.m1235access$mapFromTransformedxdX6G0(r0, r1, r3)
            return r1
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: mapToTransformed-XGyztTk  reason: not valid java name */
    private static final long m1225mapToTransformedXGyztTk(long r1, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r3, androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r4) {
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r0 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            long r1 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.m1236access$mapToTransformedXGyztTk(r0, r1, r3, r4)
            return r1
    }

    public static /* synthetic */ void replaceSelectedText$default(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0, java.lang.CharSequence r1, boolean r2, androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto Lb
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r3 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
        Lb:
            r0.replaceSelectedText(r1, r2, r3)
            return
    }

    /* renamed from: replaceText-M8tDOmk$default  reason: not valid java name */
    public static /* synthetic */ void m1226replaceTextM8tDOmk$default(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r6, java.lang.CharSequence r7, long r8, androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r10, boolean r11, int r12, java.lang.Object r13) {
            r13 = r12 & 4
            if (r13 == 0) goto L6
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r10 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
        L6:
            r4 = r10
            r10 = r12 & 8
            if (r10 == 0) goto Lc
            r11 = 1
        Lc:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r0.m1232replaceTextM8tDOmk(r1, r2, r4, r5)
            return
    }

    public final void collapseSelectionToEnd() {
            r7 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r7.textFieldState
            androidx.compose.foundation.text.input.InputTransformation r1 = r7.inputTransformation
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r3.getChangeTracker()
            r3.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            long r4 = r3.m1142getSelectiond9O1mEE()
            int r4 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r4)
            long r5 = r3.m1142getSelectiond9O1mEE()
            int r5 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
            r3.setSelection(r4, r5)
            r3 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r3, r2)
            return
    }

    public final void collapseSelectionToMax() {
            r7 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r7.textFieldState
            androidx.compose.foundation.text.input.InputTransformation r1 = r7.inputTransformation
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r3.getChangeTracker()
            r3.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            long r4 = r3.m1142getSelectiond9O1mEE()
            int r4 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r4)
            long r5 = r3.m1142getSelectiond9O1mEE()
            int r5 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r5)
            r3.setSelection(r4, r5)
            r3 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r3, r2)
            return
    }

    public final java.lang.Object collectImeNotifications(androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$1 r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$1 r0 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2e:
            java.lang.Object r5 = r0.L$1
            androidx.compose.foundation.text.input.TextFieldState$NotifyImeListener r5 = (androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener) r5
            java.lang.Object r5 = r0.L$0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L75
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            kotlinx.coroutines.CancellableContinuationImpl r6 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r6.<init>(r2, r3)
            r6.initCancellability()
            r2 = r6
            kotlinx.coroutines.CancellableContinuation r2 = (kotlinx.coroutines.CancellableContinuation) r2
            androidx.compose.foundation.text.input.TextFieldState r3 = access$getTextFieldState$p(r4)
            r3.addNotifyImeListener$foundation_release(r5)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$2$1 r3 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$2$1
            r3.<init>(r4, r5)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2.invokeOnCancellation(r3)
            java.lang.Object r5 = r6.getResult()
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L72
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L72:
            if (r5 != r1) goto L75
            return r1
        L75:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
    }

    public final void deleteSelectedText() {
            r7 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r7.textFieldState
            androidx.compose.foundation.text.input.InputTransformation r1 = r7.inputTransformation
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.NeverMerge
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r3.getChangeTracker()
            r3.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            long r4 = r3.m1142getSelectiond9O1mEE()
            int r4 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r4)
            long r5 = r3.m1142getSelectiond9O1mEE()
            int r5 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r5)
            r3.delete(r4, r5)
            long r4 = r3.m1142getSelectiond9O1mEE()
            int r4 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r4)
            long r5 = r3.m1142getSelectiond9O1mEE()
            int r5 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r5)
            r3.setSelection(r4, r5)
            r3 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r3, r2)
            return
    }

    public final void editUntransformedTextAsUser(boolean r5, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.EditingBuffer, kotlin.Unit> r6) {
            r4 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = access$getTextFieldState$p(r4)
            androidx.compose.foundation.text.input.InputTransformation r1 = access$getInputTransformation$p(r4)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r3.getChangeTracker()
            r3.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            r6.invoke(r3)
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r5, r2)
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r4 = 1
            return r4
        L4:
            boolean r0 = r4 instanceof androidx.compose.foundation.text.input.internal.TransformedTextFieldState
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            androidx.compose.foundation.text.input.TextFieldState r0 = r3.textFieldState
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState) r4
            androidx.compose.foundation.text.input.TextFieldState r2 = r4.textFieldState
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L17
            return r1
        L17:
            androidx.compose.foundation.text.input.internal.CodepointTransformation r0 = r3.codepointTransformation
            androidx.compose.foundation.text.input.internal.CodepointTransformation r2 = r4.codepointTransformation
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L22
            return r1
        L22:
            androidx.compose.foundation.text.input.OutputTransformation r0 = r3.outputTransformation
            androidx.compose.foundation.text.input.OutputTransformation r4 = r4.outputTransformation
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            return r4
    }

    public final androidx.compose.foundation.text.input.TextFieldCharSequence getOutputText() {
            r1 = this;
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r0 = r1.outputTransformedText
            if (r0 == 0) goto L12
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r0
            if (r0 == 0) goto L12
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getText()
            if (r0 != 0) goto L16
        L12:
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r1.getUntransformedText()
        L16:
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity getSelectionWedgeAffinity() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.selectionWedgeAffinity$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r0 = (androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity) r0
            return r0
    }

    public final androidx.compose.foundation.text.input.TextFieldCharSequence getUntransformedText() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r1.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getValue$foundation_release()
            return r0
    }

    public final androidx.compose.foundation.text.input.TextFieldCharSequence getVisualText() {
            r1 = this;
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r0 = r1.codepointTransformedText
            if (r0 == 0) goto L12
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r0
            if (r0 == 0) goto L12
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getText()
            if (r0 != 0) goto L16
        L12:
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r1.getOutputText()
        L16:
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r3.textFieldState
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.internal.CodepointTransformation r1 = r3.codepointTransformation
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.OutputTransformation r1 = r3.outputTransformation
            if (r1 == 0) goto L1e
            int r2 = r1.hashCode()
        L1e:
            int r0 = r0 + r2
            return r0
    }

    /* renamed from: highlightCharsIn-7RAjNK8  reason: not valid java name */
    public final void m1227highlightCharsIn7RAjNK8(int r6, long r7) {
            r5 = this;
            long r7 = r5.m1229mapFromTransformedGEjPoXI(r7)
            androidx.compose.foundation.text.input.TextFieldState r0 = r5.textFieldState
            androidx.compose.foundation.text.input.InputTransformation r1 = r5.inputTransformation
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r3.getChangeTracker()
            r3.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            int r4 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r7)
            int r7 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r7)
            r3.m1143setHighlightK7f2yys(r6, r4, r7)
            r6 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r6, r2)
            return
    }

    /* renamed from: mapFromTransformed--jx7JFs  reason: not valid java name */
    public final long m1228mapFromTransformedjx7JFs(int r4) {
            r3 = this;
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r0 = r3.outputTransformedText
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r0
            if (r0 == 0) goto L12
            androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r0 = r0.getOffsetMapping()
            goto L13
        L12:
            r0 = r1
        L13:
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r2 = r3.codepointTransformedText
            if (r2 == 0) goto L23
            java.lang.Object r2 = r2.getValue()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r2 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r2
            if (r2 == 0) goto L23
            androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r1 = r2.getOffsetMapping()
        L23:
            if (r1 == 0) goto L2a
            long r1 = r1.m1179mapFromDestjx7JFs(r4)
            goto L2e
        L2a:
            long r1 = androidx.compose.ui.text.TextRangeKt.TextRange(r4)
        L2e:
            if (r0 == 0) goto L36
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r4 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            long r1 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.m1235access$mapFromTransformedxdX6G0(r4, r1, r0)
        L36:
            return r1
    }

    /* renamed from: mapFromTransformed-GEjPoXI  reason: not valid java name */
    public final long m1229mapFromTransformedGEjPoXI(long r4) {
            r3 = this;
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r0 = r3.outputTransformedText
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r0
            if (r0 == 0) goto L12
            androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r0 = r0.getOffsetMapping()
            goto L13
        L12:
            r0 = r1
        L13:
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r2 = r3.codepointTransformedText
            if (r2 == 0) goto L23
            java.lang.Object r2 = r2.getValue()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r2 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r2
            if (r2 == 0) goto L23
            androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r1 = r2.getOffsetMapping()
        L23:
            if (r1 == 0) goto L2b
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r2 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            long r4 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.m1235access$mapFromTransformedxdX6G0(r2, r4, r1)
        L2b:
            if (r0 == 0) goto L33
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r1 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            long r4 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.m1235access$mapFromTransformedxdX6G0(r1, r4, r0)
        L33:
            return r4
    }

    /* renamed from: mapToTransformed--jx7JFs  reason: not valid java name */
    public final long m1230mapToTransformedjx7JFs(int r5) {
            r4 = this;
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r0 = r4.outputTransformedText
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r0
            if (r0 == 0) goto L12
            androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r0 = r0.getOffsetMapping()
            goto L13
        L12:
            r0 = r1
        L13:
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r2 = r4.codepointTransformedText
            if (r2 == 0) goto L23
            java.lang.Object r2 = r2.getValue()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r2 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r2
            if (r2 == 0) goto L23
            androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r1 = r2.getOffsetMapping()
        L23:
            if (r0 == 0) goto L2a
            long r2 = r0.m1180mapFromSourcejx7JFs(r5)
            goto L2e
        L2a:
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r5)
        L2e:
            if (r1 == 0) goto L3a
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r5 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r0 = r4.getSelectionWedgeAffinity()
            long r2 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.m1236access$mapToTransformedXGyztTk(r5, r2, r1, r0)
        L3a:
            return r2
    }

    /* renamed from: mapToTransformed-GEjPoXI  reason: not valid java name */
    public final long m1231mapToTransformedGEjPoXI(long r10) {
            r9 = this;
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r0 = r9.outputTransformedText
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r0
            if (r0 == 0) goto L13
            androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r0 = r0.getOffsetMapping()
            r5 = r0
            goto L14
        L13:
            r5 = r1
        L14:
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r0 = r9.codepointTransformedText
            if (r0 == 0) goto L24
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.TransformedText) r0
            if (r0 == 0) goto L24
            androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r1 = r0.getOffsetMapping()
        L24:
            if (r5 == 0) goto L30
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r2 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r10
            long r10 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.m1239mapToTransformedXGyztTk$default(r2, r3, r5, r6, r7, r8)
        L30:
            if (r1 == 0) goto L3c
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$Companion r0 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r2 = r9.getSelectionWedgeAffinity()
            long r10 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.Companion.m1236access$mapToTransformedXGyztTk(r0, r10, r1, r2)
        L3c:
            return r10
    }

    public final void placeCursorBeforeCharAt(int r3) {
            r2 = this;
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r3)
            r2.m1233selectCharsIn5zctL8(r0)
            return
    }

    public final void redo() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r1.textFieldState
            androidx.compose.foundation.text.input.UndoState r0 = r0.getUndoState()
            r0.redo()
            return
    }

    public final void replaceAll(java.lang.CharSequence r6) {
            r5 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r5.textFieldState
            androidx.compose.foundation.text.input.InputTransformation r1 = r5.inputTransformation
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r3.getChangeTracker()
            r3.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.EditCommandKt.deleteAll(r3)
            java.lang.String r6 = r6.toString()
            r4 = 1
            androidx.compose.foundation.text.input.internal.EditCommandKt.commitText(r3, r6, r4)
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r4, r2)
            return
    }

    public final void replaceSelectedText(java.lang.CharSequence r7, boolean r8, androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r9) {
            r6 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r6.textFieldState
            androidx.compose.foundation.text.input.InputTransformation r1 = r6.inputTransformation
            androidx.compose.foundation.text.input.internal.EditingBuffer r2 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r2 = r2.getChangeTracker()
            r2.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r2 = r0.getMainBuffer$foundation_release()
            if (r8 == 0) goto L18
            r2.commitComposition()
        L18:
            long r3 = r2.m1142getSelectiond9O1mEE()
            int r8 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
            int r5 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r3)
            r2.replace(r8, r5, r7)
            int r8 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
            int r7 = r7.length()
            int r8 = r8 + r7
            r2.setSelection(r8, r8)
            r7 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r7, r9)
            return
    }

    /* renamed from: replaceText-M8tDOmk  reason: not valid java name */
    public final void m1232replaceTextM8tDOmk(java.lang.CharSequence r6, long r7, androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r9, boolean r10) {
            r5 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r5.textFieldState
            androidx.compose.foundation.text.input.InputTransformation r1 = r5.inputTransformation
            androidx.compose.foundation.text.input.internal.EditingBuffer r2 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r2 = r2.getChangeTracker()
            r2.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r2 = r0.getMainBuffer$foundation_release()
            long r7 = r5.m1229mapFromTransformedGEjPoXI(r7)
            int r3 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r7)
            int r4 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r7)
            r2.replace(r3, r4, r6)
            int r7 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r7)
            int r6 = r6.length()
            int r7 = r7 + r6
            r2.setSelection(r7, r7)
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r10, r9)
            return
    }

    public final void selectAll() {
            r6 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r6.textFieldState
            androidx.compose.foundation.text.input.InputTransformation r1 = r6.inputTransformation
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r3.getChangeTracker()
            r3.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            r4 = 0
            int r5 = r3.getLength()
            r3.setSelection(r4, r5)
            r3 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r3, r2)
            return
    }

    /* renamed from: selectCharsIn-5zc-tL8  reason: not valid java name */
    public final void m1233selectCharsIn5zctL8(long r1) {
            r0 = this;
            long r1 = r0.m1229mapFromTransformedGEjPoXI(r1)
            r0.m1234selectUntransformedCharsIn5zctL8(r1)
            return
    }

    /* renamed from: selectUntransformedCharsIn-5zc-tL8  reason: not valid java name */
    public final void m1234selectUntransformedCharsIn5zctL8(long r6) {
            r5 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r5.textFieldState
            androidx.compose.foundation.text.input.InputTransformation r1 = r5.inputTransformation
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r3.getChangeTracker()
            r3.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            int r4 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r6)
            int r6 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r6)
            r3.setSelection(r4, r6)
            r6 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r6, r2)
            return
    }

    public final void setSelectionWedgeAffinity(androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.selectionWedgeAffinity$delegate
            r0.setValue(r2)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransformedTextFieldState(textFieldState="
            r0.<init>(r1)
            androidx.compose.foundation.text.input.TextFieldState r1 = r2.textFieldState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", outputTransformation="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.OutputTransformation r1 = r2.outputTransformation
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", outputTransformedText="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r1 = r2.outputTransformedText
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", codepointTransformation="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.internal.CodepointTransformation r1 = r2.codepointTransformation
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", codepointTransformedText="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.TransformedTextFieldState$TransformedText> r1 = r2.codepointTransformedText
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", outputText=\""
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r2.getOutputText()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\", visualText=\""
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r2.getVisualText()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final void undo() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r1.textFieldState
            androidx.compose.foundation.text.input.UndoState r0 = r0.getUndoState()
            r0.undo()
            return
    }

    public final void update(androidx.compose.foundation.text.input.InputTransformation r1) {
            r0 = this;
            r0.inputTransformation = r1
            return
    }
}
