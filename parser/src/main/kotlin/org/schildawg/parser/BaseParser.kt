/*
 * Copyright 2021 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.schildawg.parser

import java.io.IOException

/**
 * Base Parser
 *
 * @param lexer the lexer.
 * @param reader the reader.
 * @author  Joel Schilling
 * @version 1.0, 01/14/2021
 * @since   1.0
 */
open class BaseParser(private val lexer: Lexer, private val reader: LexerReader) {
    protected var look : Token? = null        // lookahead tag.
    protected var matched : Token? = null     // tag that was matched.

    @Throws(IOException::class)
    protected fun move() {
        look = lexer.scan(reader)
    }

    protected open fun error(error : String) {
        throw Error("near line ${reader.line} : $error")
    }

    @Throws(IOException::class)
    protected fun match(tag : Char) = match(tag.toInt())

    @Throws(IOException::class)
    protected fun match(tag : Int, message : String = "syntax error") {
        if (look!!.tag == tag) {
            matched = look
            move()
        }
        else {
            error(message)
        }
    }

    init {
        move()
    }
}