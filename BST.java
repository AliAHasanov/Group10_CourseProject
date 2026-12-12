public class BST{
    Node root;

    void insert(Node x){
        Node current=root;
        if(root==null){
            root=x;
        }
        else{
            while(current!=null){
                int cmp=current.packageData.packageID.compareTo(x.packageData.packageID);
                if(current.packageData.packageID.equals(x.packageData.packageID)){
                    return;
                }
                else if(cmp>0){
                    if(current.left==null){
                        current.left=x;
                        return;
                    }
                    else{
                        current=current.left;
                    }
                }
                else if(cmp<0){
                    if(current.right==null){
                        current.right=x;
                        return;
                    }
                    else{
                        current=current.right;
                    }
                }
            }
        }
    }

    Node find(String packageID){
        Node current=root;
        while(current!=null){
            int cmp=current.packageData.packageID.compareTo(packageID);
            if(current.packageData.packageID.equals(packageID)){
                return current;
            }
            else if(cmp>0){
                if(current.left!=null){
                    current=current.left;
                }
                else{
                    return null;
                }
            }
            else if(cmp<0){
                if(current.right!=null){
                    current=current.right;
                }
                else{
                    return null;
                }
            }
        }
        return null;
    }

    void delete(String packageID){
        Node current=root;
        Node parent=null;

        while(current!=null){
            int cmp=current.packageData.packageID.compareTo(packageID);
            if(cmp>0){ //traversal from here
                if(current.left!=null){
                    parent=current;
                    current=current.left;
                }
                else{
                    return;
                }
            }
            else if(cmp<0){
                if(current.right!=null){
                    parent=current;
                    current=current.right;
                }
                else{
                    return;
                }
            }
            else if(current.packageData.packageID.equals(packageID)){
                if(current==root){
                    if(root.left==null && root.right==null) { //root with no children
                        root=null;
                        return;
                    }
                    else if(root.left==null ^ root.right==null){ //root with one child
                        if(root.left!=null){
                            root=root.left;
                            return;
                        }
                        else{
                            root=root.right;
                            return;
                        }
                    }
                }
                
                if(current.left==null && current.right==null){ //no children
                    if(parent.left==current){
                        parent.left=null;
                        return;
                    }
                    else{
                        parent.right=null;
                        return;
                    }
                }
                else if(current.left!=null ^ current.right!=null){ //one child
                    if(current.left!=null){
                        if(parent.left==current){
                            parent.left=current.left;
                            current.left=null;
                            return;
                        }
                        else if(parent.right==current){
                            parent.right=current.left;
                            current.left=null;
                            return;
                        }
                    }
                    else{
                        if(parent.left==current){
                            parent.left=current.right;
                            current.right=null;
                            return;
                        }
                        else if(parent.right==current){
                            parent.right=current.right;
                            current.right=null;
                            return;
                        }
                    }
                }
                else if(current.left!=null && current.right!=null){ //two children
                    Node successor=current.right;
                    Node successorParent=current;
                    while(successor.left!=null){
                        successorParent=successor;
                        successor=successor.left;
                    }
                    current.packageData=successor.packageData;
                    if(successorParent.left==successor){
                        successorParent.left=successor.right;
                    }
                    else{
                        successorParent.right=successor.right;
                    }
                    return;
                }
            }

        }
        
    }
}