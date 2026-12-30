.class public final Lo1/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lo1/Q;->d:I

    iput-object p2, p0, Lo1/Q;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    sget-object v3, LG/l;->a:LG/W;

    .line 7
    .line 8
    iget-object v4, v0, Lo1/Q;->e:Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v5, 0x2

    .line 11
    iget v6, v0, Lo1/Q;->d:I

    .line 12
    .line 13
    packed-switch v6, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    move-object/from16 v15, p1

    .line 17
    .line 18
    check-cast v15, LG/p;

    .line 19
    .line 20
    move-object/from16 v6, p2

    .line 21
    .line 22
    check-cast v6, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    and-int/lit8 v6, v6, 0x3

    .line 29
    .line 30
    if-ne v6, v5, :cond_1

    .line 31
    .line 32
    invoke-virtual {v15}, LG/p;->B()Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-nez v5, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v15}, LG/p;->P()V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    :goto_0
    const v5, 0x26500d17

    .line 44
    .line 45
    .line 46
    invoke-virtual {v15, v5}, LG/p;->U(I)V

    .line 47
    .line 48
    .line 49
    check-cast v4, Lq1/f;

    .line 50
    .line 51
    invoke-virtual {v15, v4}, LG/p;->h(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    invoke-virtual {v15}, LG/p;->K()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    if-nez v5, :cond_2

    .line 60
    .line 61
    if-ne v6, v3, :cond_3

    .line 62
    .line 63
    :cond_2
    new-instance v6, Lo1/e;

    .line 64
    .line 65
    const/4 v3, 0x4

    .line 66
    invoke-direct {v6, v4, v3}, Lo1/e;-><init>(Lq1/f;I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v15, v6}, LG/p;->e0(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :cond_3
    move-object v7, v6

    .line 73
    check-cast v7, Lkotlin/jvm/functions/Function0;

    .line 74
    .line 75
    invoke-virtual {v15, v2}, LG/p;->p(Z)V

    .line 76
    .line 77
    .line 78
    sget-object v2, Lo1/c;->a:LO/o;

    .line 79
    .line 80
    const/4 v12, 0x0

    .line 81
    const/high16 v16, 0x30000000

    .line 82
    .line 83
    const/4 v8, 0x0

    .line 84
    const/4 v9, 0x0

    .line 85
    const/4 v10, 0x0

    .line 86
    const/4 v11, 0x0

    .line 87
    const/4 v13, 0x0

    .line 88
    const/4 v14, 0x0

    .line 89
    invoke-static/range {v7 .. v16}, LD/k0;->d(Lkotlin/jvm/functions/Function0;LS/q;ZLZ/O;LD/t;LD/k0;Lr/H;Lq/i;LG/p;I)V

    .line 90
    .line 91
    .line 92
    :goto_1
    return-object v1

    .line 93
    :pswitch_0
    move-object/from16 v6, p1

    .line 94
    .line 95
    check-cast v6, LG/p;

    .line 96
    .line 97
    move-object/from16 v7, p2

    .line 98
    .line 99
    check-cast v7, Ljava/lang/Number;

    .line 100
    .line 101
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    and-int/lit8 v7, v7, 0x3

    .line 106
    .line 107
    if-ne v7, v5, :cond_5

    .line 108
    .line 109
    invoke-virtual {v6}, LG/p;->B()Z

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    if-nez v7, :cond_4

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_4
    invoke-virtual {v6}, LG/p;->P()V

    .line 117
    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_5
    :goto_2
    check-cast v4, LG/c0;

    .line 121
    .line 122
    invoke-interface {v4}, LG/S0;->getValue()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    check-cast v7, Ljava/lang/Number;

    .line 127
    .line 128
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    const v8, 0x264b592c

    .line 133
    .line 134
    .line 135
    invoke-virtual {v6, v8}, LG/p;->U(I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v6}, LG/p;->K()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    if-ne v8, v3, :cond_6

    .line 143
    .line 144
    new-instance v8, Lo1/f;

    .line 145
    .line 146
    invoke-direct {v8, v4, v5}, Lo1/f;-><init>(LG/c0;I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v6, v8}, LG/p;->e0(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_6
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 153
    .line 154
    invoke-virtual {v6, v2}, LG/p;->p(Z)V

    .line 155
    .line 156
    .line 157
    const/16 v2, 0x30

    .line 158
    .line 159
    invoke-static {v7, v8, v6, v2}, LY/d;->p(ILkotlin/jvm/functions/Function1;LG/p;I)V

    .line 160
    .line 161
    .line 162
    :goto_3
    return-object v1

    .line 163
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
