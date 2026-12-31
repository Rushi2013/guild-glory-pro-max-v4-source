package androidx.compose.ui.platform;
/* compiled from: JvmActuals.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0000\u001a*\u0010\u0005\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\tH\u0081\b¢\u0006\u0002\u0010\n\u001a\f\u0010\u000b\u001a\u00020\u0003*\u00020\u0003H\u0000*\f\b\u0000\u0010\f\"\u00020\r2\u00020\r¨\u0006\u000e"}, d2 = {"simpleIdentityToString", "", "obj", "", "name", "synchronized", "R", "lock", "block", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "nativeClass", "AtomicInt", "Ljava/util/concurrent/atomic/AtomicInteger;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class JvmActuals_jvmKt {
    public static /* synthetic */ void AtomicInt$annotations() {
            return
    }

    public static final java.lang.Object nativeClass(java.lang.Object r0) {
            java.lang.Class r0 = r0.getClass()
            return r0
    }

    public static final java.lang.String simpleIdentityToString(java.lang.Object r1, java.lang.String r2) {
            if (r2 != 0) goto L1d
            java.lang.Class r2 = r1.getClass()
            boolean r2 = r2.isAnonymousClass()
            if (r2 == 0) goto L15
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getName()
            goto L1d
        L15:
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getSimpleName()
        L1d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 64
            java.lang.StringBuilder r2 = r2.append(r0)
            kotlin.jvm.internal.StringCompanionObject r0 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            int r1 = java.lang.System.identityHashCode(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0 = 1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r0 = "%07x"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            java.lang.String r0 = "format(format, *args)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            return r1
    }

    /* renamed from: synchronized  reason: not valid java name */
    public static final <R> R m5541synchronized(java.lang.Object r1, kotlin.jvm.functions.Function0<? extends R> r2) {
            monitor-enter(r1)
            r0 = 1
            java.lang.Object r2 = r2.invoke()     // Catch: java.lang.Throwable -> Le
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            monitor-exit(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return r2
        Le:
            r2 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            monitor-exit(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r2
    }
}
