.class public final Ln/F;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/k;
.implements Lq0/b0;


# instance fields
.field public q:Lt/w;

.field public r:Z


# virtual methods
.method public final g0()V
    .locals 3

    .line 1
    new-instance v0, LD1/t;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LA/g0;

    .line 7
    .line 8
    const/4 v2, 0x4

    .line 9
    invoke-direct {v1, v0, v2, p0}, LA/g0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0, v1}, Lq0/f;->q(LS/p;Lkotlin/jvm/functions/Function0;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, LD1/t;->d:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lt/w;

    .line 18
    .line 19
    iget-boolean v1, p0, Ln/F;->r:Z

    .line 20
    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget-object v1, p0, Ln/F;->q:Lt/w;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Lt/w;->b()V

    .line 28
    .line 29
    .line 30
    :cond_0
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Lt/w;->a()Lt/w;

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    :goto_0
    iput-object v0, p0, Ln/F;->q:Lt/w;

    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final l0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final q0()V
    .locals 1

    .line 1
    iget-object v0, p0, Ln/F;->q:Lt/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lt/w;->b()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Ln/F;->q:Lt/w;

    .line 10
    .line 11
    return-void
.end method
