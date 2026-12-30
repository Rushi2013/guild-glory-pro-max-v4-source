.class public final Lo1/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic d:LG/c0;

.field public final synthetic e:Ln/o0;

.field public final synthetic f:Lq1/i;

.field public final synthetic g:Lkotlin/jvm/functions/Function0;

.field public final synthetic h:Lkotlin/jvm/functions/Function0;

.field public final synthetic i:Ls/u;

.field public final synthetic j:Lq1/f;

.field public final synthetic k:Lkotlin/jvm/functions/Function0;

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:LG/c0;

.field public final synthetic n:LG/c0;

.field public final synthetic o:LG/c0;


# direct methods
.method public constructor <init>(LG/c0;LG/c0;LG/c0;LG/c0;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln/o0;Lq1/f;Lq1/i;Ls/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/W;->d:LG/c0;

    .line 5
    .line 6
    iput-object p9, p0, Lo1/W;->e:Ln/o0;

    .line 7
    .line 8
    iput-object p11, p0, Lo1/W;->f:Lq1/i;

    .line 9
    .line 10
    iput-object p6, p0, Lo1/W;->g:Lkotlin/jvm/functions/Function0;

    .line 11
    .line 12
    iput-object p7, p0, Lo1/W;->h:Lkotlin/jvm/functions/Function0;

    .line 13
    .line 14
    iput-object p12, p0, Lo1/W;->i:Ls/u;

    .line 15
    .line 16
    iput-object p10, p0, Lo1/W;->j:Lq1/f;

    .line 17
    .line 18
    iput-object p8, p0, Lo1/W;->k:Lkotlin/jvm/functions/Function0;

    .line 19
    .line 20
    iput-object p5, p0, Lo1/W;->l:Landroid/content/Context;

    .line 21
    .line 22
    iput-object p2, p0, Lo1/W;->m:LG/c0;

    .line 23
    .line 24
    iput-object p3, p0, Lo1/W;->n:LG/c0;

    .line 25
    .line 26
    iput-object p4, p0, Lo1/W;->o:LG/c0;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lr/H;

    .line 6
    .line 7
    move-object/from16 v9, p2

    .line 8
    .line 9
    check-cast v9, LG/p;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "inset"

    .line 20
    .line 21
    invoke-static {v1, v3}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v3, v2, 0x6

    .line 25
    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    invoke-virtual {v9, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v2, v3

    .line 38
    :cond_1
    and-int/lit8 v2, v2, 0x13

    .line 39
    .line 40
    const/16 v3, 0x12

    .line 41
    .line 42
    if-ne v2, v3, :cond_3

    .line 43
    .line 44
    invoke-virtual {v9}, LG/p;->B()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-virtual {v9}, LG/p;->P()V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_2

    .line 55
    .line 56
    :cond_3
    :goto_1
    iget-object v14, v0, Lo1/W;->d:LG/c0;

    .line 57
    .line 58
    invoke-interface {v14}, LG/S0;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Ljava/lang/Number;

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    sget-object v3, Landroidx/compose/foundation/layout/b;->b:Landroidx/compose/foundation/layout/FillElement;

    .line 69
    .line 70
    invoke-static {v3, v1}, Landroidx/compose/foundation/layout/b;->h(LS/q;Lr/H;)LS/q;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    const v1, 0x264b6f31

    .line 79
    .line 80
    .line 81
    invoke-virtual {v9, v1}, LG/p;->U(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v9}, LG/p;->K()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    sget-object v4, LG/l;->a:LG/W;

    .line 89
    .line 90
    if-ne v1, v4, :cond_4

    .line 91
    .line 92
    new-instance v1, Lo1/S;

    .line 93
    .line 94
    const/4 v4, 0x0

    .line 95
    invoke-direct {v1, v4}, Lo1/S;-><init>(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v9, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_4
    move-object v4, v1

    .line 102
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 103
    .line 104
    const/4 v1, 0x0

    .line 105
    invoke-virtual {v9, v1}, LG/p;->p(Z)V

    .line 106
    .line 107
    .line 108
    new-instance v1, Lo1/V;

    .line 109
    .line 110
    iget-object v5, v0, Lo1/W;->j:Lq1/f;

    .line 111
    .line 112
    iget-object v13, v0, Lo1/W;->o:LG/c0;

    .line 113
    .line 114
    iget-object v6, v0, Lo1/W;->e:Ln/o0;

    .line 115
    .line 116
    iget-object v7, v0, Lo1/W;->f:Lq1/i;

    .line 117
    .line 118
    iget-object v8, v0, Lo1/W;->g:Lkotlin/jvm/functions/Function0;

    .line 119
    .line 120
    iget-object v15, v0, Lo1/W;->h:Lkotlin/jvm/functions/Function0;

    .line 121
    .line 122
    iget-object v12, v0, Lo1/W;->i:Ls/u;

    .line 123
    .line 124
    iget-object v11, v0, Lo1/W;->k:Lkotlin/jvm/functions/Function0;

    .line 125
    .line 126
    iget-object v10, v0, Lo1/W;->l:Landroid/content/Context;

    .line 127
    .line 128
    move-object/from16 v16, v11

    .line 129
    .line 130
    iget-object v11, v0, Lo1/W;->m:LG/c0;

    .line 131
    .line 132
    move-object/from16 v17, v12

    .line 133
    .line 134
    iget-object v12, v0, Lo1/W;->n:LG/c0;

    .line 135
    .line 136
    move-object/from16 v18, v10

    .line 137
    .line 138
    move-object v10, v1

    .line 139
    move-object/from16 v19, v16

    .line 140
    .line 141
    move-object/from16 v22, v17

    .line 142
    .line 143
    move-object/from16 v17, v15

    .line 144
    .line 145
    move-object/from16 v15, v18

    .line 146
    .line 147
    move-object/from16 v16, v8

    .line 148
    .line 149
    move-object/from16 v18, v19

    .line 150
    .line 151
    move-object/from16 v19, v6

    .line 152
    .line 153
    move-object/from16 v20, v5

    .line 154
    .line 155
    move-object/from16 v21, v7

    .line 156
    .line 157
    invoke-direct/range {v10 .. v22}, Lo1/V;-><init>(LG/c0;LG/c0;LG/c0;LG/c0;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln/o0;Lq1/f;Lq1/i;Ls/u;)V

    .line 158
    .line 159
    .line 160
    const v5, 0xeab932a

    .line 161
    .line 162
    .line 163
    invoke-static {v5, v1, v9}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    const/4 v5, 0x0

    .line 168
    const v10, 0x186180

    .line 169
    .line 170
    .line 171
    const-string v6, "dashboard_accounts_tabs"

    .line 172
    .line 173
    const/4 v7, 0x0

    .line 174
    invoke-static/range {v2 .. v10}, LY/d;->h(Ljava/lang/Integer;LS/q;Lkotlin/jvm/functions/Function1;LS/d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LO/o;LG/p;I)V

    .line 175
    .line 176
    .line 177
    :goto_2
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 178
    .line 179
    return-object v1
.end method
