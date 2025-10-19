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
import org.redfx.strange.gate.Swap;
import org.redfx.strange.gate.X;
import org.redfx.strange.gate.Y;
import org.redfx.strange.gate.Z;
import static org.redfx.strange.test.BaseGateTests.DELTA;

/**
 *
 * @author merlijn
 */
public class NamedTwoQubitGateTests extends BaseGateTests {
        
    @Test
    public void namedQubitSwapGate00() {
        Qubit q0 = new Qubit();
        Qubit q1 = new Qubit();
        Program p = new Program(q0,q1);
        p.addStep(new Step(new Identity(q0)));
        p.addStep(new Step(new Identity(q1)));
        p.addStep(new Step(new Swap(q0,q1)));
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        Complex[] probs = res.getProbability();
        assertEquals(2, qubits.length);
        assertEquals(0, qubits[0].measure());
        assertEquals(0, qubits[1].measure());
        System.err.println("probs = "+Arrays.toString(probs));
        convertVectorToOutputNumber(probs);
    }
    @Test
    public void swapGate01() {
        Qubit q0 = new Qubit();
        Qubit q1 = new Qubit();
        Program p = new Program(q0,q1);
        p.addStep(new Step(new Identity(q0)));
        p.addStep(new Step(new X(q1)));
        p.addStep(new Step(new Swap(q0,q1)));
        Result res = runProgram(p);
        Qubit[] qubits = res.getQubits();
        assertEquals(2, qubits.length);
        assertEquals(1, qubits[0].measure());
        assertEquals(0, qubits[1].measure());
    }
    
    public void convertVectorToOutputNumber(Complex[] probs) {
        for (int i=0; i<probs.length;i++) {
            System.err.println(i+" = " +probs[i]);
        }    
    }
}
