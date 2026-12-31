package androidx.compose.ui.text;
/* compiled from: TextRange.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\u0010\r\n\u0002\b\u0004\u001a\u0013\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u001a\u001b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007\u001a\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0002\u001a$\u0010\n\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"TextRange", "Landroidx/compose/ui/text/TextRange;", "index", "", "(I)J", "start", "end", "(II)J", "packWithCheck", "", "coerceIn", "minimumValue", "maximumValue", "coerceIn-8ffj60Q", "(JII)J", "substring", "", "", "range", "substring-FDrldGo", "(Ljava/lang/CharSequence;J)Ljava/lang/String;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextRangeKt {
    public static final long TextRange(int r2) {
            long r0 = TextRange(r2, r2)
            return r0
    }

    public static final long TextRange(int r0, int r1) {
            long r0 = packWithCheck(r0, r1)
            long r0 = androidx.compose.ui.text.TextRange.m5773constructorimpl(r0)
            return r0
    }

    /* renamed from: coerceIn-8ffj60Q  reason: not valid java name */
    public static final long m5790coerceIn8ffj60Q(long r2, int r4, int r5) {
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r4, r5)
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            int r4 = kotlin.ranges.RangesKt.coerceIn(r1, r4, r5)
            int r5 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            if (r0 != r5) goto L1e
            int r5 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            if (r4 == r5) goto L1d
            goto L1e
        L1d:
            return r2
        L1e:
            long r2 = TextRange(r0, r4)
            return r2
    }

    private static final long packWithCheck(int r4, int r5) {
            r0 = 93
            java.lang.String r1 = ", end: "
            if (r4 < 0) goto L3a
            if (r5 < 0) goto L15
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
        L15:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "end cannot be negative. [start: "
            r2.<init>(r3)
            java.lang.StringBuilder r4 = r2.append(r4)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L3a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "start cannot be negative. [start: "
            r2.<init>(r3)
            java.lang.StringBuilder r4 = r2.append(r4)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    /* renamed from: substring-FDrldGo  reason: not valid java name */
    public static final java.lang.String m5791substringFDrldGo(java.lang.CharSequence r1, long r2) {
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
            int r2 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
            java.lang.CharSequence r1 = r1.subSequence(r0, r2)
            java.lang.String r1 = r1.toString()
            return r1
    }
}
