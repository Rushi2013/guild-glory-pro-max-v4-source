package androidx.compose.ui.graphics.layer;
/* compiled from: GraphicsViewLayer.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/layer/OutlineUtils;", "", "()V", "hasRetrievedMethod", "", "rebuildOutlineMethod", "Ljava/lang/reflect/Method;", "rebuildOutline", "view", "Landroid/view/View;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class OutlineUtils {
    public static final androidx.compose.ui.graphics.layer.OutlineUtils INSTANCE = null;
    private static boolean hasRetrievedMethod;
    private static java.lang.reflect.Method rebuildOutlineMethod;

    static {
            androidx.compose.ui.graphics.layer.OutlineUtils r0 = new androidx.compose.ui.graphics.layer.OutlineUtils
            r0.<init>()
            androidx.compose.ui.graphics.layer.OutlineUtils.INSTANCE = r0
            return
    }

    private OutlineUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean rebuildOutline(android.view.View r1) {
            r0 = this;
            r1.invalidateOutline()
            r1 = 1
            return r1
    }
}
