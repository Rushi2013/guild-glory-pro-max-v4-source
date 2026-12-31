package androidx.compose.foundation.text.input.internal;
/* compiled from: EditCommand.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0007H\u0000\u001a\u001c\u0010\b\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\f\u0010\r\u001a\u00020\u0006*\u00020\u0007H\u0000\u001a\u001c\u0010\u000e\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0000\u001a\u001c\u0010\u0011\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0000\u001a\f\u0010\u0012\u001a\u00020\u0006*\u00020\u0007H\u0000\u001a\u0014\u0010\u0013\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0014\u001a\u00020\fH\u0000\u001a\u001c\u0010\u0015\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0000\u001a\u001c\u0010\u0018\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¨\u0006\u0019"}, d2 = {"isSurrogatePair", "", "high", "", "low", "backspace", "", "Landroidx/compose/foundation/text/input/internal/EditingBuffer;", "commitText", "text", "", "newCursorPosition", "", "deleteAll", "deleteSurroundingText", "lengthBeforeCursor", "lengthAfterCursor", "deleteSurroundingTextInCodePoints", "finishComposingText", "moveCursor", "amount", "setComposingRegion", "start", "end", "setComposingText", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EditCommandKt {
    public static final void backspace(androidx.compose.foundation.text.input.internal.EditingBuffer r3) {
            boolean r0 = r3.hasComposition()
            if (r0 == 0) goto L12
            int r0 = r3.getCompositionStart()
            int r1 = r3.getCompositionEnd()
            r3.delete(r0, r1)
            goto L45
        L12:
            int r0 = r3.getCursor()
            r1 = -1
            if (r0 != r1) goto L2c
            int r0 = r3.getSelectionStart()
            int r1 = r3.getSelectionEnd()
            int r2 = r3.getSelectionStart()
            r3.setCursor(r2)
            r3.delete(r0, r1)
            goto L45
        L2c:
            int r0 = r3.getCursor()
            if (r0 == 0) goto L45
            java.lang.String r0 = r3.toString()
            int r1 = r3.getCursor()
            int r0 = androidx.compose.foundation.text.StringHelpers_androidKt.findPrecedingBreak(r0, r1)
            int r1 = r3.getCursor()
            r3.delete(r0, r1)
        L45:
            return
    }

    public static final void commitText(androidx.compose.foundation.text.input.internal.EditingBuffer r3, java.lang.String r4, int r5) {
            boolean r0 = r3.hasComposition()
            if (r0 == 0) goto L15
            int r0 = r3.getCompositionStart()
            int r1 = r3.getCompositionEnd()
            r2 = r4
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.replace(r0, r1, r2)
            goto L23
        L15:
            int r0 = r3.getSelectionStart()
            int r1 = r3.getSelectionEnd()
            r2 = r4
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.replace(r0, r1, r2)
        L23:
            int r0 = r3.getCursor()
            if (r5 <= 0) goto L2d
            int r0 = r0 + r5
            int r0 = r0 + (-1)
            goto L33
        L2d:
            int r0 = r0 + r5
            int r4 = r4.length()
            int r0 = r0 - r4
        L33:
            r4 = 0
            int r5 = r3.getLength()
            int r4 = kotlin.ranges.RangesKt.coerceIn(r0, r4, r5)
            r3.setCursor(r4)
            return
    }

    public static final void deleteAll(androidx.compose.foundation.text.input.internal.EditingBuffer r3) {
            int r0 = r3.getLength()
            java.lang.String r1 = ""
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 0
            r3.replace(r2, r0, r1)
            return
    }

    public static final void deleteSurroundingText(androidx.compose.foundation.text.input.internal.EditingBuffer r2, int r3, int r4) {
            if (r3 < 0) goto L3b
            if (r4 < 0) goto L3b
            int r0 = r2.getSelectionEnd()
            int r1 = r0 + r4
            r0 = r0 ^ r1
            r4 = r4 ^ r1
            r4 = r4 & r0
            if (r4 >= 0) goto L13
            int r1 = r2.getLength()
        L13:
            int r4 = r2.getSelectionEnd()
            int r0 = r2.getLength()
            int r0 = java.lang.Math.min(r1, r0)
            r2.delete(r4, r0)
            int r4 = r2.getSelectionStart()
            int r0 = r4 - r3
            r3 = r3 ^ r4
            r4 = r4 ^ r0
            r3 = r3 & r4
            r4 = 0
            if (r3 >= 0) goto L2f
            r0 = r4
        L2f:
            int r3 = java.lang.Math.max(r4, r0)
            int r4 = r2.getSelectionStart()
            r2.delete(r3, r4)
            return
        L3b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were "
            r2.<init>(r0)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " and "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r3 = " respectively."
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public static final void deleteSurroundingTextInCodePoints(androidx.compose.foundation.text.input.internal.EditingBuffer r6, int r7, int r8) {
            if (r7 < 0) goto L89
            if (r8 < 0) goto L89
            r0 = 0
            r1 = r0
            r2 = r1
        L7:
            if (r1 >= r7) goto L36
            int r3 = r2 + 1
            int r4 = r6.getSelectionStart()
            if (r4 <= r3) goto L32
            int r4 = r6.getSelectionStart()
            int r4 = r4 - r3
            int r4 = r4 + (-1)
            char r4 = r6.get(r4)
            int r5 = r6.getSelectionStart()
            int r5 = r5 - r3
            char r5 = r6.get(r5)
            boolean r4 = isSurrogatePair(r4, r5)
            if (r4 == 0) goto L2e
            int r2 = r2 + 2
            goto L2f
        L2e:
            r2 = r3
        L2f:
            int r1 = r1 + 1
            goto L7
        L32:
            int r2 = r6.getSelectionStart()
        L36:
            r7 = r0
        L37:
            if (r0 >= r8) goto L70
            int r1 = r7 + 1
            int r3 = r6.getSelectionEnd()
            int r3 = r3 + r1
            int r4 = r6.getLength()
            if (r3 >= r4) goto L67
            int r3 = r6.getSelectionEnd()
            int r3 = r3 + r1
            int r3 = r3 + (-1)
            char r3 = r6.get(r3)
            int r4 = r6.getSelectionEnd()
            int r4 = r4 + r1
            char r4 = r6.get(r4)
            boolean r3 = isSurrogatePair(r3, r4)
            if (r3 == 0) goto L63
            int r7 = r7 + 2
            goto L64
        L63:
            r7 = r1
        L64:
            int r0 = r0 + 1
            goto L37
        L67:
            int r7 = r6.getLength()
            int r8 = r6.getSelectionEnd()
            int r7 = r7 - r8
        L70:
            int r8 = r6.getSelectionEnd()
            int r0 = r6.getSelectionEnd()
            int r0 = r0 + r7
            r6.delete(r8, r0)
            int r7 = r6.getSelectionStart()
            int r7 = r7 - r2
            int r8 = r6.getSelectionStart()
            r6.delete(r7, r8)
            return
        L89:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were "
            r6.<init>(r0)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = " and "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.String r7 = " respectively."
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    public static final void finishComposingText(androidx.compose.foundation.text.input.internal.EditingBuffer r0) {
            r0.commitComposition()
            return
    }

    private static final boolean isSurrogatePair(char r0, char r1) {
            boolean r0 = java.lang.Character.isHighSurrogate(r0)
            if (r0 == 0) goto Le
            boolean r0 = java.lang.Character.isLowSurrogate(r1)
            if (r0 == 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
    }

    public static final void moveCursor(androidx.compose.foundation.text.input.internal.EditingBuffer r5, int r6) {
            int r0 = r5.getCursor()
            r1 = -1
            if (r0 != r1) goto Le
            int r0 = r5.getSelectionStart()
            r5.setCursor(r0)
        Le:
            int r0 = r5.getSelectionStart()
            java.lang.String r2 = r5.toString()
            r3 = 0
            if (r6 <= 0) goto L25
        L19:
            if (r3 >= r6) goto L32
            int r4 = androidx.compose.foundation.text.StringHelpers_androidKt.findFollowingBreak(r2, r0)
            if (r4 == r1) goto L32
            int r3 = r3 + 1
            r0 = r4
            goto L19
        L25:
            int r6 = -r6
        L26:
            if (r3 >= r6) goto L32
            int r4 = androidx.compose.foundation.text.StringHelpers_androidKt.findPrecedingBreak(r2, r0)
            if (r4 == r1) goto L32
            int r3 = r3 + 1
            r0 = r4
            goto L26
        L32:
            r5.setCursor(r0)
            return
    }

    public static final void setComposingRegion(androidx.compose.foundation.text.input.internal.EditingBuffer r2, int r3, int r4) {
            boolean r0 = r2.hasComposition()
            if (r0 == 0) goto L9
            r2.commitComposition()
        L9:
            int r0 = r2.getLength()
            r1 = 0
            int r3 = kotlin.ranges.RangesKt.coerceIn(r3, r1, r0)
            int r0 = r2.getLength()
            int r4 = kotlin.ranges.RangesKt.coerceIn(r4, r1, r0)
            if (r3 == r4) goto L25
            if (r3 >= r4) goto L22
            r2.setComposition(r3, r4)
            goto L25
        L22:
            r2.setComposition(r4, r3)
        L25:
            return
    }

    public static final void setComposingText(androidx.compose.foundation.text.input.internal.EditingBuffer r3, java.lang.String r4, int r5) {
            boolean r0 = r3.hasComposition()
            if (r0 == 0) goto L23
            int r0 = r3.getCompositionStart()
            int r1 = r3.getCompositionEnd()
            r2 = r4
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.replace(r0, r1, r2)
            int r1 = r2.length()
            if (r1 <= 0) goto L3f
            int r1 = r4.length()
            int r1 = r1 + r0
            r3.setComposition(r0, r1)
            goto L3f
        L23:
            int r0 = r3.getSelectionStart()
            int r1 = r3.getSelectionEnd()
            r2 = r4
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.replace(r0, r1, r2)
            int r1 = r2.length()
            if (r1 <= 0) goto L3f
            int r1 = r4.length()
            int r1 = r1 + r0
            r3.setComposition(r0, r1)
        L3f:
            int r0 = r3.getCursor()
            if (r5 <= 0) goto L49
            int r0 = r0 + r5
            int r0 = r0 + (-1)
            goto L4f
        L49:
            int r0 = r0 + r5
            int r4 = r4.length()
            int r0 = r0 - r4
        L4f:
            r4 = 0
            int r5 = r3.getLength()
            int r4 = kotlin.ranges.RangesKt.coerceIn(r0, r4, r5)
            r3.setCursor(r4)
            return
    }
}
