package androidx.lifecycle;
/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: WithLifecycleState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "R", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class WithLifecycleStateKt$withStateAtLeastUnchecked$2<R> extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0<R> {
    final /* synthetic */ kotlin.jvm.functions.Function0<R> $block;

    public WithLifecycleStateKt$withStateAtLeastUnchecked$2(kotlin.jvm.functions.Function0<? extends R> r1) {
            r0 = this;
            r0.$block = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final R invoke() {
            r1 = this;
            kotlin.jvm.functions.Function0<R> r0 = r1.$block
            java.lang.Object r0 = r0.invoke()
            return r0
    }
}
