package androidx.compose.animation.core;
/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: InfiniteAnimationPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "R", "it", "", "invoke", "(J)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InfiniteAnimationPolicyKt$withInfiniteAnimationFrameMillis$2<R> extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<java.lang.Long, R> {
    final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Long, R> $onFrame;

    public InfiniteAnimationPolicyKt$withInfiniteAnimationFrameMillis$2(kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r1) {
            r0 = this;
            r0.$onFrame = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    public final R invoke(long r4) {
            r3 = this;
            kotlin.jvm.functions.Function1<java.lang.Long, R> r0 = r3.$onFrame
            r1 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 / r1
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.Object r4 = r0.invoke(r4)
            return r4
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Long r3) {
            r2 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            long r0 = r3.longValue()
            java.lang.Object r3 = r2.invoke(r0)
            return r3
    }
}
