package kotlinx.coroutines.selects;
/* compiled from: SelectUnbiased.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aE\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u001f\b\u0004\u0010\u0002\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086Hø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"selectUnbiased", "R", "builder", "Lkotlin/Function1;", "Lkotlinx/coroutines/selects/SelectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class SelectUnbiasedKt {
    public static final <R> java.lang.Object selectUnbiased(kotlin.jvm.functions.Function1<? super kotlinx.coroutines.selects.SelectBuilder<? super R>, kotlin.Unit> r2, kotlin.coroutines.Continuation<? super R> r3) {
            kotlinx.coroutines.selects.UnbiasedSelectImplementation r0 = new kotlinx.coroutines.selects.UnbiasedSelectImplementation
            kotlin.coroutines.CoroutineContext r1 = r3.getContext()
            r0.<init>(r1)
            r2.invoke(r0)
            java.lang.Object r2 = r0.doSelect(r3)
            return r2
    }

    private static final <R> java.lang.Object selectUnbiased$$forInline(kotlin.jvm.functions.Function1<? super kotlinx.coroutines.selects.SelectBuilder<? super R>, kotlin.Unit> r0, kotlin.coroutines.Continuation<? super R> r1) {
            kotlinx.coroutines.selects.UnbiasedSelectImplementation r0 = new kotlinx.coroutines.selects.UnbiasedSelectImplementation
            r0 = 3
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = 0
            r0.getContext()
            throw r0
    }
}
