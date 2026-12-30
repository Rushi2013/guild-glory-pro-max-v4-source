.class public final Ln/C;
.super LS/p;
.source "SourceFile"


# instance fields
.field public q:Lq/i;

.field public r:Lq/d;


# virtual methods
.method public final l0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final w0(Lq/i;Lq/h;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LS/p;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LS/p;->k0()LM1/w;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LR1/d;

    .line 10
    .line 11
    sget-object v1, LM1/t;->e:LM1/t;

    .line 12
    .line 13
    iget-object v0, v0, LR1/d;->d:Lv1/i;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lv1/i;->j(Lv1/h;)Lv1/g;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LM1/U;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    new-instance v2, LA/y;

    .line 25
    .line 26
    const/16 v3, 0x13

    .line 27
    .line 28
    invoke-direct {v2, p1, v3, p2}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v0, v2}, LM1/U;->p(Lkotlin/jvm/functions/Function1;)LM1/E;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v0, v1

    .line 37
    :goto_0
    invoke-virtual {p0}, LS/p;->k0()LM1/w;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    new-instance v3, Ln/B;

    .line 42
    .line 43
    invoke-direct {v3, p1, p2, v0, v1}, Ln/B;-><init>(Lq/i;Lq/h;LM1/E;Lv1/d;)V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x3

    .line 47
    const/4 p2, 0x0

    .line 48
    invoke-static {v2, v1, p2, v3, p1}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p1, p2}, Lq/i;->b(Lq/h;)V

    .line 53
    .line 54
    .line 55
    :goto_1
    return-void
.end method
