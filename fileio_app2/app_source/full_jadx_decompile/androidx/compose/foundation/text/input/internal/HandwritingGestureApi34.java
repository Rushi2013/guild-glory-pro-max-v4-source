package androidx.compose.foundation.text.input.internal;
/* compiled from: HandwritingGesture.android.kt */
@kotlin.Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J>\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00162\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J8\u0010\u0017\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0006H\u0003J&\u0010\u001e\u001a\u00020\n*\u00020\u001d2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 H\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J0\u0010#\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J\u001c\u0010#\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0003J0\u0010(\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J\u001c\u0010(\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020)2\u0006\u0010&\u001a\u00020'H\u0003J&\u0010*\u001a\u00020\n*\u00020\u001d2\u0006\u0010+\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003ø\u0001\u0000¢\u0006\u0004\b,\u0010-JA\u0010.\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010\u00192\b\u00100\u001a\u0004\u0018\u0001012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0002\b2J+\u0010.\u001a\u00020\u0004*\u00020\u001d2\u0006\u00103\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101H\u0001¢\u0006\u0002\b2J2\u00104\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u0002052\b\u00100\u001a\u0004\u0018\u0001012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J&\u00104\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u0002052\u0006\u0010&\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101H\u0003J:\u00106\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u0002072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u0001012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J&\u00106\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u0002072\u0006\u0010&\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101H\u0003J:\u00108\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u0002092\u0006\u0010\u000e\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u0001012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J&\u00108\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u0002092\u0006\u0010&\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101H\u0003J2\u0010:\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u00020;2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J\u001c\u0010:\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020;2\u0006\u0010&\u001a\u00020'H\u0003J2\u0010<\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u00020=2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J\u001c\u0010<\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020=2\u0006\u0010&\u001a\u00020'H\u0003J\u001e\u0010>\u001a\u00020\n*\u00020$2\u0006\u0010\u0005\u001a\u00020%2\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0003J\u001c\u0010>\u001a\u00020\n*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0003J\u001e\u0010?\u001a\u00020\n*\u00020$2\u0006\u0010\u0005\u001a\u00020)2\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0003J\u001c\u0010?\u001a\u00020\n*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020)2\u0006\u0010&\u001a\u00020'H\u0003J-\u0010@\u001a\u00020\u0011*\u00020$2\u0006\u0010\u0005\u001a\u00020A2\b\u0010/\u001a\u0004\u0018\u00010\u00192\b\u0010B\u001a\u0004\u0018\u00010CH\u0001¢\u0006\u0002\bDJ+\u0010@\u001a\u00020\u0011*\u00020\u001d2\u0006\u00103\u001a\u00020A2\u0006\u0010&\u001a\u00020'2\b\u0010B\u001a\u0004\u0018\u00010CH\u0001¢\u0006\u0002\bDJ\u001e\u0010E\u001a\u00020\n*\u00020$2\u0006\u0010\u0005\u001a\u00020;2\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0003J\u001c\u0010E\u001a\u00020\n*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020;2\u0006\u0010&\u001a\u00020'H\u0003J\u001e\u0010F\u001a\u00020\n*\u00020$2\u0006\u0010\u0005\u001a\u00020=2\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0003J\u001c\u0010F\u001a\u00020\n*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020=2\u0006\u0010&\u001a\u00020'H\u0003J\u0019\u0010G\u001a\u00020H*\u00020\u0004H\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bI\u0010J\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006K"}, d2 = {"Landroidx/compose/foundation/text/input/internal/HandwritingGestureApi34;", "", "()V", "fallbackOnLegacyTextField", "", "gesture", "Landroid/view/inputmethod/HandwritingGesture;", "editCommandConsumer", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/EditCommand;", "", "performDeletionOnLegacyTextField", "range", "Landroidx/compose/ui/text/TextRange;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "adjustRange", "", "performDeletionOnLegacyTextField-vJH6DeI", "(JLandroidx/compose/ui/text/AnnotatedString;ZLkotlin/jvm/functions/Function1;)V", "performInsertionOnLegacyTextField", "offset", "", "performSelectionOnLegacyTextField", "textSelectionManager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "performSelectionOnLegacyTextField-8ffj60Q", "(JLandroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function1;)V", "fallback", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "highlightRange", "type", "Landroidx/compose/foundation/text/input/TextHighlightType;", "highlightRange-XJREzCE", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;JI)V", "performDeleteGesture", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "Landroid/view/inputmethod/DeleteGesture;", "layoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "performDeleteRangeGesture", "Landroid/view/inputmethod/DeleteRangeGesture;", "performDeletion", "rangeInTransformedText", "performDeletion-Sb-Bc2M", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;JZ)V", "performHandwritingGesture", "textFieldSelectionManager", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "performHandwritingGesture$foundation_release", "handwritingGesture", "performInsertGesture", "Landroid/view/inputmethod/InsertGesture;", "performJoinOrSplitGesture", "Landroid/view/inputmethod/JoinOrSplitGesture;", "performRemoveSpaceGesture", "Landroid/view/inputmethod/RemoveSpaceGesture;", "performSelectGesture", "Landroid/view/inputmethod/SelectGesture;", "performSelectRangeGesture", "Landroid/view/inputmethod/SelectRangeGesture;", "previewDeleteGesture", "previewDeleteRangeGesture", "previewHandwritingGesture", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "cancellationSignal", "Landroid/os/CancellationSignal;", "previewHandwritingGesture$foundation_release", "previewSelectGesture", "previewSelectRangeGesture", "toTextGranularity", "Landroidx/compose/ui/text/TextGranularity;", "toTextGranularity-NUwxegE", "(I)I", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HandwritingGestureApi34 {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 INSTANCE = null;

    /* renamed from: $r8$lambda$8nr13tCGwbbQRzAr0zojfE-zSzU  reason: not valid java name */
    public static /* synthetic */ void m1147$r8$lambda$8nr13tCGwbbQRzAr0zojfEzSzU(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0) {
            previewHandwritingGesture$lambda$9(r0)
            return
    }

    public static /* synthetic */ void $r8$lambda$SyCjAwtO30unj_g9LamP0q_Tjjs(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0) {
            previewHandwritingGesture$lambda$1(r0)
            return
    }

    static {
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r0 = new androidx.compose.foundation.text.input.internal.HandwritingGestureApi34
            r0.<init>()
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE = r0
            return
    }

    private HandwritingGestureApi34() {
            r0 = this;
            r0.<init>()
            return
    }

    private final int fallback(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r7, android.view.inputmethod.HandwritingGesture r8) {
            r6 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getTextFieldState$p(r7)
            androidx.compose.foundation.text.input.InputTransformation r1 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getInputTransformation$p(r7)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r3.getChangeTracker()
            r3.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.getMainBuffer$foundation_release()
            r3.clearHighlight()
            r3 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r1, r3, r2)
            java.lang.String r8 = r8.getFallbackText()
            if (r8 != 0) goto L28
            r7 = 3
            return r7
        L28:
            r1 = r8
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r4 = 4
            r5 = 0
            r2 = 1
            r3 = 0
            r0 = r7
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.replaceSelectedText$default(r0, r1, r2, r3, r4, r5)
            r7 = 5
            return r7
    }

    private final int fallbackOnLegacyTextField(android.view.inputmethod.HandwritingGesture r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r4) {
            r2 = this;
            java.lang.String r3 = r3.getFallbackText()
            if (r3 != 0) goto L8
            r3 = 3
            return r3
        L8:
            androidx.compose.ui.text.input.CommitTextCommand r0 = new androidx.compose.ui.text.input.CommitTextCommand
            r1 = 1
            r0.<init>(r3, r1)
            r4.invoke(r0)
            r3 = 5
            return r3
    }

    /* renamed from: highlightRange-XJREzCE  reason: not valid java name */
    private final void m1148highlightRangeXJREzCE(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2, long r3, int r5) {
            r1 = this;
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r3)
            if (r0 == 0) goto L27
            androidx.compose.foundation.text.input.TextFieldState r3 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getTextFieldState$p(r2)
            androidx.compose.foundation.text.input.InputTransformation r2 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getInputTransformation$p(r2)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r4 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r5 = r3.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r5 = r5.getChangeTracker()
            r5.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r5 = r3.getMainBuffer$foundation_release()
            r5.clearHighlight()
            r5 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r3, r2, r5, r4)
            goto L2a
        L27:
            r2.m1227highlightCharsIn7RAjNK8(r5, r3)
        L2a:
            return
    }

    private final int performDeleteGesture(androidx.compose.foundation.text.LegacyTextFieldState r10, android.view.inputmethod.DeleteGesture r11, androidx.compose.ui.text.AnnotatedString r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r13) {
            r9 = this;
            int r0 = r11.getGranularity()
            int r0 = r9.m1152toTextGranularityNUwxegE(r0)
            android.graphics.RectF r1 = r11.getDeletionArea()
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r1)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r2 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r2 = r2.getContainsCenter()
            long r4 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1157access$getRangeForScreenRectOH9lIzo(r10, r1, r0, r2)
            boolean r10 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r4)
            if (r10 == 0) goto L29
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r10 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            android.view.inputmethod.HandwritingGesture r11 = (android.view.inputmethod.HandwritingGesture) r11
            int r10 = r10.fallbackOnLegacyTextField(r11, r13)
            return r10
        L29:
            androidx.compose.ui.text.TextGranularity$Companion r10 = androidx.compose.ui.text.TextGranularity.Companion
            int r10 = r10.m5749getWordDRrd7Zo()
            boolean r7 = androidx.compose.ui.text.TextGranularity.m5744equalsimpl0(r0, r10)
            r3 = r9
            r6 = r12
            r8 = r13
            r3.m1150performDeletionOnLegacyTextFieldvJH6DeI(r4, r6, r7, r8)
            r10 = 1
            return r10
    }

    private final int performDeleteGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4, android.view.inputmethod.DeleteGesture r5, androidx.compose.foundation.text.input.internal.TextLayoutState r6) {
            r3 = this;
            int r0 = r5.getGranularity()
            int r0 = r3.m1152toTextGranularityNUwxegE(r0)
            android.graphics.RectF r1 = r5.getDeletionArea()
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r1)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r2 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r2 = r2.getContainsCenter()
            long r1 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1158access$getRangeForScreenRectOH9lIzo(r6, r1, r0, r2)
            boolean r6 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r6 == 0) goto L29
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r6 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            android.view.inputmethod.HandwritingGesture r5 = (android.view.inputmethod.HandwritingGesture) r5
            int r4 = r6.fallback(r4, r5)
            return r4
        L29:
            androidx.compose.ui.text.TextGranularity$Companion r5 = androidx.compose.ui.text.TextGranularity.Companion
            int r5 = r5.m5749getWordDRrd7Zo()
            boolean r5 = androidx.compose.ui.text.TextGranularity.m5744equalsimpl0(r0, r5)
            r3.m1149performDeletionSbBc2M(r4, r1, r5)
            r4 = 1
            return r4
    }

    private final int performDeleteRangeGesture(androidx.compose.foundation.text.LegacyTextFieldState r11, android.view.inputmethod.DeleteRangeGesture r12, androidx.compose.ui.text.AnnotatedString r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r14) {
            r10 = this;
            int r0 = r12.getGranularity()
            int r0 = r10.m1152toTextGranularityNUwxegE(r0)
            android.graphics.RectF r1 = r12.getDeletionStartArea()
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r1)
            android.graphics.RectF r2 = r12.getDeletionEndArea()
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r2)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r3 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r3 = r3.getContainsCenter()
            long r5 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1159access$getRangeForScreenRectsO048IG0(r11, r1, r2, r0, r3)
            boolean r11 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r5)
            if (r11 == 0) goto L31
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r11 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            android.view.inputmethod.HandwritingGesture r12 = (android.view.inputmethod.HandwritingGesture) r12
            int r11 = r11.fallbackOnLegacyTextField(r12, r14)
            return r11
        L31:
            androidx.compose.ui.text.TextGranularity$Companion r11 = androidx.compose.ui.text.TextGranularity.Companion
            int r11 = r11.m5749getWordDRrd7Zo()
            boolean r8 = androidx.compose.ui.text.TextGranularity.m5744equalsimpl0(r0, r11)
            r4 = r10
            r7 = r13
            r9 = r14
            r4.m1150performDeletionOnLegacyTextFieldvJH6DeI(r5, r7, r8, r9)
            r11 = 1
            return r11
    }

    private final int performDeleteRangeGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5, android.view.inputmethod.DeleteRangeGesture r6, androidx.compose.foundation.text.input.internal.TextLayoutState r7) {
            r4 = this;
            int r0 = r6.getGranularity()
            int r0 = r4.m1152toTextGranularityNUwxegE(r0)
            android.graphics.RectF r1 = r6.getDeletionStartArea()
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r1)
            android.graphics.RectF r2 = r6.getDeletionEndArea()
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r2)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r3 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r3 = r3.getContainsCenter()
            long r1 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1160access$getRangeForScreenRectsO048IG0(r7, r1, r2, r0, r3)
            boolean r7 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r7 == 0) goto L31
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r7 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            android.view.inputmethod.HandwritingGesture r6 = (android.view.inputmethod.HandwritingGesture) r6
            int r5 = r7.fallback(r5, r6)
            return r5
        L31:
            androidx.compose.ui.text.TextGranularity$Companion r6 = androidx.compose.ui.text.TextGranularity.Companion
            int r6 = r6.m5749getWordDRrd7Zo()
            boolean r6 = androidx.compose.ui.text.TextGranularity.m5744equalsimpl0(r0, r6)
            r4.m1149performDeletionSbBc2M(r5, r1, r6)
            r5 = 1
            return r5
    }

    /* renamed from: performDeletion-Sb-Bc2M  reason: not valid java name */
    private final void m1149performDeletionSbBc2M(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r9, long r10, boolean r12) {
            r8 = this;
            if (r12 == 0) goto Lc
            androidx.compose.foundation.text.input.TextFieldCharSequence r12 = r9.getVisualText()
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            long r10 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1153access$adjustHandwritingDeleteGestureRange72CqOWE(r10, r12)
        Lc:
            r2 = r10
            java.lang.String r10 = ""
            r1 = r10
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r0 = r9
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r0, r1, r2, r4, r5, r6, r7)
            return
    }

    /* renamed from: performDeletionOnLegacyTextField-vJH6DeI  reason: not valid java name */
    private final void m1150performDeletionOnLegacyTextFieldvJH6DeI(long r3, androidx.compose.ui.text.AnnotatedString r5, boolean r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r7) {
            r2 = this;
            if (r6 == 0) goto L8
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            long r3 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1153access$adjustHandwritingDeleteGestureRange72CqOWE(r3, r5)
        L8:
            r5 = 2
            androidx.compose.ui.text.input.EditCommand[] r5 = new androidx.compose.ui.text.input.EditCommand[r5]
            androidx.compose.ui.text.input.SetSelectionCommand r6 = new androidx.compose.ui.text.input.SetSelectionCommand
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
            r6.<init>(r0, r1)
            r0 = 0
            r5[r0] = r6
            int r3 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r3)
            androidx.compose.ui.text.input.DeleteSurroundingTextCommand r4 = new androidx.compose.ui.text.input.DeleteSurroundingTextCommand
            r4.<init>(r3, r0)
            r3 = 1
            r5[r3] = r4
            androidx.compose.ui.text.input.EditCommand r3 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$compoundEditCommand(r5)
            r7.invoke(r3)
            return
    }

    private final int performInsertGesture(androidx.compose.foundation.text.LegacyTextFieldState r3, android.view.inputmethod.InsertGesture r4, androidx.compose.ui.platform.ViewConfiguration r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r6) {
            r2 = this;
            if (r5 != 0) goto L9
            android.view.inputmethod.HandwritingGesture r4 = (android.view.inputmethod.HandwritingGesture) r4
            int r3 = r2.fallbackOnLegacyTextField(r4, r6)
            return r3
        L9:
            android.graphics.PointF r0 = r4.getInsertionPoint()
            long r0 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$toOffset(r0)
            int r5 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1154access$getOffsetForHandwritingGestured4ec7I(r3, r0, r5)
            r0 = -1
            if (r5 == r0) goto L34
            androidx.compose.foundation.text.TextLayoutResultProxy r3 = r3.getLayoutResult()
            r0 = 1
            if (r3 == 0) goto L2c
            androidx.compose.ui.text.TextLayoutResult r3 = r3.getValue()
            if (r3 == 0) goto L2c
            boolean r3 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$isBiDiBoundary(r3, r5)
            if (r3 != r0) goto L2c
            goto L34
        L2c:
            java.lang.String r3 = r4.getTextToInsert()
            r2.performInsertionOnLegacyTextField(r5, r3, r6)
            return r0
        L34:
            android.view.inputmethod.HandwritingGesture r4 = (android.view.inputmethod.HandwritingGesture) r4
            int r3 = r2.fallbackOnLegacyTextField(r4, r6)
            return r3
    }

    private final int performInsertGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r9, android.view.inputmethod.InsertGesture r10, androidx.compose.foundation.text.input.internal.TextLayoutState r11, androidx.compose.ui.platform.ViewConfiguration r12) {
            r8 = this;
            android.graphics.PointF r0 = r10.getInsertionPoint()
            long r0 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$toOffset(r0)
            int r11 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1155access$getOffsetForHandwritingGestured4ec7I(r11, r0, r12)
            r12 = -1
            if (r11 != r12) goto L16
            android.view.inputmethod.HandwritingGesture r10 = (android.view.inputmethod.HandwritingGesture) r10
            int r9 = r8.fallback(r9, r10)
            return r9
        L16:
            java.lang.String r10 = r10.getTextToInsert()
            r1 = r10
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r11)
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r0 = r9
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r0, r1, r2, r4, r5, r6, r7)
            r9 = 1
            return r9
    }

    private final void performInsertionOnLegacyTextField(int r3, java.lang.String r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r5) {
            r2 = this;
            r0 = 2
            androidx.compose.ui.text.input.EditCommand[] r0 = new androidx.compose.ui.text.input.EditCommand[r0]
            androidx.compose.ui.text.input.SetSelectionCommand r1 = new androidx.compose.ui.text.input.SetSelectionCommand
            r1.<init>(r3, r3)
            r3 = 0
            r0[r3] = r1
            androidx.compose.ui.text.input.CommitTextCommand r3 = new androidx.compose.ui.text.input.CommitTextCommand
            r1 = 1
            r3.<init>(r4, r1)
            r0[r1] = r3
            androidx.compose.ui.text.input.EditCommand r3 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$compoundEditCommand(r0)
            r5.invoke(r3)
            return
    }

    private final int performJoinOrSplitGesture(androidx.compose.foundation.text.LegacyTextFieldState r8, android.view.inputmethod.JoinOrSplitGesture r9, androidx.compose.ui.text.AnnotatedString r10, androidx.compose.ui.platform.ViewConfiguration r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r12) {
            r7 = this;
            if (r11 != 0) goto L9
            android.view.inputmethod.HandwritingGesture r9 = (android.view.inputmethod.HandwritingGesture) r9
            int r8 = r7.fallbackOnLegacyTextField(r9, r12)
            return r8
        L9:
            android.graphics.PointF r0 = r9.getJoinOrSplitPoint()
            long r0 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$toOffset(r0)
            int r11 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1154access$getOffsetForHandwritingGestured4ec7I(r8, r0, r11)
            r0 = -1
            if (r11 == r0) goto L4b
            androidx.compose.foundation.text.TextLayoutResultProxy r8 = r8.getLayoutResult()
            r0 = 1
            if (r8 == 0) goto L2c
            androidx.compose.ui.text.TextLayoutResult r8 = r8.getValue()
            if (r8 == 0) goto L2c
            boolean r8 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$isBiDiBoundary(r8, r11)
            if (r8 != r0) goto L2c
            goto L4b
        L2c:
            r8 = r10
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            long r2 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$rangeOfWhitespaces(r8, r11)
            boolean r8 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r8 == 0) goto L43
            int r8 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            java.lang.String r9 = " "
            r7.performInsertionOnLegacyTextField(r8, r9, r12)
            goto L4a
        L43:
            r5 = 0
            r1 = r7
            r4 = r10
            r6 = r12
            r1.m1150performDeletionOnLegacyTextFieldvJH6DeI(r2, r4, r5, r6)
        L4a:
            return r0
        L4b:
            android.view.inputmethod.HandwritingGesture r9 = (android.view.inputmethod.HandwritingGesture) r9
            int r8 = r7.fallbackOnLegacyTextField(r9, r12)
            return r8
    }

    private final int performJoinOrSplitGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r10, android.view.inputmethod.JoinOrSplitGesture r11, androidx.compose.foundation.text.input.internal.TextLayoutState r12, androidx.compose.ui.platform.ViewConfiguration r13) {
            r9 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r10.getOutputText()
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r10.getUntransformedText()
            if (r0 == r1) goto Lc
            r10 = 3
            return r10
        Lc:
            android.graphics.PointF r0 = r11.getJoinOrSplitPoint()
            long r0 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$toOffset(r0)
            int r13 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1155access$getOffsetForHandwritingGestured4ec7I(r12, r0, r13)
            r0 = -1
            if (r13 == r0) goto L4d
            androidx.compose.ui.text.TextLayoutResult r12 = r12.getLayoutResult()
            r0 = 1
            if (r12 == 0) goto L29
            boolean r12 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$isBiDiBoundary(r12, r13)
            if (r12 != r0) goto L29
            goto L4d
        L29:
            androidx.compose.foundation.text.input.TextFieldCharSequence r11 = r10.getVisualText()
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            long r3 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$rangeOfWhitespaces(r11, r13)
            boolean r11 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r3)
            if (r11 == 0) goto L48
            java.lang.String r11 = " "
            r2 = r11
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r7 = 12
            r8 = 0
            r5 = 0
            r6 = 0
            r1 = r10
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r1, r2, r3, r5, r6, r7, r8)
            goto L4c
        L48:
            r11 = 0
            r9.m1149performDeletionSbBc2M(r10, r3, r11)
        L4c:
            return r0
        L4d:
            android.view.inputmethod.HandwritingGesture r11 = (android.view.inputmethod.HandwritingGesture) r11
            int r10 = r9.fallback(r10, r11)
            return r10
    }

    private final int performRemoveSpaceGesture(androidx.compose.foundation.text.LegacyTextFieldState r9, android.view.inputmethod.RemoveSpaceGesture r10, androidx.compose.ui.text.AnnotatedString r11, androidx.compose.ui.platform.ViewConfiguration r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r13) {
            r8 = this;
            androidx.compose.foundation.text.TextLayoutResultProxy r0 = r9.getLayoutResult()
            if (r0 == 0) goto Lb
            androidx.compose.ui.text.TextLayoutResult r0 = r0.getValue()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            r1 = r0
            android.graphics.PointF r0 = r10.getStartPoint()
            long r2 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$toOffset(r0)
            android.graphics.PointF r0 = r10.getEndPoint()
            long r4 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$toOffset(r0)
            androidx.compose.ui.layout.LayoutCoordinates r6 = r9.getLayoutCoordinates()
            r7 = r12
            long r0 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1156access$getRangeForRemoveSpaceGesture5iVPX68(r1, r2, r4, r6, r7)
            boolean r9 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r9 == 0) goto L35
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r9 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            android.view.inputmethod.HandwritingGesture r10 = (android.view.inputmethod.HandwritingGesture) r10
            int r9 = r9.fallbackOnLegacyTextField(r10, r13)
            return r9
        L35:
            kotlin.jvm.internal.Ref$IntRef r9 = new kotlin.jvm.internal.Ref$IntRef
            r9.<init>()
            r12 = -1
            r9.element = r12
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
            r2.<init>()
            r2.element = r12
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            java.lang.String r11 = androidx.compose.ui.text.TextRangeKt.m5791substringFDrldGo(r11, r0)
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            kotlin.text.Regex r3 = new kotlin.text.Regex
            java.lang.String r4 = "\\s+"
            r3.<init>(r4)
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$performRemoveSpaceGesture$newText$2 r4 = new androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$performRemoveSpaceGesture$newText$2
            r4.<init>(r9, r2)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.String r11 = r3.replace(r11, r4)
            int r3 = r9.element
            if (r3 == r12) goto La8
            int r3 = r2.element
            if (r3 != r12) goto L67
            goto La8
        L67:
            int r10 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            int r12 = r9.element
            int r10 = r10 + r12
            int r12 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            int r3 = r2.element
            int r12 = r12 + r3
            int r9 = r9.element
            int r3 = r11.length()
            int r0 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r0)
            int r1 = r2.element
            int r0 = r0 - r1
            int r3 = r3 - r0
            java.lang.String r9 = r11.substring(r9, r3)
            java.lang.String r11 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r11)
            r11 = 2
            androidx.compose.ui.text.input.EditCommand[] r11 = new androidx.compose.ui.text.input.EditCommand[r11]
            androidx.compose.ui.text.input.SetSelectionCommand r0 = new androidx.compose.ui.text.input.SetSelectionCommand
            r0.<init>(r10, r12)
            r10 = 0
            r11[r10] = r0
            androidx.compose.ui.text.input.CommitTextCommand r10 = new androidx.compose.ui.text.input.CommitTextCommand
            r12 = 1
            r10.<init>(r9, r12)
            r11[r12] = r10
            androidx.compose.ui.text.input.EditCommand r9 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$compoundEditCommand(r11)
            r13.invoke(r9)
            return r12
        La8:
            android.view.inputmethod.HandwritingGesture r10 = (android.view.inputmethod.HandwritingGesture) r10
            int r9 = r8.fallbackOnLegacyTextField(r10, r13)
            return r9
    }

    private final int performRemoveSpaceGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r11, android.view.inputmethod.RemoveSpaceGesture r12, androidx.compose.foundation.text.input.internal.TextLayoutState r13, androidx.compose.ui.platform.ViewConfiguration r14) {
            r10 = this;
            androidx.compose.ui.text.TextLayoutResult r1 = r13.getLayoutResult()
            android.graphics.PointF r2 = r12.getStartPoint()
            long r2 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$toOffset(r2)
            android.graphics.PointF r4 = r12.getEndPoint()
            long r4 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$toOffset(r4)
            androidx.compose.ui.layout.LayoutCoordinates r6 = r13.getTextLayoutNodeCoordinates()
            r7 = r14
            long r1 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1156access$getRangeForRemoveSpaceGesture5iVPX68(r1, r2, r4, r6, r7)
            boolean r3 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r3 == 0) goto L2d
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r1 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            r2 = r12
            android.view.inputmethod.HandwritingGesture r2 = (android.view.inputmethod.HandwritingGesture) r2
            int r0 = r1.fallback(r11, r2)
            return r0
        L2d:
            kotlin.jvm.internal.Ref$IntRef r3 = new kotlin.jvm.internal.Ref$IntRef
            r3.<init>()
            r4 = -1
            r3.element = r4
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            r5.element = r4
            androidx.compose.foundation.text.input.TextFieldCharSequence r6 = r11.getVisualText()
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            java.lang.String r6 = androidx.compose.ui.text.TextRangeKt.m5791substringFDrldGo(r6, r1)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            kotlin.text.Regex r7 = new kotlin.text.Regex
            java.lang.String r8 = "\\s+"
            r7.<init>(r8)
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$performRemoveSpaceGesture$newText$1 r8 = new androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$performRemoveSpaceGesture$newText$1
            r8.<init>(r3, r5)
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.String r6 = r7.replace(r6, r8)
            int r7 = r3.element
            if (r7 == r4) goto L9c
            int r7 = r5.element
            if (r7 != r4) goto L63
            goto L9c
        L63:
            int r4 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            int r7 = r3.element
            int r4 = r4 + r7
            int r7 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            int r8 = r5.element
            int r7 = r7 + r8
            long r7 = androidx.compose.ui.text.TextRangeKt.TextRange(r4, r7)
            int r3 = r3.element
            int r4 = r6.length()
            int r1 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r1)
            int r2 = r5.element
            int r1 = r1 - r2
            int r4 = r4 - r1
            java.lang.String r1 = r6.substring(r3, r4)
            java.lang.String r2 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r6 = 12
            r9 = 0
            r4 = 0
            r5 = 0
            r0 = r11
            r2 = r7
            r7 = r9
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r0, r1, r2, r4, r5, r6, r7)
            r0 = 1
            return r0
        L9c:
            r1 = r12
            android.view.inputmethod.HandwritingGesture r1 = (android.view.inputmethod.HandwritingGesture) r1
            int r0 = r10.fallback(r11, r1)
            return r0
    }

    private final int performSelectGesture(androidx.compose.foundation.text.LegacyTextFieldState r4, android.view.inputmethod.SelectGesture r5, androidx.compose.foundation.text.selection.TextFieldSelectionManager r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r7) {
            r3 = this;
            android.graphics.RectF r0 = r5.getSelectionArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            int r1 = r5.getGranularity()
            int r1 = r3.m1152toTextGranularityNUwxegE(r1)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r2 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r2 = r2.getContainsCenter()
            long r0 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1157access$getRangeForScreenRectOH9lIzo(r4, r0, r1, r2)
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r4 == 0) goto L29
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r4 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            android.view.inputmethod.HandwritingGesture r5 = (android.view.inputmethod.HandwritingGesture) r5
            int r4 = r4.fallbackOnLegacyTextField(r5, r7)
            return r4
        L29:
            r3.m1151performSelectionOnLegacyTextField8ffj60Q(r0, r6, r7)
            r4 = 1
            return r4
    }

    private final int performSelectGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4, android.view.inputmethod.SelectGesture r5, androidx.compose.foundation.text.input.internal.TextLayoutState r6) {
            r3 = this;
            android.graphics.RectF r0 = r5.getSelectionArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            int r1 = r5.getGranularity()
            int r1 = r3.m1152toTextGranularityNUwxegE(r1)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r2 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r2 = r2.getContainsCenter()
            long r0 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1158access$getRangeForScreenRectOH9lIzo(r6, r0, r1, r2)
            boolean r6 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r6 == 0) goto L29
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r6 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            android.view.inputmethod.HandwritingGesture r5 = (android.view.inputmethod.HandwritingGesture) r5
            int r4 = r6.fallback(r4, r5)
            return r4
        L29:
            r4.m1233selectCharsIn5zctL8(r0)
            r4 = 1
            return r4
    }

    private final int performSelectRangeGesture(androidx.compose.foundation.text.LegacyTextFieldState r5, android.view.inputmethod.SelectRangeGesture r6, androidx.compose.foundation.text.selection.TextFieldSelectionManager r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r8) {
            r4 = this;
            android.graphics.RectF r0 = r6.getSelectionStartArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            android.graphics.RectF r1 = r6.getSelectionEndArea()
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r1)
            int r2 = r6.getGranularity()
            int r2 = r4.m1152toTextGranularityNUwxegE(r2)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r3 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r3 = r3.getContainsCenter()
            long r0 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1159access$getRangeForScreenRectsO048IG0(r5, r0, r1, r2, r3)
            boolean r5 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r5 == 0) goto L31
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r5 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            android.view.inputmethod.HandwritingGesture r6 = (android.view.inputmethod.HandwritingGesture) r6
            int r5 = r5.fallbackOnLegacyTextField(r6, r8)
            return r5
        L31:
            r4.m1151performSelectionOnLegacyTextField8ffj60Q(r0, r7, r8)
            r5 = 1
            return r5
    }

    private final int performSelectRangeGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5, android.view.inputmethod.SelectRangeGesture r6, androidx.compose.foundation.text.input.internal.TextLayoutState r7) {
            r4 = this;
            android.graphics.RectF r0 = r6.getSelectionStartArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            android.graphics.RectF r1 = r6.getSelectionEndArea()
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r1)
            int r2 = r6.getGranularity()
            int r2 = r4.m1152toTextGranularityNUwxegE(r2)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r3 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r3 = r3.getContainsCenter()
            long r0 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1160access$getRangeForScreenRectsO048IG0(r7, r0, r1, r2, r3)
            boolean r7 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r7 == 0) goto L31
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r7 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            android.view.inputmethod.HandwritingGesture r6 = (android.view.inputmethod.HandwritingGesture) r6
            int r5 = r7.fallback(r5, r6)
            return r5
        L31:
            r5.m1233selectCharsIn5zctL8(r0)
            r5 = 1
            return r5
    }

    /* renamed from: performSelectionOnLegacyTextField-8ffj60Q  reason: not valid java name */
    private final void m1151performSelectionOnLegacyTextField8ffj60Q(long r3, androidx.compose.foundation.text.selection.TextFieldSelectionManager r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r6) {
            r2 = this;
            androidx.compose.ui.text.input.SetSelectionCommand r0 = new androidx.compose.ui.text.input.SetSelectionCommand
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
            r0.<init>(r1, r3)
            r6.invoke(r0)
            if (r5 == 0) goto L16
            r3 = 1
            r5.enterSelectionMode$foundation_release(r3)
        L16:
            return
    }

    private final void previewDeleteGesture(androidx.compose.foundation.text.LegacyTextFieldState r3, android.view.inputmethod.DeleteGesture r4, androidx.compose.foundation.text.selection.TextFieldSelectionManager r5) {
            r2 = this;
            if (r5 == 0) goto L1f
            android.graphics.RectF r0 = r4.getDeletionArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            int r4 = r4.getGranularity()
            int r4 = r2.m1152toTextGranularityNUwxegE(r4)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r1 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r1 = r1.getContainsCenter()
            long r3 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1157access$getRangeForScreenRectOH9lIzo(r3, r0, r4, r1)
            r5.m1403setDeletionPreviewHighlight5zctL8$foundation_release(r3)
        L1f:
            return
    }

    private final void previewDeleteGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3, android.view.inputmethod.DeleteGesture r4, androidx.compose.foundation.text.input.internal.TextLayoutState r5) {
            r2 = this;
            android.graphics.RectF r0 = r4.getDeletionArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            int r4 = r4.getGranularity()
            int r4 = r2.m1152toTextGranularityNUwxegE(r4)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r1 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r1 = r1.getContainsCenter()
            long r4 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1158access$getRangeForScreenRectOH9lIzo(r5, r0, r4, r1)
            androidx.compose.foundation.text.input.TextHighlightType$Companion r0 = androidx.compose.foundation.text.input.TextHighlightType.Companion
            int r0 = r0.m1120getHandwritingDeletePreviewsxJuwY()
            r2.m1148highlightRangeXJREzCE(r3, r4, r0)
            return
    }

    private final void previewDeleteRangeGesture(androidx.compose.foundation.text.LegacyTextFieldState r4, android.view.inputmethod.DeleteRangeGesture r5, androidx.compose.foundation.text.selection.TextFieldSelectionManager r6) {
            r3 = this;
            if (r6 == 0) goto L27
            android.graphics.RectF r0 = r5.getDeletionStartArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            android.graphics.RectF r1 = r5.getDeletionEndArea()
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r1)
            int r5 = r5.getGranularity()
            int r5 = r3.m1152toTextGranularityNUwxegE(r5)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r2 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r2 = r2.getContainsCenter()
            long r4 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1159access$getRangeForScreenRectsO048IG0(r4, r0, r1, r5, r2)
            r6.m1403setDeletionPreviewHighlight5zctL8$foundation_release(r4)
        L27:
            return
    }

    private final void previewDeleteRangeGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4, android.view.inputmethod.DeleteRangeGesture r5, androidx.compose.foundation.text.input.internal.TextLayoutState r6) {
            r3 = this;
            android.graphics.RectF r0 = r5.getDeletionStartArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            android.graphics.RectF r1 = r5.getDeletionEndArea()
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r1)
            int r5 = r5.getGranularity()
            int r5 = r3.m1152toTextGranularityNUwxegE(r5)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r2 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r2 = r2.getContainsCenter()
            long r5 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1160access$getRangeForScreenRectsO048IG0(r6, r0, r1, r5, r2)
            androidx.compose.foundation.text.input.TextHighlightType$Companion r0 = androidx.compose.foundation.text.input.TextHighlightType.Companion
            int r0 = r0.m1120getHandwritingDeletePreviewsxJuwY()
            r3.m1148highlightRangeXJREzCE(r4, r5, r0)
            return
    }

    private static final void previewHandwritingGesture$lambda$1(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3) {
            androidx.compose.foundation.text.input.TextFieldState r0 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getTextFieldState$p(r3)
            androidx.compose.foundation.text.input.InputTransformation r3 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getInputTransformation$p(r3)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r1 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r2 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r2 = r2.getChangeTracker()
            r2.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r2 = r0.getMainBuffer$foundation_release()
            r2.clearHighlight()
            r2 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r0, r3, r2, r1)
            return
    }

    private static final void previewHandwritingGesture$lambda$9(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0) {
            if (r0 == 0) goto L5
            r0.clearPreviewHighlight$foundation_release()
        L5:
            return
    }

    private final void previewSelectGesture(androidx.compose.foundation.text.LegacyTextFieldState r3, android.view.inputmethod.SelectGesture r4, androidx.compose.foundation.text.selection.TextFieldSelectionManager r5) {
            r2 = this;
            if (r5 == 0) goto L1f
            android.graphics.RectF r0 = r4.getSelectionArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            int r4 = r4.getGranularity()
            int r4 = r2.m1152toTextGranularityNUwxegE(r4)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r1 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r1 = r1.getContainsCenter()
            long r3 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1157access$getRangeForScreenRectOH9lIzo(r3, r0, r4, r1)
            r5.m1404setSelectionPreviewHighlight5zctL8$foundation_release(r3)
        L1f:
            return
    }

    private final void previewSelectGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3, android.view.inputmethod.SelectGesture r4, androidx.compose.foundation.text.input.internal.TextLayoutState r5) {
            r2 = this;
            android.graphics.RectF r0 = r4.getSelectionArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            int r4 = r4.getGranularity()
            int r4 = r2.m1152toTextGranularityNUwxegE(r4)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r1 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r1 = r1.getContainsCenter()
            long r4 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1158access$getRangeForScreenRectOH9lIzo(r5, r0, r4, r1)
            androidx.compose.foundation.text.input.TextHighlightType$Companion r0 = androidx.compose.foundation.text.input.TextHighlightType.Companion
            int r0 = r0.m1121getHandwritingSelectPreviewsxJuwY()
            r2.m1148highlightRangeXJREzCE(r3, r4, r0)
            return
    }

    private final void previewSelectRangeGesture(androidx.compose.foundation.text.LegacyTextFieldState r4, android.view.inputmethod.SelectRangeGesture r5, androidx.compose.foundation.text.selection.TextFieldSelectionManager r6) {
            r3 = this;
            if (r6 == 0) goto L27
            android.graphics.RectF r0 = r5.getSelectionStartArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            android.graphics.RectF r1 = r5.getSelectionEndArea()
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r1)
            int r5 = r5.getGranularity()
            int r5 = r3.m1152toTextGranularityNUwxegE(r5)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r2 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r2 = r2.getContainsCenter()
            long r4 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1159access$getRangeForScreenRectsO048IG0(r4, r0, r1, r5, r2)
            r6.m1404setSelectionPreviewHighlight5zctL8$foundation_release(r4)
        L27:
            return
    }

    private final void previewSelectRangeGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4, android.view.inputmethod.SelectRangeGesture r5, androidx.compose.foundation.text.input.internal.TextLayoutState r6) {
            r3 = this;
            android.graphics.RectF r0 = r5.getSelectionStartArea()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            android.graphics.RectF r1 = r5.getSelectionEndArea()
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r1)
            int r5 = r5.getGranularity()
            int r5 = r3.m1152toTextGranularityNUwxegE(r5)
            androidx.compose.ui.text.TextInclusionStrategy$Companion r2 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r2 = r2.getContainsCenter()
            long r5 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1160access$getRangeForScreenRectsO048IG0(r6, r0, r1, r5, r2)
            androidx.compose.foundation.text.input.TextHighlightType$Companion r0 = androidx.compose.foundation.text.input.TextHighlightType.Companion
            int r0 = r0.m1121getHandwritingSelectPreviewsxJuwY()
            r3.m1148highlightRangeXJREzCE(r4, r5, r0)
            return
    }

    /* renamed from: toTextGranularity-NUwxegE  reason: not valid java name */
    private final int m1152toTextGranularityNUwxegE(int r2) {
            r1 = this;
            r0 = 1
            if (r2 == r0) goto L14
            r0 = 2
            if (r2 == r0) goto Ld
            androidx.compose.ui.text.TextGranularity$Companion r2 = androidx.compose.ui.text.TextGranularity.Companion
            int r2 = r2.m5748getCharacterDRrd7Zo()
            goto L1a
        Ld:
            androidx.compose.ui.text.TextGranularity$Companion r2 = androidx.compose.ui.text.TextGranularity.Companion
            int r2 = r2.m5748getCharacterDRrd7Zo()
            goto L1a
        L14:
            androidx.compose.ui.text.TextGranularity$Companion r2 = androidx.compose.ui.text.TextGranularity.Companion
            int r2 = r2.m5749getWordDRrd7Zo()
        L1a:
            return r2
    }

    public final int performHandwritingGesture$foundation_release(androidx.compose.foundation.text.LegacyTextFieldState r7, android.view.inputmethod.HandwritingGesture r8, androidx.compose.foundation.text.selection.TextFieldSelectionManager r9, androidx.compose.ui.platform.ViewConfiguration r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r11) {
            r6 = this;
            androidx.compose.ui.text.AnnotatedString r3 = r7.getUntransformedText()
            r0 = 3
            if (r3 != 0) goto L8
            return r0
        L8:
            androidx.compose.foundation.text.TextLayoutResultProxy r1 = r7.getLayoutResult()
            if (r1 == 0) goto L1f
            androidx.compose.ui.text.TextLayoutResult r1 = r1.getValue()
            if (r1 == 0) goto L1f
            androidx.compose.ui.text.TextLayoutInput r1 = r1.getLayoutInput()
            if (r1 == 0) goto L1f
            androidx.compose.ui.text.AnnotatedString r1 = r1.getText()
            goto L20
        L1f:
            r1 = 0
        L20:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r1 != 0) goto L27
            return r0
        L27:
            boolean r0 = r8 instanceof android.view.inputmethod.SelectGesture
            if (r0 == 0) goto L32
            android.view.inputmethod.SelectGesture r8 = (android.view.inputmethod.SelectGesture) r8
            int r7 = r6.performSelectGesture(r7, r8, r9, r11)
            goto L7f
        L32:
            boolean r0 = r8 instanceof android.view.inputmethod.DeleteGesture
            if (r0 == 0) goto L3d
            android.view.inputmethod.DeleteGesture r8 = (android.view.inputmethod.DeleteGesture) r8
            int r7 = r6.performDeleteGesture(r7, r8, r3, r11)
            goto L7f
        L3d:
            boolean r0 = r8 instanceof android.view.inputmethod.SelectRangeGesture
            if (r0 == 0) goto L48
            android.view.inputmethod.SelectRangeGesture r8 = (android.view.inputmethod.SelectRangeGesture) r8
            int r7 = r6.performSelectRangeGesture(r7, r8, r9, r11)
            goto L7f
        L48:
            boolean r9 = r8 instanceof android.view.inputmethod.DeleteRangeGesture
            if (r9 == 0) goto L53
            android.view.inputmethod.DeleteRangeGesture r8 = (android.view.inputmethod.DeleteRangeGesture) r8
            int r7 = r6.performDeleteRangeGesture(r7, r8, r3, r11)
            goto L7f
        L53:
            boolean r9 = r8 instanceof android.view.inputmethod.JoinOrSplitGesture
            if (r9 == 0) goto L63
            r2 = r8
            android.view.inputmethod.JoinOrSplitGesture r2 = (android.view.inputmethod.JoinOrSplitGesture) r2
            r0 = r6
            r1 = r7
            r4 = r10
            r5 = r11
            int r7 = r0.performJoinOrSplitGesture(r1, r2, r3, r4, r5)
            goto L7f
        L63:
            boolean r9 = r8 instanceof android.view.inputmethod.InsertGesture
            if (r9 == 0) goto L6e
            android.view.inputmethod.InsertGesture r8 = (android.view.inputmethod.InsertGesture) r8
            int r7 = r6.performInsertGesture(r7, r8, r10, r11)
            goto L7f
        L6e:
            boolean r9 = r8 instanceof android.view.inputmethod.RemoveSpaceGesture
            if (r9 == 0) goto L7e
            r2 = r8
            android.view.inputmethod.RemoveSpaceGesture r2 = (android.view.inputmethod.RemoveSpaceGesture) r2
            r0 = r6
            r1 = r7
            r4 = r10
            r5 = r11
            int r7 = r0.performRemoveSpaceGesture(r1, r2, r3, r4, r5)
            goto L7f
        L7e:
            r7 = 2
        L7f:
            return r7
    }

    public final int performHandwritingGesture$foundation_release(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2, android.view.inputmethod.HandwritingGesture r3, androidx.compose.foundation.text.input.internal.TextLayoutState r4, androidx.compose.ui.platform.ViewConfiguration r5) {
            r1 = this;
            boolean r0 = r3 instanceof android.view.inputmethod.SelectGesture
            if (r0 == 0) goto Lb
            android.view.inputmethod.SelectGesture r3 = (android.view.inputmethod.SelectGesture) r3
            int r2 = r1.performSelectGesture(r2, r3, r4)
            goto L4e
        Lb:
            boolean r0 = r3 instanceof android.view.inputmethod.DeleteGesture
            if (r0 == 0) goto L16
            android.view.inputmethod.DeleteGesture r3 = (android.view.inputmethod.DeleteGesture) r3
            int r2 = r1.performDeleteGesture(r2, r3, r4)
            goto L4e
        L16:
            boolean r0 = r3 instanceof android.view.inputmethod.SelectRangeGesture
            if (r0 == 0) goto L21
            android.view.inputmethod.SelectRangeGesture r3 = (android.view.inputmethod.SelectRangeGesture) r3
            int r2 = r1.performSelectRangeGesture(r2, r3, r4)
            goto L4e
        L21:
            boolean r0 = r3 instanceof android.view.inputmethod.DeleteRangeGesture
            if (r0 == 0) goto L2c
            android.view.inputmethod.DeleteRangeGesture r3 = (android.view.inputmethod.DeleteRangeGesture) r3
            int r2 = r1.performDeleteRangeGesture(r2, r3, r4)
            goto L4e
        L2c:
            boolean r0 = r3 instanceof android.view.inputmethod.JoinOrSplitGesture
            if (r0 == 0) goto L37
            android.view.inputmethod.JoinOrSplitGesture r3 = (android.view.inputmethod.JoinOrSplitGesture) r3
            int r2 = r1.performJoinOrSplitGesture(r2, r3, r4, r5)
            goto L4e
        L37:
            boolean r0 = r3 instanceof android.view.inputmethod.InsertGesture
            if (r0 == 0) goto L42
            android.view.inputmethod.InsertGesture r3 = (android.view.inputmethod.InsertGesture) r3
            int r2 = r1.performInsertGesture(r2, r3, r4, r5)
            goto L4e
        L42:
            boolean r0 = r3 instanceof android.view.inputmethod.RemoveSpaceGesture
            if (r0 == 0) goto L4d
            android.view.inputmethod.RemoveSpaceGesture r3 = (android.view.inputmethod.RemoveSpaceGesture) r3
            int r2 = r1.performRemoveSpaceGesture(r2, r3, r4, r5)
            goto L4e
        L4d:
            r2 = 2
        L4e:
            return r2
    }

    public final boolean previewHandwritingGesture$foundation_release(androidx.compose.foundation.text.LegacyTextFieldState r4, android.view.inputmethod.PreviewableHandwritingGesture r5, androidx.compose.foundation.text.selection.TextFieldSelectionManager r6, android.os.CancellationSignal r7) {
            r3 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r4.getUntransformedText()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.compose.foundation.text.TextLayoutResultProxy r2 = r4.getLayoutResult()
            if (r2 == 0) goto L1f
            androidx.compose.ui.text.TextLayoutResult r2 = r2.getValue()
            if (r2 == 0) goto L1f
            androidx.compose.ui.text.TextLayoutInput r2 = r2.getLayoutInput()
            if (r2 == 0) goto L1f
            androidx.compose.ui.text.AnnotatedString r2 = r2.getText()
            goto L20
        L1f:
            r2 = 0
        L20:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L27
            return r1
        L27:
            boolean r0 = r5 instanceof android.view.inputmethod.SelectGesture
            if (r0 == 0) goto L31
            android.view.inputmethod.SelectGesture r5 = (android.view.inputmethod.SelectGesture) r5
            r3.previewSelectGesture(r4, r5, r6)
            goto L4e
        L31:
            boolean r0 = r5 instanceof android.view.inputmethod.DeleteGesture
            if (r0 == 0) goto L3b
            android.view.inputmethod.DeleteGesture r5 = (android.view.inputmethod.DeleteGesture) r5
            r3.previewDeleteGesture(r4, r5, r6)
            goto L4e
        L3b:
            boolean r0 = r5 instanceof android.view.inputmethod.SelectRangeGesture
            if (r0 == 0) goto L45
            android.view.inputmethod.SelectRangeGesture r5 = (android.view.inputmethod.SelectRangeGesture) r5
            r3.previewSelectRangeGesture(r4, r5, r6)
            goto L4e
        L45:
            boolean r0 = r5 instanceof android.view.inputmethod.DeleteRangeGesture
            if (r0 == 0) goto L5a
            android.view.inputmethod.DeleteRangeGesture r5 = (android.view.inputmethod.DeleteRangeGesture) r5
            r3.previewDeleteRangeGesture(r4, r5, r6)
        L4e:
            if (r7 == 0) goto L58
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$$ExternalSyntheticLambda0 r4 = new androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$$ExternalSyntheticLambda0
            r4.<init>(r6)
            r7.setOnCancelListener(r4)
        L58:
            r4 = 1
            return r4
        L5a:
            return r1
    }

    public final boolean previewHandwritingGesture$foundation_release(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2, android.view.inputmethod.PreviewableHandwritingGesture r3, androidx.compose.foundation.text.input.internal.TextLayoutState r4, android.os.CancellationSignal r5) {
            r1 = this;
            boolean r0 = r3 instanceof android.view.inputmethod.SelectGesture
            if (r0 == 0) goto La
            android.view.inputmethod.SelectGesture r3 = (android.view.inputmethod.SelectGesture) r3
            r1.previewSelectGesture(r2, r3, r4)
            goto L27
        La:
            boolean r0 = r3 instanceof android.view.inputmethod.DeleteGesture
            if (r0 == 0) goto L14
            android.view.inputmethod.DeleteGesture r3 = (android.view.inputmethod.DeleteGesture) r3
            r1.previewDeleteGesture(r2, r3, r4)
            goto L27
        L14:
            boolean r0 = r3 instanceof android.view.inputmethod.SelectRangeGesture
            if (r0 == 0) goto L1e
            android.view.inputmethod.SelectRangeGesture r3 = (android.view.inputmethod.SelectRangeGesture) r3
            r1.previewSelectRangeGesture(r2, r3, r4)
            goto L27
        L1e:
            boolean r0 = r3 instanceof android.view.inputmethod.DeleteRangeGesture
            if (r0 == 0) goto L33
            android.view.inputmethod.DeleteRangeGesture r3 = (android.view.inputmethod.DeleteRangeGesture) r3
            r1.previewDeleteRangeGesture(r2, r3, r4)
        L27:
            if (r5 == 0) goto L31
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$$ExternalSyntheticLambda1 r3 = new androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$$ExternalSyntheticLambda1
            r3.<init>(r2)
            r5.setOnCancelListener(r3)
        L31:
            r2 = 1
            return r2
        L33:
            r2 = 0
            return r2
    }
}
