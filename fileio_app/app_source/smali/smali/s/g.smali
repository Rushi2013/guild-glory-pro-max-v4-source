.class public final Ls/g;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:Ls/h;

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:I


# direct methods
.method public constructor <init>(Ls/h;ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls/g;->e:Ls/h;

    .line 2
    .line 3
    iput p2, p0, Ls/g;->f:I

    .line 4
    .line 5
    iput-object p3, p0, Ls/g;->g:Ljava/lang/Object;

    .line 6
    .line 7
    iput p4, p0, Ls/g;->h:I

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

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
    iget p2, p0, Ls/g;->h:I

    .line 9
    .line 10
    or-int/lit8 p2, p2, 0x1

    .line 11
    .line 12
    invoke-static {p2}, LG/d;->T(I)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iget v0, p0, Ls/g;->f:I

    .line 17
    .line 18
    iget-object v1, p0, Ls/g;->g:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v2, p0, Ls/g;->e:Ls/h;

    .line 21
    .line 22
    invoke-virtual {v2, v0, v1, p1, p2}, Ls/h;->a(ILjava/lang/Object;LG/p;I)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 26
    .line 27
    return-object p1
.end method
