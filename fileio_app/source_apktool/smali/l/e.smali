.class public final Ll/e;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:Lm/h0;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lkotlin/jvm/functions/Function1;

.field public final synthetic h:Ll/m;

.field public final synthetic i:LQ/s;

.field public final synthetic j:LO/o;


# direct methods
.method public constructor <init>(Lm/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ll/m;LQ/s;LO/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll/e;->e:Lm/h0;

    .line 2
    .line 3
    iput-object p2, p0, Ll/e;->f:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Ll/e;->g:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iput-object p4, p0, Ll/e;->h:Ll/m;

    .line 8
    .line 9
    iput-object p5, p0, Ll/e;->i:LQ/s;

    .line 10
    .line 11
    iput-object p6, p0, Ll/e;->j:LO/o;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, LG/p;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v7}, LG/p;->B()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v7}, LG/p;->P()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_1
    :goto_0
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object p2, LG/l;->a:LG/W;

    .line 32
    .line 33
    iget-object v0, p0, Ll/e;->g:Lkotlin/jvm/functions/Function1;

    .line 34
    .line 35
    iget-object v4, p0, Ll/e;->h:Ll/m;

    .line 36
    .line 37
    if-ne p1, p2, :cond_2

    .line 38
    .line 39
    invoke-interface {v0, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ll/t;

    .line 44
    .line 45
    invoke-virtual {v7, p1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    check-cast p1, Ll/t;

    .line 49
    .line 50
    iget-object v8, p0, Ll/e;->e:Lm/h0;

    .line 51
    .line 52
    invoke-virtual {v8}, Lm/h0;->f()Lm/b0;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v1}, Lm/b0;->c()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget-object v3, p0, Ll/e;->f:Ljava/lang/Object;

    .line 61
    .line 62
    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    invoke-virtual {v7, v1}, LG/p;->g(Z)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    if-nez v1, :cond_3

    .line 75
    .line 76
    if-ne v2, p2, :cond_5

    .line 77
    .line 78
    :cond_3
    invoke-virtual {v8}, Lm/h0;->f()Lm/b0;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v1}, Lm/b0;->c()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_4

    .line 91
    .line 92
    sget-object v0, Ll/E;->b:Ll/E;

    .line 93
    .line 94
    :goto_1
    move-object v2, v0

    .line 95
    goto :goto_2

    .line 96
    :cond_4
    invoke-interface {v0, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Ll/t;

    .line 101
    .line 102
    iget-object v0, v0, Ll/t;->b:Ll/E;

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :goto_2
    invoke-virtual {v7, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    move-object v9, v2

    .line 109
    check-cast v9, Ll/E;

    .line 110
    .line 111
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iget-object v1, v8, Lm/h0;->d:LG/j0;

    .line 116
    .line 117
    if-ne v0, p2, :cond_6

    .line 118
    .line 119
    new-instance v0, Ll/j;

    .line 120
    .line 121
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-static {v3, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    invoke-direct {v0, v2}, Ll/j;-><init>(Z)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v7, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_6
    check-cast v0, Ll/j;

    .line 136
    .line 137
    iget-object v10, p1, Ll/t;->a:Ll/D;

    .line 138
    .line 139
    invoke-virtual {v7, p1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    if-nez v2, :cond_7

    .line 148
    .line 149
    if-ne v5, p2, :cond_8

    .line 150
    .line 151
    :cond_7
    new-instance v5, LA/j0;

    .line 152
    .line 153
    const/4 v2, 0x1

    .line 154
    invoke-direct {v5, v2, p1}, LA/j0;-><init>(ILjava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v7, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    :cond_8
    check-cast v5, Lkotlin/jvm/functions/Function3;

    .line 161
    .line 162
    invoke-static {v5}, Landroidx/compose/ui/layout/a;->a(Lkotlin/jvm/functions/Function3;)LS/q;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-static {v3, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    iget-object v2, v0, Ll/j;->a:LG/j0;

    .line 175
    .line 176
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v2, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    invoke-interface {p1, v0}, LS/q;->i(LS/q;)LS/q;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-virtual {v7, v3}, LG/p;->h(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    if-nez v0, :cond_9

    .line 196
    .line 197
    if-ne v1, p2, :cond_a

    .line 198
    .line 199
    :cond_9
    new-instance v1, LQ/a;

    .line 200
    .line 201
    const/4 v0, 0x1

    .line 202
    invoke-direct {v1, v0, v3}, LQ/a;-><init>(ILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v7, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    :cond_a
    move-object v11, v1

    .line 209
    check-cast v11, Lkotlin/jvm/functions/Function1;

    .line 210
    .line 211
    invoke-virtual {v7, v9}, LG/p;->f(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    if-nez v0, :cond_b

    .line 220
    .line 221
    if-ne v1, p2, :cond_c

    .line 222
    .line 223
    :cond_b
    new-instance v1, LD/z;

    .line 224
    .line 225
    const/16 p2, 0x8

    .line 226
    .line 227
    invoke-direct {v1, p2, v9}, LD/z;-><init>(ILjava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v7, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    :cond_c
    move-object p2, v1

    .line 234
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 235
    .line 236
    new-instance v0, Ll/d;

    .line 237
    .line 238
    iget-object v2, p0, Ll/e;->i:LQ/s;

    .line 239
    .line 240
    iget-object v5, p0, Ll/e;->j:LO/o;

    .line 241
    .line 242
    const/4 v6, 0x0

    .line 243
    move-object v1, v0

    .line 244
    invoke-direct/range {v1 .. v6}, Ll/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 245
    .line 246
    .line 247
    const v1, -0x24ba65ea

    .line 248
    .line 249
    .line 250
    invoke-static {v1, v0, v7}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    const/high16 v12, 0xc00000

    .line 255
    .line 256
    move-object v0, v8

    .line 257
    move-object v1, v11

    .line 258
    move-object v2, p1

    .line 259
    move-object v3, v10

    .line 260
    move-object v4, v9

    .line 261
    move-object v5, p2

    .line 262
    move v8, v12

    .line 263
    invoke-static/range {v0 .. v8}, Landroidx/compose/animation/a;->a(Lm/h0;Lkotlin/jvm/functions/Function1;LS/q;Ll/D;Ll/E;Lkotlin/jvm/functions/Function2;LO/o;LG/p;I)V

    .line 264
    .line 265
    .line 266
    :goto_3
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 267
    .line 268
    return-object p1
.end method
