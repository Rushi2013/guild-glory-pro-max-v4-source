package androidx.activity;
/* compiled from: ComponentActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/activity/OnBackPressedDispatcher;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ComponentActivity$onBackPressedDispatcher$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0<androidx.activity.OnBackPressedDispatcher> {
    final /* synthetic */ androidx.activity.ComponentActivity this$0;

    /* renamed from: $r8$lambda$7nDo5shEc-znL0-0m1RgMrbFSRc  reason: not valid java name */
    public static /* synthetic */ void m4$r8$lambda$7nDo5shEcznL00m1RgMrbFSRc(androidx.activity.ComponentActivity r0, androidx.activity.OnBackPressedDispatcher r1) {
            invoke$lambda$2$lambda$1(r0, r1)
            return
    }

    public static /* synthetic */ void $r8$lambda$CHhhchKgxv4troYgPiLxbYJzGns(androidx.activity.ComponentActivity r0) {
            invoke$lambda$0(r0)
            return
    }

    ComponentActivity$onBackPressedDispatcher$2(androidx.activity.ComponentActivity r1) {
            r0 = this;
            r0.this$0 = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    private static final void invoke$lambda$0(androidx.activity.ComponentActivity r2) {
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.activity.ComponentActivity.access$onBackPressed$s1027565324(r2)     // Catch: java.lang.NullPointerException -> La java.lang.IllegalStateException -> L19
            goto L26
        La:
            r2 = move-exception
            java.lang.String r0 = r2.getMessage()
            java.lang.String r1 = "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L18
            goto L26
        L18:
            throw r2
        L19:
            r2 = move-exception
            java.lang.String r0 = r2.getMessage()
            java.lang.String r1 = "Can not perform this action after onSaveInstanceState"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L27
        L26:
            return
        L27:
            throw r2
    }

    private static final void invoke$lambda$2$lambda$1(androidx.activity.ComponentActivity r1, androidx.activity.OnBackPressedDispatcher r2) {
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "$dispatcher"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.activity.ComponentActivity.access$addObserverForBackInvoker(r1, r2)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final androidx.activity.OnBackPressedDispatcher invoke() {
            r4 = this;
            androidx.activity.OnBackPressedDispatcher r0 = new androidx.activity.OnBackPressedDispatcher
            androidx.activity.ComponentActivity r1 = r4.this$0
            androidx.activity.ComponentActivity$onBackPressedDispatcher$2$$ExternalSyntheticLambda0 r2 = new androidx.activity.ComponentActivity$onBackPressedDispatcher$2$$ExternalSyntheticLambda0
            r2.<init>(r1)
            r0.<init>(r2)
            androidx.activity.ComponentActivity r1 = r4.this$0
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r2 < r3) goto L37
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L34
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r2.<init>(r3)
            androidx.activity.ComponentActivity$onBackPressedDispatcher$2$$ExternalSyntheticLambda1 r3 = new androidx.activity.ComponentActivity$onBackPressedDispatcher$2$$ExternalSyntheticLambda1
            r3.<init>(r1, r0)
            r2.post(r3)
            goto L37
        L34:
            androidx.activity.ComponentActivity.access$addObserverForBackInvoker(r1, r0)
        L37:
            return r0
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ androidx.activity.OnBackPressedDispatcher invoke() {
            r1 = this;
            androidx.activity.OnBackPressedDispatcher r0 = r1.invoke()
            return r0
    }
}
