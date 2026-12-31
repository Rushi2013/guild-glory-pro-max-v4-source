package androidx.compose.ui.graphics.layer;
/* compiled from: AndroidGraphicsLayer.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/layer/OutlineVerificationHelper;", "", "()V", "setPath", "", "outline", "Landroid/graphics/Outline;", "path", "Landroidx/compose/ui/graphics/Path;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OutlineVerificationHelper {
    public static final androidx.compose.ui.graphics.layer.OutlineVerificationHelper INSTANCE = null;

    static {
            androidx.compose.ui.graphics.layer.OutlineVerificationHelper r0 = new androidx.compose.ui.graphics.layer.OutlineVerificationHelper
            r0.<init>()
            androidx.compose.ui.graphics.layer.OutlineVerificationHelper.INSTANCE = r0
            return
    }

    private OutlineVerificationHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void setPath(android.graphics.Outline r2, androidx.compose.ui.graphics.Path r3) {
            r1 = this;
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r0 == 0) goto Le
            androidx.compose.ui.graphics.AndroidPath r3 = (androidx.compose.ui.graphics.AndroidPath) r3
            android.graphics.Path r3 = r3.getInternalPath()
            r2.setPath(r3)
            return
        Le:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "Unable to obtain android.graphics.Path"
            r2.<init>(r3)
            throw r2
    }
}
