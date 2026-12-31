package kotlin.comparisons;
/* compiled from: Comparisons.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"}, k = 3, mv = {1, 9, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ComparisonsKt__ComparisonsKt$compareByDescending$1<T> implements java.util.Comparator {
    final /* synthetic */ kotlin.jvm.functions.Function1<T, java.lang.Comparable<?>> $selector;

    public ComparisonsKt__ComparisonsKt$compareByDescending$1(kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Comparable<?>> r1) {
            r0 = this;
            r0.$selector = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r2, T r3) {
            r1 = this;
            kotlin.jvm.functions.Function1<T, java.lang.Comparable<?>> r0 = r1.$selector
            java.lang.Object r3 = r0.invoke(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r2 = kotlin.comparisons.ComparisonsKt.compareValues(r3, r2)
            return r2
    }
}
