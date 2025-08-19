package org.example;

import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ExampleTest {

    private Example example;

    @BeforeEach
    public void init   (){
        this.example= new Example();

    }
    @Test
    public void testSumar(){
        //Structure Test
        //Given
        Example example= new Example();
        int a = 3;
        int b = 5;

        //When
        int result = example.sumar(a,b);

        //Then
        assertEquals(8,result);
        assertInstanceOf(Integer.class, result);

    }

    @Test
    public void testcheckpositivo(){
        Example example = new Example();
        int numero=0;

        example.checkPositivo(numero);

        assertTrue(numero>=0);
        assertFalse(numero<0);

        int num=3;
        boolean result= example.checkPositivo(num);
        assertTrue(num>0);
        assertTrue(result);
        assertInstanceOf(Boolean.class, result);


    }
    @Test
    public void testcheckpostivoThrows(){
        Example example = new Example();
        int num=-3;

        assertThrows(IllegalArgumentException.class, ()->{
            example.checkPositivo(num);
        });
    }

    @Test
    public void contarLetrasA(){
        Example example = new Example();
        String word= "Carlos andrés";
        int result= example.contarLetrasA(word);
        assertNotNull(result);
        assertEquals(2, result);
    }

    @Test
    public void contieneElemento(){
        String [] elementos = {"Colombia", "Union", "lirico"};


        List<String> lista = List.of(elementos);
        String word= "Colombia";
        boolean result = this.example.contieneElemento(lista, word);

        assertTrue(result);

    }

    @Test
    public void testRevertirCadena(){
        String word= "carro";
        String result =example.revertirCadena(word);

        assertEquals(result, "orrac");
    }

    @Test
    public void TestFactorial(){
        int num= 6;
        int zero=0;
        int negative=-4;
        long result = example.factorial(num);

        assertEquals(result, 720);

        assertThrows(IllegalArgumentException.class, ()->{
            example.factorial(negative);
        });
    }

    @Test
    public void TestEsPrimo(){
        int num = 3;
        int num2=10;
        int num3=0;

        boolean result= example.esPrimo(num);
        assertTrue(result);
        boolean result2 = example.esPrimo(num2);
        assertFalse(result2);
        boolean result3 = example.esPrimo(num3);
        assertFalse(result3);
    }
    @Test
    public void TestPrimoZero(){
        int num = 1;

        boolean result = example.esPrimo(num);

        assertFalse(result);


    }

    @Test
    public void TestMensajeConrastreo() throws InterruptedException {

        String result= this.example.mensajeConRetraso();

        assertEquals("Listo después de retraso", result);
    }

    @Test
    public void TestConvertirAString(){

        List<Integer> nums= List.of(1,2,3,4,5,6,7);

        List<String> result= this.example.convertirAString(nums);

        assertEquals(List.of("1","2","3","4","5","6","7"), result);
    }

    @Test
    public void TestListaEnteros(){
        List<Integer> list = List.of(2,2,2,2,2,2);

        Integer result= (int) this.example.calcularMedia(list);

        assertEquals(result,2);

        List<Integer> lista2 = null;

        assertThrows(IllegalArgumentException.class, ()->{
            example.calcularMedia(lista2);
        });

    }
    @Test
    public void testConvertirListaAString(){
        //Given
        List<String> list = List.of("Col", "Isa", "GOD");
        //when
        String lista = example.convertirListaAString(list);
        //then
        assertEquals("[COL, ISA, GOD]", lista);
    }

}
