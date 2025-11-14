public class BST
{
    Node root;
    
    public BST()    // constructor
    {
        this.root = null;
    }




    // returns text about the author of this class
    public String about()
    {
        String text = "Author: Amy Rocha\nClass: CSC 130\nAssignment: Create a binary search tree\n";
        return text;
    }


    // calls the root node function add in order to correctly add a new node into the binary search tree
    public void add(KeyValue insert)
    {
        if (root == null)
        {
            Node newNode = new Node(insert);
            this.root = newNode;
        }
        else
        {
            root.add(insert);
        }
    }




    // returns a string of the tree's structure
    public String toASCII()
    {
        String result = "";

        if (root == null)
        {
            return result;
        }

        result += this.root.toASCII(0);
        return result;
    }


    
    // returns a string with tree items on a different line in infix order
    public String toInfix()
    {
        String result = "";

        if (root == null)
        {
            return result;
        }

        result += this.root.toInfix();
        return result;
    }
}