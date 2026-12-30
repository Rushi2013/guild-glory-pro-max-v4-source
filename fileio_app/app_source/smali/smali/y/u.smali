.class public final Ly/u;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/k;
.implements Lq0/p;
.implements Lq0/l;


# instance fields
.field public q:Ly/f;

.field public r:Lw/Q;

.field public s:LA/b0;

.field public final t:LG/j0;


# direct methods
.method public constructor <init>(Ly/f;Lw/Q;LA/b0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LS/p;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly/u;->q:Ly/f;

    .line 5
    .line 6
    iput-object p2, p0, Ly/u;->r:Lw/Q;

    .line 7
    .line 8
    iput-object p3, p0, Ly/u;->s:LA/b0;

    .line 9
    .line 10
    sget-object p1, LG/W;->i:LG/W;

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-static {p2, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Ly/u;->t:LG/j0;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final P(Lq0/Z;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/u;->t:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o0()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/u;->q:Ly/f;

    .line 2
    .line 3
    iget-object v1, v0, Ly/f;->a:Ly/u;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iput-object p0, v0, Ly/f;->a:Ly/u;

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v1, "Expected textInputModifierNode to be null"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public final p0()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/u;->q:Ly/f;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ly/f;->k(Ly/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
