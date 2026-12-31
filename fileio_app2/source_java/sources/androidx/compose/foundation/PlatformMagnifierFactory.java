package androidx.compose.foundation;
/* compiled from: PlatformMagnifier.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\ba\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017JR\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/PlatformMagnifierFactory;", "", "canUpdateZoom", "", "getCanUpdateZoom", "()Z", "create", "Landroidx/compose/foundation/PlatformMagnifier;", "view", "Landroid/view/View;", "useTextDefault", "size", "Landroidx/compose/ui/unit/DpSize;", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "elevation", "clippingEnabled", "density", "Landroidx/compose/ui/unit/Density;", "initialZoom", "", "create-nHHXs2Y", "(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/Density;F)Landroidx/compose/foundation/PlatformMagnifier;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PlatformMagnifierFactory {
    public static final androidx.compose.foundation.PlatformMagnifierFactory.Companion Companion = null;

    /* compiled from: PlatformMagnifier.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/PlatformMagnifierFactory$Companion;", "", "()V", "getForCurrentPlatform", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.foundation.PlatformMagnifierFactory.Companion $$INSTANCE = null;

        static {
                androidx.compose.foundation.PlatformMagnifierFactory$Companion r0 = new androidx.compose.foundation.PlatformMagnifierFactory$Companion
                r0.<init>()
                androidx.compose.foundation.PlatformMagnifierFactory.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.foundation.PlatformMagnifierFactory getForCurrentPlatform() {
                r3 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                boolean r0 = androidx.compose.foundation.Magnifier_androidKt.isPlatformMagnifierSupported$default(r2, r0, r1)
                if (r0 == 0) goto L19
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 28
                if (r0 != r1) goto L14
                androidx.compose.foundation.PlatformMagnifierFactoryApi28Impl r0 = androidx.compose.foundation.PlatformMagnifierFactoryApi28Impl.INSTANCE
                androidx.compose.foundation.PlatformMagnifierFactory r0 = (androidx.compose.foundation.PlatformMagnifierFactory) r0
                goto L18
            L14:
                androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl r0 = androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl.INSTANCE
                androidx.compose.foundation.PlatformMagnifierFactory r0 = (androidx.compose.foundation.PlatformMagnifierFactory) r0
            L18:
                return r0
            L19:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Magnifier is only supported on API level 28 and higher."
                r0.<init>(r1)
                throw r0
        }
    }

    static {
            androidx.compose.foundation.PlatformMagnifierFactory$Companion r0 = androidx.compose.foundation.PlatformMagnifierFactory.Companion.$$INSTANCE
            androidx.compose.foundation.PlatformMagnifierFactory.Companion = r0
            return
    }

    /* renamed from: create-nHHXs2Y  reason: not valid java name */
    androidx.compose.foundation.PlatformMagnifier mo327createnHHXs2Y(android.view.View r1, boolean r2, long r3, float r5, float r6, boolean r7, androidx.compose.ui.unit.Density r8, float r9);

    boolean getCanUpdateZoom();
}
