package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutItemProvider.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0001¨\u0006\u0006"}, d2 = {"findIndexByKey", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "key", "", "lastKnownIndex", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutItemProviderKt {
    public static final int findIndexByKey(androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r1, java.lang.Object r2, int r3) {
            if (r2 == 0) goto L22
            int r0 = r1.getItemCount()
            if (r0 != 0) goto L9
            goto L22
        L9:
            int r0 = r1.getItemCount()
            if (r3 >= r0) goto L1a
            java.lang.Object r0 = r1.getKey(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L1a
            return r3
        L1a:
            int r1 = r1.getIndex(r2)
            r2 = -1
            if (r1 == r2) goto L22
            return r1
        L22:
            return r3
    }
}
