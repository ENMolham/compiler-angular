// Generated from E:/ITE 4 project/compiler2/Desighn_compiler_Angular/src/antlr/HTMLParser.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class HTMLParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		NG_FOR=1, NG_IF=2, INTERPOLATION=3, DOUBLE_CURLY_OPEN=4, DOUBLE_CURLY_CLOSE=5, 
		HTML_ELEMENT=6, CSS_PROPERTY=7, IF=8, ELSE=9, IMPLEMENTS=10, COMPONENT=11, 
		SELECTOR=12, TEMPLATE_URL=13, TEMPLATE=14, STYLE_URLS=15, STYLES=16, STANDALONE=17, 
		INJECTABLE=18, ROOT=19, PLATFORM=20, PROVIDED_IN=21, HTML_OPEN_TAG=22, 
		HTML_CLOSE_TAG=23, STYLE_OPEN_TAG=24, CONSOL=25, LOG=26, STYLE_CLOSE_TAG=27, 
		FUNCTION=28, CLASS=29, NEW=30, NUMBER=31, STRING=32, BOOLEAN=33, ARRAY=34, 
		ENUM=35, ANY=36, VOID=37, LET=38, TRUE=39, FALSE=40, AS=41, RETURN=42, 
		INTERFACE=43, THIS=44, CONSTRUCTOR=45, EXTENDS=46, SUPER=47, PUBLIC=48, 
		PRIVATE=49, PROTECTED=50, CONST=51, EXPORT=52, IMPORT=53, IMPORTS=54, 
		FROM=55, SHOW=56, THROW=57, EMIT=58, NULL=59, DECORATOR=60, OR=61, ELLIPSIS=62, 
		DASH=63, UNDERSCORE=64, COLON=65, SEMICOLON=66, COMMA=67, LBRACKET=68, 
		RBRACKET=69, LBRACE=70, RBRACE=71, LPAREN=72, RPAREN=73, ASSIGN=74, QUOTE=75, 
		BACKTICK=76, SINGLE_QUOTE=77, OPEN_TAG=78, CLOUSE_TAG=79, ARROW=80, DOT=81, 
		PLUS=82, TAG_OPEN_SLASH=83, HASH=84, SDOLAR=85, SLASH=86, NOT=87, FOR_LOOP=88, 
		STRING_CONTENT=89, VALUE=90, NUMBER_WITH_UNIT=91, KEYWORD=92, IDENTIFIER=93, 
		COLOR_CODE=94, WHITESPACE=95, SINGLE_LINE_COMMENT=96, MULTI_LINE_COMMENT=97, 
		COMMENT=98;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_declaration = 2, RULE_componentDeclaration = 3, 
		RULE_componentBody = 4, RULE_serviceDeclaration = 5, RULE_htmlProgram = 6, 
		RULE_htmlElement = 7, RULE_htmlContent = 8, RULE_attribute = 9, RULE_cssProgram = 10, 
		RULE_cssRule = 11, RULE_cssProperty = 12, RULE_selector = 13, RULE_simpleSelector = 14, 
		RULE_importModelDeclaration = 15, RULE_exportModelDeclaration = 16, RULE_variableDeclaration = 17, 
		RULE_decorator = 18, RULE_typeAssertion = 19, RULE_enumDeclaration = 20, 
		RULE_enumeratorList = 21, RULE_enumValue = 22, RULE_classDeclaration = 23, 
		RULE_classBody = 24, RULE_objectClass = 25, RULE_interfaceDeclaration = 26, 
		RULE_objectInterface = 27, RULE_objectInterfaceBody = 28, RULE_functionDeclaration = 29, 
		RULE_parameterList = 30, RULE_callFunctios = 31, RULE_constructorDeclaration = 32, 
		RULE_consolDeclaration = 33, RULE_returnStatement = 34, RULE_throwStatement = 35, 
		RULE_expressionStatement = 36, RULE_expression = 37, RULE_block = 38, 
		RULE_thisStatement = 39, RULE_emitStatement = 40, RULE_objectLiteral = 41, 
		RULE_objectProperty = 42, RULE_arrayLiteral = 43, RULE_tupleLiteral = 44, 
		RULE_ngDirective = 45, RULE_type = 46, RULE_assignment = 47, RULE_any_type = 48, 
		RULE_product = 49, RULE_objectCreation = 50, RULE_spreadElement = 51, 
		RULE_ifStatement = 52;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "declaration", "componentDeclaration", "componentBody", 
			"serviceDeclaration", "htmlProgram", "htmlElement", "htmlContent", "attribute", 
			"cssProgram", "cssRule", "cssProperty", "selector", "simpleSelector", 
			"importModelDeclaration", "exportModelDeclaration", "variableDeclaration", 
			"decorator", "typeAssertion", "enumDeclaration", "enumeratorList", "enumValue", 
			"classDeclaration", "classBody", "objectClass", "interfaceDeclaration", 
			"objectInterface", "objectInterfaceBody", "functionDeclaration", "parameterList", 
			"callFunctios", "constructorDeclaration", "consolDeclaration", "returnStatement", 
			"throwStatement", "expressionStatement", "expression", "block", "thisStatement", 
			"emitStatement", "objectLiteral", "objectProperty", "arrayLiteral", "tupleLiteral", 
			"ngDirective", "type", "assignment", "any_type", "product", "objectCreation", 
			"spreadElement", "ifStatement"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'*ngFor'", "'*ngIf'", null, "'{{'", "'}}'", null, null, "'if'", 
			"'else'", "'implements'", "'Component'", "'selector'", "'templateUrl'", 
			"'template'", "'styleUrls'", "'styles'", "'standalone'", "'Injectable'", 
			"'root'", "'platform'", "'providedIn'", "'<html>'", "'</html>'", "'<style>'", 
			"'console'", "'log'", "'</style>'", "'function'", "'class'", "'new'", 
			"'number'", "'string'", "'boolean'", "'Array'", "'enum'", "'any'", "'void'", 
			null, "'true'", "'false'", "'as'", "'return'", "'interface'", "'this'", 
			"'constructor'", "'extends'", "'super'", "'public'", "'private'", "'protected'", 
			"'const'", "'export'", "'import'", "'imports'", "'from'", "'show'", "'throw'", 
			"'emit'", "'null'", "'@'", "'||'", "'...'", "'-'", "'_'", "':'", "';'", 
			"','", "'['", "']'", "'{'", "'}'", "'('", "')'", "'='", "'\"'", "'`'", 
			"'''", "'<'", "'>'", "'=>'", "'.'", "'+'", "'</'", "'#'", "'$'", "'/'", 
			"'!'", "'for'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "NG_FOR", "NG_IF", "INTERPOLATION", "DOUBLE_CURLY_OPEN", "DOUBLE_CURLY_CLOSE", 
			"HTML_ELEMENT", "CSS_PROPERTY", "IF", "ELSE", "IMPLEMENTS", "COMPONENT", 
			"SELECTOR", "TEMPLATE_URL", "TEMPLATE", "STYLE_URLS", "STYLES", "STANDALONE", 
			"INJECTABLE", "ROOT", "PLATFORM", "PROVIDED_IN", "HTML_OPEN_TAG", "HTML_CLOSE_TAG", 
			"STYLE_OPEN_TAG", "CONSOL", "LOG", "STYLE_CLOSE_TAG", "FUNCTION", "CLASS", 
			"NEW", "NUMBER", "STRING", "BOOLEAN", "ARRAY", "ENUM", "ANY", "VOID", 
			"LET", "TRUE", "FALSE", "AS", "RETURN", "INTERFACE", "THIS", "CONSTRUCTOR", 
			"EXTENDS", "SUPER", "PUBLIC", "PRIVATE", "PROTECTED", "CONST", "EXPORT", 
			"IMPORT", "IMPORTS", "FROM", "SHOW", "THROW", "EMIT", "NULL", "DECORATOR", 
			"OR", "ELLIPSIS", "DASH", "UNDERSCORE", "COLON", "SEMICOLON", "COMMA", 
			"LBRACKET", "RBRACKET", "LBRACE", "RBRACE", "LPAREN", "RPAREN", "ASSIGN", 
			"QUOTE", "BACKTICK", "SINGLE_QUOTE", "OPEN_TAG", "CLOUSE_TAG", "ARROW", 
			"DOT", "PLUS", "TAG_OPEN_SLASH", "HASH", "SDOLAR", "SLASH", "NOT", "FOR_LOOP", 
			"STRING_CONTENT", "VALUE", "NUMBER_WITH_UNIT", "KEYWORD", "IDENTIFIER", 
			"COLOR_CODE", "WHITESPACE", "SINGLE_LINE_COMMENT", "MULTI_LINE_COMMENT", 
			"COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "HTMLParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public HTMLParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(HTMLParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(111);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1891300497671848256L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40445013L) != 0)) {
				{
				setState(107); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(106);
					statement();
					}
					}
					setState(109); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 1891300497671848256L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40445013L) != 0) );
				}
			}

			setState(113);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	 
		public StatementContext() { }
		public void copyFrom(StatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceDeclarationStatContext extends StatementContext {
		public InterfaceDeclarationContext interfaceDeclaration() {
			return getRuleContext(InterfaceDeclarationContext.class,0);
		}
		public InterfaceDeclarationStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterInterfaceDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitInterfaceDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitInterfaceDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationStatContext extends StatementContext {
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public VariableDeclarationStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterVariableDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitVariableDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitVariableDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectClassStatContext extends StatementContext {
		public ObjectClassContext objectClass() {
			return getRuleContext(ObjectClassContext.class,0);
		}
		public ObjectClassStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterObjectClassStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitObjectClassStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitObjectClassStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectInterfaceStatContext extends StatementContext {
		public ObjectInterfaceContext objectInterface() {
			return getRuleContext(ObjectInterfaceContext.class,0);
		}
		public ObjectInterfaceStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterObjectInterfaceStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitObjectInterfaceStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitObjectInterfaceStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationStatContext extends StatementContext {
		public DeclarationContext declaration() {
			return getRuleContext(DeclarationContext.class,0);
		}
		public DeclarationStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclarationStatContext extends StatementContext {
		public ClassDeclarationContext classDeclaration() {
			return getRuleContext(ClassDeclarationContext.class,0);
		}
		public ClassDeclarationStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterClassDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitClassDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitClassDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectCreationStatContext extends StatementContext {
		public ObjectCreationContext objectCreation() {
			return getRuleContext(ObjectCreationContext.class,0);
		}
		public ObjectCreationStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterObjectCreationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitObjectCreationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitObjectCreationStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConsolDeclarationStatContext extends StatementContext {
		public ConsolDeclarationContext consolDeclaration() {
			return getRuleContext(ConsolDeclarationContext.class,0);
		}
		public ConsolDeclarationStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterConsolDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitConsolDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitConsolDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementStatContext extends StatementContext {
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public IfStatementStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterIfStatementStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitIfStatementStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitIfStatementStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CallFunctiosStatContext extends StatementContext {
		public CallFunctiosContext callFunctios() {
			return getRuleContext(CallFunctiosContext.class,0);
		}
		public CallFunctiosStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterCallFunctiosStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitCallFunctiosStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitCallFunctiosStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentStatContext extends StatementContext {
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public AssignmentStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAssignmentStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAssignmentStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAssignmentStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssProgramStatContext extends StatementContext {
		public CssProgramContext cssProgram() {
			return getRuleContext(CssProgramContext.class,0);
		}
		public CssProgramStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterCssProgramStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitCssProgramStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitCssProgramStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EmitStatementStatContext extends StatementContext {
		public EmitStatementContext emitStatement() {
			return getRuleContext(EmitStatementContext.class,0);
		}
		public EmitStatementStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterEmitStatementStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitEmitStatementStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitEmitStatementStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementStatContext extends StatementContext {
		public ExpressionStatementContext expressionStatement() {
			return getRuleContext(ExpressionStatementContext.class,0);
		}
		public ExpressionStatementStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionStatementStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionStatementStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionStatementStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementStatContext extends StatementContext {
		public ReturnStatementContext returnStatement() {
			return getRuleContext(ReturnStatementContext.class,0);
		}
		public ReturnStatementStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterReturnStatementStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitReturnStatementStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitReturnStatementStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EnumDeclarationStatContext extends StatementContext {
		public EnumDeclarationContext enumDeclaration() {
			return getRuleContext(EnumDeclarationContext.class,0);
		}
		public EnumDeclarationStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterEnumDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitEnumDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitEnumDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThrowStatementStatContext extends StatementContext {
		public ThrowStatementContext throwStatement() {
			return getRuleContext(ThrowStatementContext.class,0);
		}
		public ThrowStatementStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterThrowStatementStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitThrowStatementStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitThrowStatementStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclarationStatContext extends StatementContext {
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public FunctionDeclarationStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterFunctionDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitFunctionDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitFunctionDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisStatementStatContext extends StatementContext {
		public ThisStatementContext thisStatement() {
			return getRuleContext(ThisStatementContext.class,0);
		}
		public ThisStatementStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterThisStatementStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitThisStatementStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitThisStatementStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlProgramStatContext extends StatementContext {
		public HtmlProgramContext htmlProgram() {
			return getRuleContext(HtmlProgramContext.class,0);
		}
		public HtmlProgramStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterHtmlProgramStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitHtmlProgramStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitHtmlProgramStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExportModelDeclarationStatContext extends StatementContext {
		public ExportModelDeclarationContext exportModelDeclaration() {
			return getRuleContext(ExportModelDeclarationContext.class,0);
		}
		public ExportModelDeclarationStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExportModelDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExportModelDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExportModelDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportModelDeclarationStatContext extends StatementContext {
		public ImportModelDeclarationContext importModelDeclaration() {
			return getRuleContext(ImportModelDeclarationContext.class,0);
		}
		public ImportModelDeclarationStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterImportModelDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitImportModelDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitImportModelDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(137);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				_localctx = new DeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(115);
				declaration();
				}
				break;
			case 2:
				_localctx = new HtmlProgramStatContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(116);
				htmlProgram();
				}
				break;
			case 3:
				_localctx = new CssProgramStatContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(117);
				cssProgram();
				}
				break;
			case 4:
				_localctx = new VariableDeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(118);
				variableDeclaration();
				}
				break;
			case 5:
				_localctx = new ImportModelDeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(119);
				importModelDeclaration();
				}
				break;
			case 6:
				_localctx = new ExportModelDeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(120);
				exportModelDeclaration();
				}
				break;
			case 7:
				_localctx = new FunctionDeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(121);
				functionDeclaration();
				}
				break;
			case 8:
				_localctx = new ClassDeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(122);
				classDeclaration();
				}
				break;
			case 9:
				_localctx = new InterfaceDeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(123);
				interfaceDeclaration();
				}
				break;
			case 10:
				_localctx = new ObjectCreationStatContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(124);
				objectCreation();
				}
				break;
			case 11:
				_localctx = new EnumDeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(125);
				enumDeclaration();
				}
				break;
			case 12:
				_localctx = new ConsolDeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(126);
				consolDeclaration();
				}
				break;
			case 13:
				_localctx = new ExpressionStatementStatContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(127);
				expressionStatement();
				}
				break;
			case 14:
				_localctx = new ReturnStatementStatContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(128);
				returnStatement();
				}
				break;
			case 15:
				_localctx = new ThrowStatementStatContext(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(129);
				throwStatement();
				}
				break;
			case 16:
				_localctx = new ObjectClassStatContext(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(130);
				objectClass();
				}
				break;
			case 17:
				_localctx = new ObjectInterfaceStatContext(_localctx);
				enterOuterAlt(_localctx, 17);
				{
				setState(131);
				objectInterface();
				}
				break;
			case 18:
				_localctx = new CallFunctiosStatContext(_localctx);
				enterOuterAlt(_localctx, 18);
				{
				setState(132);
				callFunctios();
				}
				break;
			case 19:
				_localctx = new AssignmentStatContext(_localctx);
				enterOuterAlt(_localctx, 19);
				{
				setState(133);
				assignment();
				}
				break;
			case 20:
				_localctx = new EmitStatementStatContext(_localctx);
				enterOuterAlt(_localctx, 20);
				{
				setState(134);
				emitStatement();
				}
				break;
			case 21:
				_localctx = new ThisStatementStatContext(_localctx);
				enterOuterAlt(_localctx, 21);
				{
				setState(135);
				thisStatement();
				}
				break;
			case 22:
				_localctx = new IfStatementStatContext(_localctx);
				enterOuterAlt(_localctx, 22);
				{
				setState(136);
				ifStatement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
	 
		public DeclarationContext() { }
		public void copyFrom(DeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ServiceDeclarationStatContext extends DeclarationContext {
		public ServiceDeclarationContext serviceDeclaration() {
			return getRuleContext(ServiceDeclarationContext.class,0);
		}
		public ServiceDeclarationStatContext(DeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterServiceDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitServiceDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitServiceDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComponentDeclarationStatContext extends DeclarationContext {
		public ComponentDeclarationContext componentDeclaration() {
			return getRuleContext(ComponentDeclarationContext.class,0);
		}
		public ComponentDeclarationStatContext(DeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterComponentDeclarationStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitComponentDeclarationStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitComponentDeclarationStat(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_declaration);
		try {
			setState(141);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				_localctx = new ServiceDeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(139);
				serviceDeclaration();
				}
				break;
			case 2:
				_localctx = new ComponentDeclarationStatContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(140);
				componentDeclaration();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentDeclarationContext extends ParserRuleContext {
		public ComponentDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentDeclaration; }
	 
		public ComponentDeclarationContext() { }
		public void copyFrom(ComponentDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComponentDeclarationLabelContext extends ComponentDeclarationContext {
		public TerminalNode DECORATOR() { return getToken(HTMLParser.DECORATOR, 0); }
		public TerminalNode COMPONENT() { return getToken(HTMLParser.COMPONENT, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public List<ComponentBodyContext> componentBody() {
			return getRuleContexts(ComponentBodyContext.class);
		}
		public ComponentBodyContext componentBody(int i) {
			return getRuleContext(ComponentBodyContext.class,i);
		}
		public ComponentDeclarationLabelContext(ComponentDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterComponentDeclarationLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitComponentDeclarationLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitComponentDeclarationLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentDeclarationContext componentDeclaration() throws RecognitionException {
		ComponentDeclarationContext _localctx = new ComponentDeclarationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_componentDeclaration);
		int _la;
		try {
			_localctx = new ComponentDeclarationLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(143);
			match(DECORATOR);
			setState(144);
			match(COMPONENT);
			setState(145);
			match(LPAREN);
			setState(146);
			match(LBRACE);
			setState(150);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 18014398509740032L) != 0)) {
				{
				{
				setState(147);
				componentBody();
				}
				}
				setState(152);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(153);
			match(RBRACE);
			setState(154);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentBodyContext extends ParserRuleContext {
		public ComponentBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentBody; }
	 
		public ComponentBodyContext() { }
		public void copyFrom(ComponentBodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplateUrlLabelContext extends ComponentBodyContext {
		public TerminalNode TEMPLATE_URL() { return getToken(HTMLParser.TEMPLATE_URL, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public TerminalNode COMMA() { return getToken(HTMLParser.COMMA, 0); }
		public TemplateUrlLabelContext(ComponentBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterTemplateUrlLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitTemplateUrlLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitTemplateUrlLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StandaloneLabelContext extends ComponentBodyContext {
		public TerminalNode STANDALONE() { return getToken(HTMLParser.STANDALONE, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode TRUE() { return getToken(HTMLParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(HTMLParser.FALSE, 0); }
		public TerminalNode COMMA() { return getToken(HTMLParser.COMMA, 0); }
		public StandaloneLabelContext(ComponentBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterStandaloneLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitStandaloneLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitStandaloneLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StylesLabelContext extends ComponentBodyContext {
		public TerminalNode STYLES() { return getToken(HTMLParser.STYLES, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public List<TerminalNode> BACKTICK() { return getTokens(HTMLParser.BACKTICK); }
		public TerminalNode BACKTICK(int i) {
			return getToken(HTMLParser.BACKTICK, i);
		}
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public List<CssProgramContext> cssProgram() {
			return getRuleContexts(CssProgramContext.class);
		}
		public CssProgramContext cssProgram(int i) {
			return getRuleContext(CssProgramContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(HTMLParser.COMMA, 0); }
		public StylesLabelContext(ComponentBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterStylesLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitStylesLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitStylesLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StyleUrlsLabelContext extends ComponentBodyContext {
		public TerminalNode STYLE_URLS() { return getToken(HTMLParser.STYLE_URLS, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(HTMLParser.COMMA, 0); }
		public StyleUrlsLabelContext(ComponentBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterStyleUrlsLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitStyleUrlsLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitStyleUrlsLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SelectorLabelContext extends ComponentBodyContext {
		public TerminalNode SELECTOR() { return getToken(HTMLParser.SELECTOR, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public TerminalNode COMMA() { return getToken(HTMLParser.COMMA, 0); }
		public SelectorLabelContext(ComponentBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterSelectorLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitSelectorLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitSelectorLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplateLabelContext extends ComponentBodyContext {
		public TerminalNode TEMPLATE() { return getToken(HTMLParser.TEMPLATE, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public List<TerminalNode> BACKTICK() { return getTokens(HTMLParser.BACKTICK); }
		public TerminalNode BACKTICK(int i) {
			return getToken(HTMLParser.BACKTICK, i);
		}
		public HtmlProgramContext htmlProgram() {
			return getRuleContext(HtmlProgramContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(HTMLParser.COMMA, 0); }
		public TemplateLabelContext(ComponentBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterTemplateLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitTemplateLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitTemplateLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportsLabelContext extends ComponentBodyContext {
		public TerminalNode IMPORTS() { return getToken(HTMLParser.IMPORTS, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public ImportsLabelContext(ComponentBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterImportsLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitImportsLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitImportsLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentBodyContext componentBody() throws RecognitionException {
		ComponentBodyContext _localctx = new ComponentBodyContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_componentBody);
		int _la;
		try {
			setState(219);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SELECTOR:
				_localctx = new SelectorLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(156);
				match(SELECTOR);
				setState(157);
				match(COLON);
				setState(158);
				match(STRING_CONTENT);
				setState(160);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(159);
					match(COMMA);
					}
				}

				}
				break;
			case TEMPLATE:
				_localctx = new TemplateLabelContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(162);
				match(TEMPLATE);
				setState(163);
				match(COLON);
				setState(164);
				match(BACKTICK);
				setState(165);
				htmlProgram();
				setState(166);
				match(BACKTICK);
				setState(168);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(167);
					match(COMMA);
					}
				}

				}
				break;
			case TEMPLATE_URL:
				_localctx = new TemplateUrlLabelContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(170);
				match(TEMPLATE_URL);
				setState(171);
				match(COLON);
				setState(172);
				match(STRING_CONTENT);
				setState(174);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(173);
					match(COMMA);
					}
				}

				}
				break;
			case STYLE_URLS:
				_localctx = new StyleUrlsLabelContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(176);
				match(STYLE_URLS);
				setState(177);
				match(COLON);
				setState(178);
				arrayLiteral();
				setState(180);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(179);
					match(COMMA);
					}
				}

				}
				break;
			case STYLES:
				_localctx = new StylesLabelContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(182);
				match(STYLES);
				setState(183);
				match(COLON);
				setState(184);
				match(LBRACKET);
				setState(185);
				match(BACKTICK);
				setState(189);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2199107141696L) != 0) || ((((_la - 81)) & ~0x3f) == 0 && ((1L << (_la - 81)) & 4105L) != 0)) {
					{
					{
					setState(186);
					cssProgram();
					}
					}
					setState(191);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(192);
				match(BACKTICK);
				setState(193);
				match(RBRACKET);
				setState(195);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(194);
					match(COMMA);
					}
				}

				}
				break;
			case IMPORTS:
				_localctx = new ImportsLabelContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(197);
				match(IMPORTS);
				setState(198);
				match(COLON);
				setState(199);
				match(LBRACKET);
				setState(206);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==IDENTIFIER) {
					{
					{
					setState(200);
					match(IDENTIFIER);
					setState(202);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==COMMA) {
						{
						setState(201);
						match(COMMA);
						}
					}

					}
					}
					setState(208);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(209);
				match(RBRACKET);
				setState(211);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(210);
					match(COMMA);
					}
				}

				}
				break;
			case STANDALONE:
				_localctx = new StandaloneLabelContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(213);
				match(STANDALONE);
				setState(214);
				match(COLON);
				setState(215);
				_la = _input.LA(1);
				if ( !(_la==TRUE || _la==FALSE) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(217);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(216);
					match(COMMA);
					}
				}

				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServiceDeclarationContext extends ParserRuleContext {
		public ServiceDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_serviceDeclaration; }
	 
		public ServiceDeclarationContext() { }
		public void copyFrom(ServiceDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ServiceDeclarationLabelContext extends ServiceDeclarationContext {
		public TerminalNode DECORATOR() { return getToken(HTMLParser.DECORATOR, 0); }
		public TerminalNode INJECTABLE() { return getToken(HTMLParser.INJECTABLE, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public TerminalNode PROVIDED_IN() { return getToken(HTMLParser.PROVIDED_IN, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public ServiceDeclarationLabelContext(ServiceDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterServiceDeclarationLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitServiceDeclarationLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitServiceDeclarationLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServiceDeclarationContext serviceDeclaration() throws RecognitionException {
		ServiceDeclarationContext _localctx = new ServiceDeclarationContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_serviceDeclaration);
		try {
			_localctx = new ServiceDeclarationLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(221);
			match(DECORATOR);
			setState(222);
			match(INJECTABLE);
			setState(223);
			match(LPAREN);
			setState(224);
			match(LBRACE);
			setState(225);
			match(PROVIDED_IN);
			setState(226);
			match(COLON);
			setState(227);
			match(STRING_CONTENT);
			setState(228);
			match(RBRACE);
			setState(229);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlProgramContext extends ParserRuleContext {
		public HtmlProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlProgram; }
	 
		public HtmlProgramContext() { }
		public void copyFrom(HtmlProgramContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlProgramFullContext extends HtmlProgramContext {
		public TerminalNode HTML_OPEN_TAG() { return getToken(HTMLParser.HTML_OPEN_TAG, 0); }
		public TerminalNode HTML_CLOSE_TAG() { return getToken(HTMLParser.HTML_CLOSE_TAG, 0); }
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public HtmlProgramFullContext(HtmlProgramContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterHtmlProgramFull(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitHtmlProgramFull(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitHtmlProgramFull(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlProgramElementContext extends HtmlProgramContext {
		public HtmlElementContext htmlElement() {
			return getRuleContext(HtmlElementContext.class,0);
		}
		public HtmlProgramElementContext(HtmlProgramContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterHtmlProgramElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitHtmlProgramElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitHtmlProgramElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlProgramContext htmlProgram() throws RecognitionException {
		HtmlProgramContext _localctx = new HtmlProgramContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_htmlProgram);
		int _la;
		try {
			setState(240);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case HTML_OPEN_TAG:
				_localctx = new HtmlProgramFullContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(231);
				match(HTML_OPEN_TAG);
				setState(235);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==OPEN_TAG) {
					{
					{
					setState(232);
					htmlElement();
					}
					}
					setState(237);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(238);
				match(HTML_CLOSE_TAG);
				}
				break;
			case OPEN_TAG:
				_localctx = new HtmlProgramElementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(239);
				htmlElement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlElementContext extends ParserRuleContext {
		public HtmlElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlElement; }
	 
		public HtmlElementContext() { }
		public void copyFrom(HtmlElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlElementWithChildrenContext extends HtmlElementContext {
		public TerminalNode OPEN_TAG() { return getToken(HTMLParser.OPEN_TAG, 0); }
		public List<TerminalNode> HTML_ELEMENT() { return getTokens(HTMLParser.HTML_ELEMENT); }
		public TerminalNode HTML_ELEMENT(int i) {
			return getToken(HTMLParser.HTML_ELEMENT, i);
		}
		public List<TerminalNode> CLOUSE_TAG() { return getTokens(HTMLParser.CLOUSE_TAG); }
		public TerminalNode CLOUSE_TAG(int i) {
			return getToken(HTMLParser.CLOUSE_TAG, i);
		}
		public TerminalNode TAG_OPEN_SLASH() { return getToken(HTMLParser.TAG_OPEN_SLASH, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public List<NgDirectiveContext> ngDirective() {
			return getRuleContexts(NgDirectiveContext.class);
		}
		public NgDirectiveContext ngDirective(int i) {
			return getRuleContext(NgDirectiveContext.class,i);
		}
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public List<HtmlContentContext> htmlContent() {
			return getRuleContexts(HtmlContentContext.class);
		}
		public HtmlContentContext htmlContent(int i) {
			return getRuleContext(HtmlContentContext.class,i);
		}
		public HtmlElementWithChildrenContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterHtmlElementWithChildren(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitHtmlElementWithChildren(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitHtmlElementWithChildren(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlElementSelfClosingContext extends HtmlElementContext {
		public TerminalNode OPEN_TAG() { return getToken(HTMLParser.OPEN_TAG, 0); }
		public TerminalNode HTML_ELEMENT() { return getToken(HTMLParser.HTML_ELEMENT, 0); }
		public TerminalNode CLOUSE_TAG() { return getToken(HTMLParser.CLOUSE_TAG, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public List<NgDirectiveContext> ngDirective() {
			return getRuleContexts(NgDirectiveContext.class);
		}
		public NgDirectiveContext ngDirective(int i) {
			return getRuleContext(NgDirectiveContext.class,i);
		}
		public TerminalNode SLASH() { return getToken(HTMLParser.SLASH, 0); }
		public HtmlElementSelfClosingContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterHtmlElementSelfClosing(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitHtmlElementSelfClosing(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitHtmlElementSelfClosing(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlElementContext htmlElement() throws RecognitionException {
		HtmlElementContext _localctx = new HtmlElementContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_htmlElement);
		int _la;
		try {
			setState(275);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,25,_ctx) ) {
			case 1:
				_localctx = new HtmlElementSelfClosingContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(242);
				match(OPEN_TAG);
				setState(243);
				match(HTML_ELEMENT);
				setState(248);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 536870918L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 33554449L) != 0)) {
					{
					setState(246);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case CLASS:
					case LBRACKET:
					case LPAREN:
					case IDENTIFIER:
						{
						setState(244);
						attribute();
						}
						break;
					case NG_FOR:
					case NG_IF:
						{
						setState(245);
						ngDirective();
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					setState(250);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(252);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SLASH) {
					{
					setState(251);
					match(SLASH);
					}
				}

				setState(254);
				match(CLOUSE_TAG);
				}
				break;
			case 2:
				_localctx = new HtmlElementWithChildrenContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(255);
				match(OPEN_TAG);
				setState(256);
				match(HTML_ELEMENT);
				setState(261);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 536870918L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 33554449L) != 0)) {
					{
					setState(259);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case CLASS:
					case LBRACKET:
					case LPAREN:
					case IDENTIFIER:
						{
						setState(257);
						attribute();
						}
						break;
					case NG_FOR:
					case NG_IF:
						{
						setState(258);
						ngDirective();
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					setState(263);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(264);
				match(CLOUSE_TAG);
				setState(269);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==INTERPOLATION || ((((_la - 78)) & ~0x3f) == 0 && ((1L << (_la - 78)) & 34817L) != 0)) {
					{
					setState(267);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case OPEN_TAG:
						{
						setState(265);
						htmlElement();
						}
						break;
					case INTERPOLATION:
					case STRING_CONTENT:
					case IDENTIFIER:
						{
						setState(266);
						htmlContent();
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					setState(271);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(272);
				match(TAG_OPEN_SLASH);
				setState(273);
				match(HTML_ELEMENT);
				setState(274);
				match(CLOUSE_TAG);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlContentContext extends ParserRuleContext {
		public HtmlContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlContent; }
	 
		public HtmlContentContext() { }
		public void copyFrom(HtmlContentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlContentInterpolationContext extends HtmlContentContext {
		public List<TerminalNode> INTERPOLATION() { return getTokens(HTMLParser.INTERPOLATION); }
		public TerminalNode INTERPOLATION(int i) {
			return getToken(HTMLParser.INTERPOLATION, i);
		}
		public List<TerminalNode> DASH() { return getTokens(HTMLParser.DASH); }
		public TerminalNode DASH(int i) {
			return getToken(HTMLParser.DASH, i);
		}
		public List<TerminalNode> COLON() { return getTokens(HTMLParser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(HTMLParser.COLON, i);
		}
		public HtmlContentInterpolationContext(HtmlContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterHtmlContentInterpolation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitHtmlContentInterpolation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitHtmlContentInterpolation(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlContentIdentifierContext extends HtmlContentContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public HtmlContentIdentifierContext(HtmlContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterHtmlContentIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitHtmlContentIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitHtmlContentIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlContentStringContext extends HtmlContentContext {
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public HtmlContentStringContext(HtmlContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterHtmlContentString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitHtmlContentString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitHtmlContentString(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlContentIdentifierColonContext extends HtmlContentContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public HtmlContentIdentifierColonContext(HtmlContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterHtmlContentIdentifierColon(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitHtmlContentIdentifierColon(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitHtmlContentIdentifierColon(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlContentContext htmlContent() throws RecognitionException {
		HtmlContentContext _localctx = new HtmlContentContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_htmlContent);
		int _la;
		try {
			setState(289);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,27,_ctx) ) {
			case 1:
				_localctx = new HtmlContentInterpolationContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(277);
				match(INTERPOLATION);
				setState(282);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==DASH || _la==COLON) {
					{
					{
					setState(278);
					_la = _input.LA(1);
					if ( !(_la==DASH || _la==COLON) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(279);
					match(INTERPOLATION);
					}
					}
					setState(284);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 2:
				_localctx = new HtmlContentStringContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(285);
				match(STRING_CONTENT);
				}
				break;
			case 3:
				_localctx = new HtmlContentIdentifierContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(286);
				match(IDENTIFIER);
				}
				break;
			case 4:
				_localctx = new HtmlContentIdentifierColonContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(287);
				match(IDENTIFIER);
				setState(288);
				match(COLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttributeContext extends ParserRuleContext {
		public AttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attribute; }
	 
		public AttributeContext() { }
		public void copyFrom(AttributeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AttributePropertyBindingContext extends AttributeContext {
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public AttributePropertyBindingContext(AttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAttributePropertyBinding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAttributePropertyBinding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAttributePropertyBinding(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AttributeTwoWayBindingContext extends AttributeContext {
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public AttributeTwoWayBindingContext(AttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAttributeTwoWayBinding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAttributeTwoWayBinding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAttributeTwoWayBinding(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AttributeColonContext extends AttributeContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public AttributeColonContext(AttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAttributeColon(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAttributeColon(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAttributeColon(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AttributeStringContext extends AttributeContext {
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode CLASS() { return getToken(HTMLParser.CLASS, 0); }
		public AttributeStringContext(AttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAttributeString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAttributeString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAttributeString(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AttributeEventBindingContext extends AttributeContext {
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public AttributeEventBindingContext(AttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAttributeEventBinding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAttributeEventBinding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAttributeEventBinding(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AttributeQuotedContext extends AttributeContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public List<TerminalNode> QUOTE() { return getTokens(HTMLParser.QUOTE); }
		public TerminalNode QUOTE(int i) {
			return getToken(HTMLParser.QUOTE, i);
		}
		public AttributeQuotedContext(AttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAttributeQuoted(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAttributeQuoted(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAttributeQuoted(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeContext attribute() throws RecognitionException {
		AttributeContext _localctx = new AttributeContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_attribute);
		int _la;
		try {
			int _alt;
			setState(323);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
			case 1:
				_localctx = new AttributeStringContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(291);
				_la = _input.LA(1);
				if ( !(_la==CLASS || _la==IDENTIFIER) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(292);
				match(ASSIGN);
				setState(293);
				match(STRING_CONTENT);
				}
				break;
			case 2:
				_localctx = new AttributeQuotedContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(294);
				match(IDENTIFIER);
				setState(295);
				match(ASSIGN);
				setState(296);
				match(QUOTE);
				setState(300);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
				while ( _alt!=1 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1+1 ) {
						{
						{
						setState(297);
						matchWildcard();
						}
						} 
					}
					setState(302);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
				}
				setState(303);
				match(QUOTE);
				}
				break;
			case 3:
				_localctx = new AttributePropertyBindingContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(304);
				match(LBRACKET);
				setState(305);
				match(IDENTIFIER);
				setState(306);
				match(RBRACKET);
				setState(307);
				match(ASSIGN);
				setState(308);
				match(STRING_CONTENT);
				}
				break;
			case 4:
				_localctx = new AttributeEventBindingContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(309);
				match(LPAREN);
				setState(310);
				match(IDENTIFIER);
				setState(311);
				match(RPAREN);
				setState(312);
				match(ASSIGN);
				setState(313);
				match(STRING_CONTENT);
				}
				break;
			case 5:
				_localctx = new AttributeTwoWayBindingContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(314);
				match(LBRACKET);
				setState(315);
				match(LPAREN);
				setState(316);
				match(IDENTIFIER);
				setState(317);
				match(RPAREN);
				setState(318);
				match(RBRACKET);
				setState(319);
				match(ASSIGN);
				setState(320);
				match(STRING_CONTENT);
				}
				break;
			case 6:
				_localctx = new AttributeColonContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(321);
				match(IDENTIFIER);
				setState(322);
				match(COLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssProgramContext extends ParserRuleContext {
		public CssProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssProgram; }
	 
		public CssProgramContext() { }
		public void copyFrom(CssProgramContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssProgramRulesOnlyContext extends CssProgramContext {
		public List<CssRuleContext> cssRule() {
			return getRuleContexts(CssRuleContext.class);
		}
		public CssRuleContext cssRule(int i) {
			return getRuleContext(CssRuleContext.class,i);
		}
		public CssProgramRulesOnlyContext(CssProgramContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterCssProgramRulesOnly(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitCssProgramRulesOnly(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitCssProgramRulesOnly(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssProgramFullContext extends CssProgramContext {
		public TerminalNode STYLE_OPEN_TAG() { return getToken(HTMLParser.STYLE_OPEN_TAG, 0); }
		public TerminalNode STYLE_CLOSE_TAG() { return getToken(HTMLParser.STYLE_CLOSE_TAG, 0); }
		public List<CssRuleContext> cssRule() {
			return getRuleContexts(CssRuleContext.class);
		}
		public CssRuleContext cssRule(int i) {
			return getRuleContext(CssRuleContext.class,i);
		}
		public CssProgramFullContext(CssProgramContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterCssProgramFull(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitCssProgramFull(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitCssProgramFull(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssProgramContext cssProgram() throws RecognitionException {
		CssProgramContext _localctx = new CssProgramContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_cssProgram);
		int _la;
		try {
			int _alt;
			setState(338);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STYLE_OPEN_TAG:
				_localctx = new CssProgramFullContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(325);
				match(STYLE_OPEN_TAG);
				setState(329);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2199090364480L) != 0) || ((((_la - 81)) & ~0x3f) == 0 && ((1L << (_la - 81)) & 4105L) != 0)) {
					{
					{
					setState(326);
					cssRule();
					}
					}
					setState(331);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(332);
				match(STYLE_CLOSE_TAG);
				}
				break;
			case HTML_ELEMENT:
			case LOG:
			case AS:
			case DOT:
			case HASH:
			case IDENTIFIER:
				_localctx = new CssProgramRulesOnlyContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(334); 
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
					case 1:
						{
						{
						setState(333);
						cssRule();
						}
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(336); 
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
				} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssRuleContext extends ParserRuleContext {
		public CssRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssRule; }
	 
		public CssRuleContext() { }
		public void copyFrom(CssRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssRulePseudoContext extends CssRuleContext {
		public SelectorContext selector() {
			return getRuleContext(SelectorContext.class,0);
		}
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public List<CssPropertyContext> cssProperty() {
			return getRuleContexts(CssPropertyContext.class);
		}
		public CssPropertyContext cssProperty(int i) {
			return getRuleContext(CssPropertyContext.class,i);
		}
		public CssRulePseudoContext(CssRuleContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterCssRulePseudo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitCssRulePseudo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitCssRulePseudo(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssRuleStandardContext extends CssRuleContext {
		public SelectorContext selector() {
			return getRuleContext(SelectorContext.class,0);
		}
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public TerminalNode HTML_ELEMENT() { return getToken(HTMLParser.HTML_ELEMENT, 0); }
		public List<CssPropertyContext> cssProperty() {
			return getRuleContexts(CssPropertyContext.class);
		}
		public CssPropertyContext cssProperty(int i) {
			return getRuleContext(CssPropertyContext.class,i);
		}
		public CssRuleStandardContext(CssRuleContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterCssRuleStandard(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitCssRuleStandard(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitCssRuleStandard(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssRuleContext cssRule() throws RecognitionException {
		CssRuleContext _localctx = new CssRuleContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_cssRule);
		int _la;
		try {
			setState(365);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,36,_ctx) ) {
			case 1:
				_localctx = new CssRuleStandardContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(340);
				selector();
				setState(342);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==HTML_ELEMENT) {
					{
					setState(341);
					match(HTML_ELEMENT);
					}
				}

				setState(344);
				match(LBRACE);
				setState(348);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CSS_PROPERTY) {
					{
					{
					setState(345);
					cssProperty();
					}
					}
					setState(350);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(351);
				match(RBRACE);
				}
				break;
			case 2:
				_localctx = new CssRulePseudoContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(353);
				selector();
				setState(354);
				match(COLON);
				setState(355);
				match(IDENTIFIER);
				setState(356);
				match(LBRACE);
				setState(360);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CSS_PROPERTY) {
					{
					{
					setState(357);
					cssProperty();
					}
					}
					setState(362);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(363);
				match(RBRACE);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssPropertyContext extends ParserRuleContext {
		public CssPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssProperty; }
	 
		public CssPropertyContext() { }
		public void copyFrom(CssPropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssPropertyLabelContext extends CssPropertyContext {
		public List<TerminalNode> CSS_PROPERTY() { return getTokens(HTMLParser.CSS_PROPERTY); }
		public TerminalNode CSS_PROPERTY(int i) {
			return getToken(HTMLParser.CSS_PROPERTY, i);
		}
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public List<TerminalNode> VALUE() { return getTokens(HTMLParser.VALUE); }
		public TerminalNode VALUE(int i) {
			return getToken(HTMLParser.VALUE, i);
		}
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public CallFunctiosContext callFunctios() {
			return getRuleContext(CallFunctiosContext.class,0);
		}
		public CssPropertyLabelContext(CssPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterCssPropertyLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitCssPropertyLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitCssPropertyLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssPropertyContext cssProperty() throws RecognitionException {
		CssPropertyContext _localctx = new CssPropertyContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_cssProperty);
		int _la;
		try {
			_localctx = new CssPropertyLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(367);
			match(CSS_PROPERTY);
			setState(368);
			match(COLON);
			setState(391);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,41,_ctx) ) {
			case 1:
				{
				setState(372);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==VALUE) {
					{
					{
					setState(369);
					match(VALUE);
					}
					}
					setState(374);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(376);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==IDENTIFIER) {
					{
					setState(375);
					callFunctios();
					}
				}

				}
				break;
			case 2:
				{
				setState(378);
				match(VALUE);
				}
				break;
			case 3:
				{
				setState(379);
				match(CSS_PROPERTY);
				setState(381);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VALUE) {
					{
					setState(380);
					match(VALUE);
					}
				}

				}
				break;
			case 4:
				{
				setState(383);
				match(VALUE);
				setState(384);
				match(LPAREN);
				setState(385);
				match(VALUE);
				setState(386);
				match(RPAREN);
				}
				break;
			case 5:
				{
				setState(387);
				match(CSS_PROPERTY);
				setState(389);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VALUE) {
					{
					setState(388);
					match(VALUE);
					}
				}

				}
				break;
			}
			setState(394);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SEMICOLON) {
				{
				setState(393);
				match(SEMICOLON);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectorContext extends ParserRuleContext {
		public SelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selector; }
	 
		public SelectorContext() { }
		public void copyFrom(SelectorContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SelectorCssLabelContext extends SelectorContext {
		public List<SimpleSelectorContext> simpleSelector() {
			return getRuleContexts(SimpleSelectorContext.class);
		}
		public SimpleSelectorContext simpleSelector(int i) {
			return getRuleContext(SimpleSelectorContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public SelectorCssLabelContext(SelectorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterSelectorCssLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitSelectorCssLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitSelectorCssLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectorContext selector() throws RecognitionException {
		SelectorContext _localctx = new SelectorContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_selector);
		int _la;
		try {
			_localctx = new SelectorCssLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(396);
			simpleSelector();
			setState(401);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(397);
				match(COMMA);
				setState(398);
				simpleSelector();
				}
				}
				setState(403);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SimpleSelectorContext extends ParserRuleContext {
		public SimpleSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_simpleSelector; }
	 
		public SimpleSelectorContext() { }
		public void copyFrom(SimpleSelectorContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SimpleSelectorIdContext extends SimpleSelectorContext {
		public TerminalNode HASH() { return getToken(HTMLParser.HASH, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public SimpleSelectorIdContext(SimpleSelectorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterSimpleSelectorId(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitSimpleSelectorId(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitSimpleSelectorId(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SimpleSelectorIdentifierContext extends SimpleSelectorContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public SimpleSelectorIdentifierContext(SimpleSelectorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterSimpleSelectorIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitSimpleSelectorIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitSimpleSelectorIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SimpleSelectorLogContext extends SimpleSelectorContext {
		public TerminalNode LOG() { return getToken(HTMLParser.LOG, 0); }
		public SimpleSelectorLogContext(SimpleSelectorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterSimpleSelectorLog(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitSimpleSelectorLog(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitSimpleSelectorLog(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SimpleSelectorElementContext extends SimpleSelectorContext {
		public TerminalNode HTML_ELEMENT() { return getToken(HTMLParser.HTML_ELEMENT, 0); }
		public SimpleSelectorElementContext(SimpleSelectorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterSimpleSelectorElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitSimpleSelectorElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitSimpleSelectorElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SimpleSelectorClassContext extends SimpleSelectorContext {
		public TerminalNode DOT() { return getToken(HTMLParser.DOT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode HTML_ELEMENT() { return getToken(HTMLParser.HTML_ELEMENT, 0); }
		public TerminalNode LOG() { return getToken(HTMLParser.LOG, 0); }
		public TerminalNode AS() { return getToken(HTMLParser.AS, 0); }
		public SimpleSelectorClassContext(SimpleSelectorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterSimpleSelectorClass(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitSimpleSelectorClass(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitSimpleSelectorClass(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SimpleSelectorAsContext extends SimpleSelectorContext {
		public TerminalNode AS() { return getToken(HTMLParser.AS, 0); }
		public SimpleSelectorAsContext(SimpleSelectorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterSimpleSelectorAs(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitSimpleSelectorAs(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitSimpleSelectorAs(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SimpleSelectorContext simpleSelector() throws RecognitionException {
		SimpleSelectorContext _localctx = new SimpleSelectorContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_simpleSelector);
		int _la;
		try {
			setState(412);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DOT:
				_localctx = new SimpleSelectorClassContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(404);
				match(DOT);
				setState(405);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2199090364480L) != 0) || _la==IDENTIFIER) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case HASH:
				_localctx = new SimpleSelectorIdContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(406);
				match(HASH);
				setState(407);
				match(IDENTIFIER);
				}
				break;
			case IDENTIFIER:
				_localctx = new SimpleSelectorIdentifierContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(408);
				match(IDENTIFIER);
				}
				break;
			case HTML_ELEMENT:
				_localctx = new SimpleSelectorElementContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(409);
				match(HTML_ELEMENT);
				}
				break;
			case LOG:
				_localctx = new SimpleSelectorLogContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(410);
				match(LOG);
				}
				break;
			case AS:
				_localctx = new SimpleSelectorAsContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(411);
				match(AS);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportModelDeclarationContext extends ParserRuleContext {
		public ImportModelDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importModelDeclaration; }
	 
		public ImportModelDeclarationContext() { }
		public void copyFrom(ImportModelDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportModelLabelContext extends ImportModelDeclarationContext {
		public TerminalNode IMPORT() { return getToken(HTMLParser.IMPORT, 0); }
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public TerminalNode FROM() { return getToken(HTMLParser.FROM, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public List<TerminalNode> COMPONENT() { return getTokens(HTMLParser.COMPONENT); }
		public TerminalNode COMPONENT(int i) {
			return getToken(HTMLParser.COMPONENT, i);
		}
		public List<TerminalNode> INJECTABLE() { return getTokens(HTMLParser.INJECTABLE); }
		public TerminalNode INJECTABLE(int i) {
			return getToken(HTMLParser.INJECTABLE, i);
		}
		public TerminalNode COMMA() { return getToken(HTMLParser.COMMA, 0); }
		public ImportModelLabelContext(ImportModelDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterImportModelLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitImportModelLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitImportModelLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportModelDeclarationContext importModelDeclaration() throws RecognitionException {
		ImportModelDeclarationContext _localctx = new ImportModelDeclarationContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_importModelDeclaration);
		int _la;
		try {
			_localctx = new ImportModelLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(414);
			match(IMPORT);
			setState(415);
			match(LBRACE);
			setState(416);
			_la = _input.LA(1);
			if ( !(_la==COMPONENT || _la==INJECTABLE || _la==IDENTIFIER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(419);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(417);
				match(COMMA);
				setState(418);
				_la = _input.LA(1);
				if ( !(_la==COMPONENT || _la==INJECTABLE || _la==IDENTIFIER) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(421);
			match(RBRACE);
			setState(422);
			match(FROM);
			setState(423);
			match(STRING_CONTENT);
			setState(424);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExportModelDeclarationContext extends ParserRuleContext {
		public ExportModelDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exportModelDeclaration; }
	 
		public ExportModelDeclarationContext() { }
		public void copyFrom(ExportModelDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExportModelSimpleLabelContext extends ExportModelDeclarationContext {
		public TerminalNode EXPORT() { return getToken(HTMLParser.EXPORT, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public TerminalNode CLASS() { return getToken(HTMLParser.CLASS, 0); }
		public TerminalNode FUNCTION() { return getToken(HTMLParser.FUNCTION, 0); }
		public TerminalNode CONST() { return getToken(HTMLParser.CONST, 0); }
		public TerminalNode INTERFACE() { return getToken(HTMLParser.INTERFACE, 0); }
		public TerminalNode ENUM() { return getToken(HTMLParser.ENUM, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ExportModelSimpleLabelContext(ExportModelDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExportModelSimpleLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExportModelSimpleLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExportModelSimpleLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExportModelClassLabelContext extends ExportModelDeclarationContext {
		public TerminalNode EXPORT() { return getToken(HTMLParser.EXPORT, 0); }
		public ClassDeclarationContext classDeclaration() {
			return getRuleContext(ClassDeclarationContext.class,0);
		}
		public ExportModelClassLabelContext(ExportModelDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExportModelClassLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExportModelClassLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExportModelClassLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExportModelDeclarationContext exportModelDeclaration() throws RecognitionException {
		ExportModelDeclarationContext _localctx = new ExportModelDeclarationContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_exportModelDeclaration);
		int _la;
		try {
			setState(440);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,48,_ctx) ) {
			case 1:
				_localctx = new ExportModelSimpleLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(426);
				match(EXPORT);
				setState(427);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2260631071752192L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(428);
				match(IDENTIFIER);
				setState(431);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COLON) {
					{
					setState(429);
					match(COLON);
					setState(430);
					match(IDENTIFIER);
					}
				}

				setState(435);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ASSIGN) {
					{
					setState(433);
					match(ASSIGN);
					setState(434);
					expression(0);
					}
				}

				setState(437);
				match(SEMICOLON);
				}
				break;
			case 2:
				_localctx = new ExportModelClassLabelContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(438);
				match(EXPORT);
				setState(439);
				classDeclaration();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationContext extends ParserRuleContext {
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
	 
		public VariableDeclarationContext() { }
		public void copyFrom(VariableDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationSDoLarContext extends VariableDeclarationContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode SDOLAR() { return getToken(HTMLParser.SDOLAR, 0); }
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public TerminalNode THIS() { return getToken(HTMLParser.THIS, 0); }
		public TerminalNode DOT() { return getToken(HTMLParser.DOT, 0); }
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public VariableDeclarationSDoLarContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterVariableDeclarationSDoLar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitVariableDeclarationSDoLar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitVariableDeclarationSDoLar(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationArrayContext extends VariableDeclarationContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public VariableDeclarationArrayContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterVariableDeclarationArray(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitVariableDeclarationArray(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitVariableDeclarationArray(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationBasicContext extends VariableDeclarationContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode LET() { return getToken(HTMLParser.LET, 0); }
		public TerminalNode PUBLIC() { return getToken(HTMLParser.PUBLIC, 0); }
		public TerminalNode PRIVATE() { return getToken(HTMLParser.PRIVATE, 0); }
		public TerminalNode PROTECTED() { return getToken(HTMLParser.PROTECTED, 0); }
		public TerminalNode CONST() { return getToken(HTMLParser.CONST, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public TerminalNode COMMA() { return getToken(HTMLParser.COMMA, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public VariableDeclarationBasicContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterVariableDeclarationBasic(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitVariableDeclarationBasic(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitVariableDeclarationBasic(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationDecoratorContext extends VariableDeclarationContext {
		public DecoratorContext decorator() {
			return getRuleContext(DecoratorContext.class,0);
		}
		public VariableDeclarationDecoratorContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterVariableDeclarationDecorator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitVariableDeclarationDecorator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitVariableDeclarationDecorator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_variableDeclaration);
		int _la;
		try {
			setState(475);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,55,_ctx) ) {
			case 1:
				_localctx = new VariableDeclarationBasicContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(443);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4222399528566784L) != 0)) {
					{
					setState(442);
					_la = _input.LA(1);
					if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 4222399528566784L) != 0)) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
				}

				setState(445);
				match(IDENTIFIER);
				setState(447);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,50,_ctx) ) {
				case 1:
					{
					setState(446);
					match(COLON);
					}
					break;
				}
				setState(450);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,51,_ctx) ) {
				case 1:
					{
					setState(449);
					type();
					}
					break;
				}
				setState(456);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,53,_ctx) ) {
				case 1:
					{
					setState(453);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==ASSIGN) {
						{
						setState(452);
						match(ASSIGN);
						}
					}

					setState(455);
					expression(0);
					}
					break;
				}
				setState(459);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,54,_ctx) ) {
				case 1:
					{
					setState(458);
					_la = _input.LA(1);
					if ( !(_la==SEMICOLON || _la==COMMA) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
					break;
				}
				}
				break;
			case 2:
				_localctx = new VariableDeclarationArrayContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(461);
				match(IDENTIFIER);
				setState(462);
				match(ASSIGN);
				setState(463);
				arrayLiteral();
				setState(464);
				match(SEMICOLON);
				}
				break;
			case 3:
				_localctx = new VariableDeclarationSDoLarContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(466);
				match(IDENTIFIER);
				setState(467);
				match(COLON);
				{
				setState(468);
				match(SDOLAR);
				setState(469);
				match(LBRACE);
				setState(470);
				match(THIS);
				setState(471);
				match(DOT);
				setState(472);
				match(IDENTIFIER);
				setState(473);
				match(RBRACE);
				}
				}
				break;
			case 4:
				_localctx = new VariableDeclarationDecoratorContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(474);
				decorator();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DecoratorContext extends ParserRuleContext {
		public DecoratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_decorator; }
	 
		public DecoratorContext() { }
		public void copyFrom(DecoratorContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DecoratorFullContext extends DecoratorContext {
		public TerminalNode DECORATOR() { return getToken(HTMLParser.DECORATOR, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public List<TerminalNode> LPAREN() { return getTokens(HTMLParser.LPAREN); }
		public TerminalNode LPAREN(int i) {
			return getToken(HTMLParser.LPAREN, i);
		}
		public List<TerminalNode> RPAREN() { return getTokens(HTMLParser.RPAREN); }
		public TerminalNode RPAREN(int i) {
			return getToken(HTMLParser.RPAREN, i);
		}
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode NEW() { return getToken(HTMLParser.NEW, 0); }
		public TerminalNode OPEN_TAG() { return getToken(HTMLParser.OPEN_TAG, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode CLOUSE_TAG() { return getToken(HTMLParser.CLOUSE_TAG, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public DecoratorFullContext(DecoratorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterDecoratorFull(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitDecoratorFull(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitDecoratorFull(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DecoratorContext decorator() throws RecognitionException {
		DecoratorContext _localctx = new DecoratorContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_decorator);
		try {
			_localctx = new DecoratorFullContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(477);
			match(DECORATOR);
			setState(478);
			match(IDENTIFIER);
			setState(479);
			match(LPAREN);
			setState(480);
			match(RPAREN);
			setState(481);
			match(IDENTIFIER);
			setState(482);
			match(ASSIGN);
			setState(483);
			match(NEW);
			setState(484);
			match(IDENTIFIER);
			setState(485);
			match(OPEN_TAG);
			setState(486);
			type();
			setState(487);
			match(CLOUSE_TAG);
			setState(488);
			match(LPAREN);
			setState(489);
			match(RPAREN);
			setState(490);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeAssertionContext extends ParserRuleContext {
		public TypeAssertionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeAssertion; }
	 
		public TypeAssertionContext() { }
		public void copyFrom(TypeAssertionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TypeAssertionLabelContext extends TypeAssertionContext {
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode DOT() { return getToken(HTMLParser.DOT, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode AS() { return getToken(HTMLParser.AS, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode OPEN_TAG() { return getToken(HTMLParser.OPEN_TAG, 0); }
		public TerminalNode CLOUSE_TAG() { return getToken(HTMLParser.CLOUSE_TAG, 0); }
		public TypeAssertionLabelContext(TypeAssertionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterTypeAssertionLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitTypeAssertionLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitTypeAssertionLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeAssertionContext typeAssertion() throws RecognitionException {
		TypeAssertionContext _localctx = new TypeAssertionContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_typeAssertion);
		try {
			_localctx = new TypeAssertionLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(492);
			match(LPAREN);
			setState(501);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				{
				setState(493);
				match(IDENTIFIER);
				setState(494);
				match(AS);
				setState(495);
				type();
				}
				break;
			case OPEN_TAG:
				{
				setState(496);
				match(OPEN_TAG);
				setState(497);
				type();
				setState(498);
				match(CLOUSE_TAG);
				setState(499);
				match(IDENTIFIER);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(503);
			match(RPAREN);
			setState(504);
			match(DOT);
			setState(505);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumDeclarationContext extends ParserRuleContext {
		public EnumDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumDeclaration; }
	 
		public EnumDeclarationContext() { }
		public void copyFrom(EnumDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EnumDeclarationLabelContext extends EnumDeclarationContext {
		public TerminalNode ENUM() { return getToken(HTMLParser.ENUM, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public EnumeratorListContext enumeratorList() {
			return getRuleContext(EnumeratorListContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public EnumDeclarationLabelContext(EnumDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterEnumDeclarationLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitEnumDeclarationLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitEnumDeclarationLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumDeclarationContext enumDeclaration() throws RecognitionException {
		EnumDeclarationContext _localctx = new EnumDeclarationContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_enumDeclaration);
		try {
			_localctx = new EnumDeclarationLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(507);
			match(ENUM);
			setState(508);
			match(IDENTIFIER);
			setState(509);
			match(LBRACE);
			setState(510);
			enumeratorList();
			setState(511);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumeratorListContext extends ParserRuleContext {
		public EnumeratorListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumeratorList; }
	 
		public EnumeratorListContext() { }
		public void copyFrom(EnumeratorListContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EnumeratorListLabelContext extends EnumeratorListContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public EnumeratorListLabelContext(EnumeratorListContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterEnumeratorListLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitEnumeratorListLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitEnumeratorListLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumeratorListContext enumeratorList() throws RecognitionException {
		EnumeratorListContext _localctx = new EnumeratorListContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_enumeratorList);
		int _la;
		try {
			_localctx = new EnumeratorListLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(513);
			match(IDENTIFIER);
			setState(518);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(514);
				match(COMMA);
				setState(515);
				match(IDENTIFIER);
				}
				}
				setState(520);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumValueContext extends ParserRuleContext {
		public EnumValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumValue; }
	 
		public EnumValueContext() { }
		public void copyFrom(EnumValueContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EnumValueLabelContext extends EnumValueContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode DOT() { return getToken(HTMLParser.DOT, 0); }
		public EnumValueLabelContext(EnumValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterEnumValueLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitEnumValueLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitEnumValueLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumValueContext enumValue() throws RecognitionException {
		EnumValueContext _localctx = new EnumValueContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_enumValue);
		try {
			_localctx = new EnumValueLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(521);
			match(IDENTIFIER);
			setState(522);
			match(DOT);
			setState(523);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclarationContext extends ParserRuleContext {
		public ClassDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classDeclaration; }
	 
		public ClassDeclarationContext() { }
		public void copyFrom(ClassDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclarationLabelContext extends ClassDeclarationContext {
		public TerminalNode CLASS() { return getToken(HTMLParser.CLASS, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public TerminalNode EXTENDS() { return getToken(HTMLParser.EXTENDS, 0); }
		public TerminalNode IMPLEMENTS() { return getToken(HTMLParser.IMPLEMENTS, 0); }
		public List<ClassBodyContext> classBody() {
			return getRuleContexts(ClassBodyContext.class);
		}
		public ClassBodyContext classBody(int i) {
			return getRuleContext(ClassBodyContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public ClassDeclarationLabelContext(ClassDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterClassDeclarationLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitClassDeclarationLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitClassDeclarationLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassDeclarationContext classDeclaration() throws RecognitionException {
		ClassDeclarationContext _localctx = new ClassDeclarationContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_classDeclaration);
		int _la;
		try {
			_localctx = new ClassDeclarationLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(525);
			match(CLASS);
			setState(526);
			match(IDENTIFIER);
			setState(529);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(527);
				match(EXTENDS);
				setState(528);
				match(IDENTIFIER);
				}
			}

			setState(540);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IMPLEMENTS) {
				{
				setState(531);
				match(IMPLEMENTS);
				setState(532);
				match(IDENTIFIER);
				setState(537);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(533);
					match(COMMA);
					setState(534);
					match(IDENTIFIER);
					}
					}
					setState(539);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(542);
			match(LBRACE);
			setState(546);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1157179088775938048L) != 0) || _la==IDENTIFIER) {
				{
				{
				setState(543);
				classBody();
				}
				}
				setState(548);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(549);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyContext extends ParserRuleContext {
		public ClassBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBody; }
	 
		public ClassBodyContext() { }
		public void copyFrom(ClassBodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyFunctionContext extends ClassBodyContext {
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public ClassBodyFunctionContext(ClassBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterClassBodyFunction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitClassBodyFunction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitClassBodyFunction(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyConstructorContext extends ClassBodyContext {
		public ConstructorDeclarationContext constructorDeclaration() {
			return getRuleContext(ConstructorDeclarationContext.class,0);
		}
		public ClassBodyConstructorContext(ClassBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterClassBodyConstructor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitClassBodyConstructor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitClassBodyConstructor(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyVariableContext extends ClassBodyContext {
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public ClassBodyVariableContext(ClassBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterClassBodyVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitClassBodyVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitClassBodyVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyContext classBody() throws RecognitionException {
		ClassBodyContext _localctx = new ClassBodyContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_classBody);
		try {
			setState(554);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,62,_ctx) ) {
			case 1:
				_localctx = new ClassBodyVariableContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(551);
				variableDeclaration();
				}
				break;
			case 2:
				_localctx = new ClassBodyFunctionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(552);
				functionDeclaration();
				}
				break;
			case 3:
				_localctx = new ClassBodyConstructorContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(553);
				constructorDeclaration();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectClassContext extends ParserRuleContext {
		public ObjectClassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectClass; }
	 
		public ObjectClassContext() { }
		public void copyFrom(ObjectClassContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectClassLabelContext extends ObjectClassContext {
		public TerminalNode LET() { return getToken(HTMLParser.LET, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode NEW() { return getToken(HTMLParser.NEW, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public ObjectClassLabelContext(ObjectClassContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterObjectClassLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitObjectClassLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitObjectClassLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectClassContext objectClass() throws RecognitionException {
		ObjectClassContext _localctx = new ObjectClassContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_objectClass);
		int _la;
		try {
			_localctx = new ObjectClassLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(556);
			match(LET);
			setState(557);
			match(IDENTIFIER);
			setState(558);
			match(ASSIGN);
			setState(559);
			match(NEW);
			setState(560);
			match(IDENTIFIER);
			setState(561);
			match(LPAREN);
			setState(570);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1733659082297966592L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40370197L) != 0)) {
				{
				setState(562);
				expression(0);
				setState(567);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(563);
					match(COMMA);
					setState(564);
					expression(0);
					}
					}
					setState(569);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(572);
			match(RPAREN);
			setState(573);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceDeclarationContext extends ParserRuleContext {
		public InterfaceDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interfaceDeclaration; }
	 
		public InterfaceDeclarationContext() { }
		public void copyFrom(InterfaceDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceDeclarationLabelContext extends InterfaceDeclarationContext {
		public TerminalNode INTERFACE() { return getToken(HTMLParser.INTERFACE, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public InterfaceDeclarationLabelContext(InterfaceDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterInterfaceDeclarationLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitInterfaceDeclarationLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitInterfaceDeclarationLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterfaceDeclarationContext interfaceDeclaration() throws RecognitionException {
		InterfaceDeclarationContext _localctx = new InterfaceDeclarationContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_interfaceDeclaration);
		try {
			_localctx = new InterfaceDeclarationLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(575);
			match(INTERFACE);
			setState(576);
			match(IDENTIFIER);
			setState(577);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectInterfaceContext extends ParserRuleContext {
		public ObjectInterfaceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectInterface; }
	 
		public ObjectInterfaceContext() { }
		public void copyFrom(ObjectInterfaceContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectInterfaceLabelContext extends ObjectInterfaceContext {
		public TerminalNode LET() { return getToken(HTMLParser.LET, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public ObjectInterfaceBodyContext objectInterfaceBody() {
			return getRuleContext(ObjectInterfaceBodyContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public ObjectInterfaceLabelContext(ObjectInterfaceContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterObjectInterfaceLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitObjectInterfaceLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitObjectInterfaceLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectInterfaceContext objectInterface() throws RecognitionException {
		ObjectInterfaceContext _localctx = new ObjectInterfaceContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_objectInterface);
		try {
			_localctx = new ObjectInterfaceLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(579);
			match(LET);
			setState(580);
			match(IDENTIFIER);
			setState(581);
			match(COLON);
			setState(582);
			match(IDENTIFIER);
			setState(583);
			match(ASSIGN);
			setState(584);
			match(LBRACE);
			setState(585);
			objectInterfaceBody();
			setState(586);
			match(RBRACE);
			setState(587);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectInterfaceBodyContext extends ParserRuleContext {
		public ObjectInterfaceBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectInterfaceBody; }
	 
		public ObjectInterfaceBodyContext() { }
		public void copyFrom(ObjectInterfaceBodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectInterfaceBodyLabelContext extends ObjectInterfaceBodyContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public List<TerminalNode> COLON() { return getTokens(HTMLParser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(HTMLParser.COLON, i);
		}
		public List<TerminalNode> VALUE() { return getTokens(HTMLParser.VALUE); }
		public TerminalNode VALUE(int i) {
			return getToken(HTMLParser.VALUE, i);
		}
		public List<TerminalNode> TRUE() { return getTokens(HTMLParser.TRUE); }
		public TerminalNode TRUE(int i) {
			return getToken(HTMLParser.TRUE, i);
		}
		public List<TerminalNode> FALSE() { return getTokens(HTMLParser.FALSE); }
		public TerminalNode FALSE(int i) {
			return getToken(HTMLParser.FALSE, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public ObjectInterfaceBodyLabelContext(ObjectInterfaceBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterObjectInterfaceBodyLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitObjectInterfaceBodyLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitObjectInterfaceBodyLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectInterfaceBodyContext objectInterfaceBody() throws RecognitionException {
		ObjectInterfaceBodyContext _localctx = new ObjectInterfaceBodyContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_objectInterfaceBody);
		int _la;
		try {
			_localctx = new ObjectInterfaceBodyLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(589);
			match(IDENTIFIER);
			setState(590);
			match(COLON);
			setState(591);
			_la = _input.LA(1);
			if ( !(((((_la - 39)) & ~0x3f) == 0 && ((1L << (_la - 39)) & 2251799813685251L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(598);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(592);
				match(COMMA);
				setState(593);
				match(IDENTIFIER);
				setState(594);
				match(COLON);
				setState(595);
				_la = _input.LA(1);
				if ( !(((((_la - 39)) & ~0x3f) == 0 && ((1L << (_la - 39)) & 2251799813685251L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(600);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclarationContext extends ParserRuleContext {
		public FunctionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDeclaration; }
	 
		public FunctionDeclarationContext() { }
		public void copyFrom(FunctionDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionCallOrBlockContext extends FunctionDeclarationContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode DOT() { return getToken(HTMLParser.DOT, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public FunctionCallOrBlockContext(FunctionDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterFunctionCallOrBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitFunctionCallOrBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitFunctionCallOrBlock(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclarationLabelContext extends FunctionDeclarationContext {
		public TerminalNode FUNCTION() { return getToken(HTMLParser.FUNCTION, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public FunctionDeclarationLabelContext(FunctionDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterFunctionDeclarationLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitFunctionDeclarationLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitFunctionDeclarationLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclarationArrowOrAssignContext extends FunctionDeclarationContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode DOT() { return getToken(HTMLParser.DOT, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode FUNCTION() { return getToken(HTMLParser.FUNCTION, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public List<TerminalNode> ARROW() { return getTokens(HTMLParser.ARROW); }
		public TerminalNode ARROW(int i) {
			return getToken(HTMLParser.ARROW, i);
		}
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public FunctionDeclarationArrowOrAssignContext(FunctionDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterFunctionDeclarationArrowOrAssign(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitFunctionDeclarationArrowOrAssign(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitFunctionDeclarationArrowOrAssign(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDeclarationContext functionDeclaration() throws RecognitionException {
		FunctionDeclarationContext _localctx = new FunctionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_functionDeclaration);
		int _la;
		try {
			setState(654);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,78,_ctx) ) {
			case 1:
				_localctx = new FunctionDeclarationLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(601);
				match(FUNCTION);
				setState(602);
				match(IDENTIFIER);
				setState(603);
				match(LPAREN);
				setState(605);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1733659082297966592L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40370197L) != 0)) {
					{
					setState(604);
					parameterList();
					}
				}

				setState(607);
				match(RPAREN);
				setState(610);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COLON) {
					{
					setState(608);
					match(COLON);
					setState(609);
					type();
					}
				}

				setState(612);
				block();
				}
				break;
			case 2:
				_localctx = new FunctionDeclarationArrowOrAssignContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(613);
				match(IDENTIFIER);
				setState(616);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DOT) {
					{
					setState(614);
					match(DOT);
					setState(615);
					match(IDENTIFIER);
					}
				}

				setState(619);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ASSIGN) {
					{
					setState(618);
					match(ASSIGN);
					}
				}

				setState(622);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==FUNCTION) {
					{
					setState(621);
					match(FUNCTION);
					}
				}

				setState(624);
				match(LPAREN);
				setState(626);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1733659082297966592L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40370197L) != 0)) {
					{
					setState(625);
					parameterList();
					}
				}

				setState(628);
				match(RPAREN);
				setState(630);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,72,_ctx) ) {
				case 1:
					{
					setState(629);
					match(ARROW);
					}
					break;
				}
				setState(633);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,73,_ctx) ) {
				case 1:
					{
					setState(632);
					type();
					}
					break;
				}
				setState(638);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,74,_ctx) ) {
				case 1:
					{
					setState(635);
					match(ARROW);
					setState(636);
					expression(0);
					}
					break;
				case 2:
					{
					setState(637);
					block();
					}
					break;
				}
				setState(641);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(640);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 3:
				_localctx = new FunctionCallOrBlockContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(643);
				match(IDENTIFIER);
				setState(644);
				match(LPAREN);
				setState(646);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1733659082297966592L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40370197L) != 0)) {
					{
					setState(645);
					parameterList();
					}
				}

				setState(648);
				match(RPAREN);
				setState(652);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case LBRACE:
					{
					setState(649);
					block();
					}
					break;
				case DOT:
					{
					setState(650);
					match(DOT);
					setState(651);
					expression(0);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterListContext extends ParserRuleContext {
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
	 
		public ParameterListContext() { }
		public void copyFrom(ParameterListContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParameterListExpressionContext extends ParameterListContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public ParameterListExpressionContext(ParameterListContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterParameterListExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitParameterListExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitParameterListExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_parameterList);
		int _la;
		try {
			_localctx = new ParameterListExpressionContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(656);
			expression(0);
			}
			setState(661);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(657);
				match(COMMA);
				setState(658);
				expression(0);
				}
				}
				setState(663);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CallFunctiosContext extends ParserRuleContext {
		public CallFunctiosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_callFunctios; }
	 
		public CallFunctiosContext() { }
		public void copyFrom(CallFunctiosContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CallFunctionLabelContext extends CallFunctiosContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode DOT() { return getToken(HTMLParser.DOT, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public TerminalNode ARROW() { return getToken(HTMLParser.ARROW, 0); }
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public CallFunctionLabelContext(CallFunctiosContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterCallFunctionLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitCallFunctionLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitCallFunctionLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CallFunctionBacktickContext extends CallFunctiosContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public List<TerminalNode> BACKTICK() { return getTokens(HTMLParser.BACKTICK); }
		public TerminalNode BACKTICK(int i) {
			return getToken(HTMLParser.BACKTICK, i);
		}
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public CallFunctionBacktickContext(CallFunctiosContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterCallFunctionBacktick(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitCallFunctionBacktick(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitCallFunctionBacktick(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CallFunctiosContext callFunctios() throws RecognitionException {
		CallFunctiosContext _localctx = new CallFunctiosContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_callFunctios);
		int _la;
		try {
			setState(704);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,87,_ctx) ) {
			case 1:
				_localctx = new CallFunctionLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(664);
				match(IDENTIFIER);
				setState(667);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DOT) {
					{
					setState(665);
					match(DOT);
					setState(666);
					match(IDENTIFIER);
					}
				}

				setState(669);
				match(LPAREN);
				setState(682);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1733659082297966592L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40370197L) != 0)) {
					{
					setState(670);
					expression(0);
					setState(673);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==ARROW) {
						{
						setState(671);
						match(ARROW);
						setState(672);
						expression(0);
						}
					}

					setState(679);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(675);
						match(COMMA);
						setState(676);
						expression(0);
						}
						}
						setState(681);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(684);
				match(RPAREN);
				setState(686);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,84,_ctx) ) {
				case 1:
					{
					setState(685);
					match(SEMICOLON);
					}
					break;
				}
				}
				break;
			case 2:
				_localctx = new CallFunctionBacktickContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(688);
				match(IDENTIFIER);
				setState(689);
				match(LPAREN);
				setState(690);
				match(BACKTICK);
				setState(699);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1733659082297966592L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40370197L) != 0)) {
					{
					setState(691);
					expression(0);
					setState(696);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(692);
						match(COMMA);
						setState(693);
						expression(0);
						}
						}
						setState(698);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(701);
				match(BACKTICK);
				setState(702);
				match(RPAREN);
				setState(703);
				match(SEMICOLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorDeclarationContext extends ParserRuleContext {
		public ConstructorDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructorDeclaration; }
	 
		public ConstructorDeclarationContext() { }
		public void copyFrom(ConstructorDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorDeclarationLabelContext extends ConstructorDeclarationContext {
		public TerminalNode CONSTRUCTOR() { return getToken(HTMLParser.CONSTRUCTOR, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public ConstructorDeclarationLabelContext(ConstructorDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterConstructorDeclarationLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitConstructorDeclarationLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitConstructorDeclarationLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstructorDeclarationContext constructorDeclaration() throws RecognitionException {
		ConstructorDeclarationContext _localctx = new ConstructorDeclarationContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_constructorDeclaration);
		int _la;
		try {
			_localctx = new ConstructorDeclarationLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(706);
			match(CONSTRUCTOR);
			setState(707);
			match(LPAREN);
			setState(709);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1733659082297966592L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40370197L) != 0)) {
				{
				setState(708);
				parameterList();
				}
			}

			setState(711);
			match(RPAREN);
			setState(712);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConsolDeclarationContext extends ParserRuleContext {
		public ConsolDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_consolDeclaration; }
	 
		public ConsolDeclarationContext() { }
		public void copyFrom(ConsolDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConsolDeclarationLabelContext extends ConsolDeclarationContext {
		public TerminalNode CONSOL() { return getToken(HTMLParser.CONSOL, 0); }
		public TerminalNode DOT() { return getToken(HTMLParser.DOT, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode LOG() { return getToken(HTMLParser.LOG, 0); }
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public ConsolDeclarationLabelContext(ConsolDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterConsolDeclarationLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitConsolDeclarationLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitConsolDeclarationLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConsolDeclarationContext consolDeclaration() throws RecognitionException {
		ConsolDeclarationContext _localctx = new ConsolDeclarationContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_consolDeclaration);
		int _la;
		try {
			_localctx = new ConsolDeclarationLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(714);
			match(CONSOL);
			setState(715);
			match(DOT);
			setState(718);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LOG:
				{
				setState(716);
				match(LOG);
				}
				break;
			case CONSOL:
			case LET:
			case TRUE:
			case FALSE:
			case THIS:
			case CONSTRUCTOR:
			case PUBLIC:
			case PRIVATE:
			case PROTECTED:
			case CONST:
			case NULL:
			case DECORATOR:
			case LBRACKET:
			case LBRACE:
			case LPAREN:
			case NOT:
			case STRING_CONTENT:
			case VALUE:
			case IDENTIFIER:
				{
				setState(717);
				expression(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(720);
			match(LPAREN);
			setState(721);
			expression(0);
			setState(726);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(722);
				match(COMMA);
				setState(723);
				expression(0);
				}
				}
				setState(728);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(729);
			match(RPAREN);
			setState(731);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,91,_ctx) ) {
			case 1:
				{
				setState(730);
				match(SEMICOLON);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementContext extends ParserRuleContext {
		public ReturnStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStatement; }
	 
		public ReturnStatementContext() { }
		public void copyFrom(ReturnStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementLabelContext extends ReturnStatementContext {
		public TerminalNode RETURN() { return getToken(HTMLParser.RETURN, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ReturnStatementLabelContext(ReturnStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterReturnStatementLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitReturnStatementLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitReturnStatementLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnStatementContext returnStatement() throws RecognitionException {
		ReturnStatementContext _localctx = new ReturnStatementContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_returnStatement);
		int _la;
		try {
			_localctx = new ReturnStatementLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(733);
			match(RETURN);
			setState(735);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1733659082297966592L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40370197L) != 0)) {
				{
				setState(734);
				expression(0);
				}
			}

			setState(737);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ThrowStatementContext extends ParserRuleContext {
		public ThrowStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_throwStatement; }
	 
		public ThrowStatementContext() { }
		public void copyFrom(ThrowStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThrowStatementLabelContext extends ThrowStatementContext {
		public TerminalNode THROW() { return getToken(HTMLParser.THROW, 0); }
		public TerminalNode NEW() { return getToken(HTMLParser.NEW, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public ThrowStatementLabelContext(ThrowStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterThrowStatementLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitThrowStatementLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitThrowStatementLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ThrowStatementContext throwStatement() throws RecognitionException {
		ThrowStatementContext _localctx = new ThrowStatementContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_throwStatement);
		try {
			_localctx = new ThrowStatementLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(739);
			match(THROW);
			setState(740);
			match(NEW);
			setState(741);
			match(IDENTIFIER);
			setState(742);
			match(LPAREN);
			setState(743);
			match(STRING_CONTENT);
			setState(744);
			match(RPAREN);
			setState(745);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementContext extends ParserRuleContext {
		public ExpressionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionStatement; }
	 
		public ExpressionStatementContext() { }
		public void copyFrom(ExpressionStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementLabelContext extends ExpressionStatementContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public ExpressionStatementLabelContext(ExpressionStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionStatementLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionStatementLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionStatementLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionStatementContext expressionStatement() throws RecognitionException {
		ExpressionStatementContext _localctx = new ExpressionStatementContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_expressionStatement);
		try {
			_localctx = new ExpressionStatementLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(747);
			expression(0);
			setState(748);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	 
		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionValueContext extends ExpressionContext {
		public TerminalNode VALUE() { return getToken(HTMLParser.VALUE, 0); }
		public ExpressionValueContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionEnumValueContext extends ExpressionContext {
		public EnumValueContext enumValue() {
			return getRuleContext(EnumValueContext.class,0);
		}
		public ExpressionEnumValueContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionEnumValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionEnumValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionEnumValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionConsoleContext extends ExpressionContext {
		public ConsolDeclarationContext consolDeclaration() {
			return getRuleContext(ConsolDeclarationContext.class,0);
		}
		public ExpressionConsoleContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionConsole(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionConsole(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionConsole(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionTupleLiteralContext extends ExpressionContext {
		public TupleLiteralContext tupleLiteral() {
			return getRuleContext(TupleLiteralContext.class,0);
		}
		public ExpressionTupleLiteralContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionTupleLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionTupleLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionTupleLiteral(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionVariableDeclarationContext extends ExpressionContext {
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public ExpressionVariableDeclarationContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionVariableDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionCallFunctionContext extends ExpressionContext {
		public CallFunctiosContext callFunctios() {
			return getRuleContext(CallFunctiosContext.class,0);
		}
		public ExpressionCallFunctionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionCallFunction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionCallFunction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionCallFunction(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionTypeAssertionContext extends ExpressionContext {
		public TypeAssertionContext typeAssertion() {
			return getRuleContext(TypeAssertionContext.class,0);
		}
		public ExpressionTypeAssertionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionTypeAssertion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionTypeAssertion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionTypeAssertion(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionBracketContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public ExpressionBracketContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionBracket(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionBracket(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionBracket(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionConstructorContext extends ExpressionContext {
		public ConstructorDeclarationContext constructorDeclaration() {
			return getRuleContext(ConstructorDeclarationContext.class,0);
		}
		public ExpressionConstructorContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionConstructor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionConstructor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionConstructor(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionTrueContext extends ExpressionContext {
		public TerminalNode TRUE() { return getToken(HTMLParser.TRUE, 0); }
		public ExpressionTrueContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionTrue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionTrue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionTrue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionIdentifierContext extends ExpressionContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public ExpressionIdentifierContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionNotContext extends ExpressionContext {
		public TerminalNode NOT() { return getToken(HTMLParser.NOT, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ExpressionNotContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionNot(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionNot(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionNot(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionFalseContext extends ExpressionContext {
		public TerminalNode FALSE() { return getToken(HTMLParser.FALSE, 0); }
		public ExpressionFalseContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionFalse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionFalse(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionFalse(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionArrayLiteralContext extends ExpressionContext {
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ExpressionArrayLiteralContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionArrayLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionArrayLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionArrayLiteral(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStringContext extends ExpressionContext {
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public ExpressionStringContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionString(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionNullContext extends ExpressionContext {
		public TerminalNode NULL() { return getToken(HTMLParser.NULL, 0); }
		public ExpressionNullContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionNull(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionNull(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionNull(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionOrContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode OR() { return getToken(HTMLParser.OR, 0); }
		public ExpressionOrContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionOr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionOr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionOr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionDotIdentifierContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode DOT() { return getToken(HTMLParser.DOT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode AS() { return getToken(HTMLParser.AS, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ExpressionDotIdentifierContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionDotIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionDotIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionDotIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionObjectLiteralContext extends ExpressionContext {
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public ExpressionObjectLiteralContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionObjectLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionObjectLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionObjectLiteral(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionThisContext extends ExpressionContext {
		public ThisStatementContext thisStatement() {
			return getRuleContext(ThisStatementContext.class,0);
		}
		public ExpressionThisContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterExpressionThis(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitExpressionThis(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitExpressionThis(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 74;
		enterRecursionRule(_localctx, 74, RULE_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(769);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,93,_ctx) ) {
			case 1:
				{
				_localctx = new ExpressionIdentifierContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(751);
				match(IDENTIFIER);
				}
				break;
			case 2:
				{
				_localctx = new ExpressionValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(752);
				match(VALUE);
				}
				break;
			case 3:
				{
				_localctx = new ExpressionStringContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(753);
				match(STRING_CONTENT);
				}
				break;
			case 4:
				{
				_localctx = new ExpressionTrueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(754);
				match(TRUE);
				}
				break;
			case 5:
				{
				_localctx = new ExpressionFalseContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(755);
				match(FALSE);
				}
				break;
			case 6:
				{
				_localctx = new ExpressionNullContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(756);
				match(NULL);
				}
				break;
			case 7:
				{
				_localctx = new ExpressionCallFunctionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(757);
				callFunctios();
				}
				break;
			case 8:
				{
				_localctx = new ExpressionVariableDeclarationContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(758);
				variableDeclaration();
				}
				break;
			case 9:
				{
				_localctx = new ExpressionArrayLiteralContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(759);
				arrayLiteral();
				}
				break;
			case 10:
				{
				_localctx = new ExpressionTupleLiteralContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(760);
				tupleLiteral();
				}
				break;
			case 11:
				{
				_localctx = new ExpressionEnumValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(761);
				enumValue();
				}
				break;
			case 12:
				{
				_localctx = new ExpressionTypeAssertionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(762);
				typeAssertion();
				}
				break;
			case 13:
				{
				_localctx = new ExpressionThisContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(763);
				thisStatement();
				}
				break;
			case 14:
				{
				_localctx = new ExpressionObjectLiteralContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(764);
				objectLiteral();
				}
				break;
			case 15:
				{
				_localctx = new ExpressionConstructorContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(765);
				constructorDeclaration();
				}
				break;
			case 16:
				{
				_localctx = new ExpressionConsoleContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(766);
				consolDeclaration();
				}
				break;
			case 17:
				{
				_localctx = new ExpressionNotContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(767);
				match(NOT);
				setState(768);
				expression(1);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(788);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,96,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(786);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,95,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionOrContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(771);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(772);
						match(OR);
						setState(773);
						expression(5);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionDotIdentifierContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(774);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(775);
						match(DOT);
						setState(776);
						match(IDENTIFIER);
						setState(779);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,94,_ctx) ) {
						case 1:
							{
							setState(777);
							match(AS);
							setState(778);
							type();
							}
							break;
						}
						}
						break;
					case 3:
						{
						_localctx = new ExpressionBracketContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(781);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(782);
						match(LBRACKET);
						setState(783);
						expression(0);
						setState(784);
						match(RBRACKET);
						}
						break;
					}
					} 
				}
				setState(790);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,96,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
	 
		public BlockContext() { }
		public void copyFrom(BlockContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BlockLabelContext extends BlockContext {
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockLabelContext(BlockContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterBlockLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitBlockLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitBlockLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_block);
		int _la;
		try {
			_localctx = new BlockLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(791);
			match(LBRACE);
			setState(795);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1891300497671848256L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40445013L) != 0)) {
				{
				{
				setState(792);
				statement();
				}
				}
				setState(797);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(798);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ThisStatementContext extends ParserRuleContext {
		public ThisStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_thisStatement; }
	 
		public ThisStatementContext() { }
		public void copyFrom(ThisStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisStatementLabelContext extends ThisStatementContext {
		public TerminalNode THIS() { return getToken(HTMLParser.THIS, 0); }
		public List<TerminalNode> DOT() { return getTokens(HTMLParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(HTMLParser.DOT, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public ThisStatementLabelContext(ThisStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterThisStatementLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitThisStatementLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitThisStatementLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ThisStatementContext thisStatement() throws RecognitionException {
		ThisStatementContext _localctx = new ThisStatementContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_thisStatement);
		try {
			int _alt;
			_localctx = new ThisStatementLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(800);
			match(THIS);
			setState(803); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(801);
					match(DOT);
					setState(802);
					expression(0);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(805); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,98,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			setState(811);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,99,_ctx) ) {
			case 1:
				{
				setState(807);
				match(ASSIGN);
				{
				setState(808);
				expression(0);
				}
				setState(809);
				match(SEMICOLON);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EmitStatementContext extends ParserRuleContext {
		public EmitStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_emitStatement; }
	 
		public EmitStatementContext() { }
		public void copyFrom(EmitStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EmitStatementLabelContext extends EmitStatementContext {
		public TerminalNode THIS() { return getToken(HTMLParser.THIS, 0); }
		public List<TerminalNode> DOT() { return getTokens(HTMLParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(HTMLParser.DOT, i);
		}
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public TerminalNode EMIT() { return getToken(HTMLParser.EMIT, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public EmitStatementLabelContext(EmitStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterEmitStatementLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitEmitStatementLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitEmitStatementLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EmitStatementContext emitStatement() throws RecognitionException {
		EmitStatementContext _localctx = new EmitStatementContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_emitStatement);
		int _la;
		try {
			_localctx = new EmitStatementLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(813);
			match(THIS);
			setState(814);
			match(DOT);
			setState(815);
			match(IDENTIFIER);
			setState(816);
			match(DOT);
			setState(817);
			match(EMIT);
			setState(818);
			match(LPAREN);
			setState(819);
			objectLiteral();
			setState(820);
			match(RPAREN);
			setState(822);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SEMICOLON) {
				{
				setState(821);
				match(SEMICOLON);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectLiteralContext extends ParserRuleContext {
		public ObjectLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectLiteral; }
	 
		public ObjectLiteralContext() { }
		public void copyFrom(ObjectLiteralContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectLiteralLabelContext extends ObjectLiteralContext {
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public List<ObjectPropertyContext> objectProperty() {
			return getRuleContexts(ObjectPropertyContext.class);
		}
		public ObjectPropertyContext objectProperty(int i) {
			return getRuleContext(ObjectPropertyContext.class,i);
		}
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public ObjectLiteralLabelContext(ObjectLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterObjectLiteralLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitObjectLiteralLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitObjectLiteralLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectLiteralContext objectLiteral() throws RecognitionException {
		ObjectLiteralContext _localctx = new ObjectLiteralContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_objectLiteral);
		int _la;
		try {
			_localctx = new ObjectLiteralLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(824);
			match(LBRACE);
			setState(825);
			objectProperty();
			setState(830);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(826);
				match(COMMA);
				setState(827);
				objectProperty();
				}
				}
				setState(832);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(833);
			match(RBRACE);
			setState(835);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,102,_ctx) ) {
			case 1:
				{
				setState(834);
				match(SEMICOLON);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectPropertyContext extends ParserRuleContext {
		public ObjectPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectProperty; }
	 
		public ObjectPropertyContext() { }
		public void copyFrom(ObjectPropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectPropertyLabelContext extends ObjectPropertyContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode COLON() { return getToken(HTMLParser.COLON, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public TerminalNode VALUE() { return getToken(HTMLParser.VALUE, 0); }
		public ThisStatementContext thisStatement() {
			return getRuleContext(ThisStatementContext.class,0);
		}
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ObjectPropertyLabelContext(ObjectPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterObjectPropertyLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitObjectPropertyLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitObjectPropertyLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectPropertyContext objectProperty() throws RecognitionException {
		ObjectPropertyContext _localctx = new ObjectPropertyContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_objectProperty);
		try {
			_localctx = new ObjectPropertyLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(837);
			match(IDENTIFIER);
			setState(838);
			match(COLON);
			setState(844);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING_CONTENT:
				{
				setState(839);
				match(STRING_CONTENT);
				}
				break;
			case VALUE:
				{
				setState(840);
				match(VALUE);
				}
				break;
			case THIS:
				{
				setState(841);
				thisStatement();
				}
				break;
			case IDENTIFIER:
				{
				setState(842);
				match(IDENTIFIER);
				}
				break;
			case LBRACKET:
				{
				setState(843);
				arrayLiteral();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralContext extends ParserRuleContext {
		public ArrayLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayLiteral; }
	 
		public ArrayLiteralContext() { }
		public void copyFrom(ArrayLiteralContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralValueLabelContext extends ArrayLiteralContext {
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public List<TerminalNode> VALUE() { return getTokens(HTMLParser.VALUE); }
		public TerminalNode VALUE(int i) {
			return getToken(HTMLParser.VALUE, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public ArrayLiteralValueLabelContext(ArrayLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterArrayLiteralValueLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitArrayLiteralValueLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitArrayLiteralValueLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralStringLabelContext extends ArrayLiteralContext {
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public List<TerminalNode> STRING_CONTENT() { return getTokens(HTMLParser.STRING_CONTENT); }
		public TerminalNode STRING_CONTENT(int i) {
			return getToken(HTMLParser.STRING_CONTENT, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public ArrayLiteralStringLabelContext(ArrayLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterArrayLiteralStringLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitArrayLiteralStringLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitArrayLiteralStringLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralComplexLabelContext extends ArrayLiteralContext {
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public List<ObjectLiteralContext> objectLiteral() {
			return getRuleContexts(ObjectLiteralContext.class);
		}
		public ObjectLiteralContext objectLiteral(int i) {
			return getRuleContext(ObjectLiteralContext.class,i);
		}
		public List<SpreadElementContext> spreadElement() {
			return getRuleContexts(SpreadElementContext.class);
		}
		public SpreadElementContext spreadElement(int i) {
			return getRuleContext(SpreadElementContext.class,i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public ArrayLiteralComplexLabelContext(ArrayLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterArrayLiteralComplexLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitArrayLiteralComplexLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitArrayLiteralComplexLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayLiteralContext arrayLiteral() throws RecognitionException {
		ArrayLiteralContext _localctx = new ArrayLiteralContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_arrayLiteral);
		int _la;
		try {
			setState(892);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,112,_ctx) ) {
			case 1:
				_localctx = new ArrayLiteralValueLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(846);
				match(LBRACKET);
				setState(855);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VALUE) {
					{
					setState(847);
					match(VALUE);
					setState(852);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(848);
						match(COMMA);
						setState(849);
						match(VALUE);
						}
						}
						setState(854);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(857);
				match(RBRACKET);
				}
				break;
			case 2:
				_localctx = new ArrayLiteralStringLabelContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(858);
				match(LBRACKET);
				setState(867);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==STRING_CONTENT) {
					{
					setState(859);
					match(STRING_CONTENT);
					setState(864);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(860);
						match(COMMA);
						setState(861);
						match(STRING_CONTENT);
						}
						}
						setState(866);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(869);
				match(RBRACKET);
				}
				break;
			case 3:
				_localctx = new ArrayLiteralComplexLabelContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(870);
				match(LBRACKET);
				setState(874);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,108,_ctx) ) {
				case 1:
					{
					setState(871);
					objectLiteral();
					}
					break;
				case 2:
					{
					setState(872);
					spreadElement();
					}
					break;
				case 3:
					{
					setState(873);
					expression(0);
					}
					break;
				}
				setState(887);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(876);
					match(COMMA);
					setState(880);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,109,_ctx) ) {
					case 1:
						{
						setState(877);
						objectLiteral();
						}
						break;
					case 2:
						{
						setState(878);
						spreadElement();
						}
						break;
					case 3:
						{
						setState(879);
						expression(0);
						}
						break;
					}
					setState(883);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,110,_ctx) ) {
					case 1:
						{
						setState(882);
						match(COMMA);
						}
						break;
					}
					}
					}
					setState(889);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(890);
				match(RBRACKET);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TupleLiteralContext extends ParserRuleContext {
		public TupleLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tupleLiteral; }
	 
		public TupleLiteralContext() { }
		public void copyFrom(TupleLiteralContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TupleLiteralLabelContext extends TupleLiteralContext {
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public List<TerminalNode> VALUE() { return getTokens(HTMLParser.VALUE); }
		public TerminalNode VALUE(int i) {
			return getToken(HTMLParser.VALUE, i);
		}
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public TupleLiteralLabelContext(TupleLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterTupleLiteralLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitTupleLiteralLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitTupleLiteralLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TupleLiteralContext tupleLiteral() throws RecognitionException {
		TupleLiteralContext _localctx = new TupleLiteralContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_tupleLiteral);
		int _la;
		try {
			_localctx = new TupleLiteralLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(894);
			match(LBRACKET);
			setState(895);
			match(VALUE);
			setState(900);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(896);
				match(COMMA);
				setState(897);
				match(VALUE);
				}
				}
				setState(902);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(903);
			match(RBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NgDirectiveContext extends ParserRuleContext {
		public NgDirectiveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ngDirective; }
	 
		public NgDirectiveContext() { }
		public void copyFrom(NgDirectiveContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgForDirectiveLabelContext extends NgDirectiveContext {
		public TerminalNode NG_FOR() { return getToken(HTMLParser.NG_FOR, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public NgForDirectiveLabelContext(NgDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterNgForDirectiveLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitNgForDirectiveLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitNgForDirectiveLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgIfDirectiveLabelContext extends NgDirectiveContext {
		public TerminalNode NG_IF() { return getToken(HTMLParser.NG_IF, 0); }
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode STRING_CONTENT() { return getToken(HTMLParser.STRING_CONTENT, 0); }
		public NgIfDirectiveLabelContext(NgDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterNgIfDirectiveLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitNgIfDirectiveLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitNgIfDirectiveLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NgDirectiveContext ngDirective() throws RecognitionException {
		NgDirectiveContext _localctx = new NgDirectiveContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_ngDirective);
		try {
			setState(911);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NG_FOR:
				_localctx = new NgForDirectiveLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(905);
				match(NG_FOR);
				setState(906);
				match(ASSIGN);
				setState(907);
				match(STRING_CONTENT);
				}
				break;
			case NG_IF:
				_localctx = new NgIfDirectiveLabelContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(908);
				match(NG_IF);
				setState(909);
				match(ASSIGN);
				setState(910);
				match(STRING_CONTENT);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
	 
		public TypeContext() { }
		public void copyFrom(TypeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumberTypeLabelContext extends TypeContext {
		public TerminalNode NUMBER() { return getToken(HTMLParser.NUMBER, 0); }
		public NumberTypeLabelContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterNumberTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitNumberTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitNumberTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringTypeLabelContext extends TypeContext {
		public TerminalNode STRING() { return getToken(HTMLParser.STRING, 0); }
		public StringTypeLabelContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterStringTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitStringTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitStringTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayGenericTypeLabelContext extends TypeContext {
		public TerminalNode ARRAY() { return getToken(HTMLParser.ARRAY, 0); }
		public TerminalNode OPEN_TAG() { return getToken(HTMLParser.OPEN_TAG, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode CLOUSE_TAG() { return getToken(HTMLParser.CLOUSE_TAG, 0); }
		public ArrayGenericTypeLabelContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterArrayGenericTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitArrayGenericTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitArrayGenericTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TupleTypeLabelContext extends TypeContext {
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public TupleTypeLabelContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterTupleTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitTupleTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitTupleTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AnyTypeLabelContext extends TypeContext {
		public TerminalNode ANY() { return getToken(HTMLParser.ANY, 0); }
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public AnyTypeLabelContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAnyTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAnyTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAnyTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierTypeLabelContext extends TypeContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public IdentifierTypeLabelContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterIdentifierTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitIdentifierTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitIdentifierTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BooleanTypeLabelContext extends TypeContext {
		public TerminalNode BOOLEAN() { return getToken(HTMLParser.BOOLEAN, 0); }
		public BooleanTypeLabelContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterBooleanTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitBooleanTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitBooleanTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EnumTypeLabelContext extends TypeContext {
		public TerminalNode ENUM() { return getToken(HTMLParser.ENUM, 0); }
		public EnumTypeLabelContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterEnumTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitEnumTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitEnumTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VoidTypeLabelContext extends TypeContext {
		public TerminalNode VOID() { return getToken(HTMLParser.VOID, 0); }
		public VoidTypeLabelContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterVoidTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitVoidTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitVoidTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumberArrayTypeLabelContext extends TypeContext {
		public TerminalNode NUMBER() { return getToken(HTMLParser.NUMBER, 0); }
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public NumberArrayTypeLabelContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterNumberArrayTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitNumberArrayTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitNumberArrayTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_type);
		int _la;
		try {
			setState(943);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,117,_ctx) ) {
			case 1:
				_localctx = new NumberTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(913);
				match(NUMBER);
				}
				break;
			case 2:
				_localctx = new NumberArrayTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(914);
				match(NUMBER);
				setState(915);
				match(LBRACKET);
				setState(916);
				match(RBRACKET);
				}
				break;
			case 3:
				_localctx = new StringTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(917);
				match(STRING);
				}
				break;
			case 4:
				_localctx = new BooleanTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(918);
				match(BOOLEAN);
				}
				break;
			case 5:
				_localctx = new ArrayGenericTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(919);
				match(ARRAY);
				setState(920);
				match(OPEN_TAG);
				setState(921);
				type();
				setState(922);
				match(CLOUSE_TAG);
				}
				break;
			case 6:
				_localctx = new TupleTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(924);
				match(LBRACKET);
				setState(925);
				type();
				setState(930);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(926);
					match(COMMA);
					setState(927);
					type();
					}
					}
					setState(932);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(933);
				match(RBRACKET);
				}
				break;
			case 7:
				_localctx = new EnumTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(935);
				match(ENUM);
				}
				break;
			case 8:
				_localctx = new AnyTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(936);
				match(ANY);
				setState(939);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,116,_ctx) ) {
				case 1:
					{
					setState(937);
					match(LBRACKET);
					setState(938);
					match(RBRACKET);
					}
					break;
				}
				}
				break;
			case 9:
				_localctx = new VoidTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(941);
				match(VOID);
				}
				break;
			case 10:
				_localctx = new IdentifierTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(942);
				match(IDENTIFIER);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentContext extends ParserRuleContext {
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
	 
		public AssignmentContext() { }
		public void copyFrom(AssignmentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentExpressionLabelContext extends AssignmentContext {
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public AssignmentExpressionLabelContext(AssignmentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAssignmentExpressionLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAssignmentExpressionLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAssignmentExpressionLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentAnyTypeLabelContext extends AssignmentContext {
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public List<Any_typeContext> any_type() {
			return getRuleContexts(Any_typeContext.class);
		}
		public Any_typeContext any_type(int i) {
			return getRuleContext(Any_typeContext.class,i);
		}
		public AssignmentAnyTypeLabelContext(AssignmentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAssignmentAnyTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAssignmentAnyTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAssignmentAnyTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_assignment);
		int _la;
		try {
			int _alt;
			setState(968);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,121,_ctx) ) {
			case 1:
				_localctx = new AssignmentExpressionLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(948);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==IDENTIFIER) {
					{
					{
					setState(945);
					match(IDENTIFIER);
					}
					}
					setState(950);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(951);
				match(ASSIGN);
				setState(952);
				expression(0);
				setState(953);
				match(SEMICOLON);
				}
				break;
			case 2:
				_localctx = new AssignmentAnyTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(958);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==IDENTIFIER) {
					{
					{
					setState(955);
					match(IDENTIFIER);
					}
					}
					setState(960);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(961);
				match(ASSIGN);
				setState(965);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,120,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(962);
						any_type();
						}
						} 
					}
					setState(967);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,120,_ctx);
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Any_typeContext extends ParserRuleContext {
		public Any_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_any_type; }
	 
		public Any_typeContext() { }
		public void copyFrom(Any_typeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AnyNumberLabelContext extends Any_typeContext {
		public TerminalNode NUMBER() { return getToken(HTMLParser.NUMBER, 0); }
		public AnyNumberLabelContext(Any_typeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAnyNumberLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAnyNumberLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAnyNumberLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AnyValueLabelContext extends Any_typeContext {
		public TerminalNode VALUE() { return getToken(HTMLParser.VALUE, 0); }
		public AnyValueLabelContext(Any_typeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAnyValueLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAnyValueLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAnyValueLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AnyIdentifierLabelContext extends Any_typeContext {
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public AnyIdentifierLabelContext(Any_typeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAnyIdentifierLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAnyIdentifierLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAnyIdentifierLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AnyColorCodeLabelContext extends Any_typeContext {
		public TerminalNode COLOR_CODE() { return getToken(HTMLParser.COLOR_CODE, 0); }
		public AnyColorCodeLabelContext(Any_typeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAnyColorCodeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAnyColorCodeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAnyColorCodeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AnyStringLabelContext extends Any_typeContext {
		public TerminalNode STRING() { return getToken(HTMLParser.STRING, 0); }
		public AnyStringLabelContext(Any_typeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAnyStringLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAnyStringLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAnyStringLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AnyAnyLabelContext extends Any_typeContext {
		public TerminalNode ANY() { return getToken(HTMLParser.ANY, 0); }
		public AnyAnyLabelContext(Any_typeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAnyAnyLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAnyAnyLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAnyAnyLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AnyArrayProductLabelContext extends Any_typeContext {
		public TerminalNode LBRACKET() { return getToken(HTMLParser.LBRACKET, 0); }
		public List<ProductContext> product() {
			return getRuleContexts(ProductContext.class);
		}
		public ProductContext product(int i) {
			return getRuleContext(ProductContext.class,i);
		}
		public TerminalNode RBRACKET() { return getToken(HTMLParser.RBRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public AnyArrayProductLabelContext(Any_typeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterAnyArrayProductLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitAnyArrayProductLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitAnyArrayProductLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Any_typeContext any_type() throws RecognitionException {
		Any_typeContext _localctx = new Any_typeContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_any_type);
		int _la;
		try {
			setState(992);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VALUE:
				_localctx = new AnyValueLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(970);
				match(VALUE);
				}
				break;
			case COLOR_CODE:
				_localctx = new AnyColorCodeLabelContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(971);
				match(COLOR_CODE);
				}
				break;
			case IDENTIFIER:
				_localctx = new AnyIdentifierLabelContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(972);
				match(IDENTIFIER);
				}
				break;
			case NUMBER:
				_localctx = new AnyNumberLabelContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(973);
				match(NUMBER);
				}
				break;
			case STRING:
				_localctx = new AnyStringLabelContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(974);
				match(STRING);
				}
				break;
			case ANY:
				_localctx = new AnyAnyLabelContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(975);
				match(ANY);
				}
				break;
			case LBRACKET:
				_localctx = new AnyArrayProductLabelContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(976);
				match(LBRACKET);
				setState(977);
				product();
				setState(987);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(978);
					match(COMMA);
					setState(982);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==LBRACE) {
						{
						{
						setState(979);
						product();
						}
						}
						setState(984);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
					}
					setState(989);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(990);
				match(RBRACKET);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProductContext extends ParserRuleContext {
		public ProductContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_product; }
	 
		public ProductContext() { }
		public void copyFrom(ProductContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ProductObjectLabelContext extends ProductContext {
		public TerminalNode LBRACE() { return getToken(HTMLParser.LBRACE, 0); }
		public List<TerminalNode> COLON() { return getTokens(HTMLParser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(HTMLParser.COLON, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public List<TerminalNode> STRING() { return getTokens(HTMLParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(HTMLParser.STRING, i);
		}
		public TerminalNode RBRACE() { return getToken(HTMLParser.RBRACE, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public List<TerminalNode> NUMBER() { return getTokens(HTMLParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(HTMLParser.NUMBER, i);
		}
		public ProductObjectLabelContext(ProductContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterProductObjectLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitProductObjectLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitProductObjectLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProductContext product() throws RecognitionException {
		ProductContext _localctx = new ProductContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_product);
		int _la;
		try {
			_localctx = new ProductObjectLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(994);
			match(LBRACE);
			setState(998);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENTIFIER) {
				{
				{
				setState(995);
				match(IDENTIFIER);
				}
				}
				setState(1000);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1001);
			match(COLON);
			setState(1005);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NUMBER) {
				{
				{
				setState(1002);
				match(NUMBER);
				}
				}
				setState(1007);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1008);
			match(COMMA);
			setState(1012);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENTIFIER) {
				{
				{
				setState(1009);
				match(IDENTIFIER);
				}
				}
				setState(1014);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1015);
			match(COLON);
			setState(1016);
			match(STRING);
			setState(1017);
			match(COMMA);
			setState(1021);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENTIFIER) {
				{
				{
				setState(1018);
				match(IDENTIFIER);
				}
				}
				setState(1023);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1024);
			match(COLON);
			setState(1025);
			match(STRING);
			setState(1026);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectCreationContext extends ParserRuleContext {
		public ObjectCreationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectCreation; }
	 
		public ObjectCreationContext() { }
		public void copyFrom(ObjectCreationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectCreationLabelContext extends ObjectCreationContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(HTMLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(HTMLParser.IDENTIFIER, i);
		}
		public TerminalNode ASSIGN() { return getToken(HTMLParser.ASSIGN, 0); }
		public TerminalNode NEW() { return getToken(HTMLParser.NEW, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(HTMLParser.SEMICOLON, 0); }
		public TerminalNode LET() { return getToken(HTMLParser.LET, 0); }
		public TerminalNode CONST() { return getToken(HTMLParser.CONST, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(HTMLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(HTMLParser.COMMA, i);
		}
		public ObjectCreationLabelContext(ObjectCreationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterObjectCreationLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitObjectCreationLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitObjectCreationLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectCreationContext objectCreation() throws RecognitionException {
		ObjectCreationContext _localctx = new ObjectCreationContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_objectCreation);
		int _la;
		try {
			_localctx = new ObjectCreationLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1028);
			_la = _input.LA(1);
			if ( !(_la==LET || _la==CONST) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(1029);
			match(IDENTIFIER);
			setState(1030);
			match(ASSIGN);
			setState(1031);
			match(NEW);
			setState(1032);
			match(IDENTIFIER);
			setState(1033);
			match(LPAREN);
			setState(1042);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1733659082297966592L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40370197L) != 0)) {
				{
				setState(1034);
				expression(0);
				setState(1039);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(1035);
					match(COMMA);
					setState(1036);
					expression(0);
					}
					}
					setState(1041);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(1044);
			match(RPAREN);
			setState(1045);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SpreadElementContext extends ParserRuleContext {
		public SpreadElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_spreadElement; }
	 
		public SpreadElementContext() { }
		public void copyFrom(SpreadElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SpreadElementLabelContext extends SpreadElementContext {
		public TerminalNode ELLIPSIS() { return getToken(HTMLParser.ELLIPSIS, 0); }
		public TerminalNode IDENTIFIER() { return getToken(HTMLParser.IDENTIFIER, 0); }
		public SpreadElementLabelContext(SpreadElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterSpreadElementLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitSpreadElementLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitSpreadElementLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SpreadElementContext spreadElement() throws RecognitionException {
		SpreadElementContext _localctx = new SpreadElementContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_spreadElement);
		try {
			_localctx = new SpreadElementLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1047);
			match(ELLIPSIS);
			setState(1048);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends ParserRuleContext {
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
	 
		public IfStatementContext() { }
		public void copyFrom(IfStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementLabelContext extends IfStatementContext {
		public TerminalNode IF() { return getToken(HTMLParser.IF, 0); }
		public TerminalNode LPAREN() { return getToken(HTMLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(HTMLParser.RPAREN, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> LBRACE() { return getTokens(HTMLParser.LBRACE); }
		public TerminalNode LBRACE(int i) {
			return getToken(HTMLParser.LBRACE, i);
		}
		public List<TerminalNode> RBRACE() { return getTokens(HTMLParser.RBRACE); }
		public TerminalNode RBRACE(int i) {
			return getToken(HTMLParser.RBRACE, i);
		}
		public TerminalNode ELSE() { return getToken(HTMLParser.ELSE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public List<ReturnStatementContext> returnStatement() {
			return getRuleContexts(ReturnStatementContext.class);
		}
		public ReturnStatementContext returnStatement(int i) {
			return getRuleContext(ReturnStatementContext.class,i);
		}
		public IfStatementLabelContext(IfStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).enterIfStatementLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLParserListener ) ((HTMLParserListener)listener).exitIfStatementLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLParserVisitor ) return ((HTMLParserVisitor<? extends T>)visitor).visitIfStatementLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_ifStatement);
		int _la;
		try {
			_localctx = new IfStatementLabelContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1050);
			match(IF);
			setState(1051);
			match(LPAREN);
			setState(1055);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1733659082297966592L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40370197L) != 0)) {
				{
				{
				setState(1052);
				expression(0);
				}
				}
				setState(1057);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1058);
			match(RPAREN);
			setState(1068);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,134,_ctx) ) {
			case 1:
				{
				setState(1059);
				match(LBRACE);
				setState(1064);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1891300497671848256L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 40445013L) != 0)) {
					{
					setState(1062);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,132,_ctx) ) {
					case 1:
						{
						setState(1060);
						statement();
						}
						break;
					case 2:
						{
						setState(1061);
						returnStatement();
						}
						break;
					}
					}
					setState(1066);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1067);
				match(RBRACE);
				}
				break;
			}
			setState(1075);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(1070);
				match(ELSE);
				setState(1071);
				match(LBRACE);
				setState(1072);
				statement();
				setState(1073);
				match(RBRACE);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 37:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 4);
		case 1:
			return precpred(_ctx, 6);
		case 2:
			return precpred(_ctx, 5);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001b\u0436\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u00024\u00074\u0001\u0000\u0004\u0000l\b\u0000"+
		"\u000b\u0000\f\u0000m\u0003\u0000p\b\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001\u008a\b\u0001\u0001"+
		"\u0002\u0001\u0002\u0003\u0002\u008e\b\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0005\u0003\u0095\b\u0003\n\u0003\f\u0003"+
		"\u0098\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0003\u0004\u00a1\b\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00a9\b\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00af\b\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00b5\b\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004"+
		"\u00bc\b\u0004\n\u0004\f\u0004\u00bf\t\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0003\u0004\u00c4\b\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0003\u0004\u00cb\b\u0004\u0005\u0004\u00cd\b\u0004"+
		"\n\u0004\f\u0004\u00d0\t\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00d4"+
		"\b\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00da"+
		"\b\u0004\u0003\u0004\u00dc\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0005\u0006\u00ea\b\u0006\n\u0006"+
		"\f\u0006\u00ed\t\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u00f1\b\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u00f7\b\u0007"+
		"\n\u0007\f\u0007\u00fa\t\u0007\u0001\u0007\u0003\u0007\u00fd\b\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u0104"+
		"\b\u0007\n\u0007\f\u0007\u0107\t\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0005\u0007\u010c\b\u0007\n\u0007\f\u0007\u010f\t\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0003\u0007\u0114\b\u0007\u0001\b\u0001\b\u0001\b\u0005"+
		"\b\u0119\b\b\n\b\f\b\u011c\t\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\b"+
		"\u0122\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005"+
		"\t\u012b\b\t\n\t\f\t\u012e\t\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t"+
		"\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u0144\b\t\u0001"+
		"\n\u0001\n\u0005\n\u0148\b\n\n\n\f\n\u014b\t\n\u0001\n\u0001\n\u0004\n"+
		"\u014f\b\n\u000b\n\f\n\u0150\u0003\n\u0153\b\n\u0001\u000b\u0001\u000b"+
		"\u0003\u000b\u0157\b\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u015b\b"+
		"\u000b\n\u000b\f\u000b\u015e\t\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u0167\b\u000b"+
		"\n\u000b\f\u000b\u016a\t\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u016e"+
		"\b\u000b\u0001\f\u0001\f\u0001\f\u0005\f\u0173\b\f\n\f\f\f\u0176\t\f\u0001"+
		"\f\u0003\f\u0179\b\f\u0001\f\u0001\f\u0001\f\u0003\f\u017e\b\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u0186\b\f\u0003\f\u0188"+
		"\b\f\u0001\f\u0003\f\u018b\b\f\u0001\r\u0001\r\u0001\r\u0005\r\u0190\b"+
		"\r\n\r\f\r\u0193\t\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u019d\b\u000e\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u01a4"+
		"\b\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u01b0"+
		"\b\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u01b4\b\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0003\u0010\u01b9\b\u0010\u0001\u0011\u0003\u0011"+
		"\u01bc\b\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u01c0\b\u0011\u0001"+
		"\u0011\u0003\u0011\u01c3\b\u0011\u0001\u0011\u0003\u0011\u01c6\b\u0011"+
		"\u0001\u0011\u0003\u0011\u01c9\b\u0011\u0001\u0011\u0003\u0011\u01cc\b"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u01dc\b\u0011\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u01f6"+
		"\b\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0005\u0015\u0205\b\u0015\n\u0015\f\u0015\u0208\t\u0015"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0003\u0017\u0212\b\u0017\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0005\u0017\u0218\b\u0017\n\u0017\f\u0017\u021b"+
		"\t\u0017\u0003\u0017\u021d\b\u0017\u0001\u0017\u0001\u0017\u0005\u0017"+
		"\u0221\b\u0017\n\u0017\f\u0017\u0224\t\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u022b\b\u0018\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0005\u0019\u0236\b\u0019\n\u0019\f\u0019\u0239\t\u0019"+
		"\u0003\u0019\u023b\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u001a"+
		"\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0001\u001b"+
		"\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b"+
		"\u0001\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0005\u001c\u0255\b\u001c\n\u001c\f\u001c\u0258"+
		"\t\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u025e"+
		"\b\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u0263\b\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u0269\b\u001d"+
		"\u0001\u001d\u0003\u001d\u026c\b\u001d\u0001\u001d\u0003\u001d\u026f\b"+
		"\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u0273\b\u001d\u0001\u001d\u0001"+
		"\u001d\u0003\u001d\u0277\b\u001d\u0001\u001d\u0003\u001d\u027a\b\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u027f\b\u001d\u0001\u001d"+
		"\u0003\u001d\u0282\b\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d"+
		"\u0287\b\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d"+
		"\u028d\b\u001d\u0003\u001d\u028f\b\u001d\u0001\u001e\u0001\u001e\u0001"+
		"\u001e\u0005\u001e\u0294\b\u001e\n\u001e\f\u001e\u0297\t\u001e\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0003\u001f\u029c\b\u001f\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0003\u001f\u02a2\b\u001f\u0001\u001f\u0001\u001f"+
		"\u0005\u001f\u02a6\b\u001f\n\u001f\f\u001f\u02a9\t\u001f\u0003\u001f\u02ab"+
		"\b\u001f\u0001\u001f\u0001\u001f\u0003\u001f\u02af\b\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0005\u001f"+
		"\u02b7\b\u001f\n\u001f\f\u001f\u02ba\t\u001f\u0003\u001f\u02bc\b\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0003\u001f\u02c1\b\u001f\u0001 "+
		"\u0001 \u0001 \u0003 \u02c6\b \u0001 \u0001 \u0001 \u0001!\u0001!\u0001"+
		"!\u0001!\u0003!\u02cf\b!\u0001!\u0001!\u0001!\u0001!\u0005!\u02d5\b!\n"+
		"!\f!\u02d8\t!\u0001!\u0001!\u0003!\u02dc\b!\u0001\"\u0001\"\u0003\"\u02e0"+
		"\b\"\u0001\"\u0001\"\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#"+
		"\u0001#\u0001$\u0001$\u0001$\u0001%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0003%\u0302\b%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0003%\u030c\b%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0005%\u0313\b%\n%\f%\u0316\t%\u0001&\u0001&\u0005&\u031a\b&\n&\f&\u031d"+
		"\t&\u0001&\u0001&\u0001\'\u0001\'\u0001\'\u0004\'\u0324\b\'\u000b\'\f"+
		"\'\u0325\u0001\'\u0001\'\u0001\'\u0001\'\u0003\'\u032c\b\'\u0001(\u0001"+
		"(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0003(\u0337\b(\u0001"+
		")\u0001)\u0001)\u0001)\u0005)\u033d\b)\n)\f)\u0340\t)\u0001)\u0001)\u0003"+
		")\u0344\b)\u0001*\u0001*\u0001*\u0001*\u0001*\u0001*\u0001*\u0003*\u034d"+
		"\b*\u0001+\u0001+\u0001+\u0001+\u0005+\u0353\b+\n+\f+\u0356\t+\u0003+"+
		"\u0358\b+\u0001+\u0001+\u0001+\u0001+\u0001+\u0005+\u035f\b+\n+\f+\u0362"+
		"\t+\u0003+\u0364\b+\u0001+\u0001+\u0001+\u0001+\u0001+\u0003+\u036b\b"+
		"+\u0001+\u0001+\u0001+\u0001+\u0003+\u0371\b+\u0001+\u0003+\u0374\b+\u0005"+
		"+\u0376\b+\n+\f+\u0379\t+\u0001+\u0001+\u0003+\u037d\b+\u0001,\u0001,"+
		"\u0001,\u0001,\u0005,\u0383\b,\n,\f,\u0386\t,\u0001,\u0001,\u0001-\u0001"+
		"-\u0001-\u0001-\u0001-\u0001-\u0003-\u0390\b-\u0001.\u0001.\u0001.\u0001"+
		".\u0001.\u0001.\u0001.\u0001.\u0001.\u0001.\u0001.\u0001.\u0001.\u0001"+
		".\u0001.\u0005.\u03a1\b.\n.\f.\u03a4\t.\u0001.\u0001.\u0001.\u0001.\u0001"+
		".\u0001.\u0003.\u03ac\b.\u0001.\u0001.\u0003.\u03b0\b.\u0001/\u0005/\u03b3"+
		"\b/\n/\f/\u03b6\t/\u0001/\u0001/\u0001/\u0001/\u0001/\u0005/\u03bd\b/"+
		"\n/\f/\u03c0\t/\u0001/\u0001/\u0005/\u03c4\b/\n/\f/\u03c7\t/\u0003/\u03c9"+
		"\b/\u00010\u00010\u00010\u00010\u00010\u00010\u00010\u00010\u00010\u0001"+
		"0\u00050\u03d5\b0\n0\f0\u03d8\t0\u00050\u03da\b0\n0\f0\u03dd\t0\u0001"+
		"0\u00010\u00030\u03e1\b0\u00011\u00011\u00051\u03e5\b1\n1\f1\u03e8\t1"+
		"\u00011\u00011\u00051\u03ec\b1\n1\f1\u03ef\t1\u00011\u00011\u00051\u03f3"+
		"\b1\n1\f1\u03f6\t1\u00011\u00011\u00011\u00011\u00051\u03fc\b1\n1\f1\u03ff"+
		"\t1\u00011\u00011\u00011\u00011\u00012\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00012\u00012\u00052\u040e\b2\n2\f2\u0411\t2\u00032\u0413\b2"+
		"\u00012\u00012\u00012\u00013\u00013\u00013\u00014\u00014\u00014\u0005"+
		"4\u041e\b4\n4\f4\u0421\t4\u00014\u00014\u00014\u00014\u00054\u0427\b4"+
		"\n4\f4\u042a\t4\u00014\u00034\u042d\b4\u00014\u00014\u00014\u00014\u0001"+
		"4\u00034\u0434\b4\u00014\u0001\u012c\u0001J5\u0000\u0002\u0004\u0006\b"+
		"\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02"+
		"468:<>@BDFHJLNPRTVXZ\\^`bdfh\u0000\n\u0001\u0000\'(\u0002\u0000??AA\u0002"+
		"\u0000\u001d\u001d]]\u0004\u0000\u0006\u0006\u001a\u001a))]]\u0003\u0000"+
		"\u000b\u000b\u0012\u0012]]\u0004\u0000\u001c\u001d##++33\u0002\u0000&"+
		"&03\u0001\u0000BC\u0002\u0000\'(ZZ\u0002\u0000&&33\u04d6\u0000o\u0001"+
		"\u0000\u0000\u0000\u0002\u0089\u0001\u0000\u0000\u0000\u0004\u008d\u0001"+
		"\u0000\u0000\u0000\u0006\u008f\u0001\u0000\u0000\u0000\b\u00db\u0001\u0000"+
		"\u0000\u0000\n\u00dd\u0001\u0000\u0000\u0000\f\u00f0\u0001\u0000\u0000"+
		"\u0000\u000e\u0113\u0001\u0000\u0000\u0000\u0010\u0121\u0001\u0000\u0000"+
		"\u0000\u0012\u0143\u0001\u0000\u0000\u0000\u0014\u0152\u0001\u0000\u0000"+
		"\u0000\u0016\u016d\u0001\u0000\u0000\u0000\u0018\u016f\u0001\u0000\u0000"+
		"\u0000\u001a\u018c\u0001\u0000\u0000\u0000\u001c\u019c\u0001\u0000\u0000"+
		"\u0000\u001e\u019e\u0001\u0000\u0000\u0000 \u01b8\u0001\u0000\u0000\u0000"+
		"\"\u01db\u0001\u0000\u0000\u0000$\u01dd\u0001\u0000\u0000\u0000&\u01ec"+
		"\u0001\u0000\u0000\u0000(\u01fb\u0001\u0000\u0000\u0000*\u0201\u0001\u0000"+
		"\u0000\u0000,\u0209\u0001\u0000\u0000\u0000.\u020d\u0001\u0000\u0000\u0000"+
		"0\u022a\u0001\u0000\u0000\u00002\u022c\u0001\u0000\u0000\u00004\u023f"+
		"\u0001\u0000\u0000\u00006\u0243\u0001\u0000\u0000\u00008\u024d\u0001\u0000"+
		"\u0000\u0000:\u028e\u0001\u0000\u0000\u0000<\u0290\u0001\u0000\u0000\u0000"+
		">\u02c0\u0001\u0000\u0000\u0000@\u02c2\u0001\u0000\u0000\u0000B\u02ca"+
		"\u0001\u0000\u0000\u0000D\u02dd\u0001\u0000\u0000\u0000F\u02e3\u0001\u0000"+
		"\u0000\u0000H\u02eb\u0001\u0000\u0000\u0000J\u0301\u0001\u0000\u0000\u0000"+
		"L\u0317\u0001\u0000\u0000\u0000N\u0320\u0001\u0000\u0000\u0000P\u032d"+
		"\u0001\u0000\u0000\u0000R\u0338\u0001\u0000\u0000\u0000T\u0345\u0001\u0000"+
		"\u0000\u0000V\u037c\u0001\u0000\u0000\u0000X\u037e\u0001\u0000\u0000\u0000"+
		"Z\u038f\u0001\u0000\u0000\u0000\\\u03af\u0001\u0000\u0000\u0000^\u03c8"+
		"\u0001\u0000\u0000\u0000`\u03e0\u0001\u0000\u0000\u0000b\u03e2\u0001\u0000"+
		"\u0000\u0000d\u0404\u0001\u0000\u0000\u0000f\u0417\u0001\u0000\u0000\u0000"+
		"h\u041a\u0001\u0000\u0000\u0000jl\u0003\u0002\u0001\u0000kj\u0001\u0000"+
		"\u0000\u0000lm\u0001\u0000\u0000\u0000mk\u0001\u0000\u0000\u0000mn\u0001"+
		"\u0000\u0000\u0000np\u0001\u0000\u0000\u0000ok\u0001\u0000\u0000\u0000"+
		"op\u0001\u0000\u0000\u0000pq\u0001\u0000\u0000\u0000qr\u0005\u0000\u0000"+
		"\u0001r\u0001\u0001\u0000\u0000\u0000s\u008a\u0003\u0004\u0002\u0000t"+
		"\u008a\u0003\f\u0006\u0000u\u008a\u0003\u0014\n\u0000v\u008a\u0003\"\u0011"+
		"\u0000w\u008a\u0003\u001e\u000f\u0000x\u008a\u0003 \u0010\u0000y\u008a"+
		"\u0003:\u001d\u0000z\u008a\u0003.\u0017\u0000{\u008a\u00034\u001a\u0000"+
		"|\u008a\u0003d2\u0000}\u008a\u0003(\u0014\u0000~\u008a\u0003B!\u0000\u007f"+
		"\u008a\u0003H$\u0000\u0080\u008a\u0003D\"\u0000\u0081\u008a\u0003F#\u0000"+
		"\u0082\u008a\u00032\u0019\u0000\u0083\u008a\u00036\u001b\u0000\u0084\u008a"+
		"\u0003>\u001f\u0000\u0085\u008a\u0003^/\u0000\u0086\u008a\u0003P(\u0000"+
		"\u0087\u008a\u0003N\'\u0000\u0088\u008a\u0003h4\u0000\u0089s\u0001\u0000"+
		"\u0000\u0000\u0089t\u0001\u0000\u0000\u0000\u0089u\u0001\u0000\u0000\u0000"+
		"\u0089v\u0001\u0000\u0000\u0000\u0089w\u0001\u0000\u0000\u0000\u0089x"+
		"\u0001\u0000\u0000\u0000\u0089y\u0001\u0000\u0000\u0000\u0089z\u0001\u0000"+
		"\u0000\u0000\u0089{\u0001\u0000\u0000\u0000\u0089|\u0001\u0000\u0000\u0000"+
		"\u0089}\u0001\u0000\u0000\u0000\u0089~\u0001\u0000\u0000\u0000\u0089\u007f"+
		"\u0001\u0000\u0000\u0000\u0089\u0080\u0001\u0000\u0000\u0000\u0089\u0081"+
		"\u0001\u0000\u0000\u0000\u0089\u0082\u0001\u0000\u0000\u0000\u0089\u0083"+
		"\u0001\u0000\u0000\u0000\u0089\u0084\u0001\u0000\u0000\u0000\u0089\u0085"+
		"\u0001\u0000\u0000\u0000\u0089\u0086\u0001\u0000\u0000\u0000\u0089\u0087"+
		"\u0001\u0000\u0000\u0000\u0089\u0088\u0001\u0000\u0000\u0000\u008a\u0003"+
		"\u0001\u0000\u0000\u0000\u008b\u008e\u0003\n\u0005\u0000\u008c\u008e\u0003"+
		"\u0006\u0003\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008d\u008c\u0001"+
		"\u0000\u0000\u0000\u008e\u0005\u0001\u0000\u0000\u0000\u008f\u0090\u0005"+
		"<\u0000\u0000\u0090\u0091\u0005\u000b\u0000\u0000\u0091\u0092\u0005H\u0000"+
		"\u0000\u0092\u0096\u0005F\u0000\u0000\u0093\u0095\u0003\b\u0004\u0000"+
		"\u0094\u0093\u0001\u0000\u0000\u0000\u0095\u0098\u0001\u0000\u0000\u0000"+
		"\u0096\u0094\u0001\u0000\u0000\u0000\u0096\u0097\u0001\u0000\u0000\u0000"+
		"\u0097\u0099\u0001\u0000\u0000\u0000\u0098\u0096\u0001\u0000\u0000\u0000"+
		"\u0099\u009a\u0005G\u0000\u0000\u009a\u009b\u0005I\u0000\u0000\u009b\u0007"+
		"\u0001\u0000\u0000\u0000\u009c\u009d\u0005\f\u0000\u0000\u009d\u009e\u0005"+
		"A\u0000\u0000\u009e\u00a0\u0005Y\u0000\u0000\u009f\u00a1\u0005C\u0000"+
		"\u0000\u00a0\u009f\u0001\u0000\u0000\u0000\u00a0\u00a1\u0001\u0000\u0000"+
		"\u0000\u00a1\u00dc\u0001\u0000\u0000\u0000\u00a2\u00a3\u0005\u000e\u0000"+
		"\u0000\u00a3\u00a4\u0005A\u0000\u0000\u00a4\u00a5\u0005L\u0000\u0000\u00a5"+
		"\u00a6\u0003\f\u0006\u0000\u00a6\u00a8\u0005L\u0000\u0000\u00a7\u00a9"+
		"\u0005C\u0000\u0000\u00a8\u00a7\u0001\u0000\u0000\u0000\u00a8\u00a9\u0001"+
		"\u0000\u0000\u0000\u00a9\u00dc\u0001\u0000\u0000\u0000\u00aa\u00ab\u0005"+
		"\r\u0000\u0000\u00ab\u00ac\u0005A\u0000\u0000\u00ac\u00ae\u0005Y\u0000"+
		"\u0000\u00ad\u00af\u0005C\u0000\u0000\u00ae\u00ad\u0001\u0000\u0000\u0000"+
		"\u00ae\u00af\u0001\u0000\u0000\u0000\u00af\u00dc\u0001\u0000\u0000\u0000"+
		"\u00b0\u00b1\u0005\u000f\u0000\u0000\u00b1\u00b2\u0005A\u0000\u0000\u00b2"+
		"\u00b4\u0003V+\u0000\u00b3\u00b5\u0005C\u0000\u0000\u00b4\u00b3\u0001"+
		"\u0000\u0000\u0000\u00b4\u00b5\u0001\u0000\u0000\u0000\u00b5\u00dc\u0001"+
		"\u0000\u0000\u0000\u00b6\u00b7\u0005\u0010\u0000\u0000\u00b7\u00b8\u0005"+
		"A\u0000\u0000\u00b8\u00b9\u0005D\u0000\u0000\u00b9\u00bd\u0005L\u0000"+
		"\u0000\u00ba\u00bc\u0003\u0014\n\u0000\u00bb\u00ba\u0001\u0000\u0000\u0000"+
		"\u00bc\u00bf\u0001\u0000\u0000\u0000\u00bd\u00bb\u0001\u0000\u0000\u0000"+
		"\u00bd\u00be\u0001\u0000\u0000\u0000\u00be\u00c0\u0001\u0000\u0000\u0000"+
		"\u00bf\u00bd\u0001\u0000\u0000\u0000\u00c0\u00c1\u0005L\u0000\u0000\u00c1"+
		"\u00c3\u0005E\u0000\u0000\u00c2\u00c4\u0005C\u0000\u0000\u00c3\u00c2\u0001"+
		"\u0000\u0000\u0000\u00c3\u00c4\u0001\u0000\u0000\u0000\u00c4\u00dc\u0001"+
		"\u0000\u0000\u0000\u00c5\u00c6\u00056\u0000\u0000\u00c6\u00c7\u0005A\u0000"+
		"\u0000\u00c7\u00ce\u0005D\u0000\u0000\u00c8\u00ca\u0005]\u0000\u0000\u00c9"+
		"\u00cb\u0005C\u0000\u0000\u00ca\u00c9\u0001\u0000\u0000\u0000\u00ca\u00cb"+
		"\u0001\u0000\u0000\u0000\u00cb\u00cd\u0001\u0000\u0000\u0000\u00cc\u00c8"+
		"\u0001\u0000\u0000\u0000\u00cd\u00d0\u0001\u0000\u0000\u0000\u00ce\u00cc"+
		"\u0001\u0000\u0000\u0000\u00ce\u00cf\u0001\u0000\u0000\u0000\u00cf\u00d1"+
		"\u0001\u0000\u0000\u0000\u00d0\u00ce\u0001\u0000\u0000\u0000\u00d1\u00d3"+
		"\u0005E\u0000\u0000\u00d2\u00d4\u0005C\u0000\u0000\u00d3\u00d2\u0001\u0000"+
		"\u0000\u0000\u00d3\u00d4\u0001\u0000\u0000\u0000\u00d4\u00dc\u0001\u0000"+
		"\u0000\u0000\u00d5\u00d6\u0005\u0011\u0000\u0000\u00d6\u00d7\u0005A\u0000"+
		"\u0000\u00d7\u00d9\u0007\u0000\u0000\u0000\u00d8\u00da\u0005C\u0000\u0000"+
		"\u00d9\u00d8\u0001\u0000\u0000\u0000\u00d9\u00da\u0001\u0000\u0000\u0000"+
		"\u00da\u00dc\u0001\u0000\u0000\u0000\u00db\u009c\u0001\u0000\u0000\u0000"+
		"\u00db\u00a2\u0001\u0000\u0000\u0000\u00db\u00aa\u0001\u0000\u0000\u0000"+
		"\u00db\u00b0\u0001\u0000\u0000\u0000\u00db\u00b6\u0001\u0000\u0000\u0000"+
		"\u00db\u00c5\u0001\u0000\u0000\u0000\u00db\u00d5\u0001\u0000\u0000\u0000"+
		"\u00dc\t\u0001\u0000\u0000\u0000\u00dd\u00de\u0005<\u0000\u0000\u00de"+
		"\u00df\u0005\u0012\u0000\u0000\u00df\u00e0\u0005H\u0000\u0000\u00e0\u00e1"+
		"\u0005F\u0000\u0000\u00e1\u00e2\u0005\u0015\u0000\u0000\u00e2\u00e3\u0005"+
		"A\u0000\u0000\u00e3\u00e4\u0005Y\u0000\u0000\u00e4\u00e5\u0005G\u0000"+
		"\u0000\u00e5\u00e6\u0005I\u0000\u0000\u00e6\u000b\u0001\u0000\u0000\u0000"+
		"\u00e7\u00eb\u0005\u0016\u0000\u0000\u00e8\u00ea\u0003\u000e\u0007\u0000"+
		"\u00e9\u00e8\u0001\u0000\u0000\u0000\u00ea\u00ed\u0001\u0000\u0000\u0000"+
		"\u00eb\u00e9\u0001\u0000\u0000\u0000\u00eb\u00ec\u0001\u0000\u0000\u0000"+
		"\u00ec\u00ee\u0001\u0000\u0000\u0000\u00ed\u00eb\u0001\u0000\u0000\u0000"+
		"\u00ee\u00f1\u0005\u0017\u0000\u0000\u00ef\u00f1\u0003\u000e\u0007\u0000"+
		"\u00f0\u00e7\u0001\u0000\u0000\u0000\u00f0\u00ef\u0001\u0000\u0000\u0000"+
		"\u00f1\r\u0001\u0000\u0000\u0000\u00f2\u00f3\u0005N\u0000\u0000\u00f3"+
		"\u00f8\u0005\u0006\u0000\u0000\u00f4\u00f7\u0003\u0012\t\u0000\u00f5\u00f7"+
		"\u0003Z-\u0000\u00f6\u00f4\u0001\u0000\u0000\u0000\u00f6\u00f5\u0001\u0000"+
		"\u0000\u0000\u00f7\u00fa\u0001\u0000\u0000\u0000\u00f8\u00f6\u0001\u0000"+
		"\u0000\u0000\u00f8\u00f9\u0001\u0000\u0000\u0000\u00f9\u00fc\u0001\u0000"+
		"\u0000\u0000\u00fa\u00f8\u0001\u0000\u0000\u0000\u00fb\u00fd\u0005V\u0000"+
		"\u0000\u00fc\u00fb\u0001\u0000\u0000\u0000\u00fc\u00fd\u0001\u0000\u0000"+
		"\u0000\u00fd\u00fe\u0001\u0000\u0000\u0000\u00fe\u0114\u0005O\u0000\u0000"+
		"\u00ff\u0100\u0005N\u0000\u0000\u0100\u0105\u0005\u0006\u0000\u0000\u0101"+
		"\u0104\u0003\u0012\t\u0000\u0102\u0104\u0003Z-\u0000\u0103\u0101\u0001"+
		"\u0000\u0000\u0000\u0103\u0102\u0001\u0000\u0000\u0000\u0104\u0107\u0001"+
		"\u0000\u0000\u0000\u0105\u0103\u0001\u0000\u0000\u0000\u0105\u0106\u0001"+
		"\u0000\u0000\u0000\u0106\u0108\u0001\u0000\u0000\u0000\u0107\u0105\u0001"+
		"\u0000\u0000\u0000\u0108\u010d\u0005O\u0000\u0000\u0109\u010c\u0003\u000e"+
		"\u0007\u0000\u010a\u010c\u0003\u0010\b\u0000\u010b\u0109\u0001\u0000\u0000"+
		"\u0000\u010b\u010a\u0001\u0000\u0000\u0000\u010c\u010f\u0001\u0000\u0000"+
		"\u0000\u010d\u010b\u0001\u0000\u0000\u0000\u010d\u010e\u0001\u0000\u0000"+
		"\u0000\u010e\u0110\u0001\u0000\u0000\u0000\u010f\u010d\u0001\u0000\u0000"+
		"\u0000\u0110\u0111\u0005S\u0000\u0000\u0111\u0112\u0005\u0006\u0000\u0000"+
		"\u0112\u0114\u0005O\u0000\u0000\u0113\u00f2\u0001\u0000\u0000\u0000\u0113"+
		"\u00ff\u0001\u0000\u0000\u0000\u0114\u000f\u0001\u0000\u0000\u0000\u0115"+
		"\u011a\u0005\u0003\u0000\u0000\u0116\u0117\u0007\u0001\u0000\u0000\u0117"+
		"\u0119\u0005\u0003\u0000\u0000\u0118\u0116\u0001\u0000\u0000\u0000\u0119"+
		"\u011c\u0001\u0000\u0000\u0000\u011a\u0118\u0001\u0000\u0000\u0000\u011a"+
		"\u011b\u0001\u0000\u0000\u0000\u011b\u0122\u0001\u0000\u0000\u0000\u011c"+
		"\u011a\u0001\u0000\u0000\u0000\u011d\u0122\u0005Y\u0000\u0000\u011e\u0122"+
		"\u0005]\u0000\u0000\u011f\u0120\u0005]\u0000\u0000\u0120\u0122\u0005A"+
		"\u0000\u0000\u0121\u0115\u0001\u0000\u0000\u0000\u0121\u011d\u0001\u0000"+
		"\u0000\u0000\u0121\u011e\u0001\u0000\u0000\u0000\u0121\u011f\u0001\u0000"+
		"\u0000\u0000\u0122\u0011\u0001\u0000\u0000\u0000\u0123\u0124\u0007\u0002"+
		"\u0000\u0000\u0124\u0125\u0005J\u0000\u0000\u0125\u0144\u0005Y\u0000\u0000"+
		"\u0126\u0127\u0005]\u0000\u0000\u0127\u0128\u0005J\u0000\u0000\u0128\u012c"+
		"\u0005K\u0000\u0000\u0129\u012b\t\u0000\u0000\u0000\u012a\u0129\u0001"+
		"\u0000\u0000\u0000\u012b\u012e\u0001\u0000\u0000\u0000\u012c\u012d\u0001"+
		"\u0000\u0000\u0000\u012c\u012a\u0001\u0000\u0000\u0000\u012d\u012f\u0001"+
		"\u0000\u0000\u0000\u012e\u012c\u0001\u0000\u0000\u0000\u012f\u0144\u0005"+
		"K\u0000\u0000\u0130\u0131\u0005D\u0000\u0000\u0131\u0132\u0005]\u0000"+
		"\u0000\u0132\u0133\u0005E\u0000\u0000\u0133\u0134\u0005J\u0000\u0000\u0134"+
		"\u0144\u0005Y\u0000\u0000\u0135\u0136\u0005H\u0000\u0000\u0136\u0137\u0005"+
		"]\u0000\u0000\u0137\u0138\u0005I\u0000\u0000\u0138\u0139\u0005J\u0000"+
		"\u0000\u0139\u0144\u0005Y\u0000\u0000\u013a\u013b\u0005D\u0000\u0000\u013b"+
		"\u013c\u0005H\u0000\u0000\u013c\u013d\u0005]\u0000\u0000\u013d\u013e\u0005"+
		"I\u0000\u0000\u013e\u013f\u0005E\u0000\u0000\u013f\u0140\u0005J\u0000"+
		"\u0000\u0140\u0144\u0005Y\u0000\u0000\u0141\u0142\u0005]\u0000\u0000\u0142"+
		"\u0144\u0005A\u0000\u0000\u0143\u0123\u0001\u0000\u0000\u0000\u0143\u0126"+
		"\u0001\u0000\u0000\u0000\u0143\u0130\u0001\u0000\u0000\u0000\u0143\u0135"+
		"\u0001\u0000\u0000\u0000\u0143\u013a\u0001\u0000\u0000\u0000\u0143\u0141"+
		"\u0001\u0000\u0000\u0000\u0144\u0013\u0001\u0000\u0000\u0000\u0145\u0149"+
		"\u0005\u0018\u0000\u0000\u0146\u0148\u0003\u0016\u000b\u0000\u0147\u0146"+
		"\u0001\u0000\u0000\u0000\u0148\u014b\u0001\u0000\u0000\u0000\u0149\u0147"+
		"\u0001\u0000\u0000\u0000\u0149\u014a\u0001\u0000\u0000\u0000\u014a\u014c"+
		"\u0001\u0000\u0000\u0000\u014b\u0149\u0001\u0000\u0000\u0000\u014c\u0153"+
		"\u0005\u001b\u0000\u0000\u014d\u014f\u0003\u0016\u000b\u0000\u014e\u014d"+
		"\u0001\u0000\u0000\u0000\u014f\u0150\u0001\u0000\u0000\u0000\u0150\u014e"+
		"\u0001\u0000\u0000\u0000\u0150\u0151\u0001\u0000\u0000\u0000\u0151\u0153"+
		"\u0001\u0000\u0000\u0000\u0152\u0145\u0001\u0000\u0000\u0000\u0152\u014e"+
		"\u0001\u0000\u0000\u0000\u0153\u0015\u0001\u0000\u0000\u0000\u0154\u0156"+
		"\u0003\u001a\r\u0000\u0155\u0157\u0005\u0006\u0000\u0000\u0156\u0155\u0001"+
		"\u0000\u0000\u0000\u0156\u0157\u0001\u0000\u0000\u0000\u0157\u0158\u0001"+
		"\u0000\u0000\u0000\u0158\u015c\u0005F\u0000\u0000\u0159\u015b\u0003\u0018"+
		"\f\u0000\u015a\u0159\u0001\u0000\u0000\u0000\u015b\u015e\u0001\u0000\u0000"+
		"\u0000\u015c\u015a\u0001\u0000\u0000\u0000\u015c\u015d\u0001\u0000\u0000"+
		"\u0000\u015d\u015f\u0001\u0000\u0000\u0000\u015e\u015c\u0001\u0000\u0000"+
		"\u0000\u015f\u0160\u0005G\u0000\u0000\u0160\u016e\u0001\u0000\u0000\u0000"+
		"\u0161\u0162\u0003\u001a\r\u0000\u0162\u0163\u0005A\u0000\u0000\u0163"+
		"\u0164\u0005]\u0000\u0000\u0164\u0168\u0005F\u0000\u0000\u0165\u0167\u0003"+
		"\u0018\f\u0000\u0166\u0165\u0001\u0000\u0000\u0000\u0167\u016a\u0001\u0000"+
		"\u0000\u0000\u0168\u0166\u0001\u0000\u0000\u0000\u0168\u0169\u0001\u0000"+
		"\u0000\u0000\u0169\u016b\u0001\u0000\u0000\u0000\u016a\u0168\u0001\u0000"+
		"\u0000\u0000\u016b\u016c\u0005G\u0000\u0000\u016c\u016e\u0001\u0000\u0000"+
		"\u0000\u016d\u0154\u0001\u0000\u0000\u0000\u016d\u0161\u0001\u0000\u0000"+
		"\u0000\u016e\u0017\u0001\u0000\u0000\u0000\u016f\u0170\u0005\u0007\u0000"+
		"\u0000\u0170\u0187\u0005A\u0000\u0000\u0171\u0173\u0005Z\u0000\u0000\u0172"+
		"\u0171\u0001\u0000\u0000\u0000\u0173\u0176\u0001\u0000\u0000\u0000\u0174"+
		"\u0172\u0001\u0000\u0000\u0000\u0174\u0175\u0001\u0000\u0000\u0000\u0175"+
		"\u0178\u0001\u0000\u0000\u0000\u0176\u0174\u0001\u0000\u0000\u0000\u0177"+
		"\u0179\u0003>\u001f\u0000\u0178\u0177\u0001\u0000\u0000\u0000\u0178\u0179"+
		"\u0001\u0000\u0000\u0000\u0179\u0188\u0001\u0000\u0000\u0000\u017a\u0188"+
		"\u0005Z\u0000\u0000\u017b\u017d\u0005\u0007\u0000\u0000\u017c\u017e\u0005"+
		"Z\u0000\u0000\u017d\u017c\u0001\u0000\u0000\u0000\u017d\u017e\u0001\u0000"+
		"\u0000\u0000\u017e\u0188\u0001\u0000\u0000\u0000\u017f\u0180\u0005Z\u0000"+
		"\u0000\u0180\u0181\u0005H\u0000\u0000\u0181\u0182\u0005Z\u0000\u0000\u0182"+
		"\u0188\u0005I\u0000\u0000\u0183\u0185\u0005\u0007\u0000\u0000\u0184\u0186"+
		"\u0005Z\u0000\u0000\u0185\u0184\u0001\u0000\u0000\u0000\u0185\u0186\u0001"+
		"\u0000\u0000\u0000\u0186\u0188\u0001\u0000\u0000\u0000\u0187\u0174\u0001"+
		"\u0000\u0000\u0000\u0187\u017a\u0001\u0000\u0000\u0000\u0187\u017b\u0001"+
		"\u0000\u0000\u0000\u0187\u017f\u0001\u0000\u0000\u0000\u0187\u0183\u0001"+
		"\u0000\u0000\u0000\u0188\u018a\u0001\u0000\u0000\u0000\u0189\u018b\u0005"+
		"B\u0000\u0000\u018a\u0189\u0001\u0000\u0000\u0000\u018a\u018b\u0001\u0000"+
		"\u0000\u0000\u018b\u0019\u0001\u0000\u0000\u0000\u018c\u0191\u0003\u001c"+
		"\u000e\u0000\u018d\u018e\u0005C\u0000\u0000\u018e\u0190\u0003\u001c\u000e"+
		"\u0000\u018f\u018d\u0001\u0000\u0000\u0000\u0190\u0193\u0001\u0000\u0000"+
		"\u0000\u0191\u018f\u0001\u0000\u0000\u0000\u0191\u0192\u0001\u0000\u0000"+
		"\u0000\u0192\u001b\u0001\u0000\u0000\u0000\u0193\u0191\u0001\u0000\u0000"+
		"\u0000\u0194\u0195\u0005Q\u0000\u0000\u0195\u019d\u0007\u0003\u0000\u0000"+
		"\u0196\u0197\u0005T\u0000\u0000\u0197\u019d\u0005]\u0000\u0000\u0198\u019d"+
		"\u0005]\u0000\u0000\u0199\u019d\u0005\u0006\u0000\u0000\u019a\u019d\u0005"+
		"\u001a\u0000\u0000\u019b\u019d\u0005)\u0000\u0000\u019c\u0194\u0001\u0000"+
		"\u0000\u0000\u019c\u0196\u0001\u0000\u0000\u0000\u019c\u0198\u0001\u0000"+
		"\u0000\u0000\u019c\u0199\u0001\u0000\u0000\u0000\u019c\u019a\u0001\u0000"+
		"\u0000\u0000\u019c\u019b\u0001\u0000\u0000\u0000\u019d\u001d\u0001\u0000"+
		"\u0000\u0000\u019e\u019f\u00055\u0000\u0000\u019f\u01a0\u0005F\u0000\u0000"+
		"\u01a0\u01a3\u0007\u0004\u0000\u0000\u01a1\u01a2\u0005C\u0000\u0000\u01a2"+
		"\u01a4\u0007\u0004\u0000\u0000\u01a3\u01a1\u0001\u0000\u0000\u0000\u01a3"+
		"\u01a4\u0001\u0000\u0000\u0000\u01a4\u01a5\u0001\u0000\u0000\u0000\u01a5"+
		"\u01a6\u0005G\u0000\u0000\u01a6\u01a7\u00057\u0000\u0000\u01a7\u01a8\u0005"+
		"Y\u0000\u0000\u01a8\u01a9\u0005B\u0000\u0000\u01a9\u001f\u0001\u0000\u0000"+
		"\u0000\u01aa\u01ab\u00054\u0000\u0000\u01ab\u01ac\u0007\u0005\u0000\u0000"+
		"\u01ac\u01af\u0005]\u0000\u0000\u01ad\u01ae\u0005A\u0000\u0000\u01ae\u01b0"+
		"\u0005]\u0000\u0000\u01af\u01ad\u0001\u0000\u0000\u0000\u01af\u01b0\u0001"+
		"\u0000\u0000\u0000\u01b0\u01b3\u0001\u0000\u0000\u0000\u01b1\u01b2\u0005"+
		"J\u0000\u0000\u01b2\u01b4\u0003J%\u0000\u01b3\u01b1\u0001\u0000\u0000"+
		"\u0000\u01b3\u01b4\u0001\u0000\u0000\u0000\u01b4\u01b5\u0001\u0000\u0000"+
		"\u0000\u01b5\u01b9\u0005B\u0000\u0000\u01b6\u01b7\u00054\u0000\u0000\u01b7"+
		"\u01b9\u0003.\u0017\u0000\u01b8\u01aa\u0001\u0000\u0000\u0000\u01b8\u01b6"+
		"\u0001\u0000\u0000\u0000\u01b9!\u0001\u0000\u0000\u0000\u01ba\u01bc\u0007"+
		"\u0006\u0000\u0000\u01bb\u01ba\u0001\u0000\u0000\u0000\u01bb\u01bc\u0001"+
		"\u0000\u0000\u0000\u01bc\u01bd\u0001\u0000\u0000\u0000\u01bd\u01bf\u0005"+
		"]\u0000\u0000\u01be\u01c0\u0005A\u0000\u0000\u01bf\u01be\u0001\u0000\u0000"+
		"\u0000\u01bf\u01c0\u0001\u0000\u0000\u0000\u01c0\u01c2\u0001\u0000\u0000"+
		"\u0000\u01c1\u01c3\u0003\\.\u0000\u01c2\u01c1\u0001\u0000\u0000\u0000"+
		"\u01c2\u01c3\u0001\u0000\u0000\u0000\u01c3\u01c8\u0001\u0000\u0000\u0000"+
		"\u01c4\u01c6\u0005J\u0000\u0000\u01c5\u01c4\u0001\u0000\u0000\u0000\u01c5"+
		"\u01c6\u0001\u0000\u0000\u0000\u01c6\u01c7\u0001\u0000\u0000\u0000\u01c7"+
		"\u01c9\u0003J%\u0000\u01c8\u01c5\u0001\u0000\u0000\u0000\u01c8\u01c9\u0001"+
		"\u0000\u0000\u0000\u01c9\u01cb\u0001\u0000\u0000\u0000\u01ca\u01cc\u0007"+
		"\u0007\u0000\u0000\u01cb\u01ca\u0001\u0000\u0000\u0000\u01cb\u01cc\u0001"+
		"\u0000\u0000\u0000\u01cc\u01dc\u0001\u0000\u0000\u0000\u01cd\u01ce\u0005"+
		"]\u0000\u0000\u01ce\u01cf\u0005J\u0000\u0000\u01cf\u01d0\u0003V+\u0000"+
		"\u01d0\u01d1\u0005B\u0000\u0000\u01d1\u01dc\u0001\u0000\u0000\u0000\u01d2"+
		"\u01d3\u0005]\u0000\u0000\u01d3\u01d4\u0005A\u0000\u0000\u01d4\u01d5\u0005"+
		"U\u0000\u0000\u01d5\u01d6\u0005F\u0000\u0000\u01d6\u01d7\u0005,\u0000"+
		"\u0000\u01d7\u01d8\u0005Q\u0000\u0000\u01d8\u01d9\u0005]\u0000\u0000\u01d9"+
		"\u01dc\u0005G\u0000\u0000\u01da\u01dc\u0003$\u0012\u0000\u01db\u01bb\u0001"+
		"\u0000\u0000\u0000\u01db\u01cd\u0001\u0000\u0000\u0000\u01db\u01d2\u0001"+
		"\u0000\u0000\u0000\u01db\u01da\u0001\u0000\u0000\u0000\u01dc#\u0001\u0000"+
		"\u0000\u0000\u01dd\u01de\u0005<\u0000\u0000\u01de\u01df\u0005]\u0000\u0000"+
		"\u01df\u01e0\u0005H\u0000\u0000\u01e0\u01e1\u0005I\u0000\u0000\u01e1\u01e2"+
		"\u0005]\u0000\u0000\u01e2\u01e3\u0005J\u0000\u0000\u01e3\u01e4\u0005\u001e"+
		"\u0000\u0000\u01e4\u01e5\u0005]\u0000\u0000\u01e5\u01e6\u0005N\u0000\u0000"+
		"\u01e6\u01e7\u0003\\.\u0000\u01e7\u01e8\u0005O\u0000\u0000\u01e8\u01e9"+
		"\u0005H\u0000\u0000\u01e9\u01ea\u0005I\u0000\u0000\u01ea\u01eb\u0005B"+
		"\u0000\u0000\u01eb%\u0001\u0000\u0000\u0000\u01ec\u01f5\u0005H\u0000\u0000"+
		"\u01ed\u01ee\u0005]\u0000\u0000\u01ee\u01ef\u0005)\u0000\u0000\u01ef\u01f6"+
		"\u0003\\.\u0000\u01f0\u01f1\u0005N\u0000\u0000\u01f1\u01f2\u0003\\.\u0000"+
		"\u01f2\u01f3\u0005O\u0000\u0000\u01f3\u01f4\u0005]\u0000\u0000\u01f4\u01f6"+
		"\u0001\u0000\u0000\u0000\u01f5\u01ed\u0001\u0000\u0000\u0000\u01f5\u01f0"+
		"\u0001\u0000\u0000\u0000\u01f6\u01f7\u0001\u0000\u0000\u0000\u01f7\u01f8"+
		"\u0005I\u0000\u0000\u01f8\u01f9\u0005Q\u0000\u0000\u01f9\u01fa\u0005]"+
		"\u0000\u0000\u01fa\'\u0001\u0000\u0000\u0000\u01fb\u01fc\u0005#\u0000"+
		"\u0000\u01fc\u01fd\u0005]\u0000\u0000\u01fd\u01fe\u0005F\u0000\u0000\u01fe"+
		"\u01ff\u0003*\u0015\u0000\u01ff\u0200\u0005G\u0000\u0000\u0200)\u0001"+
		"\u0000\u0000\u0000\u0201\u0206\u0005]\u0000\u0000\u0202\u0203\u0005C\u0000"+
		"\u0000\u0203\u0205\u0005]\u0000\u0000\u0204\u0202\u0001\u0000\u0000\u0000"+
		"\u0205\u0208\u0001\u0000\u0000\u0000\u0206\u0204\u0001\u0000\u0000\u0000"+
		"\u0206\u0207\u0001\u0000\u0000\u0000\u0207+\u0001\u0000\u0000\u0000\u0208"+
		"\u0206\u0001\u0000\u0000\u0000\u0209\u020a\u0005]\u0000\u0000\u020a\u020b"+
		"\u0005Q\u0000\u0000\u020b\u020c\u0005]\u0000\u0000\u020c-\u0001\u0000"+
		"\u0000\u0000\u020d\u020e\u0005\u001d\u0000\u0000\u020e\u0211\u0005]\u0000"+
		"\u0000\u020f\u0210\u0005.\u0000\u0000\u0210\u0212\u0005]\u0000\u0000\u0211"+
		"\u020f\u0001\u0000\u0000\u0000\u0211\u0212\u0001\u0000\u0000\u0000\u0212"+
		"\u021c\u0001\u0000\u0000\u0000\u0213\u0214\u0005\n\u0000\u0000\u0214\u0219"+
		"\u0005]\u0000\u0000\u0215\u0216\u0005C\u0000\u0000\u0216\u0218\u0005]"+
		"\u0000\u0000\u0217\u0215\u0001\u0000\u0000\u0000\u0218\u021b\u0001\u0000"+
		"\u0000\u0000\u0219\u0217\u0001\u0000\u0000\u0000\u0219\u021a\u0001\u0000"+
		"\u0000\u0000\u021a\u021d\u0001\u0000\u0000\u0000\u021b\u0219\u0001\u0000"+
		"\u0000\u0000\u021c\u0213\u0001\u0000\u0000\u0000\u021c\u021d\u0001\u0000"+
		"\u0000\u0000\u021d\u021e\u0001\u0000\u0000\u0000\u021e\u0222\u0005F\u0000"+
		"\u0000\u021f\u0221\u00030\u0018\u0000\u0220\u021f\u0001\u0000\u0000\u0000"+
		"\u0221\u0224\u0001\u0000\u0000\u0000\u0222\u0220\u0001\u0000\u0000\u0000"+
		"\u0222\u0223\u0001\u0000\u0000\u0000\u0223\u0225\u0001\u0000\u0000\u0000"+
		"\u0224\u0222\u0001\u0000\u0000\u0000\u0225\u0226\u0005G\u0000\u0000\u0226"+
		"/\u0001\u0000\u0000\u0000\u0227\u022b\u0003\"\u0011\u0000\u0228\u022b"+
		"\u0003:\u001d\u0000\u0229\u022b\u0003@ \u0000\u022a\u0227\u0001\u0000"+
		"\u0000\u0000\u022a\u0228\u0001\u0000\u0000\u0000\u022a\u0229\u0001\u0000"+
		"\u0000\u0000\u022b1\u0001\u0000\u0000\u0000\u022c\u022d\u0005&\u0000\u0000"+
		"\u022d\u022e\u0005]\u0000\u0000\u022e\u022f\u0005J\u0000\u0000\u022f\u0230"+
		"\u0005\u001e\u0000\u0000\u0230\u0231\u0005]\u0000\u0000\u0231\u023a\u0005"+
		"H\u0000\u0000\u0232\u0237\u0003J%\u0000\u0233\u0234\u0005C\u0000\u0000"+
		"\u0234\u0236\u0003J%\u0000\u0235\u0233\u0001\u0000\u0000\u0000\u0236\u0239"+
		"\u0001\u0000\u0000\u0000\u0237\u0235\u0001\u0000\u0000\u0000\u0237\u0238"+
		"\u0001\u0000\u0000\u0000\u0238\u023b\u0001\u0000\u0000\u0000\u0239\u0237"+
		"\u0001\u0000\u0000\u0000\u023a\u0232\u0001\u0000\u0000\u0000\u023a\u023b"+
		"\u0001\u0000\u0000\u0000\u023b\u023c\u0001\u0000\u0000\u0000\u023c\u023d"+
		"\u0005I\u0000\u0000\u023d\u023e\u0005B\u0000\u0000\u023e3\u0001\u0000"+
		"\u0000\u0000\u023f\u0240\u0005+\u0000\u0000\u0240\u0241\u0005]\u0000\u0000"+
		"\u0241\u0242\u0003L&\u0000\u02425\u0001\u0000\u0000\u0000\u0243\u0244"+
		"\u0005&\u0000\u0000\u0244\u0245\u0005]\u0000\u0000\u0245\u0246\u0005A"+
		"\u0000\u0000\u0246\u0247\u0005]\u0000\u0000\u0247\u0248\u0005J\u0000\u0000"+
		"\u0248\u0249\u0005F\u0000\u0000\u0249\u024a\u00038\u001c\u0000\u024a\u024b"+
		"\u0005G\u0000\u0000\u024b\u024c\u0005B\u0000\u0000\u024c7\u0001\u0000"+
		"\u0000\u0000\u024d\u024e\u0005]\u0000\u0000\u024e\u024f\u0005A\u0000\u0000"+
		"\u024f\u0256\u0007\b\u0000\u0000\u0250\u0251\u0005C\u0000\u0000\u0251"+
		"\u0252\u0005]\u0000\u0000\u0252\u0253\u0005A\u0000\u0000\u0253\u0255\u0007"+
		"\b\u0000\u0000\u0254\u0250\u0001\u0000\u0000\u0000\u0255\u0258\u0001\u0000"+
		"\u0000\u0000\u0256\u0254\u0001\u0000\u0000\u0000\u0256\u0257\u0001\u0000"+
		"\u0000\u0000\u02579\u0001\u0000\u0000\u0000\u0258\u0256\u0001\u0000\u0000"+
		"\u0000\u0259\u025a\u0005\u001c\u0000\u0000\u025a\u025b\u0005]\u0000\u0000"+
		"\u025b\u025d\u0005H\u0000\u0000\u025c\u025e\u0003<\u001e\u0000\u025d\u025c"+
		"\u0001\u0000\u0000\u0000\u025d\u025e\u0001\u0000\u0000\u0000\u025e\u025f"+
		"\u0001\u0000\u0000\u0000\u025f\u0262\u0005I\u0000\u0000\u0260\u0261\u0005"+
		"A\u0000\u0000\u0261\u0263\u0003\\.\u0000\u0262\u0260\u0001\u0000\u0000"+
		"\u0000\u0262\u0263\u0001\u0000\u0000\u0000\u0263\u0264\u0001\u0000\u0000"+
		"\u0000\u0264\u028f\u0003L&\u0000\u0265\u0268\u0005]\u0000\u0000\u0266"+
		"\u0267\u0005Q\u0000\u0000\u0267\u0269\u0005]\u0000\u0000\u0268\u0266\u0001"+
		"\u0000\u0000\u0000\u0268\u0269\u0001\u0000\u0000\u0000\u0269\u026b\u0001"+
		"\u0000\u0000\u0000\u026a\u026c\u0005J\u0000\u0000\u026b\u026a\u0001\u0000"+
		"\u0000\u0000\u026b\u026c\u0001\u0000\u0000\u0000\u026c\u026e\u0001\u0000"+
		"\u0000\u0000\u026d\u026f\u0005\u001c\u0000\u0000\u026e\u026d\u0001\u0000"+
		"\u0000\u0000\u026e\u026f\u0001\u0000\u0000\u0000\u026f\u0270\u0001\u0000"+
		"\u0000\u0000\u0270\u0272\u0005H\u0000\u0000\u0271\u0273\u0003<\u001e\u0000"+
		"\u0272\u0271\u0001\u0000\u0000\u0000\u0272\u0273\u0001\u0000\u0000\u0000"+
		"\u0273\u0274\u0001\u0000\u0000\u0000\u0274\u0276\u0005I\u0000\u0000\u0275"+
		"\u0277\u0005P\u0000\u0000\u0276\u0275\u0001\u0000\u0000\u0000\u0276\u0277"+
		"\u0001\u0000\u0000\u0000\u0277\u0279\u0001\u0000\u0000\u0000\u0278\u027a"+
		"\u0003\\.\u0000\u0279\u0278\u0001\u0000\u0000\u0000\u0279\u027a\u0001"+
		"\u0000\u0000\u0000\u027a\u027e\u0001\u0000\u0000\u0000\u027b\u027c\u0005"+
		"P\u0000\u0000\u027c\u027f\u0003J%\u0000\u027d\u027f\u0003L&\u0000\u027e"+
		"\u027b\u0001\u0000\u0000\u0000\u027e\u027d\u0001\u0000\u0000\u0000\u027e"+
		"\u027f\u0001\u0000\u0000\u0000\u027f\u0281\u0001\u0000\u0000\u0000\u0280"+
		"\u0282\u0005B\u0000\u0000\u0281\u0280\u0001\u0000\u0000\u0000\u0281\u0282"+
		"\u0001\u0000\u0000\u0000\u0282\u028f\u0001\u0000\u0000\u0000\u0283\u0284"+
		"\u0005]\u0000\u0000\u0284\u0286\u0005H\u0000\u0000\u0285\u0287\u0003<"+
		"\u001e\u0000\u0286\u0285\u0001\u0000\u0000\u0000\u0286\u0287\u0001\u0000"+
		"\u0000\u0000\u0287\u0288\u0001\u0000\u0000\u0000\u0288\u028c\u0005I\u0000"+
		"\u0000\u0289\u028d\u0003L&\u0000\u028a\u028b\u0005Q\u0000\u0000\u028b"+
		"\u028d\u0003J%\u0000\u028c\u0289\u0001\u0000\u0000\u0000\u028c\u028a\u0001"+
		"\u0000\u0000\u0000\u028d\u028f\u0001\u0000\u0000\u0000\u028e\u0259\u0001"+
		"\u0000\u0000\u0000\u028e\u0265\u0001\u0000\u0000\u0000\u028e\u0283\u0001"+
		"\u0000\u0000\u0000\u028f;\u0001\u0000\u0000\u0000\u0290\u0295\u0003J%"+
		"\u0000\u0291\u0292\u0005C\u0000\u0000\u0292\u0294\u0003J%\u0000\u0293"+
		"\u0291\u0001\u0000\u0000\u0000\u0294\u0297\u0001\u0000\u0000\u0000\u0295"+
		"\u0293\u0001\u0000\u0000\u0000\u0295\u0296\u0001\u0000\u0000\u0000\u0296"+
		"=\u0001\u0000\u0000\u0000\u0297\u0295\u0001\u0000\u0000\u0000\u0298\u029b"+
		"\u0005]\u0000\u0000\u0299\u029a\u0005Q\u0000\u0000\u029a\u029c\u0005]"+
		"\u0000\u0000\u029b\u0299\u0001\u0000\u0000\u0000\u029b\u029c\u0001\u0000"+
		"\u0000\u0000\u029c\u029d\u0001\u0000\u0000\u0000\u029d\u02aa\u0005H\u0000"+
		"\u0000\u029e\u02a1\u0003J%\u0000\u029f\u02a0\u0005P\u0000\u0000\u02a0"+
		"\u02a2\u0003J%\u0000\u02a1\u029f\u0001\u0000\u0000\u0000\u02a1\u02a2\u0001"+
		"\u0000\u0000\u0000\u02a2\u02a7\u0001\u0000\u0000\u0000\u02a3\u02a4\u0005"+
		"C\u0000\u0000\u02a4\u02a6\u0003J%\u0000\u02a5\u02a3\u0001\u0000\u0000"+
		"\u0000\u02a6\u02a9\u0001\u0000\u0000\u0000\u02a7\u02a5\u0001\u0000\u0000"+
		"\u0000\u02a7\u02a8\u0001\u0000\u0000\u0000\u02a8\u02ab\u0001\u0000\u0000"+
		"\u0000\u02a9\u02a7\u0001\u0000\u0000\u0000\u02aa\u029e\u0001\u0000\u0000"+
		"\u0000\u02aa\u02ab\u0001\u0000\u0000\u0000\u02ab\u02ac\u0001\u0000\u0000"+
		"\u0000\u02ac\u02ae\u0005I\u0000\u0000\u02ad\u02af\u0005B\u0000\u0000\u02ae"+
		"\u02ad\u0001\u0000\u0000\u0000\u02ae\u02af\u0001\u0000\u0000\u0000\u02af"+
		"\u02c1\u0001\u0000\u0000\u0000\u02b0\u02b1\u0005]\u0000\u0000\u02b1\u02b2"+
		"\u0005H\u0000\u0000\u02b2\u02bb\u0005L\u0000\u0000\u02b3\u02b8\u0003J"+
		"%\u0000\u02b4\u02b5\u0005C\u0000\u0000\u02b5\u02b7\u0003J%\u0000\u02b6"+
		"\u02b4\u0001\u0000\u0000\u0000\u02b7\u02ba\u0001\u0000\u0000\u0000\u02b8"+
		"\u02b6\u0001\u0000\u0000\u0000\u02b8\u02b9\u0001\u0000\u0000\u0000\u02b9"+
		"\u02bc\u0001\u0000\u0000\u0000\u02ba\u02b8\u0001\u0000\u0000\u0000\u02bb"+
		"\u02b3\u0001\u0000\u0000\u0000\u02bb\u02bc\u0001\u0000\u0000\u0000\u02bc"+
		"\u02bd\u0001\u0000\u0000\u0000\u02bd\u02be\u0005L\u0000\u0000\u02be\u02bf"+
		"\u0005I\u0000\u0000\u02bf\u02c1\u0005B\u0000\u0000\u02c0\u0298\u0001\u0000"+
		"\u0000\u0000\u02c0\u02b0\u0001\u0000\u0000\u0000\u02c1?\u0001\u0000\u0000"+
		"\u0000\u02c2\u02c3\u0005-\u0000\u0000\u02c3\u02c5\u0005H\u0000\u0000\u02c4"+
		"\u02c6\u0003<\u001e\u0000\u02c5\u02c4\u0001\u0000\u0000\u0000\u02c5\u02c6"+
		"\u0001\u0000\u0000\u0000\u02c6\u02c7\u0001\u0000\u0000\u0000\u02c7\u02c8"+
		"\u0005I\u0000\u0000\u02c8\u02c9\u0003L&\u0000\u02c9A\u0001\u0000\u0000"+
		"\u0000\u02ca\u02cb\u0005\u0019\u0000\u0000\u02cb\u02ce\u0005Q\u0000\u0000"+
		"\u02cc\u02cf\u0005\u001a\u0000\u0000\u02cd\u02cf\u0003J%\u0000\u02ce\u02cc"+
		"\u0001\u0000\u0000\u0000\u02ce\u02cd\u0001\u0000\u0000\u0000\u02cf\u02d0"+
		"\u0001\u0000\u0000\u0000\u02d0\u02d1\u0005H\u0000\u0000\u02d1\u02d6\u0003"+
		"J%\u0000\u02d2\u02d3\u0005C\u0000\u0000\u02d3\u02d5\u0003J%\u0000\u02d4"+
		"\u02d2\u0001\u0000\u0000\u0000\u02d5\u02d8\u0001\u0000\u0000\u0000\u02d6"+
		"\u02d4\u0001\u0000\u0000\u0000\u02d6\u02d7\u0001\u0000\u0000\u0000\u02d7"+
		"\u02d9\u0001\u0000\u0000\u0000\u02d8\u02d6\u0001\u0000\u0000\u0000\u02d9"+
		"\u02db\u0005I\u0000\u0000\u02da\u02dc\u0005B\u0000\u0000\u02db\u02da\u0001"+
		"\u0000\u0000\u0000\u02db\u02dc\u0001\u0000\u0000\u0000\u02dcC\u0001\u0000"+
		"\u0000\u0000\u02dd\u02df\u0005*\u0000\u0000\u02de\u02e0\u0003J%\u0000"+
		"\u02df\u02de\u0001\u0000\u0000\u0000\u02df\u02e0\u0001\u0000\u0000\u0000"+
		"\u02e0\u02e1\u0001\u0000\u0000\u0000\u02e1\u02e2\u0005B\u0000\u0000\u02e2"+
		"E\u0001\u0000\u0000\u0000\u02e3\u02e4\u00059\u0000\u0000\u02e4\u02e5\u0005"+
		"\u001e\u0000\u0000\u02e5\u02e6\u0005]\u0000\u0000\u02e6\u02e7\u0005H\u0000"+
		"\u0000\u02e7\u02e8\u0005Y\u0000\u0000\u02e8\u02e9\u0005I\u0000\u0000\u02e9"+
		"\u02ea\u0005B\u0000\u0000\u02eaG\u0001\u0000\u0000\u0000\u02eb\u02ec\u0003"+
		"J%\u0000\u02ec\u02ed\u0005B\u0000\u0000\u02edI\u0001\u0000\u0000\u0000"+
		"\u02ee\u02ef\u0006%\uffff\uffff\u0000\u02ef\u0302\u0005]\u0000\u0000\u02f0"+
		"\u0302\u0005Z\u0000\u0000\u02f1\u0302\u0005Y\u0000\u0000\u02f2\u0302\u0005"+
		"\'\u0000\u0000\u02f3\u0302\u0005(\u0000\u0000\u02f4\u0302\u0005;\u0000"+
		"\u0000\u02f5\u0302\u0003>\u001f\u0000\u02f6\u0302\u0003\"\u0011\u0000"+
		"\u02f7\u0302\u0003V+\u0000\u02f8\u0302\u0003X,\u0000\u02f9\u0302\u0003"+
		",\u0016\u0000\u02fa\u0302\u0003&\u0013\u0000\u02fb\u0302\u0003N\'\u0000"+
		"\u02fc\u0302\u0003R)\u0000\u02fd\u0302\u0003@ \u0000\u02fe\u0302\u0003"+
		"B!\u0000\u02ff\u0300\u0005W\u0000\u0000\u0300\u0302\u0003J%\u0001\u0301"+
		"\u02ee\u0001\u0000\u0000\u0000\u0301\u02f0\u0001\u0000\u0000\u0000\u0301"+
		"\u02f1\u0001\u0000\u0000\u0000\u0301\u02f2\u0001\u0000\u0000\u0000\u0301"+
		"\u02f3\u0001\u0000\u0000\u0000\u0301\u02f4\u0001\u0000\u0000\u0000\u0301"+
		"\u02f5\u0001\u0000\u0000\u0000\u0301\u02f6\u0001\u0000\u0000\u0000\u0301"+
		"\u02f7\u0001\u0000\u0000\u0000\u0301\u02f8\u0001\u0000\u0000\u0000\u0301"+
		"\u02f9\u0001\u0000\u0000\u0000\u0301\u02fa\u0001\u0000\u0000\u0000\u0301"+
		"\u02fb\u0001\u0000\u0000\u0000\u0301\u02fc\u0001\u0000\u0000\u0000\u0301"+
		"\u02fd\u0001\u0000\u0000\u0000\u0301\u02fe\u0001\u0000\u0000\u0000\u0301"+
		"\u02ff\u0001\u0000\u0000\u0000\u0302\u0314\u0001\u0000\u0000\u0000\u0303"+
		"\u0304\n\u0004\u0000\u0000\u0304\u0305\u0005=\u0000\u0000\u0305\u0313"+
		"\u0003J%\u0005\u0306\u0307\n\u0006\u0000\u0000\u0307\u0308\u0005Q\u0000"+
		"\u0000\u0308\u030b\u0005]\u0000\u0000\u0309\u030a\u0005)\u0000\u0000\u030a"+
		"\u030c\u0003\\.\u0000\u030b\u0309\u0001\u0000\u0000\u0000\u030b\u030c"+
		"\u0001\u0000\u0000\u0000\u030c\u0313\u0001\u0000\u0000\u0000\u030d\u030e"+
		"\n\u0005\u0000\u0000\u030e\u030f\u0005D\u0000\u0000\u030f\u0310\u0003"+
		"J%\u0000\u0310\u0311\u0005E\u0000\u0000\u0311\u0313\u0001\u0000\u0000"+
		"\u0000\u0312\u0303\u0001\u0000\u0000\u0000\u0312\u0306\u0001\u0000\u0000"+
		"\u0000\u0312\u030d\u0001\u0000\u0000\u0000\u0313\u0316\u0001\u0000\u0000"+
		"\u0000\u0314\u0312\u0001\u0000\u0000\u0000\u0314\u0315\u0001\u0000\u0000"+
		"\u0000\u0315K\u0001\u0000\u0000\u0000\u0316\u0314\u0001\u0000\u0000\u0000"+
		"\u0317\u031b\u0005F\u0000\u0000\u0318\u031a\u0003\u0002\u0001\u0000\u0319"+
		"\u0318\u0001\u0000\u0000\u0000\u031a\u031d\u0001\u0000\u0000\u0000\u031b"+
		"\u0319\u0001\u0000\u0000\u0000\u031b\u031c\u0001\u0000\u0000\u0000\u031c"+
		"\u031e\u0001\u0000\u0000\u0000\u031d\u031b\u0001\u0000\u0000\u0000\u031e"+
		"\u031f\u0005G\u0000\u0000\u031fM\u0001\u0000\u0000\u0000\u0320\u0323\u0005"+
		",\u0000\u0000\u0321\u0322\u0005Q\u0000\u0000\u0322\u0324\u0003J%\u0000"+
		"\u0323\u0321\u0001\u0000\u0000\u0000\u0324\u0325\u0001\u0000\u0000\u0000"+
		"\u0325\u0323\u0001\u0000\u0000\u0000\u0325\u0326\u0001\u0000\u0000\u0000"+
		"\u0326\u032b\u0001\u0000\u0000\u0000\u0327\u0328\u0005J\u0000\u0000\u0328"+
		"\u0329\u0003J%\u0000\u0329\u032a\u0005B\u0000\u0000\u032a\u032c\u0001"+
		"\u0000\u0000\u0000\u032b\u0327\u0001\u0000\u0000\u0000\u032b\u032c\u0001"+
		"\u0000\u0000\u0000\u032cO\u0001\u0000\u0000\u0000\u032d\u032e\u0005,\u0000"+
		"\u0000\u032e\u032f\u0005Q\u0000\u0000\u032f\u0330\u0005]\u0000\u0000\u0330"+
		"\u0331\u0005Q\u0000\u0000\u0331\u0332\u0005:\u0000\u0000\u0332\u0333\u0005"+
		"H\u0000\u0000\u0333\u0334\u0003R)\u0000\u0334\u0336\u0005I\u0000\u0000"+
		"\u0335\u0337\u0005B\u0000\u0000\u0336\u0335\u0001\u0000\u0000\u0000\u0336"+
		"\u0337\u0001\u0000\u0000\u0000\u0337Q\u0001\u0000\u0000\u0000\u0338\u0339"+
		"\u0005F\u0000\u0000\u0339\u033e\u0003T*\u0000\u033a\u033b\u0005C\u0000"+
		"\u0000\u033b\u033d\u0003T*\u0000\u033c\u033a\u0001\u0000\u0000\u0000\u033d"+
		"\u0340\u0001\u0000\u0000\u0000\u033e\u033c\u0001\u0000\u0000\u0000\u033e"+
		"\u033f\u0001\u0000\u0000\u0000\u033f\u0341\u0001\u0000\u0000\u0000\u0340"+
		"\u033e\u0001\u0000\u0000\u0000\u0341\u0343\u0005G\u0000\u0000\u0342\u0344"+
		"\u0005B\u0000\u0000\u0343\u0342\u0001\u0000\u0000\u0000\u0343\u0344\u0001"+
		"\u0000\u0000\u0000\u0344S\u0001\u0000\u0000\u0000\u0345\u0346\u0005]\u0000"+
		"\u0000\u0346\u034c\u0005A\u0000\u0000\u0347\u034d\u0005Y\u0000\u0000\u0348"+
		"\u034d\u0005Z\u0000\u0000\u0349\u034d\u0003N\'\u0000\u034a\u034d\u0005"+
		"]\u0000\u0000\u034b\u034d\u0003V+\u0000\u034c\u0347\u0001\u0000\u0000"+
		"\u0000\u034c\u0348\u0001\u0000\u0000\u0000\u034c\u0349\u0001\u0000\u0000"+
		"\u0000\u034c\u034a\u0001\u0000\u0000\u0000\u034c\u034b\u0001\u0000\u0000"+
		"\u0000\u034dU\u0001\u0000\u0000\u0000\u034e\u0357\u0005D\u0000\u0000\u034f"+
		"\u0354\u0005Z\u0000\u0000\u0350\u0351\u0005C\u0000\u0000\u0351\u0353\u0005"+
		"Z\u0000\u0000\u0352\u0350\u0001\u0000\u0000\u0000\u0353\u0356\u0001\u0000"+
		"\u0000\u0000\u0354\u0352\u0001\u0000\u0000\u0000\u0354\u0355\u0001\u0000"+
		"\u0000\u0000\u0355\u0358\u0001\u0000\u0000\u0000\u0356\u0354\u0001\u0000"+
		"\u0000\u0000\u0357\u034f\u0001\u0000\u0000\u0000\u0357\u0358\u0001\u0000"+
		"\u0000\u0000\u0358\u0359\u0001\u0000\u0000\u0000\u0359\u037d\u0005E\u0000"+
		"\u0000\u035a\u0363\u0005D\u0000\u0000\u035b\u0360\u0005Y\u0000\u0000\u035c"+
		"\u035d\u0005C\u0000\u0000\u035d\u035f\u0005Y\u0000\u0000\u035e\u035c\u0001"+
		"\u0000\u0000\u0000\u035f\u0362\u0001\u0000\u0000\u0000\u0360\u035e\u0001"+
		"\u0000\u0000\u0000\u0360\u0361\u0001\u0000\u0000\u0000\u0361\u0364\u0001"+
		"\u0000\u0000\u0000\u0362\u0360\u0001\u0000\u0000\u0000\u0363\u035b\u0001"+
		"\u0000\u0000\u0000\u0363\u0364\u0001\u0000\u0000\u0000\u0364\u0365\u0001"+
		"\u0000\u0000\u0000\u0365\u037d\u0005E\u0000\u0000\u0366\u036a\u0005D\u0000"+
		"\u0000\u0367\u036b\u0003R)\u0000\u0368\u036b\u0003f3\u0000\u0369\u036b"+
		"\u0003J%\u0000\u036a\u0367\u0001\u0000\u0000\u0000\u036a\u0368\u0001\u0000"+
		"\u0000\u0000\u036a\u0369\u0001\u0000\u0000\u0000\u036b\u0377\u0001\u0000"+
		"\u0000\u0000\u036c\u0370\u0005C\u0000\u0000\u036d\u0371\u0003R)\u0000"+
		"\u036e\u0371\u0003f3\u0000\u036f\u0371\u0003J%\u0000\u0370\u036d\u0001"+
		"\u0000\u0000\u0000\u0370\u036e\u0001\u0000\u0000\u0000\u0370\u036f\u0001"+
		"\u0000\u0000\u0000\u0371\u0373\u0001\u0000\u0000\u0000\u0372\u0374\u0005"+
		"C\u0000\u0000\u0373\u0372\u0001\u0000\u0000\u0000\u0373\u0374\u0001\u0000"+
		"\u0000\u0000\u0374\u0376\u0001\u0000\u0000\u0000\u0375\u036c\u0001\u0000"+
		"\u0000\u0000\u0376\u0379\u0001\u0000\u0000\u0000\u0377\u0375\u0001\u0000"+
		"\u0000\u0000\u0377\u0378\u0001\u0000\u0000\u0000\u0378\u037a\u0001\u0000"+
		"\u0000\u0000\u0379\u0377\u0001\u0000\u0000\u0000\u037a\u037b\u0005E\u0000"+
		"\u0000\u037b\u037d\u0001\u0000\u0000\u0000\u037c\u034e\u0001\u0000\u0000"+
		"\u0000\u037c\u035a\u0001\u0000\u0000\u0000\u037c\u0366\u0001\u0000\u0000"+
		"\u0000\u037dW\u0001\u0000\u0000\u0000\u037e\u037f\u0005D\u0000\u0000\u037f"+
		"\u0384\u0005Z\u0000\u0000\u0380\u0381\u0005C\u0000\u0000\u0381\u0383\u0005"+
		"Z\u0000\u0000\u0382\u0380\u0001\u0000\u0000\u0000\u0383\u0386\u0001\u0000"+
		"\u0000\u0000\u0384\u0382\u0001\u0000\u0000\u0000\u0384\u0385\u0001\u0000"+
		"\u0000\u0000\u0385\u0387\u0001\u0000\u0000\u0000\u0386\u0384\u0001\u0000"+
		"\u0000\u0000\u0387\u0388\u0005E\u0000\u0000\u0388Y\u0001\u0000\u0000\u0000"+
		"\u0389\u038a\u0005\u0001\u0000\u0000\u038a\u038b\u0005J\u0000\u0000\u038b"+
		"\u0390\u0005Y\u0000\u0000\u038c\u038d\u0005\u0002\u0000\u0000\u038d\u038e"+
		"\u0005J\u0000\u0000\u038e\u0390\u0005Y\u0000\u0000\u038f\u0389\u0001\u0000"+
		"\u0000\u0000\u038f\u038c\u0001\u0000\u0000\u0000\u0390[\u0001\u0000\u0000"+
		"\u0000\u0391\u03b0\u0005\u001f\u0000\u0000\u0392\u0393\u0005\u001f\u0000"+
		"\u0000\u0393\u0394\u0005D\u0000\u0000\u0394\u03b0\u0005E\u0000\u0000\u0395"+
		"\u03b0\u0005 \u0000\u0000\u0396\u03b0\u0005!\u0000\u0000\u0397\u0398\u0005"+
		"\"\u0000\u0000\u0398\u0399\u0005N\u0000\u0000\u0399\u039a\u0003\\.\u0000"+
		"\u039a\u039b\u0005O\u0000\u0000\u039b\u03b0\u0001\u0000\u0000\u0000\u039c"+
		"\u039d\u0005D\u0000\u0000\u039d\u03a2\u0003\\.\u0000\u039e\u039f\u0005"+
		"C\u0000\u0000\u039f\u03a1\u0003\\.\u0000\u03a0\u039e\u0001\u0000\u0000"+
		"\u0000\u03a1\u03a4\u0001\u0000\u0000\u0000\u03a2\u03a0\u0001\u0000\u0000"+
		"\u0000\u03a2\u03a3\u0001\u0000\u0000\u0000\u03a3\u03a5\u0001\u0000\u0000"+
		"\u0000\u03a4\u03a2\u0001\u0000\u0000\u0000\u03a5\u03a6\u0005E\u0000\u0000"+
		"\u03a6\u03b0\u0001\u0000\u0000\u0000\u03a7\u03b0\u0005#\u0000\u0000\u03a8"+
		"\u03ab\u0005$\u0000\u0000\u03a9\u03aa\u0005D\u0000\u0000\u03aa\u03ac\u0005"+
		"E\u0000\u0000\u03ab\u03a9\u0001\u0000\u0000\u0000\u03ab\u03ac\u0001\u0000"+
		"\u0000\u0000\u03ac\u03b0\u0001\u0000\u0000\u0000\u03ad\u03b0\u0005%\u0000"+
		"\u0000\u03ae\u03b0\u0005]\u0000\u0000\u03af\u0391\u0001\u0000\u0000\u0000"+
		"\u03af\u0392\u0001\u0000\u0000\u0000\u03af\u0395\u0001\u0000\u0000\u0000"+
		"\u03af\u0396\u0001\u0000\u0000\u0000\u03af\u0397\u0001\u0000\u0000\u0000"+
		"\u03af\u039c\u0001\u0000\u0000\u0000\u03af\u03a7\u0001\u0000\u0000\u0000"+
		"\u03af\u03a8\u0001\u0000\u0000\u0000\u03af\u03ad\u0001\u0000\u0000\u0000"+
		"\u03af\u03ae\u0001\u0000\u0000\u0000\u03b0]\u0001\u0000\u0000\u0000\u03b1"+
		"\u03b3\u0005]\u0000\u0000\u03b2\u03b1\u0001\u0000\u0000\u0000\u03b3\u03b6"+
		"\u0001\u0000\u0000\u0000\u03b4\u03b2\u0001\u0000\u0000\u0000\u03b4\u03b5"+
		"\u0001\u0000\u0000\u0000\u03b5\u03b7\u0001\u0000\u0000\u0000\u03b6\u03b4"+
		"\u0001\u0000\u0000\u0000\u03b7\u03b8\u0005J\u0000\u0000\u03b8\u03b9\u0003"+
		"J%\u0000\u03b9\u03ba\u0005B\u0000\u0000\u03ba\u03c9\u0001\u0000\u0000"+
		"\u0000\u03bb\u03bd\u0005]\u0000\u0000\u03bc\u03bb\u0001\u0000\u0000\u0000"+
		"\u03bd\u03c0\u0001\u0000\u0000\u0000\u03be\u03bc\u0001\u0000\u0000\u0000"+
		"\u03be\u03bf\u0001\u0000\u0000\u0000\u03bf\u03c1\u0001\u0000\u0000\u0000"+
		"\u03c0\u03be\u0001\u0000\u0000\u0000\u03c1\u03c5\u0005J\u0000\u0000\u03c2"+
		"\u03c4\u0003`0\u0000\u03c3\u03c2\u0001\u0000\u0000\u0000\u03c4\u03c7\u0001"+
		"\u0000\u0000\u0000\u03c5\u03c3\u0001\u0000\u0000\u0000\u03c5\u03c6\u0001"+
		"\u0000\u0000\u0000\u03c6\u03c9\u0001\u0000\u0000\u0000\u03c7\u03c5\u0001"+
		"\u0000\u0000\u0000\u03c8\u03b4\u0001\u0000\u0000\u0000\u03c8\u03be\u0001"+
		"\u0000\u0000\u0000\u03c9_\u0001\u0000\u0000\u0000\u03ca\u03e1\u0005Z\u0000"+
		"\u0000\u03cb\u03e1\u0005^\u0000\u0000\u03cc\u03e1\u0005]\u0000\u0000\u03cd"+
		"\u03e1\u0005\u001f\u0000\u0000\u03ce\u03e1\u0005 \u0000\u0000\u03cf\u03e1"+
		"\u0005$\u0000\u0000\u03d0\u03d1\u0005D\u0000\u0000\u03d1\u03db\u0003b"+
		"1\u0000\u03d2\u03d6\u0005C\u0000\u0000\u03d3\u03d5\u0003b1\u0000\u03d4"+
		"\u03d3\u0001\u0000\u0000\u0000\u03d5\u03d8\u0001\u0000\u0000\u0000\u03d6"+
		"\u03d4\u0001\u0000\u0000\u0000\u03d6\u03d7\u0001\u0000\u0000\u0000\u03d7"+
		"\u03da\u0001\u0000\u0000\u0000\u03d8\u03d6\u0001\u0000\u0000\u0000\u03d9"+
		"\u03d2\u0001\u0000\u0000\u0000\u03da\u03dd\u0001\u0000\u0000\u0000\u03db"+
		"\u03d9\u0001\u0000\u0000\u0000\u03db\u03dc\u0001\u0000\u0000\u0000\u03dc"+
		"\u03de\u0001\u0000\u0000\u0000\u03dd\u03db\u0001\u0000\u0000\u0000\u03de"+
		"\u03df\u0005E\u0000\u0000\u03df\u03e1\u0001\u0000\u0000\u0000\u03e0\u03ca"+
		"\u0001\u0000\u0000\u0000\u03e0\u03cb\u0001\u0000\u0000\u0000\u03e0\u03cc"+
		"\u0001\u0000\u0000\u0000\u03e0\u03cd\u0001\u0000\u0000\u0000\u03e0\u03ce"+
		"\u0001\u0000\u0000\u0000\u03e0\u03cf\u0001\u0000\u0000\u0000\u03e0\u03d0"+
		"\u0001\u0000\u0000\u0000\u03e1a\u0001\u0000\u0000\u0000\u03e2\u03e6\u0005"+
		"F\u0000\u0000\u03e3\u03e5\u0005]\u0000\u0000\u03e4\u03e3\u0001\u0000\u0000"+
		"\u0000\u03e5\u03e8\u0001\u0000\u0000\u0000\u03e6\u03e4\u0001\u0000\u0000"+
		"\u0000\u03e6\u03e7\u0001\u0000\u0000\u0000\u03e7\u03e9\u0001\u0000\u0000"+
		"\u0000\u03e8\u03e6\u0001\u0000\u0000\u0000\u03e9\u03ed\u0005A\u0000\u0000"+
		"\u03ea\u03ec\u0005\u001f\u0000\u0000\u03eb\u03ea\u0001\u0000\u0000\u0000"+
		"\u03ec\u03ef\u0001\u0000\u0000\u0000\u03ed\u03eb\u0001\u0000\u0000\u0000"+
		"\u03ed\u03ee\u0001\u0000\u0000\u0000\u03ee\u03f0\u0001\u0000\u0000\u0000"+
		"\u03ef\u03ed\u0001\u0000\u0000\u0000\u03f0\u03f4\u0005C\u0000\u0000\u03f1"+
		"\u03f3\u0005]\u0000\u0000\u03f2\u03f1\u0001\u0000\u0000\u0000\u03f3\u03f6"+
		"\u0001\u0000\u0000\u0000\u03f4\u03f2\u0001\u0000\u0000\u0000\u03f4\u03f5"+
		"\u0001\u0000\u0000\u0000\u03f5\u03f7\u0001\u0000\u0000\u0000\u03f6\u03f4"+
		"\u0001\u0000\u0000\u0000\u03f7\u03f8\u0005A\u0000\u0000\u03f8\u03f9\u0005"+
		" \u0000\u0000\u03f9\u03fd\u0005C\u0000\u0000\u03fa\u03fc\u0005]\u0000"+
		"\u0000\u03fb\u03fa\u0001\u0000\u0000\u0000\u03fc\u03ff\u0001\u0000\u0000"+
		"\u0000\u03fd\u03fb\u0001\u0000\u0000\u0000\u03fd\u03fe\u0001\u0000\u0000"+
		"\u0000\u03fe\u0400\u0001\u0000\u0000\u0000\u03ff\u03fd\u0001\u0000\u0000"+
		"\u0000\u0400\u0401\u0005A\u0000\u0000\u0401\u0402\u0005 \u0000\u0000\u0402"+
		"\u0403\u0005G\u0000\u0000\u0403c\u0001\u0000\u0000\u0000\u0404\u0405\u0007"+
		"\t\u0000\u0000\u0405\u0406\u0005]\u0000\u0000\u0406\u0407\u0005J\u0000"+
		"\u0000\u0407\u0408\u0005\u001e\u0000\u0000\u0408\u0409\u0005]\u0000\u0000"+
		"\u0409\u0412\u0005H\u0000\u0000\u040a\u040f\u0003J%\u0000\u040b\u040c"+
		"\u0005C\u0000\u0000\u040c\u040e\u0003J%\u0000\u040d\u040b\u0001\u0000"+
		"\u0000\u0000\u040e\u0411\u0001\u0000\u0000\u0000\u040f\u040d\u0001\u0000"+
		"\u0000\u0000\u040f\u0410\u0001\u0000\u0000\u0000\u0410\u0413\u0001\u0000"+
		"\u0000\u0000\u0411\u040f\u0001\u0000\u0000\u0000\u0412\u040a\u0001\u0000"+
		"\u0000\u0000\u0412\u0413\u0001\u0000\u0000\u0000\u0413\u0414\u0001\u0000"+
		"\u0000\u0000\u0414\u0415\u0005I\u0000\u0000\u0415\u0416\u0005B\u0000\u0000"+
		"\u0416e\u0001\u0000\u0000\u0000\u0417\u0418\u0005>\u0000\u0000\u0418\u0419"+
		"\u0005]\u0000\u0000\u0419g\u0001\u0000\u0000\u0000\u041a\u041b\u0005\b"+
		"\u0000\u0000\u041b\u041f\u0005H\u0000\u0000\u041c\u041e\u0003J%\u0000"+
		"\u041d\u041c\u0001\u0000\u0000\u0000\u041e\u0421\u0001\u0000\u0000\u0000"+
		"\u041f\u041d\u0001\u0000\u0000\u0000\u041f\u0420\u0001\u0000\u0000\u0000"+
		"\u0420\u0422\u0001\u0000\u0000\u0000\u0421\u041f\u0001\u0000\u0000\u0000"+
		"\u0422\u042c\u0005I\u0000\u0000\u0423\u0428\u0005F\u0000\u0000\u0424\u0427"+
		"\u0003\u0002\u0001\u0000\u0425\u0427\u0003D\"\u0000\u0426\u0424\u0001"+
		"\u0000\u0000\u0000\u0426\u0425\u0001\u0000\u0000\u0000\u0427\u042a\u0001"+
		"\u0000\u0000\u0000\u0428\u0426\u0001\u0000\u0000\u0000\u0428\u0429\u0001"+
		"\u0000\u0000\u0000\u0429\u042b\u0001\u0000\u0000\u0000\u042a\u0428\u0001"+
		"\u0000\u0000\u0000\u042b\u042d\u0005G\u0000\u0000\u042c\u0423\u0001\u0000"+
		"\u0000\u0000\u042c\u042d\u0001\u0000\u0000\u0000\u042d\u0433\u0001\u0000"+
		"\u0000\u0000\u042e\u042f\u0005\t\u0000\u0000\u042f\u0430\u0005F\u0000"+
		"\u0000\u0430\u0431\u0003\u0002\u0001\u0000\u0431\u0432\u0005G\u0000\u0000"+
		"\u0432\u0434\u0001\u0000\u0000\u0000\u0433\u042e\u0001\u0000\u0000\u0000"+
		"\u0433\u0434\u0001\u0000\u0000\u0000\u0434i\u0001\u0000\u0000\u0000\u0088"+
		"mo\u0089\u008d\u0096\u00a0\u00a8\u00ae\u00b4\u00bd\u00c3\u00ca\u00ce\u00d3"+
		"\u00d9\u00db\u00eb\u00f0\u00f6\u00f8\u00fc\u0103\u0105\u010b\u010d\u0113"+
		"\u011a\u0121\u012c\u0143\u0149\u0150\u0152\u0156\u015c\u0168\u016d\u0174"+
		"\u0178\u017d\u0185\u0187\u018a\u0191\u019c\u01a3\u01af\u01b3\u01b8\u01bb"+
		"\u01bf\u01c2\u01c5\u01c8\u01cb\u01db\u01f5\u0206\u0211\u0219\u021c\u0222"+
		"\u022a\u0237\u023a\u0256\u025d\u0262\u0268\u026b\u026e\u0272\u0276\u0279"+
		"\u027e\u0281\u0286\u028c\u028e\u0295\u029b\u02a1\u02a7\u02aa\u02ae\u02b8"+
		"\u02bb\u02c0\u02c5\u02ce\u02d6\u02db\u02df\u0301\u030b\u0312\u0314\u031b"+
		"\u0325\u032b\u0336\u033e\u0343\u034c\u0354\u0357\u0360\u0363\u036a\u0370"+
		"\u0373\u0377\u037c\u0384\u038f\u03a2\u03ab\u03af\u03b4\u03be\u03c5\u03c8"+
		"\u03d6\u03db\u03e0\u03e6\u03ed\u03f4\u03fd\u040f\u0412\u041f\u0426\u0428"+
		"\u042c\u0433";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}