public class BST{
    Node root;

    void insert(Node x){
        Node current=root;
        if(root==null){
            root=x;
        }
        else{
            while(current!=null){
                if(current.packageData.packageID==x.packageData.packageID){
                    return;
                }
                else if(current.packageData.packageID>x.packageData.packageID){
                    if(current.left==null){
                        current.left=x;
                        return;
                    }
                    else{
                        current=current.left;
                    }
                }
                else if(current.packageData.packageID<x.packageData.packageID){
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

    Node find(int packageID){
        Node current=root;
        while(current!=null){
            if(current.packageData.packageID==packageID){
                return current;
            }
            else if(current.packageData.packageID>packageID){
                if(current.left!=null){
                    current=current.left;
                }
                else{
                    return null;
                }
            }
            else if(current.packageData.packageID<packageID){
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
}