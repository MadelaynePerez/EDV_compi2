// Generated from z/ZParser.g4 by ANTLR 4.13.2
package z;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ZParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ZParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ZParser#programaZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgramaZ(ZParser.ProgramaZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#paqueteZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPaqueteZ(ZParser.PaqueteZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#importacionZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportacionZ(ZParser.ImportacionZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#rutaZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRutaZ(ZParser.RutaZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#claseZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClaseZ(ZParser.ClaseZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#miembroZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMiembroZ(ZParser.MiembroZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#visibilidadZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVisibilidadZ(ZParser.VisibilidadZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#constructorZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorZ(ZParser.ConstructorZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#metodoZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMetodoZ(ZParser.MetodoZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#atributoZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtributoZ(ZParser.AtributoZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#tipoRetornoZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoRetornoZ(ZParser.TipoRetornoZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#listaParametros}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaParametros(ZParser.ListaParametrosContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#parametroZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParametroZ(ZParser.ParametroZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#corcheteVacio}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCorcheteVacio(ZParser.CorcheteVacioContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#tipoZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoZ(ZParser.TipoZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#valorZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValorZ(ZParser.ValorZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#listaValoresZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaValoresZ(ZParser.ListaValoresZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#bloqueZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloqueZ(ZParser.BloqueZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#cuerpoZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCuerpoZ(ZParser.CuerpoZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#sentenciaZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaZ(ZParser.SentenciaZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#variableLocalZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableLocalZ(ZParser.VariableLocalZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#condicionalIfZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicionalIfZ(ZParser.CondicionalIfZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#condicionalSwitchZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicionalSwitchZ(ZParser.CondicionalSwitchZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#casoSwitchZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCasoSwitchZ(ZParser.CasoSwitchZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#defectoSwitchZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefectoSwitchZ(ZParser.DefectoSwitchZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#cicloForZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCicloForZ(ZParser.CicloForZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#inicioForZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicioForZ(ZParser.InicioForZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#pasoForZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPasoForZ(ZParser.PasoForZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#cicloWhileZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCicloWhileZ(ZParser.CicloWhileZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#cicloDoWhileZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCicloDoWhileZ(ZParser.CicloDoWhileZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#llamadaSistemaZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLlamadaSistemaZ(ZParser.LlamadaSistemaZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#accesoZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccesoZ(ZParser.AccesoZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#sufijoElemento}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSufijoElemento(ZParser.SufijoElementoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#nuevoElementoZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNuevoElementoZ(ZParser.NuevoElementoZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#listaExprZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaExprZ(ZParser.ListaExprZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#expresionZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionZ(ZParser.ExpresionZContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZParser#literalElementoZ}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteralElementoZ(ZParser.LiteralElementoZContext ctx);
}