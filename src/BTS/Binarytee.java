package BTS;

import java.util.Scanner;

public class Binarytee {
    public static  class  Node{
        int value;
        Node left;
        Node right;
        public  Node(int value){
            this.value=value;
        }

    }
    public Node root;
    public  Binarytee(){

    }
    public  void populate(Scanner str){
        System.out.println("enter the root node");
        int value=str.nextInt();
        root=new Node(value);
        populate(str,root);
    }
    private  void populate(Scanner scanner,Node node){
        System.out.println("  do u want add Left child of :"+node.value);
        String leftInput = scanner.next();
        if(leftInput.equalsIgnoreCase("yes")){
            System.out.println("enter the child: "+node.value+ "? (yes/no)");
            int value= scanner.nextInt();
            node.left=new Node(value);
            populate(scanner,node.left);

        }
        System.out.println(" Do u want add  Right child :"+node.value+ "? (yes/no)");
        String righttInput = scanner.next();
        if(righttInput.equalsIgnoreCase("yes")){
            System.out.println(" enter the child "+node.value);
            int value= scanner.nextInt();
            node.right=new Node(value);
            populate(scanner,node.right);

        }
    }
    public void display(){
        display(root," ");
    }
    private void display(Node node,String indent){
        if(node== null){
            return;
        }
        System.out.println(indent+ node.value);
        display(node.left,indent+"\t");
        display(node.right,indent+"\t");
    }
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        Binarytee tree= new Binarytee();
        tree.populate(scanner);
        tree.display();

    }

}
