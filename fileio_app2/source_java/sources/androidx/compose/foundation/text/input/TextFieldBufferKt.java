package androidx.compose.foundation.text.input;
/* compiled from: TextFieldBuffer.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a{\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032`\u0010\u0005\u001a\\\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\u0006H\u0080\b\u001a\u001a\u0010\u000e\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007\u001aE\u0010\u0012\u001a\u00020\u0001*\u00020\u001326\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00010\u0015H\u0087\b\u001aE\u0010\u0019\u001a\u00020\u0001*\u00020\u001326\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00010\u0015H\u0087\b\u001a\u001a\u0010\u001a\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d\u001a\n\u0010\u001e\u001a\u00020\u0001*\u00020\u000f\u001a\n\u0010\u001f\u001a\u00020\u0001*\u00020\u000f¨\u0006 "}, d2 = {"findCommonPrefixAndSuffix", "", "a", "", "b", "onFound", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "aPrefixStart", "aSuffixStart", "bPrefixStart", "bSuffixStart", "delete", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "start", "end", "forEachChange", "Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "block", "Lkotlin/Function2;", "Landroidx/compose/ui/text/TextRange;", "range", "originalRange", "forEachChangeReversed", "insert", "index", "text", "", "placeCursorAtEnd", "selectAll", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldBufferKt {
    public static final void delete(androidx.compose.foundation.text.input.TextFieldBuffer r1, int r2, int r3) {
            java.lang.String r0 = ""
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1.replace(r2, r3, r0)
            return
    }

    public static final void findCommonPrefixAndSuffix(java.lang.CharSequence r9, java.lang.CharSequence r10, kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r11) {
            int r0 = r9.length()
            int r1 = r10.length()
            int r2 = r9.length()
            r3 = 0
            if (r2 <= 0) goto L4b
            int r2 = r10.length()
            if (r2 <= 0) goto L4b
            r2 = r3
            r4 = r2
            r5 = r4
        L18:
            r6 = 1
            if (r3 != 0) goto L2b
            char r7 = r9.charAt(r2)
            char r8 = r10.charAt(r4)
            if (r7 != r8) goto L2a
            int r2 = r2 + 1
            int r4 = r4 + 1
            goto L2b
        L2a:
            r3 = r6
        L2b:
            if (r5 != 0) goto L41
            int r7 = r0 + (-1)
            char r7 = r9.charAt(r7)
            int r8 = r1 + (-1)
            char r8 = r10.charAt(r8)
            if (r7 != r8) goto L40
            int r0 = r0 + (-1)
            int r1 = r1 + (-1)
            goto L41
        L40:
            r5 = r6
        L41:
            if (r2 >= r0) goto L49
            if (r4 >= r1) goto L49
            if (r3 == 0) goto L18
            if (r5 == 0) goto L18
        L49:
            r3 = r2
            goto L4c
        L4b:
            r4 = r3
        L4c:
            if (r3 < r0) goto L51
            if (r4 < r1) goto L51
            return
        L51:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r11.invoke(r9, r10, r0, r1)
            return
    }

    public static final void forEachChange(androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList r4, kotlin.jvm.functions.Function2<? super androidx.compose.ui.text.TextRange, ? super androidx.compose.ui.text.TextRange, kotlin.Unit> r5) {
            r0 = 0
        L1:
            int r1 = r4.getChangeCount()
            if (r0 >= r1) goto L1d
            long r1 = r4.mo1106getRangejx7JFs(r0)
            androidx.compose.ui.text.TextRange r1 = androidx.compose.ui.text.TextRange.m5772boximpl(r1)
            long r2 = r4.mo1105getOriginalRangejx7JFs(r0)
            androidx.compose.ui.text.TextRange r2 = androidx.compose.ui.text.TextRange.m5772boximpl(r2)
            r5.invoke(r1, r2)
            int r0 = r0 + 1
            goto L1
        L1d:
            return
    }

    public static final void forEachChangeReversed(androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList r4, kotlin.jvm.functions.Function2<? super androidx.compose.ui.text.TextRange, ? super androidx.compose.ui.text.TextRange, kotlin.Unit> r5) {
            int r0 = r4.getChangeCount()
            int r0 = r0 + (-1)
        L6:
            if (r0 < 0) goto L1e
            long r1 = r4.mo1106getRangejx7JFs(r0)
            androidx.compose.ui.text.TextRange r1 = androidx.compose.ui.text.TextRange.m5772boximpl(r1)
            long r2 = r4.mo1105getOriginalRangejx7JFs(r0)
            androidx.compose.ui.text.TextRange r2 = androidx.compose.ui.text.TextRange.m5772boximpl(r2)
            r5.invoke(r1, r2)
            int r0 = r0 + (-1)
            goto L6
        L1e:
            return
    }

    public static final void insert(androidx.compose.foundation.text.input.TextFieldBuffer r0, int r1, java.lang.String r2) {
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r0.replace(r1, r1, r2)
            return
    }

    public static final void placeCursorAtEnd(androidx.compose.foundation.text.input.TextFieldBuffer r1) {
            int r0 = r1.getLength()
            r1.placeCursorBeforeCharAt(r0)
            return
    }

    public static final void selectAll(androidx.compose.foundation.text.input.TextFieldBuffer r2) {
            r0 = 0
            int r1 = r2.getLength()
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            r2.m1103setSelection5zctL8(r0)
            return
    }
}
