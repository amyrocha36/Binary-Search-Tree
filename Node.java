public class Node
{
    Node left;      // link to left child
    Node right;     // link to right child
    KeyValue data;  // data held in node

    public Node (KeyValue value) // constructor
    {
        this.data = value;
        left = null;
        right = null;
    }


    // adds the key to the correct position in the BST. If the key already exists, do nothing.
    public void add(KeyValue insert)
    {
        if (Integer.parseInt(insert.key) < Integer.parseInt(data.key))
        {
            if (this.left == null)  // if left item doesn't exist, insert
            {
                Node newNode = new Node(insert);
                this.left = newNode;
            }
            else // if left item does exist, continue recursive call
            {
                this.left.add(insert);
            }
        }

        else if (Integer.parseInt(insert.key) > Integer.parseInt(data.key))
        {
            if (this.right == null) // if right item doesn't exist, insert
            {
                Node newNode = new Node(insert);
                this.right = newNode;
            }
            else // if right item does exist, continue recursive call
            {
                this.right.add(insert);
            }
        }
    }




    // Returns a string of the tree's structure
    public String toASCII(int indent)
    {
        String result = "";

        // adds indent*3 spaces to beginning of item
        for (int i = 0; i < indent; i++)
        {
            result += "   ";
        }
        
        result += "+---";
        result += " (" + this.data.key + ") " + this.data.value + "\n";

        // adds left item
        if (this.left != null)
        {
            result += this.left.toASCII(indent+1);
        }

        // adds right item
        if (this.right != null)
        {
            result += this.right.toASCII(indent+1);
        }

        return result;
    }




    // returns a string with tree item on a different line. Must print the elements in infix order
    public String toInfix()
    {
        String result = "";


        // gets left item
        if (this.left != null)
        {
            result += this.left.toInfix();
        }

        // adds current value to list
        result += this.data.key + ": " + this.data.value + "\n";

        // gets right item
        if (this.right != null)
        {
            result += this.right.toInfix();
        }

        return result;
    }
}