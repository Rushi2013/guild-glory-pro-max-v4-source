package androidx.activity;
/* compiled from: PipHintTracker.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Landroidx/activity/Api26Impl;", "", "()V", "setPipParamsSourceRectHint", "", "activity", "Landroid/app/Activity;", "hint", "Landroid/graphics/Rect;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Api26Impl {
    public static final androidx.activity.Api26Impl INSTANCE = null;

    static {
            androidx.activity.Api26Impl r0 = new androidx.activity.Api26Impl
            r0.<init>()
            androidx.activity.Api26Impl.INSTANCE = r0
            return
    }

    private Api26Impl() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void setPipParamsSourceRectHint(android.app.Activity r2, android.graphics.Rect r3) {
            r1 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "hint"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            android.app.PictureInPictureParams$Builder r0 = new android.app.PictureInPictureParams$Builder
            r0.<init>()
            android.app.PictureInPictureParams$Builder r3 = r0.setSourceRectHint(r3)
            android.app.PictureInPictureParams r3 = r3.build()
            r2.setPictureInPictureParams(r3)
            return
    }
}
