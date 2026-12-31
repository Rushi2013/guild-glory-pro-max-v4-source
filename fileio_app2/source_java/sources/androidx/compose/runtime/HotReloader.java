package androidx.compose.runtime;
/* compiled from: HotReloader.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/HotReloader;", "", "()V", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class HotReloader {
    public static final androidx.compose.runtime.HotReloader.Companion Companion = null;

    /* compiled from: HotReloader.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0003\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\u0005J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0002\b\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0001H\u0002J\u0010\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0002J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0001H\u0001¢\u0006\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/HotReloader$Companion;", "", "()V", "clearErrors", "", "clearErrors$runtime_release", "getCurrentErrors", "", "Landroidx/compose/runtime/RecomposerErrorInfo;", "getCurrentErrors$runtime_release", "invalidateGroupsWithKey", "key", "", "invalidateGroupsWithKey$runtime_release", "loadStateAndCompose", "token", "saveStateAndDispose", "context", "simulateHotReload", "simulateHotReload$runtime_release", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private final void loadStateAndCompose(java.lang.Object r2) {
                r1 = this;
                androidx.compose.runtime.Recomposer$Companion r0 = androidx.compose.runtime.Recomposer.Companion
                r0.loadStateAndComposeForHotReload$runtime_release(r2)
                return
        }

        private final java.lang.Object saveStateAndDispose(java.lang.Object r1) {
                r0 = this;
                androidx.compose.runtime.Recomposer$Companion r1 = androidx.compose.runtime.Recomposer.Companion
                java.lang.Object r1 = r1.saveStateAndDisposeForHotReload$runtime_release()
                return r1
        }

        public final void clearErrors$runtime_release() {
                r1 = this;
                androidx.compose.runtime.Recomposer$Companion r0 = androidx.compose.runtime.Recomposer.Companion
                r0.clearErrors$runtime_release()
                return
        }

        public final java.util.List<androidx.compose.runtime.RecomposerErrorInfo> getCurrentErrors$runtime_release() {
                r1 = this;
                androidx.compose.runtime.Recomposer$Companion r0 = androidx.compose.runtime.Recomposer.Companion
                java.util.List r0 = r0.getCurrentErrors$runtime_release()
                return r0
        }

        public final void invalidateGroupsWithKey$runtime_release(int r2) {
                r1 = this;
                androidx.compose.runtime.Recomposer$Companion r0 = androidx.compose.runtime.Recomposer.Companion
                r0.invalidateGroupsWithKey$runtime_release(r2)
                return
        }

        public final void simulateHotReload$runtime_release(java.lang.Object r1) {
                r0 = this;
                java.lang.Object r1 = r0.saveStateAndDispose(r1)
                r0.loadStateAndCompose(r1)
                return
        }
    }

    static {
            androidx.compose.runtime.HotReloader$Companion r0 = new androidx.compose.runtime.HotReloader$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.HotReloader.Companion = r0
            return
    }

    public HotReloader() {
            r0 = this;
            r0.<init>()
            return
    }
}
