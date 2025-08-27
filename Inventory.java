package computer;

import java.util.*;

public class Inventory {
    private Computer[] computerArray;  
    private LinkedList<Computer> categoryList;  
    private Stack<Computer> removedComputersStack;  
    private int count;
    private int arrayCapacity;

    public Inventory(int arrayCapacity) {
        this.arrayCapacity = arrayCapacity;
        this.computerArray = new Computer[arrayCapacity];
        this.categoryList = new LinkedList<>();
        this.removedComputersStack = new Stack<>();
        this.count = 0;
    }

    public void addComputer(Computer computer) {
        if (count >= arrayCapacity) {
            System.out.println("Inventory is full.");
            return;
        }
        computerArray[count++] = computer;
        categoryList.add(computer);  
    }

    public void removeComputer(String name) {
        for (int i = 0; i < count; i++) {
            if (computerArray[i].getName().equals(name)) {
                removedComputersStack.push(computerArray[i]); 
                computerArray[i] = computerArray[count - 1]; 
                computerArray[count - 1] = null;  
                count--;
                System.out.println("Computer removed: " + name);
                return;
            }
        }
        System.out.println("Computer not found: " + name);
    }

    public void undoRemove() {
        if (!removedComputersStack.isEmpty()) {
            Computer lastRemoved = removedComputersStack.pop();
            addComputer(lastRemoved);  
            System.out.println("Undo remove: " + lastRemoved.getName());
        } else {
            System.out.println("No removal to undo.");
        }
    }

    public Computer searchByName(String name) {
        for (int i = 0; i < count; i++) {
            if (computerArray[i].getName().equals(name)) {
                return computerArray[i];
            }
        }
        return null;
    }

    public List<Computer> searchByCategory(String category) {
        List<Computer> results = new ArrayList<>();
        for (Computer computer : categoryList) {
            if (computer.getCategory().equals(category)) {
                results.add(computer);
            }
        }
        return results;
    }

    public void updateQuantity(String name, int quantity) {
        Computer computer = searchByName(name);
        if (computer != null) {
            computer.setQuantity(quantity);
            System.out.println("Quantity updated for: " + name);
        } else {
            System.out.println("Computer not found: " + name);
        }
    }

    public void sortByPrice() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (computerArray[j].getPrice() > computerArray[j + 1].getPrice()) {
                    Computer temp = computerArray[j];
                    computerArray[j] = computerArray[j + 1];
                    computerArray[j + 1] = temp;
                }
            }
        }
    }

    public Computer[] getComputerArray() {
        return computerArray;
    }

    public LinkedList<Computer> getCategoryList() {
        return categoryList;
    }
}
