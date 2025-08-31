// ==========================================
// القسم: تعريف البرنامج Program
// ==========================================
parser grammar HTMLParser;

options { tokenVocab=HTMLLexer; }

program
    : (statement+)? EOF
    ;

// ==========================================
// القسم: جميع أنواع الجمل في البرنامج
// ==========================================
statement
     : declaration                                       #DeclarationStat
        | htmlProgram                                    #HtmlProgramStat
        | cssProgram                                     #CssProgramStat
        | variableDeclaration                            #VariableDeclarationStat
        | importModelDeclaration                         #ImportModelDeclarationStat
        | exportModelDeclaration                         #ExportModelDeclarationStat
        | functionDeclaration                            #FunctionDeclarationStat
        | classDeclaration                               #ClassDeclarationStat
        | interfaceDeclaration                           #InterfaceDeclarationStat
        | objectCreation                                 #ObjectCreationStat
        | enumDeclaration                                #EnumDeclarationStat
        | consolDeclaration                              #ConsolDeclarationStat
        | expressionStatement                            #ExpressionStatementStat
        | returnStatement                                #ReturnStatementStat
        | throwStatement                                 #ThrowStatementStat
        | objectClass                                    #ObjectClassStat
        | objectInterface                                #ObjectInterfaceStat
        | callFunctios                                   #CallFunctiosStat
        | assignment                                     #AssignmentStat
        | emitStatement                                  #EmitStatementStat
        | thisStatement                                  #ThisStatementStat
        | ifStatement                                    #IfStatementStat
        ;

// ==========================================
// القسم: تعريفات Angular
// ==========================================
declaration
   : serviceDeclaration      #ServiceDeclarationStat
   | componentDeclaration    #ComponentDeclarationStat
   ;


componentDeclaration
   : DECORATOR COMPONENT LPAREN LBRACE componentBody* RBRACE RPAREN   #componentDeclarationLabel
   ;

componentBody
   : SELECTOR COLON STRING_CONTENT COMMA?   #selectorLabel
   | TEMPLATE COLON BACKTICK htmlProgram BACKTICK COMMA?   #templateLabel
   | TEMPLATE_URL COLON STRING_CONTENT COMMA?   #templateUrlLabel
   | STYLE_URLS COLON arrayLiteral COMMA?   #styleUrlsLabel
   | STYLES COLON LBRACKET BACKTICK (cssProgram)* BACKTICK RBRACKET COMMA?   #stylesLabel
   | IMPORTS COLON LBRACKET (IDENTIFIER COMMA?)* RBRACKET COMMA?   #importsLabel
   | STANDALONE COLON (TRUE | FALSE) COMMA?   #standaloneLabel
   ;
serviceDeclaration
   : DECORATOR INJECTABLE LPAREN LBRACE PROVIDED_IN COLON STRING_CONTENT RBRACE RPAREN   #serviceDeclarationLabel
   ;

// ==========================================
// القسم: HTML
// ==========================================
htmlProgram
   : HTML_OPEN_TAG (htmlElement)* HTML_CLOSE_TAG   #htmlProgramFull
   | htmlElement  #htmlProgramElement
   ;


htmlElement
   : OPEN_TAG HTML_ELEMENT (attribute | ngDirective)* SLASH? CLOUSE_TAG   #htmlElementSelfClosing
   | OPEN_TAG HTML_ELEMENT (attribute | ngDirective)* CLOUSE_TAG (htmlElement | htmlContent)* TAG_OPEN_SLASH HTML_ELEMENT CLOUSE_TAG   #htmlElementWithChildren
   ;

htmlContent
   : INTERPOLATION ((DASH | COLON) INTERPOLATION)*   #htmlContentInterpolation
   | STRING_CONTENT   #htmlContentString
   | IDENTIFIER   #htmlContentIdentifier
   | IDENTIFIER COLON   #htmlContentIdentifierColon
   ;

