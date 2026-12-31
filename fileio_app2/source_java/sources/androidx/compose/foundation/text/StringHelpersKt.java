package androidx.compose.foundation.text;
/* compiled from: StringHelpers.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0019\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"findParagraphEnd", "", "", "startIndex", "findParagraphStart", "getParagraphBoundary", "Landroidx/compose/ui/text/TextRange;", "index", "(Ljava/lang/CharSequence;I)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StringHelpersKt {
    public static final int findParagraphEnd(java.lang.CharSequence r3, int r4) {
            int r0 = r3.length()
        L4:
            if (r4 >= r0) goto L12
            char r1 = r3.charAt(r4)
            r2 = 10
            if (r1 != r2) goto Lf
            return r4
        Lf:
            int r4 = r4 + 1
            goto L4
        L12:
            int r3 = r3.length()
            return r3
    }

    public static final int findParagraphStart(java.lang.CharSequence r2, int r3) {
        L0:
            if (r3 <= 0) goto L10
            int r0 = r3 + (-1)
            char r0 = r2.charAt(r0)
            r1 = 10
            if (r0 != r1) goto Ld
            return r3
        Ld:
            int r3 = r3 + (-1)
            goto L0
        L10:
            r2 = 0
            return r2
    }

    public static final long getParagraphBoundary(java.lang.CharSequence r1, int r2) {
            int r0 = findParagraphStart(r1, r2)
            int r1 = findParagraphEnd(r1, r2)
            long r1 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            return r1
    }
}
