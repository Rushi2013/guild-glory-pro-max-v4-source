package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;
/* compiled from: TrieNode.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\b\u0000\u0018\u0000 }*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0002}~B'\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b¢\u0006\u0002\u0010\tB/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0091\u0001\u0010\u0011\u001a\u00020\u00122\u0081\u0001\u0010\u0013\u001a}\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00120\u0014H\u0000¢\u0006\u0002\b\u001aJ\u009c\u0001\u0010\u0011\u001a\u00020\u00122\u0081\u0001\u0010\u0013\u001a}\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0014\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001cH\u0002J\u0014\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001cH\u0002JO\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u0005H\u0002J\u0015\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010*J\u0017\u0010+\u001a\u0004\u0018\u00018\u00012\u0006\u0010)\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010,J+\u0010-\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001c2\u0006\u0010)\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010/J#\u00100\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010)\u001a\u00028\u0000H\u0002¢\u0006\u0002\u00101J+\u00100\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010)\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u0001H\u0002¢\u0006\u0002\u00102J\u001e\u00103\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u00104\u001a\u00020\u0005H\u0002J#\u00105\u001a\u00020(2\u0006\u00106\u001a\u00020\u00052\u0006\u0010)\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0002\u00107J\u001c\u00108\u001a\u00020(2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002J\r\u0010:\u001a\u00020\u0005H\u0000¢\u0006\u0002\b;J\u0015\u0010<\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0000¢\u0006\u0002\b=J%\u0010>\u001a\u0004\u0018\u00018\u00012\u0006\u00106\u001a\u00020\u00052\u0006\u0010)\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0002\u0010?J\u0015\u0010@\u001a\u00020(2\u0006\u0010 \u001a\u00020\u0005H\u0000¢\u0006\u0002\bAJ\u0010\u0010B\u001a\u00020(2\u0006\u0010 \u001a\u00020\u0005H\u0002J1\u0010C\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010 \u001a\u00020\u00052\u0006\u0010)\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010DJ\u0015\u0010E\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010FJ[\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u00028\u00002\u0006\u0010J\u001a\u00028\u00012\u0006\u0010K\u001a\u00020\u00052\u0006\u0010L\u001a\u00028\u00002\u0006\u0010M\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010NJI\u0010O\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010PJ=\u0010Q\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010)\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u00012\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010SH\u0002¢\u0006\u0002\u0010TJ8\u0010U\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010V\u001a\u00020W2\u0006\u0010$\u001a\u00020\u000bH\u0002J?\u0010X\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010)\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u00012\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010SH\u0002¢\u0006\u0002\u0010TJ7\u0010X\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010)\u001a\u00028\u00002\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010SH\u0002¢\u0006\u0002\u0010YJ2\u0010Z\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u00104\u001a\u00020\u00052\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010SH\u0002J9\u0010[\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010 \u001a\u00020\u00052\u0006\u0010)\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u00012\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\\JQ\u0010]\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010^JK\u0010_\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u00106\u001a\u00020\u00052\u0006\u0010)\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u00052\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010S¢\u0006\u0002\u0010`JJ\u0010a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010V\u001a\u00020W2\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010SJT\u0010b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010V\u001a\u00020W2\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010SH\u0002JM\u0010c\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u00106\u001a\u00020\u00052\u0006\u0010)\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u00052\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010S¢\u0006\u0002\u0010`JE\u0010c\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u00106\u001a\u00020\u00052\u0006\u0010)\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u00052\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010S¢\u0006\u0002\u0010dJ:\u0010e\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010SH\u0002J.\u0010f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010g\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u000bH\u0002JX\u0010h\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0012\u0010i\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010j\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010g\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u000bH\u0002J8\u0010k\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010g\u001a\u00020\u00052\u0012\u0010j\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010$\u001a\u00020\u000bH\u0002J=\u0010l\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010.\u001a\u00028\u00012\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010SH\u0002¢\u0006\u0002\u0010mJ!\u0010n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010g\u001a\u00020\u0005H\u0000¢\u0006\u0002\boJ\u0015\u0010g\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0000¢\u0006\u0002\bpJ9\u0010q\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001c2\u0006\u00106\u001a\u00020\u00052\u0006\u0010)\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0002\u0010rJ9\u0010s\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u00106\u001a\u00020\u00052\u0006\u0010)\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0002\u0010tJ1\u0010s\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u00106\u001a\u00020\u00052\u0006\u0010)\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0002\u0010uJ&\u0010v\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J&\u0010w\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010g\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002JP\u0010x\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0012\u0010i\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010j\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010g\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J8\u0010y\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010g\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0012\u0010j\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002J)\u0010z\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010.\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010{J\u0015\u0010|\u001a\u00028\u00012\u0006\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010FR0\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b@BX\u0080\u000e¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u007f"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "K", "V", "", "dataMap", "", "nodeMap", "buffer", "", "(II[Ljava/lang/Object;)V", "ownedBy", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "(II[Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)V", "<set-?>", "getBuffer$runtime_release", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "accept", "", "visitor", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "node", "shift", "hash", "accept$runtime_release", "asInsertResult", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "asUpdateResult", "bufferMoveEntryToNode", "keyIndex", "positionMask", "newKeyHash", "newKey", "newValue", "owner", "(IIILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)[Ljava/lang/Object;", "calculateSize", "collisionContainsKey", "", "key", "(Ljava/lang/Object;)Z", "collisionGet", "(Ljava/lang/Object;)Ljava/lang/Object;", "collisionPut", "value", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "collisionRemove", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "collisionRemoveEntryAtIndex", "i", "containsKey", "keyHash", "(ILjava/lang/Object;I)Z", "elementsIdentityEquals", "otherNode", "entryCount", "entryCount$runtime_release", "entryKeyIndex", "entryKeyIndex$runtime_release", "get", "(ILjava/lang/Object;I)Ljava/lang/Object;", "hasEntryAt", "hasEntryAt$runtime_release", "hasNodeAt", "insertEntryAt", "(ILjava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "keyAtIndex", "(I)Ljava/lang/Object;", "makeNode", "keyHash1", "key1", "value1", "keyHash2", "key2", "value2", "(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "moveEntryToNode", "(IIILjava/lang/Object;Ljava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "mutableCollisionPut", "mutator", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "mutableCollisionPutAll", "intersectionCounter", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;", "mutableCollisionRemove", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "mutableCollisionRemoveEntryAtIndex", "mutableInsertEntryAt", "(ILjava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "mutableMoveEntryToNode", "(IIILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "mutablePut", "(ILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "mutablePutAll", "mutablePutAllFromOtherNodeCell", "mutableRemove", "(ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "mutableRemoveEntryAtIndex", "mutableRemoveNodeAtIndex", "nodeIndex", "mutableReplaceNode", "targetNode", "newNode", "mutableUpdateNodeAtIndex", "mutableUpdateValueAtIndex", "(ILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "nodeAtIndex", "nodeAtIndex$runtime_release", "nodeIndex$runtime_release", "put", "(ILjava/lang/Object;Ljava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "remove", "(ILjava/lang/Object;Ljava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(ILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "removeEntryAtIndex", "removeNodeAtIndex", "replaceNode", "updateNodeAtIndex", "updateValueAtIndex", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "valueAtKeyIndex", "Companion", "ModificationResult", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TrieNode<K, V> {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.Companion Companion = null;
    private static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode EMPTY = null;
    private java.lang.Object[] buffer;
    private int dataMap;
    private int nodeMap;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership ownedBy;

    /* compiled from: TrieNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$Companion;", "", "()V", "EMPTY", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "", "getEMPTY$runtime_release", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode getEMPTY$runtime_release() {
                r1 = this;
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.access$getEMPTY$cp()
                return r0
        }
    }

    /* compiled from: TrieNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B!\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJA\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002*\u0010\u0010\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00050\u0011H\u0086\bR&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "K", "V", "", "node", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "sizeDelta", "", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;I)V", "getNode", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "setNode", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;)V", "getSizeDelta", "()I", "replaceNode", "operation", "Lkotlin/Function1;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ModificationResult<K, V> {
        public static final int $stable = 8;
        private androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> node;
        private final int sizeDelta;

        static {
                return
        }

        public ModificationResult(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.node = r1
                r0.sizeDelta = r2
                return
        }

        public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> getNode() {
                r1 = this;
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r0 = r1.node
                return r0
        }

        public final int getSizeDelta() {
                r1 = this;
                int r0 = r1.sizeDelta
                return r0
        }

        public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.ModificationResult<K, V> replaceNode(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V>, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V>> r2) {
                r1 = this;
                r0 = r1
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.ModificationResult) r0
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r1.getNode()
                java.lang.Object r2 = r2.invoke(r0)
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode) r2
                r1.setNode(r2)
                return r1
        }

        public final void setNode(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r1) {
                r0 = this;
                r0.node = r1
                return
        }
    }

    static {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$Companion r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.Companion = r0
            r0 = 8
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.$stable = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r0.<init>(r1, r1, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.EMPTY = r0
            return
    }

    public TrieNode(int r2, int r3, java.lang.Object[] r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public TrieNode(int r1, int r2, java.lang.Object[] r3, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r4) {
            r0 = this;
            r0.<init>()
            r0.dataMap = r1
            r0.nodeMap = r2
            r0.ownedBy = r4
            r0.buffer = r3
            return
    }

    private final void accept(kotlin.jvm.functions.Function5<? super androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V>, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r7, int r8, int r9) {
            r6 = this;
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            int r0 = r6.dataMap
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            int r0 = r6.nodeMap
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r0 = r7
            r1 = r6
            r0.invoke(r1, r2, r3, r4, r5)
            int r0 = r6.nodeMap
        L1b:
            if (r0 == 0) goto L36
            int r1 = java.lang.Integer.lowestOneBit(r0)
            int r2 = java.lang.Integer.numberOfTrailingZeros(r1)
            int r3 = r6.nodeIndex$runtime_release(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r3 = r6.nodeAtIndex$runtime_release(r3)
            int r2 = r2 << r9
            int r2 = r2 + r8
            int r4 = r9 + 5
            r3.accept(r7, r2, r4)
            int r0 = r0 - r1
            goto L1b
        L36:
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode access$getEMPTY$cp() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.EMPTY
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.ModificationResult<K, V> asInsertResult() {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult
            r1 = 1
            r0.<init>(r2, r1)
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.ModificationResult<K, V> asUpdateResult() {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    private final java.lang.Object[] bufferMoveEntryToNode(int r11, int r12, int r13, K r14, V r15, int r16, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r17) {
            r10 = this;
            r9 = r10
            java.lang.Object r2 = r10.keyAtIndex(r11)
            if (r2 == 0) goto Lc
            int r0 = r2.hashCode()
            goto Ld
        Lc:
            r0 = 0
        Ld:
            r1 = r0
            java.lang.Object r3 = r10.valueAtKeyIndex(r11)
            int r7 = r16 + 5
            r0 = r10
            r4 = r13
            r5 = r14
            r6 = r15
            r8 = r17
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r0.makeNode(r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = r12
            int r1 = r10.nodeIndex$runtime_release(r12)
            int r1 = r1 + 1
            java.lang.Object[] r2 = r9.buffer
            r3 = r11
            java.lang.Object[] r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$replaceEntryWithNode(r2, r11, r1, r0)
            return r0
    }

    private final int calculateSize() {
            r4 = this;
            int r0 = r4.nodeMap
            if (r0 != 0) goto La
            java.lang.Object[] r0 = r4.buffer
            int r0 = r0.length
            int r0 = r0 / 2
            return r0
        La:
            int r0 = r4.dataMap
            int r0 = java.lang.Integer.bitCount(r0)
            int r1 = r0 * 2
            java.lang.Object[] r2 = r4.buffer
            int r2 = r2.length
        L15:
            if (r1 >= r2) goto L23
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r3 = r4.nodeAtIndex$runtime_release(r1)
            int r3 = r3.calculateSize()
            int r0 = r0 + r3
            int r1 = r1 + 1
            goto L15
        L23:
            return r0
    }

    private final boolean collisionContainsKey(K r6) {
            r5 = this;
            java.lang.Object[] r0 = r5.buffer
            int r0 = r0.length
            r1 = 0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            kotlin.ranges.IntProgression r0 = (kotlin.ranges.IntProgression) r0
            r2 = 2
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.step(r0, r2)
            int r2 = r0.getFirst()
            int r3 = r0.getLast()
            int r0 = r0.getStep()
            if (r0 <= 0) goto L1f
            if (r2 <= r3) goto L23
        L1f:
            if (r0 >= 0) goto L33
            if (r3 > r2) goto L33
        L23:
            java.lang.Object[] r4 = r5.buffer
            r4 = r4[r2]
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r4 == 0) goto L2f
            r6 = 1
            return r6
        L2f:
            if (r2 == r3) goto L33
            int r2 = r2 + r0
            goto L23
        L33:
            return r1
    }

    private final V collisionGet(K r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.buffer
            int r0 = r0.length
            r1 = 0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            kotlin.ranges.IntProgression r0 = (kotlin.ranges.IntProgression) r0
            r1 = 2
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.step(r0, r1)
            int r1 = r0.getFirst()
            int r2 = r0.getLast()
            int r0 = r0.getStep()
            if (r0 <= 0) goto L1f
            if (r1 <= r2) goto L23
        L1f:
            if (r0 >= 0) goto L36
            if (r2 > r1) goto L36
        L23:
            java.lang.Object r3 = r4.keyAtIndex(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 == 0) goto L32
            java.lang.Object r5 = r4.valueAtKeyIndex(r1)
            return r5
        L32:
            if (r1 == r2) goto L36
            int r1 = r1 + r0
            goto L23
        L36:
            r5 = 0
            return r5
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.ModificationResult<K, V> collisionPut(K r6, V r7) {
            r5 = this;
            java.lang.Object[] r0 = r5.buffer
            int r0 = r0.length
            r1 = 0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            kotlin.ranges.IntProgression r0 = (kotlin.ranges.IntProgression) r0
            r2 = 2
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.step(r0, r2)
            int r2 = r0.getFirst()
            int r3 = r0.getLast()
            int r0 = r0.getStep()
            if (r0 <= 0) goto L1f
            if (r2 <= r3) goto L23
        L1f:
            if (r0 >= 0) goto L53
            if (r3 > r2) goto L53
        L23:
            java.lang.Object r4 = r5.keyAtIndex(r2)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r4 == 0) goto L4f
            java.lang.Object r6 = r5.valueAtKeyIndex(r2)
            if (r7 != r6) goto L35
            r6 = 0
            return r6
        L35:
            java.lang.Object[] r6 = r5.buffer
            int r0 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            java.lang.String r0 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            int r2 = r2 + 1
            r6[r2] = r7
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r7 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            r7.<init>(r1, r1, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r6 = r7.asUpdateResult()
            return r6
        L4f:
            if (r2 == r3) goto L53
            int r2 = r2 + r0
            goto L23
        L53:
            java.lang.Object[] r0 = r5.buffer
            java.lang.Object[] r6 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$insertEntryAtIndex(r0, r1, r6, r7)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r7 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            r7.<init>(r1, r1, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r6 = r7.asInsertResult()
            return r6
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> collisionRemove(K r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.buffer
            int r0 = r0.length
            r1 = 0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            kotlin.ranges.IntProgression r0 = (kotlin.ranges.IntProgression) r0
            r1 = 2
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.step(r0, r1)
            int r1 = r0.getFirst()
            int r2 = r0.getLast()
            int r0 = r0.getStep()
            if (r0 <= 0) goto L1f
            if (r1 <= r2) goto L23
        L1f:
            if (r0 >= 0) goto L36
            if (r2 > r1) goto L36
        L23:
            java.lang.Object r3 = r4.keyAtIndex(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 == 0) goto L32
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r4.collisionRemoveEntryAtIndex(r1)
            return r5
        L32:
            if (r1 == r2) goto L36
            int r1 = r1 + r0
            goto L23
        L36:
            return r4
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> collisionRemove(K r5, V r6) {
            r4 = this;
            java.lang.Object[] r0 = r4.buffer
            int r0 = r0.length
            r1 = 0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            kotlin.ranges.IntProgression r0 = (kotlin.ranges.IntProgression) r0
            r1 = 2
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.step(r0, r1)
            int r1 = r0.getFirst()
            int r2 = r0.getLast()
            int r0 = r0.getStep()
            if (r0 <= 0) goto L1f
            if (r1 <= r2) goto L23
        L1f:
            if (r0 >= 0) goto L40
            if (r2 > r1) goto L40
        L23:
            java.lang.Object r3 = r4.keyAtIndex(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r4.valueAtKeyIndex(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3)
            if (r3 == 0) goto L3c
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r4.collisionRemoveEntryAtIndex(r1)
            return r5
        L3c:
            if (r1 == r2) goto L40
            int r1 = r1 + r0
            goto L23
        L40:
            return r4
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> collisionRemoveEntryAtIndex(int r4) {
            r3 = this;
            java.lang.Object[] r0 = r3.buffer
            int r1 = r0.length
            r2 = 2
            if (r1 != r2) goto L8
            r4 = 0
            return r4
        L8:
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$removeEntryAtIndex(r0, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            r1 = 0
            r0.<init>(r1, r1, r4)
            return r0
    }

    private final boolean elementsIdentityEquals(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            int r1 = r6.nodeMap
            int r2 = r7.nodeMap
            r3 = 0
            if (r1 == r2) goto Lc
            return r3
        Lc:
            int r1 = r6.dataMap
            int r2 = r7.dataMap
            if (r1 == r2) goto L13
            return r3
        L13:
            java.lang.Object[] r1 = r6.buffer
            int r1 = r1.length
            r2 = r3
        L17:
            if (r2 >= r1) goto L27
            java.lang.Object[] r4 = r6.buffer
            r4 = r4[r2]
            java.lang.Object[] r5 = r7.buffer
            r5 = r5[r2]
            if (r4 == r5) goto L24
            return r3
        L24:
            int r2 = r2 + 1
            goto L17
        L27:
            return r0
    }

    private final boolean hasNodeAt(int r2) {
            r1 = this;
            int r0 = r1.nodeMap
            r2 = r2 & r0
            if (r2 == 0) goto L7
            r2 = 1
            goto L8
        L7:
            r2 = 0
        L8:
            return r2
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> insertEntryAt(int r3, K r4, V r5) {
            r2 = this;
            int r0 = r2.entryKeyIndex$runtime_release(r3)
            java.lang.Object[] r1 = r2.buffer
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$insertEntryAtIndex(r1, r0, r4, r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r0 = r2.dataMap
            r3 = r3 | r0
            int r0 = r2.nodeMap
            r5.<init>(r3, r0, r4)
            return r5
    }

    private final K keyAtIndex(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            r2 = r0[r2]
            return r2
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> makeNode(int r14, K r15, V r16, int r17, K r18, V r19, int r20, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r21) {
            r13 = this;
            r2 = r15
            r3 = r16
            r5 = r18
            r6 = r19
            r0 = r20
            r9 = r21
            r1 = 30
            r10 = 0
            if (r0 <= r1) goto L1a
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            java.lang.Object[] r1 = new java.lang.Object[]{r15, r3, r5, r6}
            r0.<init>(r10, r10, r1, r9)
            return r0
        L1a:
            r1 = r14
            int r11 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r14, r0)
            r4 = r17
            int r7 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r4, r0)
            r12 = 1
            if (r11 == r7) goto L4d
            r0 = 3
            r1 = 2
            r4 = 4
            if (r11 >= r7) goto L38
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r10] = r2
            r4[r12] = r3
            r4[r1] = r5
            r4[r0] = r6
            goto L42
        L38:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r10] = r5
            r4[r12] = r6
            r4[r1] = r2
            r4[r0] = r3
        L42:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r1 = r12 << r11
            int r2 = r12 << r7
            r1 = r1 | r2
            r0.<init>(r1, r10, r4, r9)
            return r0
        L4d:
            int r7 = r0 + 5
            r0 = r13
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r8 = r21
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r0.makeNode(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r2 = r12 << r11
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1.<init>(r10, r2, r0, r9)
            return r1
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> moveEntryToNode(int r9, int r10, int r11, K r12, V r13, int r14) {
            r8 = this;
            r7 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            java.lang.Object[] r9 = r0.bufferMoveEntryToNode(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r11 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r12 = r8.dataMap
            r12 = r12 ^ r10
            int r13 = r8.nodeMap
            r10 = r10 | r13
            r11.<init>(r12, r10, r9)
            return r11
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableCollisionPut(K r6, V r7, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r8) {
            r5 = this;
            java.lang.Object[] r0 = r5.buffer
            int r0 = r0.length
            r1 = 0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            kotlin.ranges.IntProgression r0 = (kotlin.ranges.IntProgression) r0
            r2 = 2
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.step(r0, r2)
            int r2 = r0.getFirst()
            int r3 = r0.getLast()
            int r0 = r0.getStep()
            if (r0 <= 0) goto L1f
            if (r2 <= r3) goto L23
        L1f:
            if (r0 >= 0) goto L6a
            if (r3 > r2) goto L6a
        L23:
            java.lang.Object r4 = r5.keyAtIndex(r2)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r4 == 0) goto L66
            java.lang.Object r6 = r5.valueAtKeyIndex(r2)
            r8.setOperationResult$runtime_release(r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r6 = r5.ownedBy
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r8.getOwnership()
            if (r6 != r0) goto L43
            java.lang.Object[] r6 = r5.buffer
            int r2 = r2 + 1
            r6[r2] = r7
            return r5
        L43:
            int r6 = r8.getModCount$runtime_release()
            int r6 = r6 + 1
            r8.setModCount$runtime_release(r6)
            java.lang.Object[] r6 = r5.buffer
            int r0 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            java.lang.String r0 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            int r2 = r2 + 1
            r6[r2] = r7
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r7 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r8 = r8.getOwnership()
            r7.<init>(r1, r1, r6, r8)
            return r7
        L66:
            if (r2 == r3) goto L6a
            int r2 = r2 + r0
            goto L23
        L6a:
            int r0 = r8.size()
            int r0 = r0 + 1
            r8.setSize(r0)
            java.lang.Object[] r0 = r5.buffer
            java.lang.Object[] r6 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$insertEntryAtIndex(r0, r1, r6, r7)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r7 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r8 = r8.getOwnership()
            r7.<init>(r1, r1, r6, r8)
            return r7
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableCollisionPutAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r12, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r13, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r14) {
            r11 = this;
            int r0 = r11.nodeMap
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = r2
        L9:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            int r0 = r11.dataMap
            if (r0 != 0) goto L12
            r0 = r1
            goto L13
        L12:
            r0 = r2
        L13:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            int r0 = r12.nodeMap
            if (r0 != 0) goto L1c
            r0 = r1
            goto L1d
        L1c:
            r0 = r2
        L1d:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            int r0 = r12.dataMap
            if (r0 != 0) goto L26
            r0 = r1
            goto L27
        L26:
            r0 = r2
        L27:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            java.lang.Object[] r0 = r11.buffer
            int r3 = r0.length
            java.lang.Object[] r4 = r12.buffer
            int r4 = r4.length
            int r3 = r3 + r4
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r3 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Object[] r4 = r11.buffer
            int r4 = r4.length
            java.lang.Object[] r5 = r12.buffer
            int r5 = r5.length
            kotlin.ranges.IntRange r5 = kotlin.ranges.RangesKt.until(r2, r5)
            kotlin.ranges.IntProgression r5 = (kotlin.ranges.IntProgression) r5
            r6 = 2
            kotlin.ranges.IntProgression r5 = kotlin.ranges.RangesKt.step(r5, r6)
            int r6 = r5.getFirst()
            int r7 = r5.getLast()
            int r5 = r5.getStep()
            if (r5 <= 0) goto L5b
            if (r6 <= r7) goto L5f
        L5b:
            if (r5 >= 0) goto L86
            if (r7 > r6) goto L86
        L5f:
            java.lang.Object[] r8 = r12.buffer
            r8 = r8[r6]
            boolean r8 = r11.collisionContainsKey(r8)
            if (r8 != 0) goto L7a
            java.lang.Object[] r8 = r12.buffer
            r9 = r8[r6]
            r0[r4] = r9
            int r9 = r4 + 1
            int r10 = r6 + 1
            r8 = r8[r10]
            r0[r9] = r8
            int r4 = r4 + 2
            goto L82
        L7a:
            int r8 = r13.getCount()
            int r8 = r8 + r1
            r13.setCount(r8)
        L82:
            if (r6 == r7) goto L86
            int r6 = r6 + r5
            goto L5f
        L86:
            java.lang.Object[] r13 = r11.buffer
            int r13 = r13.length
            if (r4 != r13) goto L8d
            r12 = r11
            goto La8
        L8d:
            java.lang.Object[] r13 = r12.buffer
            int r13 = r13.length
            if (r4 != r13) goto L93
            goto La8
        L93:
            int r12 = r0.length
            if (r4 != r12) goto L9c
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r12 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            r12.<init>(r2, r2, r0, r14)
            goto La8
        L9c:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r12 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r0, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r3)
            r12.<init>(r2, r2, r13, r14)
        La8:
            return r12
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableCollisionRemove(K r5, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r6) {
            r4 = this;
            java.lang.Object[] r0 = r4.buffer
            int r0 = r0.length
            r1 = 0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            kotlin.ranges.IntProgression r0 = (kotlin.ranges.IntProgression) r0
            r1 = 2
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.step(r0, r1)
            int r1 = r0.getFirst()
            int r2 = r0.getLast()
            int r0 = r0.getStep()
            if (r0 <= 0) goto L1f
            if (r1 <= r2) goto L23
        L1f:
            if (r0 >= 0) goto L36
            if (r2 > r1) goto L36
        L23:
            java.lang.Object r3 = r4.keyAtIndex(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 == 0) goto L32
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r4.mutableCollisionRemoveEntryAtIndex(r1, r6)
            return r5
        L32:
            if (r1 == r2) goto L36
            int r1 = r1 + r0
            goto L23
        L36:
            return r4
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableCollisionRemove(K r5, V r6, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r7) {
            r4 = this;
            java.lang.Object[] r0 = r4.buffer
            int r0 = r0.length
            r1 = 0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            kotlin.ranges.IntProgression r0 = (kotlin.ranges.IntProgression) r0
            r1 = 2
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.step(r0, r1)
            int r1 = r0.getFirst()
            int r2 = r0.getLast()
            int r0 = r0.getStep()
            if (r0 <= 0) goto L1f
            if (r1 <= r2) goto L23
        L1f:
            if (r0 >= 0) goto L40
            if (r2 > r1) goto L40
        L23:
            java.lang.Object r3 = r4.keyAtIndex(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r4.valueAtKeyIndex(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3)
            if (r3 == 0) goto L3c
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r4.mutableCollisionRemoveEntryAtIndex(r1, r7)
            return r5
        L3c:
            if (r1 == r2) goto L40
            int r1 = r1 + r0
            goto L23
        L40:
            return r4
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableCollisionRemoveEntryAtIndex(int r3, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r4) {
            r2 = this;
            int r0 = r4.size()
            int r0 = r0 + (-1)
            r4.setSize(r0)
            java.lang.Object r0 = r2.valueAtKeyIndex(r3)
            r4.setOperationResult$runtime_release(r0)
            java.lang.Object[] r0 = r2.buffer
            int r0 = r0.length
            r1 = 2
            if (r0 != r1) goto L18
            r3 = 0
            return r3
        L18:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r2.ownedBy
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r4.getOwnership()
            if (r0 != r1) goto L29
            java.lang.Object[] r4 = r2.buffer
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$removeEntryAtIndex(r4, r3)
            r2.buffer = r3
            return r2
        L29:
            java.lang.Object[] r0 = r2.buffer
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$removeEntryAtIndex(r0, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r4 = r4.getOwnership()
            r1 = 0
            r0.<init>(r1, r1, r3, r4)
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableInsertEntryAt(int r3, K r4, V r5, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r6) {
            r2 = this;
            int r0 = r2.entryKeyIndex$runtime_release(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r2.ownedBy
            if (r1 != r6) goto L16
            java.lang.Object[] r6 = r2.buffer
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$insertEntryAtIndex(r6, r0, r4, r5)
            r2.buffer = r4
            int r4 = r2.dataMap
            r3 = r3 | r4
            r2.dataMap = r3
            return r2
        L16:
            java.lang.Object[] r1 = r2.buffer
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$insertEntryAtIndex(r1, r0, r4, r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r0 = r2.dataMap
            r3 = r3 | r0
            int r0 = r2.nodeMap
            r5.<init>(r3, r0, r4, r6)
            return r5
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableMoveEntryToNode(int r2, int r3, int r4, K r5, V r6, int r7, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r8) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r1.ownedBy
            if (r0 != r8) goto L15
            java.lang.Object[] r2 = r1.bufferMoveEntryToNode(r2, r3, r4, r5, r6, r7, r8)
            r1.buffer = r2
            int r2 = r1.dataMap
            r2 = r2 ^ r3
            r1.dataMap = r2
            int r2 = r1.nodeMap
            r2 = r2 | r3
            r1.nodeMap = r2
            return r1
        L15:
            java.lang.Object[] r2 = r1.bufferMoveEntryToNode(r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r4 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r5 = r1.dataMap
            r5 = r5 ^ r3
            int r6 = r1.nodeMap
            r3 = r3 | r6
            r4.<init>(r5, r3, r2, r8)
            return r4
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutablePutAllFromOtherNodeCell(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r17, int r18, int r19, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r20, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r21) {
            r16 = this;
            r9 = r16
            r0 = r17
            r1 = r18
            r2 = r20
            boolean r3 = r9.hasNodeAt(r1)
            r4 = 0
            if (r3 == 0) goto L67
            int r3 = r9.nodeIndex$runtime_release(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r10 = r9.nodeAtIndex$runtime_release(r3)
            boolean r3 = r17.hasNodeAt(r18)
            if (r3 == 0) goto L2f
            int r1 = r17.nodeIndex$runtime_release(r18)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r0.nodeAtIndex$runtime_release(r1)
            int r1 = r19 + 5
            r7 = r21
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r10 = r10.mutablePutAll(r0, r1, r2, r7)
            goto Lf0
        L2f:
            r7 = r21
            boolean r3 = r17.hasEntryAt$runtime_release(r18)
            if (r3 == 0) goto Lf0
            int r1 = r17.entryKeyIndex$runtime_release(r18)
            java.lang.Object r12 = r0.keyAtIndex(r1)
            java.lang.Object r13 = r0.valueAtKeyIndex(r1)
            int r0 = r21.size()
            if (r12 == 0) goto L4d
            int r4 = r12.hashCode()
        L4d:
            r11 = r4
            int r14 = r19 + 5
            r15 = r21
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r10 = r10.mutablePut(r11, r12, r13, r14, r15)
            int r1 = r21.size()
            if (r1 != r0) goto Lf0
            int r0 = r20.getCount()
            int r0 = r0 + 1
            r2.setCount(r0)
            goto Lf0
        L67:
            r7 = r21
            boolean r3 = r17.hasNodeAt(r18)
            if (r3 == 0) goto Lb6
            int r3 = r17.nodeIndex$runtime_release(r18)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r0.nodeAtIndex$runtime_release(r3)
            boolean r3 = r9.hasEntryAt$runtime_release(r1)
            if (r3 == 0) goto Lb4
            int r1 = r9.entryKeyIndex$runtime_release(r1)
            java.lang.Object r5 = r9.keyAtIndex(r1)
            if (r5 == 0) goto L8c
            int r3 = r5.hashCode()
            goto L8d
        L8c:
            r3 = r4
        L8d:
            int r6 = r19 + 5
            boolean r3 = r0.containsKey(r3, r5, r6)
            if (r3 == 0) goto L9f
            int r1 = r20.getCount()
            int r1 = r1 + 1
            r2.setCount(r1)
            goto Lb4
        L9f:
            java.lang.Object r1 = r9.valueAtKeyIndex(r1)
            if (r5 == 0) goto La9
            int r4 = r5.hashCode()
        La9:
            r3 = r4
            r2 = r0
            r4 = r5
            r5 = r1
            r7 = r21
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r10 = r2.mutablePut(r3, r4, r5, r6, r7)
            goto Lf0
        Lb4:
            r10 = r0
            goto Lf0
        Lb6:
            int r2 = r9.entryKeyIndex$runtime_release(r1)
            java.lang.Object r3 = r9.keyAtIndex(r2)
            java.lang.Object r5 = r9.valueAtKeyIndex(r2)
            int r1 = r17.entryKeyIndex$runtime_release(r18)
            java.lang.Object r6 = r0.keyAtIndex(r1)
            java.lang.Object r8 = r0.valueAtKeyIndex(r1)
            if (r3 == 0) goto Ld6
            int r0 = r3.hashCode()
            r1 = r0
            goto Ld7
        Ld6:
            r1 = r4
        Ld7:
            if (r6 == 0) goto Lde
            int r0 = r6.hashCode()
            r4 = r0
        Lde:
            int r10 = r19 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r11 = r21.getOwnership()
            r0 = r16
            r2 = r3
            r3 = r5
            r5 = r6
            r6 = r8
            r7 = r10
            r8 = r11
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r10 = r0.makeNode(r1, r2, r3, r4, r5, r6, r7, r8)
        Lf0:
            return r10
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableRemoveEntryAtIndex(int r3, int r4, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r5) {
            r2 = this;
            int r0 = r5.size()
            int r0 = r0 + (-1)
            r5.setSize(r0)
            java.lang.Object r0 = r2.valueAtKeyIndex(r3)
            r5.setOperationResult$runtime_release(r0)
            java.lang.Object[] r0 = r2.buffer
            int r0 = r0.length
            r1 = 2
            if (r0 != r1) goto L18
            r3 = 0
            return r3
        L18:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r2.ownedBy
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r5.getOwnership()
            if (r0 != r1) goto L2e
            java.lang.Object[] r5 = r2.buffer
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$removeEntryAtIndex(r5, r3)
            r2.buffer = r3
            int r3 = r2.dataMap
            r3 = r3 ^ r4
            r2.dataMap = r3
            return r2
        L2e:
            java.lang.Object[] r0 = r2.buffer
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$removeEntryAtIndex(r0, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r1 = r2.dataMap
            r4 = r4 ^ r1
            int r1 = r2.nodeMap
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r5 = r5.getOwnership()
            r0.<init>(r4, r1, r3, r5)
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableRemoveNodeAtIndex(int r4, int r5, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r6) {
            r3 = this;
            java.lang.Object[] r0 = r3.buffer
            int r1 = r0.length
            r2 = 1
            if (r1 != r2) goto L8
            r4 = 0
            return r4
        L8:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r3.ownedBy
            if (r1 != r6) goto L18
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$removeNodeAtIndex(r0, r4)
            r3.buffer = r4
            int r4 = r3.nodeMap
            r4 = r4 ^ r5
            r3.nodeMap = r4
            return r3
        L18:
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$removeNodeAtIndex(r0, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r1 = r3.dataMap
            int r2 = r3.nodeMap
            r5 = r5 ^ r2
            r0.<init>(r1, r5, r4, r6)
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableReplaceNode(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r1, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r2, int r3, int r4, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r5) {
            r0 = this;
            if (r2 != 0) goto L7
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r1 = r0.mutableRemoveNodeAtIndex(r3, r4, r5)
            goto L14
        L7:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r4 = r0.ownedBy
            if (r4 == r5) goto L10
            if (r1 == r2) goto Le
            goto L10
        Le:
            r1 = r0
            goto L14
        L10:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r1 = r0.mutableUpdateNodeAtIndex(r3, r2, r5)
        L14:
            return r1
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableUpdateNodeAtIndex(int r4, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r5, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r6) {
            r3 = this;
            java.lang.Object[] r0 = r3.buffer
            int r1 = r0.length
            r2 = 1
            if (r1 != r2) goto L15
            java.lang.Object[] r1 = r5.buffer
            int r1 = r1.length
            r2 = 2
            if (r1 != r2) goto L15
            int r1 = r5.nodeMap
            if (r1 != 0) goto L15
            int r4 = r3.nodeMap
            r5.dataMap = r4
            return r5
        L15:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r3.ownedBy
            if (r1 != r6) goto L1c
            r0[r4] = r5
            return r3
        L1c:
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r0[r4] = r5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r4 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r5 = r3.dataMap
            int r1 = r3.nodeMap
            r4.<init>(r5, r1, r0, r6)
            return r4
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableUpdateValueAtIndex(int r3, V r4, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r5) {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r2.ownedBy
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r5.getOwnership()
            if (r0 != r1) goto Lf
            java.lang.Object[] r5 = r2.buffer
            int r3 = r3 + 1
            r5[r3] = r4
            return r2
        Lf:
            int r0 = r5.getModCount$runtime_release()
            int r0 = r0 + 1
            r5.setModCount$runtime_release(r0)
            java.lang.Object[] r0 = r2.buffer
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r3 = r3 + 1
            r0[r3] = r4
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r3 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r4 = r2.dataMap
            int r1 = r2.nodeMap
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r5 = r5.getOwnership()
            r3.<init>(r4, r1, r0, r5)
            return r3
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> removeEntryAtIndex(int r4, int r5) {
            r3 = this;
            java.lang.Object[] r0 = r3.buffer
            int r1 = r0.length
            r2 = 2
            if (r1 != r2) goto L8
            r4 = 0
            return r4
        L8:
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$removeEntryAtIndex(r0, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r1 = r3.dataMap
            r5 = r5 ^ r1
            int r1 = r3.nodeMap
            r0.<init>(r5, r1, r4)
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> removeNodeAtIndex(int r4, int r5) {
            r3 = this;
            java.lang.Object[] r0 = r3.buffer
            int r1 = r0.length
            r2 = 1
            if (r1 != r2) goto L8
            r4 = 0
            return r4
        L8:
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$removeNodeAtIndex(r0, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r1 = r3.dataMap
            int r2 = r3.nodeMap
            r5 = r5 ^ r2
            r0.<init>(r1, r5, r4)
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> replaceNode(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r1, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r2, int r3, int r4) {
            r0 = this;
            if (r2 != 0) goto L7
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r1 = r0.removeNodeAtIndex(r3, r4)
            goto Lf
        L7:
            if (r1 == r2) goto Le
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r1 = r0.updateNodeAtIndex(r3, r4, r2)
            goto Lf
        Le:
            r1 = r0
        Lf:
            return r1
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> updateNodeAtIndex(int r5, int r6, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r7) {
            r4 = this;
            java.lang.Object[] r0 = r7.buffer
            int r1 = r0.length
            r2 = 2
            if (r1 != r2) goto L30
            int r1 = r7.nodeMap
            if (r1 != 0) goto L30
            java.lang.Object[] r1 = r4.buffer
            int r1 = r1.length
            r2 = 1
            if (r1 != r2) goto L15
            int r5 = r4.nodeMap
            r7.dataMap = r5
            return r7
        L15:
            int r7 = r4.entryKeyIndex$runtime_release(r6)
            java.lang.Object[] r1 = r4.buffer
            r3 = 0
            r3 = r0[r3]
            r0 = r0[r2]
            java.lang.Object[] r5 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.access$replaceNodeWithEntry(r1, r5, r7, r3, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r7 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r0 = r4.dataMap
            r0 = r0 ^ r6
            int r1 = r4.nodeMap
            r6 = r6 ^ r1
            r7.<init>(r0, r6, r5)
            return r7
        L30:
            java.lang.Object[] r6 = r4.buffer
            int r0 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            java.lang.String r0 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r6[r5] = r7
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r7 = r4.dataMap
            int r0 = r4.nodeMap
            r5.<init>(r7, r0, r6)
            return r5
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> updateValueAtIndex(int r3, V r4) {
            r2 = this;
            java.lang.Object[] r0 = r2.buffer
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r3 = r3 + 1
            r0[r3] = r4
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r3 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            int r4 = r2.dataMap
            int r1 = r2.nodeMap
            r3.<init>(r4, r1, r0)
            return r3
    }

    private final V valueAtKeyIndex(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            int r2 = r2 + 1
            r2 = r0[r2]
            return r2
    }

    public final void accept$runtime_release(kotlin.jvm.functions.Function5<? super androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V>, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r2) {
            r1 = this;
            r0 = 0
            r1.accept(r2, r0, r0)
            return
    }

    public final boolean containsKey(int r3, K r4, int r5) {
            r2 = this;
            r0 = 1
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r3, r5)
            int r0 = r0 << r1
            boolean r1 = r2.hasEntryAt$runtime_release(r0)
            if (r1 == 0) goto L19
            int r3 = r2.entryKeyIndex$runtime_release(r0)
            java.lang.Object r3 = r2.keyAtIndex(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            return r3
        L19:
            boolean r1 = r2.hasNodeAt(r0)
            if (r1 == 0) goto L37
            int r0 = r2.nodeIndex$runtime_release(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r2.nodeAtIndex$runtime_release(r0)
            r1 = 30
            if (r5 != r1) goto L30
            boolean r3 = r0.collisionContainsKey(r4)
            return r3
        L30:
            int r5 = r5 + 5
            boolean r3 = r0.containsKey(r3, r4, r5)
            return r3
        L37:
            r3 = 0
            return r3
    }

    public final int entryCount$runtime_release() {
            r1 = this;
            int r0 = r1.dataMap
            int r0 = java.lang.Integer.bitCount(r0)
            return r0
    }

    public final int entryKeyIndex$runtime_release(int r2) {
            r1 = this;
            int r0 = r1.dataMap
            int r2 = r2 + (-1)
            r2 = r2 & r0
            int r2 = java.lang.Integer.bitCount(r2)
            int r2 = r2 * 2
            return r2
    }

    public final V get(int r4, K r5, int r6) {
            r3 = this;
            r0 = 1
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r4, r6)
            int r0 = r0 << r1
            boolean r1 = r3.hasEntryAt$runtime_release(r0)
            r2 = 0
            if (r1 == 0) goto L21
            int r4 = r3.entryKeyIndex$runtime_release(r0)
            java.lang.Object r6 = r3.keyAtIndex(r4)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L20
            java.lang.Object r4 = r3.valueAtKeyIndex(r4)
            return r4
        L20:
            return r2
        L21:
            boolean r1 = r3.hasNodeAt(r0)
            if (r1 == 0) goto L3f
            int r0 = r3.nodeIndex$runtime_release(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r3.nodeAtIndex$runtime_release(r0)
            r1 = 30
            if (r6 != r1) goto L38
            java.lang.Object r4 = r0.collisionGet(r5)
            return r4
        L38:
            int r6 = r6 + 5
            java.lang.Object r4 = r0.get(r4, r5, r6)
            return r4
        L3f:
            return r2
    }

    public final java.lang.Object[] getBuffer$runtime_release() {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            return r0
    }

    public final boolean hasEntryAt$runtime_release(int r2) {
            r1 = this;
            int r0 = r1.dataMap
            r2 = r2 & r0
            if (r2 == 0) goto L7
            r2 = 1
            goto L8
        L7:
            r2 = 0
        L8:
            return r2
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutablePut(int r11, K r12, V r13, int r14, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r15) {
            r10 = this;
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r11, r14)
            r1 = 1
            int r4 = r1 << r0
            boolean r0 = r10.hasEntryAt$runtime_release(r4)
            if (r0 == 0) goto L44
            int r3 = r10.entryKeyIndex$runtime_release(r4)
            java.lang.Object r0 = r10.keyAtIndex(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            if (r0 == 0) goto L2e
            java.lang.Object r11 = r10.valueAtKeyIndex(r3)
            r15.setOperationResult$runtime_release(r11)
            java.lang.Object r11 = r10.valueAtKeyIndex(r3)
            if (r11 != r13) goto L29
            return r10
        L29:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r11 = r10.mutableUpdateValueAtIndex(r3, r13, r15)
            return r11
        L2e:
            int r0 = r15.size()
            int r0 = r0 + r1
            r15.setSize(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r9 = r15.getOwnership()
            r2 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r11 = r2.mutableMoveEntryToNode(r3, r4, r5, r6, r7, r8, r9)
            return r11
        L44:
            boolean r0 = r10.hasNodeAt(r4)
            if (r0 == 0) goto L72
            int r0 = r10.nodeIndex$runtime_release(r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r7 = r10.nodeAtIndex$runtime_release(r0)
            r1 = 30
            if (r14 != r1) goto L5b
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r11 = r7.mutableCollisionPut(r12, r13, r15)
            goto L66
        L5b:
            int r5 = r14 + 5
            r1 = r7
            r2 = r11
            r3 = r12
            r4 = r13
            r6 = r15
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r11 = r1.mutablePut(r2, r3, r4, r5, r6)
        L66:
            if (r7 != r11) goto L69
            return r10
        L69:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r12 = r15.getOwnership()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r11 = r10.mutableUpdateNodeAtIndex(r0, r11, r12)
            return r11
        L72:
            int r11 = r15.size()
            int r11 = r11 + r1
            r15.setSize(r11)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r11 = r15.getOwnership()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r11 = r10.mutableInsertEntryAt(r4, r12, r13, r11)
            return r11
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutablePutAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r20, int r21, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r22, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r23) {
            r19 = this;
            r6 = r19
            r7 = r20
            r8 = r22
            if (r6 != r7) goto L10
            int r0 = r19.calculateSize()
            r8.plusAssign(r0)
            return r6
        L10:
            r0 = 30
            r9 = r21
            if (r9 <= r0) goto L1f
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r23.getOwnership()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r6.mutableCollisionPutAll(r7, r8, r0)
            return r0
        L1f:
            int r0 = r6.nodeMap
            int r1 = r7.nodeMap
            r0 = r0 | r1
            int r1 = r6.dataMap
            int r2 = r7.dataMap
            r3 = r1 ^ r2
            int r4 = ~r0
            r3 = r3 & r4
            r1 = r1 & r2
            r10 = r3
        L2e:
            if (r1 == 0) goto L51
            int r2 = java.lang.Integer.lowestOneBit(r1)
            int r3 = r6.entryKeyIndex$runtime_release(r2)
            java.lang.Object r3 = r6.keyAtIndex(r3)
            int r4 = r7.entryKeyIndex$runtime_release(r2)
            java.lang.Object r4 = r7.keyAtIndex(r4)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L4e
            r3 = r10 | r2
            r10 = r3
            goto L4f
        L4e:
            r0 = r0 | r2
        L4f:
            r1 = r1 ^ r2
            goto L2e
        L51:
            r1 = r0 & r10
            r11 = 0
            r12 = 1
            if (r1 != 0) goto L59
            r1 = r12
            goto L5a
        L59:
            r1 = r11
        L5a:
            if (r1 != 0) goto L61
            java.lang.String r1 = "Check failed."
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r1)
        L61:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r6.ownedBy
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r2 = r23.getOwnership()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L77
            int r1 = r6.dataMap
            if (r1 != r10) goto L77
            int r1 = r6.nodeMap
            if (r1 != r0) goto L77
            r13 = r6
            goto L8a
        L77:
            int r1 = java.lang.Integer.bitCount(r10)
            int r1 = r1 * 2
            int r2 = java.lang.Integer.bitCount(r0)
            int r1 = r1 + r2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r2 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode
            r2.<init>(r10, r0, r1)
            r13 = r2
        L8a:
            r14 = r0
            r15 = r11
        L8c:
            if (r14 == 0) goto Lb0
            int r16 = java.lang.Integer.lowestOneBit(r14)
            java.lang.Object[] r5 = r13.buffer
            int r0 = r5.length
            int r0 = r0 - r12
            int r17 = r0 - r15
            r0 = r19
            r1 = r20
            r2 = r16
            r3 = r21
            r4 = r22
            r18 = r5
            r5 = r23
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r0.mutablePutAllFromOtherNodeCell(r1, r2, r3, r4, r5)
            r18[r17] = r0
            int r15 = r15 + r12
            r14 = r14 ^ r16
            goto L8c
        Lb0:
            if (r10 == 0) goto Lfd
            int r0 = java.lang.Integer.lowestOneBit(r10)
            int r1 = r11 * 2
            boolean r2 = r7.hasEntryAt$runtime_release(r0)
            if (r2 != 0) goto Ld5
            int r2 = r6.entryKeyIndex$runtime_release(r0)
            java.lang.Object[] r3 = r13.buffer
            java.lang.Object r4 = r6.keyAtIndex(r2)
            r3[r1] = r4
            java.lang.Object[] r3 = r13.buffer
            int r1 = r1 + 1
            java.lang.Object r2 = r6.valueAtKeyIndex(r2)
            r3[r1] = r2
            goto Lf9
        Ld5:
            int r2 = r7.entryKeyIndex$runtime_release(r0)
            java.lang.Object[] r3 = r13.buffer
            java.lang.Object r4 = r7.keyAtIndex(r2)
            r3[r1] = r4
            java.lang.Object[] r3 = r13.buffer
            int r1 = r1 + 1
            java.lang.Object r2 = r7.valueAtKeyIndex(r2)
            r3[r1] = r2
            boolean r1 = r6.hasEntryAt$runtime_release(r0)
            if (r1 == 0) goto Lf9
            int r1 = r22.getCount()
            int r1 = r1 + r12
            r8.setCount(r1)
        Lf9:
            int r11 = r11 + 1
            r10 = r10 ^ r0
            goto Lb0
        Lfd:
            boolean r0 = r6.elementsIdentityEquals(r13)
            if (r0 == 0) goto L105
            r13 = r6
            goto L10c
        L105:
            boolean r0 = r7.elementsIdentityEquals(r13)
            if (r0 == 0) goto L10c
            r13 = r7
        L10c:
            return r13
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableRemove(int r9, K r10, int r11, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r12) {
            r8 = this;
            r0 = 1
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r9, r11)
            int r6 = r0 << r1
            boolean r0 = r8.hasEntryAt$runtime_release(r6)
            if (r0 == 0) goto L21
            int r9 = r8.entryKeyIndex$runtime_release(r6)
            java.lang.Object r11 = r8.keyAtIndex(r9)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)
            if (r10 == 0) goto L20
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r9 = r8.mutableRemoveEntryAtIndex(r9, r6, r12)
            return r9
        L20:
            return r8
        L21:
            boolean r0 = r8.hasNodeAt(r6)
            if (r0 == 0) goto L49
            int r5 = r8.nodeIndex$runtime_release(r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r3 = r8.nodeAtIndex$runtime_release(r5)
            r0 = 30
            if (r11 != r0) goto L38
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r9 = r3.mutableCollisionRemove(r10, r12)
            goto L3e
        L38:
            int r11 = r11 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r9 = r3.mutableRemove(r9, r10, r11, r12)
        L3e:
            r4 = r9
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r7 = r12.getOwnership()
            r2 = r8
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r9 = r2.mutableReplaceNode(r3, r4, r5, r6, r7)
            return r9
        L49:
            return r8
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> mutableRemove(int r12, K r13, V r14, int r15, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r16) {
            r11 = this;
            r6 = r11
            r2 = r13
            r3 = r14
            r0 = r15
            r7 = r16
            r1 = 1
            r4 = r12
            int r5 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r12, r15)
            int r8 = r1 << r5
            boolean r1 = r11.hasEntryAt$runtime_release(r8)
            if (r1 == 0) goto L32
            int r0 = r11.entryKeyIndex$runtime_release(r8)
            java.lang.Object r1 = r11.keyAtIndex(r0)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r1)
            if (r1 == 0) goto L31
            java.lang.Object r1 = r11.valueAtKeyIndex(r0)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r1)
            if (r1 == 0) goto L31
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r11.mutableRemoveEntryAtIndex(r0, r8, r7)
            return r0
        L31:
            return r6
        L32:
            boolean r1 = r11.hasNodeAt(r8)
            if (r1 == 0) goto L64
            int r9 = r11.nodeIndex$runtime_release(r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r10 = r11.nodeAtIndex$runtime_release(r9)
            r1 = 30
            if (r0 != r1) goto L49
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r10.mutableCollisionRemove(r13, r14, r7)
            goto L56
        L49:
            int r5 = r0 + 5
            r0 = r10
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r5
            r5 = r16
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r0.mutableRemove(r1, r2, r3, r4, r5)
        L56:
            r2 = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r5 = r16.getOwnership()
            r0 = r11
            r1 = r10
            r3 = r9
            r4 = r8
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r0.mutableReplaceNode(r1, r2, r3, r4, r5)
            return r0
        L64:
            return r6
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> nodeAtIndex$runtime_release(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            r2 = r0[r2]
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode) r2
            return r2
    }

    public final int nodeIndex$runtime_release(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.buffer
            int r0 = r0.length
            int r0 = r0 + (-1)
            int r1 = r2.nodeMap
            int r3 = r3 + (-1)
            r3 = r3 & r1
            int r3 = java.lang.Integer.bitCount(r3)
            int r0 = r0 - r3
            return r0
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.ModificationResult<K, V> put(int r10, K r11, V r12, int r13) {
            r9 = this;
            r0 = 1
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r10, r13)
            int r4 = r0 << r1
            boolean r0 = r9.hasEntryAt$runtime_release(r4)
            r1 = 0
            if (r0 == 0) goto L3a
            int r3 = r9.entryKeyIndex$runtime_release(r4)
            java.lang.Object r0 = r9.keyAtIndex(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 == 0) goto L2c
            java.lang.Object r10 = r9.valueAtKeyIndex(r3)
            if (r10 != r12) goto L23
            return r1
        L23:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r10 = r9.updateValueAtIndex(r3, r12)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r10 = r10.asUpdateResult()
            return r10
        L2c:
            r2 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r10 = r2.moveEntryToNode(r3, r4, r5, r6, r7, r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r10 = r10.asInsertResult()
            return r10
        L3a:
            boolean r0 = r9.hasNodeAt(r4)
            if (r0 == 0) goto L68
            int r0 = r9.nodeIndex$runtime_release(r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r2 = r9.nodeAtIndex$runtime_release(r0)
            r3 = 30
            if (r13 != r3) goto L53
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r10 = r2.collisionPut(r11, r12)
            if (r10 != 0) goto L5c
            return r1
        L53:
            int r13 = r13 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r10 = r2.put(r10, r11, r12, r13)
            if (r10 != 0) goto L5c
            return r1
        L5c:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r11 = r10.getNode()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r11 = r9.updateNodeAtIndex(r0, r4, r11)
            r10.setNode(r11)
            return r10
        L68:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r10 = r9.insertEntryAt(r4, r11, r12)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r10 = r10.asInsertResult()
            return r10
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> remove(int r5, K r6, int r7) {
            r4 = this;
            r0 = 1
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r5, r7)
            int r0 = r0 << r1
            boolean r1 = r4.hasEntryAt$runtime_release(r0)
            if (r1 == 0) goto L20
            int r5 = r4.entryKeyIndex$runtime_release(r0)
            java.lang.Object r7 = r4.keyAtIndex(r5)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L1f
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r4.removeEntryAtIndex(r5, r0)
            return r5
        L1f:
            return r4
        L20:
            boolean r1 = r4.hasNodeAt(r0)
            if (r1 == 0) goto L42
            int r1 = r4.nodeIndex$runtime_release(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r2 = r4.nodeAtIndex$runtime_release(r1)
            r3 = 30
            if (r7 != r3) goto L37
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r2.collisionRemove(r6)
            goto L3d
        L37:
            int r7 = r7 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r2.remove(r5, r6, r7)
        L3d:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r4.replaceNode(r2, r5, r1, r0)
            return r5
        L42:
            return r4
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> remove(int r5, K r6, V r7, int r8) {
            r4 = this;
            r0 = 1
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r5, r8)
            int r0 = r0 << r1
            boolean r1 = r4.hasEntryAt$runtime_release(r0)
            if (r1 == 0) goto L2a
            int r5 = r4.entryKeyIndex$runtime_release(r0)
            java.lang.Object r8 = r4.keyAtIndex(r5)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r6 == 0) goto L29
            java.lang.Object r6 = r4.valueAtKeyIndex(r5)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r6 == 0) goto L29
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r4.removeEntryAtIndex(r5, r0)
            return r5
        L29:
            return r4
        L2a:
            boolean r1 = r4.hasNodeAt(r0)
            if (r1 == 0) goto L4c
            int r1 = r4.nodeIndex$runtime_release(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r2 = r4.nodeAtIndex$runtime_release(r1)
            r3 = 30
            if (r8 != r3) goto L41
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r2.collisionRemove(r6, r7)
            goto L47
        L41:
            int r8 = r8 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r2.remove(r5, r6, r7, r8)
        L47:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r5 = r4.replaceNode(r2, r5, r1, r0)
            return r5
        L4c:
            return r4
    }
}