attribute
   : (IDENTIFIER | CLASS) ASSIGN STRING_CONTENT   #attributeString
   | IDENTIFIER ASSIGN QUOTE .*? QUOTE   #attributeQuoted
   | LBRACKET IDENTIFIER RBRACKET ASSIGN STRING_CONTENT   #attributePropertyBinding
   | LPAREN IDENTIFIER RPAREN ASSIGN STRING_CONTENT    #attributeEventBinding
   | LBRACKET LPAREN IDENTIFIER RPAREN RBRACKET ASSIGN STRING_CONTENT   #attributeTwoWayBinding
   | IDENTIFIER COLON   #attributeColon
   ;

// ==========================================
// القسم: CSS
// ==========================================
cssProgram
   : STYLE_OPEN_TAG (cssRule)* STYLE_CLOSE_TAG   #cssProgramFull
   | cssRule+   #cssProgramRulesOnly
   ;


cssRule
   : selector HTML_ELEMENT? LBRACE (cssProperty)* RBRACE    #cssRuleStandard
   | selector COLON IDENTIFIER LBRACE (cssProperty)* RBRACE   #cssRulePseudo
   ;


cssProperty
   : CSS_PROPERTY COLON (VALUE* (callFunctios)? |VALUE | CSS_PROPERTY VALUE? | VALUE LPAREN VALUE RPAREN | CSS_PROPERTY VALUE?) SEMICOLON?   #cssPropertyLabel
   ;

selector
   : simpleSelector (COMMA simpleSelector)*   #selectorCssLabel
   ;

simpleSelector
   : DOT (IDENTIFIER | HTML_ELEMENT | LOG | AS)   #simpleSelectorClass
   | HASH IDENTIFIER   #simpleSelectorId
   | IDENTIFIER   #simpleSelectorIdentifier
   | HTML_ELEMENT   #simpleSelectorElement
   | LOG   #simpleSelectorLog
   | AS   #simpleSelectorAs
   ;


// ==========================================
// القسم: الاستيراد والتصدير
// ==========================================
 importModelDeclaration
    : IMPORT LBRACE (IDENTIFIER | COMPONENT | INJECTABLE) (COMMA(IDENTIFIER | COMPONENT | INJECTABLE))? RBRACE FROM STRING_CONTENT SEMICOLON #importModelLabel
    ;

exportModelDeclaration
   : EXPORT (CLASS | FUNCTION | CONST | INTERFACE | ENUM) IDENTIFIER (COLON IDENTIFIER )? (ASSIGN expression)? SEMICOLON   #exportModelSimpleLabel
   | EXPORT classDeclaration   #exportModelClassLabel
   ;

// ==========================================
// القسم: التعاريف العامة
// ==========================================
variableDeclaration
   : (LET | PUBLIC | PRIVATE | PROTECTED | CONST)? IDENTIFIER COLON? type? (ASSIGN? expression)? (SEMICOLON | COMMA)?    #variableDeclarationBasic
   | IDENTIFIER ASSIGN arrayLiteral SEMICOLON   #variableDeclarationArray
   | IDENTIFIER COLON (SDOLAR LBRACE THIS DOT IDENTIFIER RBRACE)   #variableDeclarationSDoLar
   | decorator   #variableDeclarationDecorator
   ;
decorator
   : DECORATOR IDENTIFIER LPAREN RPAREN IDENTIFIER ASSIGN NEW IDENTIFIER OPEN_TAG type CLOUSE_TAG LPAREN RPAREN SEMICOLON   #decoratorFull
   ;

typeAssertion
   : LPAREN (IDENTIFIER AS type | OPEN_TAG type CLOUSE_TAG IDENTIFIER) RPAREN DOT IDENTIFIER    #typeAssertionLabel
   ;
// ==========================================
// القسم: التعداد (Enum)
// ==========================================
enumDeclaration
   : ENUM IDENTIFIER LBRACE enumeratorList RBRACE   #enumDeclarationLabel
   ;
enumeratorList
   : IDENTIFIER (COMMA IDENTIFIER)*   #enumeratorListLabel
   ;

enumValue
   : IDENTIFIER DOT IDENTIFIER   #enumValueLabel
   ;
