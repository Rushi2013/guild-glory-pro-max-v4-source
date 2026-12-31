package kotlin.sequences;
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00030\u0004B;\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u000bH\u0096\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lkotlin/sequences/MergingSequence;", "T1", "T2", "V", "Lkotlin/sequences/Sequence;", "sequence1", "sequence2", "transform", "Lkotlin/Function2;", "(Lkotlin/sequences/Sequence;Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function2;)V", "iterator", "", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class MergingSequence<T1, T2, V> implements kotlin.sequences.Sequence<V> {
    private final kotlin.sequences.Sequence<T1> sequence1;
    private final kotlin.sequences.Sequence<T2> sequence2;
    private final kotlin.jvm.functions.Function2<T1, T2, V> transform;

    public MergingSequence(kotlin.sequences.Sequence<? extends T1> r2, kotlin.sequences.Sequence<? extends T2> r3, kotlin.jvm.functions.Function2<? super T1, ? super T2, ? extends V> r4) {
            r1 = this;
            java.lang.String r0 = "sequence1"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "sequence2"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r1.<init>()
            r1.sequence1 = r2
            r1.sequence2 = r3
            r1.transform = r4
            return
    }

    public static final /* synthetic */ kotlin.sequences.Sequence access$getSequence1$p(kotlin.sequences.MergingSequence r0) {
            kotlin.sequences.Sequence<T1> r0 = r0.sequence1
            return r0
    }

    public static final /* synthetic */ kotlin.sequences.Sequence access$getSequence2$p(kotlin.sequences.MergingSequence r0) {
            kotlin.sequences.Sequence<T2> r0 = r0.sequence2
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$getTransform$p(kotlin.sequences.MergingSequence r0) {
            kotlin.jvm.functions.Function2<T1, T2, V> r0 = r0.transform
            return r0
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator<V> iterator() {
            r1 = this;
            kotlin.sequences.MergingSequence$iterator$1 r0 = new kotlin.sequences.MergingSequence$iterator$1
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }
}
