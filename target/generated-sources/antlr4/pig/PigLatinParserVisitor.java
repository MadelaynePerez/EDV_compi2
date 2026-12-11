// Generated from pig/PigLatinParser.g4 by ANTLR 4.13.2
package pig;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link PigLatinParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface PigLatinParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(PigLatinParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#importacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportacion(PigLatinParser.ImportacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#rutaModulo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRutaModulo(PigLatinParser.RutaModuloContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#seccionVariables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeccionVariables(PigLatinParser.SeccionVariablesContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#seccionPrincipal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeccionPrincipal(PigLatinParser.SeccionPrincipalContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#declaracion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracion(PigLatinParser.DeclaracionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#declaracionVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionVariable(PigLatinParser.DeclaracionVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#valorInicial}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValorInicial(PigLatinParser.ValorInicialContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#declaracionArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionArreglo(PigLatinParser.DeclaracionArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#listaLlaves}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaLlaves(PigLatinParser.ListaLlavesContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#elementoLlave}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementoLlave(PigLatinParser.ElementoLlaveContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#tipo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipo(PigLatinParser.TipoContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#crearObjeto}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCrearObjeto(PigLatinParser.CrearObjetoContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentencia(PigLatinParser.SentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#bloque}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloque(PigLatinParser.BloqueContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#asignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignacion(PigLatinParser.AsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#escritura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEscritura(PigLatinParser.EscrituraContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#lectura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLectura(PigLatinParser.LecturaContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaSi}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaSi(PigLatinParser.SentenciaSiContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaDum}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaDum(PigLatinParser.SentenciaDumContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaFacere}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaFacere(PigLatinParser.SentenciaFacereContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaPer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaPer(PigLatinParser.SentenciaPerContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#inicioPer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicioPer(PigLatinParser.InicioPerContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#pasoPer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPasoPer(PigLatinParser.PasoPerContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#acceso}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAcceso(PigLatinParser.AccesoContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sufijo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSufijo(PigLatinParser.SufijoContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#listaArgumentos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaArgumentos(PigLatinParser.ListaArgumentosContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresion(PigLatinParser.ExpresionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(PigLatinParser.LiteralContext ctx);
}