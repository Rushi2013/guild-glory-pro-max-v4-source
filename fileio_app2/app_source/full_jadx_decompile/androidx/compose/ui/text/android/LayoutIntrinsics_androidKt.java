package androidx.compose.ui.text.android;
/* compiled from: LayoutIntrinsics.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H\u0002¨\u0006\u000b"}, d2 = {"minIntrinsicWidth", "", "text", "", "paint", "Landroid/text/TextPaint;", "shouldIncreaseMaxIntrinsic", "", "desiredWidth", "charSequence", "textPaint", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutIntrinsics_androidKt {
    public static /* synthetic */ int $r8$lambda$YaJM_KIWhbbdwtoHjAWE3OCARfw(kotlin.Pair r0, kotlin.Pair r1) {
            int r0 = minIntrinsicWidth$lambda$0(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$shouldIncreaseMaxIntrinsic(float r0, java.lang.CharSequence r1, android.text.TextPaint r2) {
            boolean r0 = shouldIncreaseMaxIntrinsic(r0, r1, r2)
            return r0
    }

    public static final float minIntrinsicWidth(java.lang.CharSequence r8, android.text.TextPaint r9) {
            java.util.Locale r0 = r9.getTextLocale()
            java.text.BreakIterator r0 = java.text.BreakIterator.getLineInstance(r0)
            androidx.compose.ui.text.android.CharSequenceCharacterIterator r1 = new androidx.compose.ui.text.android.CharSequenceCharacterIterator
            int r2 = r8.length()
            r3 = 0
            r1.<init>(r8, r3, r2)
            java.text.CharacterIterator r1 = (java.text.CharacterIterator) r1
            r0.setText(r1)
            java.util.PriorityQueue r1 = new java.util.PriorityQueue
            androidx.compose.ui.text.android.LayoutIntrinsics_androidKt$$ExternalSyntheticLambda0 r2 = new androidx.compose.ui.text.android.LayoutIntrinsics_androidKt$$ExternalSyntheticLambda0
            r2.<init>()
            r4 = 10
            r1.<init>(r4, r2)
            int r2 = r0.next()
        L27:
            r7 = r3
            r3 = r2
            r2 = r7
            r5 = -1
            if (r3 == r5) goto L7d
            int r5 = r1.size()
            if (r5 >= r4) goto L44
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            r5.<init>(r2, r6)
            r1.add(r5)
            goto L78
        L44:
            java.lang.Object r5 = r1.peek()
            kotlin.Pair r5 = (kotlin.Pair) r5
            if (r5 == 0) goto L78
            java.lang.Object r6 = r5.getSecond()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.Object r5 = r5.getFirst()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            int r6 = r6 - r5
            int r5 = r3 - r2
            if (r6 >= r5) goto L78
            r1.poll()
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            r5.<init>(r2, r6)
            r1.add(r5)
        L78:
            int r2 = r0.next()
            goto L27
        L7d:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r0 = r1.iterator()
            r1 = 0
        L84:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lad
            java.lang.Object r2 = r0.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r3 = r2.component1()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.component2()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            float r2 = android.text.Layout.getDesiredWidth(r8, r3, r2, r9)
            float r1 = java.lang.Math.max(r1, r2)
            goto L84
        Lad:
            return r1
    }

    private static final int minIntrinsicWidth$lambda$0(kotlin.Pair r1, kotlin.Pair r2) {
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Object r1 = r1.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r0 = r0 - r1
            java.lang.Object r1 = r2.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r2 = r2.getFirst()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r1 = r1 - r2
            int r0 = r0 - r1
            return r0
    }

    private static final boolean shouldIncreaseMaxIntrinsic(float r1, java.lang.CharSequence r2, android.text.TextPaint r3) {
            r0 = 0
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 != 0) goto L6
            goto L24
        L6:
            boolean r1 = r2 instanceof android.text.Spanned
            if (r1 == 0) goto L1c
            android.text.Spanned r2 = (android.text.Spanned) r2
            java.lang.Class<androidx.compose.ui.text.android.style.LetterSpacingSpanPx> r1 = androidx.compose.ui.text.android.style.LetterSpacingSpanPx.class
            boolean r1 = androidx.compose.ui.text.android.SpannedExtensions_androidKt.hasSpan(r2, r1)
            if (r1 != 0) goto L26
            java.lang.Class<androidx.compose.ui.text.android.style.LetterSpacingSpanEm> r1 = androidx.compose.ui.text.android.style.LetterSpacingSpanEm.class
            boolean r1 = androidx.compose.ui.text.android.SpannedExtensions_androidKt.hasSpan(r2, r1)
            if (r1 != 0) goto L26
        L1c:
            float r1 = r3.getLetterSpacing()
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 != 0) goto L26
        L24:
            r1 = 0
            goto L27
        L26:
            r1 = 1
        L27:
            return r1
    }
}
