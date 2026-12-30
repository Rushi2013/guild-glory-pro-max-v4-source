.class public final LD/o;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:LS/q;

.field public final synthetic f:Lm/L;

.field public final synthetic g:LG/c0;

.field public final synthetic h:Ln/o0;

.field public final synthetic i:LZ/O;

.field public final synthetic j:J

.field public final synthetic k:F

.field public final synthetic l:F

.field public final synthetic m:LO/o;


# direct methods
.method public constructor <init>(LS/q;Lm/L;LG/c0;Ln/o0;LZ/O;JFFLO/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD/o;->e:LS/q;

    .line 2
    .line 3
    iput-object p2, p0, LD/o;->f:Lm/L;

    .line 4
    .line 5
    iput-object p3, p0, LD/o;->g:LG/c0;

    .line 6
    .line 7
    iput-object p4, p0, LD/o;->h:Ln/o0;

    .line 8
    .line 9
    iput-object p5, p0, LD/o;->i:LZ/O;

    .line 10
    .line 11
    iput-wide p6, p0, LD/o;->j:J

    .line 12
    .line 13
    iput p8, p0, LD/o;->k:F

    .line 14
    .line 15
    iput p9, p0, LD/o;->l:F

    .line 16
    .line 17
    iput-object p10, p0, LD/o;->m:LO/o;

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, LG/p;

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
    invoke-virtual {v10}, LG/p;->B()Z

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
    invoke-virtual {v10}, LG/p;->P()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object v1, p0, LD/o;->f:Lm/L;

    .line 27
    .line 28
    iget-object v9, p0, LD/o;->m:LO/o;

    .line 29
    .line 30
    const/16 v11, 0x180

    .line 31
    .line 32
    iget-object v0, p0, LD/o;->e:LS/q;

    .line 33
    .line 34
    iget-object v2, p0, LD/o;->g:LG/c0;

    .line 35
    .line 36
    iget-object v3, p0, LD/o;->h:Ln/o0;

    .line 37
    .line 38
    iget-object v4, p0, LD/o;->i:LZ/O;

    .line 39
    .line 40
    iget-wide v5, p0, LD/o;->j:J

    .line 41
    .line 42
    iget v7, p0, LD/o;->k:F

    .line 43
    .line 44
    iget v8, p0, LD/o;->l:F

    .line 45
    .line 46
    invoke-static/range {v0 .. v11}, LD/Z;->a(LS/q;Lm/L;LG/c0;Ln/o0;LZ/O;JFFLO/o;LG/p;I)V

    .line 47
    .line 48
    .line 49
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 50
    .line 51
    return-object p1
.end method
