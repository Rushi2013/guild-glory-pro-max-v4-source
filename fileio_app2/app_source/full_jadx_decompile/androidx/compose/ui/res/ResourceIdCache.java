package androidx.compose.ui.res;
/* compiled from: Resources.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/ui/res/ResourceIdCache;", "", "()V", "resIdPathMap", "Landroidx/collection/MutableIntObjectMap;", "Landroid/util/TypedValue;", "clear", "", "resolveResourcePath", "res", "Landroid/content/res/Resources;", "id", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ResourceIdCache {
    public static final int $stable = 8;
    private final androidx.collection.MutableIntObjectMap<android.util.TypedValue> resIdPathMap;

    static {
            return
    }

    public ResourceIdCache() {
            r4 = this;
            r4.<init>()
            androidx.collection.MutableIntObjectMap r0 = new androidx.collection.MutableIntObjectMap
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            r4.resIdPathMap = r0
            return
    }

    public final void clear() {
            r1 = this;
            monitor-enter(r1)
            androidx.collection.MutableIntObjectMap<android.util.TypedValue> r0 = r1.resIdPathMap     // Catch: java.lang.Throwable -> La
            r0.clear()     // Catch: java.lang.Throwable -> La
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return
        La:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    public final android.util.TypedValue resolveResourcePath(android.content.res.Resources r3, int r4) {
            r2 = this;
            monitor-enter(r2)
            androidx.collection.MutableIntObjectMap<android.util.TypedValue> r0 = r2.resIdPathMap     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L1b
            android.util.TypedValue r0 = (android.util.TypedValue) r0     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L19
            android.util.TypedValue r0 = new android.util.TypedValue     // Catch: java.lang.Throwable -> L1b
            r0.<init>()     // Catch: java.lang.Throwable -> L1b
            r1 = 1
            r3.getValue(r4, r0, r1)     // Catch: java.lang.Throwable -> L1b
            androidx.collection.MutableIntObjectMap<android.util.TypedValue> r3 = r2.resIdPathMap     // Catch: java.lang.Throwable -> L1b
            r3.put(r4, r0)     // Catch: java.lang.Throwable -> L1b
        L19:
            monitor-exit(r2)
            return r0
        L1b:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
    }
}
