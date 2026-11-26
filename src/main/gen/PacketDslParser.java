// Generated from PacketDsl.g4 by ANTLR 4.13.1
package com.xinchentechnote.packetdsl.antlr;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class PacketDslParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, CHAR=19, UINT8=20, UINT16=21, UINT32=22, UINT64=23, INT8=24, 
		INT16=25, INT32=26, INT64=27, FLOAT32=28, FLOAT64=29, DIGITS=30, STRING=31, 
		PADDING_ATTR=32, PADDING_CHAR=33, ROOT=34, PACKET=35, REPEAT=36, METADATA=37, 
		MATCH=38, COLON=39, COMMA=40, SEMICOLON=41, IDENTIFIER=42, STRING_LITERAL=43, 
		LINE_COMMENT=44, WS=45;
	public static final int
		RULE_packet = 0, RULE_optionDefinition = 1, RULE_optionDeclaration = 2, 
		RULE_packetDefinition = 3, RULE_fieldDefinitionWithAttribute = 4, RULE_fieldDefinition = 5, 
		RULE_metaDataDefinition = 6, RULE_lengthFieldDeclaration = 7, RULE_checkSumFieldDeclaration = 8, 
		RULE_fieldAttribute = 9, RULE_calculatedFromAttribute = 10, RULE_lengthOfAttribute = 11, 
		RULE_paddingAttribute = 12, RULE_tagAttribute = 13, RULE_metaDataDeclaration = 14, 
		RULE_refMetaDataDeclaration = 15, RULE_value = 16, RULE_type = 17, RULE_basicType = 18, 
		RULE_fixedString = 19, RULE_dynamicString = 20, RULE_matchFieldDeclaration = 21, 
		RULE_matchPair = 22, RULE_inerObjectDeclaration = 23, RULE_list = 24;
	private static String[] makeRuleNames() {
		return new String[] {
			"packet", "optionDefinition", "optionDeclaration", "packetDefinition", 
			"fieldDefinitionWithAttribute", "fieldDefinition", "metaDataDefinition", 
			"lengthFieldDeclaration", "checkSumFieldDeclaration", "fieldAttribute", 
			"calculatedFromAttribute", "lengthOfAttribute", "paddingAttribute", "tagAttribute", 
			"metaDataDeclaration", "refMetaDataDeclaration", "value", "type", "basicType", 
			"fixedString", "dynamicString", "matchFieldDeclaration", "matchPair", 
			"inerObjectDeclaration", "list"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'options'", "'{'", "'}'", "'='", "'@calculatedFrom('", "')'", 
			"'@lengthOf('", "'('", "'@tag('", "'true'", "'false'", "'char['", "']'", 
			"'zchar['", "'string'", "'char[]'", "'as'", "'['", "'char'", null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			"'root'", "'packet'", "'repeat'", "'MetaData'", "'match'", "':'", "','", 
			"';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, "CHAR", "UINT8", "UINT16", 
			"UINT32", "UINT64", "INT8", "INT16", "INT32", "INT64", "FLOAT32", "FLOAT64", 
			"DIGITS", "STRING", "PADDING_ATTR", "PADDING_CHAR", "ROOT", "PACKET", 
			"REPEAT", "METADATA", "MATCH", "COLON", "COMMA", "SEMICOLON", "IDENTIFIER", 
			"STRING_LITERAL", "LINE_COMMENT", "WS"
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
	public String getGrammarFileName() { return "PacketDsl.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public PacketDslParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PacketContext extends ParserRuleContext {
		public List<PacketDefinitionContext> packetDefinition() {
			return getRuleContexts(PacketDefinitionContext.class);
		}
		public PacketDefinitionContext packetDefinition(int i) {
			return getRuleContext(PacketDefinitionContext.class,i);
		}
		public List<MetaDataDefinitionContext> metaDataDefinition() {
			return getRuleContexts(MetaDataDefinitionContext.class);
		}
		public MetaDataDefinitionContext metaDataDefinition(int i) {
			return getRuleContext(MetaDataDefinitionContext.class,i);
		}
		public List<OptionDefinitionContext> optionDefinition() {
			return getRuleContexts(OptionDefinitionContext.class);
		}
		public OptionDefinitionContext optionDefinition(int i) {
			return getRuleContext(OptionDefinitionContext.class,i);
		}
		public PacketContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_packet; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterPacket(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitPacket(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitPacket(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PacketContext packet() throws RecognitionException {
		PacketContext _localctx = new PacketContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_packet);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(55);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 188978561026L) != 0)) {
				{
				setState(53);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ROOT:
				case PACKET:
					{
					setState(50);
					packetDefinition();
					}
					break;
				case METADATA:
					{
					setState(51);
					metaDataDefinition();
					}
					break;
				case T__0:
					{
					setState(52);
					optionDefinition();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(57);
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
	public static class OptionDefinitionContext extends ParserRuleContext {
		public List<OptionDeclarationContext> optionDeclaration() {
			return getRuleContexts(OptionDeclarationContext.class);
		}
		public OptionDeclarationContext optionDeclaration(int i) {
			return getRuleContext(OptionDeclarationContext.class,i);
		}
		public OptionDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_optionDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterOptionDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitOptionDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitOptionDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OptionDefinitionContext optionDefinition() throws RecognitionException {
		OptionDefinitionContext _localctx = new OptionDefinitionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_optionDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(58);
			match(T__0);
			setState(59);
			match(T__1);
			setState(63);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENTIFIER) {
				{
				{
				setState(60);
				optionDeclaration();
				}
				}
				setState(65);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(66);
			match(T__2);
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
	public static class OptionDeclarationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(PacketDslParser.IDENTIFIER, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(PacketDslParser.SEMICOLON, 0); }
		public OptionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_optionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterOptionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitOptionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitOptionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OptionDeclarationContext optionDeclaration() throws RecognitionException {
		OptionDeclarationContext _localctx = new OptionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_optionDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(68);
			match(IDENTIFIER);
			setState(69);
			match(T__3);
			setState(70);
			value();
			setState(72);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SEMICOLON) {
				{
				setState(71);
				match(SEMICOLON);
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
	public static class PacketDefinitionContext extends ParserRuleContext {
		public TerminalNode PACKET() { return getToken(PacketDslParser.PACKET, 0); }
		public TerminalNode IDENTIFIER() { return getToken(PacketDslParser.IDENTIFIER, 0); }
		public TerminalNode ROOT() { return getToken(PacketDslParser.ROOT, 0); }
		public List<FieldDefinitionWithAttributeContext> fieldDefinitionWithAttribute() {
			return getRuleContexts(FieldDefinitionWithAttributeContext.class);
		}
		public FieldDefinitionWithAttributeContext fieldDefinitionWithAttribute(int i) {
			return getRuleContext(FieldDefinitionWithAttributeContext.class,i);
		}
		public PacketDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_packetDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterPacketDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitPacketDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitPacketDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PacketDefinitionContext packetDefinition() throws RecognitionException {
		PacketDefinitionContext _localctx = new PacketDefinitionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_packetDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(75);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ROOT) {
				{
				setState(74);
				match(ROOT);
				}
			}

			setState(77);
			match(PACKET);
			setState(78);
			match(IDENTIFIER);
			setState(79);
			match(T__1);
			setState(83);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4747012199072L) != 0)) {
				{
				{
				setState(80);
				fieldDefinitionWithAttribute();
				}
				}
				setState(85);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(86);
			match(T__2);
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
	public static class FieldDefinitionWithAttributeContext extends ParserRuleContext {
		public FieldDefinitionContext fieldDefinition() {
			return getRuleContext(FieldDefinitionContext.class,0);
		}
		public List<FieldAttributeContext> fieldAttribute() {
			return getRuleContexts(FieldAttributeContext.class);
		}
		public FieldAttributeContext fieldAttribute(int i) {
			return getRuleContext(FieldAttributeContext.class,i);
		}
		public FieldDefinitionWithAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fieldDefinitionWithAttribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterFieldDefinitionWithAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitFieldDefinitionWithAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitFieldDefinitionWithAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldDefinitionWithAttributeContext fieldDefinitionWithAttribute() throws RecognitionException {
		FieldDefinitionWithAttributeContext _localctx = new FieldDefinitionWithAttributeContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_fieldDefinitionWithAttribute);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(91);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4294967968L) != 0)) {
				{
				{
				setState(88);
				fieldAttribute();
				}
				}
				setState(93);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(94);
			fieldDefinition();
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
	public static class FieldDefinitionContext extends ParserRuleContext {
		public FieldDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fieldDefinition; }
	 
		public FieldDefinitionContext() { }
		public void copyFrom(FieldDefinitionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LengthFieldContext extends FieldDefinitionContext {
		public LengthFieldDeclarationContext lengthFieldDeclaration() {
			return getRuleContext(LengthFieldDeclarationContext.class,0);
		}
		public LengthFieldContext(FieldDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterLengthField(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitLengthField(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitLengthField(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MetaFieldContext extends FieldDefinitionContext {
		public MetaDataDeclarationContext metaDataDeclaration() {
			return getRuleContext(MetaDataDeclarationContext.class,0);
		}
		public TerminalNode REPEAT() { return getToken(PacketDslParser.REPEAT, 0); }
		public MetaFieldContext(FieldDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterMetaField(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitMetaField(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitMetaField(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InerObjectFieldContext extends FieldDefinitionContext {
		public InerObjectDeclarationContext inerObjectDeclaration() {
			return getRuleContext(InerObjectDeclarationContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(PacketDslParser.COMMA, 0); }
		public TerminalNode REPEAT() { return getToken(PacketDslParser.REPEAT, 0); }
		public InerObjectFieldContext(FieldDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterInerObjectField(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitInerObjectField(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitInerObjectField(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectFieldContext extends FieldDefinitionContext {
		public Token ftype;
		public Token fname;
		public TerminalNode COMMA() { return getToken(PacketDslParser.COMMA, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(PacketDslParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(PacketDslParser.IDENTIFIER, i);
		}
		public TerminalNode REPEAT() { return getToken(PacketDslParser.REPEAT, 0); }
		public TerminalNode STRING_LITERAL() { return getToken(PacketDslParser.STRING_LITERAL, 0); }
		public ObjectFieldContext(FieldDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterObjectField(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitObjectField(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitObjectField(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CheckSumFieldContext extends FieldDefinitionContext {
		public CheckSumFieldDeclarationContext checkSumFieldDeclaration() {
			return getRuleContext(CheckSumFieldDeclarationContext.class,0);
		}
		public CheckSumFieldContext(FieldDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterCheckSumField(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitCheckSumField(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitCheckSumField(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MatchFieldContext extends FieldDefinitionContext {
		public MatchFieldDeclarationContext matchFieldDeclaration() {
			return getRuleContext(MatchFieldDeclarationContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(PacketDslParser.COMMA, 0); }
		public MatchFieldContext(FieldDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterMatchField(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitMatchField(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitMatchField(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldDefinitionContext fieldDefinition() throws RecognitionException {
		FieldDefinitionContext _localctx = new FieldDefinitionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_fieldDefinition);
		int _la;
		try {
			setState(122);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
			case 1:
				_localctx = new InerObjectFieldContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(97);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==REPEAT) {
					{
					setState(96);
					match(REPEAT);
					}
				}

				setState(99);
				inerObjectDeclaration();
				setState(100);
				match(COMMA);
				}
				break;
			case 2:
				_localctx = new MetaFieldContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(103);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==REPEAT) {
					{
					setState(102);
					match(REPEAT);
					}
				}

				setState(105);
				metaDataDeclaration();
				}
				break;
			case 3:
				_localctx = new ObjectFieldContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(107);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==REPEAT) {
					{
					setState(106);
					match(REPEAT);
					}
				}

				setState(109);
				((ObjectFieldContext)_localctx).ftype = match(IDENTIFIER);
				setState(111);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==IDENTIFIER) {
					{
					setState(110);
					((ObjectFieldContext)_localctx).fname = match(IDENTIFIER);
					}
				}

				setState(114);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==STRING_LITERAL) {
					{
					setState(113);
					match(STRING_LITERAL);
					}
				}

				setState(116);
				match(COMMA);
				}
				break;
			case 4:
				_localctx = new LengthFieldContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(117);
				lengthFieldDeclaration();
				}
				break;
			case 5:
				_localctx = new CheckSumFieldContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(118);
				checkSumFieldDeclaration();
				}
				break;
			case 6:
				_localctx = new MatchFieldContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(119);
				matchFieldDeclaration();
				setState(120);
				match(COMMA);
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
	public static class MetaDataDefinitionContext extends ParserRuleContext {
		public TerminalNode METADATA() { return getToken(PacketDslParser.METADATA, 0); }
		public TerminalNode IDENTIFIER() { return getToken(PacketDslParser.IDENTIFIER, 0); }
		public List<MetaDataDeclarationContext> metaDataDeclaration() {
			return getRuleContexts(MetaDataDeclarationContext.class);
		}
		public MetaDataDeclarationContext metaDataDeclaration(int i) {
			return getRuleContext(MetaDataDeclarationContext.class,i);
		}
		public List<RefMetaDataDeclarationContext> refMetaDataDeclaration() {
			return getRuleContexts(RefMetaDataDeclarationContext.class);
		}
		public RefMetaDataDeclarationContext refMetaDataDeclaration(int i) {
			return getRuleContext(RefMetaDataDeclarationContext.class,i);
		}
		public MetaDataDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_metaDataDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterMetaDataDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitMetaDataDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitMetaDataDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MetaDataDefinitionContext metaDataDefinition() throws RecognitionException {
		MetaDataDefinitionContext _localctx = new MetaDataDefinitionContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_metaDataDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			match(METADATA);
			setState(125);
			match(IDENTIFIER);
			setState(126);
			match(T__1);
			setState(131);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4399119847424L) != 0)) {
				{
				setState(129);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__11:
				case T__13:
				case T__14:
				case T__15:
				case CHAR:
				case UINT8:
				case UINT16:
				case UINT32:
				case UINT64:
				case INT8:
				case INT16:
				case INT32:
				case INT64:
				case FLOAT32:
				case FLOAT64:
					{
					setState(127);
					metaDataDeclaration();
					}
					break;
				case IDENTIFIER:
					{
					setState(128);
					refMetaDataDeclaration();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(133);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(134);
			match(T__2);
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
	public static class LengthFieldDeclarationContext extends ParserRuleContext {
		public Token name;
		public LengthOfAttributeContext lengthOfAttribute() {
			return getRuleContext(LengthOfAttributeContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(PacketDslParser.COMMA, 0); }
		public TerminalNode IDENTIFIER() { return getToken(PacketDslParser.IDENTIFIER, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode STRING_LITERAL() { return getToken(PacketDslParser.STRING_LITERAL, 0); }
		public LengthFieldDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lengthFieldDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterLengthFieldDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitLengthFieldDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitLengthFieldDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LengthFieldDeclarationContext lengthFieldDeclaration() throws RecognitionException {
		LengthFieldDeclarationContext _localctx = new LengthFieldDeclarationContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_lengthFieldDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(137);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1073336320L) != 0)) {
				{
				setState(136);
				type();
				}
			}

			setState(139);
			((LengthFieldDeclarationContext)_localctx).name = match(IDENTIFIER);
			setState(140);
			lengthOfAttribute();
			setState(142);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==STRING_LITERAL) {
				{
				setState(141);
				match(STRING_LITERAL);
				}
			}

			setState(144);
			match(COMMA);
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
	public static class CheckSumFieldDeclarationContext extends ParserRuleContext {
		public Token name;
		public CalculatedFromAttributeContext calculatedFromAttribute() {
			return getRuleContext(CalculatedFromAttributeContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(PacketDslParser.COMMA, 0); }
		public TerminalNode IDENTIFIER() { return getToken(PacketDslParser.IDENTIFIER, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode STRING_LITERAL() { return getToken(PacketDslParser.STRING_LITERAL, 0); }
		public CheckSumFieldDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_checkSumFieldDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterCheckSumFieldDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitCheckSumFieldDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitCheckSumFieldDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CheckSumFieldDeclarationContext checkSumFieldDeclaration() throws RecognitionException {
		CheckSumFieldDeclarationContext _localctx = new CheckSumFieldDeclarationContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_checkSumFieldDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(147);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1073336320L) != 0)) {
				{
				setState(146);
				type();
				}
			}

			setState(149);
			((CheckSumFieldDeclarationContext)_localctx).name = match(IDENTIFIER);
			setState(150);
			calculatedFromAttribute();
			setState(152);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==STRING_LITERAL) {
				{
				setState(151);
				match(STRING_LITERAL);
				}
			}

			setState(154);
			match(COMMA);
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
	public static class FieldAttributeContext extends ParserRuleContext {
		public LengthOfAttributeContext lengthOfAttribute() {
			return getRuleContext(LengthOfAttributeContext.class,0);
		}
		public CalculatedFromAttributeContext calculatedFromAttribute() {
			return getRuleContext(CalculatedFromAttributeContext.class,0);
		}
		public TagAttributeContext tagAttribute() {
			return getRuleContext(TagAttributeContext.class,0);
		}
		public PaddingAttributeContext paddingAttribute() {
			return getRuleContext(PaddingAttributeContext.class,0);
		}
		public FieldAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fieldAttribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterFieldAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitFieldAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitFieldAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldAttributeContext fieldAttribute() throws RecognitionException {
		FieldAttributeContext _localctx = new FieldAttributeContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_fieldAttribute);
		try {
			setState(160);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__6:
				enterOuterAlt(_localctx, 1);
				{
				setState(156);
				lengthOfAttribute();
				}
				break;
			case T__4:
				enterOuterAlt(_localctx, 2);
				{
				setState(157);
				calculatedFromAttribute();
				}
				break;
			case T__8:
				enterOuterAlt(_localctx, 3);
				{
				setState(158);
				tagAttribute();
				}
				break;
			case PADDING_ATTR:
				enterOuterAlt(_localctx, 4);
				{
				setState(159);
				paddingAttribute();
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
	public static class CalculatedFromAttributeContext extends ParserRuleContext {
		public Token from;
		public TerminalNode STRING() { return getToken(PacketDslParser.STRING, 0); }
		public CalculatedFromAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_calculatedFromAttribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterCalculatedFromAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitCalculatedFromAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitCalculatedFromAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CalculatedFromAttributeContext calculatedFromAttribute() throws RecognitionException {
		CalculatedFromAttributeContext _localctx = new CalculatedFromAttributeContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_calculatedFromAttribute);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(162);
			match(T__4);
			setState(163);
			((CalculatedFromAttributeContext)_localctx).from = match(STRING);
			setState(164);
			match(T__5);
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
	public static class LengthOfAttributeContext extends ParserRuleContext {
		public Token from;
		public TerminalNode IDENTIFIER() { return getToken(PacketDslParser.IDENTIFIER, 0); }
		public LengthOfAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lengthOfAttribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterLengthOfAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitLengthOfAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitLengthOfAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LengthOfAttributeContext lengthOfAttribute() throws RecognitionException {
		LengthOfAttributeContext _localctx = new LengthOfAttributeContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_lengthOfAttribute);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(166);
			match(T__6);
			setState(167);
			((LengthOfAttributeContext)_localctx).from = match(IDENTIFIER);
			setState(168);
			match(T__5);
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
	public static class PaddingAttributeContext extends ParserRuleContext {
		public Token padding;
		public TerminalNode PADDING_ATTR() { return getToken(PacketDslParser.PADDING_ATTR, 0); }
		public TerminalNode PADDING_CHAR() { return getToken(PacketDslParser.PADDING_CHAR, 0); }
		public PaddingAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paddingAttribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterPaddingAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitPaddingAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitPaddingAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PaddingAttributeContext paddingAttribute() throws RecognitionException {
		PaddingAttributeContext _localctx = new PaddingAttributeContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_paddingAttribute);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(170);
			match(PADDING_ATTR);
			setState(171);
			match(T__7);
			setState(172);
			((PaddingAttributeContext)_localctx).padding = match(PADDING_CHAR);
			setState(173);
			match(T__5);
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
	public static class TagAttributeContext extends ParserRuleContext {
		public TerminalNode DIGITS() { return getToken(PacketDslParser.DIGITS, 0); }
		public TagAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tagAttribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterTagAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitTagAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitTagAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TagAttributeContext tagAttribute() throws RecognitionException {
		TagAttributeContext _localctx = new TagAttributeContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_tagAttribute);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(175);
			match(T__8);
			setState(176);
			match(DIGITS);
			setState(177);
			match(T__5);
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
	public static class MetaDataDeclarationContext extends ParserRuleContext {
		public Token name;
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(PacketDslParser.COMMA, 0); }
		public TerminalNode IDENTIFIER() { return getToken(PacketDslParser.IDENTIFIER, 0); }
		public TerminalNode STRING_LITERAL() { return getToken(PacketDslParser.STRING_LITERAL, 0); }
		public MetaDataDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_metaDataDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterMetaDataDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitMetaDataDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitMetaDataDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MetaDataDeclarationContext metaDataDeclaration() throws RecognitionException {
		MetaDataDeclarationContext _localctx = new MetaDataDeclarationContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_metaDataDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(179);
			type();
			setState(180);
			((MetaDataDeclarationContext)_localctx).name = match(IDENTIFIER);
			setState(182);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==STRING_LITERAL) {
				{
				setState(181);
				match(STRING_LITERAL);
				}
			}

			setState(184);
			match(COMMA);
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
	public static class RefMetaDataDeclarationContext extends ParserRuleContext {
		public Token typ;
		public Token name;
		public TerminalNode COMMA() { return getToken(PacketDslParser.COMMA, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(PacketDslParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(PacketDslParser.IDENTIFIER, i);
		}
		public TerminalNode STRING_LITERAL() { return getToken(PacketDslParser.STRING_LITERAL, 0); }
		public RefMetaDataDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_refMetaDataDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterRefMetaDataDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitRefMetaDataDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitRefMetaDataDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RefMetaDataDeclarationContext refMetaDataDeclaration() throws RecognitionException {
		RefMetaDataDeclarationContext _localctx = new RefMetaDataDeclarationContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_refMetaDataDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(186);
			((RefMetaDataDeclarationContext)_localctx).typ = match(IDENTIFIER);
			setState(187);
			((RefMetaDataDeclarationContext)_localctx).name = match(IDENTIFIER);
			setState(189);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==STRING_LITERAL) {
				{
				setState(188);
				match(STRING_LITERAL);
				}
			}

			setState(191);
			match(COMMA);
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
	public static class ValueContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode STRING() { return getToken(PacketDslParser.STRING, 0); }
		public TerminalNode DIGITS() { return getToken(PacketDslParser.DIGITS, 0); }
		public TerminalNode PADDING_CHAR() { return getToken(PacketDslParser.PADDING_CHAR, 0); }
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_value);
		try {
			setState(199);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__11:
			case T__13:
			case T__14:
			case T__15:
			case CHAR:
			case UINT8:
			case UINT16:
			case UINT32:
			case UINT64:
			case INT8:
			case INT16:
			case INT32:
			case INT64:
			case FLOAT32:
			case FLOAT64:
				enterOuterAlt(_localctx, 1);
				{
				setState(193);
				type();
				}
				break;
			case STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(194);
				match(STRING);
				}
				break;
			case DIGITS:
				enterOuterAlt(_localctx, 3);
				{
				setState(195);
				match(DIGITS);
				}
				break;
			case PADDING_CHAR:
				enterOuterAlt(_localctx, 4);
				{
				setState(196);
				match(PADDING_CHAR);
				}
				break;
			case T__9:
				enterOuterAlt(_localctx, 5);
				{
				setState(197);
				match(T__9);
				}
				break;
			case T__10:
				enterOuterAlt(_localctx, 6);
				{
				setState(198);
				match(T__10);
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
	public static class TypeContext extends ParserRuleContext {
		public BasicTypeContext basicType() {
			return getRuleContext(BasicTypeContext.class,0);
		}
		public FixedStringContext fixedString() {
			return getRuleContext(FixedStringContext.class,0);
		}
		public DynamicStringContext dynamicString() {
			return getRuleContext(DynamicStringContext.class,0);
		}
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_type);
		try {
			setState(204);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CHAR:
			case UINT8:
			case UINT16:
			case UINT32:
			case UINT64:
			case INT8:
			case INT16:
			case INT32:
			case INT64:
			case FLOAT32:
			case FLOAT64:
				enterOuterAlt(_localctx, 1);
				{
				setState(201);
				basicType();
				}
				break;
			case T__11:
			case T__13:
				enterOuterAlt(_localctx, 2);
				{
				setState(202);
				fixedString();
				}
				break;
			case T__14:
			case T__15:
				enterOuterAlt(_localctx, 3);
				{
				setState(203);
				dynamicString();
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
	public static class BasicTypeContext extends ParserRuleContext {
		public TerminalNode CHAR() { return getToken(PacketDslParser.CHAR, 0); }
		public TerminalNode UINT8() { return getToken(PacketDslParser.UINT8, 0); }
		public TerminalNode UINT16() { return getToken(PacketDslParser.UINT16, 0); }
		public TerminalNode UINT32() { return getToken(PacketDslParser.UINT32, 0); }
		public TerminalNode UINT64() { return getToken(PacketDslParser.UINT64, 0); }
		public TerminalNode INT8() { return getToken(PacketDslParser.INT8, 0); }
		public TerminalNode INT16() { return getToken(PacketDslParser.INT16, 0); }
		public TerminalNode INT32() { return getToken(PacketDslParser.INT32, 0); }
		public TerminalNode INT64() { return getToken(PacketDslParser.INT64, 0); }
		public TerminalNode FLOAT32() { return getToken(PacketDslParser.FLOAT32, 0); }
		public TerminalNode FLOAT64() { return getToken(PacketDslParser.FLOAT64, 0); }
		public BasicTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_basicType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterBasicType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitBasicType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitBasicType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BasicTypeContext basicType() throws RecognitionException {
		BasicTypeContext _localctx = new BasicTypeContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_basicType);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(206);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1073217536L) != 0)) ) {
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
	public static class FixedStringContext extends ParserRuleContext {
		public TerminalNode DIGITS() { return getToken(PacketDslParser.DIGITS, 0); }
		public FixedStringContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fixedString; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterFixedString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitFixedString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitFixedString(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FixedStringContext fixedString() throws RecognitionException {
		FixedStringContext _localctx = new FixedStringContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_fixedString);
		try {
			setState(214);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__11:
				enterOuterAlt(_localctx, 1);
				{
				setState(208);
				match(T__11);
				setState(209);
				match(DIGITS);
				setState(210);
				match(T__12);
				}
				break;
			case T__13:
				enterOuterAlt(_localctx, 2);
				{
				setState(211);
				match(T__13);
				setState(212);
				match(DIGITS);
				setState(213);
				match(T__12);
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
	public static class DynamicStringContext extends ParserRuleContext {
		public DynamicStringContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dynamicString; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterDynamicString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitDynamicString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitDynamicString(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DynamicStringContext dynamicString() throws RecognitionException {
		DynamicStringContext _localctx = new DynamicStringContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_dynamicString);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(216);
			_la = _input.LA(1);
			if ( !(_la==T__14 || _la==T__15) ) {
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
	public static class MatchFieldDeclarationContext extends ParserRuleContext {
		public Token matchKey;
		public Token matchName;
		public TerminalNode MATCH() { return getToken(PacketDslParser.MATCH, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(PacketDslParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(PacketDslParser.IDENTIFIER, i);
		}
		public List<MatchPairContext> matchPair() {
			return getRuleContexts(MatchPairContext.class);
		}
		public MatchPairContext matchPair(int i) {
			return getRuleContext(MatchPairContext.class,i);
		}
		public MatchFieldDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_matchFieldDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterMatchFieldDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitMatchFieldDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitMatchFieldDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MatchFieldDeclarationContext matchFieldDeclaration() throws RecognitionException {
		MatchFieldDeclarationContext _localctx = new MatchFieldDeclarationContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_matchFieldDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(218);
			match(MATCH);
			setState(219);
			((MatchFieldDeclarationContext)_localctx).matchKey = match(IDENTIFIER);
			setState(220);
			match(T__16);
			setState(221);
			((MatchFieldDeclarationContext)_localctx).matchName = match(IDENTIFIER);
			setState(222);
			match(T__1);
			setState(224); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(223);
				matchPair();
				}
				}
				setState(226); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 3221487616L) != 0) );
			setState(228);
			match(T__2);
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
	public static class MatchPairContext extends ParserRuleContext {
		public TerminalNode COLON() { return getToken(PacketDslParser.COLON, 0); }
		public TerminalNode IDENTIFIER() { return getToken(PacketDslParser.IDENTIFIER, 0); }
		public TerminalNode DIGITS() { return getToken(PacketDslParser.DIGITS, 0); }
		public TerminalNode STRING() { return getToken(PacketDslParser.STRING, 0); }
		public ListContext list() {
			return getRuleContext(ListContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(PacketDslParser.COMMA, 0); }
		public MatchPairContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_matchPair; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterMatchPair(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitMatchPair(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitMatchPair(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MatchPairContext matchPair() throws RecognitionException {
		MatchPairContext _localctx = new MatchPairContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_matchPair);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(233);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DIGITS:
				{
				setState(230);
				match(DIGITS);
				}
				break;
			case STRING:
				{
				setState(231);
				match(STRING);
				}
				break;
			case T__17:
				{
				setState(232);
				list();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(235);
			match(COLON);
			setState(236);
			match(IDENTIFIER);
			setState(238);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(237);
				match(COMMA);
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
	public static class InerObjectDeclarationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(PacketDslParser.IDENTIFIER, 0); }
		public List<FieldDefinitionContext> fieldDefinition() {
			return getRuleContexts(FieldDefinitionContext.class);
		}
		public FieldDefinitionContext fieldDefinition(int i) {
			return getRuleContext(FieldDefinitionContext.class,i);
		}
		public InerObjectDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inerObjectDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterInerObjectDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitInerObjectDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitInerObjectDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InerObjectDeclarationContext inerObjectDeclaration() throws RecognitionException {
		InerObjectDeclarationContext _localctx = new InerObjectDeclarationContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_inerObjectDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(240);
			match(IDENTIFIER);
			{
			setState(241);
			match(T__1);
			setState(243); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(242);
				fieldDefinition();
				}
				}
				setState(245); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 4742717231104L) != 0) );
			setState(247);
			match(T__2);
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
	public static class ListContext extends ParserRuleContext {
		public List<TerminalNode> DIGITS() { return getTokens(PacketDslParser.DIGITS); }
		public TerminalNode DIGITS(int i) {
			return getToken(PacketDslParser.DIGITS, i);
		}
		public List<TerminalNode> STRING() { return getTokens(PacketDslParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(PacketDslParser.STRING, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(PacketDslParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(PacketDslParser.COMMA, i);
		}
		public ListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).enterList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PacketDslListener ) ((PacketDslListener)listener).exitList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PacketDslVisitor ) return ((PacketDslVisitor<? extends T>)visitor).visitList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListContext list() throws RecognitionException {
		ListContext _localctx = new ListContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(249);
			match(T__17);
			setState(250);
			_la = _input.LA(1);
			if ( !(_la==DIGITS || _la==STRING) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(255);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(251);
				match(COMMA);
				setState(252);
				_la = _input.LA(1);
				if ( !(_la==DIGITS || _la==STRING) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(257);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(258);
			match(T__12);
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

	public static final String _serializedATN =
		"\u0004\u0001-\u0105\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u00006\b\u0000\n\u0000\f\u0000"+
		"9\t\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001>\b\u0001\n\u0001"+
		"\f\u0001A\t\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0003\u0002I\b\u0002\u0001\u0003\u0003\u0003L\b\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003R\b\u0003"+
		"\n\u0003\f\u0003U\t\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0005\u0004"+
		"Z\b\u0004\n\u0004\f\u0004]\t\u0004\u0001\u0004\u0001\u0004\u0001\u0005"+
		"\u0003\u0005b\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0003\u0005h\b\u0005\u0001\u0005\u0001\u0005\u0003\u0005l\b\u0005\u0001"+
		"\u0005\u0001\u0005\u0003\u0005p\b\u0005\u0001\u0005\u0003\u0005s\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0003\u0005{\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0005\u0006\u0082\b\u0006\n\u0006\f\u0006\u0085\t\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0007\u0003\u0007\u008a\b\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0003\u0007\u008f\b\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\b\u0003\b\u0094\b\b\u0001\b\u0001\b\u0001\b\u0003\b\u0099\b\b\u0001\b"+
		"\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00a1\b\t\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00b7\b\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u00be\b\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0003\u0010\u00c8\b\u0010\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0003\u0011\u00cd\b\u0011\u0001\u0012\u0001\u0012\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u00d7"+
		"\b\u0013\u0001\u0014\u0001\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0004\u0015\u00e1\b\u0015\u000b\u0015\f"+
		"\u0015\u00e2\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0003\u0016\u00ea\b\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0003\u0016"+
		"\u00ef\b\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0004\u0017\u00f4\b"+
		"\u0017\u000b\u0017\f\u0017\u00f5\u0001\u0017\u0001\u0017\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0005\u0018\u00fe\b\u0018\n\u0018\f\u0018"+
		"\u0101\t\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0000\u0000\u0019\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c"+
		"\u001e \"$&(*,.0\u0000\u0003\u0001\u0000\u0013\u001d\u0001\u0000\u000f"+
		"\u0010\u0001\u0000\u001e\u001f\u0116\u00007\u0001\u0000\u0000\u0000\u0002"+
		":\u0001\u0000\u0000\u0000\u0004D\u0001\u0000\u0000\u0000\u0006K\u0001"+
		"\u0000\u0000\u0000\b[\u0001\u0000\u0000\u0000\nz\u0001\u0000\u0000\u0000"+
		"\f|\u0001\u0000\u0000\u0000\u000e\u0089\u0001\u0000\u0000\u0000\u0010"+
		"\u0093\u0001\u0000\u0000\u0000\u0012\u00a0\u0001\u0000\u0000\u0000\u0014"+
		"\u00a2\u0001\u0000\u0000\u0000\u0016\u00a6\u0001\u0000\u0000\u0000\u0018"+
		"\u00aa\u0001\u0000\u0000\u0000\u001a\u00af\u0001\u0000\u0000\u0000\u001c"+
		"\u00b3\u0001\u0000\u0000\u0000\u001e\u00ba\u0001\u0000\u0000\u0000 \u00c7"+
		"\u0001\u0000\u0000\u0000\"\u00cc\u0001\u0000\u0000\u0000$\u00ce\u0001"+
		"\u0000\u0000\u0000&\u00d6\u0001\u0000\u0000\u0000(\u00d8\u0001\u0000\u0000"+
		"\u0000*\u00da\u0001\u0000\u0000\u0000,\u00e9\u0001\u0000\u0000\u0000."+
		"\u00f0\u0001\u0000\u0000\u00000\u00f9\u0001\u0000\u0000\u000026\u0003"+
		"\u0006\u0003\u000036\u0003\f\u0006\u000046\u0003\u0002\u0001\u000052\u0001"+
		"\u0000\u0000\u000053\u0001\u0000\u0000\u000054\u0001\u0000\u0000\u0000"+
		"69\u0001\u0000\u0000\u000075\u0001\u0000\u0000\u000078\u0001\u0000\u0000"+
		"\u00008\u0001\u0001\u0000\u0000\u000097\u0001\u0000\u0000\u0000:;\u0005"+
		"\u0001\u0000\u0000;?\u0005\u0002\u0000\u0000<>\u0003\u0004\u0002\u0000"+
		"=<\u0001\u0000\u0000\u0000>A\u0001\u0000\u0000\u0000?=\u0001\u0000\u0000"+
		"\u0000?@\u0001\u0000\u0000\u0000@B\u0001\u0000\u0000\u0000A?\u0001\u0000"+
		"\u0000\u0000BC\u0005\u0003\u0000\u0000C\u0003\u0001\u0000\u0000\u0000"+
		"DE\u0005*\u0000\u0000EF\u0005\u0004\u0000\u0000FH\u0003 \u0010\u0000G"+
		"I\u0005)\u0000\u0000HG\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000\u0000"+
		"I\u0005\u0001\u0000\u0000\u0000JL\u0005\"\u0000\u0000KJ\u0001\u0000\u0000"+
		"\u0000KL\u0001\u0000\u0000\u0000LM\u0001\u0000\u0000\u0000MN\u0005#\u0000"+
		"\u0000NO\u0005*\u0000\u0000OS\u0005\u0002\u0000\u0000PR\u0003\b\u0004"+
		"\u0000QP\u0001\u0000\u0000\u0000RU\u0001\u0000\u0000\u0000SQ\u0001\u0000"+
		"\u0000\u0000ST\u0001\u0000\u0000\u0000TV\u0001\u0000\u0000\u0000US\u0001"+
		"\u0000\u0000\u0000VW\u0005\u0003\u0000\u0000W\u0007\u0001\u0000\u0000"+
		"\u0000XZ\u0003\u0012\t\u0000YX\u0001\u0000\u0000\u0000Z]\u0001\u0000\u0000"+
		"\u0000[Y\u0001\u0000\u0000\u0000[\\\u0001\u0000\u0000\u0000\\^\u0001\u0000"+
		"\u0000\u0000][\u0001\u0000\u0000\u0000^_\u0003\n\u0005\u0000_\t\u0001"+
		"\u0000\u0000\u0000`b\u0005$\u0000\u0000a`\u0001\u0000\u0000\u0000ab\u0001"+
		"\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000cd\u0003.\u0017\u0000de\u0005"+
		"(\u0000\u0000e{\u0001\u0000\u0000\u0000fh\u0005$\u0000\u0000gf\u0001\u0000"+
		"\u0000\u0000gh\u0001\u0000\u0000\u0000hi\u0001\u0000\u0000\u0000i{\u0003"+
		"\u001c\u000e\u0000jl\u0005$\u0000\u0000kj\u0001\u0000\u0000\u0000kl\u0001"+
		"\u0000\u0000\u0000lm\u0001\u0000\u0000\u0000mo\u0005*\u0000\u0000np\u0005"+
		"*\u0000\u0000on\u0001\u0000\u0000\u0000op\u0001\u0000\u0000\u0000pr\u0001"+
		"\u0000\u0000\u0000qs\u0005+\u0000\u0000rq\u0001\u0000\u0000\u0000rs\u0001"+
		"\u0000\u0000\u0000st\u0001\u0000\u0000\u0000t{\u0005(\u0000\u0000u{\u0003"+
		"\u000e\u0007\u0000v{\u0003\u0010\b\u0000wx\u0003*\u0015\u0000xy\u0005"+
		"(\u0000\u0000y{\u0001\u0000\u0000\u0000za\u0001\u0000\u0000\u0000zg\u0001"+
		"\u0000\u0000\u0000zk\u0001\u0000\u0000\u0000zu\u0001\u0000\u0000\u0000"+
		"zv\u0001\u0000\u0000\u0000zw\u0001\u0000\u0000\u0000{\u000b\u0001\u0000"+
		"\u0000\u0000|}\u0005%\u0000\u0000}~\u0005*\u0000\u0000~\u0083\u0005\u0002"+
		"\u0000\u0000\u007f\u0082\u0003\u001c\u000e\u0000\u0080\u0082\u0003\u001e"+
		"\u000f\u0000\u0081\u007f\u0001\u0000\u0000\u0000\u0081\u0080\u0001\u0000"+
		"\u0000\u0000\u0082\u0085\u0001\u0000\u0000\u0000\u0083\u0081\u0001\u0000"+
		"\u0000\u0000\u0083\u0084\u0001\u0000\u0000\u0000\u0084\u0086\u0001\u0000"+
		"\u0000\u0000\u0085\u0083\u0001\u0000\u0000\u0000\u0086\u0087\u0005\u0003"+
		"\u0000\u0000\u0087\r\u0001\u0000\u0000\u0000\u0088\u008a\u0003\"\u0011"+
		"\u0000\u0089\u0088\u0001\u0000\u0000\u0000\u0089\u008a\u0001\u0000\u0000"+
		"\u0000\u008a\u008b\u0001\u0000\u0000\u0000\u008b\u008c\u0005*\u0000\u0000"+
		"\u008c\u008e\u0003\u0016\u000b\u0000\u008d\u008f\u0005+\u0000\u0000\u008e"+
		"\u008d\u0001\u0000\u0000\u0000\u008e\u008f\u0001\u0000\u0000\u0000\u008f"+
		"\u0090\u0001\u0000\u0000\u0000\u0090\u0091\u0005(\u0000\u0000\u0091\u000f"+
		"\u0001\u0000\u0000\u0000\u0092\u0094\u0003\"\u0011\u0000\u0093\u0092\u0001"+
		"\u0000\u0000\u0000\u0093\u0094\u0001\u0000\u0000\u0000\u0094\u0095\u0001"+
		"\u0000\u0000\u0000\u0095\u0096\u0005*\u0000\u0000\u0096\u0098\u0003\u0014"+
		"\n\u0000\u0097\u0099\u0005+\u0000\u0000\u0098\u0097\u0001\u0000\u0000"+
		"\u0000\u0098\u0099\u0001\u0000\u0000\u0000\u0099\u009a\u0001\u0000\u0000"+
		"\u0000\u009a\u009b\u0005(\u0000\u0000\u009b\u0011\u0001\u0000\u0000\u0000"+
		"\u009c\u00a1\u0003\u0016\u000b\u0000\u009d\u00a1\u0003\u0014\n\u0000\u009e"+
		"\u00a1\u0003\u001a\r\u0000\u009f\u00a1\u0003\u0018\f\u0000\u00a0\u009c"+
		"\u0001\u0000\u0000\u0000\u00a0\u009d\u0001\u0000\u0000\u0000\u00a0\u009e"+
		"\u0001\u0000\u0000\u0000\u00a0\u009f\u0001\u0000\u0000\u0000\u00a1\u0013"+
		"\u0001\u0000\u0000\u0000\u00a2\u00a3\u0005\u0005\u0000\u0000\u00a3\u00a4"+
		"\u0005\u001f\u0000\u0000\u00a4\u00a5\u0005\u0006\u0000\u0000\u00a5\u0015"+
		"\u0001\u0000\u0000\u0000\u00a6\u00a7\u0005\u0007\u0000\u0000\u00a7\u00a8"+
		"\u0005*\u0000\u0000\u00a8\u00a9\u0005\u0006\u0000\u0000\u00a9\u0017\u0001"+
		"\u0000\u0000\u0000\u00aa\u00ab\u0005 \u0000\u0000\u00ab\u00ac\u0005\b"+
		"\u0000\u0000\u00ac\u00ad\u0005!\u0000\u0000\u00ad\u00ae\u0005\u0006\u0000"+
		"\u0000\u00ae\u0019\u0001\u0000\u0000\u0000\u00af\u00b0\u0005\t\u0000\u0000"+
		"\u00b0\u00b1\u0005\u001e\u0000\u0000\u00b1\u00b2\u0005\u0006\u0000\u0000"+
		"\u00b2\u001b\u0001\u0000\u0000\u0000\u00b3\u00b4\u0003\"\u0011\u0000\u00b4"+
		"\u00b6\u0005*\u0000\u0000\u00b5\u00b7\u0005+\u0000\u0000\u00b6\u00b5\u0001"+
		"\u0000\u0000\u0000\u00b6\u00b7\u0001\u0000\u0000\u0000\u00b7\u00b8\u0001"+
		"\u0000\u0000\u0000\u00b8\u00b9\u0005(\u0000\u0000\u00b9\u001d\u0001\u0000"+
		"\u0000\u0000\u00ba\u00bb\u0005*\u0000\u0000\u00bb\u00bd\u0005*\u0000\u0000"+
		"\u00bc\u00be\u0005+\u0000\u0000\u00bd\u00bc\u0001\u0000\u0000\u0000\u00bd"+
		"\u00be\u0001\u0000\u0000\u0000\u00be\u00bf\u0001\u0000\u0000\u0000\u00bf"+
		"\u00c0\u0005(\u0000\u0000\u00c0\u001f\u0001\u0000\u0000\u0000\u00c1\u00c8"+
		"\u0003\"\u0011\u0000\u00c2\u00c8\u0005\u001f\u0000\u0000\u00c3\u00c8\u0005"+
		"\u001e\u0000\u0000\u00c4\u00c8\u0005!\u0000\u0000\u00c5\u00c8\u0005\n"+
		"\u0000\u0000\u00c6\u00c8\u0005\u000b\u0000\u0000\u00c7\u00c1\u0001\u0000"+
		"\u0000\u0000\u00c7\u00c2\u0001\u0000\u0000\u0000\u00c7\u00c3\u0001\u0000"+
		"\u0000\u0000\u00c7\u00c4\u0001\u0000\u0000\u0000\u00c7\u00c5\u0001\u0000"+
		"\u0000\u0000\u00c7\u00c6\u0001\u0000\u0000\u0000\u00c8!\u0001\u0000\u0000"+
		"\u0000\u00c9\u00cd\u0003$\u0012\u0000\u00ca\u00cd\u0003&\u0013\u0000\u00cb"+
		"\u00cd\u0003(\u0014\u0000\u00cc\u00c9\u0001\u0000\u0000\u0000\u00cc\u00ca"+
		"\u0001\u0000\u0000\u0000\u00cc\u00cb\u0001\u0000\u0000\u0000\u00cd#\u0001"+
		"\u0000\u0000\u0000\u00ce\u00cf\u0007\u0000\u0000\u0000\u00cf%\u0001\u0000"+
		"\u0000\u0000\u00d0\u00d1\u0005\f\u0000\u0000\u00d1\u00d2\u0005\u001e\u0000"+
		"\u0000\u00d2\u00d7\u0005\r\u0000\u0000\u00d3\u00d4\u0005\u000e\u0000\u0000"+
		"\u00d4\u00d5\u0005\u001e\u0000\u0000\u00d5\u00d7\u0005\r\u0000\u0000\u00d6"+
		"\u00d0\u0001\u0000\u0000\u0000\u00d6\u00d3\u0001\u0000\u0000\u0000\u00d7"+
		"\'\u0001\u0000\u0000\u0000\u00d8\u00d9\u0007\u0001\u0000\u0000\u00d9)"+
		"\u0001\u0000\u0000\u0000\u00da\u00db\u0005&\u0000\u0000\u00db\u00dc\u0005"+
		"*\u0000\u0000\u00dc\u00dd\u0005\u0011\u0000\u0000\u00dd\u00de\u0005*\u0000"+
		"\u0000\u00de\u00e0\u0005\u0002\u0000\u0000\u00df\u00e1\u0003,\u0016\u0000"+
		"\u00e0\u00df\u0001\u0000\u0000\u0000\u00e1\u00e2\u0001\u0000\u0000\u0000"+
		"\u00e2\u00e0\u0001\u0000\u0000\u0000\u00e2\u00e3\u0001\u0000\u0000\u0000"+
		"\u00e3\u00e4\u0001\u0000\u0000\u0000\u00e4\u00e5\u0005\u0003\u0000\u0000"+
		"\u00e5+\u0001\u0000\u0000\u0000\u00e6\u00ea\u0005\u001e\u0000\u0000\u00e7"+
		"\u00ea\u0005\u001f\u0000\u0000\u00e8\u00ea\u00030\u0018\u0000\u00e9\u00e6"+
		"\u0001\u0000\u0000\u0000\u00e9\u00e7\u0001\u0000\u0000\u0000\u00e9\u00e8"+
		"\u0001\u0000\u0000\u0000\u00ea\u00eb\u0001\u0000\u0000\u0000\u00eb\u00ec"+
		"\u0005\'\u0000\u0000\u00ec\u00ee\u0005*\u0000\u0000\u00ed\u00ef\u0005"+
		"(\u0000\u0000\u00ee\u00ed\u0001\u0000\u0000\u0000\u00ee\u00ef\u0001\u0000"+
		"\u0000\u0000\u00ef-\u0001\u0000\u0000\u0000\u00f0\u00f1\u0005*\u0000\u0000"+
		"\u00f1\u00f3\u0005\u0002\u0000\u0000\u00f2\u00f4\u0003\n\u0005\u0000\u00f3"+
		"\u00f2\u0001\u0000\u0000\u0000\u00f4\u00f5\u0001\u0000\u0000\u0000\u00f5"+
		"\u00f3\u0001\u0000\u0000\u0000\u00f5\u00f6\u0001\u0000\u0000\u0000\u00f6"+
		"\u00f7\u0001\u0000\u0000\u0000\u00f7\u00f8\u0005\u0003\u0000\u0000\u00f8"+
		"/\u0001\u0000\u0000\u0000\u00f9\u00fa\u0005\u0012\u0000\u0000\u00fa\u00ff"+
		"\u0007\u0002\u0000\u0000\u00fb\u00fc\u0005(\u0000\u0000\u00fc\u00fe\u0007"+
		"\u0002\u0000\u0000\u00fd\u00fb\u0001\u0000\u0000\u0000\u00fe\u0101\u0001"+
		"\u0000\u0000\u0000\u00ff\u00fd\u0001\u0000\u0000\u0000\u00ff\u0100\u0001"+
		"\u0000\u0000\u0000\u0100\u0102\u0001\u0000\u0000\u0000\u0101\u00ff\u0001"+
		"\u0000\u0000\u0000\u0102\u0103\u0005\r\u0000\u0000\u01031\u0001\u0000"+
		"\u0000\u0000\u001e57?HKS[agkorz\u0081\u0083\u0089\u008e\u0093\u0098\u00a0"+
		"\u00b6\u00bd\u00c7\u00cc\u00d6\u00e2\u00e9\u00ee\u00f5\u00ff";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}