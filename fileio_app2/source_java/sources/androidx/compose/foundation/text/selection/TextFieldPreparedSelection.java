package androidx.compose.foundation.text.selection;
/* compiled from: TextPreparedSelection.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ)\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0019\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0015¢\u0006\u0002\b\u0016J\u0006\u0010\u0017\u001a\u00020\u0000J\u0006\u0010\u0018\u001a\u00020\u0000J\u0014\u0010\u0019\u001a\u00020\u001a*\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/text/selection/TextFieldPreparedSelection;", "Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "currentValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "layoutResultProxy", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "state", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "(Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/TextLayoutResultProxy;Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;)V", "getCurrentValue", "()Landroidx/compose/ui/text/input/TextFieldValue;", "getLayoutResultProxy", "()Landroidx/compose/foundation/text/TextLayoutResultProxy;", "value", "getValue", "deleteIfSelectedOr", "", "Landroidx/compose/ui/text/input/EditCommand;", "or", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "moveCursorDownByPage", "moveCursorUpByPage", "jumpByPagesOffset", "", "pagesAmount", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldPreparedSelection extends androidx.compose.foundation.text.selection.BaseTextPreparedSelection<androidx.compose.foundation.text.selection.TextFieldPreparedSelection> {
    public static final int $stable = 8;
    private final androidx.compose.ui.text.input.TextFieldValue currentValue;
    private final androidx.compose.foundation.text.TextLayoutResultProxy layoutResultProxy;

    static {
            return
    }

    public TextFieldPreparedSelection(androidx.compose.ui.text.input.TextFieldValue r9, androidx.compose.ui.text.input.OffsetMapping r10, androidx.compose.foundation.text.TextLayoutResultProxy r11, androidx.compose.foundation.text.selection.TextPreparedSelectionState r12) {
            r8 = this;
            androidx.compose.ui.text.AnnotatedString r1 = r9.getAnnotatedString()
            long r2 = r9.m6031getSelectiond9O1mEE()
            if (r11 == 0) goto Lf
            androidx.compose.ui.text.TextLayoutResult r0 = r11.getValue()
            goto L10
        Lf:
            r0 = 0
        L10:
            r4 = r0
            r7 = 0
            r0 = r8
            r5 = r10
            r6 = r12
            r0.<init>(r1, r2, r4, r5, r6, r7)
            r8.currentValue = r9
            r8.layoutResultProxy = r11
            return
    }

    public /* synthetic */ TextFieldPreparedSelection(androidx.compose.ui.text.input.TextFieldValue r1, androidx.compose.ui.text.input.OffsetMapping r2, androidx.compose.foundation.text.TextLayoutResultProxy r3, androidx.compose.foundation.text.selection.TextPreparedSelectionState r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r6 = r5 & 2
            if (r6 == 0) goto La
            androidx.compose.ui.text.input.OffsetMapping$Companion r2 = androidx.compose.ui.text.input.OffsetMapping.Companion
            androidx.compose.ui.text.input.OffsetMapping r2 = r2.getIdentity()
        La:
            r5 = r5 & 8
            if (r5 == 0) goto L13
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r4 = new androidx.compose.foundation.text.selection.TextPreparedSelectionState
            r4.<init>()
        L13:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    private final int jumpByPagesOffset(androidx.compose.foundation.text.TextLayoutResultProxy r6, int r7) {
            r5 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r6.getInnerTextFieldCoordinates()
            if (r0 == 0) goto L15
            androidx.compose.ui.layout.LayoutCoordinates r1 = r6.getDecorationBoxCoordinates()
            r2 = 0
            if (r1 == 0) goto L13
            r3 = 0
            r4 = 2
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(r1, r0, r3, r4, r2)
        L13:
            if (r2 != 0) goto L1b
        L15:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r2 = r0.getZero()
        L1b:
            androidx.compose.ui.text.input.OffsetMapping r0 = r5.getOffsetMapping()
            androidx.compose.ui.text.input.TextFieldValue r1 = r5.currentValue
            long r3 = r1.m6031getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
            int r0 = r0.originalToTransformed(r1)
            androidx.compose.ui.text.TextLayoutResult r1 = r6.getValue()
            androidx.compose.ui.geometry.Rect r0 = r1.getCursorRect(r0)
            float r1 = r0.getLeft()
            float r0 = r0.getTop()
            long r2 = r2.m3632getSizeNHjbRc()
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            float r7 = (float) r7
            float r2 = r2 * r7
            float r0 = r0 + r2
            androidx.compose.ui.text.input.OffsetMapping r7 = r5.getOffsetMapping()
            androidx.compose.ui.text.TextLayoutResult r6 = r6.getValue()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r0)
            int r6 = r6.m5756getOffsetForPositionk4lQ0M(r0)
            int r6 = r7.transformedToOriginal(r6)
            return r6
    }

    public final java.util.List<androidx.compose.ui.text.input.EditCommand> deleteIfSelectedOr(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.TextFieldPreparedSelection, ? extends androidx.compose.ui.text.input.EditCommand> r5) {
            r4 = this;
            long r0 = r4.m1325getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto L19
            java.lang.Object r5 = r5.invoke(r4)
            androidx.compose.ui.text.input.EditCommand r5 = (androidx.compose.ui.text.input.EditCommand) r5
            if (r5 == 0) goto L17
            java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r5)
            goto L42
        L17:
            r5 = 0
            goto L42
        L19:
            r5 = 2
            androidx.compose.ui.text.input.EditCommand[] r5 = new androidx.compose.ui.text.input.EditCommand[r5]
            androidx.compose.ui.text.input.CommitTextCommand r0 = new androidx.compose.ui.text.input.CommitTextCommand
            java.lang.String r1 = ""
            r2 = 0
            r0.<init>(r1, r2)
            r5[r2] = r0
            androidx.compose.ui.text.input.SetSelectionCommand r0 = new androidx.compose.ui.text.input.SetSelectionCommand
            long r1 = r4.m1325getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            long r2 = r4.m1325getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
            r0.<init>(r1, r2)
            r1 = 1
            r5[r1] = r0
            java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r5)
        L42:
            return r5
    }

    public final androidx.compose.ui.text.input.TextFieldValue getCurrentValue() {
            r1 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r1.currentValue
            return r0
    }

    public final androidx.compose.foundation.text.TextLayoutResultProxy getLayoutResultProxy() {
            r1 = this;
            androidx.compose.foundation.text.TextLayoutResultProxy r0 = r1.layoutResultProxy
            return r0
    }

    public final androidx.compose.ui.text.input.TextFieldValue getValue() {
            r7 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r7.currentValue
            androidx.compose.ui.text.AnnotatedString r1 = r7.getAnnotatedString()
            long r2 = r7.m1325getSelectiond9O1mEE()
            r5 = 4
            r6 = 0
            r4 = 0
            androidx.compose.ui.text.input.TextFieldValue r0 = androidx.compose.ui.text.input.TextFieldValue.m6026copy3r_uNRQ$default(r0, r1, r2, r4, r5, r6)
            return r0
    }

    public final androidx.compose.foundation.text.selection.TextFieldPreparedSelection moveCursorDownByPage() {
            r3 = this;
            r0 = r3
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            java.lang.String r1 = r0.getText$foundation_release()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L1e
            r1 = r3
            androidx.compose.foundation.text.selection.TextFieldPreparedSelection r1 = (androidx.compose.foundation.text.selection.TextFieldPreparedSelection) r1
            androidx.compose.foundation.text.TextLayoutResultProxy r1 = r3.layoutResultProxy
            if (r1 == 0) goto L1e
            r2 = 1
            int r1 = r3.jumpByPagesOffset(r1, r2)
            r3.setCursor(r1)
        L1e:
            java.lang.String r1 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r1)
            androidx.compose.foundation.text.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.selection.TextFieldPreparedSelection) r0
            return r0
    }

    public final androidx.compose.foundation.text.selection.TextFieldPreparedSelection moveCursorUpByPage() {
            r3 = this;
            r0 = r3
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            java.lang.String r1 = r0.getText$foundation_release()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L1e
            r1 = r3
            androidx.compose.foundation.text.selection.TextFieldPreparedSelection r1 = (androidx.compose.foundation.text.selection.TextFieldPreparedSelection) r1
            androidx.compose.foundation.text.TextLayoutResultProxy r1 = r3.layoutResultProxy
            if (r1 == 0) goto L1e
            r2 = -1
            int r1 = r3.jumpByPagesOffset(r1, r2)
            r3.setCursor(r1)
        L1e:
            java.lang.String r1 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r1)
            androidx.compose.foundation.text.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.selection.TextFieldPreparedSelection) r0
            return r0
    }
}
