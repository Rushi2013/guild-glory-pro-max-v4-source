package kotlin.collections;
/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX WARN: Incorrect field signature: TK; */
/* compiled from: Collections.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "K", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class CollectionsKt__CollectionsKt$binarySearchBy$1<T> extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<T, java.lang.Integer> {
    final /* synthetic */ java.lang.Comparable $key;
    final /* synthetic */ kotlin.jvm.functions.Function1<T, K> $selector;

    /* JADX WARN: Incorrect types in method signature: (Lkotlin/jvm/functions/Function1<-TT;+TK;>;TK;)V */
    public CollectionsKt__CollectionsKt$binarySearchBy$1(kotlin.jvm.functions.Function1 r1, java.lang.Comparable r2) {
            r0 = this;
            r0.$selector = r1
            r0.$key = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Integer invoke(T r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<T, K> r0 = r1.$selector
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            java.lang.Comparable r0 = r1.$key
            int r2 = kotlin.comparisons.ComparisonsKt.compareValues(r2, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Integer invoke(java.lang.Object r1) {
            r0 = this;
            java.lang.Integer r1 = r0.invoke(r1)
            return r1
    }
}
