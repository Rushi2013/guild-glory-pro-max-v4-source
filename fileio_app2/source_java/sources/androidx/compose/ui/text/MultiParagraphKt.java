package androidx.compose.ui.text;
/* compiled from: MultiParagraph.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\u001e\u0010\u0006\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a\u001e\u0010\b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\nH\u0000\u001a<\u0010\u000b\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0013\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0014*\b\u0012\u0004\u0012\u0002H\u00140\u00032\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u00020\u00010\u0010H\u0082\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"findParagraphByIndex", "", "paragraphInfoList", "", "Landroidx/compose/ui/text/ParagraphInfo;", "index", "findParagraphByLineIndex", "lineIndex", "findParagraphByY", "y", "", "findParagraphsByRange", "", "range", "Landroidx/compose/ui/text/TextRange;", "action", "Lkotlin/Function1;", "findParagraphsByRange-Sb-Bc2M", "(Ljava/util/List;JLkotlin/jvm/functions/Function1;)V", "fastBinarySearch", "T", "comparison", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MultiParagraphKt {
    private static final <T> int fastBinarySearch(java.util.List<? extends T> r4, kotlin.jvm.functions.Function1<? super T, java.lang.Integer> r5) {
            int r0 = r4.size()
            int r0 = r0 + (-1)
            r1 = 0
        L7:
            if (r1 > r0) goto L26
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            java.lang.Object r3 = r4.get(r2)
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 >= 0) goto L20
            int r1 = r2 + 1
            goto L7
        L20:
            if (r3 <= 0) goto L25
            int r0 = r2 + (-1)
            goto L7
        L25:
            return r2
        L26:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
    }

    public static final int findParagraphByIndex(java.util.List<androidx.compose.ui.text.ParagraphInfo> r7, int r8) {
            int r0 = r7.size()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
        L8:
            if (r3 > r0) goto L2e
            int r4 = r3 + r0
            int r4 = r4 >>> r1
            java.lang.Object r5 = r7.get(r4)
            androidx.compose.ui.text.ParagraphInfo r5 = (androidx.compose.ui.text.ParagraphInfo) r5
            int r6 = r5.getStartIndex()
            if (r6 <= r8) goto L1b
            r5 = r1
            goto L24
        L1b:
            int r5 = r5.getEndIndex()
            if (r5 > r8) goto L23
            r5 = -1
            goto L24
        L23:
            r5 = r2
        L24:
            if (r5 >= 0) goto L29
            int r3 = r4 + 1
            goto L8
        L29:
            if (r5 <= 0) goto L30
            int r0 = r4 + (-1)
            goto L8
        L2e:
            int r3 = r3 + r1
            int r4 = -r3
        L30:
            return r4
    }

    public static final int findParagraphByLineIndex(java.util.List<androidx.compose.ui.text.ParagraphInfo> r7, int r8) {
            int r0 = r7.size()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
        L8:
            if (r3 > r0) goto L2e
            int r4 = r3 + r0
            int r4 = r4 >>> r1
            java.lang.Object r5 = r7.get(r4)
            androidx.compose.ui.text.ParagraphInfo r5 = (androidx.compose.ui.text.ParagraphInfo) r5
            int r6 = r5.getStartLineIndex()
            if (r6 <= r8) goto L1b
            r5 = r1
            goto L24
        L1b:
            int r5 = r5.getEndLineIndex()
            if (r5 > r8) goto L23
            r5 = -1
            goto L24
        L23:
            r5 = r2
        L24:
            if (r5 >= 0) goto L29
            int r3 = r4 + 1
            goto L8
        L29:
            if (r5 <= 0) goto L30
            int r0 = r4 + (-1)
            goto L8
        L2e:
            int r3 = r3 + r1
            int r4 = -r3
        L30:
            return r4
    }

    public static final int findParagraphByY(java.util.List<androidx.compose.ui.text.ParagraphInfo> r7, float r8) {
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r1 = 0
            if (r0 > 0) goto L7
            return r1
        L7:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r7)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            float r0 = r0.getBottom()
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 < 0) goto L1a
            int r7 = kotlin.collections.CollectionsKt.getLastIndex(r7)
            return r7
        L1a:
            int r0 = r7.size()
            r2 = 1
            int r0 = r0 - r2
            r3 = r1
        L21:
            if (r3 > r0) goto L4b
            int r4 = r3 + r0
            int r4 = r4 >>> r2
            java.lang.Object r5 = r7.get(r4)
            androidx.compose.ui.text.ParagraphInfo r5 = (androidx.compose.ui.text.ParagraphInfo) r5
            float r6 = r5.getTop()
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L36
            r5 = r2
            goto L41
        L36:
            float r5 = r5.getBottom()
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 > 0) goto L40
            r5 = -1
            goto L41
        L40:
            r5 = r1
        L41:
            if (r5 >= 0) goto L46
            int r3 = r4 + 1
            goto L21
        L46:
            if (r5 <= 0) goto L4d
            int r0 = r4 + (-1)
            goto L21
        L4b:
            int r3 = r3 + r2
            int r4 = -r3
        L4d:
            return r4
    }

    /* renamed from: findParagraphsByRange-Sb-Bc2M  reason: not valid java name */
    public static final void m5656findParagraphsByRangeSbBc2M(java.util.List<androidx.compose.ui.text.ParagraphInfo> r5, long r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.ParagraphInfo, kotlin.Unit> r8) {
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r6)
            int r0 = findParagraphByIndex(r5, r0)
            int r1 = r5.size()
        Lc:
            if (r0 >= r1) goto L2e
            java.lang.Object r2 = r5.get(r0)
            androidx.compose.ui.text.ParagraphInfo r2 = (androidx.compose.ui.text.ParagraphInfo) r2
            int r3 = r2.getStartIndex()
            int r4 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r6)
            if (r3 >= r4) goto L2e
            int r3 = r2.getStartIndex()
            int r4 = r2.getEndIndex()
            if (r3 == r4) goto L2b
            r8.invoke(r2)
        L2b:
            int r0 = r0 + 1
            goto Lc
        L2e:
            return
    }
}
