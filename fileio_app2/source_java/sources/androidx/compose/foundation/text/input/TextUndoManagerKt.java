package androidx.compose.foundation.text.input;
/* compiled from: TextUndoManager.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0004*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000\u001a.\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u0002\u001a\u00020\u0003*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u0011"}, d2 = {"TEXT_UNDO_CAPACITY", "", "isNewLineInsert", "", "Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;", "(Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;)Z", "merge", "next", "recordChanges", "", "Landroidx/compose/foundation/text/input/TextUndoManager;", "pre", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "post", "changes", "Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "allowMerge", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextUndoManagerKt {
    private static final int TEXT_UNDO_CAPACITY = 100;

    private static final boolean isNewLineInsert(androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r2) {
            java.lang.String r0 = r2.getPostText()
            java.lang.String r1 = "\n"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L1b
            java.lang.String r2 = r2.getPostText()
            java.lang.String r0 = "\r\n"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r2 == 0) goto L19
            goto L1b
        L19:
            r2 = 0
            goto L1c
        L1b:
            r2 = 1
        L1c:
            return r2
    }

    public static final androidx.compose.foundation.text.input.internal.undo.TextUndoOperation merge(androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r16, androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r17) {
            boolean r0 = r16.getCanMerge()
            r1 = 0
            if (r0 == 0) goto L144
            boolean r0 = r17.getCanMerge()
            if (r0 != 0) goto Lf
            goto L144
        Lf:
            long r2 = r17.getTimeInMillis()
            long r4 = r16.getTimeInMillis()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L144
            long r2 = r17.getTimeInMillis()
            long r4 = r16.getTimeInMillis()
            long r2 = r2 - r4
            int r0 = androidx.compose.foundation.text.UndoManagerKt.getSNAPSHOTS_INTERVAL_MILLIS()
            long r4 = (long) r0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L2f
            goto L144
        L2f:
            boolean r0 = isNewLineInsert(r16)
            if (r0 != 0) goto L144
            boolean r0 = isNewLineInsert(r17)
            if (r0 == 0) goto L3d
            goto L144
        L3d:
            androidx.compose.foundation.text.input.internal.undo.TextEditType r0 = r16.getTextEditType()
            androidx.compose.foundation.text.input.internal.undo.TextEditType r2 = r17.getTextEditType()
            if (r0 == r2) goto L48
            return r1
        L48:
            androidx.compose.foundation.text.input.internal.undo.TextEditType r0 = r16.getTextEditType()
            androidx.compose.foundation.text.input.internal.undo.TextEditType r2 = androidx.compose.foundation.text.input.internal.undo.TextEditType.Insert
            if (r0 != r2) goto L99
            int r0 = r16.getIndex()
            java.lang.String r2 = r16.getPostText()
            int r2 = r2.length()
            int r0 = r0 + r2
            int r2 = r17.getIndex()
            if (r0 != r2) goto L99
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = new androidx.compose.foundation.text.input.internal.undo.TextUndoOperation
            int r4 = r16.getIndex()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r16.getPostText()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = r17.getPostText()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r6 = r1.toString()
            long r7 = r16.m1286getPreSelectiond9O1mEE()
            long r9 = r17.m1285getPostSelectiond9O1mEE()
            long r11 = r16.getTimeInMillis()
            r14 = 64
            r15 = 0
            java.lang.String r5 = ""
            r13 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r9, r11, r13, r14, r15)
            return r0
        L99:
            androidx.compose.foundation.text.input.internal.undo.TextEditType r0 = r16.getTextEditType()
            androidx.compose.foundation.text.input.internal.undo.TextEditType r2 = androidx.compose.foundation.text.input.internal.undo.TextEditType.Delete
            if (r0 != r2) goto L144
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = r16.getDeletionType()
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r2 = r17.getDeletionType()
            if (r0 != r2) goto L144
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = r16.getDeletionType()
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r2 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.Start
            if (r0 == r2) goto Lbb
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = r16.getDeletionType()
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r2 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.End
            if (r0 != r2) goto L144
        Lbb:
            int r0 = r16.getIndex()
            int r2 = r17.getIndex()
            java.lang.String r3 = r17.getPreText()
            int r3 = r3.length()
            int r2 = r2 + r3
            if (r0 != r2) goto L104
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = new androidx.compose.foundation.text.input.internal.undo.TextUndoOperation
            int r4 = r17.getIndex()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r17.getPreText()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = r16.getPreText()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r5 = r1.toString()
            long r7 = r16.m1286getPreSelectiond9O1mEE()
            long r9 = r17.m1285getPostSelectiond9O1mEE()
            long r11 = r16.getTimeInMillis()
            r14 = 64
            r15 = 0
            java.lang.String r6 = ""
            r13 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r9, r11, r13, r14, r15)
            return r0
        L104:
            int r0 = r16.getIndex()
            int r2 = r17.getIndex()
            if (r0 != r2) goto L144
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = new androidx.compose.foundation.text.input.internal.undo.TextUndoOperation
            int r4 = r16.getIndex()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r16.getPreText()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = r17.getPreText()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r5 = r1.toString()
            long r7 = r16.m1286getPreSelectiond9O1mEE()
            long r9 = r17.m1285getPostSelectiond9O1mEE()
            long r11 = r16.getTimeInMillis()
            r14 = 64
            r15 = 0
            java.lang.String r6 = ""
            r13 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r9, r11, r13, r14, r15)
            return r0
        L144:
            return r1
    }

    public static final void recordChanges(androidx.compose.foundation.text.input.TextUndoManager r19, androidx.compose.foundation.text.input.TextFieldCharSequence r20, androidx.compose.foundation.text.input.TextFieldCharSequence r21, androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList r22, boolean r23) {
            r0 = r19
            r1 = r22
            int r2 = r22.getChangeCount()
            r3 = 1
            if (r2 <= r3) goto L2d
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r1 = new androidx.compose.foundation.text.input.internal.undo.TextUndoOperation
            java.lang.String r6 = r20.toString()
            java.lang.String r7 = r21.toString()
            long r8 = r20.m1108getSelectiond9O1mEE()
            long r10 = r21.m1108getSelectiond9O1mEE()
            r15 = 32
            r16 = 0
            r5 = 0
            r12 = 0
            r14 = 0
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r10, r12, r14, r15, r16)
            r0.record(r1)
            goto L75
        L2d:
            int r2 = r22.getChangeCount()
            if (r2 != r3) goto L75
            r2 = 0
            long r3 = r1.mo1105getOriginalRangejx7JFs(r2)
            long r1 = r1.mo1106getRangejx7JFs(r2)
            boolean r5 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r3)
            if (r5 == 0) goto L48
            boolean r5 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r5 != 0) goto L75
        L48:
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r5 = new androidx.compose.foundation.text.input.internal.undo.TextUndoOperation
            int r7 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
            r6 = r20
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            java.lang.String r8 = androidx.compose.ui.text.TextRangeKt.m5791substringFDrldGo(r6, r3)
            r3 = r21
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r9 = androidx.compose.ui.text.TextRangeKt.m5791substringFDrldGo(r3, r1)
            long r10 = r20.m1108getSelectiond9O1mEE()
            long r12 = r21.m1108getSelectiond9O1mEE()
            r17 = 32
            r18 = 0
            r14 = 0
            r6 = r5
            r16 = r23
            r6.<init>(r7, r8, r9, r10, r12, r14, r16, r17, r18)
            r0.record(r5)
        L75:
            return
    }

    public static /* synthetic */ void recordChanges$default(androidx.compose.foundation.text.input.TextUndoManager r0, androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.TextFieldCharSequence r2, androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList r3, boolean r4, int r5, java.lang.Object r6) {
            r5 = r5 & 8
            if (r5 == 0) goto L5
            r4 = 1
        L5:
            recordChanges(r0, r1, r2, r3, r4)
            return
    }
}
