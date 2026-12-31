package androidx.compose.foundation.text.input.internal;
/* compiled from: EditingBuffer.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0006"}, d2 = {"updateRangeAfterDelete", "Landroidx/compose/ui/text/TextRange;", "target", "deleted", "updateRangeAfterDelete-pWDy79M", "(JJ)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EditingBufferKt {
    /* renamed from: updateRangeAfterDelete-pWDy79M  reason: not valid java name */
    public static final long m1144updateRangeAfterDeletepWDy79M(long r3, long r5) {
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r3)
            boolean r2 = androidx.compose.ui.text.TextRange.m5786intersects5zctL8(r5, r3)
            if (r2 == 0) goto L39
            boolean r2 = androidx.compose.ui.text.TextRange.m5774contains5zctL8(r5, r3)
            if (r2 == 0) goto L1a
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r5)
            r1 = r0
            goto L49
        L1a:
            boolean r3 = androidx.compose.ui.text.TextRange.m5774contains5zctL8(r3, r5)
            if (r3 == 0) goto L25
            int r3 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r5)
            goto L48
        L25:
            boolean r3 = androidx.compose.ui.text.TextRange.m5775containsimpl(r5, r0)
            if (r3 == 0) goto L34
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r5)
            int r3 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r5)
            goto L48
        L34:
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r5)
            goto L49
        L39:
            int r3 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r5)
            if (r1 <= r3) goto L49
            int r3 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r5)
            int r0 = r0 - r3
            int r3 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r5)
        L48:
            int r1 = r1 - r3
        L49:
            long r3 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            return r3
    }
}
