// Generated from yParser.g4 by ANTLR 4.13.2

package com.contacto.antlr.y;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link yParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface yParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link yParser#programaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgramaY(yParser.ProgramaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#bloqueEstructurasY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloqueEstructurasY(yParser.BloqueEstructurasYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#definicionEstructuraY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinicionEstructuraY(yParser.DefinicionEstructuraYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#campoEstructuraY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCampoEstructuraY(yParser.CampoEstructuraYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#dimensionFijaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDimensionFijaY(yParser.DimensionFijaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#bloqueFuncionesY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloqueFuncionesY(yParser.BloqueFuncionesYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#definicionFuncionY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinicionFuncionY(yParser.DefinicionFuncionYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#retornoFuncionY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRetornoFuncionY(yParser.RetornoFuncionYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#listaParametrosY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaParametrosY(yParser.ListaParametrosYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#parametroY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParametroY(yParser.ParametroYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#cuerpoFuncionY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCuerpoFuncionY(yParser.CuerpoFuncionYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#bloqueIndentadoY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloqueIndentadoY(yParser.BloqueIndentadoYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#sentenciaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaY(yParser.SentenciaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#condicionalSiY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicionalSiY(yParser.CondicionalSiYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#condicionalElegirY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicionalElegirY(yParser.CondicionalElegirYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#casoElegirY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCasoElegirY(yParser.CasoElegirYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#defectoElegirY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefectoElegirY(yParser.DefectoElegirYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#cicloMientrasY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCicloMientrasY(yParser.CicloMientrasYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#cicloHacerMientrasY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCicloHacerMientrasY(yParser.CicloHacerMientrasYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#cicloParaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCicloParaY(yParser.CicloParaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#inicioParaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicioParaY(yParser.InicioParaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#pasoParaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPasoParaY(yParser.PasoParaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#incrementoDecrementoY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIncrementoDecrementoY(yParser.IncrementoDecrementoYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#declaracionVariableY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionVariableY(yParser.DeclaracionVariableYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#dimensionDinamicaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDimensionDinamicaY(yParser.DimensionDinamicaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#valorInicialY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValorInicialY(yParser.ValorInicialYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#listaLlavesY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaLlavesY(yParser.ListaLlavesYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#asignacionY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignacionY(yParser.AsignacionYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#retornoY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRetornoY(yParser.RetornoYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#impresionY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImpresionY(yParser.ImpresionYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#lecturaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLecturaY(yParser.LecturaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#accesoY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccesoY(yParser.AccesoYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#sufijoY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSufijoY(yParser.SufijoYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#listaExprY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaExprY(yParser.ListaExprYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresionY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionY(yParser.ExpresionYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresionOrY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionOrY(yParser.ExpresionOrYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresionAndY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionAndY(yParser.ExpresionAndYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresionIgualdadY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionIgualdadY(yParser.ExpresionIgualdadYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresionRelacionalY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionRelacionalY(yParser.ExpresionRelacionalYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresionAditivaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionAditivaY(yParser.ExpresionAditivaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresionMultiplicativaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionMultiplicativaY(yParser.ExpresionMultiplicativaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresionUnariaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionUnariaY(yParser.ExpresionUnariaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresionPostfijaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionPostfijaY(yParser.ExpresionPostfijaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresionPrimariaY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionPrimariaY(yParser.ExpresionPrimariaYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#tipoY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoY(yParser.TipoYContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#tipoPrimitivoY}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoPrimitivoY(yParser.TipoPrimitivoYContext ctx);
}