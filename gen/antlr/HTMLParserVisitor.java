// Generated from E:/ITE 4 project/compiler2/Desighn_compiler_Angular/src/antlr/HTMLParser.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link HTMLParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface HTMLParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link HTMLParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(HTMLParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarationStat(HTMLParser.DeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlProgramStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlProgramStat(HTMLParser.HtmlProgramStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CssProgramStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssProgramStat(HTMLParser.CssProgramStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VariableDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclarationStat(HTMLParser.VariableDeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportModelDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportModelDeclarationStat(HTMLParser.ImportModelDeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExportModelDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportModelDeclarationStat(HTMLParser.ExportModelDeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclarationStat(HTMLParser.FunctionDeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclarationStat(HTMLParser.ClassDeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InterfaceDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceDeclarationStat(HTMLParser.InterfaceDeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectCreationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectCreationStat(HTMLParser.ObjectCreationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EnumDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumDeclarationStat(HTMLParser.EnumDeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConsolDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConsolDeclarationStat(HTMLParser.ConsolDeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExpressionStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatementStat(HTMLParser.ExpressionStatementStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ReturnStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatementStat(HTMLParser.ReturnStatementStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThrowStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThrowStatementStat(HTMLParser.ThrowStatementStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectClassStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectClassStat(HTMLParser.ObjectClassStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectInterfaceStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectInterfaceStat(HTMLParser.ObjectInterfaceStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CallFunctiosStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallFunctiosStat(HTMLParser.CallFunctiosStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AssignmentStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentStat(HTMLParser.AssignmentStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EmitStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmitStatementStat(HTMLParser.EmitStatementStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThisStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisStatementStat(HTMLParser.ThisStatementStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatementStat(HTMLParser.IfStatementStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ServiceDeclarationStat}
	 * labeled alternative in {@link HTMLParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceDeclarationStat(HTMLParser.ServiceDeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComponentDeclarationStat}
	 * labeled alternative in {@link HTMLParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentDeclarationStat(HTMLParser.ComponentDeclarationStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code componentDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#componentDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentDeclarationLabel(HTMLParser.ComponentDeclarationLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code selectorLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorLabel(HTMLParser.SelectorLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code templateLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateLabel(HTMLParser.TemplateLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code templateUrlLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateUrlLabel(HTMLParser.TemplateUrlLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code styleUrlsLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyleUrlsLabel(HTMLParser.StyleUrlsLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stylesLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStylesLabel(HTMLParser.StylesLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code importsLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportsLabel(HTMLParser.ImportsLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code standaloneLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStandaloneLabel(HTMLParser.StandaloneLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code serviceDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#serviceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceDeclarationLabel(HTMLParser.ServiceDeclarationLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlProgramFull}
	 * labeled alternative in {@link HTMLParser#htmlProgram}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlProgramFull(HTMLParser.HtmlProgramFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlProgramElement}
	 * labeled alternative in {@link HTMLParser#htmlProgram}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlProgramElement(HTMLParser.HtmlProgramElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlElementSelfClosing}
	 * labeled alternative in {@link HTMLParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElementSelfClosing(HTMLParser.HtmlElementSelfClosingContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlElementWithChildren}
	 * labeled alternative in {@link HTMLParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElementWithChildren(HTMLParser.HtmlElementWithChildrenContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlContentInterpolation}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlContentInterpolation(HTMLParser.HtmlContentInterpolationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlContentString}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlContentString(HTMLParser.HtmlContentStringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlContentIdentifier}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlContentIdentifier(HTMLParser.HtmlContentIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlContentIdentifierColon}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlContentIdentifierColon(HTMLParser.HtmlContentIdentifierColonContext ctx);
	/**
	 * Visit a parse tree produced by the {@code attributeString}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributeString(HTMLParser.AttributeStringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code attributeQuoted}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributeQuoted(HTMLParser.AttributeQuotedContext ctx);
	/**
	 * Visit a parse tree produced by the {@code attributePropertyBinding}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributePropertyBinding(HTMLParser.AttributePropertyBindingContext ctx);
	/**
	 * Visit a parse tree produced by the {@code attributeEventBinding}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributeEventBinding(HTMLParser.AttributeEventBindingContext ctx);
	/**
	 * Visit a parse tree produced by the {@code attributeTwoWayBinding}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributeTwoWayBinding(HTMLParser.AttributeTwoWayBindingContext ctx);
	/**
	 * Visit a parse tree produced by the {@code attributeColon}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributeColon(HTMLParser.AttributeColonContext ctx);
	/**
	 * Visit a parse tree produced by the {@code cssProgramFull}
	 * labeled alternative in {@link HTMLParser#cssProgram}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssProgramFull(HTMLParser.CssProgramFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code cssProgramRulesOnly}
	 * labeled alternative in {@link HTMLParser#cssProgram}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssProgramRulesOnly(HTMLParser.CssProgramRulesOnlyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code cssRuleStandard}
	 * labeled alternative in {@link HTMLParser#cssRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssRuleStandard(HTMLParser.CssRuleStandardContext ctx);
	/**
	 * Visit a parse tree produced by the {@code cssRulePseudo}
	 * labeled alternative in {@link HTMLParser#cssRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssRulePseudo(HTMLParser.CssRulePseudoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code cssPropertyLabel}
	 * labeled alternative in {@link HTMLParser#cssProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssPropertyLabel(HTMLParser.CssPropertyLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code selectorCssLabel}
	 * labeled alternative in {@link HTMLParser#selector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorCssLabel(HTMLParser.SelectorCssLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleSelectorClass}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleSelectorClass(HTMLParser.SimpleSelectorClassContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleSelectorId}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleSelectorId(HTMLParser.SimpleSelectorIdContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleSelectorIdentifier}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleSelectorIdentifier(HTMLParser.SimpleSelectorIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleSelectorElement}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleSelectorElement(HTMLParser.SimpleSelectorElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleSelectorLog}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleSelectorLog(HTMLParser.SimpleSelectorLogContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleSelectorAs}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleSelectorAs(HTMLParser.SimpleSelectorAsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code importModelLabel}
	 * labeled alternative in {@link HTMLParser#importModelDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportModelLabel(HTMLParser.ImportModelLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code exportModelSimpleLabel}
	 * labeled alternative in {@link HTMLParser#exportModelDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportModelSimpleLabel(HTMLParser.ExportModelSimpleLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code exportModelClassLabel}
	 * labeled alternative in {@link HTMLParser#exportModelDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportModelClassLabel(HTMLParser.ExportModelClassLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code variableDeclarationBasic}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclarationBasic(HTMLParser.VariableDeclarationBasicContext ctx);
	/**
	 * Visit a parse tree produced by the {@code variableDeclarationArray}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclarationArray(HTMLParser.VariableDeclarationArrayContext ctx);
	/**
	 * Visit a parse tree produced by the {@code variableDeclarationSDoLar}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclarationSDoLar(HTMLParser.VariableDeclarationSDoLarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code variableDeclarationDecorator}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclarationDecorator(HTMLParser.VariableDeclarationDecoratorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code decoratorFull}
	 * labeled alternative in {@link HTMLParser#decorator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecoratorFull(HTMLParser.DecoratorFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code typeAssertionLabel}
	 * labeled alternative in {@link HTMLParser#typeAssertion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeAssertionLabel(HTMLParser.TypeAssertionLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code enumDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#enumDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumDeclarationLabel(HTMLParser.EnumDeclarationLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code enumeratorListLabel}
	 * labeled alternative in {@link HTMLParser#enumeratorList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumeratorListLabel(HTMLParser.EnumeratorListLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code enumValueLabel}
	 * labeled alternative in {@link HTMLParser#enumValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumValueLabel(HTMLParser.EnumValueLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclarationLabel(HTMLParser.ClassDeclarationLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classBodyVariable}
	 * labeled alternative in {@link HTMLParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBodyVariable(HTMLParser.ClassBodyVariableContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classBodyFunction}
	 * labeled alternative in {@link HTMLParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBodyFunction(HTMLParser.ClassBodyFunctionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classBodyConstructor}
	 * labeled alternative in {@link HTMLParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBodyConstructor(HTMLParser.ClassBodyConstructorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code objectClassLabel}
	 * labeled alternative in {@link HTMLParser#objectClass}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectClassLabel(HTMLParser.ObjectClassLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code interfaceDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#interfaceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceDeclarationLabel(HTMLParser.InterfaceDeclarationLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code objectInterfaceLabel}
	 * labeled alternative in {@link HTMLParser#objectInterface}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectInterfaceLabel(HTMLParser.ObjectInterfaceLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code objectInterfaceBodyLabel}
	 * labeled alternative in {@link HTMLParser#objectInterfaceBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectInterfaceBodyLabel(HTMLParser.ObjectInterfaceBodyLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code functionDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclarationLabel(HTMLParser.FunctionDeclarationLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code functionDeclarationArrowOrAssign}
	 * labeled alternative in {@link HTMLParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclarationArrowOrAssign(HTMLParser.FunctionDeclarationArrowOrAssignContext ctx);
	/**
	 * Visit a parse tree produced by the {@code functionCallOrBlock}
	 * labeled alternative in {@link HTMLParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCallOrBlock(HTMLParser.FunctionCallOrBlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parameterListExpression}
	 * labeled alternative in {@link HTMLParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterListExpression(HTMLParser.ParameterListExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code callFunctionLabel}
	 * labeled alternative in {@link HTMLParser#callFunctios}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallFunctionLabel(HTMLParser.CallFunctionLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code callFunctionBacktick}
	 * labeled alternative in {@link HTMLParser#callFunctios}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallFunctionBacktick(HTMLParser.CallFunctionBacktickContext ctx);
	/**
	 * Visit a parse tree produced by the {@code constructorDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDeclarationLabel(HTMLParser.ConstructorDeclarationLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code consolDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#consolDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConsolDeclarationLabel(HTMLParser.ConsolDeclarationLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code returnStatementLabel}
	 * labeled alternative in {@link HTMLParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatementLabel(HTMLParser.ReturnStatementLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code throwStatementLabel}
	 * labeled alternative in {@link HTMLParser#throwStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThrowStatementLabel(HTMLParser.ThrowStatementLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionStatementLabel}
	 * labeled alternative in {@link HTMLParser#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatementLabel(HTMLParser.ExpressionStatementLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionValue}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionValue(HTMLParser.ExpressionValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionEnumValue}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionEnumValue(HTMLParser.ExpressionEnumValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionConsole}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionConsole(HTMLParser.ExpressionConsoleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionTupleLiteral}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionTupleLiteral(HTMLParser.ExpressionTupleLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionVariableDeclaration}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionVariableDeclaration(HTMLParser.ExpressionVariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionCallFunction}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionCallFunction(HTMLParser.ExpressionCallFunctionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionTypeAssertion}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionTypeAssertion(HTMLParser.ExpressionTypeAssertionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionBracket}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionBracket(HTMLParser.ExpressionBracketContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionConstructor}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionConstructor(HTMLParser.ExpressionConstructorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionTrue}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionTrue(HTMLParser.ExpressionTrueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionIdentifier}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionIdentifier(HTMLParser.ExpressionIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionNot}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionNot(HTMLParser.ExpressionNotContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionFalse}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionFalse(HTMLParser.ExpressionFalseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionArrayLiteral}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionArrayLiteral(HTMLParser.ExpressionArrayLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionString}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionString(HTMLParser.ExpressionStringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionNull}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionNull(HTMLParser.ExpressionNullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionOr}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionOr(HTMLParser.ExpressionOrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionDotIdentifier}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionDotIdentifier(HTMLParser.ExpressionDotIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionObjectLiteral}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionObjectLiteral(HTMLParser.ExpressionObjectLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionThis}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionThis(HTMLParser.ExpressionThisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code blockLabel}
	 * labeled alternative in {@link HTMLParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockLabel(HTMLParser.BlockLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code thisStatementLabel}
	 * labeled alternative in {@link HTMLParser#thisStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisStatementLabel(HTMLParser.ThisStatementLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code emitStatementLabel}
	 * labeled alternative in {@link HTMLParser#emitStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmitStatementLabel(HTMLParser.EmitStatementLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code objectLiteralLabel}
	 * labeled alternative in {@link HTMLParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteralLabel(HTMLParser.ObjectLiteralLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code objectPropertyLabel}
	 * labeled alternative in {@link HTMLParser#objectProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectPropertyLabel(HTMLParser.ObjectPropertyLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayLiteralValueLabel}
	 * labeled alternative in {@link HTMLParser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLiteralValueLabel(HTMLParser.ArrayLiteralValueLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayLiteralStringLabel}
	 * labeled alternative in {@link HTMLParser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLiteralStringLabel(HTMLParser.ArrayLiteralStringLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayLiteralComplexLabel}
	 * labeled alternative in {@link HTMLParser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLiteralComplexLabel(HTMLParser.ArrayLiteralComplexLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code tupleLiteralLabel}
	 * labeled alternative in {@link HTMLParser#tupleLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTupleLiteralLabel(HTMLParser.TupleLiteralLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ngForDirectiveLabel}
	 * labeled alternative in {@link HTMLParser#ngDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgForDirectiveLabel(HTMLParser.NgForDirectiveLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ngIfDirectiveLabel}
	 * labeled alternative in {@link HTMLParser#ngDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgIfDirectiveLabel(HTMLParser.NgIfDirectiveLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numberTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberTypeLabel(HTMLParser.NumberTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numberArrayTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberArrayTypeLabel(HTMLParser.NumberArrayTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stringTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringTypeLabel(HTMLParser.StringTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code booleanTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleanTypeLabel(HTMLParser.BooleanTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayGenericTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayGenericTypeLabel(HTMLParser.ArrayGenericTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code tupleTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTupleTypeLabel(HTMLParser.TupleTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code enumTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumTypeLabel(HTMLParser.EnumTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code anyTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyTypeLabel(HTMLParser.AnyTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code voidTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVoidTypeLabel(HTMLParser.VoidTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code identifierTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierTypeLabel(HTMLParser.IdentifierTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assignmentExpressionLabel}
	 * labeled alternative in {@link HTMLParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentExpressionLabel(HTMLParser.AssignmentExpressionLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assignmentAnyTypeLabel}
	 * labeled alternative in {@link HTMLParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentAnyTypeLabel(HTMLParser.AssignmentAnyTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code anyValueLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyValueLabel(HTMLParser.AnyValueLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code anyColorCodeLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyColorCodeLabel(HTMLParser.AnyColorCodeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code anyIdentifierLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyIdentifierLabel(HTMLParser.AnyIdentifierLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code anyNumberLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyNumberLabel(HTMLParser.AnyNumberLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code anyStringLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyStringLabel(HTMLParser.AnyStringLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code anyAnyLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyAnyLabel(HTMLParser.AnyAnyLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code anyArrayProductLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyArrayProductLabel(HTMLParser.AnyArrayProductLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code productObjectLabel}
	 * labeled alternative in {@link HTMLParser#product}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProductObjectLabel(HTMLParser.ProductObjectLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code objectCreationLabel}
	 * labeled alternative in {@link HTMLParser#objectCreation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectCreationLabel(HTMLParser.ObjectCreationLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code spreadElementLabel}
	 * labeled alternative in {@link HTMLParser#spreadElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpreadElementLabel(HTMLParser.SpreadElementLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ifStatementLabel}
	 * labeled alternative in {@link HTMLParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatementLabel(HTMLParser.IfStatementLabelContext ctx);
}