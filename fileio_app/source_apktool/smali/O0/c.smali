.class public final LO0/c;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, LO0/c;->e:I

    iput-object p1, p0, LO0/c;->f:Ljava/lang/Object;

    iput-object p2, p0, LO0/c;->g:Ljava/lang/Object;

    iput-object p3, p0, LO0/c;->h:Ljava/lang/Object;

    iput-object p4, p0, LO0/c;->i:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, LO0/c;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO0/c;->f:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lw/Q;

    .line 9
    .line 10
    invoke-virtual {v0}, Lw/Q;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    sget-object v0, LX/i;->i:LX/i;

    .line 17
    .line 18
    iget-object v1, p0, LO0/c;->g:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, LX/p;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, LX/p;->a(Lkotlin/jvm/functions/Function1;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, LO0/c;->h:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, LF0/m;

    .line 28
    .line 29
    const/4 v1, 0x7

    .line 30
    iget v0, v0, LF0/m;->d:I

    .line 31
    .line 32
    invoke-static {v0, v1}, LF0/p;->a(II)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    const/16 v1, 0x8

    .line 39
    .line 40
    invoke-static {v0, v1}, LF0/p;->a(II)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    iget-object v0, p0, LO0/c;->i:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Ly/f;

    .line 49
    .line 50
    invoke-virtual {v0}, Ly/f;->i()LP1/q;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 57
    .line 58
    check-cast v0, LP1/v;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, LP1/v;->q(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    :cond_1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 64
    .line 65
    return-object v0

    .line 66
    :pswitch_0
    iget-object v0, p0, LO0/c;->g:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Lm/D;

    .line 69
    .line 70
    iget-object v1, v0, Lm/D;->d:Ljava/lang/Number;

    .line 71
    .line 72
    iget-object v2, p0, LO0/c;->f:Ljava/lang/Object;

    .line 73
    .line 74
    move-object v6, v2

    .line 75
    check-cast v6, Ljava/lang/Number;

    .line 76
    .line 77
    invoke-virtual {v6, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    iget-object v2, p0, LO0/c;->h:Ljava/lang/Object;

    .line 82
    .line 83
    move-object v7, v2

    .line 84
    check-cast v7, Ljava/lang/Number;

    .line 85
    .line 86
    if-eqz v1, :cond_2

    .line 87
    .line 88
    iget-object v1, v0, Lm/D;->e:Ljava/lang/Number;

    .line 89
    .line 90
    invoke-virtual {v7, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_3

    .line 95
    .line 96
    :cond_2
    iput-object v6, v0, Lm/D;->d:Ljava/lang/Number;

    .line 97
    .line 98
    iput-object v7, v0, Lm/D;->e:Ljava/lang/Number;

    .line 99
    .line 100
    iget-object v1, p0, LO0/c;->i:Ljava/lang/Object;

    .line 101
    .line 102
    move-object v4, v1

    .line 103
    check-cast v4, Lm/C;

    .line 104
    .line 105
    new-instance v1, Lm/Y;

    .line 106
    .line 107
    iget-object v5, v0, Lm/D;->f:Ly/s;

    .line 108
    .line 109
    const/4 v8, 0x0

    .line 110
    move-object v3, v1

    .line 111
    invoke-direct/range {v3 .. v8}, Lm/Y;-><init>(Lm/i;Ly/s;Ljava/lang/Object;Ljava/lang/Object;Lm/o;)V

    .line 112
    .line 113
    .line 114
    iput-object v1, v0, Lm/D;->h:Lm/Y;

    .line 115
    .line 116
    iget-object v1, v0, Lm/D;->l:Lm/G;

    .line 117
    .line 118
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 119
    .line 120
    iget-object v1, v1, Lm/G;->b:LG/j0;

    .line 121
    .line 122
    invoke-virtual {v1, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    const/4 v1, 0x0

    .line 126
    iput-boolean v1, v0, Lm/D;->i:Z

    .line 127
    .line 128
    const/4 v1, 0x1

    .line 129
    iput-boolean v1, v0, Lm/D;->j:Z

    .line 130
    .line 131
    :cond_3
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 132
    .line 133
    return-object v0

    .line 134
    :pswitch_1
    iget-object v0, p0, LO0/c;->f:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v0, LO0/y;

    .line 137
    .line 138
    iget-object v1, p0, LO0/c;->g:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 141
    .line 142
    iget-object v2, p0, LO0/c;->h:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v2, LO0/w;

    .line 145
    .line 146
    iget-object v3, p0, LO0/c;->i:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v3, LL0/k;

    .line 149
    .line 150
    invoke-virtual {v0, v1, v2, v3}, LO0/y;->e(Lkotlin/jvm/functions/Function0;LO0/w;LL0/k;)V

    .line 151
    .line 152
    .line 153
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 154
    .line 155
    return-object v0

    .line 156
    nop

    .line 157
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
