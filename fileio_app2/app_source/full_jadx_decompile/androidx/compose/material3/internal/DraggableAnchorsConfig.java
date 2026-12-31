package androidx.compose.material3.internal;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001a\u0010\t\u001a\u00020\n*\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0006H\u0086\u0004¢\u0006\u0002\u0010\fR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/material3/internal/DraggableAnchorsConfig;", "T", "", "()V", "anchors", "", "", "getAnchors$material3_release", "()Ljava/util/Map;", "at", "", "position", "(Ljava/lang/Object;F)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DraggableAnchorsConfig<T> {
    public static final int $stable = 8;
    private final java.util.Map<T, java.lang.Float> anchors;

    static {
            return
    }

    public DraggableAnchorsConfig() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r1.anchors = r0
            return
    }

    public final void at(T r2, float r3) {
            r1 = this;
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.util.Map<T, java.lang.Float> r0 = r1.anchors
            r0.put(r2, r3)
            return
    }

    public final java.util.Map<T, java.lang.Float> getAnchors$material3_release() {
            r1 = this;
            java.util.Map<T, java.lang.Float> r0 = r1.anchors
            return r0
    }
}
