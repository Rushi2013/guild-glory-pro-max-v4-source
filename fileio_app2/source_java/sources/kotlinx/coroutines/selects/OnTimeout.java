package kotlinx.coroutines.selects;
/* compiled from: OnTimeout.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0002R\u0017\u0010\u0005\u001a\u00020\u00068F¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/selects/OnTimeout;", "", "timeMillis", "", "(J)V", "selectClause", "Lkotlinx/coroutines/selects/SelectClause0;", "getSelectClause$annotations", "()V", "getSelectClause", "()Lkotlinx/coroutines/selects/SelectClause0;", "register", "", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "ignoredParam", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class OnTimeout {
    private final long timeMillis;

    public OnTimeout(long r1) {
            r0 = this;
            r0.<init>()
            r0.timeMillis = r1
            return
    }

    public static final /* synthetic */ void access$register(kotlinx.coroutines.selects.OnTimeout r0, kotlinx.coroutines.selects.SelectInstance r1, java.lang.Object r2) {
            r0.register(r1, r2)
            return
    }

    public static /* synthetic */ void getSelectClause$annotations() {
            return
    }

    private final void register(kotlinx.coroutines.selects.SelectInstance<?> r5, java.lang.Object r6) {
            r4 = this;
            long r0 = r4.timeMillis
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 > 0) goto Le
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            r5.selectInRegistrationPhase(r6)
            return
        Le:
            kotlinx.coroutines.selects.OnTimeout$register$$inlined$Runnable$1 r6 = new kotlinx.coroutines.selects.OnTimeout$register$$inlined$Runnable$1
            r6.<init>(r5, r4)
            java.lang.Runnable r6 = (java.lang.Runnable) r6
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            r0 = r5
            kotlinx.coroutines.selects.SelectImplementation r0 = (kotlinx.coroutines.selects.SelectImplementation) r0
            kotlin.coroutines.CoroutineContext r0 = r5.getContext()
            kotlinx.coroutines.Delay r1 = kotlinx.coroutines.DelayKt.getDelay(r0)
            long r2 = r4.timeMillis
            kotlinx.coroutines.DisposableHandle r6 = r1.invokeOnTimeout(r2, r6, r0)
            r5.disposeOnCompletion(r6)
            return
    }

    public final kotlinx.coroutines.selects.SelectClause0 getSelectClause() {
            r7 = this;
            kotlinx.coroutines.selects.SelectClause0Impl r6 = new kotlinx.coroutines.selects.SelectClause0Impl
            kotlinx.coroutines.selects.OnTimeout$selectClause$1 r0 = kotlinx.coroutines.selects.OnTimeout$selectClause$1.INSTANCE
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            r1 = 3
            java.lang.Object r0 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r0, r1)
            r2 = r0
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            kotlinx.coroutines.selects.SelectClause0 r6 = (kotlinx.coroutines.selects.SelectClause0) r6
            return r6
    }
}
