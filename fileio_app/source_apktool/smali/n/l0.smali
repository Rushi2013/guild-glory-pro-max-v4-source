.class public final Ln/l0;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/m0;


# instance fields
.field public q:Ln/o0;

.field public r:Z

.field public s:Z


# virtual methods
.method public final C(Lx0/i;)V
    .locals 5

    .line 1
    sget-object v0, Lx0/r;->a:[LJ1/d;

    .line 2
    .line 3
    sget-object v0, Lx0/p;->l:Lx0/s;

    .line 4
    .line 5
    sget-object v1, Lx0/r;->a:[LJ1/d;

    .line 6
    .line 7
    const/4 v2, 0x6

    .line 8
    aget-object v2, v1, v2

    .line 9
    .line 10
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {v0, p1, v2}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lx0/g;

    .line 16
    .line 17
    new-instance v2, Ln/k0;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v2, p0, v3}, Ln/k0;-><init>(Ln/l0;I)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Ln/k0;

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    invoke-direct {v3, p0, v4}, Ln/k0;-><init>(Ln/l0;I)V

    .line 27
    .line 28
    .line 29
    iget-boolean v4, p0, Ln/l0;->r:Z

    .line 30
    .line 31
    invoke-direct {v0, v2, v3, v4}, Lx0/g;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V

    .line 32
    .line 33
    .line 34
    iget-boolean v2, p0, Ln/l0;->s:Z

    .line 35
    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    sget-object v2, Lx0/p;->p:Lx0/s;

    .line 39
    .line 40
    const/16 v3, 0xb

    .line 41
    .line 42
    aget-object v1, v1, v3

    .line 43
    .line 44
    invoke-virtual {v2, p1, v0}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    sget-object v2, Lx0/p;->o:Lx0/s;

    .line 49
    .line 50
    const/16 v3, 0xa

    .line 51
    .line 52
    aget-object v1, v1, v3

    .line 53
    .line 54
    invoke-virtual {v2, p1, v0}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method
