.class public final LG/K0;
.super LQ/z;
.source "SourceFile"


# instance fields
.field public c:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQ/z;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LG/K0;->c:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LQ/z;)V
    .locals 2

    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord"

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LG/K0;

    .line 7
    .line 8
    iget-wide v0, p1, LG/K0;->c:J

    .line 9
    .line 10
    iput-wide v0, p0, LG/K0;->c:J

    .line 11
    .line 12
    return-void
.end method

.method public final b()LQ/z;
    .locals 3

    .line 1
    new-instance v0, LG/K0;

    .line 2
    .line 3
    iget-wide v1, p0, LG/K0;->c:J

    .line 4
    .line 5
    invoke-direct {v0, v1, v2}, LG/K0;-><init>(J)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
