import GENERATE.CodeGenerator;
import antlr.HTMLLexer;
import antlr.HTMLParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;
import static org.antlr.v4.runtime.CharStreams.fromFileName;

public class Main {
    public static void main(String[] args) throws IOException {
        String[] sources = {
                "tests/add-product.component",
                "tests/app.routes",
                "tests/home.component.component",
                "tests/main"
        };
        for (String source : sources) {
            CharStream charStream = fromFileName(source);
            HTMLLexer htmlLexer = new HTMLLexer(charStream);
            CommonTokenStream tokens = new CommonTokenStream(htmlLexer);
            HTMLParser parser = new HTMLParser(tokens);
//        VisitorCompiler visitorCompiler = new VisitorCompiler();
//        Program program = (Program) visitorCompiler.visit(parser.program());
            ParseTree parseTree = parser.program();
            String outFile = "angular/" + getFileName(source) + ".ts";
            CodeGenerator codeGenerator = new CodeGenerator(outFile);
            codeGenerator.visit(parseTree);
            codeGenerator.closeWriters();
            System.out.println("✔ Generated: " + outFile);
            //           System.out.println("\n====================== AST Tree ======================\n");
            //        program.print("");
            //           System.out.println("======================================================\n"
        }
        System.out.println("\n====================== Done ======================\n");
    }

    private static String getFileName(String path) {
        int lastSlash = path.lastIndexOf('/');
        if (lastSlash >= 0) {
            return path.substring(lastSlash + 1);
        }
        return path;
    }
}
