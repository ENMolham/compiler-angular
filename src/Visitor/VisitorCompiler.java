package Visitor;

import AST.*;
import SymbolTable.TableStructure;
import antlr.HTMLParser;
import antlr.HTMLParserBaseVisitor;
import org.antlr.v4.runtime.tree.ParseTree;
import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.tree.TerminalNode;
import SemanticCheck.SemanticCheck;
import SemanticCheck.CheckImport;
import SemanticCheck.FunctionErrorCheck;
import SemanticCheck.CheckTag;
import SemanticCheck.CheckUniqueSelector;
public class VisitorCompiler extends HTMLParserBaseVisitor {
    TableStructure symbolTable = new TableStructure();
    public VisitorCompiler() {
    }

    @Override
    public Object visitProgram(HTMLParser.ProgramContext ctx) {
        Program programNode = new Program();
        if (ctx.statement() != null) {
            List<Statement> statements = new ArrayList<>();
            for (HTMLParser.StatementContext stmtCtx : ctx.statement()) {
                Statement stmt = (Statement) visit(stmtCtx);
                if (stmt != null) {
                    statements.add(stmt);
                }
            }
            programNode.setStatementArrayList(statements);
            System.out.println("\n================== Symbol Table ==================");
            symbolTable.printTable();
            SemanticCheck semanticCheck = new SemanticCheck(symbolTable);
            boolean passed = semanticCheck.check();
            System.out.println("\nSemantic check status: " + (passed ? "Passed ✅" : "Failed ❌"));
            System.out.println("\n================== Symbol Table2 ==================");
            symbolTable.printImportTable();
            CheckImport importc=new CheckImport(symbolTable);
            boolean passed1 = importc.check();
            System.out.println("\nSemantic check status: " + (passed1 ? "Passed ✅" : "Failed ❌"));
            System.out.println("\n================== Symbol Table3 ==================");
            symbolTable.printFunctionTable();
            FunctionErrorCheck function =new FunctionErrorCheck(symbolTable);
            boolean passed2 = function.check();
            System.out.println("\nSemantic check status: " + (passed2 ? "Passed ✅" : "Failed ❌"));
            CheckTag tagChecker = new CheckTag(symbolTable);
            boolean tagsValid = tagChecker.check();
            System.out.println("Tag matching status: " + (tagsValid ? "Passed ✅" : "Failed ❌"));
            System.out.println("\n================== Symbol Table3 ==================");
            symbolTable.printTagTable();
            CheckUniqueSelector checkUniqueSelector=new CheckUniqueSelector(symbolTable);
            boolean passed4 = checkUniqueSelector.check();
            System.out.println("Tag matching status: " + (passed4 ? "Passed ✅" : "Failed ❌"));
            System.out.println("\n================== Symbol Table4 ==================");
            symbolTable.printSelectorTable();
        }
        return programNode;
    }

    @Override
    public Declaration visitDeclarationStat(HTMLParser.DeclarationStatContext ctx) {
        return (Declaration) visit(ctx.declaration());
    }

    @Override
    public HtmlProgram visitHtmlProgramStat(HTMLParser.HtmlProgramStatContext ctx) {
        return (HtmlProgram) visit(ctx.htmlProgram());
    }

    @Override
    public CssProgram visitCssProgramStat(HTMLParser.CssProgramStatContext ctx) {
        return (CssProgram) visit(ctx.cssProgram());
    }

    @Override
    public VariableDeclaration visitVariableDeclarationStat(HTMLParser.VariableDeclarationStatContext ctx) {
        return (VariableDeclaration) visit(ctx.variableDeclaration());
    }

    @Override
    public ImportModelDeclaration visitImportModelDeclarationStat(HTMLParser.ImportModelDeclarationStatContext ctx) {
        return (ImportModelDeclaration) visit(ctx.importModelDeclaration());
    }

    @Override
    public ExportModelDeclaration visitExportModelDeclarationStat(HTMLParser.ExportModelDeclarationStatContext ctx) {
        return (ExportModelDeclaration) visit(ctx.exportModelDeclaration());
    }

    @Override
    public FunctionDeclaration visitFunctionDeclarationStat(HTMLParser.FunctionDeclarationStatContext ctx) {
        return (FunctionDeclaration) visit(ctx.functionDeclaration());
    }

    @Override
    public ClassDeclaration visitClassDeclarationStat(HTMLParser.ClassDeclarationStatContext ctx) {
        return (ClassDeclaration) visit(ctx.classDeclaration());
    }

    @Override
    public InterfaceDeclaration visitInterfaceDeclarationStat(HTMLParser.InterfaceDeclarationStatContext ctx) {
        return (InterfaceDeclaration) visit(ctx.interfaceDeclaration());
    }

    @Override
    public ObjectCreation visitObjectCreationStat(HTMLParser.ObjectCreationStatContext ctx) {
        return (ObjectCreation) visit(ctx.objectCreation());
    }

    @Override
    public EnumDeclaration visitEnumDeclarationStat(HTMLParser.EnumDeclarationStatContext ctx) {
        return (EnumDeclaration) visit(ctx.enumDeclaration());
    }

    @Override
    public ConsolDeclaration visitConsolDeclarationStat(HTMLParser.ConsolDeclarationStatContext ctx) {
        return (ConsolDeclaration) visit(ctx.consolDeclaration());
    }

    @Override
    public ExpressionStatement visitExpressionStatementStat(HTMLParser.ExpressionStatementStatContext ctx) {
        return (ExpressionStatement) visit(ctx.expressionStatement());
    }

    @Override
    public ReturnStatement visitReturnStatementStat(HTMLParser.ReturnStatementStatContext ctx) {
        return (ReturnStatement) visit(ctx.returnStatement());
    }

    @Override
    public ThrowStatement visitThrowStatementStat(HTMLParser.ThrowStatementStatContext ctx) {
        return (ThrowStatement) visit(ctx.throwStatement());
    }

    @Override
    public ObjectClass visitObjectClassStat(HTMLParser.ObjectClassStatContext ctx) {
        return (ObjectClass) visit(ctx.objectClass());
    }

    @Override
    public ObjectInterface visitObjectInterfaceStat(HTMLParser.ObjectInterfaceStatContext ctx) {
        return (ObjectInterface) visit(ctx.objectInterface());
    }

    @Override
    public CallFunctios visitCallFunctiosStat(HTMLParser.CallFunctiosStatContext ctx) {
        return (CallFunctios) visit(ctx.callFunctios());
    }

    @Override
    public Assignment visitAssignmentStat(HTMLParser.AssignmentStatContext ctx) {
        return (Assignment) visit(ctx.assignment());
    }

    @Override
    public EmitStatement visitEmitStatementStat(HTMLParser.EmitStatementStatContext ctx) {
        return (EmitStatement) visit(ctx.emitStatement());
    }

    @Override
    public ThisStatement visitThisStatementStat(HTMLParser.ThisStatementStatContext ctx) {
        return (ThisStatement) visit(ctx.thisStatement());
    }

    @Override
    public IfStatement visitIfStatementStat(HTMLParser.IfStatementStatContext ctx) {
        return (IfStatement) visit(ctx.ifStatement());
    }

    @Override
    public ServiceDeclaration visitServiceDeclarationStat(HTMLParser.ServiceDeclarationStatContext ctx) {
        return (ServiceDeclaration) visit(ctx.serviceDeclaration());
    }

    @Override
    public ComponentDeclaration visitComponentDeclarationStat(HTMLParser.ComponentDeclarationStatContext ctx) {
        return (ComponentDeclaration) visit(ctx.componentDeclaration());
    }

    @Override
    public ComponentDeclaration visitComponentDeclarationLabel(HTMLParser.ComponentDeclarationLabelContext ctx) {
        ComponentDeclaration componentDecl = new ComponentDeclaration();
        List<ComponentBody> bodies = new ArrayList<>();
        int decoratorLine = ctx.getStart().getLine();
        symbolTable.addRow("decorator", "@Component", decoratorLine, null);
        boolean hasSelector = false; // يتحقق إذا كان أي body يحتوي Selector
        for (HTMLParser.ComponentBodyContext bodyCtx : ctx.componentBody()) {
            ComponentBody body = null;
            if (bodyCtx instanceof HTMLParser.SelectorLabelContext selectorCtx) {
                body = visitSelectorLabel(selectorCtx);
                hasSelector = true;
            } else if (bodyCtx instanceof HTMLParser.TemplateLabelContext templateCtx) {
                body = visitTemplateLabel(templateCtx);
            } else if (bodyCtx instanceof HTMLParser.TemplateUrlLabelContext templateUrlCtx) {
                body = visitTemplateUrlLabel(templateUrlCtx);
            } else if (bodyCtx instanceof HTMLParser.StyleUrlsLabelContext styleUrlsCtx) {
                body = visitStyleUrlsLabel(styleUrlsCtx);
            } else if (bodyCtx instanceof HTMLParser.StylesLabelContext stylesCtx) {
                body = visitStylesLabel(stylesCtx);
            } else if (bodyCtx instanceof HTMLParser.ImportsLabelContext importsCtx) {
                body = visitImportsLabel(importsCtx);
            } else if (bodyCtx instanceof HTMLParser.StandaloneLabelContext standaloneCtx) {
                body = visitStandaloneLabel(standaloneCtx);
            }
            if (body != null) {
                bodies.add(body);
            }
        }
        if (!hasSelector) {
            System.err.printf("[Warning] Component is missing selector at line %d%n", decoratorLine);
        }
        componentDecl.setComponentBodyArrayList(bodies);
        return componentDecl;
    }


    private ComponentBody currentComponentBody;


    @Override
    public ComponentBody visitSelectorLabel(HTMLParser.SelectorLabelContext ctx) {
        if (currentComponentBody == null) currentComponentBody = new ComponentBody();
        String selector = ctx.STRING_CONTENT().getText().replace("\"", "");
        currentComponentBody.setSelector(selector);
        int line = ctx.getStart().getLine();
        int column = ctx.getStart().getCharPositionInLine();
        symbolTable.addRow("component-property", "selector", line, selector);
        symbolTable.addSelector(selector, line, column);
        return currentComponentBody;
    }

    // visit template
    @Override
    public ComponentBody visitTemplateLabel(HTMLParser.TemplateLabelContext ctx) {
        if (currentComponentBody == null) currentComponentBody = new ComponentBody();
        HtmlProgram html = null;
        if (ctx.htmlProgram() instanceof HTMLParser.HtmlProgramFullContext fullCtx) {
            html = visitHtmlProgramFull(fullCtx);
        } else if (ctx.htmlProgram() instanceof HTMLParser.HtmlProgramElementContext elemCtx) {
            html = visitHtmlProgramElement(elemCtx);
        }
        currentComponentBody.setHtmlProgram(html);
        return currentComponentBody;
    }

    // visit templateUrl
    @Override
    public ComponentBody visitTemplateUrlLabel(HTMLParser.TemplateUrlLabelContext ctx) {
        if (currentComponentBody == null) currentComponentBody = new ComponentBody();
        currentComponentBody.setTemplateUrl(ctx.STRING_CONTENT().getText().replace("\"", ""));
        return currentComponentBody;
    }

