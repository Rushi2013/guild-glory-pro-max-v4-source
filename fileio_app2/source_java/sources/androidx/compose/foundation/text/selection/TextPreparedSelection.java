package androidx.compose.foundation.text.selection;
/* compiled from: TextPreparedSelection.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/text/selection/TextPreparedSelection;", "Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "originalText", "Landroidx/compose/ui/text/AnnotatedString;", "originalSelection", "Landroidx/compose/ui/text/TextRange;", "layoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "state", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "(Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextPreparedSelection extends androidx.compose.foundation.text.selection.BaseTextPreparedSelection<androidx.compose.foundation.text.selection.TextPreparedSelection> {
    public static final int $stable = 0;

    static {
            return
    }

    private TextPreparedSelection(androidx.compose.ui.text.AnnotatedString r9, long r10, androidx.compose.ui.text.TextLayoutResult r12, androidx.compose.ui.text.input.OffsetMapping r13, androidx.compose.foundation.text.selection.TextPreparedSelectionState r14) {
            r8 = this;
            r7 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r4, r5, r6, r7)
            return
    }

    public /* synthetic */ TextPreparedSelection(androidx.compose.ui.text.AnnotatedString r10, long r11, androidx.compose.ui.text.TextLayoutResult r13, androidx.compose.ui.text.input.OffsetMapping r14, androidx.compose.foundation.text.selection.TextPreparedSelectionState r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r9 = this;
            r0 = r16 & 4
            if (r0 == 0) goto L7
            r0 = 0
            r5 = r0
            goto L8
        L7:
            r5 = r13
        L8:
            r0 = r16 & 8
            if (r0 == 0) goto L14
            androidx.compose.ui.text.input.OffsetMapping$Companion r0 = androidx.compose.ui.text.input.OffsetMapping.Companion
            androidx.compose.ui.text.input.OffsetMapping r0 = r0.getIdentity()
            r6 = r0
            goto L15
        L14:
            r6 = r14
        L15:
            r0 = r16 & 16
            if (r0 == 0) goto L20
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = new androidx.compose.foundation.text.selection.TextPreparedSelectionState
            r0.<init>()
            r7 = r0
            goto L21
        L20:
            r7 = r15
        L21:
            r8 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r1.<init>(r2, r3, r5, r6, r7, r8)
            return
    }

    public /* synthetic */ TextPreparedSelection(androidx.compose.ui.text.AnnotatedString r1, long r2, androidx.compose.ui.text.TextLayoutResult r4, androidx.compose.ui.text.input.OffsetMapping r5, androidx.compose.foundation.text.selection.TextPreparedSelectionState r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r4, r5, r6)
            return
    }
}
