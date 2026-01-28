
import java.util.*;
public class Main
{
	static Scanner reader = new Scanner(System.in);
/////////////////////////////////////////////////////////
public static boolean isXinQ(Queue <Integer> q, int x) {
  while (!q.isEmpty())  {
      if (q.remove()==x) 
      return true;
  }
  return false;
}
//////////////////////////////////////////////////////////
public static Queue<Integer> ex1( Queue <Integer> q) {
 Queue<Integer> h=new Queue<>();
 Queue<Integer> p=new Queue<>();
 while (!p.isEmpty()) {
     p.insert(q.head());
    h.insert(q.remove());
 }
 while (!p.isEmpty()) {
 p.insert(p.remove());    
 }
 return h;
}
///////////////////////////////////////////////////////
public static double ex2(Queue <Integer> q){
 int i=0;
 int sum=0;
 
 while(!q.isEmpty()) {
     i++;
     sum=sum+q.remove();
 }
 return (double)sum/i;
}
///////////////////////////////////////////////////////
public static int ex3(Queue <Integer> q, int x){
    Queue<Integer> temp = new Queue<>();
    int count = 0;

    while (!q.isEmpty()) {
        int val = q.remove();
        if (x % val == 0)
            count++;
        temp.insert(val);
    }

    while (!temp.isEmpty())
        q.insert(temp.remove());

    return count;
}

///////////////////////////////////////
public static boolean ex4(Queue <Integer> q1, Queue <Integer> q2) {
    Queue<Integer> t1 = new Queue<>();
    Queue<Integer> t2 = new Queue<>();

    while (!q1.isEmpty()) {
        int x = q1.remove();
        boolean found = false;

        while (!q2.isEmpty()) {
            int y = q2.remove();
            if (y % x == 0)
                found = true;
            t2.insert(y);
        }

        while (!t2.isEmpty())
            q2.insert(t2.remove());

        if (!found)
            return false;

        t1.insert(x);
    }

    while (!t1.isEmpty())
        q1.insert(t1.remove());

    return true;
}
////////////////////////////////////////
public static boolean ex5(Queue<Integer> q, int x) {
    Queue<Integer> temp = new Queue<>();
    int count = 0;

    while (!q.isEmpty()) {
        int val = q.remove();

        if (val == x) {
            count++;
            if (count > 1) {
                temp.insert(val);
                break;
            }
        } else {
            count = 0;
        }

        temp.insert(val);
    }

    while (!q.isEmpty())
        temp.insert(q.remove());

    while (!temp.isEmpty())
        q.insert(temp.remove());

    return count > 1;
}
//////////////////////////////
/////////////////////////////
public static Queue<Integer> ex1Level2(Queue<Character> r) { //O(n), n
    Queue<Integer> result = new Queue<Integer>();
    Queue<Character> temp = new Queue<Character>();
if (r.isEmpty()) {
        return result; 
}

    char current = r.remove();
    temp.insert(current);
    int count = 1;

    while (!r.isEmpty()) {
        char next = r.remove();
        temp.insert(next);

        if (next == current) {
            count++;
        } else {
            result.insert(count);
            current = next;
            count = 1;
        }
    }
    result.insert(count);
    while (!temp.isEmpty()) {
        r.insert(temp.remove());
    }

    return result;
}
///////////////////////////////////////
public static Queue<String> copyQstring(Queue<String> r) {
    Queue<String> temp = new Queue<String>();
    Queue<String> copy = new Queue<String>();

    while (!r.isEmpty()) {
        String x = r.remove();
        temp.insert(x);
        copy.insert(x);
    }

    while (!temp.isEmpty()) {
        r.insert(temp.remove());
    }

    return copy;
}

/////////////////////////////////////
public static boolean ex2Level2(Queue<String> r) 
{ //O(n^2), n
   boolean result = false;
   Queue<String> g1 = copyQstring(r);
   Queue<String> g2 = copyQstring(r);
while (!g1.isEmpty()) {
    g2.remove();
    
    while (!g2.isEmpty()) {
        if ((g1.head()).equals(g2.head())) 
           {result= true;
           return result;}
           g2.remove();
        }
        g1.remove();
        g2= copyQstring(g1);
}
return result;
}

///////////////////////////////////////

///////////////////////////////////////
//////////////////////////////////////
public static void main(String[] args) { 
 Queue<Integer> q=new Queue<>();
 q.insert(8);
 q.insert(2);
 q.insert(5);

//System.out.println(isXinQ(q,8));
System.out.println(ex1(q));
System.out.println(q);
System.out.println(ex2(q));


Queue<Integer> q1 = new Queue<>();
    q1.insert(8);
    q1.insert(2);
    q1.insert(5);
    q1.insert(4);
System.out.println(ex3(q1, 2));

Queue<Integer> q2 = new Queue<>();
    q2.insert(2);
    q2.insert(5);

Queue<Integer> q3 = new Queue<>();
    q3.insert(10);
    q3.insert(20);
    q3.insert(7);
System.out.println(ex4(q2, q3));

    Queue<Integer> q4 = new Queue<>();
    q4.insert(3);
    q4.insert(2);
    q4.insert(2);
    q4.insert(7);
    Queue<String> r= new Queue<>();
    r.insert("abc");
    r.insert("bbg");
    r.insert("abc");
    System.out.println(ex5(q4, 2));
    System.out.println(ex5(q4, 3));
    System.out.println(ex2Level2(r));

}
}
/////////////////////////////////////////////////////////////////
//
import java.util.*;
public class Main
{
	static Scanner reader = new Scanner(System.in);
/*public static void printEven(BinNode<Integer> t) {
    if (t==null)
    return;
    
if(t.getValue()%2==0&&(!t.hasLeft()||t.getLeft().getValue()%2==0)&&(!t.hasRight()||t.getRight().getValue()%2==0)) {
    System.out.println(t.getValue());
}
printEven(t.getLeft(t));
printEven();
}*/
public static int countInRange(BinNode<Double> root) { //O(n) //12
    if (root == null) {
        return 0;
    }

    int result = 0;

    if (root.getValue() >= 10 && root.getValue() < 100) {
        result = 1;
    }

    result += countInRange(root.getLeft());
    result += countInRange(root.getRight());

    return result;
}

public static int countLeafs(BinNode<Double> tree) { //O(n) //14
    if (tree==null)
    return 0;
      if (tree.getLeft() == null && tree.getRight() == null)
        return 1;

    return countLeafs(tree.getLeft()) + countLeafs(tree.getRight());
    
}
public static double twoSons(BinNode<Double> tree) { // O(n) //16
    if (tree == null)
        return 0;

    double sum = 0;

    if (tree.getLeft() != null && tree.getRight() != null) {
        sum = tree.getValue();
    }

    sum += twoSons(tree.getLeft());
    sum += twoSons(tree.getRight());

    return sum;
}
public static int twoSonsNotLeaf(BinNode<Double> tree) { // O(n) //17
    if (tree == null)
        return 0;

    double sum = 0;

    if (tree.getLeft() != null && tree.getRight() != null) {
        sum = tree.getValue();
    }

    sum += twoSons(tree.getLeft());
    sum += twoSons(tree.getRight());

    return sum;
}


	public static void main(String[] args) { 
	    BinNode<Double> root = new BinNode<>(50.0);
        root.setLeft(new BinNode<>(5.0));
        root.setRight(new BinNode<>(120.0));

        root.getLeft().setLeft(new BinNode<>(10.0));
        root.getLeft().setRight(new BinNode<>(99.0));
        root.getRight().setLeft(new BinNode<>(15.0));

        int result = countInRange(root);
        System.out.println(result);  // אמור להדפיס: 4
        System.out.println(countLeafs(root));
}
}
	    
