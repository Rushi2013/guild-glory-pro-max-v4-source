.class public final LO0/m;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:LO0/E;

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:LO0/F;

.field public final synthetic h:LO/o;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public constructor <init>(LO0/E;Lkotlin/jvm/functions/Function0;LO0/F;LO/o;II)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/m;->e:LO0/E;

    .line 2
    .line 3
    iput-object p2, p0, LO0/m;->f:Lkotlin/jvm/functions/Function0;

    .line 4
    .line 5
    iput-object p3, p0, LO0/m;->g:LO0/F;

    .line 6
    .line 7
    iput-object p4, p0, LO0/m;->h:LO/o;

    .line 8
    .line 9
    iput p5, p0, LO0/m;->i:I

    .line 10
    .line 11
    iput p6, p0, LO0/m;->j:I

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
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, LG/p;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LO0/m;->i:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, LG/d;->T(I)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    iget-object v3, p0, LO0/m;->h:LO/o;

    .line 18
    .line 19
    iget-object v1, p0, LO0/m;->f:Lkotlin/jvm/functions/Function0;

    .line 20
    .line 21
    iget v6, p0, LO0/m;->j:I

    .line 22
    .line 23
    iget-object v0, p0, LO0/m;->e:LO0/E;

    .line 24
    .line 25
    iget-object v2, p0, LO0/m;->g:LO0/F;

    .line 26
    .line 27
    invoke-static/range {v0 .. v6}, LO0/o;->a(LO0/E;Lkotlin/jvm/functions/Function0;LO0/F;LO/o;LG/p;II)V

    .line 28
    .line 29
    .line 30
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 31
    .line 32
    return-object p1
.end method
