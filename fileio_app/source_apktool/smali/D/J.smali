.class public final LD/J;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LD/K;


# direct methods
.method public synthetic constructor <init>(LD/K;I)V
    .locals 0

    .line 1
    iput p2, p0, LD/J;->e:I

    iput-object p1, p0, LD/J;->f:LD/K;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LD/J;->f:LD/K;

    .line 2
    .line 3
    iget v1, p0, LD/J;->e:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-object v1, LD/l0;->b:LG/z;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, LD/j0;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    iget-object v1, v0, LD/K;->w:LC/y;

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lq0/m;->x0(Lq0/l;)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget-object v1, v0, LD/K;->w:LC/y;

    .line 27
    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    new-instance v6, LA/Z;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-direct {v6, v1, v0}, LA/Z;-><init>(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    new-instance v7, LD/J;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-direct {v7, v0, v1}, LD/J;-><init>(LD/K;I)V

    .line 40
    .line 41
    .line 42
    sget-object v1, LC/w;->a:Lm/m0;

    .line 43
    .line 44
    sget-boolean v1, LC/C;->a:Z

    .line 45
    .line 46
    iget-object v3, v0, LD/K;->s:Lq/i;

    .line 47
    .line 48
    iget-boolean v4, v0, LD/K;->t:Z

    .line 49
    .line 50
    iget v5, v0, LD/K;->u:F

    .line 51
    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    new-instance v1, LC/d;

    .line 55
    .line 56
    move-object v2, v1

    .line 57
    invoke-direct/range {v2 .. v7}, LC/d;-><init>(Lq/i;ZFLA/Z;LD/J;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    new-instance v1, LC/b;

    .line 62
    .line 63
    move-object v2, v1

    .line 64
    invoke-direct/range {v2 .. v7}, LC/y;-><init>(Lq/i;ZFLA/Z;LD/J;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    invoke-virtual {v0, v1}, Lq0/m;->w0(Lq0/l;)V

    .line 68
    .line 69
    .line 70
    iput-object v1, v0, LD/K;->w:LC/y;

    .line 71
    .line 72
    :cond_2
    :goto_1
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 73
    .line 74
    return-object v0

    .line 75
    :pswitch_0
    sget-object v1, LD/l0;->b:LG/z;

    .line 76
    .line 77
    invoke-static {v0, v1}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, LD/j0;

    .line 82
    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    iget-object v0, v0, LD/j0;->b:LC/h;

    .line 86
    .line 87
    if-nez v0, :cond_4

    .line 88
    .line 89
    :cond_3
    sget-object v0, LD/k0;->a:LC/h;

    .line 90
    .line 91
    :cond_4
    return-object v0

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
