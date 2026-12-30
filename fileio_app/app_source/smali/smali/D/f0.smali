.class public final LD/f0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LD/f0;->e:I

    iput-object p3, p0, LD/f0;->g:Ljava/lang/Object;

    iput p1, p0, LD/f0;->f:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(ILjava/util/Collection;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LD/f0;->e:I

    .line 2
    iput p1, p0, LD/f0;->f:I

    iput-object p2, p0, LD/f0;->g:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, LD/f0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lt/y;

    .line 7
    .line 8
    iget-object v0, p0, LD/f0;->g:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ls/u;

    .line 11
    .line 12
    iget-object v0, v0, Ls/u;->a:Ls/a;

    .line 13
    .line 14
    invoke-static {}, LQ/t;->c()LQ/i;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, LQ/i;->f()Lkotlin/jvm/functions/Function1;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v2, 0x0

    .line 26
    :goto_0
    invoke-static {v1}, LQ/t;->d(LQ/i;)LQ/i;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-static {v1, v3, v2}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    :goto_1
    iget v2, v0, Ls/a;->a:I

    .line 35
    .line 36
    if-ge v1, v2, :cond_2

    .line 37
    .line 38
    iget v2, p0, LD/f0;->f:I

    .line 39
    .line 40
    add-int v5, v2, v1

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    sget-wide v6, Lt/B;->a:J

    .line 46
    .line 47
    iget-object v2, p1, Lt/y;->b:Lt/A;

    .line 48
    .line 49
    iget-object v4, v2, Lt/A;->c:LF0/n;

    .line 50
    .line 51
    if-nez v4, :cond_1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_1
    iget-object v9, p1, Lt/y;->a:Ljava/util/ArrayList;

    .line 55
    .line 56
    new-instance v10, Lt/J;

    .line 57
    .line 58
    iget-object v8, v2, Lt/A;->b:Lt/K;

    .line 59
    .line 60
    move-object v3, v10

    .line 61
    invoke-direct/range {v3 .. v8}, Lt/J;-><init>(LF0/n;IJLt/K;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 71
    .line 72
    return-object p1

    .line 73
    :pswitch_0
    check-cast p1, LX/t;

    .line 74
    .line 75
    iget v0, p0, LD/f0;->f:I

    .line 76
    .line 77
    invoke-static {p1, v0}, LX/d;->C(LX/t;I)Ljava/lang/Boolean;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object v0, p0, LD/f0;->g:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v0, LD1/t;

    .line 84
    .line 85
    iput-object p1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 86
    .line 87
    if-eqz p1, :cond_3

    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    goto :goto_3

    .line 94
    :cond_3
    const/4 p1, 0x0

    .line 95
    :goto_3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    return-object p1

    .line 100
    :pswitch_1
    check-cast p1, Ljava/util/List;

    .line 101
    .line 102
    iget v0, p0, LD/f0;->f:I

    .line 103
    .line 104
    iget-object v1, p0, LD/f0;->g:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v1, Ljava/util/Collection;

    .line 107
    .line 108
    invoke-interface {p1, v0, v1}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1

    .line 117
    :pswitch_2
    check-cast p1, Lo0/L;

    .line 118
    .line 119
    iget v0, p0, LD/f0;->f:I

    .line 120
    .line 121
    neg-int v0, v0

    .line 122
    iget-object v1, p0, LD/f0;->g:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v1, Lo0/M;

    .line 125
    .line 126
    const/4 v2, 0x0

    .line 127
    invoke-static {p1, v1, v2, v0}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 128
    .line 129
    .line 130
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 131
    .line 132
    return-object p1

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
