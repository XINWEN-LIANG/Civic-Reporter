//@author: Zihan Tang (u7897224)
package com.example.groupproject_25s1;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.AVLTree;
import com.google.firebase.firestore.DocumentSnapshot;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class AVLTreeTest {

    // null insert must throw IllegalArgumentException
    @Test(expected = IllegalArgumentException.class)
    public void testInsertNullThrows() {
        AVLTree tree = new AVLTree();
        tree.insert(null);
    }

    // insert two records and find them by time+problem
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

    @Test
    public void testHeightOnEmptyTree() {
        AVLTree tree = new AVLTree();
        assertEquals("Empty tree height", 0, tree.getHeight());
        // 不调用 getBalanceFactor()，避免 null
    }

    // height and balance factor on empty and single-node tree
    @Test
    public void testHeightAndBalanceOnSingleNode() {
        DocumentSnapshot ds = mock(DocumentSnapshot.class);
        when(ds.getString("Time")).thenReturn("2025-06-01 00:00:00");
        when(ds.getString("Problem")).thenReturn("any");

        AVLTree tree = new AVLTree();
        tree.insert(ds);

        assertEquals("Single-node height", 1, tree.getHeight());
        assertEquals("Single-node balance", 0, tree.getBalanceFactor());
    }


    // Try creating a tree using only data and check if leftNode or rightNode are non-null by default
    @Test
    public void testSingleCtorInitializesChildren() {
        AVLTree single = new AVLTree(mock(DocumentSnapshot.class));
        assertNotNull("leftNode 不能为 null",  single.leftNode);
        assertNotNull("rightNode 不能为 null", single.rightNode);
    }

    //If the tree is empty, find() should catch the exception and not change the result set
    @Test
    public void testFindOnEmptyTreeDoesNothing() {
        AVLTree tree = new AVLTree();
        List<DocumentSnapshot> out = new ArrayList<>();
        tree.find("2025-01-01", "x", out);
        assertTrue(out.isEmpty());
    }

    //isLarger2() should only compare the month and day parts of the date, even if the years are different
    @Test
    public void testIsLarger2_Ordering() {
        AVLTree tree = new AVLTree();
        DocumentSnapshot ds = mock(DocumentSnapshot.class);
        when(ds.getString("Time")).thenReturn("2025-12-31 23:59:59");
        when(ds.getString("Problem")).thenReturn("p");
        tree.insert(ds);

        assertTrue(tree.isLarger2("2025-01-01"));
        assertTrue(tree.isLarger2("2025-12-30"));
        assertFalse(tree.isLarger2("2025-12-31"));
    }

    // right-right case: inserting in increasing order triggers left rotation
    @Test
    public void testRightRightRotation() {
        DocumentSnapshot ds1 = mock(DocumentSnapshot.class);
        when(ds1.getString("Time")).thenReturn("2025-05-01 00:00:00");
        when(ds1.getString("Problem")).thenReturn("p");

        DocumentSnapshot ds2 = mock(DocumentSnapshot.class);
        when(ds2.getString("Time")).thenReturn("2025-05-02 00:00:00");
        when(ds2.getString("Problem")).thenReturn("p");

        DocumentSnapshot ds3 = mock(DocumentSnapshot.class);
        when(ds3.getString("Time")).thenReturn("2025-05-03 00:00:00");
        when(ds3.getString("Problem")).thenReturn("p");

        AVLTree tree = new AVLTree();
        tree.insert(ds1);
        tree.insert(ds2);
        tree.insert(ds3);

        // After RR-rotation: root should be ds2, left ds1, right ds3
        assertSame("Root after RR rotation", ds2, tree.getData());
        assertSame("Left child after RR",      ds1, tree.leftNode.getData());
        assertSame("Right child after RR",     ds3, tree.rightNode.getData());
    }

    // left-left case: inserting in decreasing order triggers right rotation
    @Test
    public void testLeftLeftRotation() {
        DocumentSnapshot ds1 = mock(DocumentSnapshot.class);
        when(ds1.getString("Time")).thenReturn("2025-05-01 00:00:00");
        when(ds1.getString("Problem")).thenReturn("p");

        DocumentSnapshot ds2 = mock(DocumentSnapshot.class);
        when(ds2.getString("Time")).thenReturn("2025-05-02 00:00:00");
        when(ds2.getString("Problem")).thenReturn("p");

        DocumentSnapshot ds3 = mock(DocumentSnapshot.class);
        when(ds3.getString("Time")).thenReturn("2025-05-03 00:00:00");
        when(ds3.getString("Problem")).thenReturn("p");

        AVLTree tree = new AVLTree();
        tree.insert(ds3);
        tree.insert(ds2);
        tree.insert(ds1);

        // After LL-rotation: root should be ds2, left ds1, right ds3
        assertSame("Root after LL rotation", ds2, tree.getData());
        assertSame("Left child after LL",     ds1, tree.leftNode.getData());
        assertSame("Right child after LL",    ds3, tree.rightNode.getData());
    }

    // left-right case: triggers double rotation
    @Test
    public void testLeftRightRotation() {
        DocumentSnapshot ds1 = mock(DocumentSnapshot.class);
        when(ds1.getString("Time")).thenReturn("2025-05-01 00:00:00");
        when(ds1.getString("Problem")).thenReturn("p");

        DocumentSnapshot ds2 = mock(DocumentSnapshot.class);
        when(ds2.getString("Time")).thenReturn("2025-05-02 00:00:00");
        when(ds2.getString("Problem")).thenReturn("p");

        DocumentSnapshot ds3 = mock(DocumentSnapshot.class);
        when(ds3.getString("Time")).thenReturn("2025-05-03 00:00:00");
        when(ds3.getString("Problem")).thenReturn("p");

        AVLTree tree = new AVLTree();
        tree.insert(ds3);  // root = ds3
        tree.insert(ds1);  // goes left
        tree.insert(ds2);  // goes left-right

        // After LR-rotation: root should be ds2, left ds1, right ds3
        assertSame("Root after LR rotation", ds2, tree.getData());
        assertSame("Left child after LR",    ds1, tree.leftNode.getData());
        assertSame("Right child after LR",   ds3, tree.rightNode.getData());
    }

    // right-left case: triggers double rotation
    @Test
    public void testRightLeftRotation() {
        DocumentSnapshot ds1 = mock(DocumentSnapshot.class);
        when(ds1.getString("Time")).thenReturn("2025-05-01 00:00:00");
        when(ds1.getString("Problem")).thenReturn("p");

        DocumentSnapshot ds2 = mock(DocumentSnapshot.class);
        when(ds2.getString("Time")).thenReturn("2025-05-02 00:00:00");
        when(ds2.getString("Problem")).thenReturn("p");

        DocumentSnapshot ds3 = mock(DocumentSnapshot.class);
        when(ds3.getString("Time")).thenReturn("2025-05-03 00:00:00");
        when(ds3.getString("Problem")).thenReturn("p");

        AVLTree tree = new AVLTree();
        tree.insert(ds1);  // root = ds1
        tree.insert(ds3);  // goes right
        tree.insert(ds2);  // goes right-left

        // After RL-rotation: root should be ds2, left ds1, right ds3
        assertSame("Root after RL rotation", ds2, tree.getData());
        assertSame("Left child after RL",    ds1, tree.leftNode.getData());
        assertSame("Right child after RL",   ds3, tree.rightNode.getData());
    }

    // find() should swallow null inputs without throwing, leaving results empty
    @Test
    public void testFindWithNullInputsDoesNothing() {
        DocumentSnapshot ds = mock(DocumentSnapshot.class);
        when(ds.getString("Time")).thenReturn("2025-05-01 00:00:00");
        when(ds.getString("Problem")).thenReturn("p");

        AVLTree tree = new AVLTree();
        tree.insert(ds);

        List<DocumentSnapshot> result = new ArrayList<>();
        tree.find(null, "p", result);
        assertTrue("find(null,problem) should do nothing", result.isEmpty());

        tree.find("2025-05-01", null, result);
        assertTrue("find(time,null) should do nothing", result.isEmpty());
    }

    // isLarger and isLarger2 produce consistent ordering
    @Test
    public void testIsLargerAndIsLarger2() {
        DocumentSnapshot dsA = mock(DocumentSnapshot.class);
        when(dsA.getString("Time")).thenReturn("2025-05-01 00:00:00");
        when(dsA.getString("Problem")).thenReturn("x");

        DocumentSnapshot dsB = mock(DocumentSnapshot.class);
        when(dsB.getString("Time")).thenReturn("2025-05-02 12:34:56");
        when(dsB.getString("Problem")).thenReturn("x");

        AVLTree tree = new AVLTree();
        tree.insert(dsA);

        // data=dsA, compare dsB > dsA => isLarger should be false
        assertFalse(tree.isLarger(dsB));
        // compare dsA v.s. itself => should be false
        assertFalse(tree.isLarger(dsA));

        // isLarger2 on time strings only
        assertTrue(tree.isLarger2("2025-04-30"));
        assertFalse(tree.isLarger2("2025-05-02"));
    }



}
