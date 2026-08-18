package org.teste

import spock.lang.Shared
import spock.lang.Specification

class calcTeste extends Specification{

    @Shared
    calc c = new calc();

    def "testar soma"(){
        expect:
            c.soma(a, b) == res

        where:
            a | b || res
            0 | 0 || 0
            1 | 1 || 2
            2 | 2 || 4
    }

    def "testar subtracao"(){
        expect:
            c.sub(a, b) == res

        where:
            a | b || res
            0 | 0 || 0
            1 | 0 || 1
            4 | 2 || 2
    }

    def "testar multiplicacao"() {
        expect:
            c.mult(a, b) == res

        where:
            a | b || res
            0 | 0 || 0
            1 | 0 || 0
            0 | 1 || 0
            4 | 4 || 16

    }

    def "testar divisao por zero"() {
        when:
            c.div(a, b)

        then:
            thrown(ArithmeticException)

        where:
            a | b
            0 | 0
            1 | 0
            2 | 0
    }

}
