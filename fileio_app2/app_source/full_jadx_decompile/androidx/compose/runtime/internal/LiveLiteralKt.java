package androidx.compose.runtime.internal;
/* compiled from: LiveLiteral.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\b\u0010\f\u001a\u00020\rH\u0007\u001a)\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00100\u000f\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u0002H\u0010H\u0007¢\u0006\u0002\u0010\u0013\u001a\u001a\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0007\"&\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u00018\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0002\u0010\u0005\":\u0010\u0006\u001a.\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0007j\u0016\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"<set-?>", "", "isLiveLiteralsEnabled", "isLiveLiteralsEnabled$annotations", "()V", "()Z", "liveLiteralCache", "Ljava/util/HashMap;", "", "Landroidx/compose/runtime/MutableState;", "", "Lkotlin/collections/HashMap;", "enableLiveLiterals", "", "liveLiteral", "Landroidx/compose/runtime/State;", "T", "key", "value", "(Ljava/lang/String;Ljava/lang/Object;)Landroidx/compose/runtime/State;", "updateLiveLiteralValue", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LiveLiteralKt {
    private static boolean isLiveLiteralsEnabled;
    private static final java.util.HashMap<java.lang.String, androidx.compose.runtime.MutableState<java.lang.Object>> liveLiteralCache = null;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            androidx.compose.runtime.internal.LiveLiteralKt.liveLiteralCache = r0
            return
    }

    public static final void enableLiveLiterals() {
            r0 = 1
            androidx.compose.runtime.internal.LiveLiteralKt.isLiveLiteralsEnabled = r0
            return
    }

    public static final boolean isLiveLiteralsEnabled() {
            boolean r0 = androidx.compose.runtime.internal.LiveLiteralKt.isLiveLiteralsEnabled
            return r0
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static /* synthetic */ void isLiveLiteralsEnabled$annotations() {
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final <T> androidx.compose.runtime.State<T> liveLiteral(java.lang.String r3, T r4) {
            java.util.HashMap<java.lang.String, androidx.compose.runtime.MutableState<java.lang.Object>> r0 = androidx.compose.runtime.internal.LiveLiteralKt.liveLiteralCache
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r3)
            if (r1 != 0) goto L13
            r1 = 2
            r2 = 0
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r2, r1, r2)
            r0.put(r3, r1)
        L13:
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.State<T of androidx.compose.runtime.internal.LiveLiteralKt.liveLiteral>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            androidx.compose.runtime.State r1 = (androidx.compose.runtime.State) r1
            return r1
    }

    public static final void updateLiveLiteralValue(java.lang.String r3, java.lang.Object r4) {
            java.util.HashMap<java.lang.String, androidx.compose.runtime.MutableState<java.lang.Object>> r0 = androidx.compose.runtime.internal.LiveLiteralKt.liveLiteralCache
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r3)
            if (r1 != 0) goto L15
            r1 = 2
            r2 = 0
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r2, r1, r2)
            r0.put(r3, r1)
            r3 = 0
            goto L16
        L15:
            r3 = 1
        L16:
            androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
            if (r3 == 0) goto L1d
            r1.setValue(r4)
        L1d:
            return
    }
}
