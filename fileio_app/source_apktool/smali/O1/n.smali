.class public final LO1/n;
.super LM1/a;
.source "SourceFile"

# interfaces
.implements LO1/o;
.implements LO1/f;


# instance fields
.field public final g:LO1/b;


# direct methods
.method public constructor <init>(Lv1/i;LO1/b;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, LM1/a;-><init>(Lv1/i;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, LO1/n;->g:LO1/b;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final F(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LO1/n;->g:LO1/b;

    .line 3
    .line 4
    invoke-virtual {v1, p1, v0}, LO1/b;->f(Ljava/lang/Throwable;Z)Z

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, LM1/d0;->E(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final a(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LM1/d0;->Q()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LM1/m;

    .line 6
    .line 7
    if-nez v1, :cond_2

    .line 8
    .line 9
    instance-of v1, v0, LM1/b0;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, LM1/b0;

    .line 14
    .line 15
    invoke-virtual {v0}, LM1/b0;->e()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    if-nez p1, :cond_1

    .line 23
    .line 24
    new-instance p1, LM1/V;

    .line 25
    .line 26
    invoke-virtual {p0}, LM1/a;->H()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {p1, v0, v1, p0}, LM1/V;-><init>(Ljava/lang/String;Ljava/lang/Throwable;LM1/d0;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p0, p1}, LO1/n;->F(Ljava/util/concurrent/CancellationException;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    :goto_0
    return-void
.end method

.method public final e0(Ljava/lang/Throwable;Z)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LO1/n;->g:LO1/b;

    .line 3
    .line 4
    invoke-virtual {v1, p1, v0}, LO1/b;->f(Ljava/lang/Throwable;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    iget-object p2, p0, LM1/a;->f:Lv1/i;

    .line 13
    .line 14
    invoke-static {p1, p2}, LM1/x;->k(Ljava/lang/Throwable;Lv1/i;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final f0(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lr1/m;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iget-object v0, p0, LO1/n;->g:LO1/b;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1, p1}, LO1/b;->f(Ljava/lang/Throwable;Z)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final i()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO1/n;->g:LO1/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LO1/b;->i()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final k(Lx1/i;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO1/n;->g:LO1/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LO1/b;->k(Lx1/i;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final m(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO1/n;->g:LO1/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LO1/q;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final t(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO1/n;->g:LO1/b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LO1/q;->t(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
