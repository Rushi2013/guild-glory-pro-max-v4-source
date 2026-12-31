package androidx.compose.runtime;
/* compiled from: HotReloader.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0007\u001a\u001e\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u0003H\u0007\u001a\u0010\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0007\u001a\u0010\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"clearCompositionErrors", "", "currentCompositionErrors", "", "Lkotlin/Pair;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "invalidateGroupsWithKey", "key", "", "simulateHotReload", "context", "", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HotReloaderKt {
    public static final void clearCompositionErrors() {
            androidx.compose.runtime.HotReloader$Companion r0 = androidx.compose.runtime.HotReloader.Companion
            r0.clearErrors$runtime_release()
            return
    }

    public static final java.util.List<kotlin.Pair<java.lang.Exception, java.lang.Boolean>> currentCompositionErrors() {
            androidx.compose.runtime.HotReloader$Companion r0 = androidx.compose.runtime.HotReloader.Companion
            java.util.List r0 = r0.getCurrentErrors$runtime_release()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r2)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L39
            java.lang.Object r2 = r0.next()
            androidx.compose.runtime.RecomposerErrorInfo r2 = (androidx.compose.runtime.RecomposerErrorInfo) r2
            java.lang.Exception r3 = r2.getCause()
            boolean r2 = r2.getRecoverable()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r3, r2)
            r1.add(r2)
            goto L19
        L39:
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    public static final void invalidateGroupsWithKey(int r1) {
            androidx.compose.runtime.HotReloader$Companion r0 = androidx.compose.runtime.HotReloader.Companion
            r0.invalidateGroupsWithKey$runtime_release(r1)
            return
    }

    public static final void simulateHotReload(java.lang.Object r1) {
            androidx.compose.runtime.HotReloader$Companion r0 = androidx.compose.runtime.HotReloader.Companion
            r0.simulateHotReload$runtime_release(r1)
            return
    }
}
