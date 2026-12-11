// Generated from pig/PigLatinParser.g4 by ANTLR 4.13.2
package pig;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link PigLatinParser}.
 */
public interface PigLatinParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(PigLatinParser.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(PigLatinParser.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#importacion}.
	 * @param ctx the parse tree
	 */
	void enterImportacion(PigLatinParser.ImportacionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#importacion}.
	 * @param ctx the parse tree
	 */
	void exitImportacion(PigLatinParser.ImportacionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#rutaModulo}.
	 * @param ctx the parse tree
	 */
	void enterRutaModulo(PigLatinParser.RutaModuloContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#rutaModulo}.
	 * @param ctx the parse tree
	 */
	void exitRutaModulo(PigLatinParser.RutaModuloContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#seccionVariables}.
	 * @param ctx the parse tree
	 */
	void enterSeccionVariables(PigLatinParser.SeccionVariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#seccionVariables}.
	 * @param ctx the parse tree
	 */
	void exitSeccionVariables(PigLatinParser.SeccionVariablesContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#seccionPrincipal}.
	 * @param ctx the parse tree
	 */
	void enterSeccionPrincipal(PigLatinParser.SeccionPrincipalContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#seccionPrincipal}.
	 * @param ctx the parse tree
	 */
	void exitSeccionPrincipal(PigLatinParser.SeccionPrincipalContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracion(PigLatinParser.DeclaracionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracion(PigLatinParser.DeclaracionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#declaracionVariable}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracionVariable(PigLatinParser.DeclaracionVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#declaracionVariable}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracionVariable(PigLatinParser.DeclaracionVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#valorInicial}.
	 * @param ctx the parse tree
	 */
	void enterValorInicial(PigLatinParser.ValorInicialContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#valorInicial}.
	 * @param ctx the parse tree
	 */
	void exitValorInicial(PigLatinParser.ValorInicialContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#declaracionArreglo}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracionArreglo(PigLatinParser.DeclaracionArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#declaracionArreglo}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracionArreglo(PigLatinParser.DeclaracionArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#listaLlaves}.
	 * @param ctx the parse tree
	 */
	void enterListaLlaves(PigLatinParser.ListaLlavesContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#listaLlaves}.
	 * @param ctx the parse tree
	 */
	void exitListaLlaves(PigLatinParser.ListaLlavesContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#elementoLlave}.
	 * @param ctx the parse tree
	 */
	void enterElementoLlave(PigLatinParser.ElementoLlaveContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#elementoLlave}.
	 * @param ctx the parse tree
	 */
	void exitElementoLlave(PigLatinParser.ElementoLlaveContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#tipo}.
	 * @param ctx the parse tree
	 */
	void enterTipo(PigLatinParser.TipoContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#tipo}.
	 * @param ctx the parse tree
	 */
	void exitTipo(PigLatinParser.TipoContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#crearObjeto}.
	 * @param ctx the parse tree
	 */
	void enterCrearObjeto(PigLatinParser.CrearObjetoContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#crearObjeto}.
	 * @param ctx the parse tree
	 */
	void exitCrearObjeto(PigLatinParser.CrearObjetoContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void enterSentencia(PigLatinParser.SentenciaContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void exitSentencia(PigLatinParser.SentenciaContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#bloque}.
	 * @param ctx the parse tree
	 */
	void enterBloque(PigLatinParser.BloqueContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#bloque}.
	 * @param ctx the parse tree
	 */
	void exitBloque(PigLatinParser.BloqueContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#asignacion}.
	 * @param ctx the parse tree
	 */
	void enterAsignacion(PigLatinParser.AsignacionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#asignacion}.
	 * @param ctx the parse tree
	 */
	void exitAsignacion(PigLatinParser.AsignacionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#escritura}.
	 * @param ctx the parse tree
	 */
	void enterEscritura(PigLatinParser.EscrituraContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#escritura}.
	 * @param ctx the parse tree
	 */
	void exitEscritura(PigLatinParser.EscrituraContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#lectura}.
	 * @param ctx the parse tree
	 */
	void enterLectura(PigLatinParser.LecturaContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#lectura}.
	 * @param ctx the parse tree
	 */
	void exitLectura(PigLatinParser.LecturaContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#sentenciaSi}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaSi(PigLatinParser.SentenciaSiContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#sentenciaSi}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaSi(PigLatinParser.SentenciaSiContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#sentenciaDum}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaDum(PigLatinParser.SentenciaDumContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#sentenciaDum}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaDum(PigLatinParser.SentenciaDumContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#sentenciaFacere}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaFacere(PigLatinParser.SentenciaFacereContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#sentenciaFacere}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaFacere(PigLatinParser.SentenciaFacereContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#sentenciaPer}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaPer(PigLatinParser.SentenciaPerContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#sentenciaPer}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaPer(PigLatinParser.SentenciaPerContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#inicioPer}.
	 * @param ctx the parse tree
	 */
	void enterInicioPer(PigLatinParser.InicioPerContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#inicioPer}.
	 * @param ctx the parse tree
	 */
	void exitInicioPer(PigLatinParser.InicioPerContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#pasoPer}.
	 * @param ctx the parse tree
	 */
	void enterPasoPer(PigLatinParser.PasoPerContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#pasoPer}.
	 * @param ctx the parse tree
	 */
	void exitPasoPer(PigLatinParser.PasoPerContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#acceso}.
	 * @param ctx the parse tree
	 */
	void enterAcceso(PigLatinParser.AccesoContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#acceso}.
	 * @param ctx the parse tree
	 */
	void exitAcceso(PigLatinParser.AccesoContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#sufijo}.
	 * @param ctx the parse tree
	 */
	void enterSufijo(PigLatinParser.SufijoContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#sufijo}.
	 * @param ctx the parse tree
	 */
	void exitSufijo(PigLatinParser.SufijoContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#listaArgumentos}.
	 * @param ctx the parse tree
	 */
	void enterListaArgumentos(PigLatinParser.ListaArgumentosContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#listaArgumentos}.
	 * @param ctx the parse tree
	 */
	void exitListaArgumentos(PigLatinParser.ListaArgumentosContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 */
	void enterExpresion(PigLatinParser.ExpresionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 */
	void exitExpresion(PigLatinParser.ExpresionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PigLatinParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(PigLatinParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link PigLatinParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(PigLatinParser.LiteralContext ctx);
}