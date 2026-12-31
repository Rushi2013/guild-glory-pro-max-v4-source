package androidx.compose.runtime.external.kotlinx.collections.immutable;
/* compiled from: extensions.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\u0010%\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aQ\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0006H\u0001¢\u0006\u0002\u0010\u0007\u001a-\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005\"\u0002H\nH\u0001¢\u0006\u0002\u0010\f\u001a\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\nH\u0001\u001a-\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005\"\u0002H\nH\u0001¢\u0006\u0002\u0010\u000f\u001aQ\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0006H\u0001¢\u0006\u0002\u0010\u0007\u001a\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\nH\u0001\u001a-\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005\"\u0002H\nH\u0001¢\u0006\u0002\u0010\f\u001a \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\u0000\u001aQ\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0006H\u0000¢\u0006\u0002\u0010\u0007\u001a\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\nH\u0000\u001a-\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005\"\u0002H\nH\u0000¢\u0006\u0002\u0010\f\u001a\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\nH\u0000\u001a-\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005\"\u0002H\nH\u0000¢\u0006\u0002\u0010\u000f\u001a \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\u0000\u001aQ\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0006H\u0000¢\u0006\u0002\u0010\u0007\u001a\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\nH\u0000\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005\"\u0002H\nH\u0000¢\u0006\u0002\u0010\f\u001a-\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0019H\u0080\u0004\u001a-\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0019H\u0080\u0004\u001a,\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\u0018\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00182\u0006\u0010\u001b\u001a\u0002H\nH\u0080\n¢\u0006\u0002\u0010\u001c\u001a4\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\u0018\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00182\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005H\u0080\u0002¢\u0006\u0002\u0010\u001d\u001a-\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\u0018\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0019H\u0080\u0002\u001a-\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\u0018\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u001eH\u0080\u0002\u001a,\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000e2\u0006\u0010\u001b\u001a\u0002H\nH\u0080\n¢\u0006\u0002\u0010\u001f\u001a4\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000e2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005H\u0080\u0002¢\u0006\u0002\u0010 \u001a-\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0019H\u0080\u0002\u001a-\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u001eH\u0080\u0002\u001a@\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010!\u001a\u0002H\u0002H\u0080\u0002¢\u0006\u0002\u0010\"\u001aH\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u000e\u0010#\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0005H\u0080\u0002¢\u0006\u0002\u0010$\u001aA\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0019H\u0080\u0002\u001aA\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u001eH\u0080\u0002\u001a,\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\u0006\u0010\u001b\u001a\u0002H\nH\u0080\n¢\u0006\u0002\u0010%\u001a4\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005H\u0080\u0002¢\u0006\u0002\u0010&\u001a-\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0019H\u0080\u0002\u001a-\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u001eH\u0080\u0002\u001a9\u0010'\u001a\b\u0012\u0004\u0012\u0002H(0\u000e\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u000e2\u0018\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H(0+\u0012\u0004\u0012\u00020,0*H\u0080\b\u001aS\u0010'\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u001e\u0010)\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030-\u0012\u0004\u0012\u00020,0*H\u0080\b\u001a9\u0010'\u001a\b\u0012\u0004\u0012\u0002H(0\t\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\t2\u0018\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H(0.\u0012\u0004\u0012\u00020,0*H\u0080\b\u001a,\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\u0018\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00182\u0006\u0010\u001b\u001a\u0002H\nH\u0080\n¢\u0006\u0002\u0010\u001c\u001a4\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\u0018\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00182\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005H\u0080\u0002¢\u0006\u0002\u0010\u001d\u001a-\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\u0018\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0019H\u0080\u0002\u001a-\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\u0018\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u001eH\u0080\u0002\u001a,\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000e2\u0006\u0010\u001b\u001a\u0002H\nH\u0080\n¢\u0006\u0002\u0010\u001f\u001a4\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000e2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005H\u0080\u0002¢\u0006\u0002\u0010 \u001a-\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0019H\u0080\u0002\u001a-\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u001eH\u0080\u0002\u001aT\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u001a\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005H\u0080\n¢\u0006\u0002\u00100\u001aG\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0006H\u0080\n\u001aM\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0019H\u0080\n\u001aI\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0014\u00102\u001a\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u000303H\u0080\n\u001aM\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u001eH\u0080\n\u001a,\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\u0006\u0010\u001b\u001a\u0002H\nH\u0080\n¢\u0006\u0002\u0010%\u001a4\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\n0\u0005H\u0080\u0002¢\u0006\u0002\u0010&\u001a-\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0019H\u0080\u0002\u001a-\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u001eH\u0080\u0002\u001aS\u00104\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u001a\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005H\u0000¢\u0006\u0002\u00100\u001aL\u00104\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0019H\u0000\u001aH\u00104\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0014\u00102\u001a\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u000303H\u0000\u001aL\u00104\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u001eH\u0000\u001a\u0012\u00105\u001a\b\u0012\u0004\u0012\u00020706*\u000208H\u0000\u001a\u001e\u00105\u001a\b\u0012\u0004\u0012\u0002H(06\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u0019H\u0000\u001a\u001e\u00105\u001a\b\u0012\u0004\u0012\u0002H(06\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u001eH\u0000\u001a0\u00109\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030:\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u000303H\u0000\u001a\u0012\u0010;\u001a\b\u0012\u0004\u0012\u0002070\t*\u000208H\u0000\u001a\u001e\u0010;\u001a\b\u0012\u0004\u0012\u0002H(0<\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u0019H\u0000\u001a\u001e\u0010;\u001a\b\u0012\u0004\u0012\u0002H(0<\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u001eH\u0000\u001a0\u0010=\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u000303H\u0000\u001a\u0012\u0010>\u001a\b\u0012\u0004\u0012\u0002070\t*\u000208H\u0000\u001a\u001e\u0010>\u001a\b\u0012\u0004\u0012\u0002H(0\t\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u0019H\u0000\u001a\u001e\u0010>\u001a\b\u0012\u0004\u0012\u0002H(0\t\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u001eH\u0000\u001a\u0012\u0010?\u001a\b\u0012\u0004\u0012\u0002070\u000e*\u000208H\u0000\u001a\u001e\u0010?\u001a\b\u0012\u0004\u0012\u0002H(0\u000e\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u0019H\u0000\u001a\u001e\u0010?\u001a\b\u0012\u0004\u0012\u0002H(0\u000e\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u001eH\u0000\u001a0\u0010@\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u000303H\u0000\u001a\u0012\u0010A\u001a\b\u0012\u0004\u0012\u0002070\t*\u000208H\u0000\u001a\u001e\u0010A\u001a\b\u0012\u0004\u0012\u0002H(0\t\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u0019H\u0000\u001a\u001e\u0010A\u001a\b\u0012\u0004\u0012\u0002H(0\t\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u0002H(0\u001eH\u0000¨\u0006B"}, d2 = {"immutableHashMapOf", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "K", "V", "pairs", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "immutableHashSetOf", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "E", "elements", "([Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "immutableListOf", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "([Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "immutableMapOf", "immutableSetOf", "persistentHashMapOf", "persistentHashSetOf", "persistentListOf", "persistentMapOf", "persistentSetOf", "intersect", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentCollection;", "", "minus", "element", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentCollection;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentCollection;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentCollection;[Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentCollection;", "Lkotlin/sequences/Sequence;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;[Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "key", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "keys", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;[Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;[Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "mutate", "T", "mutator", "Lkotlin/Function1;", "", "", "", "", "plus", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;[Lkotlin/Pair;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "pair", "map", "", "putAll", "toImmutableList", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableList;", "", "", "toImmutableMap", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableMap;", "toImmutableSet", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableSet;", "toPersistentHashMap", "toPersistentHashSet", "toPersistentList", "toPersistentMap", "toPersistentSet", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ExtensionsKt {
    @kotlin.Deprecated(message = "Use persistentHashMapOf instead.", replaceWith = @kotlin.ReplaceWith(expression = "persistentHashMapOf(*pairs)", imports = {}))
    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> immutableHashMapOf(kotlin.Pair<? extends K, ? extends V>... r1) {
            int r0 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            kotlin.Pair[] r1 = (kotlin.Pair[]) r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = persistentHashMapOf(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use persistentHashSetOf instead.", replaceWith = @kotlin.ReplaceWith(expression = "persistentHashSetOf(*elements)", imports = {}))
    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> immutableHashSetOf(E... r1) {
            int r0 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = persistentHashSetOf(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use persistentListOf instead.", replaceWith = @kotlin.ReplaceWith(expression = "persistentListOf()", imports = {}))
    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> immutableListOf() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = persistentListOf()
            return r0
    }

    @kotlin.Deprecated(message = "Use persistentListOf instead.", replaceWith = @kotlin.ReplaceWith(expression = "persistentListOf(*elements)", imports = {}))
    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> immutableListOf(E... r1) {
            int r0 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = persistentListOf(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use persistentMapOf instead.", replaceWith = @kotlin.ReplaceWith(expression = "persistentMapOf(*pairs)", imports = {}))
    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> immutableMapOf(kotlin.Pair<? extends K, ? extends V>... r1) {
            int r0 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            kotlin.Pair[] r1 = (kotlin.Pair[]) r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = persistentMapOf(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use persistentSetOf instead.", replaceWith = @kotlin.ReplaceWith(expression = "persistentSetOf()", imports = {}))
    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> immutableSetOf() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = persistentSetOf()
            return r0
    }

    @kotlin.Deprecated(message = "Use persistentSetOf instead.", replaceWith = @kotlin.ReplaceWith(expression = "persistentSetOf(*elements)", imports = {}))
    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> immutableSetOf(E... r1) {
            int r0 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = persistentSetOf(r1)
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> intersect(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<? extends E> r0, java.lang.Iterable<? extends E> r1) {
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = toPersistentSet(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = intersect(r0, r1)
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> intersect(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<? extends E> r1, java.lang.Iterable<? extends E> r2) {
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto Lb
            java.util.Collection r2 = (java.util.Collection) r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r1.retainAll(r2)
            goto L1b
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r1 = r1.builder()
            r0 = r1
            java.util.Set r0 = (java.util.Set) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.retainAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r1.build()
        L1b:
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<? extends E> r1, java.lang.Iterable<? extends E> r2) {
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto Lb
            java.util.Collection r2 = (java.util.Collection) r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = r1.removeAll(r2)
            goto L19
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection$Builder r1 = r1.builder()
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = r1.build()
        L19:
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<? extends E> r0, E r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r0 = r0.remove(r1)
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<? extends E> r1, kotlin.sequences.Sequence<? extends E> r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection$Builder r1 = r1.builder()
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = r1.build()
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<? extends E> r1, E[] r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection$Builder r1 = r1.builder()
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = r1.build()
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r1, java.lang.Iterable<? extends E> r2) {
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto Lb
            java.util.Collection r2 = (java.util.Collection) r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.removeAll(r2)
            goto L1b
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r1 = r1.builder()
            r0 = r1
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.build()
        L1b:
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r0, E r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.remove(r1)
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r1, kotlin.sequences.Sequence<? extends E> r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r1 = r1.builder()
            r0 = r1
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.build()
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r1, E[] r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r1 = r1.builder()
            r0 = r1
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.build()
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r1, java.lang.Iterable<? extends K> r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r1 = r1.builder()
            r0 = r1
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.keySet()
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r1.build()
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r1, K r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.minus, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.minus>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r1.remove(r2)
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r1, kotlin.sequences.Sequence<? extends K> r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r1 = r1.builder()
            r0 = r1
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.keySet()
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r1.build()
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r1, K[] r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r1 = r1.builder()
            r0 = r1
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.keySet()
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r1.build()
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<? extends E> r1, java.lang.Iterable<? extends E> r2) {
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto Lb
            java.util.Collection r2 = (java.util.Collection) r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r1.removeAll(r2)
            goto L1b
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r1 = r1.builder()
            r0 = r1
            java.util.Set r0 = (java.util.Set) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r1.build()
        L1b:
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<? extends E> r0, E r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.remove(r1)
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<? extends E> r1, kotlin.sequences.Sequence<? extends E> r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r1 = r1.builder()
            r0 = r1
            java.util.Set r0 = (java.util.Set) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r1.build()
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> minus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<? extends E> r1, E[] r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r1 = r1.builder()
            r0 = r1
            java.util.Set r0 = (java.util.Set) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.removeAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r1.build()
            return r1
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<T> mutate(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T> r0, kotlin.jvm.functions.Function1<? super java.util.List<T>, kotlin.Unit> r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = r0.builder()
            r1.invoke(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.build()
            return r0
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> mutate(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r1, kotlin.jvm.functions.Function1<? super java.util.Map<K, V>, kotlin.Unit> r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r1 = r1.builder()
            r2.invoke(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r1.build()
            return r1
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<T> mutate(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<? extends T> r0, kotlin.jvm.functions.Function1<? super java.util.Set<T>, kotlin.Unit> r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r0 = r0.builder()
            r1.invoke(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.build()
            return r0
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> persistentHashMapOf() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r0 = r0.emptyOf$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r0
            return r0
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> persistentHashMapOf(kotlin.Pair<? extends K, ? extends V>... r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r0 = r0.emptyOf$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r0
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r0 = r0.builder()
            r1 = r0
            java.util.Map r1 = (java.util.Map) r1
            kotlin.collections.MapsKt.putAll(r1, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r2 = r0.build()
            return r2
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> persistentHashSetOf() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.emptyOf$runtime_release()
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> persistentHashSetOf(E... r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.emptyOf$runtime_release()
            java.util.List r1 = kotlin.collections.ArraysKt.asList(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.addAll(r1)
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> persistentListOf() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.persistentVectorOf()
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> persistentListOf(E... r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.persistentVectorOf()
            java.util.List r1 = kotlin.collections.ArraysKt.asList(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.addAll(r1)
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> persistentMapOf() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap r0 = r0.emptyOf$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r0
            return r0
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> persistentMapOf(kotlin.Pair<? extends K, ? extends V>... r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap r0 = r0.emptyOf$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r0
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r0 = r0.builder()
            r1 = r0
            java.util.Map r1 = (java.util.Map) r1
            kotlin.collections.MapsKt.putAll(r1, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r2 = r0.build()
            return r2
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> persistentSetOf() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.emptyOf$runtime_release()
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> persistentSetOf(E... r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.emptyOf$runtime_release()
            java.util.List r1 = kotlin.collections.ArraysKt.asList(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.addAll(r1)
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<? extends E> r1, java.lang.Iterable<? extends E> r2) {
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto Lb
            java.util.Collection r2 = (java.util.Collection) r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = r1.addAll(r2)
            goto L19
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection$Builder r1 = r1.builder()
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = r1.build()
        L19:
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<? extends E> r0, E r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r0 = r0.add(r1)
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<? extends E> r1, kotlin.sequences.Sequence<? extends E> r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection$Builder r1 = r1.builder()
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = r1.build()
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection<? extends E> r1, E[] r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection$Builder r1 = r1.builder()
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = r1.build()
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r1, java.lang.Iterable<? extends E> r2) {
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto Lb
            java.util.Collection r2 = (java.util.Collection) r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.addAll(r2)
            goto L1b
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r1 = r1.builder()
            r0 = r1
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.build()
        L1b:
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r0, E r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.add(r1)
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r1, kotlin.sequences.Sequence<? extends E> r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r1 = r1.builder()
            r0 = r1
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.build()
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r1, E[] r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r1 = r1.builder()
            r0 = r1
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.build()
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r0, java.lang.Iterable<? extends kotlin.Pair<? extends K, ? extends V>> r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = putAll(r0, r1)
            return r0
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r0, java.util.Map<? extends K, ? extends V> r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = putAll(r0, r1)
            return r0
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r1, kotlin.Pair<? extends K, ? extends V> r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.plus, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.plus>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r1.put(r0, r2)
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r0, kotlin.sequences.Sequence<? extends kotlin.Pair<? extends K, ? extends V>> r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = putAll(r0, r1)
            return r0
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r0, kotlin.Pair<? extends K, ? extends V>[] r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = putAll(r0, r1)
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<? extends E> r1, java.lang.Iterable<? extends E> r2) {
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto Lb
            java.util.Collection r2 = (java.util.Collection) r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r1.addAll(r2)
            goto L1b
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r1 = r1.builder()
            r0 = r1
            java.util.Set r0 = (java.util.Set) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r1.build()
        L1b:
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<? extends E> r0, E r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.add(r1)
            return r0
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<? extends E> r1, kotlin.sequences.Sequence<? extends E> r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r1 = r1.builder()
            r0 = r1
            java.util.Set r0 = (java.util.Set) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r1.build()
            return r1
    }

    public static final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> plus(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<? extends E> r1, E[] r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r1 = r1.builder()
            r0 = r1
            java.util.Set r0 = (java.util.Set) r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r1.build()
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> putAll(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r1, java.lang.Iterable<? extends kotlin.Pair<? extends K, ? extends V>> r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r1 = r1.builder()
            r0 = r1
            java.util.Map r0 = (java.util.Map) r0
            kotlin.collections.MapsKt.putAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r1.build()
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> putAll(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r1, java.util.Map<? extends K, ? extends V> r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.putAll, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.putAll>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r1.putAll(r2)
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> putAll(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r1, kotlin.sequences.Sequence<? extends kotlin.Pair<? extends K, ? extends V>> r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r1 = r1.builder()
            r0 = r1
            java.util.Map r0 = (java.util.Map) r0
            kotlin.collections.MapsKt.putAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r1.build()
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> putAll(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<? extends K, ? extends V> r1, kotlin.Pair<? extends K, ? extends V>[] r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r1 = r1.builder()
            r0 = r1
            java.util.Map r0 = (java.util.Map) r0
            kotlin.collections.MapsKt.putAll(r0, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r1.build()
            return r1
    }

    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<java.lang.Character> toImmutableList(java.lang.CharSequence r0) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = toPersistentList(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList) r0
            return r0
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<T> toImmutableList(java.lang.Iterable<? extends T> r1) {
            boolean r0 = r1 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList
            if (r0 == 0) goto L8
            r0 = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 != 0) goto L12
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = toPersistentList(r1)
            r0 = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList) r0
        L12:
            return r0
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<T> toImmutableList(kotlin.sequences.Sequence<? extends T> r0) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = toPersistentList(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList) r0
            return r0
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap<K, V> toImmutableMap(java.util.Map<K, ? extends V> r2) {
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 != 0) goto L2c
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder
            if (r0 == 0) goto L14
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder) r0
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L1b
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r0.build()
        L1b:
            if (r1 == 0) goto L21
            r0 = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap) r0
            goto L2c
        L21:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = persistentMapOf()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r2 = r0.putAll(r2)
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap) r0
        L2c:
            return r0
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<T> toImmutableSet(java.lang.Iterable<? extends T> r2) {
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 != 0) goto L2c
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet.Builder
            if (r0 == 0) goto L14
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet.Builder) r0
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L1b
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.build()
        L1b:
            if (r1 == 0) goto L21
            r0 = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet) r0
            goto L2c
        L21:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = persistentSetOf()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r2 = plus(r0, r2)
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet) r0
        L2c:
            return r0
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<T> toImmutableSet(kotlin.sequences.Sequence<? extends T> r0) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = toPersistentSet(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet) r0
            return r0
    }

    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<java.lang.Character> toImmutableSet(java.lang.CharSequence r0) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = toPersistentSet(r0)
            return r0
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> toPersistentHashMap(java.util.Map<K, ? extends V> r2) {
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto Lf
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r0
            goto L2e
        Lf:
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder
            if (r0 == 0) goto L17
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder) r0
            goto L18
        L17:
            r0 = r1
        L18:
            if (r0 == 0) goto L1e
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r1 = r0.build()
        L1e:
            if (r1 == 0) goto L24
            r0 = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r0
            goto L2e
        L24:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r0 = r0.emptyOf$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.putAll(r2)
        L2e:
            return r0
    }

    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<java.lang.Character> toPersistentHashSet(java.lang.CharSequence r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = persistentHashSetOf()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r0 = r0.builder()
            r1 = r0
            java.util.Set r1 = (java.util.Set) r1
            java.util.Collection r1 = (java.util.Collection) r1
            kotlin.text.StringsKt.toCollection(r2, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r2 = r0.build()
            return r2
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<T> toPersistentHashSet(java.lang.Iterable<? extends T> r2) {
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto Lf
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
            goto L2e
        Lf:
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder
            if (r0 == 0) goto L17
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder) r0
            goto L18
        L17:
            r0 = r1
        L18:
            if (r0 == 0) goto L1e
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r1 = r0.build()
        L1e:
            if (r1 == 0) goto L24
            r0 = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
            goto L2e
        L24:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.emptyOf$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = plus(r0, r2)
        L2e:
            return r0
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<T> toPersistentHashSet(kotlin.sequences.Sequence<? extends T> r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = persistentHashSetOf()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = plus(r0, r1)
            return r1
    }

    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<java.lang.Character> toPersistentList(java.lang.CharSequence r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = persistentListOf()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = r0.builder()
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            java.util.Collection r1 = (java.util.Collection) r1
            kotlin.text.StringsKt.toCollection(r2, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r0.build()
            return r2
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<T> toPersistentList(java.lang.Iterable<? extends T> r2) {
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 != 0) goto L27
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList.Builder
            if (r0 == 0) goto L14
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList.Builder) r0
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L1b
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.build()
        L1b:
            if (r1 != 0) goto L26
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = persistentListOf()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = plus(r0, r2)
            goto L27
        L26:
            r0 = r1
        L27:
            return r0
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<T> toPersistentList(kotlin.sequences.Sequence<? extends T> r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = persistentListOf()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = plus(r0, r1)
            return r1
    }

    public static final <K, V> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> toPersistentMap(java.util.Map<K, ? extends V> r2) {
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto Lf
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r0
            goto L2c
        Lf:
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder
            if (r0 == 0) goto L17
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder) r0
            goto L18
        L17:
            r0 = r1
        L18:
            if (r0 == 0) goto L1e
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r0.build()
        L1e:
            if (r1 != 0) goto L2b
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap r0 = r0.emptyOf$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.putAll(r2)
            goto L2c
        L2b:
            r0 = r1
        L2c:
            return r0
    }

    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<java.lang.Character> toPersistentSet(java.lang.CharSequence r2) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = persistentSetOf()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r0 = r0.builder()
            r1 = r0
            java.util.Set r1 = (java.util.Set) r1
            java.util.Collection r1 = (java.util.Collection) r1
            kotlin.text.StringsKt.toCollection(r2, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r2 = r0.build()
            return r2
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<T> toPersistentSet(java.lang.Iterable<? extends T> r2) {
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto Lf
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
            goto L2c
        Lf:
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder
            if (r0 == 0) goto L17
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder) r0
            goto L18
        L17:
            r0 = r1
        L18:
            if (r0 == 0) goto L1e
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.build()
        L1e:
            if (r1 != 0) goto L2b
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.emptyOf$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = plus(r0, r2)
            goto L2c
        L2b:
            r0 = r1
        L2c:
            return r0
    }

    public static final <T> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<T> toPersistentSet(kotlin.sequences.Sequence<? extends T> r1) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = persistentSetOf()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = plus(r0, r1)
            return r1
    }
}
