package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutPrefetchState.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0005\u001a\u00020\u0006*\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004¨\u0006\t"}, d2 = {"TraversablePrefetchStateNodeKey", "", "ZeroConstraints", "Landroidx/compose/ui/unit/Constraints;", "J", "traversablePrefetchState", "Landroidx/compose/ui/Modifier;", "lazyLayoutPrefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutPrefetchStateKt {
    private static final java.lang.String TraversablePrefetchStateNodeKey = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode";
    private static final long ZeroConstraints = 0;

    static {
            r4 = 5
            r5 = 0
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchStateKt.ZeroConstraints = r0
            return
    }

    public static final /* synthetic */ long access$getZeroConstraints$p() {
            long r0 = androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchStateKt.ZeroConstraints
            return r0
    }

    public static final androidx.compose.ui.Modifier traversablePrefetchState(androidx.compose.ui.Modifier r1, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r2) {
            if (r2 == 0) goto L11
            androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement r0 = new androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement
            r0.<init>(r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r1.then(r0)
            if (r2 != 0) goto L10
            goto L11
        L10:
            r1 = r2
        L11:
            return r1
    }
}
