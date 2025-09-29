
/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package rules;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * JUnit tests for RulesOf6005.
 */
public class RulesOf6005Test {
    
    /**
     * Tests the mayUseCodeInAssignment method.
     */
    @Test
    public void testMayUseCodeInAssignment() {
        assertFalse("Expected false: un-cited publicly-available code",
                RulesOf6005.mayUseCodeInAssignment(false, true, false, false, false));
        assertTrue("Expected true: self-written required code",
                RulesOf6005.mayUseCodeInAssignment(true, false, true, true, true));
    }
    // total of 2^5 = 32 test cases
    @Test
    public void testOwnCodeAndWrittenPreviosuly(){
        assertTrue("Expected true: self-written code and written in prev assignments",
                RulesOf6005.mayUseCodeInAssignment(true, false, true, false, false));
    }

    @Test
    public void testCodeAvailableToOthersNotCited(){
        assertFalse("Expected false: Not self-written code but available to all but not cited",
                RulesOf6005.mayUseCodeInAssignment(false, true, false, false, false));
    }
}