// ==========================================
// القسم: الكلاسات
// ==========================================
classDeclaration
   : CLASS IDENTIFIER (EXTENDS IDENTIFIER)? (IMPLEMENTS IDENTIFIER (COMMA IDENTIFIER)*)? LBRACE classBody* RBRACE   #classDeclarationLabel
   ;

classBody
   : variableDeclaration   #classBodyVariable
   | functionDeclaration   #classBodyFunction
   | constructorDeclaration   #classBodyConstructor
   ;



objectClass
   : LET IDENTIFIER ASSIGN NEW IDENTIFIER LPAREN (expression (COMMA expression)*)? RPAREN SEMICOLON   #objectClassLabel
   ;

// ==========================================
// القسم: الواجهات
// ==========================================
interfaceDeclaration
   : INTERFACE IDENTIFIER block   #interfaceDeclarationLabel
   ;

objectInterface
   : LET IDENTIFIER COLON IDENTIFIER ASSIGN LBRACE objectInterfaceBody RBRACE SEMICOLON   #objectInterfaceLabel
   ;

objectInterfaceBody
   : IDENTIFIER COLON (VALUE | TRUE | FALSE) (COMMA IDENTIFIER COLON (VALUE | TRUE | FALSE))*   #objectInterfaceBodyLabel
   ;
// ==========================================
// القسم: الدوال
// ==========================================

functionDeclaration
   : FUNCTION IDENTIFIER LPAREN parameterList? RPAREN (COLON type)? block   #functionDeclarationLabel
   | IDENTIFIER (DOT IDENTIFIER)? ASSIGN? FUNCTION? LPAREN parameterList? RPAREN ARROW? (type)? (ARROW expression | block)? SEMICOLON?   #functionDeclarationArrowOrAssign
   | IDENTIFIER LPAREN parameterList? RPAREN (block | DOT expression)   #functionCallOrBlock
   ;

parameterList
   : (expression) (COMMA expression)*   #parameterListExpression
   ;

callFunctios
   : IDENTIFIER (DOT IDENTIFIER)? LPAREN (expression (ARROW expression)? (COMMA expression)*)? RPAREN SEMICOLON?   #callFunctionLabel
   | IDENTIFIER LPAREN BACKTICK (expression (COMMA expression)*)? BACKTICK RPAREN SEMICOLON   #callFunctionBacktick
   ;
constructorDeclaration
   : CONSTRUCTOR LPAREN parameterList? RPAREN block   #constructorDeclarationLabel
   ;

// ==========================================
// القسم: الكونسول والرجوع والرمي
// ==========================================
consolDeclaration
   : CONSOL DOT (LOG | expression) LPAREN expression (COMMA expression)* RPAREN SEMICOLON?   #consolDeclarationLabel
   ;

returnStatement
   : RETURN expression? SEMICOLON   #returnStatementLabel
   ;

throwStatement
   : THROW NEW IDENTIFIER LPAREN STRING_CONTENT RPAREN SEMICOLON   #throwStatementLabel
   ;
// ==========================================
// القسم: التعابير والكتل
// ==========================================

expressionStatement
   : expression SEMICOLON   #expressionStatementLabel
   ;

expression
   : IDENTIFIER   #expressionIdentifier
   | VALUE   #expressionValue
   | STRING_CONTENT   #expressionString
   | TRUE   #expressionTrue
   | FALSE   #expressionFalse
   | NULL   #expressionNull
   | callFunctios   #expressionCallFunction
   | variableDeclaration   #expressionVariableDeclaration
   | arrayLiteral   #expressionArrayLiteral
   | tupleLiteral   #expressionTupleLiteral
   | enumValue   #expressionEnumValue
   | typeAssertion   #expressionTypeAssertion
   | thisStatement   #expressionThis
   | objectLiteral   #expressionObjectLiteral
   | expression DOT IDENTIFIER (AS type)?   #expressionDotIdentifier
   | expression LBRACKET expression RBRACKET   #expressionBracket
   | expression OR expression   #expressionOr
   | constructorDeclaration   #expressionConstructor
   | consolDeclaration   #expressionConsole
   | NOT expression   #expressionNot
   ;

