package org.redfx.strange.test;

import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.redfx.strange.Complex;
import org.redfx.strange.Program;
import org.redfx.strange.Qubit;
import org.redfx.strange.Result;
import org.redfx.strange.Step;
import org.redfx.strange.gate.Hadamard;
import org.redfx.strange.gate.Identity;
import org.redfx.strange.gate.Measurement;
import org.redfx.strange.gate.R;
import org.redfx.strange.gate.X;
import org.redfx.strange.gate.Y;
import org.redfx.strange.gate.Z;
import static org.redfx.strange.test.BaseGateTests.DELTA;

/**
 *
 * @author merlijn
 */
public class NamedSingleQubitGateTests extends BaseGateTests {
        
    @Test
    public void namedQubitIGate() {
        Qubit q0 = new Qubit();
        Program p = new Program(q0);
        p.addSteps(new Step(new Identity(q0)));
        Result res = runProgram(p);
        Complex[] probs = res.getProbability();
        
        Qubit[] qubits = res.getQubits();
        assertEquals(0, qubits[0].measure());
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    @Test
    public void namedQubitXGate() {
        Qubit q0 = new Qubit();
        Program p = new Program(q0);
        X x = new X(q0);
        p.addStep(new Step(x));

        Result res = runProgram(p);
        Complex[] probs = res.getProbability();
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    @Test
    public void namedQubitIXGate() {
        Qubit q0 = new Qubit();
        Qubit q1 = new Qubit();
        Program p = new Program(q0, q1);
        p.addSteps(new Step(new X(q0)));

        Result res = runProgram(p);
        Complex[] probs = res.getProbability();
        System.err.println("probs = "+Arrays.toString(probs));
        assertEquals(1, probs[1].abssqr());
        System.err.println(q1.measure());
        Qubit[] qubits = res.getQubits();
        System.err.println(qubits[1].measure());
        convertVectorToOutputNumber(probs);
    }   
    @Test
    public void namedQubitXIGate() {
        Qubit q0 = new Qubit();
        Qubit q1 = new Qubit();
        Program p = new Program(q0, q1);
        p.addSteps(new Step(new X(q1)));

        Result res = runProgram(p);
        Complex[] probs = res.getProbability();
        System.err.println("probs = "+Arrays.toString(probs));
        assertEquals(1, probs[2].abssqr());
        System.err.println(q1.measure());
        Qubit[] qubits = res.getQubits();
        System.err.println(qubits[1].measure());
        convertVectorToOutputNumber(probs);
    }
    @Test
    public void namedQubitIXIGate() {
        Qubit q0 = new Qubit();
        Qubit q1 = new Qubit();
        Qubit q2 = new Qubit();
        Program p = new Program(q0, q1, q2);
        p.addSteps(new Step(new X(q1)));
        
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    @Test
    public void namedQubitXIIGate() {
        Qubit q0 = new Qubit();
        Qubit q1 = new Qubit();
        Qubit q2 = new Qubit();
        Program p = new Program(q0, q1, q2);
        p.addStep(new Step(new X(q2)));
        
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    @Test
    public void namedQubitIXXGate() {
        Qubit q0 = new Qubit();
        Qubit q1 = new Qubit();
        Qubit q2 = new Qubit();
        Program p = new Program(q0, q1, q2);
        p.addSteps(new Step(new X(q1)));
        p.addSteps(new Step(new X(q0)));
        
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        assertEquals(1,probs[3].abssqr());
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    @Test
    public void namedQubitYGate() {
        Qubit q0 = new Qubit();
        Program p = new Program(q0);
        p.addSteps(new Step(new Y(q0)));
                
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
        
    }
    @Test
    public void namedQubitZGate() {
        Qubit q0 = new Qubit();
        Program p = new Program(q0);
        p.addSteps(new Step(new Z(q0)));
                
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        assertEquals(1,probs[0].abssqr());
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
        
    }
    @Test
    public void namedQubitHGate() {
        int[] results = new int[2];
        for (int i = 0; i < 100; i++) {
            Qubit q0 = new Qubit();
            Program p = new Program(q0);
            p.addSteps(new Step(new Hadamard(0)));
            Result res = runProgram(p);
            Qubit[] qubits = res.getQubits();
            results[qubits[0].measure()]++;
        }
        assertTrue(results[0] > 10);
        assertTrue(results[1] > 10);
        System.err.println(results[0]);
        System.err.println(results[1]);
//      (NOBITCONVERTER) (NO 100% chances)
    }
    @Test
    public void namedQubitTogetherGate() {
        Qubit q0 = new Qubit();
        Qubit q1 = new Qubit();
        Qubit q2 = new Qubit();
        Qubit q3 = new Qubit();
        Program p = new Program(q0,q1,q2,q3);
        p.addStep(new Step(new X(0)));
        p.addStep(new Step(new Y(1)));
        p.addStep(new Step(new Z(2)));
        p.addStep(new Step(new Identity(3)));
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        assertEquals(1, qubits[0].measure());
        assertEquals(1, qubits[1].measure());
        assertEquals(0, qubits[2].measure());
        assertEquals(0, qubits[3].measure());
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    @Test
    public void namedQubitIMGate() {
        Qubit q0 = new Qubit();
        Program p = new Program(q0);
        p.addStep(new Step(new Identity(0)));
        p.addStep(new Step(new Measurement(0)));
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        assertEquals(0, qubits[0].measure());
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    
    @Test
    public void namedQubitXMGate() {
        Qubit q0 = new Qubit();
        Program p = new Program(q0);
        p.addStep(new Step(new X(0)));
        p.addStep(new Step(new Measurement(0)));
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        assertEquals(1, qubits[0].measure());
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    
    @Test
    public void namedQubitXMHGate() {
        Qubit q0 = new Qubit();
        Program p = new Program(q0);
        p.addStep(new Step(new X(0)));
        p.addStep(new Step(new Measurement(0)));
        assertThrows(
                IllegalArgumentException.class,
                () -> p.addStep(new Step(new Hadamard(0))));
//          (NOBITCONVERTER) Exception
    }
    
    @Test
    public void namedQubitRMatrix() {
        Qubit q0 = new Qubit();
        R r = new R(2,1,q0);
        Complex[][] matrix = r.getMatrix();
        assertEquals(-1,matrix[1][1].r, DELTA);
//        (NOBITCONVERTER)  (Matrix complexity) 
    }
    
    @Test
    public void namedQubitRGate() {
        Qubit q0 = new Qubit();
        Program p = new Program(q0);
        p.addStep(new Step(new R(2, 1, q0)));
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        assertEquals(1, probs[0].r);
        assertEquals(0, probs[0].i);
        assertEquals(0, probs[1].r);
        assertEquals(0, probs[1].i);
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    
    @Test
    public void namedQubitXR1Gate() {
        Qubit q0 = new Qubit();
        Program p = new Program(q0);
        p.addStep(new Step(new X(q0)));
        p.addStep(new Step(new R(2, 1, q0)));
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        assertEquals(0, probs[0].r, DELTA);
        assertEquals(0, probs[0].i, DELTA);
        assertEquals(-1, probs[1].r, DELTA);
        assertEquals(0, probs[1].i, DELTA);
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    
    @Test
    public void namedQubitXR2Gate() {
        Qubit q0 = new Qubit();
        Program p = new Program(q0);
        p.addStep(new Step(new X(q0)));
        p.addStep(new Step(new R(2, 2, q0)));
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        assertEquals(0, probs[0].r, DELTA);
        assertEquals(0, probs[0].i, DELTA);
        assertEquals(0, probs[1].r, DELTA);
        assertEquals(1, probs[1].i, DELTA);
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    
    @Test
    public void namedQubitR() {
        double exp = Math.PI*-1;
        Complex c = new Complex(Math.cos(exp), Math.sin(exp));
        assertEquals(-1, c.r, DELTA);
        // (NOBITCONVERTER)
    }
    
    public void convertVectorToOutputNumber(Complex[] probs) {
        for (int i=0; i<probs.length;i++) {
            System.err.println(i+" = " +probs[i]);
        }    
    }
}
