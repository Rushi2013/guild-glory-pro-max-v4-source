package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridSpan.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"GridItemSpan", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "currentLineSpan", "", "(I)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridSpanKt {
    public static final long GridItemSpan(int r2) {
            if (r2 <= 0) goto L8
            long r0 = (long) r2
            long r0 = androidx.compose.foundation.lazy.grid.GridItemSpan.m801constructorimpl(r0)
            return r0
        L8:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The span value should be higher than 0"
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
    }
}
