// Generated from PacketDsl.g4 by ANTLR 4.13.1
package com.xinchentechnote.packetdsl.antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link PacketDslParser}.
 */
public interface PacketDslListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#packet}.
	 * @param ctx the parse tree
	 */
	void enterPacket(PacketDslParser.PacketContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#packet}.
	 * @param ctx the parse tree
	 */
	void exitPacket(PacketDslParser.PacketContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#optionDefinition}.
	 * @param ctx the parse tree
	 */
	void enterOptionDefinition(PacketDslParser.OptionDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#optionDefinition}.
	 * @param ctx the parse tree
	 */
	void exitOptionDefinition(PacketDslParser.OptionDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#optionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterOptionDeclaration(PacketDslParser.OptionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#optionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitOptionDeclaration(PacketDslParser.OptionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#packetDefinition}.
	 * @param ctx the parse tree
	 */
	void enterPacketDefinition(PacketDslParser.PacketDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#packetDefinition}.
	 * @param ctx the parse tree
	 */
	void exitPacketDefinition(PacketDslParser.PacketDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#fieldDefinitionWithAttribute}.
	 * @param ctx the parse tree
	 */
	void enterFieldDefinitionWithAttribute(PacketDslParser.FieldDefinitionWithAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#fieldDefinitionWithAttribute}.
	 * @param ctx the parse tree
	 */
	void exitFieldDefinitionWithAttribute(PacketDslParser.FieldDefinitionWithAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code InerObjectField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void enterInerObjectField(PacketDslParser.InerObjectFieldContext ctx);
	/**
	 * Exit a parse tree produced by the {@code InerObjectField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void exitInerObjectField(PacketDslParser.InerObjectFieldContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MetaField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void enterMetaField(PacketDslParser.MetaFieldContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MetaField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void exitMetaField(PacketDslParser.MetaFieldContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void enterObjectField(PacketDslParser.ObjectFieldContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void exitObjectField(PacketDslParser.ObjectFieldContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LengthField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void enterLengthField(PacketDslParser.LengthFieldContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LengthField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void exitLengthField(PacketDslParser.LengthFieldContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CheckSumField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void enterCheckSumField(PacketDslParser.CheckSumFieldContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CheckSumField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void exitCheckSumField(PacketDslParser.CheckSumFieldContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MatchField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void enterMatchField(PacketDslParser.MatchFieldContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MatchField}
	 * labeled alternative in {@link PacketDslParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void exitMatchField(PacketDslParser.MatchFieldContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#metaDataDefinition}.
	 * @param ctx the parse tree
	 */
	void enterMetaDataDefinition(PacketDslParser.MetaDataDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#metaDataDefinition}.
	 * @param ctx the parse tree
	 */
	void exitMetaDataDefinition(PacketDslParser.MetaDataDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#lengthFieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterLengthFieldDeclaration(PacketDslParser.LengthFieldDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#lengthFieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitLengthFieldDeclaration(PacketDslParser.LengthFieldDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#checkSumFieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterCheckSumFieldDeclaration(PacketDslParser.CheckSumFieldDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#checkSumFieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitCheckSumFieldDeclaration(PacketDslParser.CheckSumFieldDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#fieldAttribute}.
	 * @param ctx the parse tree
	 */
	void enterFieldAttribute(PacketDslParser.FieldAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#fieldAttribute}.
	 * @param ctx the parse tree
	 */
	void exitFieldAttribute(PacketDslParser.FieldAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#calculatedFromAttribute}.
	 * @param ctx the parse tree
	 */
	void enterCalculatedFromAttribute(PacketDslParser.CalculatedFromAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#calculatedFromAttribute}.
	 * @param ctx the parse tree
	 */
	void exitCalculatedFromAttribute(PacketDslParser.CalculatedFromAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#lengthOfAttribute}.
	 * @param ctx the parse tree
	 */
	void enterLengthOfAttribute(PacketDslParser.LengthOfAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#lengthOfAttribute}.
	 * @param ctx the parse tree
	 */
	void exitLengthOfAttribute(PacketDslParser.LengthOfAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#paddingAttribute}.
	 * @param ctx the parse tree
	 */
	void enterPaddingAttribute(PacketDslParser.PaddingAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#paddingAttribute}.
	 * @param ctx the parse tree
	 */
	void exitPaddingAttribute(PacketDslParser.PaddingAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#tagAttribute}.
	 * @param ctx the parse tree
	 */
	void enterTagAttribute(PacketDslParser.TagAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#tagAttribute}.
	 * @param ctx the parse tree
	 */
	void exitTagAttribute(PacketDslParser.TagAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#metaDataDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMetaDataDeclaration(PacketDslParser.MetaDataDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#metaDataDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMetaDataDeclaration(PacketDslParser.MetaDataDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#refMetaDataDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterRefMetaDataDeclaration(PacketDslParser.RefMetaDataDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#refMetaDataDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitRefMetaDataDeclaration(PacketDslParser.RefMetaDataDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(PacketDslParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(PacketDslParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(PacketDslParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(PacketDslParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#basicType}.
	 * @param ctx the parse tree
	 */
	void enterBasicType(PacketDslParser.BasicTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#basicType}.
	 * @param ctx the parse tree
	 */
	void exitBasicType(PacketDslParser.BasicTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#fixedString}.
	 * @param ctx the parse tree
	 */
	void enterFixedString(PacketDslParser.FixedStringContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#fixedString}.
	 * @param ctx the parse tree
	 */
	void exitFixedString(PacketDslParser.FixedStringContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#dynamicString}.
	 * @param ctx the parse tree
	 */
	void enterDynamicString(PacketDslParser.DynamicStringContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#dynamicString}.
	 * @param ctx the parse tree
	 */
	void exitDynamicString(PacketDslParser.DynamicStringContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#matchFieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMatchFieldDeclaration(PacketDslParser.MatchFieldDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#matchFieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMatchFieldDeclaration(PacketDslParser.MatchFieldDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#matchPair}.
	 * @param ctx the parse tree
	 */
	void enterMatchPair(PacketDslParser.MatchPairContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#matchPair}.
	 * @param ctx the parse tree
	 */
	void exitMatchPair(PacketDslParser.MatchPairContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#inerObjectDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInerObjectDeclaration(PacketDslParser.InerObjectDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#inerObjectDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInerObjectDeclaration(PacketDslParser.InerObjectDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link PacketDslParser#list}.
	 * @param ctx the parse tree
	 */
	void enterList(PacketDslParser.ListContext ctx);
	/**
	 * Exit a parse tree produced by {@link PacketDslParser#list}.
	 * @param ctx the parse tree
	 */
	void exitList(PacketDslParser.ListContext ctx);
}