    // visit styleUrls
    @Override
    public ComponentBody visitStyleUrlsLabel(HTMLParser.StyleUrlsLabelContext ctx) {
        if (currentComponentBody == null) currentComponentBody = new ComponentBody();
        ArrayLiteral array = null;
        if (ctx.arrayLiteral() instanceof HTMLParser.ArrayLiteralValueLabelContext valueCtx) {
            array = visitArrayLiteralValueLabel(valueCtx);
        } else if (ctx.arrayLiteral() instanceof HTMLParser.ArrayLiteralStringLabelContext stringCtx) {
            array = visitArrayLiteralStringLabel(stringCtx);
        } else if (ctx.arrayLiteral() instanceof HTMLParser.ArrayLiteralComplexLabelContext complexCtx) {
            array = visitArrayLiteralComplexLabel(complexCtx);
        }
        currentComponentBody.setStyleUrls(array);
        return currentComponentBody;
    }

    // visit styles
    @Override
    public ComponentBody visitStylesLabel(HTMLParser.StylesLabelContext ctx) {
        if (currentComponentBody == null) currentComponentBody = new ComponentBody();
        for (HTMLParser.CssProgramContext cssCtx : ctx.cssProgram()) {
            CssProgram css = null;
            if (cssCtx instanceof HTMLParser.CssProgramFullContext fullCtx) {
                css = visitCssProgramFull(fullCtx);
            } else if (cssCtx instanceof HTMLParser.CssProgramRulesOnlyContext rulesCtx) {
                css = visitCssProgramRulesOnly(rulesCtx);
            }
            if (css != null) currentComponentBody.addStyle(css);
        }
        return currentComponentBody;
    }

    // visit imports
    @Override
    public ComponentBody visitImportsLabel(HTMLParser.ImportsLabelContext ctx) {
        if (currentComponentBody == null) currentComponentBody = new ComponentBody();
        for (TerminalNode id : ctx.IDENTIFIER()) {
            currentComponentBody.addImport(id.getText());
        }
        return currentComponentBody;
    }

    // visit standalone
    @Override
    public ComponentBody visitStandaloneLabel(HTMLParser.StandaloneLabelContext ctx) {
        if (currentComponentBody == null) currentComponentBody = new ComponentBody();
        boolean value = ctx.TRUE() != null;
        if (ctx.FALSE() != null) value = false;
        currentComponentBody.setStandalone(value);
        return currentComponentBody;
    }

    @Override
    public ServiceDeclaration visitServiceDeclarationLabel(HTMLParser.ServiceDeclarationLabelContext ctx) {
        ServiceDeclaration service = new ServiceDeclaration();
        if (ctx.STRING_CONTENT() != null) {
            service.setProvidedIn(ctx.STRING_CONTENT().getText().replace("\"", ""));
        }
        return service;
    }

    @Override
    public HtmlProgram visitHtmlProgramFull(HTMLParser.HtmlProgramFullContext ctx) {
        HtmlProgram program = new HtmlProgram();
        for (HTMLParser.HtmlElementContext elemCtx : ctx.htmlElement()) {
            HtmlElement element = null;
            if (elemCtx instanceof HTMLParser.HtmlElementSelfClosingContext selfClosingCtx) {
                element = visitHtmlElementSelfClosing(selfClosingCtx);
            } else if (elemCtx instanceof HTMLParser.HtmlElementWithChildrenContext childrenCtx) {
                element = visitHtmlElementWithChildren(childrenCtx);
            }
            if (element != null) {
                program.addHtmlElement(element);
            }
        }
        return program;
    }

    @Override
    public HtmlProgram visitHtmlProgramElement(HTMLParser.HtmlProgramElementContext ctx) {
        HtmlProgram program = new HtmlProgram();
        HtmlElement element = null;
        if (ctx.htmlElement() instanceof HTMLParser.HtmlElementSelfClosingContext selfClosingCtx) {
            element = visitHtmlElementSelfClosing(selfClosingCtx);
        } else if (ctx.htmlElement() instanceof HTMLParser.HtmlElementWithChildrenContext childrenCtx) {
            element = visitHtmlElementWithChildren(childrenCtx);
        }
        if (element != null) {
            program.addHtmlElement(element);
        }
        return program;
    }

    @Override
    public HtmlElement visitHtmlElementSelfClosing(HTMLParser.HtmlElementSelfClosingContext ctx) {
        HtmlElement element = new HtmlElement();
        String tagName = ctx.HTML_ELEMENT().getText();
        element.setTagName(tagName);
        int line = ctx.getStart().getLine();
        int column = ctx.getStart().getCharPositionInLine();
        symbolTable.addTagRow(tagName, "self-closing", line, column, "closed");
        // attributes
        for (HTMLParser.AttributeContext attrCtx : ctx.attribute()) {
            if (attrCtx instanceof HTMLParser.AttributeStringContext stringCtx) {
                element.addAttribute(visitAttributeString(stringCtx));
            } else if (attrCtx instanceof HTMLParser.AttributeQuotedContext quotedCtx) {
                element.addAttribute(visitAttributeQuoted(quotedCtx));
            } else if (attrCtx instanceof HTMLParser.AttributePropertyBindingContext propCtx) {
                element.addAttribute(visitAttributePropertyBinding(propCtx));
            } else if (attrCtx instanceof HTMLParser.AttributeEventBindingContext eventCtx) {
                element.addAttribute(visitAttributeEventBinding(eventCtx));
            } else if (attrCtx instanceof HTMLParser.AttributeTwoWayBindingContext twoWayCtx) {
                element.addAttribute(visitAttributeTwoWayBinding(twoWayCtx));
            } else if (attrCtx instanceof HTMLParser.AttributeColonContext colonCtx) {
                element.addAttribute(visitAttributeColon(colonCtx));
            }
        }
        for (HTMLParser.NgDirectiveContext dirCtx : ctx.ngDirective()) {
            if (dirCtx instanceof HTMLParser.NgForDirectiveLabelContext forCtx) {
                element.addNgDirective(visitNgForDirectiveLabel(forCtx));
            } else if (dirCtx instanceof HTMLParser.NgIfDirectiveLabelContext ifCtx) {
                element.addNgDirective(visitNgIfDirectiveLabel(ifCtx));
            }
        }
        return element;
    }

    @Override
    public HtmlElement visitHtmlElementWithChildren(HTMLParser.HtmlElementWithChildrenContext ctx) {
        HtmlElement element = new HtmlElement();
        String openTagName = ctx.HTML_ELEMENT(0).getText();
        element.setTagName(openTagName);
        int line = ctx.getStart().getLine();
        int column = ctx.getStart().getCharPositionInLine();
        symbolTable.addTagRow(openTagName, "open", line, column, "pending");
        for (HTMLParser.AttributeContext attrCtx : ctx.attribute()) {
            if (attrCtx instanceof HTMLParser.AttributeStringContext stringCtx) {
                element.addAttribute(visitAttributeString(stringCtx));
            } else if (attrCtx instanceof HTMLParser.AttributeQuotedContext quotedCtx) {
                element.addAttribute(visitAttributeQuoted(quotedCtx));
            } else if (attrCtx instanceof HTMLParser.AttributePropertyBindingContext propCtx) {
                element.addAttribute(visitAttributePropertyBinding(propCtx));
            } else if (attrCtx instanceof HTMLParser.AttributeEventBindingContext eventCtx) {
                element.addAttribute(visitAttributeEventBinding(eventCtx));
            } else if (attrCtx instanceof HTMLParser.AttributeTwoWayBindingContext twoWayCtx) {
                element.addAttribute(visitAttributeTwoWayBinding(twoWayCtx));
            } else if (attrCtx instanceof HTMLParser.AttributeColonContext colonCtx) {
                element.addAttribute(visitAttributeColon(colonCtx));
            }
        }
        for (HTMLParser.NgDirectiveContext dirCtx : ctx.ngDirective()) {
            if (dirCtx instanceof HTMLParser.NgForDirectiveLabelContext forCtx) {
                element.addNgDirective(visitNgForDirectiveLabel(forCtx));
            } else if (dirCtx instanceof HTMLParser.NgIfDirectiveLabelContext ifCtx) {
                element.addNgDirective(visitNgIfDirectiveLabel(ifCtx));
            }
        }
        for (ParseTree childCtx : ctx.children) {
            if (childCtx instanceof HTMLParser.HtmlElementSelfClosingContext selfClosingCtx) {
                element.addChild(visitHtmlElementSelfClosing(selfClosingCtx));
            } else if (childCtx instanceof HTMLParser.HtmlElementWithChildrenContext childrenCtx) {
                element.addChild(visitHtmlElementWithChildren(childrenCtx));
            } else if (childCtx instanceof HTMLParser.HtmlContentInterpolationContext interpCtx) {
                element.addChild(visitHtmlContentInterpolation(interpCtx));
            } else if (childCtx instanceof HTMLParser.HtmlContentStringContext stringCtx) {
                element.addChild(visitHtmlContentString(stringCtx));
            } else if (childCtx instanceof HTMLParser.HtmlContentIdentifierContext idCtx) {
                element.addChild(visitHtmlContentIdentifier(idCtx));
            } else if (childCtx instanceof HTMLParser.HtmlContentIdentifierColonContext idColonCtx) {
                element.addChild(visitHtmlContentIdentifierColon(idColonCtx));
            }
        }
        String closeTagName = ctx.HTML_ELEMENT(1).getText();
        int closeLine = ctx.TAG_OPEN_SLASH().getSymbol().getLine();
        int closeColumn = ctx.TAG_OPEN_SLASH().getSymbol().getCharPositionInLine();
        if (!closeTagName.equals(openTagName)) {
            System.err.printf(
                    "[Error] Mismatched tag: expected </%s> but found </%s> at line %d%n",
                    openTagName,
                    closeTagName,
                    closeLine
            );
        }
        symbolTable.addTagRow(closeTagName, "close", closeLine, closeColumn, "pending");
        return element;
    }