block
   : LBRACE statement* RBRACE   #blockLabel
   ;

// ==========================================
// القسم: this و emit
// ==========================================
thisStatement
   : THIS (DOT expression)+ (ASSIGN (expression) SEMICOLON)?   #thisStatementLabel
   ;

emitStatement
   : THIS DOT IDENTIFIER DOT EMIT LPAREN objectLiteral RPAREN SEMICOLON?   #emitStatementLabel
   ;

objectLiteral
   : LBRACE objectProperty (COMMA objectProperty)* RBRACE SEMICOLON?   #objectLiteralLabel
   ;

objectProperty
   : IDENTIFIER COLON (STRING_CONTENT | VALUE | thisStatement | IDENTIFIER | arrayLiteral )   #objectPropertyLabel
   ;

// ==========================================
// القسم: المصفوفات والـ Tuples
// ==========================================

arrayLiteral
   : LBRACKET (VALUE (COMMA VALUE)*)? RBRACKET   #arrayLiteralValueLabel
   | LBRACKET (STRING_CONTENT (COMMA STRING_CONTENT)*)? RBRACKET   #arrayLiteralStringLabel
   | LBRACKET (objectLiteral | spreadElement | expression) (COMMA (objectLiteral | spreadElement | expression) COMMA?)*  RBRACKET  #arrayLiteralComplexLabel
   ;

tupleLiteral
   : LBRACKET VALUE (COMMA VALUE)* RBRACKET   #tupleLiteralLabel
   ;

// ==========================================
// القسم: if/for في HTML
// ==========================================
ngDirective
   : NG_FOR ASSIGN STRING_CONTENT   #ngForDirectiveLabel
   | NG_IF ASSIGN STRING_CONTENT   #ngIfDirectiveLabel
   ;

// ==========================================
// القسم: الأنواع Type
// ==========================================
type
   : NUMBER   #numberTypeLabel
   | NUMBER LBRACKET RBRACKET   #numberArrayTypeLabel
   | STRING   #stringTypeLabel
   | BOOLEAN   #booleanTypeLabel
   | ARRAY OPEN_TAG type CLOUSE_TAG   #arrayGenericTypeLabel
   | LBRACKET type (COMMA type)* RBRACKET   #tupleTypeLabel
   | ENUM   #enumTypeLabel
   | ANY (LBRACKET RBRACKET)?   #anyTypeLabel
   | VOID   #voidTypeLabel
   | IDENTIFIER   #identifierTypeLabel
   ;


// ==========================================
// القسم: الإسناد Assignment
// ==========================================
assignment
   : IDENTIFIER* ASSIGN expression SEMICOLON   #assignmentExpressionLabel
   | IDENTIFIER* ASSIGN any_type*   #assignmentAnyTypeLabel
   ;


any_type
   : VALUE   #anyValueLabel
   | COLOR_CODE   #anyColorCodeLabel
   | IDENTIFIER   #anyIdentifierLabel
   | NUMBER   #anyNumberLabel
   | STRING   #anyStringLabel
   | ANY   #anyAnyLabel
   | LBRACKET product (COMMA product*)* RBRACKET   #anyArrayProductLabel
   ;

product
   : LBRACE IDENTIFIER* COLON NUMBER* COMMA IDENTIFIER* COLON STRING COMMA IDENTIFIER* COLON STRING RBRACE   #productObjectLabel
   ;


objectCreation
   : (LET | CONST) IDENTIFIER ASSIGN NEW IDENTIFIER LPAREN (expression (COMMA expression)*)? RPAREN SEMICOLON   #objectCreationLabel
   ;

spreadElement
   : ELLIPSIS IDENTIFIER   #spreadElementLabel
   ;

ifStatement
    : IF LPAREN (expression)* RPAREN (LBRACE (statement | returnStatement)* RBRACE)? (ELSE LBRACE statement RBRACE)?   #ifStatementLabel
    ;


