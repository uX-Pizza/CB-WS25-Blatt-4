grammar 02_grammatik;

start     : expr+ EOF ;

expr
    : literal
    | printExpr
    | strExpr
    | listExpr
    | callExpr
    | ifExpr
    | doExpr
    | defExpr
    | defnExpr
    | letExpr
    | headExpr
    | tailExpr
    | nthExpr
    | ID
    ;

literal   : NUM | STRING | TRUE | FALSE ;
printExpr : '(' PRINT literal ')' ;
strExpr   : '(' STR (literal|ID)+ ')' ;
listExpr  : '(' LIST expr+ ')' ;
callExpr  : '(' operator expr+ ')' | '(' ID expr* ')' ;
operator  : ARITHM | COMP ;
ifExpr    : '(' IF (TRUE|FALSE|('(' COP expr+ ')')) expr (expr)? ')' ;
doExpr    : '(' DO expr+ ')' ;
defExpr   : '(' DEF ID expr ')' ;
defnExpr  : '(' DEFN ID params expr ')' ;
params    : '(' ID* ')' ;
letExpr   : '(' LET '(' (ID expr)+ ')' expr ')' ;
headExpr  : '(' HEAD listExpr ')' ;
tailExpr  : '(' TAIL listExpr ')' ;
nthExpr   : '(' NTH listExpr (NUM|ID)')' ;


NUM       : [0-9]+ ;
STRING    : '"' (~["\\] | '\\' .)* '"' ;
ID        : [a-zA-Z][a-zA-Z0-9_]* ;

ARITHM    : '+' | '-' | '*' | '/' ;
COMP      : '=' | '<' | '>' ;

TRUE      : 'true' ;
FALSE     : 'false' ;

PRINT     : 'print' ;
STR       : 'str' ;
LIST      : 'list' ;
IF        : 'if' ;
DO        : 'do' ;
DEF       : 'def' ;
DEFN      : 'defn' ;
LET       : 'let' ;
HEAD      : 'head' ;
TAIL      : 'tail' ;
NTH       : 'nth' ;

CMNT      : ';;' ~[\n]* -> skip ;
WS        : [ \t\r\n]+ -> skip ;