    @Override
    public HtmlContent visitHtmlContentInterpolation(HTMLParser.HtmlContentInterpolationContext ctx) {
        HtmlContent content = new HtmlContent();
        List<String> interpolations = new ArrayList<>();
        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);
            if (child.getText() != null && !child.getText().isEmpty()) {
                interpolations.add(child.getText());
            }
        }
        content.setInterpolations(interpolations);
        return content;
    }

    @Override
    public HtmlContent visitHtmlContentString(HTMLParser.HtmlContentStringContext ctx) {
        HtmlContent content = new HtmlContent();
        content.setTextContent(ctx.getText().replace("\"", ""));
        return content;
    }

    @Override
    public HtmlContent visitHtmlContentIdentifier(HTMLParser.HtmlContentIdentifierContext ctx) {
        HtmlContent content = new HtmlContent();
        content.setIdentifier(ctx.IDENTIFIER().getText());
        content.setHasColonAfterIdentifier(false);
        return content;
    }

    @Override
    public HtmlContent visitHtmlContentIdentifierColon(HTMLParser.HtmlContentIdentifierColonContext ctx) {
        HtmlContent content = new HtmlContent();
        content.setIdentifier(ctx.IDENTIFIER().getText());
        content.setHasColonAfterIdentifier(true);
        return content;
    }

    @Override
    public Attribute visitAttributeString(HTMLParser.AttributeStringContext ctx) {
        Attribute attr = new Attribute();
        attr.setName(ctx.IDENTIFIER() != null ? ctx.IDENTIFIER().getText() : ctx.CLASS().getText());
        attr.setValue(ctx.STRING_CONTENT().getText().replace("\"", ""));
        attr.setType("String");
        return attr;
    }

    @Override
    public Attribute visitAttributeQuoted(HTMLParser.AttributeQuotedContext ctx) {
        Attribute attr = new Attribute();
        attr.setName(ctx.IDENTIFIER().getText());
        attr.setValue(ctx.getText().substring(ctx.getText().indexOf("\"") + 1, ctx.getText().lastIndexOf("\"")));
        attr.setType("Quoted");
        return attr;
    }

    @Override
    public Attribute visitAttributePropertyBinding(HTMLParser.AttributePropertyBindingContext ctx) {
        Attribute attr = new Attribute();
        attr.setName(ctx.IDENTIFIER().getText());
        attr.setValue(ctx.STRING_CONTENT().getText().replace("\"", ""));
        attr.setType("PropertyBinding");
        return attr;
    }

    @Override
    public Attribute visitAttributeEventBinding(HTMLParser.AttributeEventBindingContext ctx) {
        Attribute attr = new Attribute();
        attr.setName(ctx.IDENTIFIER().getText());
        String rawValue = ctx.STRING_CONTENT().getText().replace("\"", "");
        attr.setValue(rawValue);
        attr.setType("EventBinding");
        if (rawValue.contains("(")) {
            String functionName = rawValue.split("\\(")[0].trim();
            int line = ctx.getStart().getLine();
            symbolTable.addFunctionRow("function-call", functionName, line);
        }
        return attr;
    }


    @Override
    public Attribute visitAttributeTwoWayBinding(HTMLParser.AttributeTwoWayBindingContext ctx) {
        Attribute attr = new Attribute();
        attr.setName(ctx.IDENTIFIER().getText());
        attr.setValue(ctx.STRING_CONTENT().getText().replace("\"", ""));
        attr.setType("TwoWayBinding");
        return attr;
    }

    @Override
    public Attribute visitAttributeColon(HTMLParser.AttributeColonContext ctx) {
        Attribute attr = new Attribute();
        attr.setName(ctx.IDENTIFIER().getText());
        attr.setValue(null);
        attr.setType("Colon");
        return attr;
    }

    @Override
    public CssProgram visitCssProgramFull(HTMLParser.CssProgramFullContext ctx) {
        CssProgram program = new CssProgram();
        for (HTMLParser.CssRuleContext ruleCtx : ctx.cssRule()) {
            if (ruleCtx instanceof HTMLParser.CssRuleStandardContext standardCtx) {
                program.getCssRules().add(visitCssRuleStandard(standardCtx));
            } else if (ruleCtx instanceof HTMLParser.CssRulePseudoContext pseudoCtx) {
                program.getCssRules().add(visitCssRulePseudo(pseudoCtx));
            }
        }
        return program;
    }

    @Override
    public CssProgram visitCssProgramRulesOnly(HTMLParser.CssProgramRulesOnlyContext ctx) {
        CssProgram program = new CssProgram();

        for (HTMLParser.CssRuleContext ruleCtx : ctx.cssRule()) {
            if (ruleCtx instanceof HTMLParser.CssRuleStandardContext standardCtx) {
                program.getCssRules().add(visitCssRuleStandard(standardCtx));
            } else if (ruleCtx instanceof HTMLParser.CssRulePseudoContext pseudoCtx) {
                program.getCssRules().add(visitCssRulePseudo(pseudoCtx));
            }
        }
        return program;
    }

    @Override
    public CssRule visitCssRuleStandard(HTMLParser.CssRuleStandardContext ctx) {
        CssRule rule = new CssRule();
        if (ctx.selector() != null) {
            rule.setSelector(visitSelectorCssLabel((HTMLParser.SelectorCssLabelContext) ctx.selector()));
        }
        List<CssProperty> properties = new ArrayList<>();
        for (HTMLParser.CssPropertyContext propCtx : ctx.cssProperty()) {
            properties.add(visitCssPropertyLabel((HTMLParser.CssPropertyLabelContext) propCtx));
        }
        rule.setCssProperties(properties);

        return rule;
    }

    @Override
    public CssRule visitCssRulePseudo(HTMLParser.CssRulePseudoContext ctx) {
        CssRule rule = new CssRule();
        if (ctx.selector() != null) {
            rule.setSelector(visitSelectorCssLabel((HTMLParser.SelectorCssLabelContext) ctx.selector()));
        }
        List<CssProperty> properties = new ArrayList<>();
        for (HTMLParser.CssPropertyContext propCtx : ctx.cssProperty()) {
            properties.add(visitCssPropertyLabel((HTMLParser.CssPropertyLabelContext) propCtx));
        }
        rule.setCssProperties(properties);
        return rule;
    }

    @Override
    public CssProperty visitCssPropertyLabel(HTMLParser.CssPropertyLabelContext ctx) {
        CssProperty property = new CssProperty();
        if (!ctx.CSS_PROPERTY().isEmpty()) {
            property.setName(ctx.CSS_PROPERTY(0).getText());
        }
        StringBuilder valueBuilder = new StringBuilder();
        if (!ctx.VALUE().isEmpty()) {
            for (TerminalNode val : ctx.VALUE()) {
                if (!valueBuilder.isEmpty()) valueBuilder.append(" ");
                valueBuilder.append(val.getText());
            }
        }
        if (!ctx.CSS_PROPERTY().isEmpty()) {
            for (int i = 1; i < ctx.CSS_PROPERTY().size(); i++) {
                if (!valueBuilder.isEmpty()) valueBuilder.append(" ");
                valueBuilder.append(ctx.CSS_PROPERTY(i).getText());
            }
        }
        if (ctx.callFunctios() != null) {
            if (ctx.callFunctios() instanceof HTMLParser.CallFunctionLabelContext) {
                if (!valueBuilder.isEmpty()) valueBuilder.append(" ");
                valueBuilder.append(visitCallFunctionLabel((HTMLParser.CallFunctionLabelContext) ctx.callFunctios()).toString());
            } else if (ctx.callFunctios() instanceof HTMLParser.CallFunctionBacktickContext) {
                if (!valueBuilder.isEmpty()) valueBuilder.append(" ");
                valueBuilder.append(visitCallFunctionBacktick((HTMLParser.CallFunctionBacktickContext) ctx.callFunctios()).toString());
            }
        }

        property.setValue(!valueBuilder.isEmpty() ? valueBuilder.toString() : null);
        return property;
    }

    @Override
    public Selector visitSelectorCssLabel(HTMLParser.SelectorCssLabelContext ctx) {
        Selector selector = new Selector();
        for (HTMLParser.SimpleSelectorContext simpleCtx : ctx.simpleSelector()) {
            SimpleSelector ss = null;
            if (simpleCtx instanceof HTMLParser.SimpleSelectorClassContext) {
                ss = visitSimpleSelectorClass((HTMLParser.SimpleSelectorClassContext) simpleCtx);
            } else if (simpleCtx instanceof HTMLParser.SimpleSelectorIdContext) {
                ss = visitSimpleSelectorId((HTMLParser.SimpleSelectorIdContext) simpleCtx);
            } else if (simpleCtx instanceof HTMLParser.SimpleSelectorIdentifierContext) {
                ss = visitSimpleSelectorIdentifier((HTMLParser.SimpleSelectorIdentifierContext) simpleCtx);
            } else if (simpleCtx instanceof HTMLParser.SimpleSelectorElementContext) {
                ss = visitSimpleSelectorElement((HTMLParser.SimpleSelectorElementContext) simpleCtx);
            } else if (simpleCtx instanceof HTMLParser.SimpleSelectorLogContext) {
                ss = visitSimpleSelectorLog((HTMLParser.SimpleSelectorLogContext) simpleCtx);
            } else if (simpleCtx instanceof HTMLParser.SimpleSelectorAsContext) {
                ss = visitSimpleSelectorAs((HTMLParser.SimpleSelectorAsContext) simpleCtx);
            }
            if (ss != null) {
                selector.addSimpleSelector(ss);
            }
        }
        return selector;
    }

    @Override
    public SimpleSelector visitSimpleSelectorClass(HTMLParser.SimpleSelectorClassContext ctx) {
        SimpleSelector ss = new SimpleSelector();
        ss.setType("class");
        if (ctx.IDENTIFIER() != null) {
            ss.setValue(ctx.IDENTIFIER().getText());
        } else if (ctx.HTML_ELEMENT() != null) {
            ss.setValue(ctx.HTML_ELEMENT().getText());
        } else if (ctx.LOG() != null) {
            ss.setValue(ctx.LOG().getText());
        } else if (ctx.AS() != null) {
            ss.setValue(ctx.AS().getText());
        }
        return ss;
    }

    @Override
    public SimpleSelector visitSimpleSelectorId(HTMLParser.SimpleSelectorIdContext ctx) {
        SimpleSelector ss = new SimpleSelector();
        ss.setType("id");
        if (ctx.IDENTIFIER() != null) {
            ss.setValue(ctx.IDENTIFIER().getText());
        }
        return ss;
    }

    @Override
    public SimpleSelector visitSimpleSelectorIdentifier(HTMLParser.SimpleSelectorIdentifierContext ctx) {
        SimpleSelector ss = new SimpleSelector();
        ss.setType("identifier");
        if (ctx.IDENTIFIER() != null) {
            ss.setValue(ctx.IDENTIFIER().getText());
        }
        return ss;
    }

    @Override
    public SimpleSelector visitSimpleSelectorElement(HTMLParser.SimpleSelectorElementContext ctx) {
        SimpleSelector ss = new SimpleSelector();
        ss.setType("element");
        if (ctx.HTML_ELEMENT() != null) {
            ss.setValue(ctx.HTML_ELEMENT().getText());
        }
        return ss;
    }

    @Override
    public SimpleSelector visitSimpleSelectorLog(HTMLParser.SimpleSelectorLogContext ctx) {
        SimpleSelector ss = new SimpleSelector();
        ss.setType("log");
        if (ctx.LOG() != null) {
            ss.setValue(ctx.LOG().getText());
        }
        return ss;
    }

    @Override
    public SimpleSelector visitSimpleSelectorAs(HTMLParser.SimpleSelectorAsContext ctx) {
        SimpleSelector ss = new SimpleSelector();
        ss.setType("as");
        if (ctx.AS() != null) {
            ss.setValue(ctx.AS().getText());
        }
        return ss;
    }

    @Override
    public ImportModelDeclaration visitImportModelLabel(HTMLParser.ImportModelLabelContext ctx) {
        ImportModelDeclaration importDecl = new ImportModelDeclaration();
        List<String> importedNames = new ArrayList<>();
        for (TerminalNode node : ctx.IDENTIFIER()) {
            importDecl.addImport(node.getText());
            importedNames.add(node.getText());
        }
        for (TerminalNode node : ctx.COMPONENT()) {
            importDecl.addImport(node.getText());
            importedNames.add(node.getText());
        }
        for (TerminalNode node : ctx.INJECTABLE()) {
            importDecl.addImport(node.getText());
            importedNames.add(node.getText());
        }
        if (ctx.STRING_CONTENT() != null) {
            importDecl.setFrom(ctx.STRING_CONTENT().getText());
        }
        int line = ctx.getStart().getLine();
        boolean hasCurly = ctx.getText().contains("{");
        for (String name : importedNames) {
            symbolTable.addImportRow("import", name, line, name, true, hasCurly);
        }
        return importDecl;
    }

    @Override
    public ExportModelDeclaration visitExportModelSimpleLabel(HTMLParser.ExportModelSimpleLabelContext ctx) {
        ExportModelDeclaration exportDecl = new ExportModelDeclaration();
        if (ctx.CLASS() != null) exportDecl.setExportedType("CLASS");
        else if (ctx.FUNCTION() != null) exportDecl.setExportedType("FUNCTION");
        else if (ctx.CONST() != null) exportDecl.setExportedType("CONST");
        else if (ctx.INTERFACE() != null) exportDecl.setExportedType("INTERFACE");
        else if (ctx.ENUM() != null) exportDecl.setExportedType("ENUM");
        if (ctx.IDENTIFIER() != null && !ctx.IDENTIFIER().isEmpty()) {
            exportDecl.setExportedName(ctx.IDENTIFIER(0).getText());
        }
        if (ctx.COLON() != null && ctx.IDENTIFIER().size() > 1) {
            exportDecl.setExportedIdentifierType(ctx.IDENTIFIER(1).getText());
        }
        if (ctx.ASSIGN() != null && ctx.expression() != null) {
            HTMLParser.ExpressionContext exprCtx = ctx.expression();
            if (exprCtx instanceof HTMLParser.ExpressionIdentifierContext) {
                exportDecl.setExpression(visitExpressionIdentifier((HTMLParser.ExpressionIdentifierContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionValueContext) {
                exportDecl.setExpression(visitExpressionValue((HTMLParser.ExpressionValueContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionStringContext) {
                exportDecl.setExpression(visitExpressionString((HTMLParser.ExpressionStringContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionTrueContext) {
                exportDecl.setExpression(visitExpressionTrue((HTMLParser.ExpressionTrueContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionFalseContext) {
                exportDecl.setExpression(visitExpressionFalse((HTMLParser.ExpressionFalseContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionNullContext) {
                exportDecl.setExpression(visitExpressionNull((HTMLParser.ExpressionNullContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionCallFunctionContext) {
                exportDecl.setExpression(visitExpressionCallFunction((HTMLParser.ExpressionCallFunctionContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionVariableDeclarationContext) {
                exportDecl.setExpression(visitExpressionVariableDeclaration((HTMLParser.ExpressionVariableDeclarationContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionArrayLiteralContext) {
                exportDecl.setExpression(visitExpressionArrayLiteral((HTMLParser.ExpressionArrayLiteralContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionTupleLiteralContext) {
                exportDecl.setExpression(visitExpressionTupleLiteral((HTMLParser.ExpressionTupleLiteralContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionEnumValueContext) {
                exportDecl.setExpression(visitExpressionEnumValue((HTMLParser.ExpressionEnumValueContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionTypeAssertionContext) {
                exportDecl.setExpression(visitExpressionTypeAssertion((HTMLParser.ExpressionTypeAssertionContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionThisContext) {
                exportDecl.setExpression(visitExpressionThis((HTMLParser.ExpressionThisContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionObjectLiteralContext) {
                exportDecl.setExpression(visitExpressionObjectLiteral((HTMLParser.ExpressionObjectLiteralContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionDotIdentifierContext) {
                exportDecl.setExpression(visitExpressionDotIdentifier((HTMLParser.ExpressionDotIdentifierContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionBracketContext) {
                exportDecl.setExpression(visitExpressionBracket((HTMLParser.ExpressionBracketContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionOrContext) {
                exportDecl.setExpression(visitExpressionOr((HTMLParser.ExpressionOrContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionConstructorContext) {
                exportDecl.setExpression(visitExpressionConstructor((HTMLParser.ExpressionConstructorContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionConsoleContext) {
                exportDecl.setExpression(visitExpressionConsole((HTMLParser.ExpressionConsoleContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionNotContext) {
                exportDecl.setExpression(visitExpressionNot((HTMLParser.ExpressionNotContext) exprCtx));
            }
        }
        return exportDecl;
    }

    @Override
    public ExportModelDeclaration visitExportModelClassLabel(HTMLParser.ExportModelClassLabelContext ctx) {
        ExportModelDeclaration exportDecl = new ExportModelDeclaration();
        if (ctx.classDeclaration() != null) {
            HTMLParser.ClassDeclarationLabelContext classCtx =
                    (HTMLParser.ClassDeclarationLabelContext) ctx.classDeclaration();
            exportDecl.setClassDeclaration(visitClassDeclarationLabel(classCtx));
        }
        return exportDecl;
    }

    @Override
    public VariableDeclaration visitVariableDeclarationBasic(HTMLParser.VariableDeclarationBasicContext ctx) {
        VariableDeclaration varDecl = new VariableDeclaration();
        if (ctx.LET() != null) varDecl.setModifier("LET");
        else if (ctx.CONST() != null) varDecl.setModifier("CONST");
        else if (ctx.PUBLIC() != null) varDecl.setModifier("PUBLIC");
        else if (ctx.PRIVATE() != null) varDecl.setModifier("PRIVATE");
        else if (ctx.PROTECTED() != null) varDecl.setModifier("PROTECTED");
        if (ctx.IDENTIFIER() != null) varDecl.setName(ctx.IDENTIFIER().getText());
        if (ctx.type() != null) {
            HTMLParser.TypeContext typeCtx = ctx.type();
            if (typeCtx instanceof HTMLParser.NumberTypeLabelContext) {
                varDecl.setType(visitNumberTypeLabel((HTMLParser.NumberTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.NumberArrayTypeLabelContext) {
                varDecl.setType(visitNumberArrayTypeLabel((HTMLParser.NumberArrayTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.StringTypeLabelContext) {
                varDecl.setType(visitStringTypeLabel((HTMLParser.StringTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.BooleanTypeLabelContext) {
                varDecl.setType(visitBooleanTypeLabel((HTMLParser.BooleanTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.ArrayGenericTypeLabelContext) {
                varDecl.setType(visitArrayGenericTypeLabel((HTMLParser.ArrayGenericTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.TupleTypeLabelContext) {
                varDecl.setType(visitTupleTypeLabel((HTMLParser.TupleTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.EnumTypeLabelContext) {
                varDecl.setType(visitEnumTypeLabel((HTMLParser.EnumTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.AnyTypeLabelContext) {
                varDecl.setType(visitAnyTypeLabel((HTMLParser.AnyTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.VoidTypeLabelContext) {
                varDecl.setType(visitVoidTypeLabel((HTMLParser.VoidTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.IdentifierTypeLabelContext) {
                varDecl.setType(visitIdentifierTypeLabel((HTMLParser.IdentifierTypeLabelContext) typeCtx));
            }
        }
        if (ctx.expression() != null) {
            HTMLParser.ExpressionContext exprCtx = ctx.expression();
            if (exprCtx instanceof HTMLParser.ExpressionIdentifierContext) {
                varDecl.setExpression(visitExpressionIdentifier((HTMLParser.ExpressionIdentifierContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionValueContext) {
                varDecl.setExpression(visitExpressionValue((HTMLParser.ExpressionValueContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionStringContext) {
                varDecl.setExpression(visitExpressionString((HTMLParser.ExpressionStringContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionTrueContext) {
                varDecl.setExpression(visitExpressionTrue((HTMLParser.ExpressionTrueContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionFalseContext) {
                varDecl.setExpression(visitExpressionFalse((HTMLParser.ExpressionFalseContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionNullContext) {
                varDecl.setExpression(visitExpressionNull((HTMLParser.ExpressionNullContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionCallFunctionContext) {
                varDecl.setExpression(visitExpressionCallFunction((HTMLParser.ExpressionCallFunctionContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionVariableDeclarationContext) {
                varDecl.setExpression(visitExpressionVariableDeclaration((HTMLParser.ExpressionVariableDeclarationContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionArrayLiteralContext) {
                varDecl.setExpression(visitExpressionArrayLiteral((HTMLParser.ExpressionArrayLiteralContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionTupleLiteralContext) {
                varDecl.setExpression(visitExpressionTupleLiteral((HTMLParser.ExpressionTupleLiteralContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionEnumValueContext) {
                varDecl.setExpression(visitExpressionEnumValue((HTMLParser.ExpressionEnumValueContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionTypeAssertionContext) {
                varDecl.setExpression(visitExpressionTypeAssertion((HTMLParser.ExpressionTypeAssertionContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionThisContext) {
                varDecl.setExpression(visitExpressionThis((HTMLParser.ExpressionThisContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionObjectLiteralContext) {
                varDecl.setExpression(visitExpressionObjectLiteral((HTMLParser.ExpressionObjectLiteralContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionDotIdentifierContext) {
                varDecl.setExpression(visitExpressionDotIdentifier((HTMLParser.ExpressionDotIdentifierContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionBracketContext) {
                varDecl.setExpression(visitExpressionBracket((HTMLParser.ExpressionBracketContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionOrContext) {
                varDecl.setExpression(visitExpressionOr((HTMLParser.ExpressionOrContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionConstructorContext) {
                varDecl.setExpression(visitExpressionConstructor((HTMLParser.ExpressionConstructorContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionConsoleContext) {
                varDecl.setExpression(visitExpressionConsole((HTMLParser.ExpressionConsoleContext) exprCtx));
            } else if (exprCtx instanceof HTMLParser.ExpressionNotContext) {
                varDecl.setExpression(visitExpressionNot((HTMLParser.ExpressionNotContext) exprCtx));
            }
        }


        return varDecl;
    }

    @Override
    public VariableDeclaration visitVariableDeclarationArray(HTMLParser.VariableDeclarationArrayContext ctx) {
        VariableDeclaration varDecl = new VariableDeclaration();
        if (ctx.IDENTIFIER() != null) {
            varDecl.setName(ctx.IDENTIFIER().getText());
        }
        if (ctx.arrayLiteral() != null) {
            HTMLParser.ArrayLiteralContext arrCtx = ctx.arrayLiteral();
            if (arrCtx instanceof HTMLParser.ArrayLiteralValueLabelContext) {
                varDecl.setArrayLiteral(visitArrayLiteralValueLabel((HTMLParser.ArrayLiteralValueLabelContext) arrCtx));
            } else if (arrCtx instanceof HTMLParser.ArrayLiteralStringLabelContext) {
                varDecl.setArrayLiteral(visitArrayLiteralStringLabel((HTMLParser.ArrayLiteralStringLabelContext) arrCtx));
            } else if (arrCtx instanceof HTMLParser.ArrayLiteralComplexLabelContext) {
                varDecl.setArrayLiteral(visitArrayLiteralComplexLabel((HTMLParser.ArrayLiteralComplexLabelContext) arrCtx));
            }
        }
        return varDecl;
    }

    @Override
    public VariableDeclaration visitVariableDeclarationSDoLar(HTMLParser.VariableDeclarationSDoLarContext ctx) {
        VariableDeclaration varDecl = new VariableDeclaration();
        if (ctx.IDENTIFIER(0) != null) {
            varDecl.setName(ctx.IDENTIFIER(0).getText());
        }
        varDecl.setThisReference(true);
        if (ctx.IDENTIFIER(1) != null) {
            varDecl.setThisTargetName(ctx.IDENTIFIER(1).getText());
        }
        return varDecl;
    }

    @Override
    public VariableDeclaration visitVariableDeclarationDecorator(HTMLParser.VariableDeclarationDecoratorContext ctx) {
        VariableDeclaration varDecl = new VariableDeclaration();
        if (ctx.decorator() != null) {
            HTMLParser.DecoratorFullContext decCtx = (HTMLParser.DecoratorFullContext) ctx.decorator();
            varDecl.setDecorator(visitDecoratorFull(decCtx));
        }
        return varDecl;
    }

    @Override
    public Decorator visitDecoratorFull(HTMLParser.DecoratorFullContext ctx) {
        Decorator decorator = new Decorator();
        if (ctx.IDENTIFIER(0) != null) {
            decorator.setDecoratorName(ctx.IDENTIFIER(0).getText());
        }
        if (ctx.IDENTIFIER(1) != null) {
            decorator.setTargetName(ctx.IDENTIFIER(1).getText());
        }
        if (ctx.IDENTIFIER(2) != null) {
            decorator.setClassName(ctx.IDENTIFIER(2).getText());
        }
        if (ctx.type() != null) {
            HTMLParser.TypeContext typeCtx = ctx.type();
            if (typeCtx instanceof HTMLParser.NumberTypeLabelContext) {
                decorator.setType(visitNumberTypeLabel((HTMLParser.NumberTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.NumberArrayTypeLabelContext) {
                decorator.setType(visitNumberArrayTypeLabel((HTMLParser.NumberArrayTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.StringTypeLabelContext) {
                decorator.setType(visitStringTypeLabel((HTMLParser.StringTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.BooleanTypeLabelContext) {
                decorator.setType(visitBooleanTypeLabel((HTMLParser.BooleanTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.ArrayGenericTypeLabelContext) {
                decorator.setType(visitArrayGenericTypeLabel((HTMLParser.ArrayGenericTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.TupleTypeLabelContext) {
                decorator.setType(visitTupleTypeLabel((HTMLParser.TupleTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.EnumTypeLabelContext) {
                decorator.setType(visitEnumTypeLabel((HTMLParser.EnumTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.AnyTypeLabelContext) {
                decorator.setType(visitAnyTypeLabel((HTMLParser.AnyTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.VoidTypeLabelContext) {
                decorator.setType(visitVoidTypeLabel((HTMLParser.VoidTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.IdentifierTypeLabelContext) {
                decorator.setType(visitIdentifierTypeLabel((HTMLParser.IdentifierTypeLabelContext) typeCtx));
            }
        }
        return decorator;
    }

    @Override
    public TypeAssertion visitTypeAssertionLabel(HTMLParser.TypeAssertionLabelContext ctx) {
        TypeAssertion typeAssertion = new TypeAssertion();
        if (ctx.AS() != null) {
            typeAssertion.setAsSyntax(true);
            if (ctx.IDENTIFIER(0) != null) {
                typeAssertion.setIdentifier(ctx.IDENTIFIER(0).getText());
            }
        } else {
            typeAssertion.setAsSyntax(false);
            if (ctx.IDENTIFIER(0) != null) {
                typeAssertion.setIdentifier(ctx.IDENTIFIER(0).getText());
            }
        }
        if (ctx.type() != null) {
            HTMLParser.TypeContext typeCtx = ctx.type();
            if (typeCtx instanceof HTMLParser.NumberTypeLabelContext) {
                typeAssertion.setType(visitNumberTypeLabel((HTMLParser.NumberTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.NumberArrayTypeLabelContext) {
                typeAssertion.setType(visitNumberArrayTypeLabel((HTMLParser.NumberArrayTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.StringTypeLabelContext) {
                typeAssertion.setType(visitStringTypeLabel((HTMLParser.StringTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.BooleanTypeLabelContext) {
                typeAssertion.setType(visitBooleanTypeLabel((HTMLParser.BooleanTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.ArrayGenericTypeLabelContext) {
                typeAssertion.setType(visitArrayGenericTypeLabel((HTMLParser.ArrayGenericTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.TupleTypeLabelContext) {
                typeAssertion.setType(visitTupleTypeLabel((HTMLParser.TupleTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.EnumTypeLabelContext) {
                typeAssertion.setType(visitEnumTypeLabel((HTMLParser.EnumTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.AnyTypeLabelContext) {
                typeAssertion.setType(visitAnyTypeLabel((HTMLParser.AnyTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.VoidTypeLabelContext) {
                typeAssertion.setType(visitVoidTypeLabel((HTMLParser.VoidTypeLabelContext) typeCtx));
            } else if (typeCtx instanceof HTMLParser.IdentifierTypeLabelContext) {
                typeAssertion.setType(visitIdentifierTypeLabel((HTMLParser.IdentifierTypeLabelContext) typeCtx));
            }
        }
        if (!ctx.IDENTIFIER().isEmpty()) {
            typeAssertion.setMember(ctx.IDENTIFIER(ctx.IDENTIFIER().size() - 1).getText());
        }

        return typeAssertion;
    }

    @Override
    public EnumDeclaration visitEnumDeclarationLabel(HTMLParser.EnumDeclarationLabelContext ctx) {
        EnumDeclaration enumDecl = new EnumDeclaration();
        if (ctx.IDENTIFIER() != null) {
            enumDecl.setName(ctx.IDENTIFIER().getText());
        }
        if (ctx.enumeratorList() != null) {
            HTMLParser.EnumeratorListLabelContext listCtx = (HTMLParser.EnumeratorListLabelContext) ctx.enumeratorList();
            enumDecl.setEnumeratorList(visitEnumeratorListLabel(listCtx));
        }
        return enumDecl;
    }

    @Override
    public EnumeratorList visitEnumeratorListLabel(HTMLParser.EnumeratorListLabelContext ctx) {
        EnumeratorList list = new EnumeratorList();
        for (TerminalNode id : ctx.IDENTIFIER()) {
            list.addEnumerator(id.getText());
        }
        return list;
    }

    @Override
    public EnumValue visitEnumValueLabel(HTMLParser.EnumValueLabelContext ctx) {
        EnumValue enumValue = new EnumValue();
        if (ctx.IDENTIFIER(0) != null) {
            enumValue.setEnumName(ctx.IDENTIFIER(0).getText());
        }
        if (ctx.IDENTIFIER(1) != null) {
            enumValue.setValueName(ctx.IDENTIFIER(1).getText());
        }
        return enumValue;
    }

    @Override
    public ClassDeclaration visitClassDeclarationLabel(HTMLParser.ClassDeclarationLabelContext ctx) {
        ClassDeclaration classDecl = new ClassDeclaration();
        if (ctx.IDENTIFIER(0) != null) {
            classDecl.setClassName(ctx.IDENTIFIER(0).getText());
        }
        if (ctx.EXTENDS() != null && ctx.IDENTIFIER().size() > 1) {
            classDecl.setExtendsClassName(ctx.IDENTIFIER(1).getText());
        }
        if (ctx.IMPLEMENTS() != null) {
            int startIndex = ctx.EXTENDS() != null ? 2 : 1;
            for (int i = startIndex; i < ctx.IDENTIFIER().size(); i++) {
                classDecl.addImplement(ctx.IDENTIFIER(i).getText());
            }
        }
        for (HTMLParser.ClassBodyContext bodyCtx : ctx.classBody()) {
            ClassBody body = null;
            if (bodyCtx instanceof HTMLParser.ClassBodyVariableContext) {
                body = visitClassBodyVariable((HTMLParser.ClassBodyVariableContext) bodyCtx);
            } else if (bodyCtx instanceof HTMLParser.ClassBodyFunctionContext) {
                body = visitClassBodyFunction((HTMLParser.ClassBodyFunctionContext) bodyCtx);
            } else if (bodyCtx instanceof HTMLParser.ClassBodyConstructorContext) {
                body = visitClassBodyConstructor((HTMLParser.ClassBodyConstructorContext) bodyCtx);
            }
            if (body != null) {
                classDecl.addClassBody(body);
            }
        }
        return classDecl;
    }

    @Override
    public ClassBody visitClassBodyVariable(HTMLParser.ClassBodyVariableContext ctx) {
        ClassBody classBody = new ClassBody();
        HTMLParser.VariableDeclarationContext varCtx = ctx.variableDeclaration();
        if (varCtx != null) {
            switch (varCtx) {
                case HTMLParser.VariableDeclarationBasicContext variableDeclarationBasicContext ->
                        classBody.setVariableDeclaration(visitVariableDeclarationBasic(variableDeclarationBasicContext));
                case HTMLParser.VariableDeclarationArrayContext variableDeclarationArrayContext ->
                        classBody.setVariableDeclaration(visitVariableDeclarationArray(variableDeclarationArrayContext));
                case HTMLParser.VariableDeclarationSDoLarContext variableDeclarationSDoLarContext ->
                        classBody.setVariableDeclaration(visitVariableDeclarationSDoLar(variableDeclarationSDoLarContext));
                case HTMLParser.VariableDeclarationDecoratorContext variableDeclarationDecoratorContext ->
                        classBody.setVariableDeclaration(visitVariableDeclarationDecorator(variableDeclarationDecoratorContext));
                default -> {
                }
            }
        }
        return classBody;
    }

    @Override
    public ClassBody visitClassBodyFunction(HTMLParser.ClassBodyFunctionContext ctx) {
        ClassBody classBody = new ClassBody();
        HTMLParser.FunctionDeclarationContext funcCtx = ctx.functionDeclaration();
        if (funcCtx != null) {
            switch (funcCtx) {
                case HTMLParser.FunctionDeclarationLabelContext functionDeclarationLabelContext ->
                        classBody.setFunctionDeclaration(visitFunctionDeclarationLabel(functionDeclarationLabelContext));
                case HTMLParser.FunctionDeclarationArrowOrAssignContext functionDeclarationArrowOrAssignContext ->
                        classBody.setFunctionDeclaration(visitFunctionDeclarationArrowOrAssign(functionDeclarationArrowOrAssignContext));
                case HTMLParser.FunctionCallOrBlockContext functionCallOrBlockContext ->
                        classBody.setFunctionDeclaration(visitFunctionCallOrBlock(functionCallOrBlockContext));
                default -> {
                }
            }
        }
        return classBody;
    }

    @Override
    public ClassBody visitClassBodyConstructor(HTMLParser.ClassBodyConstructorContext ctx) {
        ClassBody classBody = new ClassBody();
        HTMLParser.ConstructorDeclarationContext consCtx = ctx.constructorDeclaration();
        if (consCtx instanceof HTMLParser.ConstructorDeclarationLabelContext) {
            classBody.setConstructorDeclaration(visitConstructorDeclarationLabel((HTMLParser.ConstructorDeclarationLabelContext) consCtx));
        }
        return classBody;
    }

    @Override
    public ObjectClass visitObjectClassLabel(HTMLParser.ObjectClassLabelContext ctx) {
        ObjectClass obj = new ObjectClass();
        obj.setVariableName(ctx.IDENTIFIER(0).getText());
        obj.setClassName(ctx.IDENTIFIER(1).getText());
        List<Expression> exprList = new ArrayList<>();
        for (HTMLParser.ExpressionContext exprCtx : ctx.expression()) {
            Expression expr = (Expression) visit(exprCtx);
            exprList.add(expr);
        }
        obj.setExpressions(exprList);
        return obj;
    }

    @Override
    public Object visitInterfaceDeclarationLabel(HTMLParser.InterfaceDeclarationLabelContext ctx) {
        InterfaceDeclaration interfaceDecl = new InterfaceDeclaration();
        interfaceDecl.setIdentifier(ctx.IDENTIFIER().getText());
        if (ctx.block() != null) {
            Block block = (Block) visit(ctx.block());
            interfaceDecl.setBlock(block);
        }
        return interfaceDecl;
    }

    @Override
    public Object visitObjectInterfaceLabel(HTMLParser.ObjectInterfaceLabelContext ctx) {
        ObjectInterface objInterface = new ObjectInterface();
        objInterface.setName(ctx.IDENTIFIER(0).getText());
        objInterface.setTypeName(ctx.IDENTIFIER(1).getText());
        if (ctx.objectInterfaceBody() != null) {
            ObjectInterfaceBody body = (ObjectInterfaceBody) visit(ctx.objectInterfaceBody());
            objInterface.setObjectInterfaceBody(body);
        }
        return objInterface;
    }

    @Override
    public Object visitObjectInterfaceBodyLabel(HTMLParser.ObjectInterfaceBodyLabelContext ctx) {
        ObjectInterfaceBody body = new ObjectInterfaceBody();
        String key = ctx.IDENTIFIER(0).getText();
        String value = null;
        if (ctx.VALUE().size() > 0) {
            value = ctx.VALUE(0).getText();
        } else if (ctx.TRUE().size() > 0) {
            value = "true";
        } else if (ctx.FALSE().size() > 0) {
            value = "false";
        }
        body.addProperty(new ObjectInterfaceBody.Property(key, value));
        int valueIndex = 1;
        for (int i = 1; i < ctx.IDENTIFIER().size(); i++) {
            String k = ctx.IDENTIFIER(i).getText();
            String v = null;
            if (ctx.VALUE().size() > valueIndex) {
                v = ctx.VALUE(valueIndex).getText();
                valueIndex++;
            } else if (ctx.TRUE().size() >= valueIndex) {
                v = "true";
                valueIndex++;
            } else if (ctx.FALSE().size() >= valueIndex) {
                v = "false";
                valueIndex++;
            }
            body.addProperty(new ObjectInterfaceBody.Property(k, v));
        }
        return body;
    }

    @Override
    public FunctionDeclaration visitFunctionDeclarationLabel(HTMLParser.FunctionDeclarationLabelContext ctx) {
        FunctionDeclaration func = new FunctionDeclaration();
        func.setName(ctx.IDENTIFIER().getText());
        int line = ctx.getStart().getLine();
        symbolTable.addFunctionRow("normal-function", func.getName(), line);
        if (ctx.parameterList() != null) {
            func.setParameterList((ParameterList) visit(ctx.parameterList()));
        }
        if (ctx.type() != null) {
            func.setType((Type) visit(ctx.type()));
        }
        if (ctx.block() != null) {
            func.setBlock((Block) visit(ctx.block()));
        }
        func.setArrowFunction(false);
        func.setAssignment(false);
        return func;
    }

    @Override
    public FunctionDeclaration visitFunctionDeclarationArrowOrAssign(HTMLParser.FunctionDeclarationArrowOrAssignContext ctx) {
        FunctionDeclaration func = new FunctionDeclaration();
        func.setName(ctx.IDENTIFIER(0).getText());
        int line = ctx.getStart().getLine();
        if (ctx.ARROW() != null) {
            symbolTable.addFunctionRow("arrow-function", func.getName(), line);
        } else if (ctx.ASSIGN() != null) {
            symbolTable.addFunctionRow("assigned-function", func.getName(), line);
        } else {
            symbolTable.addFunctionRow("function", func.getName(), line);
        }
        if (ctx.DOT() != null && ctx.IDENTIFIER().size() > 1) func.setObjectName(ctx.IDENTIFIER(1).getText());
        func.setAssignment(ctx.ASSIGN() != null);
        func.setArrowFunction(ctx.ARROW() != null || ctx.FUNCTION() != null);
        if (ctx.parameterList() != null) func.setParameterList((ParameterList) visit(ctx.parameterList()));
        if (ctx.type() != null) func.setType((Type) visit(ctx.type()));
        if (ctx.expression() != null) func.setExpression((Expression) visit(ctx.expression()));
        if (ctx.block() != null) func.setBlock((Block) visit(ctx.block()));
        return func;
    }

    @Override
    public FunctionDeclaration visitFunctionCallOrBlock(HTMLParser.FunctionCallOrBlockContext ctx) {
        FunctionDeclaration func = new FunctionDeclaration();
        func.setName(ctx.IDENTIFIER().getText());
        int line = ctx.getStart().getLine();
        symbolTable.addFunctionRow("function-call", func.getName(), line);

        if (ctx.DOT() != null && ctx.expression() != null) {
            func.setObjectName(ctx.expression().getText());
        }
        if (ctx.parameterList() != null) {
            func.setParameterList((ParameterList) visit(ctx.parameterList()));
        }
        if (ctx.block() != null) {
            func.setBlock((Block) visit(ctx.block()));
        } else if (ctx.expression() != null) {
            func.setExpression((Expression) visit(ctx.expression()));
        }
        func.setArrowFunction(false);
        func.setAssignment(false);
        return func;
    }

    @Override
    public Object visitParameterListExpression(HTMLParser.ParameterListExpressionContext ctx) {
        ParameterList paramList = new ParameterList();
        for (HTMLParser.ExpressionContext exprCtx : ctx.expression()) {
            Expression exprNode = (Expression) visit(exprCtx);
            paramList.addParameter(exprNode);
        }
        return paramList;
    }

    @Override
    public CallFunctios visitCallFunctionLabel(HTMLParser.CallFunctionLabelContext ctx) {
        CallFunctios call = new CallFunctios();
        String functionName = ctx.IDENTIFIER(0).getText();
        if (ctx.DOT() != null && ctx.IDENTIFIER().size() > 1) {
            functionName = ctx.IDENTIFIER(0).getText() + "." + ctx.IDENTIFIER(1).getText();
        }
        call.setFunctionName(functionName);
        if (ctx.expression() != null) {
            for (HTMLParser.ExpressionContext exprCtx : ctx.expression()) {
                Expression exprNode = (Expression) visit(exprCtx);
                call.addArgument(exprNode);
            }
        }
        int line = ctx.getStart().getLine();
        symbolTable.addFunctionRow("function-call", functionName, line);
        System.out.printf("📞 Template function call: %s at line %d%n", functionName, line);
        return call;
    }

    @Override
    public CallFunctios visitCallFunctionBacktick(HTMLParser.CallFunctionBacktickContext ctx) {
        CallFunctios call = new CallFunctios();
        String functionName = ctx.IDENTIFIER().getText();
        call.setFunctionName(functionName);
        if (ctx.expression() != null) {
            for (HTMLParser.ExpressionContext exprCtx : ctx.expression()) {
                Expression exprNode = (Expression) visit(exprCtx);
                call.addArgument(exprNode);
            }
        }
        int line = ctx.getStart().getLine();
        symbolTable.addFunctionRow("function-call", functionName, line);
        System.out.printf("📞 Template function call: %s at line %d%n", functionName, line);
        return call;
    }

    @Override
    public ConstructorDeclaration visitConstructorDeclarationLabel(HTMLParser.ConstructorDeclarationLabelContext ctx) {
        ConstructorDeclaration constructor = new ConstructorDeclaration();
        if (ctx.parameterList() != null) {
            ParameterList params = (ParameterList) visit(ctx.parameterList());
            constructor.setParameterList(params);
        }
        if (ctx.block() != null) {
            Block blk = (Block) visit(ctx.block());
            constructor.setBlock(blk);
        }
        return constructor;
    }

    @Override
    public ConsolDeclaration visitConsolDeclarationLabel(HTMLParser.ConsolDeclarationLabelContext ctx) {
        ConsolDeclaration consol = new ConsolDeclaration();
        if (ctx.LOG() != null) {
            consol.setMethodName("LOG");
        } else if (ctx.expression() != null && !ctx.expression().isEmpty()) {
            Expression methodExpr = (Expression) visit(ctx.expression(0));
            consol.setMethodName(methodExpr.toString());
        }
        for (int i = 1; i < ctx.expression().size(); i++) {
            Expression argExpr = (Expression) visit(ctx.expression(i));
            consol.addArgument(argExpr);
        }
        return consol;
    }

    @Override
    public ReturnStatement visitReturnStatementLabel(HTMLParser.ReturnStatementLabelContext ctx) {
        ReturnStatement returnStmt = new ReturnStatement();
        if (ctx.expression() != null) {
            Expression expr = (Expression) visit(ctx.expression());
            returnStmt.setExpression(expr);
        }
        return returnStmt;
    }

    @Override
    public ThrowStatement visitThrowStatementLabel(HTMLParser.ThrowStatementLabelContext ctx) {
        ThrowStatement throwStmt = new ThrowStatement();
        if (ctx.IDENTIFIER() != null) {
            throwStmt.setExceptionName(ctx.IDENTIFIER().getText());
        }
        if (ctx.STRING_CONTENT() != null) {
            throwStmt.setMessage(ctx.STRING_CONTENT().getText());
        }
        return throwStmt;
    }

    @Override
    public ExpressionStatement visitExpressionStatementLabel(HTMLParser.ExpressionStatementLabelContext ctx) {
        ExpressionStatement exprStmt = new ExpressionStatement();
        if (ctx.expression() != null) {
            Expression exprNode = (Expression) visit(ctx.expression());
            exprStmt.setExpression(exprNode);
        }
        return exprStmt;
    }

    @Override
    public ValueExpression visitExpressionValue(HTMLParser.ExpressionValueContext ctx) {
        return new ValueExpression(ctx.VALUE().getText());
    }

    @Override
    public EnumValueExpression visitExpressionEnumValue(HTMLParser.ExpressionEnumValueContext ctx) {
        HTMLParser.EnumValueLabelContext enumCtx = ctx.getRuleContext(HTMLParser.EnumValueLabelContext.class, 0);
        if (enumCtx != null) {
            EnumValue enumValueNode = (EnumValue) visit(enumCtx);
            return new EnumValueExpression(enumValueNode);
        }
        return null;
    }

    @Override
    public ConsoleExpression visitExpressionConsole(HTMLParser.ExpressionConsoleContext ctx) {
        HTMLParser.ConsolDeclarationLabelContext consolCtx = ctx.getRuleContext(HTMLParser.ConsolDeclarationLabelContext.class, 0);
        if (consolCtx != null) {
            ConsolDeclaration consolNode = (ConsolDeclaration) visit(consolCtx);
            return new ConsoleExpression(consolNode);
        }
        return null;
    }

    @Override
    public TupleLiteralExpression visitExpressionTupleLiteral(HTMLParser.ExpressionTupleLiteralContext ctx) {
        HTMLParser.TupleLiteralLabelContext tupleCtx = ctx.getRuleContext(HTMLParser.TupleLiteralLabelContext.class, 0);
        if (tupleCtx != null) {
            TupleLiteral tupleNode = (TupleLiteral) visit(tupleCtx);
            return new TupleLiteralExpression(tupleNode);
        }
        return null;
    }

    @Override
    public VariableDeclarationExpression visitExpressionVariableDeclaration(HTMLParser.ExpressionVariableDeclarationContext ctx) {
        VariableDeclaration variableDecl = null;
        if (ctx.variableDeclaration() != null) {
            HTMLParser.VariableDeclarationContext varCtx = ctx.variableDeclaration();
            if (varCtx instanceof HTMLParser.VariableDeclarationBasicContext) {
                variableDecl = visitVariableDeclarationBasic((HTMLParser.VariableDeclarationBasicContext) varCtx);
            } else if (varCtx instanceof HTMLParser.VariableDeclarationArrayContext) {
                variableDecl = visitVariableDeclarationArray((HTMLParser.VariableDeclarationArrayContext) varCtx);
            } else if (varCtx instanceof HTMLParser.VariableDeclarationSDoLarContext) {
                variableDecl = visitVariableDeclarationSDoLar((HTMLParser.VariableDeclarationSDoLarContext) varCtx);
            } else if (varCtx instanceof HTMLParser.VariableDeclarationDecoratorContext) {
                variableDecl = visitVariableDeclarationDecorator((HTMLParser.VariableDeclarationDecoratorContext) varCtx);
            }
        }
        if (variableDecl != null) {
            return new VariableDeclarationExpression(variableDecl);
        }
        return null;
    }

    @Override
    public CallFunctionExpression visitExpressionCallFunction(HTMLParser.ExpressionCallFunctionContext ctx) {
        CallFunctios callNode = null;
        if (ctx.callFunctios() != null) {
            HTMLParser.CallFunctiosContext callCtx = ctx.callFunctios();
            if (callCtx instanceof HTMLParser.CallFunctionLabelContext) {
                callNode = visitCallFunctionLabel((HTMLParser.CallFunctionLabelContext) callCtx);
            } else if (callCtx instanceof HTMLParser.CallFunctionBacktickContext) {
                callNode = visitCallFunctionBacktick((HTMLParser.CallFunctionBacktickContext) callCtx);
            }
        }
        if (callNode != null) {
            return new CallFunctionExpression(callNode);
        }
        return null;
    }

    @Override
    public TypeAssertionExpression visitExpressionTypeAssertion(HTMLParser.ExpressionTypeAssertionContext ctx) {
        TypeAssertion typeAssertionNode = null;
        HTMLParser.TypeAssertionLabelContext typeCtx = ctx.getRuleContext(HTMLParser.TypeAssertionLabelContext.class, 0);
        if (typeCtx != null) {
            typeAssertionNode = visitTypeAssertionLabel(typeCtx);
        }
        if (typeAssertionNode != null) {
            return new TypeAssertionExpression(typeAssertionNode);
        }
        return null;
    }

    @Override
    public BracketExpression visitExpressionBracket(HTMLParser.ExpressionBracketContext ctx) {
        Expression objectExpr = null;
        Expression indexExpr = null;
        if (!ctx.expression().isEmpty()) {
            objectExpr = (Expression) visit(ctx.expression(0));
        }
        if (ctx.expression().size() > 1) {
            indexExpr = (Expression) visit(ctx.expression(1));
        }
        if (objectExpr != null && indexExpr != null) {
            return new BracketExpression(objectExpr, indexExpr);
        }
        return null;
    }

    @Override
    public ConstructorExpression visitExpressionConstructor(HTMLParser.ExpressionConstructorContext ctx) {
        ConstructorDeclaration constructorDecl = null;
        if (!ctx.children.isEmpty()) {
            HTMLParser.ConstructorDeclarationContext consCtx = (HTMLParser.ConstructorDeclarationContext) ctx.getChild(0);
            if (consCtx instanceof HTMLParser.ConstructorDeclarationLabelContext) {
                constructorDecl = visitConstructorDeclarationLabel((HTMLParser.ConstructorDeclarationLabelContext) consCtx);
            }
        }
        if (constructorDecl != null) {
            return new ConstructorExpression(constructorDecl);
        }
        return null;
    }

    @Override
    public TrueExpression visitExpressionTrue(HTMLParser.ExpressionTrueContext ctx) {
        return new TrueExpression();
    }

    @Override
    public IdentifierExpression visitExpressionIdentifier(HTMLParser.ExpressionIdentifierContext ctx) {
        return new IdentifierExpression(ctx.IDENTIFIER().getText());
    }

    @Override
    public NotExpression visitExpressionNot(HTMLParser.ExpressionNotContext ctx) {
        Expression innerExpr = (Expression) visit(ctx.expression());
        return new NotExpression(innerExpr);
    }

    @Override
    public FalseExpression visitExpressionFalse(HTMLParser.ExpressionFalseContext ctx) {
        return new FalseExpression();
    }

    @Override
    public ArrayLiteralExpression visitExpressionArrayLiteral(HTMLParser.ExpressionArrayLiteralContext ctx) {
        ArrayLiteral arrayNode = null;
        for (int i = 0; i < ctx.getChildCount(); i++) {
            var child = ctx.getChild(i);
            if (child instanceof HTMLParser.ArrayLiteralValueLabelContext) {
                arrayNode = visitArrayLiteralValueLabel((HTMLParser.ArrayLiteralValueLabelContext) child);
                break;
            } else if (child instanceof HTMLParser.ArrayLiteralStringLabelContext) {
                arrayNode = visitArrayLiteralStringLabel((HTMLParser.ArrayLiteralStringLabelContext) child);
                break;
            } else if (child instanceof HTMLParser.ArrayLiteralComplexLabelContext) {
                arrayNode = visitArrayLiteralComplexLabel((HTMLParser.ArrayLiteralComplexLabelContext) child);
                break;
            }
        }
        if (arrayNode != null) {
            return new ArrayLiteralExpression(arrayNode);
        }
        return null;
    }

    @Override
    public StringExpression visitExpressionString(HTMLParser.ExpressionStringContext ctx) {
        if (ctx.STRING_CONTENT() != null) {
            return new StringExpression(ctx.STRING_CONTENT().getText());
        }
        return null;
    }

    @Override
    public NullExpression visitExpressionNull(HTMLParser.ExpressionNullContext ctx) {
        return new NullExpression();
    }

    @Override
    public OrExpression visitExpressionOr(HTMLParser.ExpressionOrContext ctx) {
        Expression leftExpr = (Expression) visit(ctx.expression(0));
        Expression rightExpr = (Expression) visit(ctx.expression(1));
        return new OrExpression(leftExpr, rightExpr);
    }

    @Override
    public DotIdentifierExpression visitExpressionDotIdentifier(HTMLParser.ExpressionDotIdentifierContext ctx) {
        Expression objectExpr = (Expression) visit(ctx.expression());
        String propertyName = ctx.IDENTIFIER().getText();
        return new DotIdentifierExpression(objectExpr, propertyName);
    }

    @Override
    public ObjectLiteralExpression visitExpressionObjectLiteral(HTMLParser.ExpressionObjectLiteralContext ctx) {
        ObjectLiteral objLiteral = null;
        if (ctx.getChildCount() > 0) {
            for (int i = 0; i < ctx.getChildCount(); i++) {
                if (ctx.getChild(i) instanceof HTMLParser.ObjectLiteralLabelContext) {
                    objLiteral = visitObjectLiteralLabel((HTMLParser.ObjectLiteralLabelContext) ctx.getChild(i));
                    break;
                }
            }
        }
        if (objLiteral != null) {
            return new ObjectLiteralExpression(objLiteral);
        }

        return null;
    }

    @Override
    public ThisExpression visitExpressionThis(HTMLParser.ExpressionThisContext ctx) {
        HTMLParser.ThisStatementLabelContext thisCtx = ctx.getRuleContext(HTMLParser.ThisStatementLabelContext.class, 0);
        if (thisCtx != null) {
            ThisStatement thisStmt = visitThisStatementLabel(thisCtx);
            return new ThisExpression(thisStmt);
        }
        return null;
    }

    @Override
    public Block visitBlockLabel(HTMLParser.BlockLabelContext ctx) {
        Block block = new Block();
        for (HTMLParser.StatementContext stmtCtx : ctx.statement()) {
            Statement stmtNode = (Statement) visit(stmtCtx);
            if (stmtNode != null) {
                block.getStatementArrayList().add(stmtNode);
            }
        }
        return block;
    }

    @Override
    public ThisStatement visitThisStatementLabel(HTMLParser.ThisStatementLabelContext ctx) {
        ThisStatement thisStmt = new ThisStatement();
        for (HTMLParser.ExpressionContext exprCtx : ctx.expression()) {
            Expression exprNode = (Expression) visit(exprCtx);
            thisStmt.addAccessedExpression(exprNode);
        }
        if (ctx.ASSIGN() != null && ctx.expression().size() > 0) {
            Expression assignedExpr = (Expression) visit(ctx.expression(ctx.expression().size() - 1));
            thisStmt.setAssignedExpression(assignedExpr);
        }
        return thisStmt;
    }

    @Override
    public EmitStatement visitEmitStatementLabel(HTMLParser.EmitStatementLabelContext ctx) {
        EmitStatement emitStmt = new EmitStatement();
        if (ctx.IDENTIFIER() != null) {
            emitStmt.setIdentifier(ctx.IDENTIFIER().getText());
        }
        if (ctx.objectLiteral() != null) {
            ObjectLiteral objLit = (ObjectLiteral) visit(ctx.objectLiteral());
            emitStmt.setObjectLiteral(objLit);
        }
        return emitStmt;
    }

    @Override
    public ObjectLiteral visitObjectLiteralLabel(HTMLParser.ObjectLiteralLabelContext ctx) {
        ObjectLiteral objLit = new ObjectLiteral();
        for (HTMLParser.ObjectPropertyContext propCtx : ctx.objectProperty()) {
            ObjectProperty prop = visitObjectPropertyLabel((HTMLParser.ObjectPropertyLabelContext) propCtx);
            objLit.getObjectProperties().add(prop);
        }
        return objLit;
    }

    @Override
    public ObjectProperty visitObjectPropertyLabel(HTMLParser.ObjectPropertyLabelContext ctx) {
        ObjectProperty prop = new ObjectProperty();
        prop.setKey(ctx.IDENTIFIER(0).getText());
        if (ctx.STRING_CONTENT() != null) {
            prop.setValue(ctx.STRING_CONTENT().getText());
            return prop;
        }
        if (ctx.VALUE() != null) {
            prop.setValue(ctx.VALUE().getText());
            return prop;
        }
        if (ctx.IDENTIFIER().size() > 1) {
            prop.setValue(ctx.IDENTIFIER(1).getText());
            return prop;
        }
        for (ParseTree child : ctx.children) {
            if (child instanceof HTMLParser.ThisStatementLabelContext) {
                ThisStatement thisStmt = visitThisStatementLabel((HTMLParser.ThisStatementLabelContext) child);
                prop.setThisStatement(thisStmt);
            } else if (child instanceof HTMLParser.ArrayLiteralContext) {
                ArrayLiteral arrayLit = (ArrayLiteral) visit(child);
                prop.setArrayLiteral(arrayLit);
            }
        }
        return prop;
    }

    @Override
    public ArrayLiteral visitArrayLiteralValueLabel(HTMLParser.ArrayLiteralValueLabelContext ctx) {
        ArrayLiteral arrayLit = new ArrayLiteral();
        for (TerminalNode val : ctx.VALUE()) {
            ValueNode valueNode = new ValueNode(val.getText());
            arrayLit.addElement(valueNode);
        }
        return arrayLit;
    }

    @Override
    public ArrayLiteral visitArrayLiteralStringLabel(HTMLParser.ArrayLiteralStringLabelContext ctx) {
        ArrayLiteral arrayLit = new ArrayLiteral();
        for (TerminalNode str : ctx.STRING_CONTENT()) {
            StringNode strNode = new StringNode(str.getText());
            arrayLit.addElement(strNode);
        }
        return arrayLit;
    }

    @Override
    public ArrayLiteral visitArrayLiteralComplexLabel(HTMLParser.ArrayLiteralComplexLabelContext ctx) {
        ArrayLiteral arrayLit = new ArrayLiteral();
        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);
            if (child instanceof HTMLParser.ObjectLiteralLabelContext) {
                ObjectLiteral objNode = visitObjectLiteralLabel((HTMLParser.ObjectLiteralLabelContext) child);
                arrayLit.addElement(objNode);
            }
            else if (child instanceof HTMLParser.SpreadElementLabelContext) {
                SpreadElement spreadNode = visitSpreadElementLabel((HTMLParser.SpreadElementLabelContext) child);
                arrayLit.addElement(spreadNode);
            }
            else if (child instanceof HTMLParser.ExpressionContext) {
                ASTNode exprNode = (ASTNode) visit(child);
                arrayLit.addElement(exprNode);
            }
        }
        return arrayLit;
    }

    @Override
    public TupleLiteral visitTupleLiteralLabel(HTMLParser.TupleLiteralLabelContext ctx) {
        TupleLiteral tuple = new TupleLiteral();
        for (TerminalNode valNode : ctx.VALUE()) {
            tuple.addValue(valNode.getText());
        }
        return tuple;
    }

    @Override
    public NgDirective visitNgForDirectiveLabel(HTMLParser.NgForDirectiveLabelContext ctx) {
        NgDirective directive = new NgDirective();
        directive.setDirectiveName(ctx.NG_FOR().getText());
        if (ctx.STRING_CONTENT() != null) {
            directive.setDirectiveValue(ctx.STRING_CONTENT().getText());
        }
        return directive;
    }

    @Override
    public NgDirective visitNgIfDirectiveLabel(HTMLParser.NgIfDirectiveLabelContext ctx) {
        NgDirective directive = new NgDirective();
        directive.setDirectiveName(ctx.NG_IF().getText());
        if (ctx.STRING_CONTENT() != null) {
            directive.setDirectiveValue(ctx.STRING_CONTENT().getText());
        }
        return directive;
    }

    @Override
    public Type visitNumberTypeLabel(HTMLParser.NumberTypeLabelContext ctx) {
        Type type = new Type();
        type.setName("NUMBER");
        return type;
    }

    @Override
    public Type visitNumberArrayTypeLabel(HTMLParser.NumberArrayTypeLabelContext ctx) {
        Type type = new Type();
        type.setName("NUMBER[]");
        return type;
    }

    @Override
    public Type visitStringTypeLabel(HTMLParser.StringTypeLabelContext ctx) {
        Type type = new Type();
        type.setName("STRING");
        return type;
    }

    @Override
    public Type visitBooleanTypeLabel(HTMLParser.BooleanTypeLabelContext ctx) {
        Type type = new Type();
        type.setName("BOOLEAN");
        return type;
    }

    @Override
    public Type visitArrayGenericTypeLabel(HTMLParser.ArrayGenericTypeLabelContext ctx) {
        Type type = new Type();
        type.setName("ARRAY");
        if (ctx.type() != null) {
            Type inner = (Type) visit(ctx.type());
            type.setInnerType(inner);
        }
        return type;
    }

    @Override
    public Type visitTupleTypeLabel(HTMLParser.TupleTypeLabelContext ctx) {
        Type type = new Type();
        type.setName("TUPLE");
        if (ctx.type() != null && !ctx.type().isEmpty()) {
            List<Type> types = new ArrayList<>();
            for (HTMLParser.TypeContext tCtx : ctx.type()) {
                Type innerType = (Type) visit(tCtx);
                types.add(innerType);
            }
            type.setTupleTypes(types);
        }
        return type;
    }

    @Override
    public Type visitEnumTypeLabel(HTMLParser.EnumTypeLabelContext ctx) {
        Type type = new Type();
        type.setName("ENUM");
        return type;
    }

    @Override
    public Type visitAnyTypeLabel(HTMLParser.AnyTypeLabelContext ctx) {
        Type type = new Type();
        type.setName("ANY");
        return type;
    }

    @Override
    public Type visitVoidTypeLabel(HTMLParser.VoidTypeLabelContext ctx) {
        Type type = new Type();
        type.setName("VOID");
        return type;
    }

    @Override
    public Type visitIdentifierTypeLabel(HTMLParser.IdentifierTypeLabelContext ctx) {
        Type type = new Type();
        type.setName(ctx.IDENTIFIER().getText());
        return type;
    }

    @Override
    public Assignment visitAssignmentExpressionLabel(HTMLParser.AssignmentExpressionLabelContext ctx) {
        Assignment assignment = new Assignment();
        for (TerminalNode id : ctx.IDENTIFIER()) {
            assignment.addTarget(id.getText());
        }
        if (ctx.expression() != null) {
            Expression exprNode = (Expression) visit(ctx.expression());
            assignment.setExpression(exprNode);
        }
        return assignment;
    }

    @Override
    public Assignment visitAssignmentAnyTypeLabel(HTMLParser.AssignmentAnyTypeLabelContext ctx) {
        Assignment assignment = new Assignment();
        for (TerminalNode id : ctx.IDENTIFIER()) {
            assignment.addTarget(id.getText());
        }
        if (ctx.any_type() != null && !ctx.any_type().isEmpty()) {
            List<Any_type> anyList = new ArrayList<>();
            for (HTMLParser.Any_typeContext anyCtx : ctx.any_type()) {
                Any_type anyNode = (Any_type) visit(anyCtx);
                anyList.add(anyNode);
            }
            assignment.setAnyTypes(anyList);
        }
        return assignment;
    }


    @Override
    public Any_type visitAnyValueLabel(HTMLParser.AnyValueLabelContext ctx) {
        Any_type any = new Any_type();
        any.setRawValue(ctx.VALUE().getText());
        return any;
    }

    @Override
    public Any_type visitAnyColorCodeLabel(HTMLParser.AnyColorCodeLabelContext ctx) {
        Any_type any = new Any_type();
        any.setRawValue(ctx.COLOR_CODE().getText());
        return any;
    }

    @Override
    public Any_type visitAnyIdentifierLabel(HTMLParser.AnyIdentifierLabelContext ctx) {
        Any_type any = new Any_type();
        any.setRawValue(ctx.IDENTIFIER().getText());
        return any;
    }

    @Override
    public Any_type visitAnyNumberLabel(HTMLParser.AnyNumberLabelContext ctx) {
        Any_type any = new Any_type();
        any.setRawValue(ctx.NUMBER().getText());
        return any;
    }

    @Override
    public Any_type visitAnyStringLabel(HTMLParser.AnyStringLabelContext ctx) {
        Any_type any = new Any_type();
        any.setRawValue(ctx.STRING().getText());
        return any;
    }

    @Override
    public Any_type visitAnyAnyLabel(HTMLParser.AnyAnyLabelContext ctx) {
        Any_type any = new Any_type();
        any.setRawValue(ctx.ANY().getText());
        return any;
    }

    @Override
    public Any_type visitAnyArrayProductLabel(HTMLParser.AnyArrayProductLabelContext ctx) {
        Any_type any = new Any_type();
        for (HTMLParser.ProductContext pCtx : ctx.product()) {
            Product productNode = visitProductObjectLabel((HTMLParser.ProductObjectLabelContext) pCtx);
            any.getProductArrayList().add(productNode);
        }
        return any;
    }

    @Override
    public Product visitProductObjectLabel(HTMLParser.ProductObjectLabelContext ctx) {
        Product product = new Product();
        if (ctx.IDENTIFIER().size() >= 1 && ctx.NUMBER().size() >= 1) {
            product.setKey1(ctx.IDENTIFIER(0).getText());
            product.setNumberValue(ctx.NUMBER(0).getText());
        }
        if (ctx.IDENTIFIER().size() >= 2 && ctx.STRING().size() >= 1) {
            product.setKey2(ctx.IDENTIFIER(1).getText());
            product.setStringValue1(ctx.STRING(0).getText());
        }
        if (ctx.IDENTIFIER().size() >= 3 && ctx.STRING().size() >= 2) {
            product.setKey3(ctx.IDENTIFIER(2).getText());
            product.setStringValue2(ctx.STRING(1).getText());
        }
        return product;
    }

    @Override
    public ObjectCreation visitObjectCreationLabel(HTMLParser.ObjectCreationLabelContext ctx) {
        ObjectCreation objCreation = new ObjectCreation();
        if (ctx.IDENTIFIER().size() >= 2) {
            objCreation.setVariableName(ctx.IDENTIFIER(0).getText());
            objCreation.setClassName(ctx.IDENTIFIER(1).getText());
        }
        if (ctx.expression() != null && !ctx.expression().isEmpty()) {
            for (HTMLParser.ExpressionContext exprCtx : ctx.expression()) {
                Expression exprNode = (Expression) visit(exprCtx);
                objCreation.addArgument(exprNode);
            }
        }
        return objCreation;
    }

    @Override
    public SpreadElement visitSpreadElementLabel(HTMLParser.SpreadElementLabelContext ctx) {
        SpreadElement spread = new SpreadElement();
        if (ctx.IDENTIFIER() != null) {
            spread.setIdentifier(ctx.IDENTIFIER().getText());
        }
        return spread;
    }

    @Override
    public IfStatement visitIfStatementLabel(HTMLParser.IfStatementLabelContext ctx) {
        IfStatement ifStmt = new IfStatement();
        if (ctx.expression() != null) {
            for (HTMLParser.ExpressionContext exprCtx : ctx.expression()) {
                Expression exprNode = (Expression) visit(exprCtx);
                ifStmt.addCondition(exprNode);
            }
        }
        if (ctx.LBRACE() != null && ctx.statement() != null) {
            for (HTMLParser.StatementContext stmtCtx : ctx.statement()) {
                Statement stmtNode = (Statement) visit(stmtCtx);
                ifStmt.addIfStatement(stmtNode);
            }
        }
        if (ctx.ELSE() != null) {
            for (HTMLParser.StatementContext stmtCtx : ctx.statement()) {
                Statement stmtNode = (Statement) visit(stmtCtx);
                ifStmt.addElseStatement(stmtNode);
            }
        }
        return ifStmt;
    }

}
