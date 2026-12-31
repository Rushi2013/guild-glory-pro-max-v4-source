package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "command", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidComposeView$snapshotObserver$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<? extends kotlin.Unit>, kotlin.Unit> {
    final /* synthetic */ androidx.compose.ui.platform.AndroidComposeView this$0;

    /* renamed from: $r8$lambda$qAcahJELYuNmmyjvdiPCGfm-xzQ  reason: not valid java name */
    public static /* synthetic */ void m5504$r8$lambda$qAcahJELYuNmmyjvdiPCGfmxzQ(kotlin.jvm.functions.Function0 r0) {
            invoke$lambda$0(r0)
            return
    }

    AndroidComposeView$snapshotObserver$1(androidx.compose.ui.platform.AndroidComposeView r1) {
            r0 = this;
            r0.this$0 = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    private static final void invoke$lambda$0(kotlin.jvm.functions.Function0 r0) {
            r0.invoke()
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(kotlin.jvm.functions.Function0<? extends kotlin.Unit> r1) {
            r0 = this;
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.invoke2(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.this$0
            android.os.Handler r0 = r0.getHandler()
            if (r0 == 0) goto Ld
            android.os.Looper r0 = r0.getLooper()
            goto Le
        Ld:
            r0 = 0
        Le:
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r0 != r1) goto L18
            r3.invoke()
            goto L28
        L18:
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.this$0
            android.os.Handler r0 = r0.getHandler()
            if (r0 == 0) goto L28
            androidx.compose.ui.platform.AndroidComposeView$snapshotObserver$1$$ExternalSyntheticLambda0 r1 = new androidx.compose.ui.platform.AndroidComposeView$snapshotObserver$1$$ExternalSyntheticLambda0
            r1.<init>(r3)
            r0.post(r1)
        L28:
            return
    }
}
