.class public final Lp/E;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lp/l0;


# direct methods
.method public synthetic constructor <init>(Lp/l0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lp/E;->e:I

    iput-object p1, p0, Lp/E;->f:Lp/l0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lp/E;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Lr0/m0;->f:LG/T0;

    .line 7
    .line 8
    iget-object v1, p0, Lp/E;->f:Lp/l0;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, LL0/b;

    .line 15
    .line 16
    new-instance v2, LA/Z;

    .line 17
    .line 18
    invoke-direct {v2, v0}, LA/Z;-><init>(LL0/b;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lm/u;

    .line 22
    .line 23
    invoke-direct {v0, v2}, Lm/u;-><init>(LA/Z;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, v1, Lp/l0;->E:Lp/m;

    .line 27
    .line 28
    iput-object v0, v1, Lp/m;->a:Lm/u;

    .line 29
    .line 30
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 31
    .line 32
    return-object v0

    .line 33
    :pswitch_0
    iget-object v0, p0, Lp/E;->f:Lp/l0;

    .line 34
    .line 35
    iget-object v0, v0, Lp/l0;->F:Lp/u0;

    .line 36
    .line 37
    iget-object v1, v0, Lp/u0;->a:Lp/m0;

    .line 38
    .line 39
    invoke-interface {v1}, Lp/m0;->e()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const/4 v2, 0x1

    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    iget-object v0, v0, Lp/u0;->b:Ln/c0;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    invoke-interface {v0}, Ln/c0;->e()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move v0, v1

    .line 57
    :goto_0
    if-eqz v0, :cond_2

    .line 58
    .line 59
    :cond_1
    move v1, v2

    .line 60
    :cond_2
    xor-int/lit8 v0, v1, 0x1

    .line 61
    .line 62
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    return-object v0

    .line 67
    :pswitch_1
    iget-object v0, p0, Lp/E;->f:Lp/l0;

    .line 68
    .line 69
    iget-object v0, v0, Lp/l0;->w:LO1/b;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    sget-object v1, Lp/r;->a:Lp/r;

    .line 74
    .line 75
    invoke-interface {v0, v1}, LO1/q;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    :cond_3
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 79
    .line 80
    return-object v0

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
