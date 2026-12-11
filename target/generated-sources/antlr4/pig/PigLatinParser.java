// Generated from pig/PigLatinParser.g4 by ANTLR 4.13.2
package pig;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class PigLatinParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		IMPORT=1, VARIABILES=2, MAIOR=3, FINIS=4, ESTO=5, SERIES=6, NOVUS=7, NULL=8, 
		NUMERUS=9, TEXTUM=10, DECIMALIS=11, LITTERA=12, BOOL=13, VERUM=14, FALSUS=15, 
		SI=16, ALITER=17, DUM=18, FACERE=19, PER=20, PERGE=21, INTERRUMPE=22, 
		LECTURA=23, ESCRITURA=24, IGUAL_IGUAL=25, DIFERENTE=26, MENOR_IGUAL=27, 
		MAYOR_IGUAL=28, ASIGNACION=29, MENOR_QUE=30, MAYOR_QUE=31, INCREMENTO=32, 
		DECREMENTO=33, MAS=34, MENOS=35, MULTIPLICACION=36, DIVISION=37, MODULO=38, 
		Y_LOGICO=39, O_LOGICO=40, NEGACION=41, DOS_PUNTOS=42, PUNTO_COMA=43, PARENTESIS_IZQ=44, 
		PARENTESIS_DER=45, LLAVE_IZQ=46, LLAVE_DER=47, CORCHETE_IZQ=48, CORCHETE_DER=49, 
		COMA=50, PUNTO=51, DECIMAL=52, ENTERO=53, CADENA=54, CADENA_SIN_CERRAR=55, 
		CARACTER=56, IDENTIFICADOR=57, COMENTARIO_LINEA=58, COMENTARIO_BLOQUE=59, 
		ESPACIOS=60, ERROR_LEXICO=61;
	public static final int
		RULE_programa = 0, RULE_importacion = 1, RULE_rutaModulo = 2, RULE_seccionVariables = 3, 
		RULE_seccionPrincipal = 4, RULE_declaracion = 5, RULE_declaracionVariable = 6, 
		RULE_valorInicial = 7, RULE_declaracionArreglo = 8, RULE_listaLlaves = 9, 
		RULE_elementoLlave = 10, RULE_tipo = 11, RULE_crearObjeto = 12, RULE_sentencia = 13, 
		RULE_bloque = 14, RULE_asignacion = 15, RULE_escritura = 16, RULE_lectura = 17, 
		RULE_sentenciaSi = 18, RULE_sentenciaDum = 19, RULE_sentenciaFacere = 20, 
		RULE_sentenciaPer = 21, RULE_inicioPer = 22, RULE_pasoPer = 23, RULE_acceso = 24, 
		RULE_sufijo = 25, RULE_listaArgumentos = 26, RULE_expresion = 27, RULE_literal = 28;
	private static String[] makeRuleNames() {
		return new String[] {
			"programa", "importacion", "rutaModulo", "seccionVariables", "seccionPrincipal", 
			"declaracion", "declaracionVariable", "valorInicial", "declaracionArreglo", 
			"listaLlaves", "elementoLlave", "tipo", "crearObjeto", "sentencia", "bloque", 
			"asignacion", "escritura", "lectura", "sentenciaSi", "sentenciaDum", 
			"sentenciaFacere", "sentenciaPer", "inicioPer", "pasoPer", "acceso", 
			"sufijo", "listaArgumentos", "expresion", "literal"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'import'", "'VARIABILES'", "'MAIOR'", "'FINIS'", "'esto'", "'series'", 
			"'novus'", "'null'", "'numerus'", "'textum'", "'decimalis'", "'littera'", 
			"'bool'", "'verum'", "'falsus'", "'si'", "'aliter'", "'dum'", "'facere'", 
			"'per'", "'perge'", "'interrumpe'", "'<<'", "'>>'", "'=='", "'!='", "'<='", 
			"'>='", "'='", "'<'", "'>'", "'++'", "'--'", "'+'", "'-'", "'*'", "'/'", 
			"'%'", "'&&'", "'||'", "'!'", "':'", "';'", "'('", "')'", "'{'", "'}'", 
			"'['", "']'", "','", "'.'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "IMPORT", "VARIABILES", "MAIOR", "FINIS", "ESTO", "SERIES", "NOVUS", 
			"NULL", "NUMERUS", "TEXTUM", "DECIMALIS", "LITTERA", "BOOL", "VERUM", 
			"FALSUS", "SI", "ALITER", "DUM", "FACERE", "PER", "PERGE", "INTERRUMPE", 
			"LECTURA", "ESCRITURA", "IGUAL_IGUAL", "DIFERENTE", "MENOR_IGUAL", "MAYOR_IGUAL", 
			"ASIGNACION", "MENOR_QUE", "MAYOR_QUE", "INCREMENTO", "DECREMENTO", "MAS", 
			"MENOS", "MULTIPLICACION", "DIVISION", "MODULO", "Y_LOGICO", "O_LOGICO", 
			"NEGACION", "DOS_PUNTOS", "PUNTO_COMA", "PARENTESIS_IZQ", "PARENTESIS_DER", 
			"LLAVE_IZQ", "LLAVE_DER", "CORCHETE_IZQ", "CORCHETE_DER", "COMA", "PUNTO", 
			"DECIMAL", "ENTERO", "CADENA", "CADENA_SIN_CERRAR", "CARACTER", "IDENTIFICADOR", 
			"COMENTARIO_LINEA", "COMENTARIO_BLOQUE", "ESPACIOS", "ERROR_LEXICO"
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
	public String getGrammarFileName() { return "PigLatinParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public PigLatinParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramaContext extends ParserRuleContext {
		public SeccionPrincipalContext seccionPrincipal() {
			return getRuleContext(SeccionPrincipalContext.class,0);
		}
		public TerminalNode EOF() { return getToken(PigLatinParser.EOF, 0); }
		public List<ImportacionContext> importacion() {
			return getRuleContexts(ImportacionContext.class);
		}
		public ImportacionContext importacion(int i) {
			return getRuleContext(ImportacionContext.class,i);
		}
		public SeccionVariablesContext seccionVariables() {
			return getRuleContext(SeccionVariablesContext.class,0);
		}
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterPrograma(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitPrograma(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitPrograma(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramaContext programa() throws RecognitionException {
		ProgramaContext _localctx = new ProgramaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_programa);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(61);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IMPORT) {
				{
				{
				setState(58);
				importacion();
				}
				}
				setState(63);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(65);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==VARIABILES) {
				{
				setState(64);
				seccionVariables();
				}
			}

			setState(67);
			seccionPrincipal();
			setState(68);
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
	public static class ImportacionContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(PigLatinParser.IMPORT, 0); }
		public RutaModuloContext rutaModulo() {
			return getRuleContext(RutaModuloContext.class,0);
		}
		public ImportacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importacion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterImportacion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitImportacion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitImportacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportacionContext importacion() throws RecognitionException {
		ImportacionContext _localctx = new ImportacionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_importacion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(70);
			match(IMPORT);
			setState(71);
			rutaModulo();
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
	public static class RutaModuloContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFICADOR() { return getTokens(PigLatinParser.IDENTIFICADOR); }
		public TerminalNode IDENTIFICADOR(int i) {
			return getToken(PigLatinParser.IDENTIFICADOR, i);
		}
		public List<TerminalNode> PUNTO() { return getTokens(PigLatinParser.PUNTO); }
		public TerminalNode PUNTO(int i) {
			return getToken(PigLatinParser.PUNTO, i);
		}
		public TerminalNode MULTIPLICACION() { return getToken(PigLatinParser.MULTIPLICACION, 0); }
		public RutaModuloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rutaModulo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterRutaModulo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitRutaModulo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitRutaModulo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RutaModuloContext rutaModulo() throws RecognitionException {
		RutaModuloContext _localctx = new RutaModuloContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_rutaModulo);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			match(IDENTIFICADOR);
			setState(78);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(74);
					match(PUNTO);
					setState(75);
					match(IDENTIFICADOR);
					}
					} 
				}
				setState(80);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			}
			setState(83);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PUNTO) {
				{
				setState(81);
				match(PUNTO);
				setState(82);
				match(MULTIPLICACION);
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
	public static class SeccionVariablesContext extends ParserRuleContext {
		public TerminalNode VARIABILES() { return getToken(PigLatinParser.VARIABILES, 0); }
		public TerminalNode MAYOR_QUE() { return getToken(PigLatinParser.MAYOR_QUE, 0); }
		public List<DeclaracionContext> declaracion() {
			return getRuleContexts(DeclaracionContext.class);
		}
		public DeclaracionContext declaracion(int i) {
			return getRuleContext(DeclaracionContext.class,i);
		}
		public SeccionVariablesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seccionVariables; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterSeccionVariables(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitSeccionVariables(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitSeccionVariables(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeccionVariablesContext seccionVariables() throws RecognitionException {
		SeccionVariablesContext _localctx = new SeccionVariablesContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_seccionVariables);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(85);
			match(VARIABILES);
			setState(86);
			match(MAYOR_QUE);
			setState(90);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ESTO || _la==SERIES) {
				{
				{
				setState(87);
				declaracion();
				}
				}
				setState(92);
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
	public static class SeccionPrincipalContext extends ParserRuleContext {
		public TerminalNode MAIOR() { return getToken(PigLatinParser.MAIOR, 0); }
		public TerminalNode MAYOR_QUE() { return getToken(PigLatinParser.MAYOR_QUE, 0); }
		public TerminalNode FINIS() { return getToken(PigLatinParser.FINIS, 0); }
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public List<SentenciaContext> sentencia() {
			return getRuleContexts(SentenciaContext.class);
		}
		public SentenciaContext sentencia(int i) {
			return getRuleContext(SentenciaContext.class,i);
		}
		public SeccionPrincipalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seccionPrincipal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterSeccionPrincipal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitSeccionPrincipal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitSeccionPrincipal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeccionPrincipalContext seccionPrincipal() throws RecognitionException {
		SeccionPrincipalContext _localctx = new SeccionPrincipalContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_seccionPrincipal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(93);
			match(MAIOR);
			setState(94);
			match(MAYOR_QUE);
			setState(98);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 144115188109213792L) != 0)) {
				{
				{
				setState(95);
				sentencia();
				}
				}
				setState(100);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(101);
			match(FINIS);
			setState(102);
			match(PUNTO_COMA);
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
	public static class DeclaracionContext extends ParserRuleContext {
		public DeclaracionVariableContext declaracionVariable() {
			return getRuleContext(DeclaracionVariableContext.class,0);
		}
		public DeclaracionArregloContext declaracionArreglo() {
			return getRuleContext(DeclaracionArregloContext.class,0);
		}
		public DeclaracionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterDeclaracion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitDeclaracion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitDeclaracion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionContext declaracion() throws RecognitionException {
		DeclaracionContext _localctx = new DeclaracionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_declaracion);
		try {
			setState(106);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ESTO:
				enterOuterAlt(_localctx, 1);
				{
				setState(104);
				declaracionVariable();
				}
				break;
			case SERIES:
				enterOuterAlt(_localctx, 2);
				{
				setState(105);
				declaracionArreglo();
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
	public static class DeclaracionVariableContext extends ParserRuleContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public List<TerminalNode> IDENTIFICADOR() { return getTokens(PigLatinParser.IDENTIFICADOR); }
		public TerminalNode IDENTIFICADOR(int i) {
			return getToken(PigLatinParser.IDENTIFICADOR, i);
		}
		public List<TerminalNode> DOS_PUNTOS() { return getTokens(PigLatinParser.DOS_PUNTOS); }
		public TerminalNode DOS_PUNTOS(int i) {
			return getToken(PigLatinParser.DOS_PUNTOS, i);
		}
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public TipoContext tipo() {
			return getRuleContext(TipoContext.class,0);
		}
		public CrearObjetoContext crearObjeto() {
			return getRuleContext(CrearObjetoContext.class,0);
		}
		public TerminalNode NULL() { return getToken(PigLatinParser.NULL, 0); }
		public ValorInicialContext valorInicial() {
			return getRuleContext(ValorInicialContext.class,0);
		}
		public DeclaracionVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracionVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterDeclaracionVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitDeclaracionVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitDeclaracionVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionVariableContext declaracionVariable() throws RecognitionException {
		DeclaracionVariableContext _localctx = new DeclaracionVariableContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_declaracionVariable);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(108);
			match(ESTO);
			setState(109);
			match(IDENTIFICADOR);
			setState(110);
			match(DOS_PUNTOS);
			setState(123);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMERUS:
			case TEXTUM:
			case DECIMALIS:
			case LITTERA:
			case BOOL:
			case IDENTIFICADOR:
				{
				setState(111);
				tipo();
				setState(113);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 247788173818642816L) != 0)) {
					{
					setState(112);
					valorInicial();
					}
				}

				}
				break;
			case NOVUS:
				{
				setState(115);
				crearObjeto();
				setState(118);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DOS_PUNTOS) {
					{
					setState(116);
					match(DOS_PUNTOS);
					setState(117);
					match(IDENTIFICADOR);
					}
				}

				}
				break;
			case NULL:
				{
				setState(120);
				match(NULL);
				setState(121);
				match(DOS_PUNTOS);
				setState(122);
				match(IDENTIFICADOR);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(125);
			match(PUNTO_COMA);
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
	public static class ValorInicialContext extends ParserRuleContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ListaLlavesContext listaLlaves() {
			return getRuleContext(ListaLlavesContext.class,0);
		}
		public ValorInicialContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valorInicial; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterValorInicial(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitValorInicial(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitValorInicial(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorInicialContext valorInicial() throws RecognitionException {
		ValorInicialContext _localctx = new ValorInicialContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_valorInicial);
		try {
			setState(129);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOVUS:
			case NULL:
			case VERUM:
			case FALSUS:
			case MENOS:
			case NEGACION:
			case PARENTESIS_IZQ:
			case DECIMAL:
			case ENTERO:
			case CADENA:
			case CARACTER:
			case IDENTIFICADOR:
				enterOuterAlt(_localctx, 1);
				{
				setState(127);
				expresion(0);
				}
				break;
			case LLAVE_IZQ:
				enterOuterAlt(_localctx, 2);
				{
				setState(128);
				listaLlaves();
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
	public static class DeclaracionArregloContext extends ParserRuleContext {
		public TerminalNode SERIES() { return getToken(PigLatinParser.SERIES, 0); }
		public TerminalNode IDENTIFICADOR() { return getToken(PigLatinParser.IDENTIFICADOR, 0); }
		public TerminalNode DOS_PUNTOS() { return getToken(PigLatinParser.DOS_PUNTOS, 0); }
		public TipoContext tipo() {
			return getRuleContext(TipoContext.class,0);
		}
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public List<TerminalNode> CORCHETE_IZQ() { return getTokens(PigLatinParser.CORCHETE_IZQ); }
		public TerminalNode CORCHETE_IZQ(int i) {
			return getToken(PigLatinParser.CORCHETE_IZQ, i);
		}
		public List<TerminalNode> ENTERO() { return getTokens(PigLatinParser.ENTERO); }
		public TerminalNode ENTERO(int i) {
			return getToken(PigLatinParser.ENTERO, i);
		}
		public List<TerminalNode> CORCHETE_DER() { return getTokens(PigLatinParser.CORCHETE_DER); }
		public TerminalNode CORCHETE_DER(int i) {
			return getToken(PigLatinParser.CORCHETE_DER, i);
		}
		public ListaLlavesContext listaLlaves() {
			return getRuleContext(ListaLlavesContext.class,0);
		}
		public DeclaracionArregloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracionArreglo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterDeclaracionArreglo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitDeclaracionArreglo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitDeclaracionArreglo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionArregloContext declaracionArreglo() throws RecognitionException {
		DeclaracionArregloContext _localctx = new DeclaracionArregloContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_declaracionArreglo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(131);
			match(SERIES);
			setState(132);
			match(IDENTIFICADOR);
			setState(136); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(133);
				match(CORCHETE_IZQ);
				setState(134);
				match(ENTERO);
				setState(135);
				match(CORCHETE_DER);
				}
				}
				setState(138); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==CORCHETE_IZQ );
			setState(140);
			match(DOS_PUNTOS);
			setState(141);
			tipo();
			setState(143);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LLAVE_IZQ) {
				{
				setState(142);
				listaLlaves();
				}
			}

			setState(145);
			match(PUNTO_COMA);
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
	public static class ListaLlavesContext extends ParserRuleContext {
		public TerminalNode LLAVE_IZQ() { return getToken(PigLatinParser.LLAVE_IZQ, 0); }
		public TerminalNode LLAVE_DER() { return getToken(PigLatinParser.LLAVE_DER, 0); }
		public List<ElementoLlaveContext> elementoLlave() {
			return getRuleContexts(ElementoLlaveContext.class);
		}
		public ElementoLlaveContext elementoLlave(int i) {
			return getRuleContext(ElementoLlaveContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(PigLatinParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(PigLatinParser.COMA, i);
		}
		public ListaLlavesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaLlaves; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterListaLlaves(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitListaLlaves(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitListaLlaves(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaLlavesContext listaLlaves() throws RecognitionException {
		ListaLlavesContext _localctx = new ListaLlavesContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_listaLlaves);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(147);
			match(LLAVE_IZQ);
			setState(156);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 247788173818642816L) != 0)) {
				{
				setState(148);
				elementoLlave();
				setState(153);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMA) {
					{
					{
					setState(149);
					match(COMA);
					setState(150);
					elementoLlave();
					}
					}
					setState(155);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(158);
			match(LLAVE_DER);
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
	public static class ElementoLlaveContext extends ParserRuleContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ListaLlavesContext listaLlaves() {
			return getRuleContext(ListaLlavesContext.class,0);
		}
		public ElementoLlaveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elementoLlave; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterElementoLlave(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitElementoLlave(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitElementoLlave(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementoLlaveContext elementoLlave() throws RecognitionException {
		ElementoLlaveContext _localctx = new ElementoLlaveContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_elementoLlave);
		try {
			setState(162);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOVUS:
			case NULL:
			case VERUM:
			case FALSUS:
			case MENOS:
			case NEGACION:
			case PARENTESIS_IZQ:
			case DECIMAL:
			case ENTERO:
			case CADENA:
			case CARACTER:
			case IDENTIFICADOR:
				enterOuterAlt(_localctx, 1);
				{
				setState(160);
				expresion(0);
				}
				break;
			case LLAVE_IZQ:
				enterOuterAlt(_localctx, 2);
				{
				setState(161);
				listaLlaves();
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
	public static class TipoContext extends ParserRuleContext {
		public TerminalNode NUMERUS() { return getToken(PigLatinParser.NUMERUS, 0); }
		public TerminalNode TEXTUM() { return getToken(PigLatinParser.TEXTUM, 0); }
		public TerminalNode DECIMALIS() { return getToken(PigLatinParser.DECIMALIS, 0); }
		public TerminalNode LITTERA() { return getToken(PigLatinParser.LITTERA, 0); }
		public TerminalNode BOOL() { return getToken(PigLatinParser.BOOL, 0); }
		public TerminalNode IDENTIFICADOR() { return getToken(PigLatinParser.IDENTIFICADOR, 0); }
		public TipoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterTipo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitTipo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitTipo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoContext tipo() throws RecognitionException {
		TipoContext _localctx = new TipoContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_tipo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(164);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 144115188075871744L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class CrearObjetoContext extends ParserRuleContext {
		public TerminalNode NOVUS() { return getToken(PigLatinParser.NOVUS, 0); }
		public TerminalNode IDENTIFICADOR() { return getToken(PigLatinParser.IDENTIFICADOR, 0); }
		public TerminalNode PARENTESIS_IZQ() { return getToken(PigLatinParser.PARENTESIS_IZQ, 0); }
		public TerminalNode PARENTESIS_DER() { return getToken(PigLatinParser.PARENTESIS_DER, 0); }
		public ListaArgumentosContext listaArgumentos() {
			return getRuleContext(ListaArgumentosContext.class,0);
		}
		public CrearObjetoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_crearObjeto; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterCrearObjeto(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitCrearObjeto(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitCrearObjeto(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CrearObjetoContext crearObjeto() throws RecognitionException {
		CrearObjetoContext _localctx = new CrearObjetoContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_crearObjeto);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(166);
			match(NOVUS);
			setState(167);
			match(IDENTIFICADOR);
			setState(168);
			match(PARENTESIS_IZQ);
			setState(170);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 247717805074465152L) != 0)) {
				{
				setState(169);
				listaArgumentos();
				}
			}

			setState(172);
			match(PARENTESIS_DER);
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
	public static class SentenciaContext extends ParserRuleContext {
		public DeclaracionVariableContext declaracionVariable() {
			return getRuleContext(DeclaracionVariableContext.class,0);
		}
		public DeclaracionArregloContext declaracionArreglo() {
			return getRuleContext(DeclaracionArregloContext.class,0);
		}
		public AsignacionContext asignacion() {
			return getRuleContext(AsignacionContext.class,0);
		}
		public EscrituraContext escritura() {
			return getRuleContext(EscrituraContext.class,0);
		}
		public LecturaContext lectura() {
			return getRuleContext(LecturaContext.class,0);
		}
		public SentenciaSiContext sentenciaSi() {
			return getRuleContext(SentenciaSiContext.class,0);
		}
		public SentenciaDumContext sentenciaDum() {
			return getRuleContext(SentenciaDumContext.class,0);
		}
		public SentenciaFacereContext sentenciaFacere() {
			return getRuleContext(SentenciaFacereContext.class,0);
		}
		public SentenciaPerContext sentenciaPer() {
			return getRuleContext(SentenciaPerContext.class,0);
		}
		public TerminalNode PERGE() { return getToken(PigLatinParser.PERGE, 0); }
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public TerminalNode INTERRUMPE() { return getToken(PigLatinParser.INTERRUMPE, 0); }
		public AccesoContext acceso() {
			return getRuleContext(AccesoContext.class,0);
		}
		public TerminalNode INCREMENTO() { return getToken(PigLatinParser.INCREMENTO, 0); }
		public TerminalNode DECREMENTO() { return getToken(PigLatinParser.DECREMENTO, 0); }
		public SentenciaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentencia; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterSentencia(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitSentencia(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitSentencia(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaContext sentencia() throws RecognitionException {
		SentenciaContext _localctx = new SentenciaContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_sentencia);
		int _la;
		try {
			setState(193);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(174);
				declaracionVariable();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(175);
				declaracionArreglo();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(176);
				asignacion();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(177);
				escritura();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(178);
				lectura();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(179);
				sentenciaSi();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(180);
				sentenciaDum();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(181);
				sentenciaFacere();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(182);
				sentenciaPer();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(183);
				match(PERGE);
				setState(184);
				match(PUNTO_COMA);
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(185);
				match(INTERRUMPE);
				setState(186);
				match(PUNTO_COMA);
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(187);
				acceso();
				setState(189);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==INCREMENTO || _la==DECREMENTO) {
					{
					setState(188);
					_la = _input.LA(1);
					if ( !(_la==INCREMENTO || _la==DECREMENTO) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
				}

				setState(191);
				match(PUNTO_COMA);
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
	public static class BloqueContext extends ParserRuleContext {
		public TerminalNode LLAVE_IZQ() { return getToken(PigLatinParser.LLAVE_IZQ, 0); }
		public TerminalNode LLAVE_DER() { return getToken(PigLatinParser.LLAVE_DER, 0); }
		public List<SentenciaContext> sentencia() {
			return getRuleContexts(SentenciaContext.class);
		}
		public SentenciaContext sentencia(int i) {
			return getRuleContext(SentenciaContext.class,i);
		}
		public BloqueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bloque; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterBloque(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitBloque(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitBloque(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BloqueContext bloque() throws RecognitionException {
		BloqueContext _localctx = new BloqueContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_bloque);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(195);
			match(LLAVE_IZQ);
			setState(199);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 144115188109213792L) != 0)) {
				{
				{
				setState(196);
				sentencia();
				}
				}
				setState(201);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(202);
			match(LLAVE_DER);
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
	public static class AsignacionContext extends ParserRuleContext {
		public AccesoContext acceso() {
			return getRuleContext(AccesoContext.class,0);
		}
		public TerminalNode ASIGNACION() { return getToken(PigLatinParser.ASIGNACION, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public AsignacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignacion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterAsignacion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitAsignacion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignacionContext asignacion() throws RecognitionException {
		AsignacionContext _localctx = new AsignacionContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_asignacion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(204);
			acceso();
			setState(205);
			match(ASIGNACION);
			setState(206);
			expresion(0);
			setState(207);
			match(PUNTO_COMA);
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
	public static class EscrituraContext extends ParserRuleContext {
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public List<TerminalNode> ESCRITURA() { return getTokens(PigLatinParser.ESCRITURA); }
		public TerminalNode ESCRITURA(int i) {
			return getToken(PigLatinParser.ESCRITURA, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public EscrituraContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_escritura; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterEscritura(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitEscritura(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitEscritura(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EscrituraContext escritura() throws RecognitionException {
		EscrituraContext _localctx = new EscrituraContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_escritura);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(211); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(209);
				match(ESCRITURA);
				setState(210);
				expresion(0);
				}
				}
				setState(213); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==ESCRITURA );
			setState(215);
			match(PUNTO_COMA);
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
	public static class LecturaContext extends ParserRuleContext {
		public TerminalNode LECTURA() { return getToken(PigLatinParser.LECTURA, 0); }
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public AccesoContext acceso() {
			return getRuleContext(AccesoContext.class,0);
		}
		public LecturaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lectura; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterLectura(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitLectura(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitLectura(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LecturaContext lectura() throws RecognitionException {
		LecturaContext _localctx = new LecturaContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_lectura);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(218);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFICADOR) {
				{
				setState(217);
				acceso();
				}
			}

			setState(220);
			match(LECTURA);
			setState(221);
			match(PUNTO_COMA);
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
	public static class SentenciaSiContext extends ParserRuleContext {
		public TerminalNode SI() { return getToken(PigLatinParser.SI, 0); }
		public List<TerminalNode> PARENTESIS_IZQ() { return getTokens(PigLatinParser.PARENTESIS_IZQ); }
		public TerminalNode PARENTESIS_IZQ(int i) {
			return getToken(PigLatinParser.PARENTESIS_IZQ, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> PARENTESIS_DER() { return getTokens(PigLatinParser.PARENTESIS_DER); }
		public TerminalNode PARENTESIS_DER(int i) {
			return getToken(PigLatinParser.PARENTESIS_DER, i);
		}
		public List<BloqueContext> bloque() {
			return getRuleContexts(BloqueContext.class);
		}
		public BloqueContext bloque(int i) {
			return getRuleContext(BloqueContext.class,i);
		}
		public List<TerminalNode> ALITER() { return getTokens(PigLatinParser.ALITER); }
		public TerminalNode ALITER(int i) {
			return getToken(PigLatinParser.ALITER, i);
		}
		public SentenciaSiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaSi; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterSentenciaSi(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitSentenciaSi(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitSentenciaSi(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaSiContext sentenciaSi() throws RecognitionException {
		SentenciaSiContext _localctx = new SentenciaSiContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_sentenciaSi);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(223);
			match(SI);
			setState(224);
			match(PARENTESIS_IZQ);
			setState(225);
			expresion(0);
			setState(226);
			match(PARENTESIS_DER);
			setState(227);
			bloque();
			setState(236);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(228);
					match(ALITER);
					setState(229);
					match(PARENTESIS_IZQ);
					setState(230);
					expresion(0);
					setState(231);
					match(PARENTESIS_DER);
					setState(232);
					bloque();
					}
					} 
				}
				setState(238);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			}
			setState(241);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ALITER) {
				{
				setState(239);
				match(ALITER);
				setState(240);
				bloque();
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
	public static class SentenciaDumContext extends ParserRuleContext {
		public TerminalNode DUM() { return getToken(PigLatinParser.DUM, 0); }
		public TerminalNode PARENTESIS_IZQ() { return getToken(PigLatinParser.PARENTESIS_IZQ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PARENTESIS_DER() { return getToken(PigLatinParser.PARENTESIS_DER, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public SentenciaDumContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaDum; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterSentenciaDum(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitSentenciaDum(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitSentenciaDum(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaDumContext sentenciaDum() throws RecognitionException {
		SentenciaDumContext _localctx = new SentenciaDumContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_sentenciaDum);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(243);
			match(DUM);
			setState(244);
			match(PARENTESIS_IZQ);
			setState(245);
			expresion(0);
			setState(246);
			match(PARENTESIS_DER);
			setState(247);
			bloque();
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
	public static class SentenciaFacereContext extends ParserRuleContext {
		public TerminalNode FACERE() { return getToken(PigLatinParser.FACERE, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public TerminalNode DUM() { return getToken(PigLatinParser.DUM, 0); }
		public TerminalNode PARENTESIS_IZQ() { return getToken(PigLatinParser.PARENTESIS_IZQ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PARENTESIS_DER() { return getToken(PigLatinParser.PARENTESIS_DER, 0); }
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public SentenciaFacereContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaFacere; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterSentenciaFacere(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitSentenciaFacere(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitSentenciaFacere(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaFacereContext sentenciaFacere() throws RecognitionException {
		SentenciaFacereContext _localctx = new SentenciaFacereContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_sentenciaFacere);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(249);
			match(FACERE);
			setState(250);
			bloque();
			setState(251);
			match(DUM);
			setState(252);
			match(PARENTESIS_IZQ);
			setState(253);
			expresion(0);
			setState(254);
			match(PARENTESIS_DER);
			setState(255);
			match(PUNTO_COMA);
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
	public static class SentenciaPerContext extends ParserRuleContext {
		public TerminalNode PER() { return getToken(PigLatinParser.PER, 0); }
		public TerminalNode PARENTESIS_IZQ() { return getToken(PigLatinParser.PARENTESIS_IZQ, 0); }
		public List<TerminalNode> PUNTO_COMA() { return getTokens(PigLatinParser.PUNTO_COMA); }
		public TerminalNode PUNTO_COMA(int i) {
			return getToken(PigLatinParser.PUNTO_COMA, i);
		}
		public TerminalNode PARENTESIS_DER() { return getToken(PigLatinParser.PARENTESIS_DER, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public InicioPerContext inicioPer() {
			return getRuleContext(InicioPerContext.class,0);
		}
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public PasoPerContext pasoPer() {
			return getRuleContext(PasoPerContext.class,0);
		}
		public SentenciaPerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaPer; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterSentenciaPer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitSentenciaPer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitSentenciaPer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaPerContext sentenciaPer() throws RecognitionException {
		SentenciaPerContext _localctx = new SentenciaPerContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_sentenciaPer);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(257);
			match(PER);
			setState(258);
			match(PARENTESIS_IZQ);
			setState(260);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ESTO || _la==IDENTIFICADOR) {
				{
				setState(259);
				inicioPer();
				}
			}

			setState(262);
			match(PUNTO_COMA);
			setState(264);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 247717805074465152L) != 0)) {
				{
				setState(263);
				expresion(0);
				}
			}

			setState(266);
			match(PUNTO_COMA);
			setState(268);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFICADOR) {
				{
				setState(267);
				pasoPer();
				}
			}

			setState(270);
			match(PARENTESIS_DER);
			setState(271);
			bloque();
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
	public static class InicioPerContext extends ParserRuleContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public TerminalNode IDENTIFICADOR() { return getToken(PigLatinParser.IDENTIFICADOR, 0); }
		public TerminalNode DOS_PUNTOS() { return getToken(PigLatinParser.DOS_PUNTOS, 0); }
		public TipoContext tipo() {
			return getRuleContext(TipoContext.class,0);
		}
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public AccesoContext acceso() {
			return getRuleContext(AccesoContext.class,0);
		}
		public TerminalNode ASIGNACION() { return getToken(PigLatinParser.ASIGNACION, 0); }
		public InicioPerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inicioPer; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterInicioPer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitInicioPer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitInicioPer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InicioPerContext inicioPer() throws RecognitionException {
		InicioPerContext _localctx = new InicioPerContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_inicioPer);
		try {
			setState(283);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ESTO:
				enterOuterAlt(_localctx, 1);
				{
				setState(273);
				match(ESTO);
				setState(274);
				match(IDENTIFICADOR);
				setState(275);
				match(DOS_PUNTOS);
				setState(276);
				tipo();
				setState(277);
				expresion(0);
				}
				break;
			case IDENTIFICADOR:
				enterOuterAlt(_localctx, 2);
				{
				setState(279);
				acceso();
				setState(280);
				match(ASIGNACION);
				setState(281);
				expresion(0);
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
	public static class PasoPerContext extends ParserRuleContext {
		public AccesoContext acceso() {
			return getRuleContext(AccesoContext.class,0);
		}
		public TerminalNode ASIGNACION() { return getToken(PigLatinParser.ASIGNACION, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode INCREMENTO() { return getToken(PigLatinParser.INCREMENTO, 0); }
		public TerminalNode DECREMENTO() { return getToken(PigLatinParser.DECREMENTO, 0); }
		public PasoPerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pasoPer; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterPasoPer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitPasoPer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitPasoPer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PasoPerContext pasoPer() throws RecognitionException {
		PasoPerContext _localctx = new PasoPerContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_pasoPer);
		int _la;
		try {
			setState(293);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(285);
				acceso();
				setState(286);
				match(ASIGNACION);
				setState(287);
				expresion(0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(289);
				acceso();
				setState(291);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==INCREMENTO || _la==DECREMENTO) {
					{
					setState(290);
					_la = _input.LA(1);
					if ( !(_la==INCREMENTO || _la==DECREMENTO) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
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
	public static class AccesoContext extends ParserRuleContext {
		public TerminalNode IDENTIFICADOR() { return getToken(PigLatinParser.IDENTIFICADOR, 0); }
		public List<SufijoContext> sufijo() {
			return getRuleContexts(SufijoContext.class);
		}
		public SufijoContext sufijo(int i) {
			return getRuleContext(SufijoContext.class,i);
		}
		public AccesoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_acceso; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterAcceso(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitAcceso(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitAcceso(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AccesoContext acceso() throws RecognitionException {
		AccesoContext _localctx = new AccesoContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_acceso);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(295);
			match(IDENTIFICADOR);
			setState(299);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(296);
					sufijo();
					}
					} 
				}
				setState(301);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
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
	public static class SufijoContext extends ParserRuleContext {
		public TerminalNode CORCHETE_IZQ() { return getToken(PigLatinParser.CORCHETE_IZQ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode CORCHETE_DER() { return getToken(PigLatinParser.CORCHETE_DER, 0); }
		public TerminalNode PUNTO() { return getToken(PigLatinParser.PUNTO, 0); }
		public TerminalNode IDENTIFICADOR() { return getToken(PigLatinParser.IDENTIFICADOR, 0); }
		public TerminalNode PARENTESIS_IZQ() { return getToken(PigLatinParser.PARENTESIS_IZQ, 0); }
		public TerminalNode PARENTESIS_DER() { return getToken(PigLatinParser.PARENTESIS_DER, 0); }
		public ListaArgumentosContext listaArgumentos() {
			return getRuleContext(ListaArgumentosContext.class,0);
		}
		public SufijoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sufijo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterSufijo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitSufijo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitSufijo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SufijoContext sufijo() throws RecognitionException {
		SufijoContext _localctx = new SufijoContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_sufijo);
		int _la;
		try {
			setState(320);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CORCHETE_IZQ:
				enterOuterAlt(_localctx, 1);
				{
				setState(302);
				match(CORCHETE_IZQ);
				setState(303);
				expresion(0);
				setState(304);
				match(CORCHETE_DER);
				}
				break;
			case PUNTO:
				enterOuterAlt(_localctx, 2);
				{
				setState(306);
				match(PUNTO);
				setState(307);
				match(IDENTIFICADOR);
				setState(313);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,32,_ctx) ) {
				case 1:
					{
					setState(308);
					match(PARENTESIS_IZQ);
					setState(310);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 247717805074465152L) != 0)) {
						{
						setState(309);
						listaArgumentos();
						}
					}

					setState(312);
					match(PARENTESIS_DER);
					}
					break;
				}
				}
				break;
			case PARENTESIS_IZQ:
				enterOuterAlt(_localctx, 3);
				{
				setState(315);
				match(PARENTESIS_IZQ);
				setState(317);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 247717805074465152L) != 0)) {
					{
					setState(316);
					listaArgumentos();
					}
				}

				setState(319);
				match(PARENTESIS_DER);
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
	public static class ListaArgumentosContext extends ParserRuleContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(PigLatinParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(PigLatinParser.COMA, i);
		}
		public ListaArgumentosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaArgumentos; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterListaArgumentos(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitListaArgumentos(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitListaArgumentos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaArgumentosContext listaArgumentos() throws RecognitionException {
		ListaArgumentosContext _localctx = new ListaArgumentosContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_listaArgumentos);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(322);
			expresion(0);
			setState(327);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(323);
				match(COMA);
				setState(324);
				expresion(0);
				}
				}
				setState(329);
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
	public static class ExpresionContext extends ParserRuleContext {
		public TerminalNode PARENTESIS_IZQ() { return getToken(PigLatinParser.PARENTESIS_IZQ, 0); }
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode PARENTESIS_DER() { return getToken(PigLatinParser.PARENTESIS_DER, 0); }
		public CrearObjetoContext crearObjeto() {
			return getRuleContext(CrearObjetoContext.class,0);
		}
		public AccesoContext acceso() {
			return getRuleContext(AccesoContext.class,0);
		}
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public TerminalNode NEGACION() { return getToken(PigLatinParser.NEGACION, 0); }
		public TerminalNode MENOS() { return getToken(PigLatinParser.MENOS, 0); }
		public TerminalNode MULTIPLICACION() { return getToken(PigLatinParser.MULTIPLICACION, 0); }
		public TerminalNode DIVISION() { return getToken(PigLatinParser.DIVISION, 0); }
		public TerminalNode MODULO() { return getToken(PigLatinParser.MODULO, 0); }
		public TerminalNode MAS() { return getToken(PigLatinParser.MAS, 0); }
		public TerminalNode MENOR_QUE() { return getToken(PigLatinParser.MENOR_QUE, 0); }
		public TerminalNode MAYOR_QUE() { return getToken(PigLatinParser.MAYOR_QUE, 0); }
		public TerminalNode MENOR_IGUAL() { return getToken(PigLatinParser.MENOR_IGUAL, 0); }
		public TerminalNode MAYOR_IGUAL() { return getToken(PigLatinParser.MAYOR_IGUAL, 0); }
		public TerminalNode IGUAL_IGUAL() { return getToken(PigLatinParser.IGUAL_IGUAL, 0); }
		public TerminalNode DIFERENTE() { return getToken(PigLatinParser.DIFERENTE, 0); }
		public TerminalNode Y_LOGICO() { return getToken(PigLatinParser.Y_LOGICO, 0); }
		public TerminalNode O_LOGICO() { return getToken(PigLatinParser.O_LOGICO, 0); }
		public ExpresionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expresion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterExpresion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitExpresion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitExpresion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpresionContext expresion() throws RecognitionException {
		return expresion(0);
	}

	private ExpresionContext expresion(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpresionContext _localctx = new ExpresionContext(_ctx, _parentState);
		ExpresionContext _prevctx = _localctx;
		int _startState = 54;
		enterRecursionRule(_localctx, 54, RULE_expresion, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(340);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PARENTESIS_IZQ:
				{
				setState(331);
				match(PARENTESIS_IZQ);
				setState(332);
				expresion(0);
				setState(333);
				match(PARENTESIS_DER);
				}
				break;
			case NOVUS:
				{
				setState(335);
				crearObjeto();
				}
				break;
			case IDENTIFICADOR:
				{
				setState(336);
				acceso();
				}
				break;
			case NULL:
			case VERUM:
			case FALSUS:
			case DECIMAL:
			case ENTERO:
			case CADENA:
			case CARACTER:
				{
				setState(337);
				literal();
				}
				break;
			case MENOS:
			case NEGACION:
				{
				setState(338);
				_la = _input.LA(1);
				if ( !(_la==MENOS || _la==NEGACION) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(339);
				expresion(7);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(362);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,38,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(360);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,37,_ctx) ) {
					case 1:
						{
						_localctx = new ExpresionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(342);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(343);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 481036337152L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(344);
						expresion(7);
						}
						break;
					case 2:
						{
						_localctx = new ExpresionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(345);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(346);
						_la = _input.LA(1);
						if ( !(_la==MAS || _la==MENOS) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(347);
						expresion(6);
						}
						break;
					case 3:
						{
						_localctx = new ExpresionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(348);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(349);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3623878656L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(350);
						expresion(5);
						}
						break;
					case 4:
						{
						_localctx = new ExpresionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(351);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(352);
						_la = _input.LA(1);
						if ( !(_la==IGUAL_IGUAL || _la==DIFERENTE) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(353);
						expresion(4);
						}
						break;
					case 5:
						{
						_localctx = new ExpresionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(354);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(355);
						match(Y_LOGICO);
						setState(356);
						expresion(3);
						}
						break;
					case 6:
						{
						_localctx = new ExpresionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(357);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(358);
						match(O_LOGICO);
						setState(359);
						expresion(2);
						}
						break;
					}
					} 
				}
				setState(364);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,38,_ctx);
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
	public static class LiteralContext extends ParserRuleContext {
		public TerminalNode ENTERO() { return getToken(PigLatinParser.ENTERO, 0); }
		public TerminalNode DECIMAL() { return getToken(PigLatinParser.DECIMAL, 0); }
		public TerminalNode CADENA() { return getToken(PigLatinParser.CADENA, 0); }
		public TerminalNode CARACTER() { return getToken(PigLatinParser.CARACTER, 0); }
		public TerminalNode VERUM() { return getToken(PigLatinParser.VERUM, 0); }
		public TerminalNode FALSUS() { return getToken(PigLatinParser.FALSUS, 0); }
		public TerminalNode NULL() { return getToken(PigLatinParser.NULL, 0); }
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).enterLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinParserListener ) ((PigLatinParserListener)listener).exitLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinParserVisitor ) return ((PigLatinParserVisitor<? extends T>)visitor).visitLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(365);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 103582791429570816L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
		case 27:
			return expresion_sempred((ExpresionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expresion_sempred(ExpresionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 6);
		case 1:
			return precpred(_ctx, 5);
		case 2:
			return precpred(_ctx, 4);
		case 3:
			return precpred(_ctx, 3);
		case 4:
			return precpred(_ctx, 2);
		case 5:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001=\u0170\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0001\u0000\u0005\u0000<\b\u0000\n\u0000\f\u0000"+
		"?\t\u0000\u0001\u0000\u0003\u0000B\b\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0005\u0002M\b\u0002\n\u0002\f\u0002P\t\u0002\u0001\u0002\u0001"+
		"\u0002\u0003\u0002T\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0005"+
		"\u0003Y\b\u0003\n\u0003\f\u0003\\\t\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0005\u0004a\b\u0004\n\u0004\f\u0004d\t\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0003\u0005k\b\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006r\b"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006w\b\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0003\u0006|\b\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0007\u0001\u0007\u0003\u0007\u0082\b\u0007\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0004\b\u0089\b\b\u000b\b\f\b\u008a\u0001\b"+
		"\u0001\b\u0001\b\u0003\b\u0090\b\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0005\t\u0098\b\t\n\t\f\t\u009b\t\t\u0003\t\u009d\b\t\u0001"+
		"\t\u0001\t\u0001\n\u0001\n\u0003\n\u00a3\b\n\u0001\u000b\u0001\u000b\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0003\f\u00ab\b\f\u0001\f\u0001\f\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u00be\b\r\u0001\r\u0001\r\u0003"+
		"\r\u00c2\b\r\u0001\u000e\u0001\u000e\u0005\u000e\u00c6\b\u000e\n\u000e"+
		"\f\u000e\u00c9\t\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0004\u0010"+
		"\u00d4\b\u0010\u000b\u0010\f\u0010\u00d5\u0001\u0010\u0001\u0010\u0001"+
		"\u0011\u0003\u0011\u00db\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0005\u0012\u00eb"+
		"\b\u0012\n\u0012\f\u0012\u00ee\t\u0012\u0001\u0012\u0001\u0012\u0003\u0012"+
		"\u00f2\b\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0003\u0015\u0105\b\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u0109\b"+
		"\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u010d\b\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0003"+
		"\u0016\u011c\b\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0003\u0017\u0124\b\u0017\u0003\u0017\u0126\b\u0017"+
		"\u0001\u0018\u0001\u0018\u0005\u0018\u012a\b\u0018\n\u0018\f\u0018\u012d"+
		"\t\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u0137\b\u0019\u0001\u0019\u0003"+
		"\u0019\u013a\b\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u013e\b\u0019"+
		"\u0001\u0019\u0003\u0019\u0141\b\u0019\u0001\u001a\u0001\u001a\u0001\u001a"+
		"\u0005\u001a\u0146\b\u001a\n\u001a\f\u001a\u0149\t\u001a\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0003\u001b\u0155\b\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0005\u001b\u0169"+
		"\b\u001b\n\u001b\f\u001b\u016c\t\u001b\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0000\u00016\u001d\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014"+
		"\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468\u0000\b\u0002\u0000\t\r9"+
		"9\u0001\u0000 !\u0002\u0000##))\u0001\u0000$&\u0001\u0000\"#\u0002\u0000"+
		"\u001b\u001c\u001e\u001f\u0001\u0000\u0019\u001a\u0004\u0000\b\b\u000e"+
		"\u000f4688\u018c\u0000=\u0001\u0000\u0000\u0000\u0002F\u0001\u0000\u0000"+
		"\u0000\u0004I\u0001\u0000\u0000\u0000\u0006U\u0001\u0000\u0000\u0000\b"+
		"]\u0001\u0000\u0000\u0000\nj\u0001\u0000\u0000\u0000\fl\u0001\u0000\u0000"+
		"\u0000\u000e\u0081\u0001\u0000\u0000\u0000\u0010\u0083\u0001\u0000\u0000"+
		"\u0000\u0012\u0093\u0001\u0000\u0000\u0000\u0014\u00a2\u0001\u0000\u0000"+
		"\u0000\u0016\u00a4\u0001\u0000\u0000\u0000\u0018\u00a6\u0001\u0000\u0000"+
		"\u0000\u001a\u00c1\u0001\u0000\u0000\u0000\u001c\u00c3\u0001\u0000\u0000"+
		"\u0000\u001e\u00cc\u0001\u0000\u0000\u0000 \u00d3\u0001\u0000\u0000\u0000"+
		"\"\u00da\u0001\u0000\u0000\u0000$\u00df\u0001\u0000\u0000\u0000&\u00f3"+
		"\u0001\u0000\u0000\u0000(\u00f9\u0001\u0000\u0000\u0000*\u0101\u0001\u0000"+
		"\u0000\u0000,\u011b\u0001\u0000\u0000\u0000.\u0125\u0001\u0000\u0000\u0000"+
		"0\u0127\u0001\u0000\u0000\u00002\u0140\u0001\u0000\u0000\u00004\u0142"+
		"\u0001\u0000\u0000\u00006\u0154\u0001\u0000\u0000\u00008\u016d\u0001\u0000"+
		"\u0000\u0000:<\u0003\u0002\u0001\u0000;:\u0001\u0000\u0000\u0000<?\u0001"+
		"\u0000\u0000\u0000=;\u0001\u0000\u0000\u0000=>\u0001\u0000\u0000\u0000"+
		">A\u0001\u0000\u0000\u0000?=\u0001\u0000\u0000\u0000@B\u0003\u0006\u0003"+
		"\u0000A@\u0001\u0000\u0000\u0000AB\u0001\u0000\u0000\u0000BC\u0001\u0000"+
		"\u0000\u0000CD\u0003\b\u0004\u0000DE\u0005\u0000\u0000\u0001E\u0001\u0001"+
		"\u0000\u0000\u0000FG\u0005\u0001\u0000\u0000GH\u0003\u0004\u0002\u0000"+
		"H\u0003\u0001\u0000\u0000\u0000IN\u00059\u0000\u0000JK\u00053\u0000\u0000"+
		"KM\u00059\u0000\u0000LJ\u0001\u0000\u0000\u0000MP\u0001\u0000\u0000\u0000"+
		"NL\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000OS\u0001\u0000\u0000"+
		"\u0000PN\u0001\u0000\u0000\u0000QR\u00053\u0000\u0000RT\u0005$\u0000\u0000"+
		"SQ\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000T\u0005\u0001\u0000"+
		"\u0000\u0000UV\u0005\u0002\u0000\u0000VZ\u0005\u001f\u0000\u0000WY\u0003"+
		"\n\u0005\u0000XW\u0001\u0000\u0000\u0000Y\\\u0001\u0000\u0000\u0000ZX"+
		"\u0001\u0000\u0000\u0000Z[\u0001\u0000\u0000\u0000[\u0007\u0001\u0000"+
		"\u0000\u0000\\Z\u0001\u0000\u0000\u0000]^\u0005\u0003\u0000\u0000^b\u0005"+
		"\u001f\u0000\u0000_a\u0003\u001a\r\u0000`_\u0001\u0000\u0000\u0000ad\u0001"+
		"\u0000\u0000\u0000b`\u0001\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000"+
		"ce\u0001\u0000\u0000\u0000db\u0001\u0000\u0000\u0000ef\u0005\u0004\u0000"+
		"\u0000fg\u0005+\u0000\u0000g\t\u0001\u0000\u0000\u0000hk\u0003\f\u0006"+
		"\u0000ik\u0003\u0010\b\u0000jh\u0001\u0000\u0000\u0000ji\u0001\u0000\u0000"+
		"\u0000k\u000b\u0001\u0000\u0000\u0000lm\u0005\u0005\u0000\u0000mn\u0005"+
		"9\u0000\u0000n{\u0005*\u0000\u0000oq\u0003\u0016\u000b\u0000pr\u0003\u000e"+
		"\u0007\u0000qp\u0001\u0000\u0000\u0000qr\u0001\u0000\u0000\u0000r|\u0001"+
		"\u0000\u0000\u0000sv\u0003\u0018\f\u0000tu\u0005*\u0000\u0000uw\u0005"+
		"9\u0000\u0000vt\u0001\u0000\u0000\u0000vw\u0001\u0000\u0000\u0000w|\u0001"+
		"\u0000\u0000\u0000xy\u0005\b\u0000\u0000yz\u0005*\u0000\u0000z|\u0005"+
		"9\u0000\u0000{o\u0001\u0000\u0000\u0000{s\u0001\u0000\u0000\u0000{x\u0001"+
		"\u0000\u0000\u0000|}\u0001\u0000\u0000\u0000}~\u0005+\u0000\u0000~\r\u0001"+
		"\u0000\u0000\u0000\u007f\u0082\u00036\u001b\u0000\u0080\u0082\u0003\u0012"+
		"\t\u0000\u0081\u007f\u0001\u0000\u0000\u0000\u0081\u0080\u0001\u0000\u0000"+
		"\u0000\u0082\u000f\u0001\u0000\u0000\u0000\u0083\u0084\u0005\u0006\u0000"+
		"\u0000\u0084\u0088\u00059\u0000\u0000\u0085\u0086\u00050\u0000\u0000\u0086"+
		"\u0087\u00055\u0000\u0000\u0087\u0089\u00051\u0000\u0000\u0088\u0085\u0001"+
		"\u0000\u0000\u0000\u0089\u008a\u0001\u0000\u0000\u0000\u008a\u0088\u0001"+
		"\u0000\u0000\u0000\u008a\u008b\u0001\u0000\u0000\u0000\u008b\u008c\u0001"+
		"\u0000\u0000\u0000\u008c\u008d\u0005*\u0000\u0000\u008d\u008f\u0003\u0016"+
		"\u000b\u0000\u008e\u0090\u0003\u0012\t\u0000\u008f\u008e\u0001\u0000\u0000"+
		"\u0000\u008f\u0090\u0001\u0000\u0000\u0000\u0090\u0091\u0001\u0000\u0000"+
		"\u0000\u0091\u0092\u0005+\u0000\u0000\u0092\u0011\u0001\u0000\u0000\u0000"+
		"\u0093\u009c\u0005.\u0000\u0000\u0094\u0099\u0003\u0014\n\u0000\u0095"+
		"\u0096\u00052\u0000\u0000\u0096\u0098\u0003\u0014\n\u0000\u0097\u0095"+
		"\u0001\u0000\u0000\u0000\u0098\u009b\u0001\u0000\u0000\u0000\u0099\u0097"+
		"\u0001\u0000\u0000\u0000\u0099\u009a\u0001\u0000\u0000\u0000\u009a\u009d"+
		"\u0001\u0000\u0000\u0000\u009b\u0099\u0001\u0000\u0000\u0000\u009c\u0094"+
		"\u0001\u0000\u0000\u0000\u009c\u009d\u0001\u0000\u0000\u0000\u009d\u009e"+
		"\u0001\u0000\u0000\u0000\u009e\u009f\u0005/\u0000\u0000\u009f\u0013\u0001"+
		"\u0000\u0000\u0000\u00a0\u00a3\u00036\u001b\u0000\u00a1\u00a3\u0003\u0012"+
		"\t\u0000\u00a2\u00a0\u0001\u0000\u0000\u0000\u00a2\u00a1\u0001\u0000\u0000"+
		"\u0000\u00a3\u0015\u0001\u0000\u0000\u0000\u00a4\u00a5\u0007\u0000\u0000"+
		"\u0000\u00a5\u0017\u0001\u0000\u0000\u0000\u00a6\u00a7\u0005\u0007\u0000"+
		"\u0000\u00a7\u00a8\u00059\u0000\u0000\u00a8\u00aa\u0005,\u0000\u0000\u00a9"+
		"\u00ab\u00034\u001a\u0000\u00aa\u00a9\u0001\u0000\u0000\u0000\u00aa\u00ab"+
		"\u0001\u0000\u0000\u0000\u00ab\u00ac\u0001\u0000\u0000\u0000\u00ac\u00ad"+
		"\u0005-\u0000\u0000\u00ad\u0019\u0001\u0000\u0000\u0000\u00ae\u00c2\u0003"+
		"\f\u0006\u0000\u00af\u00c2\u0003\u0010\b\u0000\u00b0\u00c2\u0003\u001e"+
		"\u000f\u0000\u00b1\u00c2\u0003 \u0010\u0000\u00b2\u00c2\u0003\"\u0011"+
		"\u0000\u00b3\u00c2\u0003$\u0012\u0000\u00b4\u00c2\u0003&\u0013\u0000\u00b5"+
		"\u00c2\u0003(\u0014\u0000\u00b6\u00c2\u0003*\u0015\u0000\u00b7\u00b8\u0005"+
		"\u0015\u0000\u0000\u00b8\u00c2\u0005+\u0000\u0000\u00b9\u00ba\u0005\u0016"+
		"\u0000\u0000\u00ba\u00c2\u0005+\u0000\u0000\u00bb\u00bd\u00030\u0018\u0000"+
		"\u00bc\u00be\u0007\u0001\u0000\u0000\u00bd\u00bc\u0001\u0000\u0000\u0000"+
		"\u00bd\u00be\u0001\u0000\u0000\u0000\u00be\u00bf\u0001\u0000\u0000\u0000"+
		"\u00bf\u00c0\u0005+\u0000\u0000\u00c0\u00c2\u0001\u0000\u0000\u0000\u00c1"+
		"\u00ae\u0001\u0000\u0000\u0000\u00c1\u00af\u0001\u0000\u0000\u0000\u00c1"+
		"\u00b0\u0001\u0000\u0000\u0000\u00c1\u00b1\u0001\u0000\u0000\u0000\u00c1"+
		"\u00b2\u0001\u0000\u0000\u0000\u00c1\u00b3\u0001\u0000\u0000\u0000\u00c1"+
		"\u00b4\u0001\u0000\u0000\u0000\u00c1\u00b5\u0001\u0000\u0000\u0000\u00c1"+
		"\u00b6\u0001\u0000\u0000\u0000\u00c1\u00b7\u0001\u0000\u0000\u0000\u00c1"+
		"\u00b9\u0001\u0000\u0000\u0000\u00c1\u00bb\u0001\u0000\u0000\u0000\u00c2"+
		"\u001b\u0001\u0000\u0000\u0000\u00c3\u00c7\u0005.\u0000\u0000\u00c4\u00c6"+
		"\u0003\u001a\r\u0000\u00c5\u00c4\u0001\u0000\u0000\u0000\u00c6\u00c9\u0001"+
		"\u0000\u0000\u0000\u00c7\u00c5\u0001\u0000\u0000\u0000\u00c7\u00c8\u0001"+
		"\u0000\u0000\u0000\u00c8\u00ca\u0001\u0000\u0000\u0000\u00c9\u00c7\u0001"+
		"\u0000\u0000\u0000\u00ca\u00cb\u0005/\u0000\u0000\u00cb\u001d\u0001\u0000"+
		"\u0000\u0000\u00cc\u00cd\u00030\u0018\u0000\u00cd\u00ce\u0005\u001d\u0000"+
		"\u0000\u00ce\u00cf\u00036\u001b\u0000\u00cf\u00d0\u0005+\u0000\u0000\u00d0"+
		"\u001f\u0001\u0000\u0000\u0000\u00d1\u00d2\u0005\u0018\u0000\u0000\u00d2"+
		"\u00d4\u00036\u001b\u0000\u00d3\u00d1\u0001\u0000\u0000\u0000\u00d4\u00d5"+
		"\u0001\u0000\u0000\u0000\u00d5\u00d3\u0001\u0000\u0000\u0000\u00d5\u00d6"+
		"\u0001\u0000\u0000\u0000\u00d6\u00d7\u0001\u0000\u0000\u0000\u00d7\u00d8"+
		"\u0005+\u0000\u0000\u00d8!\u0001\u0000\u0000\u0000\u00d9\u00db\u00030"+
		"\u0018\u0000\u00da\u00d9\u0001\u0000\u0000\u0000\u00da\u00db\u0001\u0000"+
		"\u0000\u0000\u00db\u00dc\u0001\u0000\u0000\u0000\u00dc\u00dd\u0005\u0017"+
		"\u0000\u0000\u00dd\u00de\u0005+\u0000\u0000\u00de#\u0001\u0000\u0000\u0000"+
		"\u00df\u00e0\u0005\u0010\u0000\u0000\u00e0\u00e1\u0005,\u0000\u0000\u00e1"+
		"\u00e2\u00036\u001b\u0000\u00e2\u00e3\u0005-\u0000\u0000\u00e3\u00ec\u0003"+
		"\u001c\u000e\u0000\u00e4\u00e5\u0005\u0011\u0000\u0000\u00e5\u00e6\u0005"+
		",\u0000\u0000\u00e6\u00e7\u00036\u001b\u0000\u00e7\u00e8\u0005-\u0000"+
		"\u0000\u00e8\u00e9\u0003\u001c\u000e\u0000\u00e9\u00eb\u0001\u0000\u0000"+
		"\u0000\u00ea\u00e4\u0001\u0000\u0000\u0000\u00eb\u00ee\u0001\u0000\u0000"+
		"\u0000\u00ec\u00ea\u0001\u0000\u0000\u0000\u00ec\u00ed\u0001\u0000\u0000"+
		"\u0000\u00ed\u00f1\u0001\u0000\u0000\u0000\u00ee\u00ec\u0001\u0000\u0000"+
		"\u0000\u00ef\u00f0\u0005\u0011\u0000\u0000\u00f0\u00f2\u0003\u001c\u000e"+
		"\u0000\u00f1\u00ef\u0001\u0000\u0000\u0000\u00f1\u00f2\u0001\u0000\u0000"+
		"\u0000\u00f2%\u0001\u0000\u0000\u0000\u00f3\u00f4\u0005\u0012\u0000\u0000"+
		"\u00f4\u00f5\u0005,\u0000\u0000\u00f5\u00f6\u00036\u001b\u0000\u00f6\u00f7"+
		"\u0005-\u0000\u0000\u00f7\u00f8\u0003\u001c\u000e\u0000\u00f8\'\u0001"+
		"\u0000\u0000\u0000\u00f9\u00fa\u0005\u0013\u0000\u0000\u00fa\u00fb\u0003"+
		"\u001c\u000e\u0000\u00fb\u00fc\u0005\u0012\u0000\u0000\u00fc\u00fd\u0005"+
		",\u0000\u0000\u00fd\u00fe\u00036\u001b\u0000\u00fe\u00ff\u0005-\u0000"+
		"\u0000\u00ff\u0100\u0005+\u0000\u0000\u0100)\u0001\u0000\u0000\u0000\u0101"+
		"\u0102\u0005\u0014\u0000\u0000\u0102\u0104\u0005,\u0000\u0000\u0103\u0105"+
		"\u0003,\u0016\u0000\u0104\u0103\u0001\u0000\u0000\u0000\u0104\u0105\u0001"+
		"\u0000\u0000\u0000\u0105\u0106\u0001\u0000\u0000\u0000\u0106\u0108\u0005"+
		"+\u0000\u0000\u0107\u0109\u00036\u001b\u0000\u0108\u0107\u0001\u0000\u0000"+
		"\u0000\u0108\u0109\u0001\u0000\u0000\u0000\u0109\u010a\u0001\u0000\u0000"+
		"\u0000\u010a\u010c\u0005+\u0000\u0000\u010b\u010d\u0003.\u0017\u0000\u010c"+
		"\u010b\u0001\u0000\u0000\u0000\u010c\u010d\u0001\u0000\u0000\u0000\u010d"+
		"\u010e\u0001\u0000\u0000\u0000\u010e\u010f\u0005-\u0000\u0000\u010f\u0110"+
		"\u0003\u001c\u000e\u0000\u0110+\u0001\u0000\u0000\u0000\u0111\u0112\u0005"+
		"\u0005\u0000\u0000\u0112\u0113\u00059\u0000\u0000\u0113\u0114\u0005*\u0000"+
		"\u0000\u0114\u0115\u0003\u0016\u000b\u0000\u0115\u0116\u00036\u001b\u0000"+
		"\u0116\u011c\u0001\u0000\u0000\u0000\u0117\u0118\u00030\u0018\u0000\u0118"+
		"\u0119\u0005\u001d\u0000\u0000\u0119\u011a\u00036\u001b\u0000\u011a\u011c"+
		"\u0001\u0000\u0000\u0000\u011b\u0111\u0001\u0000\u0000\u0000\u011b\u0117"+
		"\u0001\u0000\u0000\u0000\u011c-\u0001\u0000\u0000\u0000\u011d\u011e\u0003"+
		"0\u0018\u0000\u011e\u011f\u0005\u001d\u0000\u0000\u011f\u0120\u00036\u001b"+
		"\u0000\u0120\u0126\u0001\u0000\u0000\u0000\u0121\u0123\u00030\u0018\u0000"+
		"\u0122\u0124\u0007\u0001\u0000\u0000\u0123\u0122\u0001\u0000\u0000\u0000"+
		"\u0123\u0124\u0001\u0000\u0000\u0000\u0124\u0126\u0001\u0000\u0000\u0000"+
		"\u0125\u011d\u0001\u0000\u0000\u0000\u0125\u0121\u0001\u0000\u0000\u0000"+
		"\u0126/\u0001\u0000\u0000\u0000\u0127\u012b\u00059\u0000\u0000\u0128\u012a"+
		"\u00032\u0019\u0000\u0129\u0128\u0001\u0000\u0000\u0000\u012a\u012d\u0001"+
		"\u0000\u0000\u0000\u012b\u0129\u0001\u0000\u0000\u0000\u012b\u012c\u0001"+
		"\u0000\u0000\u0000\u012c1\u0001\u0000\u0000\u0000\u012d\u012b\u0001\u0000"+
		"\u0000\u0000\u012e\u012f\u00050\u0000\u0000\u012f\u0130\u00036\u001b\u0000"+
		"\u0130\u0131\u00051\u0000\u0000\u0131\u0141\u0001\u0000\u0000\u0000\u0132"+
		"\u0133\u00053\u0000\u0000\u0133\u0139\u00059\u0000\u0000\u0134\u0136\u0005"+
		",\u0000\u0000\u0135\u0137\u00034\u001a\u0000\u0136\u0135\u0001\u0000\u0000"+
		"\u0000\u0136\u0137\u0001\u0000\u0000\u0000\u0137\u0138\u0001\u0000\u0000"+
		"\u0000\u0138\u013a\u0005-\u0000\u0000\u0139\u0134\u0001\u0000\u0000\u0000"+
		"\u0139\u013a\u0001\u0000\u0000\u0000\u013a\u0141\u0001\u0000\u0000\u0000"+
		"\u013b\u013d\u0005,\u0000\u0000\u013c\u013e\u00034\u001a\u0000\u013d\u013c"+
		"\u0001\u0000\u0000\u0000\u013d\u013e\u0001\u0000\u0000\u0000\u013e\u013f"+
		"\u0001\u0000\u0000\u0000\u013f\u0141\u0005-\u0000\u0000\u0140\u012e\u0001"+
		"\u0000\u0000\u0000\u0140\u0132\u0001\u0000\u0000\u0000\u0140\u013b\u0001"+
		"\u0000\u0000\u0000\u01413\u0001\u0000\u0000\u0000\u0142\u0147\u00036\u001b"+
		"\u0000\u0143\u0144\u00052\u0000\u0000\u0144\u0146\u00036\u001b\u0000\u0145"+
		"\u0143\u0001\u0000\u0000\u0000\u0146\u0149\u0001\u0000\u0000\u0000\u0147"+
		"\u0145\u0001\u0000\u0000\u0000\u0147\u0148\u0001\u0000\u0000\u0000\u0148"+
		"5\u0001\u0000\u0000\u0000\u0149\u0147\u0001\u0000\u0000\u0000\u014a\u014b"+
		"\u0006\u001b\uffff\uffff\u0000\u014b\u014c\u0005,\u0000\u0000\u014c\u014d"+
		"\u00036\u001b\u0000\u014d\u014e\u0005-\u0000\u0000\u014e\u0155\u0001\u0000"+
		"\u0000\u0000\u014f\u0155\u0003\u0018\f\u0000\u0150\u0155\u00030\u0018"+
		"\u0000\u0151\u0155\u00038\u001c\u0000\u0152\u0153\u0007\u0002\u0000\u0000"+
		"\u0153\u0155\u00036\u001b\u0007\u0154\u014a\u0001\u0000\u0000\u0000\u0154"+
		"\u014f\u0001\u0000\u0000\u0000\u0154\u0150\u0001\u0000\u0000\u0000\u0154"+
		"\u0151\u0001\u0000\u0000\u0000\u0154\u0152\u0001\u0000\u0000\u0000\u0155"+
		"\u016a\u0001\u0000\u0000\u0000\u0156\u0157\n\u0006\u0000\u0000\u0157\u0158"+
		"\u0007\u0003\u0000\u0000\u0158\u0169\u00036\u001b\u0007\u0159\u015a\n"+
		"\u0005\u0000\u0000\u015a\u015b\u0007\u0004\u0000\u0000\u015b\u0169\u0003"+
		"6\u001b\u0006\u015c\u015d\n\u0004\u0000\u0000\u015d\u015e\u0007\u0005"+
		"\u0000\u0000\u015e\u0169\u00036\u001b\u0005\u015f\u0160\n\u0003\u0000"+
		"\u0000\u0160\u0161\u0007\u0006\u0000\u0000\u0161\u0169\u00036\u001b\u0004"+
		"\u0162\u0163\n\u0002\u0000\u0000\u0163\u0164\u0005\'\u0000\u0000\u0164"+
		"\u0169\u00036\u001b\u0003\u0165\u0166\n\u0001\u0000\u0000\u0166\u0167"+
		"\u0005(\u0000\u0000\u0167\u0169\u00036\u001b\u0002\u0168\u0156\u0001\u0000"+
		"\u0000\u0000\u0168\u0159\u0001\u0000\u0000\u0000\u0168\u015c\u0001\u0000"+
		"\u0000\u0000\u0168\u015f\u0001\u0000\u0000\u0000\u0168\u0162\u0001\u0000"+
		"\u0000\u0000\u0168\u0165\u0001\u0000\u0000\u0000\u0169\u016c\u0001\u0000"+
		"\u0000\u0000\u016a\u0168\u0001\u0000\u0000\u0000\u016a\u016b\u0001\u0000"+
		"\u0000\u0000\u016b7\u0001\u0000\u0000\u0000\u016c\u016a\u0001\u0000\u0000"+
		"\u0000\u016d\u016e\u0007\u0007\u0000\u0000\u016e9\u0001\u0000\u0000\u0000"+
		"\'=ANSZbjqv{\u0081\u008a\u008f\u0099\u009c\u00a2\u00aa\u00bd\u00c1\u00c7"+
		"\u00d5\u00da\u00ec\u00f1\u0104\u0108\u010c\u011b\u0123\u0125\u012b\u0136"+
		"\u0139\u013d\u0140\u0147\u0154\u0168\u016a";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}