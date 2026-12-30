.class public final Lo1/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic d:Lq1/i;


# direct methods
.method public constructor <init>(Lq1/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/i0;->d:Lq1/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    move-object/from16 v13, p2

    .line 6
    .line 7
    check-cast v13, LG/p;

    .line 8
    .line 9
    move-object/from16 v1, p3

    .line 10
    .line 11
    check-cast v1, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const-string v2, "inner"

    .line 18
    .line 19
    invoke-static {v0, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v2, v1, 0x6

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {v13, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    const/4 v2, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v2, 0x2

    .line 35
    :goto_0
    or-int/2addr v1, v2

    .line 36
    :cond_1
    move/from16 v26, v1

    .line 37
    .line 38
    and-int/lit8 v1, v26, 0x13

    .line 39
    .line 40
    const/16 v2, 0x12

    .line 41
    .line 42
    if-ne v1, v2, :cond_3

    .line 43
    .line 44
    invoke-virtual {v13}, LG/p;->B()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-virtual {v13}, LG/p;->P()V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_4

    .line 55
    .line 56
    :cond_3
    :goto_1
    sget-object v1, LS/b;->i:LS/i;

    .line 57
    .line 58
    const/4 v8, 0x0

    .line 59
    invoke-static {v1, v8}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget v2, v13, LG/p;->P:I

    .line 64
    .line 65
    invoke-virtual {v13}, LG/p;->m()LG/n0;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    sget-object v4, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/FillElement;

    .line 70
    .line 71
    invoke-static {v13, v4}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    sget-object v5, Lq0/j;->c:Lq0/i;

    .line 76
    .line 77
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    sget-object v5, Lq0/i;->b:Lq0/n;

    .line 81
    .line 82
    invoke-virtual {v13}, LG/p;->Y()V

    .line 83
    .line 84
    .line 85
    iget-boolean v6, v13, LG/p;->O:Z

    .line 86
    .line 87
    if-eqz v6, :cond_4

    .line 88
    .line 89
    invoke-virtual {v13, v5}, LG/p;->l(Lq0/n;)V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    invoke-virtual {v13}, LG/p;->h0()V

    .line 94
    .line 95
    .line 96
    :goto_2
    sget-object v5, Lq0/i;->e:Lq0/h;

    .line 97
    .line 98
    invoke-static {v13, v1, v5}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 99
    .line 100
    .line 101
    sget-object v1, Lq0/i;->d:Lq0/h;

    .line 102
    .line 103
    invoke-static {v13, v3, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 104
    .line 105
    .line 106
    sget-object v1, Lq0/i;->f:Lq0/h;

    .line 107
    .line 108
    iget-boolean v3, v13, LG/p;->O:Z

    .line 109
    .line 110
    if-nez v3, :cond_5

    .line 111
    .line 112
    invoke-virtual {v13}, LG/p;->K()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-static {v3, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-nez v3, :cond_6

    .line 125
    .line 126
    :cond_5
    invoke-static {v2, v13, v2, v1}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 127
    .line 128
    .line 129
    :cond_6
    sget-object v1, Lq0/i;->c:Lq0/h;

    .line 130
    .line 131
    invoke-static {v13, v4, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 132
    .line 133
    .line 134
    const v1, 0x1c25d96

    .line 135
    .line 136
    .line 137
    invoke-virtual {v13, v1}, LG/p;->U(I)V

    .line 138
    .line 139
    .line 140
    move-object/from16 v5, p0

    .line 141
    .line 142
    iget-object v1, v5, Lo1/i0;->d:Lq1/i;

    .line 143
    .line 144
    iget-object v1, v1, Lq1/i;->q:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-nez v1, :cond_7

    .line 151
    .line 152
    sget-wide v3, Lq1/h;->q:J

    .line 153
    .line 154
    const/16 v1, 0xf

    .line 155
    .line 156
    invoke-static {v1}, LF1/a;->O(I)J

    .line 157
    .line 158
    .line 159
    move-result-wide v27

    .line 160
    sget-object v22, LE0/l;->g:LE0/l;

    .line 161
    .line 162
    new-instance v6, LK0/g;

    .line 163
    .line 164
    const/4 v1, 0x6

    .line 165
    invoke-direct {v6, v1}, LK0/g;-><init>(I)V

    .line 166
    .line 167
    .line 168
    const/16 v24, 0x0

    .line 169
    .line 170
    const v25, 0x1fdd2

    .line 171
    .line 172
    .line 173
    const-string v1, "Enter guild ID"

    .line 174
    .line 175
    const/4 v2, 0x0

    .line 176
    const/4 v7, 0x0

    .line 177
    const/4 v9, 0x0

    .line 178
    const-wide/16 v10, 0x0

    .line 179
    .line 180
    const/4 v12, 0x0

    .line 181
    const-wide/16 v14, 0x0

    .line 182
    .line 183
    const/16 v16, 0x0

    .line 184
    .line 185
    const/16 v17, 0x0

    .line 186
    .line 187
    const/16 v18, 0x0

    .line 188
    .line 189
    const/16 v19, 0x0

    .line 190
    .line 191
    const/16 v20, 0x0

    .line 192
    .line 193
    const/16 v21, 0x0

    .line 194
    .line 195
    const v23, 0x30d86

    .line 196
    .line 197
    .line 198
    move-object/from16 v29, v6

    .line 199
    .line 200
    move-wide/from16 v5, v27

    .line 201
    .line 202
    move-object/from16 v8, v22

    .line 203
    .line 204
    move-object/from16 p1, v13

    .line 205
    .line 206
    move-object/from16 v13, v29

    .line 207
    .line 208
    move-object/from16 v22, p1

    .line 209
    .line 210
    invoke-static/range {v1 .. v25}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 211
    .line 212
    .line 213
    move-object/from16 v1, p1

    .line 214
    .line 215
    const/4 v2, 0x0

    .line 216
    goto :goto_3

    .line 217
    :cond_7
    move v2, v8

    .line 218
    move-object v1, v13

    .line 219
    :goto_3
    invoke-virtual {v1, v2}, LG/p;->p(Z)V

    .line 220
    .line 221
    .line 222
    and-int/lit8 v2, v26, 0xe

    .line 223
    .line 224
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-interface {v0, v1, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    const/4 v0, 0x1

    .line 232
    invoke-virtual {v1, v0}, LG/p;->p(Z)V

    .line 233
    .line 234
    .line 235
    :goto_4
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 236
    .line 237
    return-object v0
.end method
