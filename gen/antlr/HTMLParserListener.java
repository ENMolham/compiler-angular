// Generated from E:/ITE 4 project/compiler2/Desighn_compiler_Angular/src/antlr/HTMLParser.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link HTMLParser}.
 */
public interface HTMLParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link HTMLParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(HTMLParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(HTMLParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterDeclarationStat(HTMLParser.DeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitDeclarationStat(HTMLParser.DeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlProgramStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlProgramStat(HTMLParser.HtmlProgramStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlProgramStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlProgramStat(HTMLParser.HtmlProgramStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CssProgramStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterCssProgramStat(HTMLParser.CssProgramStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CssProgramStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitCssProgramStat(HTMLParser.CssProgramStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VariableDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclarationStat(HTMLParser.VariableDeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VariableDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclarationStat(HTMLParser.VariableDeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportModelDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterImportModelDeclarationStat(HTMLParser.ImportModelDeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportModelDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitImportModelDeclarationStat(HTMLParser.ImportModelDeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExportModelDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterExportModelDeclarationStat(HTMLParser.ExportModelDeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExportModelDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitExportModelDeclarationStat(HTMLParser.ExportModelDeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunctionDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclarationStat(HTMLParser.FunctionDeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunctionDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclarationStat(HTMLParser.FunctionDeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclarationStat(HTMLParser.ClassDeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclarationStat(HTMLParser.ClassDeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code InterfaceDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceDeclarationStat(HTMLParser.InterfaceDeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code InterfaceDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceDeclarationStat(HTMLParser.InterfaceDeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectCreationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterObjectCreationStat(HTMLParser.ObjectCreationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectCreationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitObjectCreationStat(HTMLParser.ObjectCreationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EnumDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterEnumDeclarationStat(HTMLParser.EnumDeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EnumDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitEnumDeclarationStat(HTMLParser.EnumDeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConsolDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterConsolDeclarationStat(HTMLParser.ConsolDeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConsolDeclarationStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitConsolDeclarationStat(HTMLParser.ConsolDeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExpressionStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatementStat(HTMLParser.ExpressionStatementStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExpressionStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatementStat(HTMLParser.ExpressionStatementStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReturnStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatementStat(HTMLParser.ReturnStatementStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReturnStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatementStat(HTMLParser.ReturnStatementStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThrowStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterThrowStatementStat(HTMLParser.ThrowStatementStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThrowStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitThrowStatementStat(HTMLParser.ThrowStatementStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectClassStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterObjectClassStat(HTMLParser.ObjectClassStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectClassStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitObjectClassStat(HTMLParser.ObjectClassStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectInterfaceStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterObjectInterfaceStat(HTMLParser.ObjectInterfaceStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectInterfaceStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitObjectInterfaceStat(HTMLParser.ObjectInterfaceStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CallFunctiosStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterCallFunctiosStat(HTMLParser.CallFunctiosStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CallFunctiosStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitCallFunctiosStat(HTMLParser.CallFunctiosStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AssignmentStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentStat(HTMLParser.AssignmentStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AssignmentStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentStat(HTMLParser.AssignmentStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EmitStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterEmitStatementStat(HTMLParser.EmitStatementStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EmitStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitEmitStatementStat(HTMLParser.EmitStatementStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThisStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterThisStatementStat(HTMLParser.ThisStatementStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThisStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitThisStatementStat(HTMLParser.ThisStatementStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IfStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatementStat(HTMLParser.IfStatementStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IfStatementStat}
	 * labeled alternative in {@link HTMLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatementStat(HTMLParser.IfStatementStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ServiceDeclarationStat}
	 * labeled alternative in {@link HTMLParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterServiceDeclarationStat(HTMLParser.ServiceDeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ServiceDeclarationStat}
	 * labeled alternative in {@link HTMLParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitServiceDeclarationStat(HTMLParser.ServiceDeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ComponentDeclarationStat}
	 * labeled alternative in {@link HTMLParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterComponentDeclarationStat(HTMLParser.ComponentDeclarationStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ComponentDeclarationStat}
	 * labeled alternative in {@link HTMLParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitComponentDeclarationStat(HTMLParser.ComponentDeclarationStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code componentDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#componentDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterComponentDeclarationLabel(HTMLParser.ComponentDeclarationLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code componentDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#componentDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitComponentDeclarationLabel(HTMLParser.ComponentDeclarationLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code selectorLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void enterSelectorLabel(HTMLParser.SelectorLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code selectorLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void exitSelectorLabel(HTMLParser.SelectorLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code templateLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void enterTemplateLabel(HTMLParser.TemplateLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code templateLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void exitTemplateLabel(HTMLParser.TemplateLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code templateUrlLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void enterTemplateUrlLabel(HTMLParser.TemplateUrlLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code templateUrlLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void exitTemplateUrlLabel(HTMLParser.TemplateUrlLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code styleUrlsLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void enterStyleUrlsLabel(HTMLParser.StyleUrlsLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code styleUrlsLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void exitStyleUrlsLabel(HTMLParser.StyleUrlsLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code stylesLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void enterStylesLabel(HTMLParser.StylesLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code stylesLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void exitStylesLabel(HTMLParser.StylesLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code importsLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void enterImportsLabel(HTMLParser.ImportsLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code importsLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void exitImportsLabel(HTMLParser.ImportsLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code standaloneLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void enterStandaloneLabel(HTMLParser.StandaloneLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code standaloneLabel}
	 * labeled alternative in {@link HTMLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void exitStandaloneLabel(HTMLParser.StandaloneLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code serviceDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#serviceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterServiceDeclarationLabel(HTMLParser.ServiceDeclarationLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code serviceDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#serviceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitServiceDeclarationLabel(HTMLParser.ServiceDeclarationLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlProgramFull}
	 * labeled alternative in {@link HTMLParser#htmlProgram}.
	 * @param ctx the parse tree
	 */
	void enterHtmlProgramFull(HTMLParser.HtmlProgramFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlProgramFull}
	 * labeled alternative in {@link HTMLParser#htmlProgram}.
	 * @param ctx the parse tree
	 */
	void exitHtmlProgramFull(HTMLParser.HtmlProgramFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlProgramElement}
	 * labeled alternative in {@link HTMLParser#htmlProgram}.
	 * @param ctx the parse tree
	 */
	void enterHtmlProgramElement(HTMLParser.HtmlProgramElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlProgramElement}
	 * labeled alternative in {@link HTMLParser#htmlProgram}.
	 * @param ctx the parse tree
	 */
	void exitHtmlProgramElement(HTMLParser.HtmlProgramElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlElementSelfClosing}
	 * labeled alternative in {@link HTMLParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElementSelfClosing(HTMLParser.HtmlElementSelfClosingContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlElementSelfClosing}
	 * labeled alternative in {@link HTMLParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElementSelfClosing(HTMLParser.HtmlElementSelfClosingContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlElementWithChildren}
	 * labeled alternative in {@link HTMLParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElementWithChildren(HTMLParser.HtmlElementWithChildrenContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlElementWithChildren}
	 * labeled alternative in {@link HTMLParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElementWithChildren(HTMLParser.HtmlElementWithChildrenContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlContentInterpolation}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterHtmlContentInterpolation(HTMLParser.HtmlContentInterpolationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlContentInterpolation}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitHtmlContentInterpolation(HTMLParser.HtmlContentInterpolationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlContentString}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterHtmlContentString(HTMLParser.HtmlContentStringContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlContentString}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitHtmlContentString(HTMLParser.HtmlContentStringContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlContentIdentifier}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterHtmlContentIdentifier(HTMLParser.HtmlContentIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlContentIdentifier}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitHtmlContentIdentifier(HTMLParser.HtmlContentIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlContentIdentifierColon}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterHtmlContentIdentifierColon(HTMLParser.HtmlContentIdentifierColonContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlContentIdentifierColon}
	 * labeled alternative in {@link HTMLParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitHtmlContentIdentifierColon(HTMLParser.HtmlContentIdentifierColonContext ctx);
	/**
	 * Enter a parse tree produced by the {@code attributeString}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterAttributeString(HTMLParser.AttributeStringContext ctx);
	/**
	 * Exit a parse tree produced by the {@code attributeString}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitAttributeString(HTMLParser.AttributeStringContext ctx);
	/**
	 * Enter a parse tree produced by the {@code attributeQuoted}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterAttributeQuoted(HTMLParser.AttributeQuotedContext ctx);
	/**
	 * Exit a parse tree produced by the {@code attributeQuoted}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitAttributeQuoted(HTMLParser.AttributeQuotedContext ctx);
	/**
	 * Enter a parse tree produced by the {@code attributePropertyBinding}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterAttributePropertyBinding(HTMLParser.AttributePropertyBindingContext ctx);
	/**
	 * Exit a parse tree produced by the {@code attributePropertyBinding}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitAttributePropertyBinding(HTMLParser.AttributePropertyBindingContext ctx);
	/**
	 * Enter a parse tree produced by the {@code attributeEventBinding}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterAttributeEventBinding(HTMLParser.AttributeEventBindingContext ctx);
	/**
	 * Exit a parse tree produced by the {@code attributeEventBinding}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitAttributeEventBinding(HTMLParser.AttributeEventBindingContext ctx);
	/**
	 * Enter a parse tree produced by the {@code attributeTwoWayBinding}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterAttributeTwoWayBinding(HTMLParser.AttributeTwoWayBindingContext ctx);
	/**
	 * Exit a parse tree produced by the {@code attributeTwoWayBinding}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitAttributeTwoWayBinding(HTMLParser.AttributeTwoWayBindingContext ctx);
	/**
	 * Enter a parse tree produced by the {@code attributeColon}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterAttributeColon(HTMLParser.AttributeColonContext ctx);
	/**
	 * Exit a parse tree produced by the {@code attributeColon}
	 * labeled alternative in {@link HTMLParser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitAttributeColon(HTMLParser.AttributeColonContext ctx);
	/**
	 * Enter a parse tree produced by the {@code cssProgramFull}
	 * labeled alternative in {@link HTMLParser#cssProgram}.
	 * @param ctx the parse tree
	 */
	void enterCssProgramFull(HTMLParser.CssProgramFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code cssProgramFull}
	 * labeled alternative in {@link HTMLParser#cssProgram}.
	 * @param ctx the parse tree
	 */
	void exitCssProgramFull(HTMLParser.CssProgramFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code cssProgramRulesOnly}
	 * labeled alternative in {@link HTMLParser#cssProgram}.
	 * @param ctx the parse tree
	 */
	void enterCssProgramRulesOnly(HTMLParser.CssProgramRulesOnlyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code cssProgramRulesOnly}
	 * labeled alternative in {@link HTMLParser#cssProgram}.
	 * @param ctx the parse tree
	 */
	void exitCssProgramRulesOnly(HTMLParser.CssProgramRulesOnlyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code cssRuleStandard}
	 * labeled alternative in {@link HTMLParser#cssRule}.
	 * @param ctx the parse tree
	 */
	void enterCssRuleStandard(HTMLParser.CssRuleStandardContext ctx);
	/**
	 * Exit a parse tree produced by the {@code cssRuleStandard}
	 * labeled alternative in {@link HTMLParser#cssRule}.
	 * @param ctx the parse tree
	 */
	void exitCssRuleStandard(HTMLParser.CssRuleStandardContext ctx);
	/**
	 * Enter a parse tree produced by the {@code cssRulePseudo}
	 * labeled alternative in {@link HTMLParser#cssRule}.
	 * @param ctx the parse tree
	 */
	void enterCssRulePseudo(HTMLParser.CssRulePseudoContext ctx);
	/**
	 * Exit a parse tree produced by the {@code cssRulePseudo}
	 * labeled alternative in {@link HTMLParser#cssRule}.
	 * @param ctx the parse tree
	 */
	void exitCssRulePseudo(HTMLParser.CssRulePseudoContext ctx);
	/**
	 * Enter a parse tree produced by the {@code cssPropertyLabel}
	 * labeled alternative in {@link HTMLParser#cssProperty}.
	 * @param ctx the parse tree
	 */
	void enterCssPropertyLabel(HTMLParser.CssPropertyLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code cssPropertyLabel}
	 * labeled alternative in {@link HTMLParser#cssProperty}.
	 * @param ctx the parse tree
	 */
	void exitCssPropertyLabel(HTMLParser.CssPropertyLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code selectorCssLabel}
	 * labeled alternative in {@link HTMLParser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelectorCssLabel(HTMLParser.SelectorCssLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code selectorCssLabel}
	 * labeled alternative in {@link HTMLParser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelectorCssLabel(HTMLParser.SelectorCssLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleSelectorClass}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelectorClass(HTMLParser.SimpleSelectorClassContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleSelectorClass}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelectorClass(HTMLParser.SimpleSelectorClassContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleSelectorId}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelectorId(HTMLParser.SimpleSelectorIdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleSelectorId}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelectorId(HTMLParser.SimpleSelectorIdContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleSelectorIdentifier}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelectorIdentifier(HTMLParser.SimpleSelectorIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleSelectorIdentifier}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelectorIdentifier(HTMLParser.SimpleSelectorIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleSelectorElement}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelectorElement(HTMLParser.SimpleSelectorElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleSelectorElement}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelectorElement(HTMLParser.SimpleSelectorElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleSelectorLog}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelectorLog(HTMLParser.SimpleSelectorLogContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleSelectorLog}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelectorLog(HTMLParser.SimpleSelectorLogContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleSelectorAs}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelectorAs(HTMLParser.SimpleSelectorAsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleSelectorAs}
	 * labeled alternative in {@link HTMLParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelectorAs(HTMLParser.SimpleSelectorAsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code importModelLabel}
	 * labeled alternative in {@link HTMLParser#importModelDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterImportModelLabel(HTMLParser.ImportModelLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code importModelLabel}
	 * labeled alternative in {@link HTMLParser#importModelDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitImportModelLabel(HTMLParser.ImportModelLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code exportModelSimpleLabel}
	 * labeled alternative in {@link HTMLParser#exportModelDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterExportModelSimpleLabel(HTMLParser.ExportModelSimpleLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code exportModelSimpleLabel}
	 * labeled alternative in {@link HTMLParser#exportModelDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitExportModelSimpleLabel(HTMLParser.ExportModelSimpleLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code exportModelClassLabel}
	 * labeled alternative in {@link HTMLParser#exportModelDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterExportModelClassLabel(HTMLParser.ExportModelClassLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code exportModelClassLabel}
	 * labeled alternative in {@link HTMLParser#exportModelDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitExportModelClassLabel(HTMLParser.ExportModelClassLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code variableDeclarationBasic}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclarationBasic(HTMLParser.VariableDeclarationBasicContext ctx);
	/**
	 * Exit a parse tree produced by the {@code variableDeclarationBasic}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclarationBasic(HTMLParser.VariableDeclarationBasicContext ctx);
	/**
	 * Enter a parse tree produced by the {@code variableDeclarationArray}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclarationArray(HTMLParser.VariableDeclarationArrayContext ctx);
	/**
	 * Exit a parse tree produced by the {@code variableDeclarationArray}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclarationArray(HTMLParser.VariableDeclarationArrayContext ctx);
	/**
	 * Enter a parse tree produced by the {@code variableDeclarationSDoLar}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclarationSDoLar(HTMLParser.VariableDeclarationSDoLarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code variableDeclarationSDoLar}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclarationSDoLar(HTMLParser.VariableDeclarationSDoLarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code variableDeclarationDecorator}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclarationDecorator(HTMLParser.VariableDeclarationDecoratorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code variableDeclarationDecorator}
	 * labeled alternative in {@link HTMLParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclarationDecorator(HTMLParser.VariableDeclarationDecoratorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code decoratorFull}
	 * labeled alternative in {@link HTMLParser#decorator}.
	 * @param ctx the parse tree
	 */
	void enterDecoratorFull(HTMLParser.DecoratorFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code decoratorFull}
	 * labeled alternative in {@link HTMLParser#decorator}.
	 * @param ctx the parse tree
	 */
	void exitDecoratorFull(HTMLParser.DecoratorFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code typeAssertionLabel}
	 * labeled alternative in {@link HTMLParser#typeAssertion}.
	 * @param ctx the parse tree
	 */
	void enterTypeAssertionLabel(HTMLParser.TypeAssertionLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code typeAssertionLabel}
	 * labeled alternative in {@link HTMLParser#typeAssertion}.
	 * @param ctx the parse tree
	 */
	void exitTypeAssertionLabel(HTMLParser.TypeAssertionLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code enumDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#enumDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterEnumDeclarationLabel(HTMLParser.EnumDeclarationLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code enumDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#enumDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitEnumDeclarationLabel(HTMLParser.EnumDeclarationLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code enumeratorListLabel}
	 * labeled alternative in {@link HTMLParser#enumeratorList}.
	 * @param ctx the parse tree
	 */
	void enterEnumeratorListLabel(HTMLParser.EnumeratorListLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code enumeratorListLabel}
	 * labeled alternative in {@link HTMLParser#enumeratorList}.
	 * @param ctx the parse tree
	 */
	void exitEnumeratorListLabel(HTMLParser.EnumeratorListLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code enumValueLabel}
	 * labeled alternative in {@link HTMLParser#enumValue}.
	 * @param ctx the parse tree
	 */
	void enterEnumValueLabel(HTMLParser.EnumValueLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code enumValueLabel}
	 * labeled alternative in {@link HTMLParser#enumValue}.
	 * @param ctx the parse tree
	 */
	void exitEnumValueLabel(HTMLParser.EnumValueLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclarationLabel(HTMLParser.ClassDeclarationLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclarationLabel(HTMLParser.ClassDeclarationLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classBodyVariable}
	 * labeled alternative in {@link HTMLParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBodyVariable(HTMLParser.ClassBodyVariableContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classBodyVariable}
	 * labeled alternative in {@link HTMLParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBodyVariable(HTMLParser.ClassBodyVariableContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classBodyFunction}
	 * labeled alternative in {@link HTMLParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBodyFunction(HTMLParser.ClassBodyFunctionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classBodyFunction}
	 * labeled alternative in {@link HTMLParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBodyFunction(HTMLParser.ClassBodyFunctionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classBodyConstructor}
	 * labeled alternative in {@link HTMLParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBodyConstructor(HTMLParser.ClassBodyConstructorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classBodyConstructor}
	 * labeled alternative in {@link HTMLParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBodyConstructor(HTMLParser.ClassBodyConstructorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code objectClassLabel}
	 * labeled alternative in {@link HTMLParser#objectClass}.
	 * @param ctx the parse tree
	 */
	void enterObjectClassLabel(HTMLParser.ObjectClassLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code objectClassLabel}
	 * labeled alternative in {@link HTMLParser#objectClass}.
	 * @param ctx the parse tree
	 */
	void exitObjectClassLabel(HTMLParser.ObjectClassLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code interfaceDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#interfaceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceDeclarationLabel(HTMLParser.InterfaceDeclarationLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code interfaceDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#interfaceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceDeclarationLabel(HTMLParser.InterfaceDeclarationLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code objectInterfaceLabel}
	 * labeled alternative in {@link HTMLParser#objectInterface}.
	 * @param ctx the parse tree
	 */
	void enterObjectInterfaceLabel(HTMLParser.ObjectInterfaceLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code objectInterfaceLabel}
	 * labeled alternative in {@link HTMLParser#objectInterface}.
	 * @param ctx the parse tree
	 */
	void exitObjectInterfaceLabel(HTMLParser.ObjectInterfaceLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code objectInterfaceBodyLabel}
	 * labeled alternative in {@link HTMLParser#objectInterfaceBody}.
	 * @param ctx the parse tree
	 */
	void enterObjectInterfaceBodyLabel(HTMLParser.ObjectInterfaceBodyLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code objectInterfaceBodyLabel}
	 * labeled alternative in {@link HTMLParser#objectInterfaceBody}.
	 * @param ctx the parse tree
	 */
	void exitObjectInterfaceBodyLabel(HTMLParser.ObjectInterfaceBodyLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclarationLabel(HTMLParser.FunctionDeclarationLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclarationLabel(HTMLParser.FunctionDeclarationLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionDeclarationArrowOrAssign}
	 * labeled alternative in {@link HTMLParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclarationArrowOrAssign(HTMLParser.FunctionDeclarationArrowOrAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionDeclarationArrowOrAssign}
	 * labeled alternative in {@link HTMLParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclarationArrowOrAssign(HTMLParser.FunctionDeclarationArrowOrAssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionCallOrBlock}
	 * labeled alternative in {@link HTMLParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCallOrBlock(HTMLParser.FunctionCallOrBlockContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionCallOrBlock}
	 * labeled alternative in {@link HTMLParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCallOrBlock(HTMLParser.FunctionCallOrBlockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parameterListExpression}
	 * labeled alternative in {@link HTMLParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterListExpression(HTMLParser.ParameterListExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parameterListExpression}
	 * labeled alternative in {@link HTMLParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterListExpression(HTMLParser.ParameterListExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code callFunctionLabel}
	 * labeled alternative in {@link HTMLParser#callFunctios}.
	 * @param ctx the parse tree
	 */
	void enterCallFunctionLabel(HTMLParser.CallFunctionLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code callFunctionLabel}
	 * labeled alternative in {@link HTMLParser#callFunctios}.
	 * @param ctx the parse tree
	 */
	void exitCallFunctionLabel(HTMLParser.CallFunctionLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code callFunctionBacktick}
	 * labeled alternative in {@link HTMLParser#callFunctios}.
	 * @param ctx the parse tree
	 */
	void enterCallFunctionBacktick(HTMLParser.CallFunctionBacktickContext ctx);
	/**
	 * Exit a parse tree produced by the {@code callFunctionBacktick}
	 * labeled alternative in {@link HTMLParser#callFunctios}.
	 * @param ctx the parse tree
	 */
	void exitCallFunctionBacktick(HTMLParser.CallFunctionBacktickContext ctx);
	/**
	 * Enter a parse tree produced by the {@code constructorDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstructorDeclarationLabel(HTMLParser.ConstructorDeclarationLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code constructorDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstructorDeclarationLabel(HTMLParser.ConstructorDeclarationLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code consolDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#consolDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConsolDeclarationLabel(HTMLParser.ConsolDeclarationLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code consolDeclarationLabel}
	 * labeled alternative in {@link HTMLParser#consolDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConsolDeclarationLabel(HTMLParser.ConsolDeclarationLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code returnStatementLabel}
	 * labeled alternative in {@link HTMLParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatementLabel(HTMLParser.ReturnStatementLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code returnStatementLabel}
	 * labeled alternative in {@link HTMLParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatementLabel(HTMLParser.ReturnStatementLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code throwStatementLabel}
	 * labeled alternative in {@link HTMLParser#throwStatement}.
	 * @param ctx the parse tree
	 */
	void enterThrowStatementLabel(HTMLParser.ThrowStatementLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code throwStatementLabel}
	 * labeled alternative in {@link HTMLParser#throwStatement}.
	 * @param ctx the parse tree
	 */
	void exitThrowStatementLabel(HTMLParser.ThrowStatementLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionStatementLabel}
	 * labeled alternative in {@link HTMLParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatementLabel(HTMLParser.ExpressionStatementLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionStatementLabel}
	 * labeled alternative in {@link HTMLParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatementLabel(HTMLParser.ExpressionStatementLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionValue}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionValue(HTMLParser.ExpressionValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionValue}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionValue(HTMLParser.ExpressionValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionEnumValue}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionEnumValue(HTMLParser.ExpressionEnumValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionEnumValue}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionEnumValue(HTMLParser.ExpressionEnumValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionConsole}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionConsole(HTMLParser.ExpressionConsoleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionConsole}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionConsole(HTMLParser.ExpressionConsoleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionTupleLiteral}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionTupleLiteral(HTMLParser.ExpressionTupleLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionTupleLiteral}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionTupleLiteral(HTMLParser.ExpressionTupleLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionVariableDeclaration}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionVariableDeclaration(HTMLParser.ExpressionVariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionVariableDeclaration}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionVariableDeclaration(HTMLParser.ExpressionVariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionCallFunction}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionCallFunction(HTMLParser.ExpressionCallFunctionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionCallFunction}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionCallFunction(HTMLParser.ExpressionCallFunctionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionTypeAssertion}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionTypeAssertion(HTMLParser.ExpressionTypeAssertionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionTypeAssertion}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionTypeAssertion(HTMLParser.ExpressionTypeAssertionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionBracket}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionBracket(HTMLParser.ExpressionBracketContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionBracket}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionBracket(HTMLParser.ExpressionBracketContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionConstructor}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionConstructor(HTMLParser.ExpressionConstructorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionConstructor}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionConstructor(HTMLParser.ExpressionConstructorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionTrue}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionTrue(HTMLParser.ExpressionTrueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionTrue}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionTrue(HTMLParser.ExpressionTrueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionIdentifier}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionIdentifier(HTMLParser.ExpressionIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionIdentifier}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionIdentifier(HTMLParser.ExpressionIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionNot}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionNot(HTMLParser.ExpressionNotContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionNot}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionNot(HTMLParser.ExpressionNotContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionFalse}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionFalse(HTMLParser.ExpressionFalseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionFalse}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionFalse(HTMLParser.ExpressionFalseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionArrayLiteral}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionArrayLiteral(HTMLParser.ExpressionArrayLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionArrayLiteral}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionArrayLiteral(HTMLParser.ExpressionArrayLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionString}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionString(HTMLParser.ExpressionStringContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionString}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionString(HTMLParser.ExpressionStringContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionNull}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionNull(HTMLParser.ExpressionNullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionNull}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionNull(HTMLParser.ExpressionNullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionOr}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionOr(HTMLParser.ExpressionOrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionOr}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionOr(HTMLParser.ExpressionOrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionDotIdentifier}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionDotIdentifier(HTMLParser.ExpressionDotIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionDotIdentifier}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionDotIdentifier(HTMLParser.ExpressionDotIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionObjectLiteral}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionObjectLiteral(HTMLParser.ExpressionObjectLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionObjectLiteral}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionObjectLiteral(HTMLParser.ExpressionObjectLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionThis}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionThis(HTMLParser.ExpressionThisContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionThis}
	 * labeled alternative in {@link HTMLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionThis(HTMLParser.ExpressionThisContext ctx);
	/**
	 * Enter a parse tree produced by the {@code blockLabel}
	 * labeled alternative in {@link HTMLParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlockLabel(HTMLParser.BlockLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code blockLabel}
	 * labeled alternative in {@link HTMLParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlockLabel(HTMLParser.BlockLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code thisStatementLabel}
	 * labeled alternative in {@link HTMLParser#thisStatement}.
	 * @param ctx the parse tree
	 */
	void enterThisStatementLabel(HTMLParser.ThisStatementLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code thisStatementLabel}
	 * labeled alternative in {@link HTMLParser#thisStatement}.
	 * @param ctx the parse tree
	 */
	void exitThisStatementLabel(HTMLParser.ThisStatementLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code emitStatementLabel}
	 * labeled alternative in {@link HTMLParser#emitStatement}.
	 * @param ctx the parse tree
	 */
	void enterEmitStatementLabel(HTMLParser.EmitStatementLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code emitStatementLabel}
	 * labeled alternative in {@link HTMLParser#emitStatement}.
	 * @param ctx the parse tree
	 */
	void exitEmitStatementLabel(HTMLParser.EmitStatementLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code objectLiteralLabel}
	 * labeled alternative in {@link HTMLParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteralLabel(HTMLParser.ObjectLiteralLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code objectLiteralLabel}
	 * labeled alternative in {@link HTMLParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteralLabel(HTMLParser.ObjectLiteralLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code objectPropertyLabel}
	 * labeled alternative in {@link HTMLParser#objectProperty}.
	 * @param ctx the parse tree
	 */
	void enterObjectPropertyLabel(HTMLParser.ObjectPropertyLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code objectPropertyLabel}
	 * labeled alternative in {@link HTMLParser#objectProperty}.
	 * @param ctx the parse tree
	 */
	void exitObjectPropertyLabel(HTMLParser.ObjectPropertyLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayLiteralValueLabel}
	 * labeled alternative in {@link HTMLParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void enterArrayLiteralValueLabel(HTMLParser.ArrayLiteralValueLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayLiteralValueLabel}
	 * labeled alternative in {@link HTMLParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void exitArrayLiteralValueLabel(HTMLParser.ArrayLiteralValueLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayLiteralStringLabel}
	 * labeled alternative in {@link HTMLParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void enterArrayLiteralStringLabel(HTMLParser.ArrayLiteralStringLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayLiteralStringLabel}
	 * labeled alternative in {@link HTMLParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void exitArrayLiteralStringLabel(HTMLParser.ArrayLiteralStringLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayLiteralComplexLabel}
	 * labeled alternative in {@link HTMLParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void enterArrayLiteralComplexLabel(HTMLParser.ArrayLiteralComplexLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayLiteralComplexLabel}
	 * labeled alternative in {@link HTMLParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void exitArrayLiteralComplexLabel(HTMLParser.ArrayLiteralComplexLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code tupleLiteralLabel}
	 * labeled alternative in {@link HTMLParser#tupleLiteral}.
	 * @param ctx the parse tree
	 */
	void enterTupleLiteralLabel(HTMLParser.TupleLiteralLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code tupleLiteralLabel}
	 * labeled alternative in {@link HTMLParser#tupleLiteral}.
	 * @param ctx the parse tree
	 */
	void exitTupleLiteralLabel(HTMLParser.TupleLiteralLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ngForDirectiveLabel}
	 * labeled alternative in {@link HTMLParser#ngDirective}.
	 * @param ctx the parse tree
	 */
	void enterNgForDirectiveLabel(HTMLParser.NgForDirectiveLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ngForDirectiveLabel}
	 * labeled alternative in {@link HTMLParser#ngDirective}.
	 * @param ctx the parse tree
	 */
	void exitNgForDirectiveLabel(HTMLParser.NgForDirectiveLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ngIfDirectiveLabel}
	 * labeled alternative in {@link HTMLParser#ngDirective}.
	 * @param ctx the parse tree
	 */
	void enterNgIfDirectiveLabel(HTMLParser.NgIfDirectiveLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ngIfDirectiveLabel}
	 * labeled alternative in {@link HTMLParser#ngDirective}.
	 * @param ctx the parse tree
	 */
	void exitNgIfDirectiveLabel(HTMLParser.NgIfDirectiveLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numberTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterNumberTypeLabel(HTMLParser.NumberTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numberTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitNumberTypeLabel(HTMLParser.NumberTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numberArrayTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterNumberArrayTypeLabel(HTMLParser.NumberArrayTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numberArrayTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitNumberArrayTypeLabel(HTMLParser.NumberArrayTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code stringTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterStringTypeLabel(HTMLParser.StringTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code stringTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitStringTypeLabel(HTMLParser.StringTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code booleanTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterBooleanTypeLabel(HTMLParser.BooleanTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code booleanTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitBooleanTypeLabel(HTMLParser.BooleanTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayGenericTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterArrayGenericTypeLabel(HTMLParser.ArrayGenericTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayGenericTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitArrayGenericTypeLabel(HTMLParser.ArrayGenericTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code tupleTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterTupleTypeLabel(HTMLParser.TupleTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code tupleTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitTupleTypeLabel(HTMLParser.TupleTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code enumTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterEnumTypeLabel(HTMLParser.EnumTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code enumTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitEnumTypeLabel(HTMLParser.EnumTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code anyTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterAnyTypeLabel(HTMLParser.AnyTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code anyTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitAnyTypeLabel(HTMLParser.AnyTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code voidTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterVoidTypeLabel(HTMLParser.VoidTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code voidTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitVoidTypeLabel(HTMLParser.VoidTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code identifierTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierTypeLabel(HTMLParser.IdentifierTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code identifierTypeLabel}
	 * labeled alternative in {@link HTMLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierTypeLabel(HTMLParser.IdentifierTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code assignmentExpressionLabel}
	 * labeled alternative in {@link HTMLParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentExpressionLabel(HTMLParser.AssignmentExpressionLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code assignmentExpressionLabel}
	 * labeled alternative in {@link HTMLParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentExpressionLabel(HTMLParser.AssignmentExpressionLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code assignmentAnyTypeLabel}
	 * labeled alternative in {@link HTMLParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentAnyTypeLabel(HTMLParser.AssignmentAnyTypeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code assignmentAnyTypeLabel}
	 * labeled alternative in {@link HTMLParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentAnyTypeLabel(HTMLParser.AssignmentAnyTypeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code anyValueLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void enterAnyValueLabel(HTMLParser.AnyValueLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code anyValueLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void exitAnyValueLabel(HTMLParser.AnyValueLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code anyColorCodeLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void enterAnyColorCodeLabel(HTMLParser.AnyColorCodeLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code anyColorCodeLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void exitAnyColorCodeLabel(HTMLParser.AnyColorCodeLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code anyIdentifierLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void enterAnyIdentifierLabel(HTMLParser.AnyIdentifierLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code anyIdentifierLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void exitAnyIdentifierLabel(HTMLParser.AnyIdentifierLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code anyNumberLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void enterAnyNumberLabel(HTMLParser.AnyNumberLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code anyNumberLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void exitAnyNumberLabel(HTMLParser.AnyNumberLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code anyStringLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void enterAnyStringLabel(HTMLParser.AnyStringLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code anyStringLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void exitAnyStringLabel(HTMLParser.AnyStringLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code anyAnyLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void enterAnyAnyLabel(HTMLParser.AnyAnyLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code anyAnyLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void exitAnyAnyLabel(HTMLParser.AnyAnyLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code anyArrayProductLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void enterAnyArrayProductLabel(HTMLParser.AnyArrayProductLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code anyArrayProductLabel}
	 * labeled alternative in {@link HTMLParser#any_type}.
	 * @param ctx the parse tree
	 */
	void exitAnyArrayProductLabel(HTMLParser.AnyArrayProductLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code productObjectLabel}
	 * labeled alternative in {@link HTMLParser#product}.
	 * @param ctx the parse tree
	 */
	void enterProductObjectLabel(HTMLParser.ProductObjectLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code productObjectLabel}
	 * labeled alternative in {@link HTMLParser#product}.
	 * @param ctx the parse tree
	 */
	void exitProductObjectLabel(HTMLParser.ProductObjectLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code objectCreationLabel}
	 * labeled alternative in {@link HTMLParser#objectCreation}.
	 * @param ctx the parse tree
	 */
	void enterObjectCreationLabel(HTMLParser.ObjectCreationLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code objectCreationLabel}
	 * labeled alternative in {@link HTMLParser#objectCreation}.
	 * @param ctx the parse tree
	 */
	void exitObjectCreationLabel(HTMLParser.ObjectCreationLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code spreadElementLabel}
	 * labeled alternative in {@link HTMLParser#spreadElement}.
	 * @param ctx the parse tree
	 */
	void enterSpreadElementLabel(HTMLParser.SpreadElementLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code spreadElementLabel}
	 * labeled alternative in {@link HTMLParser#spreadElement}.
	 * @param ctx the parse tree
	 */
	void exitSpreadElementLabel(HTMLParser.SpreadElementLabelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ifStatementLabel}
	 * labeled alternative in {@link HTMLParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatementLabel(HTMLParser.IfStatementLabelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ifStatementLabel}
	 * labeled alternative in {@link HTMLParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatementLabel(HTMLParser.IfStatementLabelContext ctx);
}