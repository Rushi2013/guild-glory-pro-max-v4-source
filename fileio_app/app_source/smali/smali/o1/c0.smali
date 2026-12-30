.class public final Lo1/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(ILkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lo1/c0;->d:I

    .line 5
    .line 6
    iput-object p2, p0, Lo1/c0;->e:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, LG/p;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x3

    .line 10
    and-int/2addr p2, v0

    .line 11
    const/4 v1, 0x2

    .line 12
    if-ne p2, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, LG/p;->B()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p1}, LG/p;->P()V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_4

    .line 25
    .line 26
    :cond_1
    :goto_0
    sget-object p2, Lr0/n;->k:Lr0/n;

    .line 27
    .line 28
    new-instance v1, Lr/X;

    .line 29
    .line 30
    invoke-direct {v1, v0}, LD1/j;-><init>(I)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/FillElement;

    .line 34
    .line 35
    invoke-static {v0, p2, v1}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    const/16 v0, 0x9

    .line 40
    .line 41
    int-to-float v0, v0

    .line 42
    const/4 v1, 0x0

    .line 43
    const/4 v7, 0x1

    .line 44
    invoke-static {p2, v1, v0, v7}, Landroidx/compose/foundation/layout/b;->k(LS/q;FFI)LS/q;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    sget-object v0, LS/b;->n:LS/h;

    .line 49
    .line 50
    sget-object v1, Lr/j;->a:Lr/b;

    .line 51
    .line 52
    const/16 v2, 0x30

    .line 53
    .line 54
    invoke-static {v1, v0, p1, v2}, Lr/L;->a(Lr/f;LS/h;LG/p;I)Lr/M;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget v1, p1, LG/p;->P:I

    .line 59
    .line 60
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    sget-object v3, Lq0/j;->c:Lq0/i;

    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    sget-object v3, Lq0/i;->b:Lq0/n;

    .line 74
    .line 75
    invoke-virtual {p1}, LG/p;->Y()V

    .line 76
    .line 77
    .line 78
    iget-boolean v4, p1, LG/p;->O:Z

    .line 79
    .line 80
    if-eqz v4, :cond_2

    .line 81
    .line 82
    invoke-virtual {p1, v3}, LG/p;->l(Lq0/n;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-virtual {p1}, LG/p;->h0()V

    .line 87
    .line 88
    .line 89
    :goto_1
    sget-object v3, Lq0/i;->e:Lq0/h;

    .line 90
    .line 91
    invoke-static {p1, v0, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 92
    .line 93
    .line 94
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 95
    .line 96
    invoke-static {p1, v2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 97
    .line 98
    .line 99
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 100
    .line 101
    iget-boolean v2, p1, LG/p;->O:Z

    .line 102
    .line 103
    if-nez v2, :cond_3

    .line 104
    .line 105
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_4

    .line 118
    .line 119
    :cond_3
    invoke-static {v1, p1, v1, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 120
    .line 121
    .line 122
    :cond_4
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 123
    .line 124
    invoke-static {p1, p2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 125
    .line 126
    .line 127
    invoke-static {}, LF1/a;->J()Lf0/e;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    const/4 p2, 0x0

    .line 132
    iget v8, p0, Lo1/c0;->d:I

    .line 133
    .line 134
    if-nez v8, :cond_5

    .line 135
    .line 136
    move v6, v7

    .line 137
    goto :goto_2

    .line 138
    :cond_5
    move v6, p2

    .line 139
    :goto_2
    const/high16 v9, 0x3f800000    # 1.0f

    .line 140
    .line 141
    invoke-static {v9}, Lr/N;->a(F)LS/q;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    const v0, -0x42e5a7e5

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1, v0}, LG/p;->U(I)V

    .line 149
    .line 150
    .line 151
    iget-object v10, p0, Lo1/c0;->e:Lkotlin/jvm/functions/Function1;

    .line 152
    .line 153
    invoke-virtual {p1, v10}, LG/p;->f(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    sget-object v11, LG/l;->a:LG/W;

    .line 162
    .line 163
    if-nez v0, :cond_6

    .line 164
    .line 165
    if-ne v1, v11, :cond_7

    .line 166
    .line 167
    :cond_6
    new-instance v1, Lo1/b0;

    .line 168
    .line 169
    const/4 v0, 0x0

    .line 170
    invoke-direct {v1, v0, v10}, Lo1/b0;-><init>(ILkotlin/jvm/functions/Function1;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    :cond_7
    move-object v5, v1

    .line 177
    check-cast v5, Lkotlin/jvm/functions/Function0;

    .line 178
    .line 179
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 180
    .line 181
    .line 182
    const/4 v0, 0x6

    .line 183
    const-string v4, "Dashboard"

    .line 184
    .line 185
    move-object v1, p1

    .line 186
    invoke-static/range {v0 .. v6}, LY/d;->k(ILG/p;LS/q;Lf0/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Z)V

    .line 187
    .line 188
    .line 189
    invoke-static {}, LF1/a;->M()Lf0/e;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    if-ne v8, v7, :cond_8

    .line 194
    .line 195
    move v6, v7

    .line 196
    goto :goto_3

    .line 197
    :cond_8
    move v6, p2

    .line 198
    :goto_3
    invoke-static {v9}, Lr/N;->a(F)LS/q;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    const v0, -0x42e58805

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1, v0}, LG/p;->U(I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1, v10}, LG/p;->f(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    if-nez v0, :cond_9

    .line 217
    .line 218
    if-ne v1, v11, :cond_a

    .line 219
    .line 220
    :cond_9
    new-instance v1, Lo1/b0;

    .line 221
    .line 222
    const/4 v0, 0x1

    .line 223
    invoke-direct {v1, v0, v10}, Lo1/b0;-><init>(ILkotlin/jvm/functions/Function1;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p1, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    :cond_a
    move-object v5, v1

    .line 230
    check-cast v5, Lkotlin/jvm/functions/Function0;

    .line 231
    .line 232
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 233
    .line 234
    .line 235
    const/4 v0, 0x6

    .line 236
    const-string v4, "Accounts"

    .line 237
    .line 238
    move-object v1, p1

    .line 239
    invoke-static/range {v0 .. v6}, LY/d;->k(ILG/p;LS/q;Lf0/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Z)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p1, v7}, LG/p;->p(Z)V

    .line 243
    .line 244
    .line 245
    :goto_4
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 246
    .line 247
    return-object p1
.end method
