package GENERATE;
import antlr.HTMLParser;
import antlr.HTMLParserBaseVisitor;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CodeGenerator extends HTMLParserBaseVisitor<String> {
    FileWriter tsWriter;

    public CodeGenerator(String fileName) {
        try {
            tsWriter = new FileWriter(fileName);
        } catch (IOException e) {
            throw new RuntimeException("❌ Error while creating code file: " + fileName, e);
        }
    }

    void writeToFile(String content, FileWriter writer) {
        try {
            writer.write(content);
        } catch (IOException e) {
            System.err.println("❌ Writing error: " + e.getMessage());
        }
    }

    public void closeWriters() {
        try {
            tsWriter.close();
        } catch (IOException e) {
            System.err.println("❌ Closing error: " + e.getMessage());
        }
    }
    private String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }


    @Override
    public String visitProgram(HTMLParser.ProgramContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (ctx.statement() != null && !ctx.statement().isEmpty()) {
            for (HTMLParser.StatementContext stmtCtx : ctx.statement()) {
                String stmtCode = visit(stmtCtx);
                if (stmtCode != null && !stmtCode.isEmpty()) {
                    sb.append(stmtCode).append("\n");
                    writeToFile(stmtCode + "\n", tsWriter);
                }
            }
        } else {
            System.out.println("No statements found in the program!");
        }
        return sb.toString();
    }

    @Override
    public String visitDeclarationStat(HTMLParser.DeclarationStatContext ctx) {
        return visit(ctx.declaration());
    }

    @Override
    public String visitHtmlProgramStat(HTMLParser.HtmlProgramStatContext ctx) {
        return visit(ctx.htmlProgram());
    }

    @Override
    public String visitCssProgramStat(HTMLParser.CssProgramStatContext ctx) {
        return visit(ctx.cssProgram());
    }

    @Override
    public String visitVariableDeclarationStat(HTMLParser.VariableDeclarationStatContext ctx) {
        return visit(ctx.variableDeclaration());
    }

    @Override
    public String visitImportModelDeclarationStat(HTMLParser.ImportModelDeclarationStatContext ctx) {
        return visit(ctx.importModelDeclaration());
    }

    @Override
    public String visitExportModelDeclarationStat(HTMLParser.ExportModelDeclarationStatContext ctx) {
        return visit(ctx.exportModelDeclaration());
    }

    @Override
    public String visitFunctionDeclarationStat(HTMLParser.FunctionDeclarationStatContext ctx) {
        return visit(ctx.functionDeclaration());
    }

    @Override
    public String visitClassDeclarationStat(HTMLParser.ClassDeclarationStatContext ctx) {
        return visit(ctx.classDeclaration());
    }

    @Override
    public String visitInterfaceDeclarationStat(HTMLParser.InterfaceDeclarationStatContext ctx) {
        return visit(ctx.interfaceDeclaration());
    }

    @Override
    public String visitObjectCreationStat(HTMLParser.ObjectCreationStatContext ctx) {
        return visit(ctx.objectCreation());
    }

    @Override
    public String visitEnumDeclarationStat(HTMLParser.EnumDeclarationStatContext ctx) {
        return visit(ctx.enumDeclaration());
    }

    @Override
    public String visitConsolDeclarationStat(HTMLParser.ConsolDeclarationStatContext ctx) {
        return visit(ctx.consolDeclaration());
    }

    @Override
    public String visitExpressionStatementStat(HTMLParser.ExpressionStatementStatContext ctx) {
        return visit(ctx.expressionStatement());
    }

    @Override
    public String visitReturnStatementStat(HTMLParser.ReturnStatementStatContext ctx) {
        return visit(ctx.returnStatement());
    }

    @Override
    public String visitThrowStatementStat(HTMLParser.ThrowStatementStatContext ctx) {
        return visit(ctx.throwStatement());
    }

    @Override
    public String visitObjectClassStat(HTMLParser.ObjectClassStatContext ctx) {
        return visit(ctx.objectClass());
    }

    @Override
    public String visitObjectInterfaceStat(HTMLParser.ObjectInterfaceStatContext ctx) {
        return visit(ctx.objectInterface());
    }

    @Override
    public String visitCallFunctiosStat(HTMLParser.CallFunctiosStatContext ctx) {
        return visit(ctx.callFunctios());
    }

    @Override
    public String visitAssignmentStat(HTMLParser.AssignmentStatContext ctx) {
        return visit(ctx.assignment());
    }

    @Override
    public String visitEmitStatementStat(HTMLParser.EmitStatementStatContext ctx) {
        return visit(ctx.emitStatement());
    }

    @Override
    public String visitThisStatementStat(HTMLParser.ThisStatementStatContext ctx) {
        return visit(ctx.thisStatement());
    }

    @Override
    public String visitIfStatementStat(HTMLParser.IfStatementStatContext ctx) {
        return visit(ctx.ifStatement());
    }


    @Override
    public String visitServiceDeclarationStat(HTMLParser.ServiceDeclarationStatContext ctx) {
        String serviceCode = visit(ctx.serviceDeclaration());
        return serviceCode;
    }


    @Override
    public String visitComponentDeclarationStat(HTMLParser.ComponentDeclarationStatContext ctx) {
        String componentCode = visit(ctx.componentDeclaration());
        return componentCode;
    }


    @Override
    public String visitComponentDeclarationLabel(HTMLParser.ComponentDeclarationLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("@Component({\n");
        for (HTMLParser.ComponentBodyContext bodyCtx : ctx.componentBody()) {
            String bodyCode = visit(bodyCtx); // زيارة كل componentBody
            if (bodyCode != null && !bodyCode.isEmpty()) {
                sb.append("  ").append(bodyCode).append(",\n");
            }
        }
        sb.append("})\n");
        return sb.toString();
    }


    @Override
    public String visitSelectorLabel(HTMLParser.SelectorLabelContext ctx) {
        StringBuilder stringBuilder = new StringBuilder();
        String selector = ctx.STRING_CONTENT().getText().replace("\"", "");
        stringBuilder.append("selector: ").append(selector);
        return stringBuilder.toString();
    }

    @Override
    public String visitTemplateLabel(HTMLParser.TemplateLabelContext ctx) {
        StringBuilder stringBuilder = new StringBuilder();
        String htmlCode = "";
        if (ctx.htmlProgram() instanceof HTMLParser.HtmlProgramFullContext fullCtx) {
            htmlCode = visitHtmlProgramFull(fullCtx);
        } else if (ctx.htmlProgram() instanceof HTMLParser.HtmlProgramElementContext elemCtx) {
            htmlCode = visitHtmlProgramElement(elemCtx);
        }
        stringBuilder.append("template: `").append("\n").append(htmlCode).append("   `");
        return stringBuilder.toString();
    }

    @Override
    public String visitTemplateUrlLabel(HTMLParser.TemplateUrlLabelContext ctx) {
        StringBuilder stringBuilder = new StringBuilder();
        String url = ctx.STRING_CONTENT().getText().replace("\"", "");
        stringBuilder.append("templateUrl: './").append(url).append("'");
        return stringBuilder.toString();
    }

    @Override
    public String visitStyleUrlsLabel(HTMLParser.StyleUrlsLabelContext ctx) {
        StringBuilder stringBuilder = new StringBuilder();
        String arrayCode = "";
        if (ctx.arrayLiteral() instanceof HTMLParser.ArrayLiteralValueLabelContext valueCtx) {
            arrayCode = visitArrayLiteralValueLabel(valueCtx);
        } else if (ctx.arrayLiteral() instanceof HTMLParser.ArrayLiteralStringLabelContext stringCtx) {
            arrayCode = visitArrayLiteralStringLabel(stringCtx);
        } else if (ctx.arrayLiteral() instanceof HTMLParser.ArrayLiteralComplexLabelContext complexCtx) {
            arrayCode = visitArrayLiteralComplexLabel(complexCtx);
        }
        stringBuilder.append("styleUrls: ").append(arrayCode);
        return stringBuilder.toString();
    }

    @Override
    public String visitStylesLabel(HTMLParser.StylesLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("styles: [`").append("\n");
        for (HTMLParser.CssProgramContext cssCtx : ctx.cssProgram()) {
            String cssCode = "";
            if (cssCtx instanceof HTMLParser.CssProgramFullContext fullCtx) {
                cssCode = visitCssProgramFull(fullCtx);
            } else if (cssCtx instanceof HTMLParser.CssProgramRulesOnlyContext rulesCtx) {
                cssCode = visitCssProgramRulesOnly(rulesCtx);
            }
            sb.append(cssCode).append("\n");
        }
        sb.append("`]");
        return sb.toString();
    }

    @Override
    public String visitImportsLabel(HTMLParser.ImportsLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        List<String> imports = new ArrayList<>();
        for (TerminalNode id : ctx.IDENTIFIER()) {
            imports.add(id.getText());
        }
        sb.append("imports: [").append(String.join(", ", imports)).append("]");
        return sb.toString();
    }

    @Override
    public String visitStandaloneLabel(HTMLParser.StandaloneLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        boolean value = ctx.TRUE() != null;
        if (ctx.FALSE() != null) value = false;
        sb.append("standalone: ").append(value);
        return sb.toString();
    }

    @Override
    public String visitServiceDeclarationLabel(HTMLParser.ServiceDeclarationLabelContext ctx) {
        String providedIn = "root";
        if (ctx.STRING_CONTENT() != null) {
            providedIn = ctx.STRING_CONTENT().getText().replace("\"", "");
        }
        String className = "MyService";
        StringBuilder sb = new StringBuilder();
        sb.append("@Injectable({ providedIn: '").append(providedIn).append("' })\n");
        sb.append("export class ").append(className).append(" {\n");
        sb.append("  constructor() {}\n");
        sb.append("}\n");
        return sb.toString();
    }

    @Override
    public String visitHtmlProgramFull(HTMLParser.HtmlProgramFullContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.HTML_OPEN_TAG().getText());
        for (HTMLParser.HtmlElementContext elemCtx : ctx.htmlElement()) {
            String elemCode = "";
            if (elemCtx instanceof HTMLParser.HtmlElementSelfClosingContext selfClosingCtx) {
                elemCode = visitHtmlElementSelfClosing(selfClosingCtx);
            } else if (elemCtx instanceof HTMLParser.HtmlElementWithChildrenContext childrenCtx) {
                elemCode = visitHtmlElementWithChildren(childrenCtx);
            }
            sb.append(elemCode);
        }
        sb.append(ctx.HTML_CLOSE_TAG().getText());
        return sb.toString();
    }

    @Override
    public String visitHtmlProgramElement(HTMLParser.HtmlProgramElementContext ctx) {
        if (ctx.htmlElement() instanceof HTMLParser.HtmlElementSelfClosingContext selfClosingCtx) {
            return visitHtmlElementSelfClosing(selfClosingCtx);
        } else if (ctx.htmlElement() instanceof HTMLParser.HtmlElementWithChildrenContext childrenCtx) {
            return visitHtmlElementWithChildren(childrenCtx);
        }
        return "";
    }

    @Override
    public String visitHtmlElementSelfClosing(HTMLParser.HtmlElementSelfClosingContext ctx) {
        StringBuilder sb = new StringBuilder();
        String tagName = ctx.HTML_ELEMENT().getText();
        sb.append(" <").append(tagName);
        for (HTMLParser.AttributeContext attrCtx : ctx.attribute()) {
            String attrCode = "";
            if (attrCtx instanceof HTMLParser.AttributeStringContext stringCtx) {
                attrCode = visitAttributeString(stringCtx);
            } else if (attrCtx instanceof HTMLParser.AttributeQuotedContext quotedCtx) {
                attrCode = visitAttributeQuoted(quotedCtx);
            } else if (attrCtx instanceof HTMLParser.AttributePropertyBindingContext propCtx) {
                attrCode = visitAttributePropertyBinding(propCtx);
            } else if (attrCtx instanceof HTMLParser.AttributeEventBindingContext eventCtx) {
                attrCode = visitAttributeEventBinding(eventCtx);
            } else if (attrCtx instanceof HTMLParser.AttributeTwoWayBindingContext twoWayCtx) {
                attrCode = visitAttributeTwoWayBinding(twoWayCtx);
            } else if (attrCtx instanceof HTMLParser.AttributeColonContext colonCtx) {
                attrCode = visitAttributeColon(colonCtx);
            }
            sb.append(" ").append(attrCode);
        }
        for (HTMLParser.NgDirectiveContext dirCtx : ctx.ngDirective()) {
            String dirCode = "";
            if (dirCtx instanceof HTMLParser.NgForDirectiveLabelContext forCtx) {
                dirCode = visitNgForDirectiveLabel(forCtx);
            } else if (dirCtx instanceof HTMLParser.NgIfDirectiveLabelContext ifCtx) {
                dirCode = visitNgIfDirectiveLabel(ifCtx);
            }
            sb.append(" ").append(dirCode);
        }
        sb.append(" />").append("\n");

        return sb.toString();
    }

    @Override
    public String visitHtmlElementWithChildren(HTMLParser.HtmlElementWithChildrenContext ctx) {
        StringBuilder sb = new StringBuilder();
        String openTagName = ctx.HTML_ELEMENT(0).getText();
        sb.append(" <").append(openTagName);
        for (HTMLParser.AttributeContext attrCtx : ctx.attribute()) {
            String attrCode = "";
            if (attrCtx instanceof HTMLParser.AttributeStringContext stringCtx) {
                attrCode = visitAttributeString(stringCtx);
            } else if (attrCtx instanceof HTMLParser.AttributeQuotedContext quotedCtx) {
                attrCode = visitAttributeQuoted(quotedCtx);
            } else if (attrCtx instanceof HTMLParser.AttributePropertyBindingContext propCtx) {
                attrCode = visitAttributePropertyBinding(propCtx);
            } else if (attrCtx instanceof HTMLParser.AttributeEventBindingContext eventCtx) {
                attrCode = visitAttributeEventBinding(eventCtx);
            } else if (attrCtx instanceof HTMLParser.AttributeTwoWayBindingContext twoWayCtx) {
                attrCode = visitAttributeTwoWayBinding(twoWayCtx);
            } else if (attrCtx instanceof HTMLParser.AttributeColonContext colonCtx) {
                attrCode = visitAttributeColon(colonCtx);
            }
            sb.append(" ").append(attrCode);
        }
        for (HTMLParser.NgDirectiveContext dirCtx : ctx.ngDirective()) {
            String dirCode = "";
            if (dirCtx instanceof HTMLParser.NgForDirectiveLabelContext forCtx) {
                dirCode = visitNgForDirectiveLabel(forCtx);
            } else if (dirCtx instanceof HTMLParser.NgIfDirectiveLabelContext ifCtx) {
                dirCode = visitNgIfDirectiveLabel(ifCtx);
            }
            sb.append(" ").append(dirCode);
        }
        sb.append(">");
        for (ParseTree childCtx : ctx.children) {
            if (childCtx instanceof HTMLParser.HtmlElementSelfClosingContext selfClosingCtx) {
                sb.append(visitHtmlElementSelfClosing(selfClosingCtx));
            } else if (childCtx instanceof HTMLParser.HtmlElementWithChildrenContext childrenCtx) {
                sb.append("\n").append(visitHtmlElementWithChildren(childrenCtx));
            } else if (childCtx instanceof HTMLParser.HtmlContentInterpolationContext interpCtx) {
                sb.append(visitHtmlContentInterpolation(interpCtx));
            } else if (childCtx instanceof HTMLParser.HtmlContentStringContext stringCtx) {
                sb.append(visitHtmlContentString(stringCtx));
            } else if (childCtx instanceof HTMLParser.HtmlContentIdentifierContext idCtx) {
                sb.append(visitHtmlContentIdentifier(idCtx));
            } else if (childCtx instanceof HTMLParser.HtmlContentIdentifierColonContext idColonCtx) {
                sb.append(visitHtmlContentIdentifierColon(idColonCtx));
            }
        }
        String closeTagName = ctx.HTML_ELEMENT(1).getText();
        sb.append(" </").append(closeTagName).append(">").append("\n");
        return sb.toString();
    }

    @Override
    public String visitHtmlContentInterpolation(HTMLParser.HtmlContentInterpolationContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);
            sb.append(child.getText());
        }
        return sb.toString();
    }

    @Override
    public String visitHtmlContentString(HTMLParser.HtmlContentStringContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.getText().replace("\"", ""));
        return sb.toString();
    }

    @Override
    public String visitHtmlContentIdentifier(HTMLParser.HtmlContentIdentifierContext ctx) {
        return ctx.IDENTIFIER().getText();
    }

    @Override
    public String visitHtmlContentIdentifierColon(HTMLParser.HtmlContentIdentifierColonContext ctx) {
        return ctx.IDENTIFIER().getText() + ":";
    }

    @Override
    public String visitAttributeString(HTMLParser.AttributeStringContext ctx) {
        String name = ctx.IDENTIFIER() != null ? ctx.IDENTIFIER().getText() : ctx.CLASS().getText();
        String value = ctx.STRING_CONTENT().getText().replace("\"", "");
        return name + "=\"" + value + "\"";
    }

    @Override
    public String visitAttributeQuoted(HTMLParser.AttributeQuotedContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        String value = ctx.getText().substring(ctx.getText().indexOf("\"") + 1, ctx.getText().lastIndexOf("\""));
        return name + "=\"" + value + "\"";
    }

    @Override
    public String visitAttributePropertyBinding(HTMLParser.AttributePropertyBindingContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        String value = ctx.STRING_CONTENT().getText().replace("\"", "");
        return "[" + name + "]=\"" + value + "\"";
    }

    @Override
    public String visitAttributeEventBinding(HTMLParser.AttributeEventBindingContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        String value = ctx.STRING_CONTENT().getText().replace("\"", "");
        return "(" + name + ")=\"" + value + "\"";
    }

    @Override
    public String visitAttributeTwoWayBinding(HTMLParser.AttributeTwoWayBindingContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        String value = ctx.STRING_CONTENT().getText().replace("\"", "");
        return "[(" + name + ")]=\"" + value + "\"";
    }

    @Override
    public String visitAttributeColon(HTMLParser.AttributeColonContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        return name + ":";
    }

    @Override
    public String visitCssProgramFull(HTMLParser.CssProgramFullContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (HTMLParser.CssRuleContext ruleCtx : ctx.cssRule()) {
            String ruleCode = "";
            if (ruleCtx instanceof HTMLParser.CssRuleStandardContext standardCtx) {
                ruleCode = visitCssRuleStandard(standardCtx);
            } else if (ruleCtx instanceof HTMLParser.CssRulePseudoContext pseudoCtx) {
                ruleCode = visitCssRulePseudo(pseudoCtx);
            }
            sb.append(ruleCode).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String visitCssProgramRulesOnly(HTMLParser.CssProgramRulesOnlyContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (HTMLParser.CssRuleContext ruleCtx : ctx.cssRule()) {
            String ruleCode = "";
            if (ruleCtx instanceof HTMLParser.CssRuleStandardContext standardCtx) {
                ruleCode = visitCssRuleStandard(standardCtx);
            } else if (ruleCtx instanceof HTMLParser.CssRulePseudoContext pseudoCtx) {
                ruleCode = visitCssRulePseudo(pseudoCtx);
            }
            sb.append(ruleCode).append("\n");
        }
        return sb.toString();
    }


    @Override
    public String visitCssRuleStandard(HTMLParser.CssRuleStandardContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (ctx.selector() != null) {
            sb.append(visitSelectorCssLabel((HTMLParser.SelectorCssLabelContext) ctx.selector()));
        }
        if (ctx.HTML_ELEMENT() != null) {
            sb.append(" ").append(ctx.HTML_ELEMENT().getText());
        }
        sb.append(" {");
        for (HTMLParser.CssPropertyContext propCtx : ctx.cssProperty()) {
            String propCode = visitCssPropertyLabel((HTMLParser.CssPropertyLabelContext) propCtx);
            sb.append("\n  ").append(propCode);
        }
        sb.append("\n}");
        return sb.toString();
    }

    @Override
    public String visitCssRulePseudo(HTMLParser.CssRulePseudoContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (ctx.selector() != null) {
            sb.append(visitSelectorCssLabel((HTMLParser.SelectorCssLabelContext) ctx.selector()));
        }
        sb.append(":").append(ctx.IDENTIFIER().getText());
        sb.append(" {");
        for (HTMLParser.CssPropertyContext propCtx : ctx.cssProperty()) {
            String propCode = visitCssPropertyLabel((HTMLParser.CssPropertyLabelContext) propCtx);
            sb.append("\n  ").append(propCode).append(";");
        }
        sb.append("\n}");
        return sb.toString();
    }


    @Override
    public String visitCssPropertyLabel(HTMLParser.CssPropertyLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (!ctx.CSS_PROPERTY().isEmpty()) {
            sb.append(ctx.CSS_PROPERTY(0).getText()).append(": ");
        }
        StringBuilder valueBuilder = new StringBuilder();
        if (!ctx.VALUE().isEmpty()) {
            for (TerminalNode val : ctx.VALUE()) {
                if (!valueBuilder.isEmpty()) valueBuilder.append(" ");
                valueBuilder.append(val.getText());
            }
        }
        if (ctx.CSS_PROPERTY().size() > 1) {
            for (int i = 1; i < ctx.CSS_PROPERTY().size(); i++) {
                if (!valueBuilder.isEmpty()) valueBuilder.append(" ");
                valueBuilder.append(ctx.CSS_PROPERTY(i).getText());
            }
        }
        if (ctx.callFunctios() != null) {
            if (ctx.callFunctios() instanceof HTMLParser.CallFunctionLabelContext labelCtx) {
                if (!valueBuilder.isEmpty()) valueBuilder.append(" ");
                valueBuilder.append(visitCallFunctionLabel(labelCtx));
            } else if (ctx.callFunctios() instanceof HTMLParser.CallFunctionBacktickContext backtickCtx) {
                if (!valueBuilder.isEmpty()) valueBuilder.append(" ");
                valueBuilder.append(visitCallFunctionBacktick(backtickCtx));
            }
        }
        if (!valueBuilder.isEmpty()) {
            sb.append(valueBuilder);
        }
        if (ctx.SEMICOLON() != null) {
            sb.append(";");
        }
        return sb.toString();
    }


    @Override
    public String visitSelectorCssLabel(HTMLParser.SelectorCssLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ctx.simpleSelector().size(); i++) {
            HTMLParser.SimpleSelectorContext simpleCtx = ctx.simpleSelector(i);
            String selText = null;
            if (simpleCtx instanceof HTMLParser.SimpleSelectorClassContext classCtx) {
                selText = visitSimpleSelectorClass(classCtx);
            } else if (simpleCtx instanceof HTMLParser.SimpleSelectorIdContext idCtx) {
                selText = visitSimpleSelectorId(idCtx);
            } else if (simpleCtx instanceof HTMLParser.SimpleSelectorIdentifierContext identCtx) {
                selText = visitSimpleSelectorIdentifier(identCtx);
            } else if (simpleCtx instanceof HTMLParser.SimpleSelectorElementContext elemCtx) {
                selText = visitSimpleSelectorElement(elemCtx);
            } else if (simpleCtx instanceof HTMLParser.SimpleSelectorLogContext logCtx) {
                selText = visitSimpleSelectorLog(logCtx);
            } else if (simpleCtx instanceof HTMLParser.SimpleSelectorAsContext asCtx) {
                selText = visitSimpleSelectorAs(asCtx);
            }
            if (selText != null) {
                if (i > 0) sb.append(", ");
                sb.append(selText);
            }
        }
        return sb.toString();
    }


    @Override
    public String visitSimpleSelectorClass(HTMLParser.SimpleSelectorClassContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(".");
        if (ctx.IDENTIFIER() != null) {
            sb.append(ctx.IDENTIFIER().getText());
        } else if (ctx.HTML_ELEMENT() != null) {
            sb.append(ctx.HTML_ELEMENT().getText());
        } else if (ctx.LOG() != null) {
            sb.append(ctx.LOG().getText());
        } else if (ctx.AS() != null) {
            sb.append(ctx.AS().getText());
        }
        return sb.toString();
    }

    @Override
    public String visitSimpleSelectorId(HTMLParser.SimpleSelectorIdContext ctx) {
        return "#" + (ctx.IDENTIFIER() != null ? ctx.IDENTIFIER().getText() : "");
    }

    @Override
    public String visitSimpleSelectorIdentifier(HTMLParser.SimpleSelectorIdentifierContext ctx) {
        return ctx.IDENTIFIER() != null ? ctx.IDENTIFIER().getText() : "";
    }

    @Override
    public String visitSimpleSelectorElement(HTMLParser.SimpleSelectorElementContext ctx) {
        return ctx.HTML_ELEMENT() != null ? ctx.HTML_ELEMENT().getText() : "";
    }

    @Override
    public String visitSimpleSelectorLog(HTMLParser.SimpleSelectorLogContext ctx) {
        return ctx.LOG() != null ? ctx.LOG().getText() : "";
    }

    @Override
    public String visitSimpleSelectorAs(HTMLParser.SimpleSelectorAsContext ctx) {
        return ctx.AS() != null ? ctx.AS().getText() : "";
    }

    @Override
    public String visitImportModelLabel(HTMLParser.ImportModelLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("import { ");
        List<String> imports = new ArrayList<>();
        for (TerminalNode node : ctx.IDENTIFIER()) {
            imports.add(node.getText());
        }
        for (TerminalNode node : ctx.COMPONENT()) {
            imports.add(node.getText());
        }
        for (TerminalNode node : ctx.INJECTABLE()) {
            imports.add(node.getText());
        }
        if (imports.size() == 1) {
            sb.append(imports.getFirst());
        } else if (imports.size() > 1) {
            sb.append(String.join(", ", imports));
        }
        sb.append(" } from ");
        if (ctx.STRING_CONTENT() != null) {
            sb.append(ctx.STRING_CONTENT().getText());
        }
        sb.append(";");
        return sb.toString();
    }

    @Override
    public String visitExportModelSimpleLabel(HTMLParser.ExportModelSimpleLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (ctx.CLASS() != null) sb.append("export class ");
        else if (ctx.FUNCTION() != null) sb.append("export function ");
        else if (ctx.CONST() != null) sb.append("export const ");
        else if (ctx.INTERFACE() != null) sb.append("export interface ");
        else if (ctx.ENUM() != null) sb.append("export enum ");
        if (ctx.IDENTIFIER(0) != null) sb.append(ctx.IDENTIFIER(0).getText());
        if (ctx.COLON() != null && ctx.IDENTIFIER().size() > 1) {
            sb.append(": ").append(ctx.IDENTIFIER(1).getText());
        }
        if (ctx.ASSIGN() != null && ctx.expression() != null) {
            sb.append(" = ");
            HTMLParser.ExpressionContext exprCtx = ctx.expression();
            if (exprCtx instanceof HTMLParser.ExpressionIdentifierContext) {
                sb.append(visitExpressionIdentifier((HTMLParser.ExpressionIdentifierContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionValueContext) {
                sb.append(visitExpressionValue((HTMLParser.ExpressionValueContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionStringContext) {
                sb.append(visitExpressionString((HTMLParser.ExpressionStringContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionTrueContext) {
                sb.append(visitExpressionTrue((HTMLParser.ExpressionTrueContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionFalseContext) {
                sb.append(visitExpressionFalse((HTMLParser.ExpressionFalseContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionNullContext) {
                sb.append(visitExpressionNull((HTMLParser.ExpressionNullContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionCallFunctionContext) {
                sb.append(visitExpressionCallFunction((HTMLParser.ExpressionCallFunctionContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionVariableDeclarationContext) {
                sb.append(visitExpressionVariableDeclaration((HTMLParser.ExpressionVariableDeclarationContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionArrayLiteralContext) {
                sb.append(visitExpressionArrayLiteral((HTMLParser.ExpressionArrayLiteralContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionTupleLiteralContext) {
                sb.append(visitExpressionTupleLiteral((HTMLParser.ExpressionTupleLiteralContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionEnumValueContext) {
                sb.append(visitExpressionEnumValue((HTMLParser.ExpressionEnumValueContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionTypeAssertionContext) {
                sb.append(visitExpressionTypeAssertion((HTMLParser.ExpressionTypeAssertionContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionThisContext) {
                sb.append(visitExpressionThis((HTMLParser.ExpressionThisContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionObjectLiteralContext) {
                sb.append(visitExpressionObjectLiteral((HTMLParser.ExpressionObjectLiteralContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionDotIdentifierContext) {
                sb.append(visitExpressionDotIdentifier((HTMLParser.ExpressionDotIdentifierContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionBracketContext) {
                sb.append(visitExpressionBracket((HTMLParser.ExpressionBracketContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionOrContext) {
                sb.append(visitExpressionOr((HTMLParser.ExpressionOrContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionConstructorContext) {
                sb.append(visitExpressionConstructor((HTMLParser.ExpressionConstructorContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionConsoleContext) {
                sb.append(visitExpressionConsole((HTMLParser.ExpressionConsoleContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionNotContext) {
                sb.append(visitExpressionNot((HTMLParser.ExpressionNotContext) exprCtx));
            }
        }
        sb.append(";");
        return sb.toString();
    }

    @Override
    public String visitExportModelClassLabel(HTMLParser.ExportModelClassLabelContext ctx) {
        if (ctx.classDeclaration() != null) {
            return "export " + visitClassDeclarationLabel((HTMLParser.ClassDeclarationLabelContext) ctx.classDeclaration());
        }
        return "export {}";
    }

    @Override
    public String visitVariableDeclarationBasic(HTMLParser.VariableDeclarationBasicContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (ctx.LET() != null) sb.append("let ");
        else if (ctx.CONST() != null) sb.append("const ");
        else if (ctx.PUBLIC() != null) sb.append("public ");
        else if (ctx.PRIVATE() != null) sb.append("private ");
        else if (ctx.PROTECTED() != null) sb.append("protected ");
        sb.append(ctx.IDENTIFIER().getText());
        if (ctx.COLON() != null && ctx.type() != null) {
            sb.append(": ");
            HTMLParser.TypeContext typeCtx = ctx.type();
            if (typeCtx instanceof HTMLParser.NumberTypeLabelContext)
                sb.append(visitNumberTypeLabel((HTMLParser.NumberTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.NumberArrayTypeLabelContext)
                sb.append(visitNumberArrayTypeLabel((HTMLParser.NumberArrayTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.StringTypeLabelContext)
                sb.append(visitStringTypeLabel((HTMLParser.StringTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.BooleanTypeLabelContext)
                sb.append(visitBooleanTypeLabel((HTMLParser.BooleanTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.ArrayGenericTypeLabelContext)
                sb.append(visitArrayGenericTypeLabel((HTMLParser.ArrayGenericTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.TupleTypeLabelContext)
                sb.append(visitTupleTypeLabel((HTMLParser.TupleTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.EnumTypeLabelContext)
                sb.append(visitEnumTypeLabel((HTMLParser.EnumTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.AnyTypeLabelContext)
                sb.append(visitAnyTypeLabel((HTMLParser.AnyTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.VoidTypeLabelContext)
                sb.append(visitVoidTypeLabel((HTMLParser.VoidTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.IdentifierTypeLabelContext)
                sb.append(visitIdentifierTypeLabel((HTMLParser.IdentifierTypeLabelContext) typeCtx));
        }
        if (ctx.expression() != null) {
            if (ctx.ASSIGN() != null) sb.append(" = ");
            HTMLParser.ExpressionContext exprCtx = ctx.expression();
            if (exprCtx instanceof HTMLParser.ExpressionIdentifierContext)
                sb.append(visitExpressionIdentifier((HTMLParser.ExpressionIdentifierContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionValueContext)
                sb.append(visitExpressionValue((HTMLParser.ExpressionValueContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionStringContext)
                sb.append(visitExpressionString((HTMLParser.ExpressionStringContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionTrueContext)
                sb.append(visitExpressionTrue((HTMLParser.ExpressionTrueContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionFalseContext)
                sb.append(visitExpressionFalse((HTMLParser.ExpressionFalseContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionNullContext)
                sb.append(visitExpressionNull((HTMLParser.ExpressionNullContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionCallFunctionContext)
                sb.append(visitExpressionCallFunction((HTMLParser.ExpressionCallFunctionContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionVariableDeclarationContext)
                sb.append(visitExpressionVariableDeclaration((HTMLParser.ExpressionVariableDeclarationContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionArrayLiteralContext)
                sb.append(visitExpressionArrayLiteral((HTMLParser.ExpressionArrayLiteralContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionTupleLiteralContext)
                sb.append(visitExpressionTupleLiteral((HTMLParser.ExpressionTupleLiteralContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionEnumValueContext)
                sb.append(visitExpressionEnumValue((HTMLParser.ExpressionEnumValueContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionTypeAssertionContext)
                sb.append(visitExpressionTypeAssertion((HTMLParser.ExpressionTypeAssertionContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionThisContext)
                sb.append(visitExpressionThis((HTMLParser.ExpressionThisContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionObjectLiteralContext)
                sb.append(visitExpressionObjectLiteral((HTMLParser.ExpressionObjectLiteralContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionDotIdentifierContext)
                sb.append(visitExpressionDotIdentifier((HTMLParser.ExpressionDotIdentifierContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionBracketContext)
                sb.append(visitExpressionBracket((HTMLParser.ExpressionBracketContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionOrContext)
                sb.append(visitExpressionOr((HTMLParser.ExpressionOrContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionConstructorContext)
                sb.append(visitExpressionConstructor((HTMLParser.ExpressionConstructorContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionConsoleContext)
                sb.append(visitExpressionConsole((HTMLParser.ExpressionConsoleContext) exprCtx));
            else if (exprCtx instanceof HTMLParser.ExpressionNotContext)
                sb.append(visitExpressionNot((HTMLParser.ExpressionNotContext) exprCtx));
        }
        if (ctx.SEMICOLON() != null) sb.append(";");
        else if (ctx.COMMA() != null) sb.append(",");
        return sb.toString();
    }

    @Override
    public String visitVariableDeclarationArray(HTMLParser.VariableDeclarationArrayContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.IDENTIFIER().getText());
        if (ctx.arrayLiteral() != null) {
            sb.append(" = ");
            HTMLParser.ArrayLiteralContext arrCtx = ctx.arrayLiteral();
            if (arrCtx instanceof HTMLParser.ArrayLiteralValueLabelContext)
                sb.append(visitArrayLiteralValueLabel((HTMLParser.ArrayLiteralValueLabelContext) arrCtx));
            else if (arrCtx instanceof HTMLParser.ArrayLiteralStringLabelContext)
                sb.append(visitArrayLiteralStringLabel((HTMLParser.ArrayLiteralStringLabelContext) arrCtx));
            else if (arrCtx instanceof HTMLParser.ArrayLiteralComplexLabelContext)
                sb.append(visitArrayLiteralComplexLabel((HTMLParser.ArrayLiteralComplexLabelContext) arrCtx));
        }
        sb.append(";");
        return sb.toString();
    }

    @Override
    public String visitVariableDeclarationSDoLar(HTMLParser.VariableDeclarationSDoLarContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.IDENTIFIER(0).getText())
                .append(": ${this.")
                .append(ctx.IDENTIFIER(1).getText())
                .append("}");
        return sb.toString();
    }

    @Override
    public String visitVariableDeclarationDecorator(HTMLParser.VariableDeclarationDecoratorContext ctx) {
        return visitDecoratorFull((HTMLParser.DecoratorFullContext) ctx.decorator());
    }


    @Override
    public String visitDecoratorFull(HTMLParser.DecoratorFullContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (ctx.IDENTIFIER(0) != null) sb.append("@").append(ctx.IDENTIFIER(0).getText());
        sb.append("() ");
        if (ctx.IDENTIFIER(1) != null) sb.append(ctx.IDENTIFIER(1).getText());
        if (ctx.ASSIGN() != null && ctx.NEW() != null && ctx.IDENTIFIER(2) != null) {
            sb.append(" = new ").append(ctx.IDENTIFIER(2).getText());
        }
        sb.append(" <");
        if (ctx.type() != null) {
            HTMLParser.TypeContext typeCtx = ctx.type();
            if (typeCtx instanceof HTMLParser.NumberTypeLabelContext)
                sb.append(visitNumberTypeLabel((HTMLParser.NumberTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.NumberArrayTypeLabelContext)
                sb.append(visitNumberArrayTypeLabel((HTMLParser.NumberArrayTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.StringTypeLabelContext)
                sb.append(visitStringTypeLabel((HTMLParser.StringTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.BooleanTypeLabelContext)
                sb.append(visitBooleanTypeLabel((HTMLParser.BooleanTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.ArrayGenericTypeLabelContext)
                sb.append(visitArrayGenericTypeLabel((HTMLParser.ArrayGenericTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.TupleTypeLabelContext)
                sb.append(visitTupleTypeLabel((HTMLParser.TupleTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.EnumTypeLabelContext)
                sb.append(visitEnumTypeLabel((HTMLParser.EnumTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.AnyTypeLabelContext)
                sb.append(visitAnyTypeLabel((HTMLParser.AnyTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.VoidTypeLabelContext)
                sb.append(visitVoidTypeLabel((HTMLParser.VoidTypeLabelContext) typeCtx));
            else if (typeCtx instanceof HTMLParser.IdentifierTypeLabelContext)
                sb.append(visitIdentifierTypeLabel((HTMLParser.IdentifierTypeLabelContext) typeCtx));
        }
        sb.append(">");
        sb.append("();");
        return sb.toString();
    }


    @Override
    public String visitTypeAssertionLabel(HTMLParser.TypeAssertionLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        if (ctx.AS() != null) {
            if (ctx.IDENTIFIER(0) != null) sb.append(ctx.IDENTIFIER(0).getText()).append(" as ");
            if (ctx.type() != null) {
                HTMLParser.TypeContext typeCtx = ctx.type();
                if (typeCtx instanceof HTMLParser.NumberTypeLabelContext)
                    sb.append(visitNumberTypeLabel((HTMLParser.NumberTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.NumberArrayTypeLabelContext)
                    sb.append(visitNumberArrayTypeLabel((HTMLParser.NumberArrayTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.StringTypeLabelContext)
                    sb.append(visitStringTypeLabel((HTMLParser.StringTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.BooleanTypeLabelContext)
                    sb.append(visitBooleanTypeLabel((HTMLParser.BooleanTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.ArrayGenericTypeLabelContext)
                    sb.append(visitArrayGenericTypeLabel((HTMLParser.ArrayGenericTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.TupleTypeLabelContext)
                    sb.append(visitTupleTypeLabel((HTMLParser.TupleTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.EnumTypeLabelContext)
                    sb.append(visitEnumTypeLabel((HTMLParser.EnumTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.AnyTypeLabelContext)
                    sb.append(visitAnyTypeLabel((HTMLParser.AnyTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.VoidTypeLabelContext)
                    sb.append(visitVoidTypeLabel((HTMLParser.VoidTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.IdentifierTypeLabelContext)
                    sb.append(visitIdentifierTypeLabel((HTMLParser.IdentifierTypeLabelContext) typeCtx));
            }
        } else {
            if (ctx.type() != null) {
                HTMLParser.TypeContext typeCtx = ctx.type();
                sb.append("<");
                if (typeCtx instanceof HTMLParser.NumberTypeLabelContext)
                    sb.append(visitNumberTypeLabel((HTMLParser.NumberTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.NumberArrayTypeLabelContext)
                    sb.append(visitNumberArrayTypeLabel((HTMLParser.NumberArrayTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.StringTypeLabelContext)
                    sb.append(visitStringTypeLabel((HTMLParser.StringTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.BooleanTypeLabelContext)
                    sb.append(visitBooleanTypeLabel((HTMLParser.BooleanTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.ArrayGenericTypeLabelContext)
                    sb.append(visitArrayGenericTypeLabel((HTMLParser.ArrayGenericTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.TupleTypeLabelContext)
                    sb.append(visitTupleTypeLabel((HTMLParser.TupleTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.EnumTypeLabelContext)
                    sb.append(visitEnumTypeLabel((HTMLParser.EnumTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.AnyTypeLabelContext)
                    sb.append(visitAnyTypeLabel((HTMLParser.AnyTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.VoidTypeLabelContext)
                    sb.append(visitVoidTypeLabel((HTMLParser.VoidTypeLabelContext) typeCtx));
                else if (typeCtx instanceof HTMLParser.IdentifierTypeLabelContext)
                    sb.append(visitIdentifierTypeLabel((HTMLParser.IdentifierTypeLabelContext) typeCtx));
                sb.append(">");
            }
            if (ctx.IDENTIFIER(0) != null) sb.append(ctx.IDENTIFIER(0).getText());
        }
        sb.append(").");
        if (!ctx.IDENTIFIER().isEmpty())
            sb.append(ctx.IDENTIFIER(ctx.IDENTIFIER().size() - 1).getText());
        return sb.toString();
    }


    @Override
    public String visitEnumDeclarationLabel(HTMLParser.EnumDeclarationLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("enum ");
        if (ctx.IDENTIFIER() != null) {
            sb.append(ctx.IDENTIFIER().getText());
        }
        sb.append(" {");
        if (ctx.enumeratorList() != null) {
            HTMLParser.EnumeratorListLabelContext listCtx = (HTMLParser.EnumeratorListLabelContext) ctx.enumeratorList();
            sb.append(visitEnumeratorListLabel(listCtx));
        }
        sb.append("}");
        return sb.toString();
    }


    @Override
    public String visitEnumeratorListLabel(HTMLParser.EnumeratorListLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(ctx.IDENTIFIER(i).getText());
        }
        return sb.toString();
    }


    @Override
    public String visitEnumValueLabel(HTMLParser.EnumValueLabelContext ctx) {
        if (ctx.IDENTIFIER(0) != null && ctx.IDENTIFIER(1) != null) {
            return ctx.IDENTIFIER(0).getText() + "." + ctx.IDENTIFIER(1).getText();
        }
        return "";
    }


    @Override
    public String visitClassDeclarationLabel(HTMLParser.ClassDeclarationLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("class ").append(ctx.IDENTIFIER(0).getText());
        if (ctx.EXTENDS() != null && ctx.IDENTIFIER().size() > 1) {
            sb.append(" extends ").append(ctx.IDENTIFIER(1).getText());
        }
        if (ctx.IMPLEMENTS() != null) {
            sb.append(" implements ");
            int startIndex = ctx.EXTENDS() != null ? 2 : 1;
            for (int i = startIndex; i < ctx.IDENTIFIER().size(); i++) {
                sb.append(ctx.IDENTIFIER(i).getText());
                if (i < ctx.IDENTIFIER().size() - 1) sb.append(", ");
            }
        }
        sb.append(" {");
        for (HTMLParser.ClassBodyContext bodyCtx : ctx.classBody()) {
            if (bodyCtx instanceof HTMLParser.ClassBodyVariableContext) {
                sb.append("\n  ").append(visitClassBodyVariable((HTMLParser.ClassBodyVariableContext) bodyCtx));
            } else if (bodyCtx instanceof HTMLParser.ClassBodyFunctionContext) {
                sb.append("\n  ").append(visitClassBodyFunction((HTMLParser.ClassBodyFunctionContext) bodyCtx));
            } else if (bodyCtx instanceof HTMLParser.ClassBodyConstructorContext) {
                sb.append("\n  ").append(visitClassBodyConstructor((HTMLParser.ClassBodyConstructorContext) bodyCtx));
            }
        }
        sb.append("\n}");
        return sb.toString();
    }


    @Override
    public String visitClassBodyVariable(HTMLParser.ClassBodyVariableContext ctx) {
        HTMLParser.VariableDeclarationContext varCtx = ctx.variableDeclaration();
        if (varCtx instanceof HTMLParser.VariableDeclarationBasicContext)
            return visitVariableDeclarationBasic((HTMLParser.VariableDeclarationBasicContext) varCtx);
        else if (varCtx instanceof HTMLParser.VariableDeclarationArrayContext)
            return visitVariableDeclarationArray((HTMLParser.VariableDeclarationArrayContext) varCtx);
        else if (varCtx instanceof HTMLParser.VariableDeclarationSDoLarContext)
            return visitVariableDeclarationSDoLar((HTMLParser.VariableDeclarationSDoLarContext) varCtx);
        else if (varCtx instanceof HTMLParser.VariableDeclarationDecoratorContext)
            return visitVariableDeclarationDecorator((HTMLParser.VariableDeclarationDecoratorContext) varCtx);
        return "";
    }

    @Override
    public String visitClassBodyFunction(HTMLParser.ClassBodyFunctionContext ctx) {
        HTMLParser.FunctionDeclarationContext funcCtx = ctx.functionDeclaration();
        if (funcCtx instanceof HTMLParser.FunctionDeclarationLabelContext)
            return visitFunctionDeclarationLabel((HTMLParser.FunctionDeclarationLabelContext) funcCtx);
        else if (funcCtx instanceof HTMLParser.FunctionDeclarationArrowOrAssignContext)
            return visitFunctionDeclarationArrowOrAssign((HTMLParser.FunctionDeclarationArrowOrAssignContext) funcCtx);
        else if (funcCtx instanceof HTMLParser.FunctionCallOrBlockContext)
            return visitFunctionCallOrBlock((HTMLParser.FunctionCallOrBlockContext) funcCtx);
        return "";
    }

    @Override
    public String visitClassBodyConstructor(HTMLParser.ClassBodyConstructorContext ctx) {
        HTMLParser.ConstructorDeclarationContext consCtx = ctx.constructorDeclaration();
        if (consCtx instanceof HTMLParser.ConstructorDeclarationLabelContext)
            return visitConstructorDeclarationLabel((HTMLParser.ConstructorDeclarationLabelContext) consCtx);
        return "";
    }


    @Override
    public String visitObjectClassLabel(HTMLParser.ObjectClassLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("let ")
                .append(ctx.IDENTIFIER(0).getText())
                .append(" = new ")
                .append(ctx.IDENTIFIER(1).getText())
                .append("(");
        List<HTMLParser.ExpressionContext> expressions = ctx.expression();
        for (int i = 0; i < expressions.size(); i++) {
            sb.append(visit(expressions.get(i)));
            if (i < expressions.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(");");
        return sb.toString();
    }


    @Override
    public String visitInterfaceDeclarationLabel(HTMLParser.InterfaceDeclarationLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("interface ")
                .append(ctx.IDENTIFIER().getText())
                .append(" ");
        if (ctx.block() != null) {
            sb.append(visit(ctx.block()));
        }
        return sb.toString();
    }


    @Override
    public String visitObjectInterfaceLabel(HTMLParser.ObjectInterfaceLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("let ")
                .append(ctx.IDENTIFIER(0).getText())
                .append(": ")
                .append(ctx.IDENTIFIER(1).getText())
                .append(" = {");
        if (ctx.objectInterfaceBody() != null) {
            sb.append(visit(ctx.objectInterfaceBody()));
        }
        sb.append("};");
        return sb.toString();
    }


    @Override
    public String visitObjectInterfaceBodyLabel(HTMLParser.ObjectInterfaceBodyLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        int valueIndex = 0;
        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            String key = ctx.IDENTIFIER(i).getText();
            String value = null;
            if (ctx.VALUE().size() > valueIndex) {
                value = ctx.VALUE(valueIndex).getText();
                valueIndex++;
            } else if (ctx.TRUE().size() >= valueIndex + 1) {
                value = "true";
                valueIndex++;
            } else if (ctx.FALSE().size() >= valueIndex + 1) {
                value = "false";
                valueIndex++;
            }
            sb.append(key).append(": ").append(value);
            if (i < ctx.IDENTIFIER().size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }


    @Override
    public String visitFunctionDeclarationLabel(HTMLParser.FunctionDeclarationLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("function ").append(ctx.IDENTIFIER().getText()).append("(");
        if (ctx.parameterList() != null) {
            sb.append(visit(ctx.parameterList()));
        }
        sb.append(")");
        if (ctx.type() != null) {
            sb.append(": ").append(visit(ctx.type()));
        }
        if (ctx.block() != null) {
            sb.append(" ").append(visit(ctx.block()));
        }
        return sb.toString();
    }

    @Override
    public String visitFunctionDeclarationArrowOrAssign(HTMLParser.FunctionDeclarationArrowOrAssignContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.IDENTIFIER(0).getText());
        if (ctx.DOT() != null && ctx.IDENTIFIER().size() > 1) {
            sb.append(".").append(ctx.IDENTIFIER(1).getText());
        }
        if (ctx.ASSIGN() != null) sb.append(" = ");
        if (ctx.FUNCTION() != null) sb.append("function ");
        sb.append("(");
        if (ctx.parameterList() != null) sb.append(visit(ctx.parameterList()));
        sb.append(")");
        if (ctx.ARROW(0) != null ) {
            sb.append(" => ");
        }
        if (ctx.type() != null) {
            sb.append(visit(ctx.type()));
        }
        if (ctx.ARROW() != null && ctx.expression() != null) {
            sb.append(" => ").append(visit(ctx.expression()));
        }else if (ctx.block() != null) {
            sb.append(visit(ctx.block()));
        }
        if (ctx.SEMICOLON() != null) sb.append(";");
        return sb.toString();
    }


    @Override
    public String visitFunctionCallOrBlock(HTMLParser.FunctionCallOrBlockContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.IDENTIFIER().getText());
        sb.append("(");
        if (ctx.parameterList() != null) sb.append(visit(ctx.parameterList()));
        sb.append(")");
        if (ctx.block() != null) {
            sb.append(" ").append(visit(ctx.block()));
        } else if (ctx.DOT() != null && ctx.expression() != null) {
            sb.append(".").append(visit(ctx.expression()));
        }
        return sb.toString();
    }


    @Override
    public String visitParameterListExpression(HTMLParser.ParameterListExpressionContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ctx.expression().size(); i++) {
            sb.append(visit(ctx.expression(i)));
            if (i < ctx.expression().size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }


    @Override
    public String visitCallFunctionLabel(HTMLParser.CallFunctionLabelContext ctx) {
        StringBuilder sb = new StringBuilder();

        // الاسم الأساسي
        sb.append(ctx.IDENTIFIER(0).getText());
        if (ctx.DOT() != null && ctx.IDENTIFIER().size() > 1) {
            sb.append(".").append(ctx.IDENTIFIER(1).getText());
        }

        sb.append("(");

        if (ctx.expression() != null && !ctx.expression().isEmpty()) {
            sb.append(visit(ctx.expression(0)));
            if (ctx.ARROW() != null && ctx.expression().size() > 1) {
                sb.append(" => ").append(visit(ctx.expression(1)));
            }
            int startIndex = (ctx.ARROW() != null) ? 2 : 1;
            for (int i = startIndex; i < ctx.expression().size(); i++) {
                sb.append(", ").append(visit(ctx.expression(i)));
            }
        }
        sb.append(")");

        if (ctx.SEMICOLON() != null) {
            sb.append(";");
        }
        return sb.toString();
    }


    @Override
    public String visitCallFunctionBacktick(HTMLParser.CallFunctionBacktickContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.IDENTIFIER().getText());
        sb.append("(");
        if (ctx.expression() != null && !ctx.expression().isEmpty()) {
            sb.append("`");
            for (int i = 0; i < ctx.expression().size(); i++) {
                sb.append(visit(ctx.expression(i)));
                if (i < ctx.expression().size() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("`");
        }
        sb.append(")");
        if (ctx.SEMICOLON() != null) sb.append(";");
        return sb.toString();
    }


    @Override
    public String visitConstructorDeclarationLabel(HTMLParser.ConstructorDeclarationLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("constructor(");
        if (ctx.parameterList() != null) {
            sb.append(visit(ctx.parameterList()));
        }
        sb.append(") ");
        if (ctx.block() != null) {
            sb.append(visit(ctx.block()));
        }
        return sb.toString();
    }


    @Override
    public String visitConsolDeclarationLabel(HTMLParser.ConsolDeclarationLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("console.");
        if (ctx.LOG() != null) {
            sb.append("log");
        } else if (ctx.expression() != null && !ctx.expression().isEmpty()) {
            sb.append(visit(ctx.expression(0)));
        }
        sb.append("(");
        for (int i = 1; i < ctx.expression().size(); i++) {
            if (i > 1) sb.append(", ");
            sb.append(visit(ctx.expression(i)));
        }
        sb.append(")");
        if (ctx.SEMICOLON() != null) sb.append(";");
        return sb.toString();
    }


    @Override
    public String visitReturnStatementLabel(HTMLParser.ReturnStatementLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("return");
        if (ctx.expression() != null) {
            sb.append(" ").append(visit(ctx.expression()));
        }
        if (ctx.SEMICOLON() != null) sb.append(";");
        return sb.toString();
    }


    @Override
    public String visitThrowStatementLabel(HTMLParser.ThrowStatementLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("throw new ");
        if (ctx.IDENTIFIER() != null) sb.append(ctx.IDENTIFIER().getText());
        sb.append("(");
        if (ctx.STRING_CONTENT() != null) sb.append(ctx.STRING_CONTENT().getText());
        sb.append(")");
        if (ctx.SEMICOLON() != null) sb.append(";");
        return sb.toString();
    }


    @Override
    public String visitExpressionStatementLabel(HTMLParser.ExpressionStatementLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (ctx.expression() != null) {
            sb.append(visit(ctx.expression()));
        }
        if (ctx.SEMICOLON() != null) sb.append(";");
        return sb.toString();
    }


    @Override
    public String visitExpressionValue(HTMLParser.ExpressionValueContext ctx) {
        return ctx.VALUE().getText();
    }

    @Override
    public String visitExpressionEnumValue(HTMLParser.ExpressionEnumValueContext ctx) {
        HTMLParser.EnumValueLabelContext enumCtx = ctx.getRuleContext(HTMLParser.EnumValueLabelContext.class, 0);
        if (enumCtx != null) {
            return visitEnumValueLabel(enumCtx);
        }
        return "";
    }

    @Override
    public String visitExpressionConsole(HTMLParser.ExpressionConsoleContext ctx) {
        HTMLParser.ConsolDeclarationLabelContext consolCtx = ctx.getRuleContext(HTMLParser.ConsolDeclarationLabelContext.class, 0);
        if (consolCtx != null) {
            return visitConsolDeclarationLabel(consolCtx);
        }
        return "";
    }

    @Override
    public String visitExpressionTupleLiteral(HTMLParser.ExpressionTupleLiteralContext ctx) {
        HTMLParser.TupleLiteralLabelContext tupleCtx = ctx.getRuleContext(HTMLParser.TupleLiteralLabelContext.class, 0);
        if (tupleCtx != null) {
            return visitTupleLiteralLabel(tupleCtx);
        }
        return "";
    }

    @Override
    public String visitExpressionVariableDeclaration(HTMLParser.ExpressionVariableDeclarationContext ctx) {
        HTMLParser.VariableDeclarationContext varCtx = ctx.variableDeclaration();
        if (varCtx instanceof HTMLParser.VariableDeclarationBasicContext) {
            return visitVariableDeclarationBasic((HTMLParser.VariableDeclarationBasicContext) varCtx);
        } else if (varCtx instanceof HTMLParser.VariableDeclarationArrayContext) {
            return visitVariableDeclarationArray((HTMLParser.VariableDeclarationArrayContext) varCtx);
        } else if (varCtx instanceof HTMLParser.VariableDeclarationSDoLarContext) {
            return visitVariableDeclarationSDoLar((HTMLParser.VariableDeclarationSDoLarContext) varCtx);
        } else if (varCtx instanceof HTMLParser.VariableDeclarationDecoratorContext) {
            return visitVariableDeclarationDecorator((HTMLParser.VariableDeclarationDecoratorContext) varCtx);
        }
        return "";
    }

    @Override
    public String visitExpressionCallFunction(HTMLParser.ExpressionCallFunctionContext ctx) {
        HTMLParser.CallFunctiosContext callCtx = ctx.callFunctios();
        if (callCtx instanceof HTMLParser.CallFunctionLabelContext) {
            return visitCallFunctionLabel((HTMLParser.CallFunctionLabelContext) callCtx);
        } else if (callCtx instanceof HTMLParser.CallFunctionBacktickContext) {
            return visitCallFunctionBacktick((HTMLParser.CallFunctionBacktickContext) callCtx);
        }
        return "";
    }

    @Override
    public String visitExpressionTypeAssertion(HTMLParser.ExpressionTypeAssertionContext ctx) {
        HTMLParser.TypeAssertionLabelContext typeCtx = ctx.getRuleContext(HTMLParser.TypeAssertionLabelContext.class, 0);
        if (typeCtx != null) {
            return visitTypeAssertionLabel(typeCtx);
        }
        return "";
    }

    @Override
    public String visitExpressionBracket(HTMLParser.ExpressionBracketContext ctx) {
        String obj = visit(ctx.expression(0));
        String idx = ctx.expression().size() > 1 ? visit(ctx.expression(1)) : "";
        return obj + "[" + idx + "]";
    }

    @Override
    public String visitExpressionConstructor(HTMLParser.ExpressionConstructorContext ctx) {
        HTMLParser.ConstructorDeclarationContext consCtx = ctx.getChild(0) instanceof HTMLParser.ConstructorDeclarationContext ?
                (HTMLParser.ConstructorDeclarationContext) ctx.getChild(0) : null;
        if (consCtx instanceof HTMLParser.ConstructorDeclarationLabelContext) {
            return visitConstructorDeclarationLabel((HTMLParser.ConstructorDeclarationLabelContext) consCtx);
        }
        return "";
    }

    @Override
    public String visitExpressionTrue(HTMLParser.ExpressionTrueContext ctx) {
        return "true";
    }

    @Override
    public String visitExpressionIdentifier(HTMLParser.ExpressionIdentifierContext ctx) {
        return ctx.IDENTIFIER().getText();
    }

    @Override
    public String visitExpressionNot(HTMLParser.ExpressionNotContext ctx) {
        return "!" + visit(ctx.expression());
    }

    @Override
    public String visitExpressionFalse(HTMLParser.ExpressionFalseContext ctx) {
        return "false";
    }

    @Override
    public String visitExpressionArrayLiteral(HTMLParser.ExpressionArrayLiteralContext ctx) {
        for (int i = 0; i < ctx.getChildCount(); i++) {
            var child = ctx.getChild(i);
            if (child instanceof HTMLParser.ArrayLiteralValueLabelContext) {
                return visitArrayLiteralValueLabel((HTMLParser.ArrayLiteralValueLabelContext) child);
            } else if (child instanceof HTMLParser.ArrayLiteralStringLabelContext) {
                return visitArrayLiteralStringLabel((HTMLParser.ArrayLiteralStringLabelContext) child);
            } else if (child instanceof HTMLParser.ArrayLiteralComplexLabelContext) {
                return visitArrayLiteralComplexLabel((HTMLParser.ArrayLiteralComplexLabelContext) child);
            }
        }
        return "";
    }

    @Override
    public String visitExpressionString(HTMLParser.ExpressionStringContext ctx) {
        return ctx.STRING_CONTENT() != null ? ctx.STRING_CONTENT().getText() : "";
    }

    @Override
    public String visitExpressionNull(HTMLParser.ExpressionNullContext ctx) {
        return "null";
    }

    @Override
    public String visitExpressionOr(HTMLParser.ExpressionOrContext ctx) {
        return visit(ctx.expression(0)) + " || " + visit(ctx.expression(1));
    }

    @Override
    public String visitExpressionDotIdentifier(HTMLParser.ExpressionDotIdentifierContext ctx) {
        String result = visit(ctx.expression()) + "." + ctx.IDENTIFIER().getText();
        if (ctx.AS() != null && ctx.type() != null) {
            result += " as " + visit(ctx.type());
        }
        return result;
    }


    @Override
    public String visitExpressionObjectLiteral(HTMLParser.ExpressionObjectLiteralContext ctx) {
        for (int i = 0; i < ctx.getChildCount(); i++) {
            if (ctx.getChild(i) instanceof HTMLParser.ObjectLiteralLabelContext) {
                return visitObjectLiteralLabel((HTMLParser.ObjectLiteralLabelContext) ctx.getChild(i));
            }
        }
        return "";
    }

    @Override
    public String visitExpressionThis(HTMLParser.ExpressionThisContext ctx) {
        HTMLParser.ThisStatementLabelContext thisCtx = ctx.getRuleContext(HTMLParser.ThisStatementLabelContext.class, 0);
        if (thisCtx != null) {
            return visitThisStatementLabel(thisCtx);
        }
        return "";
    }

    @Override
    public String visitBlockLabel(HTMLParser.BlockLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        for (HTMLParser.StatementContext stmtCtx : ctx.statement()) {
            String stmtStr = visit(stmtCtx);
            if (stmtStr != null && !stmtStr.isEmpty()) {
                sb.append(stmtStr).append("\n");
            }
        }
        sb.append("}");
        return sb.toString();
    }


    @Override
    public String visitThisStatementLabel(HTMLParser.ThisStatementLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("this");
        int lastIndex = ctx.expression().size() - 1;
        for (int i = 0; i < ctx.expression().size(); i++) {
            HTMLParser.ExpressionContext exprCtx = ctx.expression(i);
            sb.append(".").append(visit(exprCtx));
        }
        if (ctx.ASSIGN() != null && ctx.expression().size() > 0) {
            int lastDot = sb.lastIndexOf("." + visit(ctx.expression(lastIndex)));
            if (lastDot != -1) sb.delete(lastDot, sb.length());
            sb.append(" = ").append(visit(ctx.expression(lastIndex))).append(";");
        }
        return sb.toString();
    }

    @Override
    public String visitEmitStatementLabel(HTMLParser.EmitStatementLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("this.");
        if (ctx.IDENTIFIER() != null) {
            sb.append(ctx.IDENTIFIER().getText());
        }
        sb.append(".emit(");
        if (ctx.objectLiteral() != null) {
            sb.append(visit(ctx.objectLiteral()));
        }
        sb.append(")");
        if (ctx.SEMICOLON() != null) {
            sb.append(";");
        }
        return sb.toString();
    }


    @Override
    public String visitObjectLiteralLabel(HTMLParser.ObjectLiteralLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (int i = 0; i < ctx.objectProperty().size(); i++) {
            HTMLParser.ObjectPropertyContext propCtx = ctx.objectProperty(i);
            sb.append(visit(propCtx));
            if (i < ctx.objectProperty().size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("}");
        if (ctx.SEMICOLON() != null) {
            sb.append(";");
        }
        return sb.toString();
    }


    @Override
    public String visitObjectPropertyLabel(HTMLParser.ObjectPropertyLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.IDENTIFIER(0).getText()).append(": ");
        if (ctx.STRING_CONTENT() != null) {
            sb.append(ctx.STRING_CONTENT().getText());
        } else if (ctx.VALUE() != null) {
            sb.append(ctx.VALUE().getText());
        } else if (ctx.IDENTIFIER().size() > 1) {
            sb.append(ctx.IDENTIFIER(1).getText());
        } else {
            for (ParseTree child : ctx.children) {
                if (child instanceof HTMLParser.ThisStatementLabelContext) {
                    sb.append(visitThisStatementLabel((HTMLParser.ThisStatementLabelContext) child));
                } else if (child instanceof HTMLParser.ArrayLiteralContext) {
                    sb.append(visit(child));
                }
            }
        }
        return sb.toString();
    }


    @Override
    public String visitArrayLiteralValueLabel(HTMLParser.ArrayLiteralValueLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < ctx.VALUE().size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(ctx.VALUE(i).getText());
        }
        sb.append("]");
        return sb.toString();
    }

    @Override
    public String visitArrayLiteralStringLabel(HTMLParser.ArrayLiteralStringLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < ctx.STRING_CONTENT().size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(ctx.STRING_CONTENT(i).getText());
        }
        sb.append("]");
        return sb.toString();
    }

    @Override
    public String visitArrayLiteralComplexLabel(HTMLParser.ArrayLiteralComplexLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        boolean first = true;
        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);
            if (child instanceof HTMLParser.ObjectLiteralLabelContext ||
                    child instanceof HTMLParser.SpreadElementLabelContext ||
                    child instanceof HTMLParser.ExpressionContext) {

                if (!first) sb.append(", ");
                sb.append(visit(child));
                first = false;
            }
        }
        sb.append("]");
        return sb.toString();
    }


    @Override
    public String visitTupleLiteralLabel(HTMLParser.TupleLiteralLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < ctx.VALUE().size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(ctx.VALUE(i).getText());
        }
        sb.append("]");
        return sb.toString();
    }


    @Override
    public String visitNgForDirectiveLabel(HTMLParser.NgForDirectiveLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.NG_FOR().getText());
        if (ctx.STRING_CONTENT() != null) {
            sb.append(" = ").append(ctx.STRING_CONTENT().getText());
        }
        return sb.toString();
    }

    @Override
    public String visitNgIfDirectiveLabel(HTMLParser.NgIfDirectiveLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.NG_IF().getText());
        if (ctx.STRING_CONTENT() != null) {
            sb.append(" = ").append(ctx.STRING_CONTENT().getText());
        }
        return sb.toString();
    }


    @Override
    public String visitNumberTypeLabel(HTMLParser.NumberTypeLabelContext ctx) {
        return "number";
    }

    @Override
    public String visitNumberArrayTypeLabel(HTMLParser.NumberArrayTypeLabelContext ctx) {
        return "number[]";
    }

    @Override
    public String visitStringTypeLabel(HTMLParser.StringTypeLabelContext ctx) {
        return "string";
    }

    @Override
    public String visitBooleanTypeLabel(HTMLParser.BooleanTypeLabelContext ctx) {
        return "boolean";
    }

    @Override
    public String visitArrayGenericTypeLabel(HTMLParser.ArrayGenericTypeLabelContext ctx) {
        String inner = ctx.type() != null ? visit(ctx.type()) : "";
        return "Array<" + inner + ">";
    }

    @Override
    public String visitTupleTypeLabel(HTMLParser.TupleTypeLabelContext ctx) {
        if (ctx.type() != null && !ctx.type().isEmpty()) {
            List<String> types = new ArrayList<>();
            for (HTMLParser.TypeContext tCtx : ctx.type()) {
                types.add(visit(tCtx));
            }
            return "[" + String.join(", ", types) + "]";
        }
        return "[]";
    }

    @Override
    public String visitEnumTypeLabel(HTMLParser.EnumTypeLabelContext ctx) {
        return "Enum";
    }

    @Override
    public String visitAnyTypeLabel(HTMLParser.AnyTypeLabelContext ctx) {
        return ctx.LBRACKET() != null ? "any[]" : "any";
    }

    @Override
    public String visitVoidTypeLabel(HTMLParser.VoidTypeLabelContext ctx) {
        return "void";
    }

    @Override
    public String visitIdentifierTypeLabel(HTMLParser.IdentifierTypeLabelContext ctx) {
        return ctx.IDENTIFIER().getText(); // يبقى حسب اسم النوع المعرّف
    }


    @Override
    public String visitAssignmentExpressionLabel(HTMLParser.AssignmentExpressionLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (TerminalNode id : ctx.IDENTIFIER()) {
            sb.append(id.getText()).append(" ");
        }
        sb.append("= ");
        if (ctx.expression() != null) {
            sb.append(visit(ctx.expression()));
        }
        sb.append(";");
        return sb.toString();
    }

    @Override
    public String visitAssignmentAnyTypeLabel(HTMLParser.AssignmentAnyTypeLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (TerminalNode id : ctx.IDENTIFIER()) {
            sb.append(id.getText()).append(" ");
        }
        sb.append("= ");
        if (ctx.any_type() != null && !ctx.any_type().isEmpty()) {
            List<String> anyStrings = new ArrayList<>();
            for (HTMLParser.Any_typeContext anyCtx : ctx.any_type()) {
                anyStrings.add(visit(anyCtx));
            }
            sb.append(String.join(", ", anyStrings));
        }
        return sb.toString();
    }


    @Override
    public String visitAnyValueLabel(HTMLParser.AnyValueLabelContext ctx) {
        return ctx.VALUE().getText();
    }

    @Override
    public String visitAnyColorCodeLabel(HTMLParser.AnyColorCodeLabelContext ctx) {
        return ctx.COLOR_CODE().getText();
    }

    @Override
    public String visitAnyIdentifierLabel(HTMLParser.AnyIdentifierLabelContext ctx) {
        return ctx.IDENTIFIER().getText();
    }

    @Override
    public String visitAnyNumberLabel(HTMLParser.AnyNumberLabelContext ctx) {
        return ctx.NUMBER().getText();
    }

    @Override
    public String visitAnyStringLabel(HTMLParser.AnyStringLabelContext ctx) {
        return ctx.STRING().getText();
    }

    @Override
    public String visitAnyAnyLabel(HTMLParser.AnyAnyLabelContext ctx) {
        return ctx.ANY().getText();
    }

    @Override
    public String visitAnyArrayProductLabel(HTMLParser.AnyArrayProductLabelContext ctx) {
        List<String> products = new ArrayList<>();
        for (HTMLParser.ProductContext pCtx : ctx.product()) {
            products.add(visit(pCtx));
        }
        return "[" + String.join(", ", products) + "]";
    }

    @Override
    public String visitProductObjectLabel(HTMLParser.ProductObjectLabelContext ctx) {
        List<String> parts = new ArrayList<>();
        if (ctx.IDENTIFIER().size() >= 1 && ctx.NUMBER().size() >= 1) {
            parts.add(ctx.IDENTIFIER(0).getText() + ": " + ctx.NUMBER(0).getText());
        }
        if (ctx.IDENTIFIER().size() >= 2 && ctx.STRING().size() >= 1) {
            parts.add(ctx.IDENTIFIER(1).getText() + ": \"" + ctx.STRING(0).getText() + "\"");
        }
        if (ctx.IDENTIFIER().size() >= 3 && ctx.STRING().size() >= 2) {
            parts.add(ctx.IDENTIFIER(2).getText() + ": \"" + ctx.STRING(1).getText() + "\"");
        }
        return "{" + String.join(", ", parts) + "}";
    }


    @Override
    public String visitObjectCreationLabel(HTMLParser.ObjectCreationLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (ctx.LET() != null) {
            sb.append(ctx.LET().getText()).append(" ");
        } else if (ctx.CONST() != null) {
            sb.append(ctx.CONST().getText()).append(" ");
        }
        if (ctx.IDENTIFIER().size() >= 2) {
            sb.append(ctx.IDENTIFIER(0).getText()).append(" = new ");
            sb.append(ctx.IDENTIFIER(1).getText());
        }
        sb.append("(");
        if (ctx.expression() != null && !ctx.expression().isEmpty()) {
            List<String> args = new ArrayList<>();
            for (HTMLParser.ExpressionContext exprCtx : ctx.expression()) {
                args.add(visit(exprCtx));
            }
            sb.append(String.join(", ", args));
        }
        sb.append(")");
        sb.append(";");
        return sb.toString();
    }

    @Override
    public String visitSpreadElementLabel(HTMLParser.SpreadElementLabelContext ctx) {
        if (ctx.IDENTIFIER() != null) {
            return "..." + ctx.IDENTIFIER().getText();
        }
        return "";
    }


    @Override
    public String visitIfStatementLabel(HTMLParser.IfStatementLabelContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("if (");
        if (ctx.expression() != null && !ctx.expression().isEmpty()) {
            for (int i = 0; i < ctx.expression().size(); i++) {
                sb.append(visit(ctx.expression(i)));
                if (i < ctx.expression().size() - 1) {
                    sb.append(", ");
                }
            }
        }
        sb.append(") ");
        if ( ctx.statement() != null) {
            sb.append("{\n");
            for (HTMLParser.StatementContext stmtCtx : ctx.statement()) {
                sb.append(visit(stmtCtx)).append("\n");
            }
            sb.append("}");
        }
        if (ctx.ELSE() != null) {
            sb.append(" else ");
            sb.append("{\n");
            for (HTMLParser.StatementContext stmtCtx : ctx.statement()) {
                sb.append(visit(stmtCtx)).append("\n");
            }
            sb.append("}");
        }
        return sb.toString();
    }
}