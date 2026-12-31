package androidx.compose.ui.text;
/* compiled from: MultiParagraphIntrinsics.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¨\u0006\u0007"}, d2 = {"getLocalPlaceholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "start", "", "end", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MultiParagraphIntrinsicsKt {
    public static final /* synthetic */ java.util.List access$getLocalPlaceholders(java.util.List r0, int r1, int r2) {
            java.util.List r0 = getLocalPlaceholders(r0, r1, r2)
            return r0
    }

    private static final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> getLocalPlaceholders(java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r8, int r9, int r10) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.size()
            r0.<init>(r1)
            int r1 = r8.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L2f
            java.lang.Object r4 = r8.get(r3)
            r5 = r4
            androidx.compose.ui.text.AnnotatedString$Range r5 = (androidx.compose.ui.text.AnnotatedString.Range) r5
            int r6 = r5.getStart()
            int r5 = r5.getEnd()
            boolean r5 = androidx.compose.ui.text.AnnotatedStringKt.intersect(r9, r10, r6, r5)
            if (r5 == 0) goto L2c
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            r5.add(r4)
        L2c:
            int r3 = r3 + 1
            goto Lf
        L2f:
            java.util.List r0 = (java.util.List) r0
            java.util.ArrayList r8 = new java.util.ArrayList
            int r1 = r0.size()
            r8.<init>(r1)
            int r1 = r0.size()
        L3e:
            if (r2 >= r1) goto L7a
            java.lang.Object r3 = r0.get(r2)
            r4 = r8
            java.util.Collection r4 = (java.util.Collection) r4
            androidx.compose.ui.text.AnnotatedString$Range r3 = (androidx.compose.ui.text.AnnotatedString.Range) r3
            int r5 = r3.getStart()
            if (r9 > r5) goto L6e
            int r5 = r3.getEnd()
            if (r5 > r10) goto L6e
            androidx.compose.ui.text.AnnotatedString$Range r5 = new androidx.compose.ui.text.AnnotatedString$Range
            java.lang.Object r6 = r3.getItem()
            int r7 = r3.getStart()
            int r7 = r7 - r9
            int r3 = r3.getEnd()
            int r3 = r3 - r9
            r5.<init>(r6, r7, r3)
            r4.add(r5)
            int r2 = r2 + 1
            goto L3e
        L6e:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "placeholder can not overlap with paragraph."
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L7a:
            java.util.List r8 = (java.util.List) r8
            return r8
    }
}
