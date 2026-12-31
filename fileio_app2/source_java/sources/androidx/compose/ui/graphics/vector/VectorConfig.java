package androidx.compose.ui.graphics.vector;
/* compiled from: VectorPainter.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0006\u0010\u0006\u001a\u0002H\u0003H\u0016¢\u0006\u0002\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorConfig;", "", "getOrDefault", "T", "property", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "defaultValue", "(Landroidx/compose/ui/graphics/vector/VectorProperty;Ljava/lang/Object;)Ljava/lang/Object;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface VectorConfig {

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static <T> T getOrDefault(androidx.compose.ui.graphics.vector.VectorConfig r0, androidx.compose.ui.graphics.vector.VectorProperty<T> r1, T r2) {
                java.lang.Object r0 = androidx.compose.ui.graphics.vector.VectorConfig.access$getOrDefault$jd(r0, r1, r2)
                return r0
        }
    }

    static /* synthetic */ java.lang.Object access$getOrDefault$jd(androidx.compose.ui.graphics.vector.VectorConfig r0, androidx.compose.ui.graphics.vector.VectorProperty r1, java.lang.Object r2) {
            java.lang.Object r0 = super.getOrDefault(r1, r2)
            return r0
    }

    default <T> T getOrDefault(androidx.compose.ui.graphics.vector.VectorProperty<T> r1, T r2) {
            r0 = this;
            return r2
    }
}
