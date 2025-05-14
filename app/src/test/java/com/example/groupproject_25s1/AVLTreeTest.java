package com.example.groupproject_25s1;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.AVLTree;
import com.google.firebase.firestore.DocumentSnapshot;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class AVLTreeTest {

    /** null insert must throw IllegalArgumentException */
    @Test(expected = IllegalArgumentException.class)
    public void testInsertNullThrows() {
        AVLTree tree = new AVLTree();
        tree.insert(null);
    }

    /** insert two records and find them by time+problem */
    @Test
    public void testInsertAndFind() {
        // mock two DocumentSnapshots
        DocumentSnapshot ds1 = mock(DocumentSnapshot.class);
        when(ds1.getString("Time")).thenReturn("2025-05-01 10:00:00");
        when(ds1.getString("Problem")).thenReturn("lamp broken");

        DocumentSnapshot ds2 = mock(DocumentSnapshot.class);
        when(ds2.getString("Time")).thenReturn("2025-05-02 11:00:00");
        when(ds2.getString("Problem")).thenReturn("road broken");

        AVLTree tree = new AVLTree();
        tree.insert(ds1);
        tree.insert(ds2);

        List<DocumentSnapshot> result = new ArrayList<>();
        tree.find("2025-05-01", "lamp broken", result);
        assertEquals(1, result.size());
        assertSame(ds1, result.get(0));

        result.clear();
        tree.find("2025-05-02", "road broken", result);
        assertEquals(1, result.size());
        assertSame(ds2, result.get(0));

        result.clear();
        // no match
        tree.find("2025-05-03", "lamp broken", result);
        assertTrue(result.isEmpty());
    }

}
