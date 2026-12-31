package androidx.compose.runtime.collection;
/* compiled from: MutableVector.kt */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u0003:\u0003stuB\u001f\b\u0001\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00028\u0000¢\u0006\u0002\u0010\u001eJ\u001b\u0010\u001b\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00028\u0000¢\u0006\u0002\u0010!J\u0017\u0010\"\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0086\bJ\u0019\u0010\"\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010$J\u001c\u0010\"\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u001c\u0010\"\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000%J\u001c\u0010\"\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000&J\u0014\u0010\"\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000%J\u0017\u0010\"\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0086\bJ(\u0010'\u001a\u00020\u001c2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018J\u0006\u0010+\u001a\u00020\u001fJ\u0016\u0010,\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\u001eJ\u0014\u0010-\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u0014\u0010-\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000%J\u0014\u0010-\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000&J\u0014\u0010.\u001a\u00020\u001c2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u000e\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u0007J\u000b\u00102\u001a\u00028\u0000¢\u0006\u0002\u00103J-\u00102\u001a\u00028\u00002\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00104J\u0010\u00105\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0002\u00103J/\u00105\u001a\u0004\u0018\u00018\u00002\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00104JP\u00106\u001a\u0002H7\"\u0004\b\u0001\u001072\u0006\u00108\u001a\u0002H72'\u00109\u001a#\u0012\u0013\u0012\u0011H7¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H70:H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010>Je\u0010?\u001a\u0002H7\"\u0004\b\u0001\u001072\u0006\u00108\u001a\u0002H72<\u00109\u001a8\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H7¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H70@H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010AJP\u0010B\u001a\u0002H7\"\u0004\b\u0001\u001072\u0006\u00108\u001a\u0002H72'\u00109\u001a#\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u0011H7¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u0004\u0012\u0002H70:H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010>Je\u0010C\u001a\u0002H7\"\u0004\b\u0001\u001072\u0006\u00108\u001a\u0002H72<\u00109\u001a8\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b( \u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u0011H7¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u0004\u0012\u0002H70@H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010AJ(\u0010D\u001a\u00020\u001f2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001f0)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J.\u0010F\u001a\u00020\u001f2\u0018\u0010E\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001f0:H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J(\u0010G\u001a\u00020\u001f2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001f0)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J.\u0010H\u001a\u00020\u001f2\u0018\u0010E\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001f0:H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0016\u0010I\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u0007H\u0086\n¢\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00028\u0000¢\u0006\u0002\u0010LJ(\u0010M\u001a\u00020\u00072\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J(\u0010N\u001a\u00020\u00072\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0006\u0010O\u001a\u00020\u001cJ\u0006\u0010P\u001a\u00020\u001cJ\u000b\u0010Q\u001a\u00028\u0000¢\u0006\u0002\u00103J-\u0010Q\u001a\u00028\u00002\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00104J\u0013\u0010R\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00028\u0000¢\u0006\u0002\u0010LJ\u0010\u0010S\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0002\u00103J/\u0010S\u001a\u0004\u0018\u00018\u00002\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00104J;\u0010T\u001a\b\u0012\u0004\u0012\u0002H70\u0005\"\u0006\b\u0001\u00107\u0018\u00012\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H70)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010VJP\u0010W\u001a\b\u0012\u0004\u0012\u0002H70\u0005\"\u0006\b\u0001\u00107\u0018\u00012'\u0010U\u001a#\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b( \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H70:H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010XJM\u0010Y\u001a\b\u0012\u0004\u0012\u0002H70\u0000\"\u0006\b\u0001\u00107\u0018\u00012)\u0010U\u001a%\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b( \u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u0001H70:H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J8\u0010Z\u001a\b\u0012\u0004\u0012\u0002H70\u0000\"\u0006\b\u0001\u00107\u0018\u00012\u0014\u0010U\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u0001H70)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0016\u0010[\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00028\u0000H\u0086\n¢\u0006\u0002\u0010\\J\u0016\u0010]\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00028\u0000H\u0086\n¢\u0006\u0002\u0010\\J\u0013\u0010^\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00028\u0000¢\u0006\u0002\u0010\u001eJ\u0014\u0010_\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u0014\u0010_\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000%J\u0014\u0010_\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000&J\u0013\u0010`\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0002\u0010JJ\u001d\u0010a\u001a\u00020\u001f2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0)H\u0086\bJ\u0016\u0010b\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020\u00072\u0006\u0010d\u001a\u00020\u0007J\u0014\u0010e\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000%J(\u0010f\u001a\u00020\u001c2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u001e\u0010g\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010hJ\u0010\u0010i\u001a\u00020\u001f2\u0006\u0010j\u001a\u00020\u0007H\u0001J\u001e\u0010k\u001a\u00020\u001f2\u0016\u0010l\u001a\u0012\u0012\u0004\u0012\u00028\u00000mj\b\u0012\u0004\u0012\u00028\u0000`nJ(\u0010o\u001a\u00020\u00072\u0012\u0010p\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070)H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\b\u0010q\u001a\u00020rH\u0001R.\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0016\n\u0002\u0010\u000f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0012\u0010\u0010\u001a\u00020\u00118Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u00078Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016¨\u0006v"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector;", "T", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "content", "", "size", "", "([Ljava/lang/Object;I)V", "getContent$annotations", "()V", "getContent", "()[Ljava/lang/Object;", "setContent", "([Ljava/lang/Object;)V", "[Ljava/lang/Object;", "indices", "Lkotlin/ranges/IntRange;", "getIndices", "()Lkotlin/ranges/IntRange;", "lastIndex", "getLastIndex", "()I", "list", "", "<set-?>", "getSize", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "([Ljava/lang/Object;)Z", "", "", "any", "predicate", "Lkotlin/Function1;", "asMutableList", "clear", "contains", "containsAll", "contentEquals", "other", "ensureCapacity", "capacity", "first", "()Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "firstOrNull", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "acc", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldIndexed", "Lkotlin/Function3;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "foldRight", "foldRightIndexed", "forEach", "block", "forEachIndexed", "forEachReversed", "forEachReversedIndexed", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "indexOfFirst", "indexOfLast", "isEmpty", "isNotEmpty", "last", "lastIndexOf", "lastOrNull", "map", "transform", "(Lkotlin/jvm/functions/Function1;)[Ljava/lang/Object;", "mapIndexed", "(Lkotlin/jvm/functions/Function2;)[Ljava/lang/Object;", "mapIndexedNotNull", "mapNotNull", "minusAssign", "(Ljava/lang/Object;)V", "plusAssign", "remove", "removeAll", "removeAt", "removeIf", "removeRange", "start", "end", "retainAll", "reversedAny", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "setSize", "newSize", "sortWith", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "sumBy", "selector", "throwNoSuchElementException", "", "MutableVectorList", "SubList", "VectorListIterator", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableVector<T> implements java.util.RandomAccess {
    public static final int $stable = 8;
    private T[] content;
    private java.util.List<T> list;
    private int size;

    /* compiled from: MutableVector.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\rJ\u001d\u0010\n\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u0016\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\rJ\u0016\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u0016\u0010\u0017\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u000bH\u0016J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001dH\u0096\u0002J\u0015\u0010\u001e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\rJ\u0016\u0010\"\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u0015\u0010#\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\u0018J\u0016\u0010$\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u001e\u0010%\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010&J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0016R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector$MutableVectorList;", "T", "", "vector", "Landroidx/compose/runtime/collection/MutableVector;", "(Landroidx/compose/runtime/collection/MutableVector;)V", "size", "", "getSize", "()I", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "remove", "removeAll", "removeAt", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class MutableVectorList<T> implements java.util.List<T>, kotlin.jvm.internal.markers.KMutableList {
        private final androidx.compose.runtime.collection.MutableVector<T> vector;

        public MutableVectorList(androidx.compose.runtime.collection.MutableVector<T> r1) {
                r0 = this;
                r0.<init>()
                r0.vector = r1
                return
        }

        @Override // java.util.List
        public void add(int r2, T r3) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                r0.add(r2, r3)
                return
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T r2) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                boolean r2 = r0.add(r2)
                return r2
        }

        @Override // java.util.List
        public boolean addAll(int r2, java.util.Collection<? extends T> r3) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                boolean r2 = r0.addAll(r2, r3)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(java.util.Collection<? extends T> r2) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                boolean r2 = r0.addAll(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                r0.clear()
                return
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(java.lang.Object r2) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                boolean r2 = r0.contains(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                boolean r2 = r0.containsAll(r2)
                return r2
        }

        @Override // java.util.List
        public T get(int r2) {
                r1 = this;
                r0 = r1
                java.util.List r0 = (java.util.List) r0
                androidx.compose.runtime.collection.MutableVectorKt.access$checkIndex(r0, r2)
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                java.lang.Object[] r0 = r0.getContent()
                r2 = r0[r2]
                return r2
        }

        public int getSize() {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                int r0 = r0.getSize()
                return r0
        }

        @Override // java.util.List
        public int indexOf(java.lang.Object r2) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                int r2 = r0.indexOf(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<T> iterator() {
                r3 = this;
                androidx.compose.runtime.collection.MutableVector$VectorListIterator r0 = new androidx.compose.runtime.collection.MutableVector$VectorListIterator
                r1 = r3
                java.util.List r1 = (java.util.List) r1
                r2 = 0
                r0.<init>(r1, r2)
                java.util.Iterator r0 = (java.util.Iterator) r0
                return r0
        }

        @Override // java.util.List
        public int lastIndexOf(java.lang.Object r2) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                int r2 = r0.lastIndexOf(r2)
                return r2
        }

        @Override // java.util.List
        public java.util.ListIterator<T> listIterator() {
                r3 = this;
                androidx.compose.runtime.collection.MutableVector$VectorListIterator r0 = new androidx.compose.runtime.collection.MutableVector$VectorListIterator
                r1 = r3
                java.util.List r1 = (java.util.List) r1
                r2 = 0
                r0.<init>(r1, r2)
                java.util.ListIterator r0 = (java.util.ListIterator) r0
                return r0
        }

        @Override // java.util.List
        public java.util.ListIterator<T> listIterator(int r3) {
                r2 = this;
                androidx.compose.runtime.collection.MutableVector$VectorListIterator r0 = new androidx.compose.runtime.collection.MutableVector$VectorListIterator
                r1 = r2
                java.util.List r1 = (java.util.List) r1
                r0.<init>(r1, r3)
                java.util.ListIterator r0 = (java.util.ListIterator) r0
                return r0
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int r1) {
                r0 = this;
                java.lang.Object r1 = r0.removeAt(r1)
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(java.lang.Object r2) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                boolean r2 = r0.remove(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                boolean r2 = r0.removeAll(r2)
                return r2
        }

        public T removeAt(int r2) {
                r1 = this;
                r0 = r1
                java.util.List r0 = (java.util.List) r0
                androidx.compose.runtime.collection.MutableVectorKt.access$checkIndex(r0, r2)
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                java.lang.Object r2 = r0.removeAt(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                boolean r2 = r0.retainAll(r2)
                return r2
        }

        @Override // java.util.List
        public T set(int r2, T r3) {
                r1 = this;
                r0 = r1
                java.util.List r0 = (java.util.List) r0
                androidx.compose.runtime.collection.MutableVectorKt.access$checkIndex(r0, r2)
                androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
                java.lang.Object r2 = r0.set(r2, r3)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
                r1 = this;
                int r0 = r1.getSize()
                return r0
        }

        @Override // java.util.List
        public java.util.List<T> subList(int r3, int r4) {
                r2 = this;
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                androidx.compose.runtime.collection.MutableVectorKt.access$checkSubIndex(r0, r3, r4)
                androidx.compose.runtime.collection.MutableVector$SubList r1 = new androidx.compose.runtime.collection.MutableVector$SubList
                r1.<init>(r0, r3, r4)
                java.util.List r1 = (java.util.List) r1
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public java.lang.Object[] toArray() {
                r1 = this;
                r0 = r1
                java.util.Collection r0 = (java.util.Collection) r0
                java.lang.Object[] r0 = kotlin.jvm.internal.CollectionToArray.toArray(r0)
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] r2) {
                r1 = this;
                r0 = r1
                java.util.Collection r0 = (java.util.Collection) r0
                java.lang.Object[] r2 = kotlin.jvm.internal.CollectionToArray.toArray(r0, r2)
                return r2
        }
    }

    /* compiled from: MutableVector.kt */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u0016\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0017\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u0016\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0002\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\fH\u0016J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001eH\u0096\u0002J\u0015\u0010\u001f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001bJ\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010!H\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010!2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000eJ\u0016\u0010#\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u0015\u0010$\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u0019J\u0016\u0010%\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u001e\u0010&\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0016R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector$SubList;", "T", "", "list", "start", "", "end", "(Ljava/util/List;II)V", "size", "getSize", "()I", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "remove", "removeAll", "removeAt", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class SubList<T> implements java.util.List<T>, kotlin.jvm.internal.markers.KMutableList {
        private int end;
        private final java.util.List<T> list;
        private final int start;

        public SubList(java.util.List<T> r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.list = r1
                r0.start = r2
                r0.end = r3
                return
        }

        @Override // java.util.List
        public void add(int r3, T r4) {
                r2 = this;
                java.util.List<T> r0 = r2.list
                int r1 = r2.start
                int r3 = r3 + r1
                r0.add(r3, r4)
                int r3 = r2.end
                int r3 = r3 + 1
                r2.end = r3
                return
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T r4) {
                r3 = this;
                java.util.List<T> r0 = r3.list
                int r1 = r3.end
                int r2 = r1 + 1
                r3.end = r2
                r0.add(r1, r4)
                r4 = 1
                return r4
        }

        @Override // java.util.List
        public boolean addAll(int r3, java.util.Collection<? extends T> r4) {
                r2 = this;
                java.util.List<T> r0 = r2.list
                int r1 = r2.start
                int r3 = r3 + r1
                r0.addAll(r3, r4)
                int r3 = r2.end
                int r0 = r4.size()
                int r3 = r3 + r0
                r2.end = r3
                int r3 = r4.size()
                if (r3 <= 0) goto L19
                r3 = 1
                goto L1a
            L19:
                r3 = 0
            L1a:
                return r3
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(java.util.Collection<? extends T> r3) {
                r2 = this;
                java.util.List<T> r0 = r2.list
                int r1 = r2.end
                r0.addAll(r1, r3)
                int r0 = r2.end
                int r1 = r3.size()
                int r0 = r0 + r1
                r2.end = r0
                int r3 = r3.size()
                if (r3 <= 0) goto L18
                r3 = 1
                goto L19
            L18:
                r3 = 0
            L19:
                return r3
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
                r3 = this;
                int r0 = r3.end
                int r0 = r0 + (-1)
                int r1 = r3.start
                if (r1 > r0) goto L12
            L8:
                java.util.List<T> r2 = r3.list
                r2.remove(r0)
                if (r0 == r1) goto L12
                int r0 = r0 + (-1)
                goto L8
            L12:
                int r0 = r3.start
                r3.end = r0
                return
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.start
                int r1 = r3.end
            L4:
                if (r0 >= r1) goto L17
                java.util.List<T> r2 = r3.list
                java.lang.Object r2 = r2.get(r0)
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L14
                r4 = 1
                return r4
            L14:
                int r0 = r0 + 1
                goto L4
            L17:
                r4 = 0
                return r4
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L6:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L18
                java.lang.Object r0 = r2.next()
                boolean r0 = r1.contains(r0)
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L18:
                r2 = 1
                return r2
        }

        @Override // java.util.List
        public T get(int r3) {
                r2 = this;
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                androidx.compose.runtime.collection.MutableVectorKt.access$checkIndex(r0, r3)
                java.util.List<T> r0 = r2.list
                int r1 = r2.start
                int r3 = r3 + r1
                java.lang.Object r3 = r0.get(r3)
                return r3
        }

        public int getSize() {
                r2 = this;
                int r0 = r2.end
                int r1 = r2.start
                int r0 = r0 - r1
                return r0
        }

        @Override // java.util.List
        public int indexOf(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.start
                int r1 = r3.end
            L4:
                if (r0 >= r1) goto L19
                java.util.List<T> r2 = r3.list
                java.lang.Object r2 = r2.get(r0)
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L16
                int r4 = r3.start
                int r0 = r0 - r4
                return r0
            L16:
                int r0 = r0 + 1
                goto L4
            L19:
                r4 = -1
                return r4
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
                r2 = this;
                int r0 = r2.end
                int r1 = r2.start
                if (r0 != r1) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<T> iterator() {
                r3 = this;
                androidx.compose.runtime.collection.MutableVector$VectorListIterator r0 = new androidx.compose.runtime.collection.MutableVector$VectorListIterator
                r1 = r3
                java.util.List r1 = (java.util.List) r1
                r2 = 0
                r0.<init>(r1, r2)
                java.util.Iterator r0 = (java.util.Iterator) r0
                return r0
        }

        @Override // java.util.List
        public int lastIndexOf(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.end
                int r0 = r0 + (-1)
                int r1 = r3.start
                if (r1 > r0) goto L1d
            L8:
                java.util.List<T> r2 = r3.list
                java.lang.Object r2 = r2.get(r0)
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L18
                int r4 = r3.start
                int r0 = r0 - r4
                return r0
            L18:
                if (r0 == r1) goto L1d
                int r0 = r0 + (-1)
                goto L8
            L1d:
                r4 = -1
                return r4
        }

        @Override // java.util.List
        public java.util.ListIterator<T> listIterator() {
                r3 = this;
                androidx.compose.runtime.collection.MutableVector$VectorListIterator r0 = new androidx.compose.runtime.collection.MutableVector$VectorListIterator
                r1 = r3
                java.util.List r1 = (java.util.List) r1
                r2 = 0
                r0.<init>(r1, r2)
                java.util.ListIterator r0 = (java.util.ListIterator) r0
                return r0
        }

        @Override // java.util.List
        public java.util.ListIterator<T> listIterator(int r3) {
                r2 = this;
                androidx.compose.runtime.collection.MutableVector$VectorListIterator r0 = new androidx.compose.runtime.collection.MutableVector$VectorListIterator
                r1 = r2
                java.util.List r1 = (java.util.List) r1
                r0.<init>(r1, r3)
                java.util.ListIterator r0 = (java.util.ListIterator) r0
                return r0
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int r1) {
                r0 = this;
                java.lang.Object r1 = r0.removeAt(r1)
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.start
                int r1 = r3.end
            L4:
                if (r0 >= r1) goto L22
                java.util.List<T> r2 = r3.list
                java.lang.Object r2 = r2.get(r0)
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L1f
                java.util.List<T> r4 = r3.list
                r4.remove(r0)
                int r4 = r3.end
                int r4 = r4 + (-1)
                r3.end = r4
                r4 = 1
                return r4
            L1f:
                int r0 = r0 + 1
                goto L4
            L22:
                r4 = 0
                return r4
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(java.util.Collection<? extends java.lang.Object> r3) {
                r2 = this;
                int r0 = r2.end
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
            L8:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L16
                java.lang.Object r1 = r3.next()
                r2.remove(r1)
                goto L8
            L16:
                int r3 = r2.end
                if (r0 == r3) goto L1c
                r3 = 1
                goto L1d
            L1c:
                r3 = 0
            L1d:
                return r3
        }

        public T removeAt(int r3) {
                r2 = this;
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                androidx.compose.runtime.collection.MutableVectorKt.access$checkIndex(r0, r3)
                java.util.List<T> r0 = r2.list
                int r1 = r2.start
                int r3 = r3 + r1
                java.lang.Object r3 = r0.remove(r3)
                int r0 = r2.end
                int r0 = r0 + (-1)
                r2.end = r0
                return r3
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(java.util.Collection<? extends java.lang.Object> r5) {
                r4 = this;
                int r0 = r4.end
                int r1 = r0 + (-1)
                int r2 = r4.start
                if (r2 > r1) goto L24
            L8:
                java.util.List<T> r3 = r4.list
                java.lang.Object r3 = r3.get(r1)
                boolean r3 = r5.contains(r3)
                if (r3 != 0) goto L1f
                java.util.List<T> r3 = r4.list
                r3.remove(r1)
                int r3 = r4.end
                int r3 = r3 + (-1)
                r4.end = r3
            L1f:
                if (r1 == r2) goto L24
                int r1 = r1 + (-1)
                goto L8
            L24:
                int r5 = r4.end
                if (r0 == r5) goto L2a
                r5 = 1
                goto L2b
            L2a:
                r5 = 0
            L2b:
                return r5
        }

        @Override // java.util.List
        public T set(int r3, T r4) {
                r2 = this;
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                androidx.compose.runtime.collection.MutableVectorKt.access$checkIndex(r0, r3)
                java.util.List<T> r0 = r2.list
                int r1 = r2.start
                int r3 = r3 + r1
                java.lang.Object r3 = r0.set(r3, r4)
                return r3
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
                r1 = this;
                int r0 = r1.getSize()
                return r0
        }

        @Override // java.util.List
        public java.util.List<T> subList(int r3, int r4) {
                r2 = this;
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                androidx.compose.runtime.collection.MutableVectorKt.access$checkSubIndex(r0, r3, r4)
                androidx.compose.runtime.collection.MutableVector$SubList r1 = new androidx.compose.runtime.collection.MutableVector$SubList
                r1.<init>(r0, r3, r4)
                java.util.List r1 = (java.util.List) r1
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public java.lang.Object[] toArray() {
                r1 = this;
                r0 = r1
                java.util.Collection r0 = (java.util.Collection) r0
                java.lang.Object[] r0 = kotlin.jvm.internal.CollectionToArray.toArray(r0)
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] r2) {
                r1 = this;
                r0 = r1
                java.util.Collection r0 = (java.util.Collection) r0
                java.lang.Object[] r2 = kotlin.jvm.internal.CollectionToArray.toArray(r0, r2)
                return r2
        }
    }

    /* compiled from: MutableVector.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000bJ\t\u0010\f\u001a\u00020\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016J\u000e\u0010\u000f\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\r\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0010J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector$VectorListIterator;", "T", "", "list", "", "index", "", "(Ljava/util/List;I)V", "add", "", "element", "(Ljava/lang/Object;)V", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "previous", "previousIndex", "remove", "set", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class VectorListIterator<T> implements java.util.ListIterator<T>, kotlin.jvm.internal.markers.KMutableListIterator {
        private int index;
        private final java.util.List<T> list;

        public VectorListIterator(java.util.List<T> r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.list = r1
                r0.index = r2
                return
        }

        @Override // java.util.ListIterator
        public void add(T r3) {
                r2 = this;
                java.util.List<T> r0 = r2.list
                int r1 = r2.index
                r0.add(r1, r3)
                int r3 = r2.index
                int r3 = r3 + 1
                r2.index = r3
                return
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
                r2 = this;
                int r0 = r2.index
                java.util.List<T> r1 = r2.list
                int r1 = r1.size()
                if (r0 >= r1) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                return r0
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
                r1 = this;
                int r0 = r1.index
                if (r0 <= 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
                r3 = this;
                java.util.List<T> r0 = r3.list
                int r1 = r3.index
                int r2 = r1 + 1
                r3.index = r2
                java.lang.Object r0 = r0.get(r1)
                return r0
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
                r1 = this;
                int r0 = r1.index
                return r0
        }

        @Override // java.util.ListIterator
        public T previous() {
                r2 = this;
                int r0 = r2.index
                int r0 = r0 + (-1)
                r2.index = r0
                java.util.List<T> r1 = r2.list
                java.lang.Object r0 = r1.get(r0)
                return r0
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
                r1 = this;
                int r0 = r1.index
                int r0 = r0 + (-1)
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
                r2 = this;
                int r0 = r2.index
                int r0 = r0 + (-1)
                r2.index = r0
                java.util.List<T> r1 = r2.list
                r1.remove(r0)
                return
        }

        @Override // java.util.ListIterator
        public void set(T r3) {
                r2 = this;
                java.util.List<T> r0 = r2.list
                int r1 = r2.index
                r0.set(r1, r3)
                return
        }
    }

    static {
            return
    }

    public MutableVector(T[] r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.content = r1
            r0.size = r2
            return
    }

    public static /* synthetic */ void getContent$annotations() {
            return
    }

    public final void add(int r4, T r5) {
            r3 = this;
            int r0 = r3.size
            int r0 = r0 + 1
            r3.ensureCapacity(r0)
            T[] r0 = r3.content
            int r1 = r3.size
            if (r4 == r1) goto L12
            int r2 = r4 + 1
            kotlin.collections.ArraysKt.copyInto(r0, r0, r2, r4, r1)
        L12:
            r0[r4] = r5
            int r4 = r3.size
            int r4 = r4 + 1
            r3.size = r4
            return
    }

    public final boolean add(T r4) {
            r3 = this;
            int r0 = r3.size
            r1 = 1
            int r0 = r0 + r1
            r3.ensureCapacity(r0)
            T[] r0 = r3.content
            int r2 = r3.size
            r0[r2] = r4
            int r2 = r2 + r1
            r3.size = r2
            return r1
    }

    public final boolean addAll(int r5, androidx.compose.runtime.collection.MutableVector<T> r6) {
            r4 = this;
            boolean r0 = r6.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r4.size
            int r2 = r6.size
            int r0 = r0 + r2
            r4.ensureCapacity(r0)
            T[] r0 = r4.content
            int r2 = r4.size
            if (r5 == r2) goto L1c
            int r3 = r6.size
            int r3 = r3 + r5
            kotlin.collections.ArraysKt.copyInto(r0, r0, r3, r5, r2)
        L1c:
            T[] r2 = r6.content
            int r3 = r6.size
            kotlin.collections.ArraysKt.copyInto(r2, r0, r5, r1, r3)
            int r5 = r4.size
            int r6 = r6.size
            int r5 = r5 + r6
            r4.size = r5
            r5 = 1
            return r5
    }

    public final boolean addAll(int r6, java.util.Collection<? extends T> r7) {
            r5 = this;
            boolean r0 = r7.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r5.size
            int r2 = r7.size()
            int r0 = r0 + r2
            r5.ensureCapacity(r0)
            T[] r0 = r5.content
            int r2 = r5.size
            if (r6 == r2) goto L22
            int r2 = r7.size()
            int r2 = r2 + r6
            int r3 = r5.size
            kotlin.collections.ArraysKt.copyInto(r0, r0, r2, r6, r3)
        L22:
            r2 = r7
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L29:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r2.next()
            int r4 = r1 + 1
            if (r1 >= 0) goto L3a
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L3a:
            int r1 = r1 + r6
            r0[r1] = r3
            r1 = r4
            goto L29
        L3f:
            int r6 = r5.size
            int r7 = r7.size()
            int r6 = r6 + r7
            r5.size = r6
            r6 = 1
            return r6
    }

    public final boolean addAll(int r6, java.util.List<? extends T> r7) {
            r5 = this;
            boolean r0 = r7.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r5.size
            int r2 = r7.size()
            int r0 = r0 + r2
            r5.ensureCapacity(r0)
            T[] r0 = r5.content
            int r2 = r5.size
            if (r6 == r2) goto L22
            int r2 = r7.size()
            int r2 = r2 + r6
            int r3 = r5.size
            kotlin.collections.ArraysKt.copyInto(r0, r0, r2, r6, r3)
        L22:
            int r2 = r7.size()
        L26:
            if (r1 >= r2) goto L33
            int r3 = r6 + r1
            java.lang.Object r4 = r7.get(r1)
            r0[r3] = r4
            int r1 = r1 + 1
            goto L26
        L33:
            int r6 = r5.size
            int r7 = r7.size()
            int r6 = r6 + r7
            r5.size = r6
            r6 = 1
            return r6
    }

    public final boolean addAll(androidx.compose.runtime.collection.MutableVector<T> r2) {
            r1 = this;
            int r0 = r1.getSize()
            boolean r2 = r1.addAll(r0, r2)
            return r2
    }

    public final boolean addAll(java.util.Collection<? extends T> r2) {
            r1 = this;
            int r0 = r1.size
            boolean r2 = r1.addAll(r0, r2)
            return r2
    }

    public final boolean addAll(java.util.List<? extends T> r2) {
            r1 = this;
            int r0 = r1.getSize()
            boolean r2 = r1.addAll(r0, r2)
            return r2
    }

    public final boolean addAll(T[] r9) {
            r8 = this;
            int r0 = r9.length
            if (r0 != 0) goto L5
            r9 = 0
            return r9
        L5:
            int r0 = r8.size
            int r1 = r9.length
            int r0 = r0 + r1
            r8.ensureCapacity(r0)
            T[] r2 = r8.content
            int r3 = r8.size
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r1 = r9
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            int r0 = r8.size
            int r9 = r9.length
            int r0 = r0 + r9
            r8.size = r0
            r9 = 1
            return r9
    }

    public final boolean any(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r6) {
            r5 = this;
            int r0 = r5.getSize()
            r1 = 0
            if (r0 <= 0) goto L20
            java.lang.Object[] r2 = r5.getContent()
            r3 = r1
        Lc:
            r4 = r2[r3]
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1c
            r6 = 1
            return r6
        L1c:
            int r3 = r3 + 1
            if (r3 < r0) goto Lc
        L20:
            return r1
    }

    public final java.util.List<T> asMutableList() {
            r1 = this;
            java.util.List<T> r0 = r1.list
            if (r0 != 0) goto Ld
            androidx.compose.runtime.collection.MutableVector$MutableVectorList r0 = new androidx.compose.runtime.collection.MutableVector$MutableVectorList
            r0.<init>(r1)
            java.util.List r0 = (java.util.List) r0
            r1.list = r0
        Ld:
            return r0
    }

    public final void clear() {
            r3 = this;
            T[] r0 = r3.content
            int r1 = r3.getSize()
            int r1 = r1 + (-1)
        L8:
            r2 = -1
            if (r2 >= r1) goto L11
            r2 = 0
            r0[r1] = r2
            int r1 = r1 + (-1)
            goto L8
        L11:
            r0 = 0
            r3.size = r0
            return
    }

    public final boolean contains(T r6) {
            r5 = this;
            int r0 = r5.getSize()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            if (r0 < 0) goto L1c
            r3 = r2
        La:
            java.lang.Object[] r4 = r5.getContent()
            r4 = r4[r3]
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 == 0) goto L17
            return r1
        L17:
            if (r3 == r0) goto L1c
            int r3 = r3 + 1
            goto La
        L1c:
            return r2
    }

    public final boolean containsAll(androidx.compose.runtime.collection.MutableVector<T> r6) {
            r5 = this;
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            int r1 = r6.getSize()
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r0.<init>(r3, r1)
            int r1 = r0.getFirst()
            int r0 = r0.getLast()
            if (r1 > r0) goto L28
        L16:
            java.lang.Object[] r4 = r6.getContent()
            r4 = r4[r1]
            boolean r4 = r5.contains(r4)
            if (r4 != 0) goto L23
            return r3
        L23:
            if (r1 == r0) goto L28
            int r1 = r1 + 1
            goto L16
        L28:
            return r2
    }

    public final boolean containsAll(java.util.Collection<? extends T> r2) {
            r1 = this;
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r2.next()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L18:
            r2 = 1
            return r2
    }

    public final boolean containsAll(java.util.List<? extends T> r5) {
            r4 = this;
            int r0 = r5.size()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L16
            java.lang.Object r3 = r5.get(r2)
            boolean r3 = r4.contains(r3)
            if (r3 != 0) goto L13
            return r1
        L13:
            int r2 = r2 + 1
            goto L6
        L16:
            r5 = 1
            return r5
    }

    public final boolean contentEquals(androidx.compose.runtime.collection.MutableVector<T> r7) {
            r6 = this;
            int r0 = r7.size
            int r1 = r6.size
            r2 = 0
            if (r0 == r1) goto L8
            return r2
        L8:
            int r0 = r6.getSize()
            r1 = 1
            int r0 = r0 - r1
            if (r0 < 0) goto L29
            r3 = r2
        L11:
            java.lang.Object[] r4 = r7.getContent()
            r4 = r4[r3]
            java.lang.Object[] r5 = r6.getContent()
            r5 = r5[r3]
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L24
            return r2
        L24:
            if (r3 == r0) goto L29
            int r3 = r3 + 1
            goto L11
        L29:
            return r1
    }

    public final void ensureCapacity(int r3) {
            r2 = this;
            T[] r0 = r2.content
            int r1 = r0.length
            if (r1 >= r3) goto L17
            int r1 = r0.length
            int r1 = r1 * 2
            int r3 = java.lang.Math.max(r3, r1)
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r2.content = r3
        L17:
            return
    }

    public final T first() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Le
            r0 = 0
            java.lang.Object[] r1 = r2.getContent()
            r0 = r1[r0]
            return r0
        Le:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "MutableVector is empty."
            r0.<init>(r1)
            throw r0
    }

    public final T first(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r6) {
            r5 = this;
            int r0 = r5.getSize()
            if (r0 <= 0) goto L1f
            java.lang.Object[] r1 = r5.getContent()
            r2 = 0
        Lb:
            r3 = r1[r2]
            java.lang.Object r4 = r6.invoke(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1a
            return r3
        L1a:
            int r2 = r2 + 1
            if (r2 >= r0) goto L1f
            goto Lb
        L1f:
            r5.throwNoSuchElementException()
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
    }

    public final T firstOrNull() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L8
            r0 = 0
            goto Lf
        L8:
            r0 = 0
            java.lang.Object[] r1 = r2.getContent()
            r0 = r1[r0]
        Lf:
            return r0
    }

    public final T firstOrNull(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r6) {
            r5 = this;
            int r0 = r5.getSize()
            if (r0 <= 0) goto L1e
            java.lang.Object[] r1 = r5.getContent()
            r2 = 0
        Lb:
            r3 = r1[r2]
            java.lang.Object r4 = r6.invoke(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1a
            return r3
        L1a:
            int r2 = r2 + 1
            if (r2 < r0) goto Lb
        L1e:
            r6 = 0
            return r6
    }

    public final <R> R fold(R r5, kotlin.jvm.functions.Function2<? super R, ? super T, ? extends R> r6) {
            r4 = this;
            int r0 = r4.getSize()
            if (r0 <= 0) goto L15
            java.lang.Object[] r1 = r4.getContent()
            r2 = 0
        Lb:
            r3 = r1[r2]
            java.lang.Object r5 = r6.invoke(r5, r3)
            int r2 = r2 + 1
            if (r2 < r0) goto Lb
        L15:
            return r5
    }

    public final <R> R foldIndexed(R r6, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super R, ? super T, ? extends R> r7) {
            r5 = this;
            int r0 = r5.getSize()
            if (r0 <= 0) goto L19
            java.lang.Object[] r1 = r5.getContent()
            r2 = 0
        Lb:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = r1[r2]
            java.lang.Object r6 = r7.invoke(r3, r6, r4)
            int r2 = r2 + 1
            if (r2 < r0) goto Lb
        L19:
            return r6
    }

    public final <R> R foldRight(R r4, kotlin.jvm.functions.Function2<? super T, ? super R, ? extends R> r5) {
            r3 = this;
            int r0 = r3.getSize()
            if (r0 <= 0) goto L16
            int r0 = r0 + (-1)
            java.lang.Object[] r1 = r3.getContent()
        Lc:
            r2 = r1[r0]
            java.lang.Object r4 = r5.invoke(r2, r4)
            int r0 = r0 + (-1)
            if (r0 >= 0) goto Lc
        L16:
            return r4
    }

    public final <R> R foldRightIndexed(R r5, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super T, ? super R, ? extends R> r6) {
            r4 = this;
            int r0 = r4.getSize()
            if (r0 <= 0) goto L1a
            int r0 = r0 + (-1)
            java.lang.Object[] r1 = r4.getContent()
        Lc:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r3 = r1[r0]
            java.lang.Object r5 = r6.invoke(r2, r3, r5)
            int r0 = r0 + (-1)
            if (r0 >= 0) goto Lc
        L1a:
            return r5
    }

    public final void forEach(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r5) {
            r4 = this;
            int r0 = r4.getSize()
            if (r0 <= 0) goto L14
            java.lang.Object[] r1 = r4.getContent()
            r2 = 0
        Lb:
            r3 = r1[r2]
            r5.invoke(r3)
            int r2 = r2 + 1
            if (r2 < r0) goto Lb
        L14:
            return
    }

    public final void forEachIndexed(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, kotlin.Unit> r6) {
            r5 = this;
            int r0 = r5.getSize()
            if (r0 <= 0) goto L18
            java.lang.Object[] r1 = r5.getContent()
            r2 = 0
        Lb:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = r1[r2]
            r6.invoke(r3, r4)
            int r2 = r2 + 1
            if (r2 < r0) goto Lb
        L18:
            return
    }

    public final void forEachReversed(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r4) {
            r3 = this;
            int r0 = r3.getSize()
            if (r0 <= 0) goto L15
            int r0 = r0 + (-1)
            java.lang.Object[] r1 = r3.getContent()
        Lc:
            r2 = r1[r0]
            r4.invoke(r2)
            int r0 = r0 + (-1)
            if (r0 >= 0) goto Lc
        L15:
            return
    }

    public final void forEachReversedIndexed(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, kotlin.Unit> r5) {
            r4 = this;
            int r0 = r4.getSize()
            if (r0 <= 0) goto L1d
            int r0 = r4.getSize()
            int r0 = r0 + (-1)
            java.lang.Object[] r1 = r4.getContent()
        L10:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r3 = r1[r0]
            r5.invoke(r2, r3)
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L10
        L1d:
            return
    }

    public final T get(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.getContent()
            r2 = r0[r2]
            return r2
    }

    public final T[] getContent() {
            r1 = this;
            T[] r0 = r1.content
            return r0
    }

    public final kotlin.ranges.IntRange getIndices() {
            r3 = this;
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            int r1 = r3.getSize()
            int r1 = r1 + (-1)
            r2 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public final int getLastIndex() {
            r1 = this;
            int r0 = r1.getSize()
            int r0 = r0 + (-1)
            return r0
    }

    public final int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    public final int indexOf(T r5) {
            r4 = this;
            int r0 = r4.size
            if (r0 <= 0) goto L14
            T[] r1 = r4.content
            r2 = 0
        L7:
            r3 = r1[r2]
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 == 0) goto L10
            return r2
        L10:
            int r2 = r2 + 1
            if (r2 < r0) goto L7
        L14:
            r5 = -1
            return r5
    }

    public final int indexOfFirst(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r5) {
            r4 = this;
            int r0 = r4.getSize()
            if (r0 <= 0) goto L1e
            java.lang.Object[] r1 = r4.getContent()
            r2 = 0
        Lb:
            r3 = r1[r2]
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1a
            return r2
        L1a:
            int r2 = r2 + 1
            if (r2 < r0) goto Lb
        L1e:
            r5 = -1
            return r5
    }

    public final int indexOfLast(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r4) {
            r3 = this;
            int r0 = r3.getSize()
            if (r0 <= 0) goto L1f
            int r0 = r0 + (-1)
            java.lang.Object[] r1 = r3.getContent()
        Lc:
            r2 = r1[r0]
            java.lang.Object r2 = r4.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L1b
            return r0
        L1b:
            int r0 = r0 + (-1)
            if (r0 >= 0) goto Lc
        L1f:
            r4 = -1
            return r4
    }

    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.size
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean isNotEmpty() {
            r1 = this;
            int r0 = r1.size
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final T last() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L13
            int r0 = r2.getSize()
            int r0 = r0 + (-1)
            java.lang.Object[] r1 = r2.getContent()
            r0 = r1[r0]
            return r0
        L13:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "MutableVector is empty."
            r0.<init>(r1)
            throw r0
    }

    public final T last(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r5) {
            r4 = this;
            int r0 = r4.getSize()
            if (r0 <= 0) goto L20
            int r0 = r0 + (-1)
            java.lang.Object[] r1 = r4.getContent()
        Lc:
            r2 = r1[r0]
            java.lang.Object r3 = r5.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1b
            return r2
        L1b:
            int r0 = r0 + (-1)
            if (r0 < 0) goto L20
            goto Lc
        L20:
            r4.throwNoSuchElementException()
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
    }

    public final int lastIndexOf(T r4) {
            r3 = this;
            int r0 = r3.size
            if (r0 <= 0) goto L15
            int r0 = r0 + (-1)
            T[] r1 = r3.content
        L8:
            r2 = r1[r0]
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r2 == 0) goto L11
            return r0
        L11:
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L8
        L15:
            r4 = -1
            return r4
    }

    public final T lastOrNull() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L8
            r0 = 0
            goto L14
        L8:
            int r0 = r2.getSize()
            int r0 = r0 + (-1)
            java.lang.Object[] r1 = r2.getContent()
            r0 = r1[r0]
        L14:
            return r0
    }

    public final T lastOrNull(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r5) {
            r4 = this;
            int r0 = r4.getSize()
            if (r0 <= 0) goto L1f
            int r0 = r0 + (-1)
            java.lang.Object[] r1 = r4.getContent()
        Lc:
            r2 = r1[r0]
            java.lang.Object r3 = r5.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1b
            return r2
        L1b:
            int r0 = r0 + (-1)
            if (r0 >= 0) goto Lc
        L1f:
            r5 = 0
            return r5
    }

    public final /* synthetic */ <R> R[] map(kotlin.jvm.functions.Function1<? super T, ? extends R> r6) {
            r5 = this;
            int r0 = r5.getSize()
            java.lang.String r1 = "R"
            r2 = 0
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r2, r1)
            java.lang.Object[] r1 = new java.lang.Object[r0]
        Lc:
            if (r2 >= r0) goto L20
            java.lang.Object[] r3 = r5.getContent()
            r3 = r3[r2]
            r4 = r3
            java.lang.Object r4 = (java.lang.Object) r4
            java.lang.Object r3 = r6.invoke(r3)
            r1[r2] = r3
            int r2 = r2 + 1
            goto Lc
        L20:
            return r1
    }

    public final /* synthetic */ <R> R[] mapIndexed(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends R> r7) {
            r6 = this;
            int r0 = r6.getSize()
            java.lang.String r1 = "R"
            r2 = 0
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r2, r1)
            java.lang.Object[] r1 = new java.lang.Object[r0]
        Lc:
            if (r2 >= r0) goto L24
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r4 = r6.getContent()
            r4 = r4[r2]
            r5 = r4
            java.lang.Object r5 = (java.lang.Object) r5
            java.lang.Object r3 = r7.invoke(r3, r4)
            r1[r2] = r3
            int r2 = r2 + 1
            goto Lc
        L24:
            return r1
    }

    public final /* synthetic */ <R> androidx.compose.runtime.collection.MutableVector<R> mapIndexedNotNull(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends R> r8) {
            r7 = this;
            int r0 = r7.getSize()
            java.lang.String r1 = "R?"
            r2 = 0
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r2, r1)
            java.lang.Object[] r1 = new java.lang.Object[r0]
            if (r0 <= 0) goto L29
            java.lang.Object[] r3 = r7.getContent()
            r4 = r2
        L13:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r6 = r3[r2]
            java.lang.Object r5 = r8.invoke(r5, r6)
            if (r5 == 0) goto L24
            int r6 = r4 + 1
            r1[r4] = r5
            r4 = r6
        L24:
            int r2 = r2 + 1
            if (r2 < r0) goto L13
            r2 = r4
        L29:
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            r8.<init>(r1, r2)
            return r8
    }

    public final /* synthetic */ <R> androidx.compose.runtime.collection.MutableVector<R> mapNotNull(kotlin.jvm.functions.Function1<? super T, ? extends R> r8) {
            r7 = this;
            int r0 = r7.getSize()
            java.lang.String r1 = "R?"
            r2 = 0
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r2, r1)
            java.lang.Object[] r1 = new java.lang.Object[r0]
            if (r0 <= 0) goto L25
            java.lang.Object[] r3 = r7.getContent()
            r4 = r2
        L13:
            r5 = r3[r2]
            java.lang.Object r5 = r8.invoke(r5)
            if (r5 == 0) goto L20
            int r6 = r4 + 1
            r1[r4] = r5
            r4 = r6
        L20:
            int r2 = r2 + 1
            if (r2 < r0) goto L13
            r2 = r4
        L25:
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            r8.<init>(r1, r2)
            return r8
    }

    public final void minusAssign(T r1) {
            r0 = this;
            r0.remove(r1)
            return
    }

    public final void plusAssign(T r1) {
            r0 = this;
            r0.add(r1)
            return
    }

    public final boolean remove(T r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto Lb
            r0.removeAt(r1)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public final boolean removeAll(androidx.compose.runtime.collection.MutableVector<T> r7) {
            r6 = this;
            int r0 = r6.size
            int r1 = r7.getSize()
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            if (r1 < 0) goto L1a
            r4 = r3
        Lc:
            java.lang.Object[] r5 = r7.getContent()
            r5 = r5[r4]
            r6.remove(r5)
            if (r4 == r1) goto L1a
            int r4 = r4 + 1
            goto Lc
        L1a:
            int r7 = r6.size
            if (r0 == r7) goto L1f
            goto L20
        L1f:
            r2 = r3
        L20:
            return r2
    }

    public final boolean removeAll(java.util.Collection<? extends T> r4) {
            r3 = this;
            boolean r0 = r4.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r3.size
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L10:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L1e
            java.lang.Object r2 = r4.next()
            r3.remove(r2)
            goto L10
        L1e:
            int r4 = r3.size
            if (r0 == r4) goto L23
            r1 = 1
        L23:
            return r1
    }

    public final boolean removeAll(java.util.List<? extends T> r6) {
            r5 = this;
            int r0 = r5.size
            int r1 = r6.size()
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L14
            java.lang.Object r4 = r6.get(r3)
            r5.remove(r4)
            int r3 = r3 + 1
            goto L8
        L14:
            int r6 = r5.size
            if (r0 == r6) goto L19
            r2 = 1
        L19:
            return r2
    }

    public final T removeAt(int r5) {
            r4 = this;
            T[] r0 = r4.content
            r1 = r0[r5]
            int r2 = r4.getSize()
            int r2 = r2 + (-1)
            if (r5 == r2) goto L13
            int r2 = r5 + 1
            int r3 = r4.size
            kotlin.collections.ArraysKt.copyInto(r0, r0, r5, r2, r3)
        L13:
            int r5 = r4.size
            int r5 = r5 + (-1)
            r4.size = r5
            r2 = 0
            r0[r5] = r2
            return r1
    }

    public final void removeIf(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r7) {
            r6 = this;
            int r0 = r6.getSize()
            r1 = 0
            r2 = r1
        L6:
            if (r1 >= r0) goto L30
            java.lang.Object[] r3 = r6.getContent()
            r3 = r3[r1]
            java.lang.Object r3 = r7.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1d
            int r2 = r2 + 1
            goto L2d
        L1d:
            if (r2 <= 0) goto L2d
            java.lang.Object[] r3 = r6.getContent()
            int r4 = r1 - r2
            java.lang.Object[] r5 = r6.getContent()
            r5 = r5[r1]
            r3[r4] = r5
        L2d:
            int r1 = r1 + 1
            goto L6
        L30:
            java.lang.Object[] r7 = r6.getContent()
            int r1 = r0 - r2
            r2 = 0
            kotlin.collections.ArraysKt.fill(r7, r2, r1, r0)
            r6.setSize(r1)
            return
    }

    public final void removeRange(int r4, int r5) {
            r3 = this;
            if (r5 <= r4) goto L24
            int r0 = r3.size
            if (r5 >= r0) goto Lb
            T[] r1 = r3.content
            kotlin.collections.ArraysKt.copyInto(r1, r1, r4, r5, r0)
        Lb:
            int r0 = r3.size
            int r5 = r5 - r4
            int r0 = r0 - r5
            int r4 = r3.getSize()
            int r4 = r4 + (-1)
            if (r0 > r4) goto L22
            r5 = r0
        L18:
            T[] r1 = r3.content
            r2 = 0
            r1[r5] = r2
            if (r5 == r4) goto L22
            int r5 = r5 + 1
            goto L18
        L22:
            r3.size = r0
        L24:
            return
    }

    public final boolean retainAll(java.util.Collection<? extends T> r5) {
            r4 = this;
            int r0 = r4.size
            int r1 = r4.getSize()
            r2 = 1
            int r1 = r1 - r2
        L8:
            r3 = -1
            if (r3 >= r1) goto L1d
            java.lang.Object[] r3 = r4.getContent()
            r3 = r3[r1]
            boolean r3 = r5.contains(r3)
            if (r3 != 0) goto L1a
            r4.removeAt(r1)
        L1a:
            int r1 = r1 + (-1)
            goto L8
        L1d:
            int r5 = r4.size
            if (r0 == r5) goto L22
            goto L23
        L22:
            r2 = 0
        L23:
            return r2
    }

    public final boolean reversedAny(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r5) {
            r4 = this;
            int r0 = r4.getSize()
            if (r0 <= 0) goto L1f
            r1 = 1
            int r0 = r0 - r1
            java.lang.Object[] r2 = r4.getContent()
        Lc:
            r3 = r2[r0]
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1b
            return r1
        L1b:
            int r0 = r0 + (-1)
            if (r0 >= 0) goto Lc
        L1f:
            r5 = 0
            return r5
    }

    public final T set(int r3, T r4) {
            r2 = this;
            T[] r0 = r2.content
            r1 = r0[r3]
            r0[r3] = r4
            return r1
    }

    public final void setContent(T[] r1) {
            r0 = this;
            r0.content = r1
            return
    }

    public final void setSize(int r1) {
            r0 = this;
            r0.size = r1
            return
    }

    public final void sortWith(java.util.Comparator<T> r4) {
            r3 = this;
            T[] r0 = r3.content
            r1 = 0
            int r2 = r3.size
            kotlin.collections.ArraysKt.sortWith(r0, r4, r1, r2)
            return
    }

    public final int sumBy(kotlin.jvm.functions.Function1<? super T, java.lang.Integer> r6) {
            r5 = this;
            int r0 = r5.getSize()
            r1 = 0
            if (r0 <= 0) goto L1d
            java.lang.Object[] r2 = r5.getContent()
            r3 = r1
        Lc:
            r4 = r2[r3]
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            int r1 = r1 + r4
            int r3 = r3 + 1
            if (r3 < r0) goto Lc
        L1d:
            return r1
    }

    public final java.lang.Void throwNoSuchElementException() {
            r2 = this;
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "MutableVector contains no element matching the predicate."
            r0.<init>(r1)
            throw r0
    }
}
